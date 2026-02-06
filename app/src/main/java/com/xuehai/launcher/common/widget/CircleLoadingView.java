package com.xuehai.launcher.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.component.R;

@Deprecated
public class CircleLoadingView extends View {
    private static final int MAX = 100;
    public static final int TYPE_ARC = 1;
    public static final int TYPE_ROUND_RECT = 2;
    private int animationType;
    private final float mAnimationDuration;
    private int mAnimationState;
    private final Paint mArcPaint;
    private float mCenterX;
    private float mCenterY;
    private final Paint mCirclePaint;
    private int mCircleRadius;
    private float mCircleRadiusMax;
    private float mCircleStep;
    private int mCircleStrokeSize;
    private final Paint mGrayPaint;
    private final Paint mNormalPaint;
    private Bitmap mOriginBitmap;
    private int mPercent;
    private Bitmap mResult;
    private final Paint mRingPaint;
    private int mRingRadius;
    private final Paint mTestPaint;

    public CircleLoadingView(Context context) {
        this(context, null);
    }

    public CircleLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.animationType = 1;
        this.mTestPaint = new Paint(1);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(0.382f, 0.382f, 0.382f, 1.0f);
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        Paint paint = new Paint(1);
        this.mGrayPaint = paint;
        paint.setColorFilter(colorMatrixColorFilter);
        this.mArcPaint = new Paint(1);
        this.mRingPaint = new Paint(1);
        this.mCirclePaint = new Paint(1);
        this.mNormalPaint = new Paint(1);
        this.mAnimationState = 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleLoadingView);
        try {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.CircleLoadingView_cl_src);
            this.mCircleRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CircleLoadingView_cl_circleRadius, -1);
            this.mAnimationDuration = typedArrayObtainStyledAttributes.getFloat(R.styleable.CircleLoadingView_cl_fillAnimationDuration, 800.0f);
            this.mCircleStrokeSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CircleLoadingView_cl_circleStrokeSize, -1);
            if (drawable instanceof BitmapDrawable) {
                this.mOriginBitmap = ((BitmapDrawable) drawable).getBitmap();
                initRect();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private int dp2px(float f) {
        return DisplayUtil.dp2px(getContext(), f);
    }

    private void drawProcess(Canvas canvas, int i) {
        if (i == 0) {
            canvas.drawBitmap(this.mResult, 0.0f, 0.0f, this.mGrayPaint);
            return;
        }
        if (i < 100) {
            canvas.drawBitmap(this.mResult, 0.0f, 0.0f, this.mGrayPaint);
            realDraw(canvas, i);
            if (this.mAnimationState == 2) {
                this.mAnimationState = 0;
                return;
            }
            return;
        }
        if (i == 100 && this.mAnimationState == 0) {
            canvas.drawBitmap(this.mResult, 0.0f, 0.0f, this.mGrayPaint);
            canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mCirclePaint);
            this.mCircleRadius = (int) (this.mCircleRadius + this.mCircleStep);
            this.mAnimationState = 1;
            postInvalidateDelayed(100L);
            return;
        }
        if (this.mAnimationState != 1) {
            canvas.drawBitmap(this.mResult, 0.0f, 0.0f, this.mNormalPaint);
            return;
        }
        canvas.drawBitmap(this.mResult, 0.0f, 0.0f, this.mGrayPaint);
        canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mCirclePaint);
        int i2 = (int) (this.mCircleRadius + this.mCircleStep);
        this.mCircleRadius = i2;
        if (i2 < this.mCircleRadiusMax) {
            postInvalidateDelayed(25L);
        } else {
            this.mAnimationState = 2;
            this.mCircleRadius = this.mRingRadius;
        }
    }

    private void initRect() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0 || measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        int i = this.mCircleRadius;
        if (i < 0) {
            int i2 = measuredWidth / 4;
            this.mRingRadius = i2;
            this.mCircleRadius = i2;
        } else {
            this.mRingRadius = i;
        }
        this.mResult = Bitmap.createScaledBitmap(this.mOriginBitmap, measuredWidth, measuredHeight, true);
        this.mRingPaint.setStyle(Paint.Style.STROKE);
        if (this.mCircleStrokeSize < 0) {
            this.mCircleStrokeSize = measuredWidth / 36;
        }
        this.mRingPaint.setStrokeWidth(this.mCircleStrokeSize);
        this.mTestPaint.setStyle(Paint.Style.STROKE);
        this.mTestPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mTestPaint.setStrokeWidth(dp2px(3.0f));
        double d = measuredWidth;
        double d2 = measuredHeight;
        float fSqrt = ((float) Math.sqrt((d * d) + (d2 * d2))) / 2.0f;
        this.mCircleRadiusMax = fSqrt;
        this.mCircleStep = (fSqrt - this.mCircleRadius) / (this.mAnimationDuration / 25.0f);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, this.mOriginBitmap.getWidth(), this.mOriginBitmap.getHeight()), new RectF(0.0f, 0.0f, getWidth(), getHeight()), Matrix.ScaleToFit.CENTER);
        BitmapShader bitmapShader = new BitmapShader(this.mOriginBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        bitmapShader.setLocalMatrix(matrix);
        this.mArcPaint.setShader(bitmapShader);
        this.mRingPaint.setShader(bitmapShader);
        this.mCirclePaint.setShader(bitmapShader);
    }

    private void realDraw(Canvas canvas, int i) {
        int i2 = this.animationType;
        if (i2 == 1) {
            canvas.drawCircle(dp2px(36.0f), dp2px(26.0f), dp2px(16.0f), this.mRingPaint);
            canvas.drawArc(new RectF(dp2px(20.0f), dp2px(10.0f), dp2px(52.0f), dp2px(42.0f)), -90.0f, (float) (((i * 1.0f) / 100.0f) * 360.0d), true, this.mArcPaint);
        } else {
            if (i2 != 2) {
                return;
            }
            RectF rectF = new RectF(dp2px(21.0f), dp2px(11.0f), dp2px(51.0f), dp2px(41.0f));
            this.mTestPaint.setColor(getResources().getColor(R.color.black_dark));
            canvas.drawArc(rectF, 0.0f, 360.0f, false, this.mTestPaint);
            this.mTestPaint.setColor(-1);
            canvas.drawArc(rectF, -90.0f, (float) (((i * 1.0f) / 100.0f) * 360.0d), false, this.mTestPaint);
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (this.mOriginBitmap == null) {
            return;
        }
        int i = this.mPercent;
        int iSave = canvas.save();
        drawProcess(canvas, i);
        canvas.restoreToCount(iSave);
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        if (this.mResult != null) {
            this.mResult = null;
        }
        if (this.mOriginBitmap != null) {
            initRect();
        }
    }

    public void setAnimationType(int i) {
        this.animationType = i;
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.mOriginBitmap = bitmap;
        initRect();
    }

    public void setPercent(int i) {
        if (this.mPercent != i) {
            this.mPercent = i;
            postInvalidate();
        }
    }
}
