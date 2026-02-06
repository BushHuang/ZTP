package com.xh.module.taskrewardstu.widget.ptc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ThumbnailUtils;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.xh.module.taskrewardstu.R;
import com.xh.xhcore.common.adaptation.TextViewAdaptationUtil;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.http.strategy.LogUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class BitmapUtils {
    private static final String MIXED_BITMAP = "mixedBitmap";
    public static TextPaint sPaint = new TextPaint(1);
    private static Canvas sCanvas = new Canvas();
    private static Matrix sMatrix = new Matrix();
    public static int SQUARE_INDEX_WIDTH = 28;
    public static int SQUARE_INDEX_HEIGHT = 28;
    private static final String LATEX_TAG = Build.MODEL + "_latex";

    private BitmapUtils() {
    }

    public static Bitmap compressImage(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        int i = 100;
        while (byteArrayOutputStream.toByteArray().length / 1024 > 100) {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            i -= 10;
        }
        return BitmapFactory.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, null);
    }

    public static void compressImage(File file) throws IOException {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 80;
        bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        while (byteArrayOutputStream.toByteArray().length / 1024 > 200 && i > 0) {
            byteArrayOutputStream.reset();
            i -= 10;
            bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.close();
            byteArrayOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Drawable convertBitmap2Drawable(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(XhBaseApplication.getXhBaseApplication().getResources(), bitmap);
        if (bitmap != null) {
            bitmapDrawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
        return bitmapDrawable;
    }

    public static Bitmap createRecIndexBitmap(Context context, int i, int i2, String str) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        if (bitmapDecodeResource == null) {
            return null;
        }
        sMatrix.reset();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), bitmapDecodeResource.getConfig());
        sCanvas.setBitmap(bitmapCreateBitmap);
        sPaint.setColor(i2);
        sPaint.setTextSize(context.getResources().getDimensionPixelSize(R.dimen.dp_18));
        if (!TextUtils.isEmpty(str)) {
            float fMeasureText = sPaint.measureText(str, 0, str.length());
            float fDescent = sPaint.descent() - sPaint.ascent();
            sCanvas.drawBitmap(bitmapDecodeResource, sMatrix, sPaint);
            sCanvas.drawText(str, 0, str.length(), (r0 >> 1) - (fMeasureText / 2.0f), ((r1 >> 1) - sPaint.descent()) + (fDescent / 2.0f), (Paint) sPaint);
        }
        if (!bitmapDecodeResource.isRecycled()) {
            bitmapDecodeResource.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static Drawable createSquareIndexDrawable(int i, int i2, String str, float f, float f2) {
        return convertBitmap2Drawable(scaleMixedBitmap(createRecIndexBitmap(XhBaseApplication.getXhBaseApplication(), i, i2, str), f, f2, SQUARE_INDEX_WIDTH, SQUARE_INDEX_HEIGHT));
    }

    public static Bitmap getBitmapFromView(View view) {
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap getImageThumbnail(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i3 = options.outHeight;
        int i4 = options.outWidth / i;
        int i5 = i3 / i2;
        if (i4 >= i5) {
            i4 = i5;
        }
        options.inSampleSize = i4 > 0 ? i4 : 1;
        options.inJustDecodeBounds = false;
        return ThumbnailUtils.extractThumbnail(BitmapFactory.decodeFile(str, options), i, i2, 2);
    }

    public static int getWindowHeight() {
        return ((WindowManager) XhBaseApplication.getXhBaseApplication().getSystemService("window")).getDefaultDisplay().getHeight();
    }

    public static int getWindowWidth() {
        return ((WindowManager) XhBaseApplication.getXhBaseApplication().getSystemService("window")).getDefaultDisplay().getWidth();
    }

    private Bitmap getimage(String str) {
        int i;
        float f;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 > i3 && i2 > 480.0f) {
            f = options.outWidth / 480.0f;
        } else {
            if (i2 >= i3 || i3 <= 800.0f) {
                i = 1;
                options.inSampleSize = i > 0 ? i : 1;
                return compressImage(BitmapFactory.decodeFile(str, options));
            }
            f = options.outHeight / 800.0f;
        }
        i = (int) f;
        options.inSampleSize = i > 0 ? i : 1;
        return compressImage(BitmapFactory.decodeFile(str, options));
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, float f, float f2) {
        if (bitmap == null) {
            return null;
        }
        if (f == 1.0f && f2 == 1.0f) {
            return bitmap;
        }
        sMatrix.reset();
        sMatrix.postScale(f, f2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), sMatrix, true);
        if (bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap scaleMixedBitmap(Bitmap bitmap, float f, float f2, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        LogUtils.i("mixedBitmap", "源bitmap = [" + bitmap.getWidth() + "_" + bitmap.getHeight() + "], sx = [" + f + "], sy = [" + f2 + "], designWidth = [" + i + "], designHeight = [" + i2 + "]");
        if (TextViewAdaptationUtil.isNoteCreatedNewVersion()) {
            float fDpSpToPxForcePrecision = TextViewAdaptationUtil.dpSpToPxForcePrecision(i);
            f = (fDpSpToPxForcePrecision * f) / bitmap.getWidth();
            f2 = (TextViewAdaptationUtil.dpSpToPxForcePrecision(i2) * f2) / bitmap.getHeight();
        }
        Bitmap bitmapScaleBitmap = scaleBitmap(bitmap, f, f2);
        LogUtils.i("mixedBitmap", "mixed_bitmap = [" + bitmapScaleBitmap.getWidth() + "_" + bitmapScaleBitmap.getHeight() + "], sx = [" + f + "], sy = [" + f2 + "], designWidth = [" + i + "], designHeight = [" + i2 + "]");
        return bitmapScaleBitmap;
    }

    public static Bitmap small(Bitmap bitmap, float f) {
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}
