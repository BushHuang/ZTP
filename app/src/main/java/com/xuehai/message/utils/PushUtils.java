package com.xuehai.message.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import com.xuehai.message.sdk.NetworkType;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/message/utils/PushUtils;", "", "()V", "createFileNotExists", "", "file", "Ljava/io/File;", "getNetworkType", "Lcom/xuehai/message/sdk/NetworkType;", "context", "Landroid/content/Context;", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushUtils {
    public static final PushUtils INSTANCE = new PushUtils();

    private PushUtils() {
    }

    public final void createFileNotExists(File file) throws IOException {
        File parentFile;
        Intrinsics.checkParameterIsNotNull(file, "file");
        try {
            if (file.exists()) {
                return;
            }
            File parentFile2 = file.getParentFile();
            if ((parentFile2 == null || !parentFile2.exists()) && (parentFile = file.getParentFile()) != null) {
                parentFile.mkdirs();
            }
            file.createNewFile();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final NetworkType getNetworkType(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getSystemService("connectivity");
        if (!(systemService instanceof ConnectivityManager)) {
            systemService = null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        return new NetworkType(connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null);
    }
}
