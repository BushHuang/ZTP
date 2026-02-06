package com.xuehai.launcher.application.util;

import android.os.Environment;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.zaze.utils.FileUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClearConfigLoader {
    private static final String TAG = "ClearConfigLoader";
    private static final Set<String> illegalSet;
    private static final String ROOT_PATH = FilePath.BASE_PATH;
    private static final Pattern annoPattern = Pattern.compile("^(\\s*//)");
    private static final Pattern appPattern = Pattern.compile("^(\\s*\\$/(.+))");
    private static final Pattern sdcardPattern = Pattern.compile("^(\\s*/sdcard/(([^/]+)(/.*)?))");

    static class Key {
        public static final String KEY_SCHOOL_ID = "&scId&";
        public static final String KEY_USER_ID = "&usId&";

        Key() {
        }
    }

    static {
        HashSet hashSet = new HashSet();
        illegalSet = hashSet;
        hashSet.add("xuehai");
    }

    public static Set<String> load(InputStream inputStream, String str, long j) {
        return load(inputStream, str, j, -1L);
    }

    public static Set<String> load(InputStream inputStream, String str, long j, long j2) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        HashSet hashSet = new HashSet();
        while (true) {
            try {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!TextUtils.isEmpty(line)) {
                            if (matchAnnotation(line)) {
                                MyLog.w("ClearConfigLoader", "Matched Anno Line : " + line);
                            } else if (matchAppPath(line, str, j, j2, hashSet)) {
                                MyLog.i("ClearConfigLoader", "Matched App Line : " + line);
                            } else if (matchSdcard(line, j, j2, hashSet)) {
                                MyLog.i("ClearConfigLoader", "Matched SD Line : " + line);
                            }
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    MyLog.e("ClearConfigLoader", "parser error", e2);
                    inputStream.close();
                }
            } finally {
            }
        }
        inputStream.close();
        return hashSet;
    }

    private static HashSet<String> loadAndCopyConfig(String str) {
        String sourceDir = ApplicationManager.getAppShortcut(str).getSourceDir();
        File file = new File(FilePath.KEEP_DIR + "/clear/" + str + ".clear");
        if (!TextUtils.isEmpty(sourceDir)) {
            try {
                FileUtil.writeToFile(file, BaseApplication.INSTANCE.getInstance().getPackageManager().getResourcesForApplication(str).getAssets().open(str + ".clear"));
                MyLog.i("[Lc]::Debug", "load clear config success : " + str);
            } catch (Exception unused) {
            }
        }
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(String.format("%s/%s/filebases/%s/cache", ROOT_PATH, 0, str));
        hashSet.add(String.format("%s/%s/filebases/%s/cache", ROOT_PATH, Long.valueOf(SessionData.getSchoolId()), str));
        if (file.exists()) {
            try {
                hashSet.addAll(load(new FileInputStream(file), str, SessionData.getSchoolId(), SessionData.getUserId()));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
        return hashSet;
    }

    public static HashSet<String> loadEnableClearPath(Set<String> set, String str) {
        HashSet<String> appStorageFileSet = ApplicationManager.getAppStorageFileSet(set, str);
        appStorageFileSet.addAll(loadAndCopyConfig(str));
        appStorageFileSet.add(AppUpdateTask.getAppSaveDir(str));
        return appStorageFileSet;
    }

    private static boolean matchAnnotation(String str) {
        return annoPattern.matcher(str).matches();
    }

    private static boolean matchAppPath(String str, String str2, long j, long j2, Set<String> set) {
        String strGroup;
        Matcher matcher = appPattern.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        if (matcher.groupCount() >= 2 && (strGroup = matcher.group(2)) != null) {
            String strReplaceAll = strGroup.replaceAll("&usId&", String.valueOf(j2)).replaceAll("&scId&", String.valueOf(j));
            if (!TextUtils.isEmpty(strReplaceAll)) {
                set.add(String.format("%s/%s/filebases/%s", ROOT_PATH, Long.valueOf(j), str2) + "/" + strReplaceAll);
            }
        }
        return true;
    }

    private static boolean matchSdcard(String str, long j, long j2, Set<String> set) {
        String strGroup;
        Matcher matcher = sdcardPattern.matcher(str);
        if (!matcher.find() || matcher.groupCount() < 4 || (strGroup = matcher.group(2)) == null) {
            return false;
        }
        String strReplaceAll = strGroup.replaceAll("&usId&", String.valueOf(j2)).replaceAll("&scId&", String.valueOf(j));
        String strGroup2 = matcher.group(3);
        if (strGroup2 == null) {
            return false;
        }
        String strGroup3 = matcher.group(4);
        if (strGroup2.contains("*") || ((TextUtils.isEmpty(strGroup3) || "*".equals(strGroup3)) && illegalSet.contains(strGroup2))) {
            return false;
        }
        set.add(Environment.getExternalStorageDirectory() + "/" + strReplaceAll);
        return true;
    }
}
