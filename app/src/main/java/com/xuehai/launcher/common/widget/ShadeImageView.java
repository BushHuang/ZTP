package com.xuehai.launcher.common.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.xh.xhcore.common.util.XHConvertUtil;
import com.xuehai.launcher.component.MyLog;

public class ShadeImageView extends AppCompatImageView {
    private Bitmap coverBitmap;
    private Paint mGrayPaint;
    private boolean showShade;

    public ShadeImageView(Context context) {
        super(context);
        this.showShade = false;
        this.coverBitmap = null;
        init();
    }

    public ShadeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.showShade = false;
        this.coverBitmap = null;
        init();
    }

    public ShadeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.showShade = false;
        this.coverBitmap = null;
        init();
    }

    private void drawShaderDrawable(Canvas canvas) {
        Bitmap bitmapDrawable2Bitmap;
        if (this.coverBitmap == null && (bitmapDrawable2Bitmap = XHConvertUtil.drawable2Bitmap(getDrawable())) != null) {
            this.coverBitmap = Bitmap.createScaledBitmap(bitmapDrawable2Bitmap, getWidth(), getHeight(), true);
        }
        canvas.drawBitmap(this.coverBitmap, 0.0f, 0.0f, this.mGrayPaint);
    }

    private void init() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(0.382f, 0.382f, 0.382f, 1.0f);
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        Paint paint = new Paint(1);
        this.mGrayPaint = paint;
        paint.setColorFilter(colorMatrixColorFilter);
        this.mGrayPaint.setColor(-16777216);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (this.showShade) {
            drawShaderDrawable(canvas);
        } else {
            super.onDraw(canvas);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        MyLog.d("[Lc]::Debug", "OnTouchEvent ： action = " + action);
        if (action == 0) {
            this.showShade = true;
        } else if (action == 1 || action == 3) {
            this.showShade = false;
        }
        invalidate();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public boolean performClick() {
        return super.performClick();
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.coverBitmap = null;
    }

    public void setTouchStatus(boolean z) {
        this.showShade = z;
        invalidate();
    }
}
