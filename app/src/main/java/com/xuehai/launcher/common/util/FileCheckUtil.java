package com.xuehai.launcher.common.util;

import com.xh.xhcore.common.util.XHFileUtil;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0004H\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007J\u0017\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/util/FileCheckUtil;", "", "()V", "TAG", "", "xhDirList", "", "autoCheckAndMkDirs", "path", "autoCheckDirIsFileAndDelete", "", "autoCheckFileDirIsCreated", "", "filePath", "autoCheckSchoolIdDir", "schoolId", "", "(Ljava/lang/Long;)V", "autoCheckXhDir", "getFolderName", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FileCheckUtil {
    public static final FileCheckUtil INSTANCE = new FileCheckUtil();
    private static final String TAG = "FileCheckUtil";
    private static final List<String> xhDirList;

    static {
        ArrayList arrayList = new ArrayList();
        xhDirList = arrayList;
        String str = FilePath.BASE_PATH;
        Intrinsics.checkNotNullExpressionValue(str, "BASE_PATH");
        arrayList.add(str);
        List<String> list = xhDirList;
        String str2 = FilePath.DOWNLOAD_DIR;
        Intrinsics.checkNotNullExpressionValue(str2, "DOWNLOAD_DIR");
        list.add(str2);
        List<String> list2 = xhDirList;
        String str3 = FilePath.DOWNLOAD_APP_DIR;
        Intrinsics.checkNotNullExpressionValue(str3, "DOWNLOAD_APP_DIR");
        list2.add(str3);
        List<String> list3 = xhDirList;
        String str4 = FilePath.DOWNLOAD_CACHE_DIR;
        Intrinsics.checkNotNullExpressionValue(str4, "DOWNLOAD_CACHE_DIR");
        list3.add(str4);
        List<String> list4 = xhDirList;
        String str5 = FilePath.DOWNLOAD_MEDIA_DIR;
        Intrinsics.checkNotNullExpressionValue(str5, "DOWNLOAD_MEDIA_DIR");
        list4.add(str5);
        List<String> list5 = xhDirList;
        String str6 = FilePath.DOWNLOAD_IMG_DIR;
        Intrinsics.checkNotNullExpressionValue(str6, "DOWNLOAD_IMG_DIR");
        list5.add(str6);
        List<String> list6 = xhDirList;
        String str7 = FilePath.ZIP_DIR;
        Intrinsics.checkNotNullExpressionValue(str7, "ZIP_DIR");
        list6.add(str7);
        List<String> list7 = xhDirList;
        String str8 = FilePath.LOG_DIR;
        Intrinsics.checkNotNullExpressionValue(str8, "LOG_DIR");
        list7.add(str8);
        List<String> list8 = xhDirList;
        String str9 = FilePath.LOG_DIR_CACHE;
        Intrinsics.checkNotNullExpressionValue(str9, "LOG_DIR_CACHE");
        list8.add(str9);
        List<String> list9 = xhDirList;
        String str10 = FilePath.LOG_DIR_ERROR;
        Intrinsics.checkNotNullExpressionValue(str10, "LOG_DIR_ERROR");
        list9.add(str10);
        List<String> list10 = xhDirList;
        String str11 = FilePath.CONFIG_DIR;
        Intrinsics.checkNotNullExpressionValue(str11, "CONFIG_DIR");
        list10.add(str11);
        List<String> list11 = xhDirList;
        String str12 = FilePath.KEEP_DIR;
        Intrinsics.checkNotNullExpressionValue(str12, "KEEP_DIR");
        list11.add(str12);
        List<String> list12 = xhDirList;
        String str13 = FilePath.THIRD_PARTY_DIR;
        Intrinsics.checkNotNullExpressionValue(str13, "THIRD_PARTY_DIR");
        list12.add(str13);
        List<String> list13 = xhDirList;
        String str14 = FilePath.BAK_APP_DIR;
        Intrinsics.checkNotNullExpressionValue(str14, "BAK_APP_DIR");
        list13.add(str14);
        List<String> list14 = xhDirList;
        String str15 = FilePath.APP_STATS_DIR;
        Intrinsics.checkNotNullExpressionValue(str15, "APP_STATS_DIR");
        list14.add(str15);
        xhDirList.add(FilePath.BASE_PATH + "/bak");
        xhDirList.add(FilePath.BASE_PATH + "/oom");
        xhDirList.add(FilePath.BASE_PATH + "/sec");
        xhDirList.add(FilePath.BASE_PATH + "/0");
    }

    private FileCheckUtil() {
    }

    @JvmStatic
    private static final String autoCheckAndMkDirs(String path) {
        try {
            Result.Companion companion = Result.INSTANCE;
            autoCheckDirIsFileAndDelete(path);
            Result.m1512constructorimpl(Boolean.valueOf(XHFileUtil.createOrExistsDir(path)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        return path;
    }

    @JvmStatic
    private static final boolean autoCheckDirIsFileAndDelete(String path) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (!XHFileUtil.isFile(path)) {
                return false;
            }
            MyLog.i("FileCheckUtil", "FileCheckUtil 该目录变成了文件，需要先删除该目录同名文件：" + path);
            MyLog.i("FileCheckUtil", "FileCheckUtil 删除路径为：" + path + "，该目录同名文件结果：" + XHFileUtil.deleteFile(path));
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
                objM1512constructorimpl = false;
            }
            return ((Boolean) objM1512constructorimpl).booleanValue();
        }
    }

    @JvmStatic
    public static final void autoCheckFileDirIsCreated(final String filePath) {
        if (filePath == null) {
            return;
        }
        MyLog.i("FileCheckUtil", "FileCheckUtil autoCheckFileDirIsCreated");
        ThreadPlugins.runInFileThread(new Runnable() {
            @Override
            public final void run() {
                FileCheckUtil.m542autoCheckFileDirIsCreated$lambda7(filePath);
            }
        });
    }

    private static final void m542autoCheckFileDirIsCreated$lambda7(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null) != -1) {
                String folderName = getFolderName(str);
                String str2 = folderName;
                if (str2 == null || str2.length() == 0) {
                    File file = new File(str);
                    str = file.getParent();
                    if (str == null) {
                        str = file.getAbsolutePath();
                    }
                } else {
                    str = folderName;
                }
            }
            Intrinsics.checkNotNullExpressionValue(str, "dir");
            Result.m1512constructorimpl(autoCheckAndMkDirs(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void autoCheckSchoolIdDir(final Long schoolId) {
        if (schoolId != null) {
            schoolId.longValue();
            if (schoolId.longValue() <= 0) {
                return;
            }
            MyLog.i("FileCheckUtil", "FileCheckUtil autoCheckXhDir");
            ThreadPlugins.runInFileThread(new Runnable() {
                @Override
                public final void run() {
                    FileCheckUtil.m543autoCheckSchoolIdDir$lambda3(schoolId);
                }
            });
        }
    }

    private static final void m543autoCheckSchoolIdDir$lambda3(Long l) {
        String str = FilePath.BASE_PATH + '/' + l;
        if (!xhDirList.contains(str)) {
            xhDirList.add(str);
        }
        autoCheckDirIsFileAndDelete(str);
    }

    @JvmStatic
    public static final void autoCheckXhDir(final Long schoolId) {
        MyLog.i("FileCheckUtil", "FileCheckUtil autoCheckXhDir");
        ThreadPlugins.runInFileThread(new Runnable() {
            @Override
            public final void run() {
                FileCheckUtil.m544autoCheckXhDir$lambda2(schoolId);
            }
        });
    }

    public static void autoCheckXhDir$default(Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        autoCheckXhDir(l);
    }

    private static final void m544autoCheckXhDir$lambda2(Long l) {
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                String str = FilePath.BASE_PATH + '/' + jLongValue;
                if (!xhDirList.contains(str)) {
                    xhDirList.add(str);
                }
            }
        }
        Iterator<T> it = xhDirList.iterator();
        while (it.hasNext()) {
            autoCheckDirIsFileAndDelete((String) it.next());
        }
    }

    @JvmStatic
    private static final String getFolderName(String filePath) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = filePath;
            if (str == null || str.length() == 0) {
                return filePath;
            }
            String str2 = File.separator;
            Intrinsics.checkNotNullExpressionValue(str2, "separator");
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) filePath, str2, 0, false, 6, (Object) null);
            if (iLastIndexOf$default == -1) {
                return filePath;
            }
            String strSubstring = filePath.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) == null) {
                filePath = objM1512constructorimpl;
            }
            return filePath;
        }
    }
}
