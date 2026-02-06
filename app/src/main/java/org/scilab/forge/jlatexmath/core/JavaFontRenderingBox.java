package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;

public class JavaFontRenderingBox extends Box {
    private static final String TAG = JavaFontRenderingBox.class.getSimpleName();
    private static Typeface sTypeface = Typeface.DEFAULT;
    private Paint mPaint = new Paint(7);
    private float mSizeScale;
    private String mText;

    public JavaFontRenderingBox(String str, float f, DefaultTeXFont defaultTeXFont) {
        if (defaultTeXFont == null) {
            return;
        }
        this.mText = str;
        this.mSizeScale = f / defaultTeXFont.getSize();
        this.mPaint.setTextSize(defaultTeXFont.getPixelSize());
        this.width = this.mPaint.measureText(str, 0, str.length()) * this.mSizeScale;
        this.mPaint.getTextBounds(str, 0, str.length(), new Rect());
        this.height = r4.height() * this.mSizeScale;
    }

    public static void setFont(String str) {
        sTypeface = Typeface.createFromAsset(AjLatexMath.getAssetManager(), str);
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        drawDebug(canvas, f, f2);
        this.mPaint.setStrokeWidth(0.0f);
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaint.setTypeface(sTypeface);
        canvas.save();
        canvas.translate(f, f2);
        float f3 = this.mSizeScale;
        canvas.scale(f3, f3);
        canvas.drawText(this.mText, 0.0f, 0.0f, this.mPaint);
        canvas.restore();
    }

    @Override
    public int getLastFontId() {
        return 0;
    }
}
