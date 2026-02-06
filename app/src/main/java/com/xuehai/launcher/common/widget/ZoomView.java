package com.xuehai.launcher.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.xuehai.launcher.component.R;

public class ZoomView extends View {
    boolean isDownPull;
    Path mLinePath;
    Paint mPaint;
    Path mPath;

    public ZoomView(Context context) {
        this(context, null);
    }

    public ZoomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public ZoomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ZoomView);
        this.isDownPull = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ZoomView_zm_is_down, this.isDownPull);
        typedArrayObtainStyledAttributes.recycle();
        initPaint();
    }

    private void initPaint() {
        this.mLinePath = new Path();
        this.mPath = new Path();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setColor(Color.parseColor("#33FFFFFF"));
        this.mPaint.setAntiAlias(true);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        this.mPath.reset();
        this.mLinePath.reset();
        if (this.isDownPull) {
            this.mPath.lineTo(0.0f, 0.0f);
            this.mPath.quadTo(width / 2, height * 2, width, 0.0f);
            this.mPath.lineTo(0.0f, 0.0f);
            canvas.drawPath(this.mPath, this.mPaint);
            return;
        }
        float f = height;
        this.mPath.lineTo(0.0f, f);
        this.mPath.quadTo(width / 2, -height, width, f);
        this.mPath.lineTo(0.0f, f);
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
