package com.xh.module.taskrewardstu.utils;

import android.graphics.Bitmap;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.xh.module.taskrewardstu.manager.UserManager;
import com.xh.xhcore.common.base.XhBaseApplication;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.regex.Pattern;

public class FileUtils {
    private static final int DAYS = 14;
    public static final String DIR_ANSWER_FILES = "answerfiles";
    public static final String DIR_CACHE = "cache";
    public static final String DIR_DATABASE = "databases";
    public static final String DIR_FILE = "filebases";
    public static final String DIR_GLIDE_CACHE = "glidecache";
    public static final String DIR_HANDWRITING = "handwriting";
    public static final String DIR_HOMEWORK = "homework";
    public static final String DIR_ICONS = "icons";
    public static final String DIR_IMAGE = "images";
    public static final String DIR_IMAGE_TEMP = "temp";
    public static final String DIR_LOCAL_LOG = "localLog";
    public static final String DIR_NOTE_CACHE = "note";
    public static final String DIR_STROKE = "stroke";
    public static final String DIR_XUEHAI = "xuehai";
    private static final Pattern HTTP_PATTERN = Pattern.compile("^((https|http|ftp|rtsp|mms)?:\\/\\/)[^\\s]+");

    private FileUtils() {
    }

    public static boolean checkIsUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return HTTP_PATTERN.matcher(str).matches();
    }

    public static void clearTwoWeekAgo() {
        deleteFiles(new Date(), new File(getHandwritingPath()));
    }

    public static void copyFile(File file, File file2) throws Throwable {
        FileChannel fileChannel;
        FileChannel channel;
        if (file2.exists()) {
            file2.createNewFile();
        }
        FileChannel channel2 = null;
        try {
            channel = new FileInputStream(file).getChannel();
        } catch (Throwable th) {
            th = th;
            fileChannel = null;
        }
        try {
            channel2 = new FileOutputStream(file2).getChannel();
            channel2.transferFrom(channel, 0L, channel.size());
            channel.close();
            channel2.close();
            file.delete();
        } catch (Throwable th2) {
            th = th2;
            fileChannel = channel2;
            channel2 = channel;
            channel2.close();
            fileChannel.close();
            file.delete();
            throw th;
        }
    }

    public static File createFile(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            file.mkdirs();
        }
        return new File(str + File.separator + str2);
    }

    public static boolean deleteFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.delete();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void deleteFiles(Date date, File file) {
        File[] fileArrListFiles;
        if (file.exists()) {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    deleteFiles(date, file2);
                }
            }
            long jLastModified = file.lastModified();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLastModified);
            if (getDistDates(date, calendar.getTime()) > 14) {
                file.delete();
            }
        }
    }

    public static String getAnswerFileSavePath(String str) {
        return getAnswerFilesDirPath() + File.separator + getFileNameByUrl(str);
    }

    public static String getAnswerFilesDirPath() {
        return getUserFileCachePath() + File.separator + "answerfiles";
    }

    public static String getBaseDatabasePath() {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        int schoolId = UserManager.getInstance().getSchoolId();
        long longUserId = UserManager.getInstance().getLongUserId();
        if (schoolId == 0 || longUserId == 0) {
            return null;
        }
        return externalStorageDirectory.getPath() + File.separator + "xuehai" + File.separator + schoolId + File.separator + "databases" + File.separator + XhBaseApplication.getXhBaseApplication().getPackageName() + File.separator + longUserId;
    }

    public static String getBaseFilePath() {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        String str = externalStorageDirectory.getPath() + File.separator + "xuehai" + File.separator + UserManager.getInstance().getSchoolId() + File.separator + "filebases" + File.separator + XhBaseApplication.sPackageName + File.separator + UserManager.getInstance().getLongUserId();
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    public static String getCachePath(String str) {
        int iLastIndexOf;
        int iLastIndexOf2;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(47) + 1) >= str.length() || iLastIndexOf > (iLastIndexOf2 = str.lastIndexOf(46))) {
            return "";
        }
        String str2 = getFileCachePath() + File.separator;
        if (str.contains(".9.")) {
            return str2 + str.substring(iLastIndexOf);
        }
        return str2 + str.substring(iLastIndexOf, iLastIndexOf2) + ".9" + str.substring(iLastIndexOf2);
    }

    private static long getDistDates(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTime(date2);
        return Math.abs(calendar.getTimeInMillis() - timeInMillis) / 86400000;
    }

    private static File getFile(String str) {
        String strSubstring;
        int iLastIndexOf;
        String baseFilePath = null;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) <= 0 || iLastIndexOf >= str.length()) {
            strSubstring = null;
        } else {
            baseFilePath = str.substring(0, iLastIndexOf);
            strSubstring = str.substring(iLastIndexOf);
        }
        if (TextUtils.isEmpty(baseFilePath) || TextUtils.isEmpty(strSubstring)) {
            baseFilePath = getBaseFilePath();
            strSubstring = (System.currentTimeMillis() % 100000000) + "_" + new Random().nextInt(100000000) + ".json";
        }
        File file = new File(baseFilePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(baseFilePath, strSubstring);
    }

    public static String getFileCachePath() {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        String str = externalStorageDirectory.getPath() + File.separator + "xuehai" + File.separator + UserManager.getInstance().getSchoolId() + File.separator + "filebases" + File.separator + XhBaseApplication.sPackageName + File.separator + "cache";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    public static String getFileNameByUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("/");
        return strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
    }

    public static String getGlideCacheDirPath() {
        return getFileCachePath() + File.separator + "glidecache";
    }

    public static String getHandwritingPath() {
        return getUserFileCachePath() + File.separator + "handwriting";
    }

    public static String getIconsPath() {
        String str = getBaseFilePath() + File.separator + "icons";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    private static String getListenerPostFixFromDbPath(String str) {
        int iLastIndexOf;
        return (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(47) + 1) < str.length()) ? str.substring(iLastIndexOf) : "";
    }

    public static String getLocalImageCachePath() {
        return getUserFileCachePath() + File.separator + "images" + File.separator;
    }

    public static String getLocalImageCacheTempPath() {
        return getLocalImageCachePath() + "temp" + File.separator;
    }

    public static String getLocalLogPath() {
        return getBaseFilePath() + File.separator + "localLog";
    }

    public static String getLocalPath(String str) {
        int iLastIndexOf;
        int iLastIndexOf2;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(47) + 1) >= str.length() || iLastIndexOf > (iLastIndexOf2 = str.lastIndexOf(46))) {
            return "";
        }
        String str2 = getIconsPath() + File.separator;
        if (str.contains(".9.")) {
            return str2 + str.substring(iLastIndexOf);
        }
        return str2 + str.substring(iLastIndexOf, iLastIndexOf2) + ".9" + str.substring(iLastIndexOf2);
    }

    public static String getLocalPathForLecture(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String mD5FromServerPath = getMD5FromServerPath(str);
        return (getFileCachePath() + File.separator + "lecture" + File.separator) + mD5FromServerPath + ".le";
    }

    public static String getLocalPathForListener(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String listenerPostFixFromDbPath = getListenerPostFixFromDbPath(str);
        return (getFileCachePath() + File.separator + "listening" + File.separator) + listenerPostFixFromDbPath;
    }

    public static String getMD5FromServerPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(47);
        int iLastIndexOf2 = str.lastIndexOf(46);
        int i = iLastIndexOf + 1;
        return (i < str.length() && i <= iLastIndexOf2) ? str.substring(i, iLastIndexOf2) : "";
    }

    public static String getMD5Str(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException unused) {
            System.out.println("NoSuchAlgorithmException caught!");
            System.exit(-1);
        }
        byte[] bArrDigest = messageDigest.digest();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArrDigest.length; i++) {
            if (Integer.toHexString(bArrDigest[i] & 255).length() == 1) {
                stringBuffer.append("0");
                stringBuffer.append(Integer.toHexString(bArrDigest[i] & 255));
            } else {
                stringBuffer.append(Integer.toHexString(bArrDigest[i] & 255));
            }
        }
        return stringBuffer.toString().toLowerCase();
    }

    public static String getMMKVPath() {
        return getBaseFilePath() + File.separator + "mmkv" + File.separator;
    }

    public static String getNotePath() {
        return getUserFileCachePath() + File.separator + "note";
    }

    private static long getSDAvailableSize() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return 0L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static String getUserFileCachePath() {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        String str = externalStorageDirectory.getPath() + File.separator + "xuehai" + File.separator + UserManager.getInstance().getSchoolId() + File.separator + "filebases" + File.separator + XhBaseApplication.sPackageName + File.separator + "cache" + File.separator + UserManager.getInstance().getLongUserId();
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    public static boolean isFileExist(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static String readFromFile(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } finally {
                }
            }
            bufferedReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    public static String readString(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return new String(bArr, "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean saveBitmap(String str, Bitmap bitmap) throws IOException {
        File file = new File(getLocalImageCachePath());
        boolean zMkdirs = !file.exists() ? file.mkdirs() : true;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, str));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return zMkdirs;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String saveBitmapToLocal(String str, Bitmap bitmap) throws IOException {
        File file = new File(getLocalImageCachePath());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file2.getPath();
    }

    public static String saveString(String str, String str2) throws IOException {
        if (str == null) {
            str = "";
        }
        try {
            File file = getFile(str2);
            new FileOutputStream(file).write(str.getBytes("UTF-8"));
            return file.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean write2SD(File file, byte[] bArr) throws Throwable {
        if (bArr == null) {
            return false;
        }
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                if (Environment.getExternalStorageState().equals("mounted") && bArr.length < getSDAvailableSize()) {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        bufferedOutputStream2.write(bArr);
                        bufferedOutputStream2.flush();
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return true;
                    } catch (IOException e2) {
                        e = e2;
                        bufferedOutputStream = bufferedOutputStream2;
                        e.printStackTrace();
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
        return false;
    }

    public static String writeHandWrite2File(String str) throws Throwable {
        String mD5Str = getMD5Str(str);
        File file = new File(getHandwritingPath() + File.separator + System.currentTimeMillis() + "tmp" + mD5Str + ".hw");
        boolean zWrite2SD = write2SD(file, str.getBytes());
        String simpleName = FileUtils.class.getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append("笔记文件创建状态:");
        sb.append(zWrite2SD);
        Log.e(simpleName, sb.toString());
        return file.getAbsolutePath();
    }

    public static String writeHandWrite2File(String str, String str2) throws Throwable {
        if (str2 == null || "".equals(str2)) {
            str2 = getHandwritingPath() + File.separator + System.currentTimeMillis() + "tmp" + getMD5Str(str) + ".hw";
        }
        File file = new File(str2);
        boolean zWrite2SD = write2SD(file, str.getBytes());
        Log.e(FileUtils.class.getSimpleName(), "笔记文件创建状态:" + zWrite2SD);
        return file.getAbsolutePath();
    }
}
