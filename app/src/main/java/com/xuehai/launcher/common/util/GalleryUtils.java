package com.xuehai.launcher.common.util;

import android.content.Context;
import android.os.Build;
import com.zaze.utils.AppUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/common/util/GalleryUtils;", "", "()V", "galleryMap", "", "", "getGalleryMap", "()Ljava/util/Map;", "xhGallery", "getXhGallery", "()Ljava/lang/String;", "openSystemGallery", "", "context", "Landroid/content/Context;", "searchGallery", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GalleryUtils {
    public static final GalleryUtils INSTANCE = new GalleryUtils();
    private static final String xhGallery = "com.xh.photo";
    private static final Map<String, String> galleryMap = MapsKt.mapOf(new Pair("SM-P620", "com.sec.android.gallery3d"), new Pair("SM-P615C", "com.sec.android.gallery3d"), new Pair("SM-P200", "com.sec.android.gallery3d"), new Pair("Lenovo TB-X6C6F", "com.android.gallery3d"));

    private GalleryUtils() {
    }

    public final Map<String, String> getGalleryMap() {
        return galleryMap;
    }

    public final String getXhGallery() {
        return xhGallery;
    }

    public final void openSystemGallery(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = galleryMap.get(Build.MODEL);
        if (str == null) {
            return;
        }
        AppUtil.startApplication(context, str, null, true);
    }

    public final String searchGallery() {
        return galleryMap.get(Build.MODEL);
    }
}
