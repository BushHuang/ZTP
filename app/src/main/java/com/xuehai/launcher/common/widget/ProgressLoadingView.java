package com.xuehai.launcher.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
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

public class ProgressLoadingView extends View {
    private static final int MAX = 100;
    private static final String TAG = "ProgressLoadingView";
    public static final int TYPE_ARC = 1;
    public static final int TYPE_SECTOR = 0;
    private int animationType;
    private int defaultColor;
    private final float mAnimationDuration;
    private int mAnimationState;
    private float mCenterX;
    private float mCenterY;
    private final Paint mCirclePaint;
    private int mCircleRadius;
    private float mCircleRadiusMax;
    private float mCircleStep;
    private final Paint mGrayPaint;
    private final Paint mNormalPaint;
    private Bitmap mOriginBitmap;
    private int mPercent;
    private Paint mProgressPaint;
    private RectF mRectF;
    private Bitmap mResult;
    private int mRingRadius;
    private int progressColor;

    public ProgressLoadingView(Context context) {
        this(context, null);
    }

    public ProgressLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCircleRadius = -1;
        this.progressColor = Color.parseColor("#A0AEBB");
        this.defaultColor = Color.parseColor("#FFFFFF");
        this.animationType = 1;
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(1.0f, 1.0f, 1.0f, 1.0f);
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        Paint paint = new Paint(1);
        this.mGrayPaint = paint;
        paint.setColorFilter(colorMatrixColorFilter);
        this.mCirclePaint = new Paint(1);
        this.mNormalPaint = new Paint(1);
        setAnimationType(0);
        this.mAnimationState = 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ProgressLoadingView);
        try {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ProgressLoadingView_pl_src);
            this.mAnimationDuration = typedArrayObtainStyledAttributes.getFloat(R.styleable.ProgressLoadingView_pl_fillAnimationDuration, 800.0f);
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
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        if (this.animationType == 1) {
            int iMax = Math.max((Math.min(measuredWidth, measuredHeight) / 2) - dp2px(2.0f), 0);
            this.mRingRadius = iMax;
            this.mCircleRadius = iMax;
        } else {
            int iMin = Math.min(measuredWidth, measuredHeight) / 2;
            this.mRingRadius = iMin;
            this.mCircleRadius = iMin;
        }
        this.mCenterX = measuredWidth / 2.0f;
        this.mCenterY = measuredHeight / 2.0f;
        this.mResult = Bitmap.createScaledBitmap(this.mOriginBitmap, measuredWidth, measuredHeight, true);
        float f = this.mCenterX;
        int i = this.mCircleRadius;
        float f2 = this.mCenterY;
        this.mRectF = new RectF(f - i, f2 - i, f + i, f2 + i);
        double d = measuredWidth;
        double d2 = measuredHeight;
        float fSqrt = ((float) Math.sqrt((d * d) + (d2 * d2))) / 2.0f;
        this.mCircleRadiusMax = fSqrt;
        this.mCircleStep = (fSqrt - this.mCircleRadius) / (this.mAnimationDuration / 25.0f);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, this.mOriginBitmap.getWidth(), this.mOriginBitmap.getHeight()), new RectF(0.0f, 0.0f, getWidth(), getHeight()), Matrix.ScaleToFit.CENTER);
        BitmapShader bitmapShader = new BitmapShader(this.mOriginBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        bitmapShader.setLocalMatrix(matrix);
        this.mCirclePaint.setShader(bitmapShader);
    }

    private void realDraw(Canvas canvas, int i) {
        this.mProgressPaint.setColor(this.defaultColor);
        int i2 = this.animationType;
        if (i2 == 0) {
            canvas.drawCircle(this.mCenterX, this.mCenterY, this.mRingRadius, this.mProgressPaint);
            this.mProgressPaint.setColor(this.progressColor);
            canvas.drawArc(this.mRectF, -90.0f, (float) (((i * 1.0f) / 100.0f) * 360.0d), true, this.mProgressPaint);
        } else {
            if (i2 != 1) {
                return;
            }
            canvas.drawArc(this.mRectF, 0.0f, 360.0f, false, this.mProgressPaint);
            this.mProgressPaint.setColor(this.progressColor);
            canvas.drawArc(this.mRectF, -90.0f, (float) (((i * 1.0f) / 100.0f) * 360.0d), false, this.mProgressPaint);
        }
    }

    public int getDefaultColor() {
        return this.defaultColor;
    }

    public int getProgressColor() {
        return this.progressColor;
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
        Paint paint = new Paint(1);
        if (this.animationType == 1) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(dp2px(2.0f));
        }
        paint.setColor(this.defaultColor);
        paint.setDither(true);
        paint.setAntiAlias(true);
        this.mProgressPaint = paint;
        initRect();
    }

    public void setDefaultColor(int i) {
        this.defaultColor = i;
    }

    public void setImageBitmap(Bitmap bitmap) {
        if (this.mOriginBitmap != bitmap) {
            this.mOriginBitmap = bitmap;
            initRect();
        }
    }

    public void setPercent(int i) {
        if (this.mPercent != i) {
            this.mPercent = i;
            postInvalidate();
        }
    }

    public void setProgressColor(int i) {
        this.progressColor = i;
    }
}
