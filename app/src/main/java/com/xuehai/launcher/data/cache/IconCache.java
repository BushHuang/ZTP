package com.xuehai.launcher.data.cache;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.util.LruCache;
import androidx.core.content.res.ResourcesCompat;
import com.bumptech.glide.Glide;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.BitmapUtil;
import com.zaze.utils.DisplayUtil;
import com.zaze.utils.FileUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002J$\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nJ\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0007J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0005H\u0007J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\nJ\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\"\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\nJ\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0005H\u0007J\u001a\u0010%\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010(\u001a\u00020)J\u001c\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010+\u001a\u00020 H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/data/cache/IconCache;", "", "()V", "BITMAP_CACHE", "Landroid/util/LruCache;", "", "Landroid/graphics/Bitmap;", "buildBitmapOptions", "Landroid/graphics/BitmapFactory$Options;", "width", "", "height", "buildMediaIcon", "path", "drawable2Bitmap", "drawable", "Landroid/graphics/drawable/Drawable;", "bmpSize", "evictAll", "", "getAppIconCache", "packageName", "getFullResIcon", "resources", "Landroid/content/res/Resources;", "iconId", "density", "innerRound", "bitmap", "loadIconByGlide", "iconUrl", "widthDp", "", "heightDp", "makeIconBitmap", "outRound", "removeAppIconCache", "saveAppIconCache", "bmp", "toRoundBitmap", "inner", "", "toRoundRectBitmap", "radius", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class IconCache {
    public static final IconCache INSTANCE = new IconCache();
    private static final LruCache<String, Bitmap> BITMAP_CACHE = new LruCache<>(30);

    private IconCache() {
    }

    private final BitmapFactory.Options buildBitmapOptions(int width, int height) {
        BitmapFactory.Options optionsBuildBitmapOptions = BitmapUtil.INSTANCE.buildBitmapOptions(width, height);
        optionsBuildBitmapOptions.inJustDecodeBounds = false;
        return optionsBuildBitmapOptions;
    }

    static BitmapFactory.Options buildBitmapOptions$default(IconCache iconCache, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        return iconCache.buildBitmapOptions(i, i2);
    }

    public static Bitmap buildMediaIcon$default(IconCache iconCache, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = -1;
        }
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        return iconCache.buildMediaIcon(str, i, i2);
    }

    private final Bitmap drawable2Bitmap(Drawable drawable, int bmpSize) {
        int i;
        int i2;
        Canvas canvas = new Canvas();
        Rect rect = new Rect();
        if (drawable == null) {
            return null;
        }
        if (bmpSize > 0 && bmpSize > 0) {
            if (drawable instanceof PaintDrawable) {
                PaintDrawable paintDrawable = (PaintDrawable) drawable;
                paintDrawable.setIntrinsicWidth(bmpSize);
                paintDrawable.setIntrinsicHeight(bmpSize);
            } else if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getBitmap().getDensity() == 0) {
                    bitmapDrawable.setTargetDensity(DisplayUtil.getMetrics());
                }
            }
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            i = bmpSize;
            i2 = i;
        } else {
            float f = (intrinsicWidth * 1.0f) / intrinsicHeight;
            if (intrinsicWidth > intrinsicHeight) {
                i2 = (int) (bmpSize / f);
                i = bmpSize;
            } else if (intrinsicHeight > intrinsicWidth) {
                i = (int) (bmpSize * f);
                i2 = bmpSize;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bmpSize, bmpSize, Bitmap.Config.ARGB_8888);
        int i3 = (bmpSize - i) / 2;
        int i4 = (bmpSize - i2) / 2;
        canvas.setBitmap(bitmapCreateBitmap);
        rect.set(drawable.getBounds());
        drawable.setBounds(i3, i4, i + i3, i2 + i4);
        drawable.draw(canvas);
        drawable.setBounds(rect);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    @JvmStatic
    public static final void evictAll() {
        BITMAP_CACHE.evictAll();
    }

    @JvmStatic
    public static final Bitmap getAppIconCache(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return BITMAP_CACHE.get(packageName);
    }

    public static Drawable getFullResIcon$default(IconCache iconCache, Resources resources, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        return iconCache.getFullResIcon(resources, i, i2);
    }

    private final Bitmap innerRound(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Paint paint = new Paint(1);
        float width = bitmap.getWidth() / 2.0f;
        float width2 = bitmap.getWidth() / 2.0f;
        MyLog.i("[Lc]::", "toRoundBitmap bm : " + bitmapCreateBitmap.getWidth() + ", " + bitmapCreateBitmap.getHeight() + " ->" + (2 * width) + ' ');
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawCircle(width2, bitmap.getHeight() / 2.0f, width, paint);
        paint.reset();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "bm");
        return bitmapCreateBitmap;
    }

    private final Bitmap outRound(Bitmap bitmap) {
        int iHypot = (int) Math.hypot(bitmap.getWidth(), bitmap.getHeight());
        float f = iHypot / 2.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iHypot, iHypot, Bitmap.Config.ARGB_8888);
        MyLog.i("[Lc]::", "toRoundBitmap bm : " + bitmap.getWidth() + ", " + bitmap.getHeight() + " -> " + iHypot);
        Paint paint = new Paint(1);
        paint.setColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawCircle(f, f, f, paint);
        paint.reset();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, ((float) (iHypot - bitmap.getWidth())) / 2.0f, ((float) (iHypot - bitmap.getHeight())) / 2.0f, (Paint) null);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "bm");
        return bitmapCreateBitmap;
    }

    @JvmStatic
    public static final void removeAppIconCache(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        BITMAP_CACHE.remove(packageName);
    }

    @JvmStatic
    public static final void saveAppIconCache(String packageName, Bitmap bmp) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (bmp == null) {
            return;
        }
        BITMAP_CACHE.put(packageName, bmp);
    }

    public static Bitmap toRoundBitmap$default(IconCache iconCache, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return iconCache.toRoundBitmap(bitmap, z);
    }

    @JvmStatic
    public static final Bitmap toRoundRectBitmap(Bitmap bitmap, float radius) {
        if (bitmap == null) {
            return null;
        }
        MyLog.i("[Lc]::", "toRoundRectBitmap bm : " + bitmap.getWidth() + ", " + bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Paint paint = new Paint(1);
        paint.setColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, ((float) bitmap.getWidth()) * 1.0f, ((float) bitmap.getHeight()) * 1.0f), radius, radius, paint);
        paint.reset();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, new Matrix(), paint);
        return bitmapCreateBitmap;
    }

    public final Bitmap buildMediaIcon(String path, int width, int height) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!FileUtil.exists(path)) {
            return null;
        }
        try {
            return BitmapFactory.decodeFile(path, buildBitmapOptions(width, height));
        } catch (Throwable th) {
            MyLog.w("Debug[ZZ]", "error media : " + path, th);
            return (Bitmap) null;
        }
    }

    public final Drawable getFullResIcon(Resources resources, int iconId, int density) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        try {
            return density > 0 ? ResourcesCompat.getDrawable(resources, iconId, null) : ResourcesCompat.getDrawableForDensity(resources, iconId, density, null);
        } catch (Resources.NotFoundException e) {
            MyLog.w("[Lc]::Error", "getFullResIcon", e);
            return (Drawable) null;
        }
    }

    public final Bitmap loadIconByGlide(String iconUrl, float widthDp, float heightDp) {
        String str = iconUrl;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            BaseApplication companion = BaseApplication.INSTANCE.getInstance();
            return Glide.with(companion).load(iconUrl).asBitmap().centerCrop().into(com.xh.view.util.DisplayUtil.dp2px(companion, widthDp), com.xh.view.util.DisplayUtil.dp2px(companion, heightDp)).get();
        } catch (Exception e) {
            MyLog.w("[Lc]::Error", "loadIconByGlide error", e);
            return (Bitmap) null;
        }
    }

    public final Bitmap makeIconBitmap(Drawable drawable, int bmpSize) {
        return drawable2Bitmap(drawable, bmpSize);
    }

    public final Bitmap toRoundBitmap(Bitmap bitmap, boolean inner) {
        if (bitmap == null) {
            return null;
        }
        return inner ? innerRound(bitmap) : outRound(bitmap);
    }
}
