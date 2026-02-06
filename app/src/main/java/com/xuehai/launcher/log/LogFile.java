package com.xuehai.launcher.log;

import com.xh.xhcore.common.statistic.ConstStatistics;
import com.xuehai.launcher.common.constants.FilePath;
import java.io.File;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0010\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0006R\u0016\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0002R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0016\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0018\u0010\u0002R\u0016\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u0002R\u0011\u0010\u001b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u0011\u0010\u001d\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u0011\u0010\u001f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006R\u001c\u0010!\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0002\u001a\u0004\b#\u0010\u0006R\u001c\u0010$\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0002\u001a\u0004\b&\u0010\u0006R\u0010\u0010'\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/xuehai/launcher/log/LogFile;", "", "()V", "APM_LOG_PATH", "", "getAPM_LOG_PATH", "()Ljava/lang/String;", "APP_ERROR_LOG_PATH", "getAPP_ERROR_LOG_PATH", "APP_TIMING_IO_LOG", "getAPP_TIMING_IO_LOG", "BURY_LOG_PATH", "getBURY_LOG_PATH", "CRASH_LOG_PATH", "LOG_DIR_APP_BURY", "getLOG_DIR_APP_BURY$annotations", "getLOG_DIR_APP_BURY", "LOG_DIR_APP_ERROR", "getLOG_DIR_APP_ERROR$annotations", "LOG_DIR_APP_UPLOAD", "getLOG_DIR_APP_UPLOAD", "LOG_DIR_APP_ZIP", "getLOG_DIR_APP_ZIP", "LOG_DIR_CRASH_AND_UPLOAD", "getLOG_DIR_CRASH_AND_UPLOAD$annotations", "LOG_DIR_NET_CHECK", "getLOG_DIR_NET_CHECK$annotations", "LOG_DIR_UPLOAD_BY_FILE", "getLOG_DIR_UPLOAD_BY_FILE", "LOG_DIR_UPLOAD_BY_IO", "getLOG_DIR_UPLOAD_BY_IO", "LOG_DIR_UPLOAD_UN_KNOW", "getLOG_DIR_UPLOAD_UN_KNOW", "LOG_STATISTICS", "getLOG_STATISTICS$annotations", "getLOG_STATISTICS", "LOG_STATISTICS_DIR", "getLOG_STATISTICS_DIR$annotations", "getLOG_STATISTICS_DIR", "NETWORK_ERROR_LOG_PATH", "NETWROK_INFO_PATH", "createUploadFilePath", "logType", "originalFile", "Ljava/io/File;", "getUploadFileDir", "module-log_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogFile {
    public static final LogFile INSTANCE = new LogFile();
    public static final String LOG_DIR_CRASH_AND_UPLOAD = FilePath.BASE_PATH + "/com.xh.logcatcher/local/logs/appLog";
    public static final String LOG_DIR_APP_ERROR = FilePath.LOG_DIR + "/local/appLog";
    public static final String LOG_DIR_NET_CHECK = FilePath.LOG_DIR + "/local/netCheck";
    private static final String LOG_STATISTICS = FilePath.LOG_DIR + "/StatisticsInfo.log";
    private static final String LOG_STATISTICS_DIR = FilePath.LOG_DIR + "/StatisticsInfo";
    private static final String LOG_DIR_APP_BURY = FilePath.LOG_DIR + "/bury";
    private static final String LOG_DIR_APP_UPLOAD = FilePath.LOG_DIR + "/local/upload";
    private static final String LOG_DIR_UPLOAD_BY_FILE = LOG_DIR_APP_UPLOAD + "/file";
    private static final String LOG_DIR_UPLOAD_BY_IO = LOG_DIR_APP_UPLOAD + "/io";
    private static final String LOG_DIR_UPLOAD_UN_KNOW = LOG_DIR_APP_UPLOAD + "/unKnow";
    private static final String LOG_DIR_APP_ZIP = FilePath.LOG_DIR + "/local/zip";
    private static final String BURY_LOG_PATH = ConstStatistics.getBURY_LOG_PATH();
    private static final String APP_ERROR_LOG_PATH = ConstStatistics.getAPP_ERROR_LOG_PATH();
    private static final String APM_LOG_PATH = ConstStatistics.getAPM_LOG_PATH();
    private static final String APP_TIMING_IO_LOG = ConstStatistics.INSTANCE.getSTATISTICS_DIR() + "timing/string";
    public static final String NETWORK_ERROR_LOG_PATH = ConstStatistics.getNETWORK_ERROR_LOG_PATH();
    public static final String CRASH_LOG_PATH = ConstStatistics.getCRASH_LOG_PATH();
    public static final String NETWROK_INFO_PATH = FilePath.LOG_DIR + "/networkinfo";

    private LogFile() {
    }

    @JvmStatic
    public static final String createUploadFilePath(String logType, File originalFile) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        Intrinsics.checkNotNullParameter(originalFile, "originalFile");
        return getUploadFileDir(logType) + '/' + FilesKt.getNameWithoutExtension(originalFile) + '_' + System.currentTimeMillis() + '.' + FilesKt.getExtension(originalFile);
    }

    @Deprecated(message = "")
    public static void getLOG_DIR_APP_BURY$annotations() {
    }

    @Deprecated(message = "旧版本")
    public static void getLOG_DIR_APP_ERROR$annotations() {
    }

    @Deprecated(message = "旧版本")
    public static void getLOG_DIR_CRASH_AND_UPLOAD$annotations() {
    }

    @Deprecated(message = "网络检测生成的文件；暂时废弃，上传了也没人使用这块数据, 检测到就删除")
    public static void getLOG_DIR_NET_CHECK$annotations() {
    }

    @Deprecated(message = "")
    public static void getLOG_STATISTICS$annotations() {
    }

    @Deprecated(message = "")
    public static void getLOG_STATISTICS_DIR$annotations() {
    }

    @JvmStatic
    public static final String getUploadFileDir(String logType) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        if (Intrinsics.areEqual(logType, ClientLogType.APP_DAY_STATISTICS.getType())) {
            return LOG_DIR_UPLOAD_BY_FILE + '/' + logType;
        }
        if (Intrinsics.areEqual(logType, ClientLogType.APP_DAY_STATISTICS.getTypeName())) {
            return LOG_DIR_UPLOAD_BY_FILE + '/' + logType;
        }
        if (Intrinsics.areEqual(logType, ClientLogType.APP_BURY_STATISTICS.getType())) {
            return LOG_DIR_UPLOAD_BY_FILE + '/' + logType;
        }
        if (!Intrinsics.areEqual(logType, ClientLogType.APP_BURY_STATISTICS.getTypeName())) {
            return Intrinsics.areEqual(logType, ClientLogType.APP_TIMING_LOG.getTypeName()) ? LOG_DIR_UPLOAD_BY_IO : LOG_DIR_UPLOAD_UN_KNOW;
        }
        return LOG_DIR_UPLOAD_BY_FILE + '/' + logType;
    }

    public final String getAPM_LOG_PATH() {
        return APM_LOG_PATH;
    }

    public final String getAPP_ERROR_LOG_PATH() {
        return APP_ERROR_LOG_PATH;
    }

    public final String getAPP_TIMING_IO_LOG() {
        return APP_TIMING_IO_LOG;
    }

    public final String getBURY_LOG_PATH() {
        return BURY_LOG_PATH;
    }

    public final String getLOG_DIR_APP_BURY() {
        return LOG_DIR_APP_BURY;
    }

    public final String getLOG_DIR_APP_UPLOAD() {
        return LOG_DIR_APP_UPLOAD;
    }

    public final String getLOG_DIR_APP_ZIP() {
        return LOG_DIR_APP_ZIP;
    }

    public final String getLOG_DIR_UPLOAD_BY_FILE() {
        return LOG_DIR_UPLOAD_BY_FILE;
    }

    public final String getLOG_DIR_UPLOAD_BY_IO() {
        return LOG_DIR_UPLOAD_BY_IO;
    }

    public final String getLOG_DIR_UPLOAD_UN_KNOW() {
        return LOG_DIR_UPLOAD_UN_KNOW;
    }

    public final String getLOG_STATISTICS() {
        return LOG_STATISTICS;
    }

    public final String getLOG_STATISTICS_DIR() {
        return LOG_STATISTICS_DIR;
    }
}
