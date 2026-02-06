package com.xuehai.launcher.common.util;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import com.zaze.utils.AppUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/common/util/CameraUtils;", "", "()V", "cameraMap", "", "", "getCameraMap", "()Ljava/util/Map;", "xhCamera", "getXhCamera", "()Ljava/lang/String;", "captureBySystem", "", "context", "Landroid/content/Context;", "openSystemCamera", "searchCamera", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CameraUtils {
    public static final CameraUtils INSTANCE = new CameraUtils();
    private static final String xhCamera = "com.xh.camera";
    private static final Map<String, String> cameraMap = MapsKt.mapOf(new Pair("SM-P620", "com.sec.android.app.camera"), new Pair("SM-P615C", "com.sec.android.app.camera"), new Pair("SM-P200", "com.sec.android.app.camera"), new Pair("Lenovo TB-X6C6F", "com.mediatek.camera"));

    private CameraUtils() {
    }

    public final void captureBySystem(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        try {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Throwable unused) {
        }
    }

    public final Map<String, String> getCameraMap() {
        return cameraMap;
    }

    public final String getXhCamera() {
        return xhCamera;
    }

    public final void openSystemCamera(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strSearchCamera = searchCamera();
        if (strSearchCamera == null) {
            return;
        }
        AppUtil.startApplication(context, strSearchCamera, null, true);
    }

    public final String searchCamera() {
        return cameraMap.get(Build.MODEL);
    }
}
