package com.oneday.text.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.oneday.text.PowerTextCore;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.scilab.forge.jlatexmath.core.AjLatexMath;
import org.scilab.forge.jlatexmath.core.Insets;
import org.scilab.forge.jlatexmath.core.TeXFormula;
import org.scilab.forge.jlatexmath.core.TeXFormula.TeXIconBuilder;
import org.scilab.forge.jlatexmath.core.TeXIcon;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0004J\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ.\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\bJ.\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rJ\u0010\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\u0018\u001a\u00020\u000fJ\"\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rJ&\u0010\u0019\u001a\u00020\u000b2\b\b\u0001\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\rH\u0007J<\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\rJT\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\u00042\b\b\u0001\u0010\u001c\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\r2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010'\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rJ8\u0010(\u001a\u0004\u0018\u00010\b2\b\u0010)\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/oneday/text/utils/ImgUtils;", "", "()V", "LATEX_TAG", "", "sMatrix", "Landroid/graphics/Matrix;", "convertBase64ToBitmap", "Landroid/graphics/Bitmap;", "base64", "convertBase64ToDrawable", "Landroid/graphics/drawable/Drawable;", "scale", "", "validateWidth", "", "validateHeight", "sx", "sy", "convertBitmap2Drawable", "bitmap", "convertBitmapToBase64", "convertBitmapToDrawable", "createBitmap", "imgRes", "createDrawable", "latex2Bitmap", "latex", "color", "bgColor", "designSize", "typeFace", "Landroid/graphics/Typeface;", "density", "latexSize", "widthScale", "heightScale", "insets", "Lorg/scilab/forge/jlatexmath/core/Insets;", "scaleBitmap", "validate", "rawBmp", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class ImgUtils {
    public static final ImgUtils INSTANCE = new ImgUtils();
    private static final String LATEX_TAG = Build.MODEL + "_latex";
    private static final Matrix sMatrix = new Matrix();

    private ImgUtils() {
    }

    public static Drawable createDrawable$default(ImgUtils imgUtils, int i, float f, float f2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        return imgUtils.createDrawable(i, f, f2);
    }

    public static Bitmap validate$default(ImgUtils imgUtils, Bitmap bitmap, int i, int i2, float f, float f2, int i3, Object obj) {
        return imgUtils.validate(bitmap, i, i2, (i3 & 8) != 0 ? 1.0f : f, (i3 & 16) != 0 ? 1.0f : f2);
    }

    public final Bitmap convertBase64ToBitmap(String base64) {
        Intrinsics.checkParameterIsNotNull(base64, "base64");
        if (TextUtils.isEmpty(base64)) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(base64, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Drawable convertBase64ToDrawable(String base64, float scale) {
        Intrinsics.checkParameterIsNotNull(base64, "base64");
        Bitmap bitmapConvertBase64ToBitmap = convertBase64ToBitmap(base64);
        if (bitmapConvertBase64ToBitmap != null) {
            return convertBitmap2Drawable(scaleBitmap(bitmapConvertBase64ToBitmap, scale));
        }
        return null;
    }

    public final Drawable convertBase64ToDrawable(String base64, int validateWidth, int validateHeight) {
        Intrinsics.checkParameterIsNotNull(base64, "base64");
        return convertBitmap2Drawable(validate$default(this, convertBase64ToBitmap(base64), validateWidth, validateHeight, 0.0f, 0.0f, 24, null));
    }

    public final Drawable convertBase64ToDrawable(String base64, int validateWidth, int validateHeight, float sx, float sy) {
        Intrinsics.checkParameterIsNotNull(base64, "base64");
        return convertBitmap2Drawable(validate(convertBase64ToBitmap(base64), validateWidth, validateHeight, sx, sy));
    }

    public final Drawable convertBitmap2Drawable(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(PowerTextCore.INSTANCE.getContext().getResources(), bitmap);
        if (bitmap != null) {
            bitmapDrawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
        return bitmapDrawable;
    }

    public final String convertBitmapToBase64(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    public final Drawable convertBitmapToDrawable(Bitmap bitmap, int validateWidth, int validateHeight, float sx, float sy) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        return convertBitmap2Drawable(validate(bitmap, validateWidth, validateHeight, sx, sy));
    }

    public final Bitmap createBitmap(int imgRes) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(PowerTextCore.INSTANCE.getContext().getResources(), imgRes);
        Intrinsics.checkExpressionValueIsNotNull(bitmapDecodeResource, "BitmapFactory.decodeReso…text().resources, imgRes)");
        return bitmapDecodeResource;
    }

    public final Bitmap createBitmap(int imgRes, float sx, float sy) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(PowerTextCore.INSTANCE.getContext().getResources(), imgRes);
        Intrinsics.checkExpressionValueIsNotNull(bitmapDecodeResource, "BitmapFactory.decodeReso…text().resources, imgRes)");
        return scaleBitmap(bitmapDecodeResource, sx, sy);
    }

    public final Drawable createDrawable(int i) {
        return createDrawable$default(this, i, 0.0f, 0.0f, 6, null);
    }

    public final Drawable createDrawable(int i, float f) {
        return createDrawable$default(this, i, f, 0.0f, 4, null);
    }

    public final Drawable createDrawable(int imgRes, float sx, float sy) {
        return convertBitmap2Drawable(scaleBitmap(createBitmap(imgRes), sx, sy));
    }

    public final Bitmap latex2Bitmap(String latex, int color, int bgColor, float latexSize, float widthScale, float heightScale, Typeface typeFace, float density, Insets insets) {
        Intrinsics.checkParameterIsNotNull(latex, "latex");
        Intrinsics.checkParameterIsNotNull(typeFace, "typeFace");
        Intrinsics.checkParameterIsNotNull(insets, "insets");
        Paint paint = AjLatexMath.getPaint();
        Intrinsics.checkExpressionValueIsNotNull(paint, "latexPaint");
        paint.setColor(color);
        paint.setTypeface(typeFace);
        TeXIcon teXIconBuild = TeXFormula.getPartialTeXFormula(latex).new TeXIconBuilder().setStyle(0).setPixelSize(latexSize / density).setWidth(9, 100.0f, 0).setIsMaxWidth(true).setInterLineSpacing(9, 5.0f).build();
        Intrinsics.checkExpressionValueIsNotNull(teXIconBuild, "icon");
        teXIconBuild.setInsets(insets);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(SizeUtils.INSTANCE.oddIntToUpperEven(teXIconBuild.getIconWidth() * widthScale), SizeUtils.INSTANCE.oddIntToUpperEven(teXIconBuild.getIconHeight() * heightScale), Bitmap.Config.ARGB_4444);
        if (bitmapCreateBitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(bgColor);
        teXIconBuild.paintIcon(canvas, 0, 0);
        Bitmap bitmapScaleBitmap = scaleBitmap(bitmapCreateBitmap, density);
        Log.i(LATEX_TAG, "latex = [" + latex + "]; width = [" + bitmapScaleBitmap.getWidth() + "]; height = [" + bitmapScaleBitmap.getHeight() + "]");
        return bitmapScaleBitmap;
    }

    public final Bitmap latex2Bitmap(String latex, int color, int bgColor, float designSize, Typeface typeFace, float density) {
        Intrinsics.checkParameterIsNotNull(latex, "latex");
        Intrinsics.checkParameterIsNotNull(typeFace, "typeFace");
        return latex2Bitmap(latex, color, bgColor, designSize, 1.0f, 1.0f, typeFace, density, new Insets(5, 5, 5, 5));
    }

    public final Bitmap scaleBitmap(Bitmap bitmap, float scale) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        return scaleBitmap(bitmap, scale, scale);
    }

    public final Bitmap scaleBitmap(Bitmap bitmap, float sx, float sy) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        if ((sx == 1.0f && sy == 1.0f) || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return bitmap;
        }
        sMatrix.reset();
        sMatrix.postScale(sx, sy);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), sMatrix, true);
        if (bitmap.isRecycled()) {
            bitmap.recycle();
        }
        Intrinsics.checkExpressionValueIsNotNull(bitmapCreateBitmap, "destBitmap");
        return bitmapCreateBitmap;
    }

    public final Bitmap validate(Bitmap bitmap, int i, int i2) {
        return validate$default(this, bitmap, i, i2, 0.0f, 0.0f, 24, null);
    }

    public final Bitmap validate(Bitmap bitmap, int i, int i2, float f) {
        return validate$default(this, bitmap, i, i2, f, 0.0f, 16, null);
    }

    public final Bitmap validate(Bitmap rawBmp, int validateWidth, int validateHeight, float sx, float sy) {
        if (rawBmp == null) {
            return null;
        }
        return (validateWidth == -1 || validateHeight == -1) ? scaleBitmap(rawBmp, sx, sy) : scaleBitmap(rawBmp, (validateWidth * sx) / rawBmp.getWidth(), (validateHeight * sy) / rawBmp.getHeight());
    }
}
