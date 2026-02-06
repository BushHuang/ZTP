package com.xh.response.libcommon.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\"\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007J$\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006H\u0007¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/utils/BitmapUtils;", "", "()V", "getZoomScale", "", "targetWidth", "", "targetHeight", "width", "height", "zoomBitmapByScale", "Landroid/graphics/Bitmap;", "bm", "scale", "zoomBitmapTo", "bitmap", "zoomBitmapToMax", "maxWidth", "maxHeight", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE = new BitmapUtils();

    private BitmapUtils() {
    }

    private final Bitmap zoomBitmapByScale(Bitmap bm, float scale) {
        if (scale == 1.0f) {
            return bm;
        }
        int width = bm.getWidth();
        float height = bm.getHeight() * scale;
        Matrix matrix = new Matrix();
        matrix.postScale(scale, scale, 0.0f, 0.0f);
        int i = (int) (width * scale);
        int i2 = (int) height;
        Bitmap.Config config = bm.getConfig();
        if (config == null) {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        new Canvas(bitmapCreateBitmap).drawBitmap(bm, matrix, new Paint());
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "bmpRet");
        return bitmapCreateBitmap;
    }

    @JvmStatic
    public static final Bitmap zoomBitmapTo(Bitmap bitmap, int targetWidth, int targetHeight) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return INSTANCE.zoomBitmapByScale(bitmap, INSTANCE.getZoomScale(targetWidth, targetHeight, bitmap.getWidth(), bitmap.getHeight()));
    }

    public static Bitmap zoomBitmapTo$default(Bitmap bitmap, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return zoomBitmapTo(bitmap, i, i2);
    }

    @JvmStatic
    public static final Bitmap zoomBitmapToMax(Bitmap bitmap, int maxWidth, int maxHeight) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        float zoomScale = INSTANCE.getZoomScale(maxWidth, maxHeight, bitmap.getWidth(), bitmap.getHeight());
        return zoomScale < 1.0f ? INSTANCE.zoomBitmapByScale(bitmap, zoomScale) : bitmap;
    }

    public static Bitmap zoomBitmapToMax$default(Bitmap bitmap, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return zoomBitmapToMax(bitmap, i, i2);
    }

    public final float getZoomScale(int targetWidth, int targetHeight, int width, int height) {
        if (targetWidth == width && targetHeight == height) {
            return 1.0f;
        }
        return RangesKt.coerceAtMost((targetWidth * 1.0f) / width, (targetHeight * 1.0f) / height);
    }
}
