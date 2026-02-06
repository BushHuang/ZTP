package com.xuehai.launcher.log;

import android.text.TextUtils;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.http.UploadHelper;
import com.xuehai.launcher.common.util.FileCheckUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZCommand;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.date.DateUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0003J\b\u0010\r\u001a\u00020\bH\u0007J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0003J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0007J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002J%\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010!2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010#H\u0003¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060'H\u0007J\u0010\u0010(\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014H\u0007J\u001e\u0010)\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060'H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/log/ClientLogManager;", "", "()V", "LIMIT_SIZE", "", "NAME_SPLIT", "", "checkAndUploadFileLogDir", "", "dirPath", "checkAndUploadKibanaLog", "checkBigDataLog", "filePath", "dumpAllTimingLog", "dumpLog", "logFileDir", "logType", "Lcom/xuehai/launcher/log/ClientLogType;", "formatDir", "dir", "Ljava/io/File;", "getAppPid", "", "packageName", "getCatchLogPath", "isUnused", "", "file", "offset", "mergeFile", "destPath", "sourcePath", "sortFileByModified", "", "fileArray", "", "([Ljava/io/File;)Ljava/util/List;", "uploadCatchLog", "callback", "Lcom/zaze/utils/ZCallback;", "uploadClientLogToKibana", "uploadToLogService", "module-log_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClientLogManager {
    public static final ClientLogManager INSTANCE = new ClientLogManager();
    private static final long LIMIT_SIZE = 524288;
    private static final String NAME_SPLIT = "#";

    private ClientLogManager() {
    }

    @JvmStatic
    public static final void checkAndUploadFileLogDir(String dirPath) throws Throwable {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        File file = new File(dirPath);
        INSTANCE.formatDir(file);
        MyLog.i("[Lc]::Log", "检查上传目录 : " + dirPath);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "it.absolutePath");
                    checkBigDataLog(absolutePath);
                } else {
                    Intrinsics.checkNotNullExpressionValue(file2, "it");
                    FileUtil.deleteFile(file2);
                }
            }
        }
    }

    @JvmStatic
    public static final void checkAndUploadKibanaLog(String dirPath) throws JSONException {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        File file = new File(dirPath);
        INSTANCE.formatDir(file);
        MyLog.i("[Lc]::Log", "检查io上传目录 : " + dirPath);
        List<File> listSortFileByModified = sortFileByModified(file.listFiles());
        List<File> list = listSortFileByModified;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList<File> arrayList = new ArrayList();
        for (Object obj : listSortFileByModified) {
            if (isUnused$default((File) obj, 0L, 2, null)) {
                arrayList.add(obj);
            }
        }
        for (File file2 : arrayList) {
            if (file2.isFile()) {
                uploadClientLogToKibana(file2);
            } else {
                FileUtil.deleteFile(file2);
            }
        }
    }

    @JvmStatic
    private static final void checkBigDataLog(String filePath) throws Throwable {
        ArrayList arrayList;
        MyLog.i("[Lc]::Log", "检查大数据日志!(" + filePath + ')');
        if (!FileUtil.exists(filePath)) {
            MyLog.i("[Lc]::Log", "暂无需要上传的日志!(" + filePath + ')');
            return;
        }
        File file = new File(filePath);
        INSTANCE.formatDir(file);
        if (!file.isDirectory()) {
            LogUpload.INSTANCE.uploadBuryToBigData(filePath);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                Intrinsics.checkNotNullExpressionValue(file2, "it");
                if (Intrinsics.areEqual(FilesKt.getExtension(file2), "7z")) {
                    try {
                        FileUtil.deleteFile(file2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        MyLog.i("[Lc]::Log", "筛选出>524288 的文件进行分割...");
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 != null) {
            ArrayList<File> arrayList2 = new ArrayList();
            for (File file3 : fileArrListFiles2) {
                if (file3.length() > 524288) {
                    arrayList2.add(file3);
                }
            }
            for (File file4 : arrayList2) {
                LogProcessor logProcessor = LogProcessor.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(file4, "it");
                logProcessor.splitFile(file4, 524288L);
            }
        }
        MyLog.i("[Lc]::Log", "将目录下小文件进行合并成一份文件...");
        File file5 = new File(file.getPath() + '/' + FilesKt.getNameWithoutExtension(file) + '_' + DateUtil.timeMillisToString$default(System.currentTimeMillis(), "yyyyMMdd_HHmmss_SSS", null, 4, null) + "_merged.log");
        StringBuilder sb = new StringBuilder();
        sb.append("将目录下的所有日志文件进行合并: ");
        sb.append(file5.getName());
        MyLog.i("[Lc]::Log", sb.toString());
        File[] fileArrListFiles3 = file.listFiles();
        if (fileArrListFiles3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (File file6 : fileArrListFiles3) {
                if (((double) file6.length()) < 471859.2d) {
                    arrayList3.add(file6);
                }
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            LogProcessor.INSTANCE.mergeFile(arrayList, file5);
        }
        MyLog.i("[Lc]::Log", "将合并后的日志文件再次进行分割:" + file5.getName());
        LogProcessor.INSTANCE.splitFile(file5, 524288L);
        File[] fileArrListFiles4 = file.listFiles();
        if (fileArrListFiles4 != null) {
            for (File file7 : fileArrListFiles4) {
                LogUpload logUpload = LogUpload.INSTANCE;
                String absolutePath = file7.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "it.absolutePath");
                logUpload.uploadBuryToBigData(absolutePath);
            }
        }
    }

    @JvmStatic
    public static final void dumpAllTimingLog() {
        dumpLog(LogFile.INSTANCE.getLOG_STATISTICS(), ClientLogType.APP_DAY_STATISTICS);
        dumpLog(LogFile.INSTANCE.getLOG_STATISTICS_DIR(), ClientLogType.APP_DAY_STATISTICS);
        dumpLog(LogFile.INSTANCE.getLOG_DIR_APP_BURY(), ClientLogType.APP_BURY_STATISTICS);
        dumpLog(LogFile.INSTANCE.getBURY_LOG_PATH(), ClientLogType.APP_BURY_STATISTICS);
        File[] fileArrListFiles = new File(LogFile.INSTANCE.getAPP_TIMING_IO_LOG()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "it.absolutePath");
                dumpLog(absolutePath, ClientLogType.APP_TIMING_LOG);
            }
        }
    }

    @JvmStatic
    private static final void dumpLog(String logFileDir, ClientLogType logType) {
        boolean z;
        MyLog.i("[Lc]::Log", "检查日志目录数据（" + logFileDir + (char) 65289);
        File file = new File(logFileDir);
        INSTANCE.formatDir(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            MyLog.i("[Lc]::Log", "暂无需要上传的日志!(" + logFileDir + ')');
            return;
        }
        MyLog.i("[Lc]::Log", "存在" + fileArrListFiles.length + "个日志文件需要迁移到上传目录");
        ArrayList<File> arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                Intrinsics.checkNotNullExpressionValue(file2, "it");
                z = isUnused$default(file2, 0L, 2, null);
            }
            if (z) {
                arrayList.add(file2);
            }
        }
        for (File file3 : arrayList) {
            MyLog.d("[Lc]::Log", "移动(" + file3.getAbsolutePath() + ')');
            String absolutePath = file3.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "it.absolutePath");
            String typeName = logType.getTypeName();
            Intrinsics.checkNotNullExpressionValue(typeName, "logType.typeName");
            Intrinsics.checkNotNullExpressionValue(file3, "it");
            FileUtil.move(absolutePath, LogFile.createUploadFilePath(typeName, file3));
        }
    }

    private final void formatDir(File dir) {
        if (dir.exists() && dir.isDirectory()) {
            return;
        }
        String absolutePath = dir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "dir.absolutePath");
        FileUtil.reCreateDir(absolutePath);
    }

    private final int getAppPid(String packageName) {
        List listEmptyList;
        Object[] array;
        MyLog.d("[Lc]::Log", "getAppPid : " + packageName);
        ZCommand.CommandResult commandResultExecCmdForRes = ZCommand.execCmdForRes("ps | grep " + packageName);
        if (ZCommand.isSuccess(commandResultExecCmdForRes) && commandResultExecCmdForRes.successList.size() > 0) {
            String str = commandResultExecCmdForRes.successList.get(0);
            MyLog.d("[Lc]::Log", "getAppPid : " + str);
            Intrinsics.checkNotNullExpressionValue(str, "message");
            List<String> listSplit = new Regex("\\s+").split(str, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                array = listEmptyList.toArray(new String[0]);
                if (array != null) {
                }
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (!(listIterator.previous().length() == 0)) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
                array = listEmptyList.toArray(new String[0]);
                if (array != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                String[] strArr = (String[]) array;
                if (strArr.length > 1) {
                    return ZStringUtil.parseInt(strArr[1]);
                }
            }
        }
        return 0;
    }

    @JvmStatic
    public static final String getCatchLogPath(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String str = FilePath.LOG_DIR + "/catch#" + packageName + "#.log";
        FileCheckUtil.autoCheckFileDirIsCreated(str);
        return str;
    }

    @JvmStatic
    public static final boolean isUnused(File file, long offset) {
        Intrinsics.checkNotNullParameter(file, "file");
        return Math.abs(System.currentTimeMillis() - file.lastModified()) >= offset;
    }

    public static boolean isUnused$default(File file, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1000;
        }
        return isUnused(file, j);
    }

    private final void mergeFile(String destPath, String sourcePath) throws Throwable {
        File file = new File(sourcePath);
        formatDir(file);
        if (file.exists()) {
            File file2 = new File(destPath);
            formatDir(file2);
            FileUtil.writeToFile(file2, (InputStream) new FileInputStream(file), true);
            FileUtil.deleteFile(file);
        }
    }

    @JvmStatic
    private static final List<File> sortFileByModified(File[] fileArray) {
        boolean z = true;
        if (fileArray != null) {
            if (!(fileArray.length == 0)) {
                z = false;
            }
        }
        if (z) {
            return (List) null;
        }
        List<File> list = ArraysKt.toList(fileArray);
        if (list.size() < 5) {
            return list;
        }
        CollectionsKt.sortedWith(list, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t).lastModified()));
            }
        });
        return list.subList(0, 5);
    }

    @JvmStatic
    public static final void uploadCatchLog(final String packageName, final ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadPlugins.runInLogThread(new Runnable() {
            @Override
            public final void run() throws Throwable {
                ClientLogManager.m1038uploadCatchLog$lambda14(packageName, callback);
            }
        });
    }

    private static final void m1038uploadCatchLog$lambda14(String str, ZCallback zCallback) throws Throwable {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(zCallback, "$callback");
        String catchLogPath = getCatchLogPath(str);
        String str2 = catchLogPath + ".bak";
        INSTANCE.mergeFile(str2, catchLogPath + ".1");
        INSTANCE.mergeFile(str2, catchLogPath);
        new File(str2).renameTo(new File(catchLogPath));
        uploadToLogService(catchLogPath, zCallback);
    }

    @JvmStatic
    public static final void uploadClientLogToKibana(File file) throws JSONException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists() && file.isFile() && file.canRead()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "filePath");
            String strSubstring = absolutePath.substring(StringsKt.lastIndexOf$default((CharSequence) absolutePath, '/', 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            List<String> listSplit = new Regex("#").split(strSubstring, 0);
            if (listSplit.size() <= 1) {
                return;
            }
            String type = listSplit.get(0);
            String str = listSplit.get(1);
            if (type.length() == 0) {
                return;
            }
            if (str.length() == 0) {
                return;
            }
            if (Intrinsics.areEqual(type, ClientLogType.CRASH.getTypeName())) {
                type = ClientLogType.CRASH.getType();
            } else if (Intrinsics.areEqual(type, ClientLogType.UPLOAD.getTypeName())) {
                type = ClientLogType.UPLOAD.getType();
            } else if (Intrinsics.areEqual(type, ClientLogType.ERROR.getTypeName())) {
                type = ClientLogType.ERROR.getType();
            } else if (Intrinsics.areEqual(type, ClientLogType.NET_ERROR.getTypeName())) {
                type = ClientLogType.NET_ERROR.getType();
            }
            LogUpload logUpload = LogUpload.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(type, "type");
            logUpload.uploadLogToKibana(str, absolutePath, type);
        }
    }

    @JvmStatic
    public static final void uploadToLogService(String filePath, final ZCallback<String> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final File file = new File(filePath);
        if (file.exists()) {
            UploadHelper.uploadFileLogService(filePath, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                    callback.onCompleted();
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    callback.onError(errorCode, errorMsg);
                }

                @Override
                public void onNext(String result) {
                    if (!TextUtils.isEmpty(result) && file.exists()) {
                        file.delete();
                    }
                    callback.onNext(result);
                }
            });
        }
    }
}
