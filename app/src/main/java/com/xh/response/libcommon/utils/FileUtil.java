package com.xh.response.libcommon.utils;

import android.os.Environment;
import android.text.TextUtils;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.statistic.XHEnvironment;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u001c\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\u0004J\u0010\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0017\u001a\n \t*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u001a\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0010¨\u0006%"}, d2 = {"Lcom/xh/response/libcommon/utils/FileUtil;", "", "()V", "DIR_DATABASE", "", "DIR_FILEBASE", "DIR_XUEHAI", "PRIVATE_ROOT_DIRECTORY", "Ljava/io/File;", "kotlin.jvm.PlatformType", "getPRIVATE_ROOT_DIRECTORY", "()Ljava/io/File;", "SDCardRootDirectory", "getSDCardRootDirectory", "audioDownloadPath", "getAudioDownloadPath", "()Ljava/lang/String;", "audioRecordPath", "getAudioRecordPath", "baseDatabasePath", "getBaseDatabasePath", "downloadPath", "getDownloadPath", "mPackageName", "pushMsgPath", "getPushMsgPath", "pushPath", "getPushPath", "getCacheImagePath", "userId", "", "(Ljava/lang/Long;)Ljava/lang/String;", "getResourceNameByServerUrl", "serverUrl", "invalidFile", "", "path", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FileUtil {
    public static final String DIR_DATABASE = "databases";
    public static final String DIR_FILEBASE = "filebases";
    public static final String DIR_XUEHAI = "xuehai";
    public static final FileUtil INSTANCE = new FileUtil();
    private static final File SDCardRootDirectory = Environment.getExternalStorageDirectory();
    private static final File PRIVATE_ROOT_DIRECTORY = XHEnvironment.getExternalStorageDirectory();
    private static final String mPackageName = XhBaseApplication.getXhBaseApplication().getPackageName();

    private FileUtil() {
    }

    public final String getAudioDownloadPath() {
        return PRIVATE_ROOT_DIRECTORY.toString() + ((Object) File.separator) + ((Object) mPackageName) + "/audio/download";
    }

    public final String getAudioRecordPath() {
        return PRIVATE_ROOT_DIRECTORY.toString() + ((Object) File.separator) + ((Object) mPackageName) + "/audio/record";
    }

    public final String getBaseDatabasePath() {
        return SDCardRootDirectory.getPath() + ((Object) File.separator) + "xuehai" + ((Object) File.separator) + "databases" + ((Object) File.separator) + ((Object) mPackageName);
    }

    public final String getCacheImagePath(Long userId) {
        String string;
        String str = "temp";
        if (userId != null && (string = userId.toString()) != null) {
            str = string;
        }
        File file = new File(PRIVATE_ROOT_DIRECTORY.getPath() + ((Object) File.separator) + "xuehai" + ((Object) File.separator) + "filebases" + ((Object) File.separator) + str + ((Object) File.separator) + ((Object) mPackageName) + ((Object) File.separator) + "cache" + ((Object) File.separator) + "BaseImage");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "strokeDirFile.absolutePath");
        return absolutePath;
    }

    public final String getDownloadPath() {
        return PRIVATE_ROOT_DIRECTORY.toString() + ((Object) File.separator) + ((Object) mPackageName) + "/download";
    }

    public final File getPRIVATE_ROOT_DIRECTORY() {
        return PRIVATE_ROOT_DIRECTORY;
    }

    public final String getPushMsgPath() {
        return PRIVATE_ROOT_DIRECTORY.toString() + ((Object) File.separator) + ((Object) mPackageName) + "/push";
    }

    public final String getPushPath() {
        File file = new File(getPushMsgPath());
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "strokeDirFile.absolutePath");
        return absolutePath;
    }

    public final String getResourceNameByServerUrl(String serverUrl) {
        int iLastIndexOf$default;
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        String str = serverUrl;
        if (TextUtils.isEmpty(str) || (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1) >= serverUrl.length()) {
            return null;
        }
        String strSubstring = serverUrl.substring(iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final File getSDCardRootDirectory() {
        return SDCardRootDirectory;
    }

    public final boolean invalidFile(String path) {
        return TextUtils.isEmpty(path) || !new File(path).exists();
    }
}
