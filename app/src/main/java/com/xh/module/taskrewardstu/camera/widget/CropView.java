package com.xh.module.taskrewardstu.camera.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.ImageView;
import me.pqpo.smartcropperlib.R;
import me.pqpo.smartcropperlib.SmartCropper;
import me.pqpo.smartcropperlib.utils.CropUtils;

public class CropView extends ImageView {
    private static final int DEFAULT_GUIDE_LINE_COLOR = -1;
    private static final float DEFAULT_GUIDE_LINE_WIDTH = 0.3f;
    private static final int DEFAULT_LINE_COLOR = -15416165;
    private static final float DEFAULT_LINE_WIDTH = 2.0f;
    private static final int DEFAULT_MAGNIFIER_CROSS_COLOR = -49023;
    private static final int DEFAULT_MASK_ALPHA = 86;
    private static final int DEFAULT_POINT_FILL_ALPHA = 175;
    private static final int DEFAULT_POINT_FILL_COLOR = -1;
    private static final float MAGNIFIER_BORDER_WIDTH = 1.0f;
    private static final float MAGNIFIER_CROSS_LINE_LENGTH = 3.0f;
    private static final float MAGNIFIER_CROSS_LINE_WIDTH = 0.8f;
    private static final float POINT_RADIUS = 10.0f;
    private static final int P_LB = 3;
    private static final int P_LT = 0;
    private static final int P_RB = 2;
    private static final int P_RT = 1;
    private static final String TAG = "CropImageView";
    private static final float TOUCH_POINT_CATCH_DISTANCE = 40.0f;
    private final int DEFAULT_HEIGHT;
    private final int DEFAULT_WIDTH;
    private int mActHeight;
    private int mActLeft;
    private int mActTop;
    private int mActWidth;
    boolean mAutoScanEnable;
    Point[] mCropPoints;
    private float mDensity;
    boolean mDragLimit;
    private Point mDraggingPoint;
    Point[] mEdgeMidPoints;
    int mGuideLineColor;
    private Paint mGuideLinePaint;
    float mGuideLineWidth;
    int mLineColor;
    private Paint mLinePaint;
    float mLineWidth;
    int mMagnifierCrossColor;
    private Paint mMagnifierCrossPaint;
    private ShapeDrawable mMagnifierDrawable;
    private Matrix mMagnifierMatrix;
    private Paint mMagnifierPaint;
    int mMaskAlpha;
    private Paint mMaskPaint;
    private Xfermode mMaskXfermode;
    private float[] mMatrixValue;
    int mPointColor;
    int mPointFillAlpha;
    int mPointFillColor;
    private Paint mPointFillPaint;
    private Path mPointLinePath;
    private Paint mPointPaint;
    float mPointWidth;
    private float mScaleX;
    private float mScaleY;
    boolean mShowEdgeMidPoint;
    boolean mShowGuideLine;
    boolean mShowMagnifier;
    private int maxHeight;
    private int maxWidth;

    static class AnonymousClass1 {
        static final int[] $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType;

        static {
            int[] iArr = new int[DragPointType.values().length];
            $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType = iArr;
            try {
                iArr[DragPointType.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[DragPointType.RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[DragPointType.RIGHT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[DragPointType.LEFT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[DragPointType.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[DragPointType.RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[DragPointType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[DragPointType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    enum DragPointType {
        LEFT_TOP,
        RIGHT_TOP,
        RIGHT_BOTTOM,
        LEFT_BOTTOM,
        TOP,
        RIGHT,
        BOTTOM,
        LEFT;

        public static boolean isEdgePoint(DragPointType dragPointType) {
            return dragPointType == TOP || dragPointType == RIGHT || dragPointType == BOTTOM || dragPointType == LEFT;
        }
    }

    public CropView(Context context) {
        this(context, null);
    }

    public CropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDraggingPoint = null;
        this.mMatrixValue = new float[9];
        this.mMaskXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.mPointLinePath = new Path();
        this.mMagnifierMatrix = new Matrix();
        this.mPointFillColor = -1;
        this.mPointFillAlpha = 175;
        this.mLineColor = -15416165;
        this.mMagnifierCrossColor = -49023;
        this.mGuideLineColor = -1;
        this.mMaskAlpha = 86;
        this.mShowGuideLine = true;
        this.mShowMagnifier = true;
        this.mShowEdgeMidPoint = true;
        this.mAutoScanEnable = false;
        this.mDragLimit = true;
        this.DEFAULT_WIDTH = 128;
        this.DEFAULT_HEIGHT = 128;
        this.maxWidth = 0;
        this.maxHeight = 0;
        ImageView.ScaleType scaleType = getScaleType();
        if (scaleType == ImageView.ScaleType.FIT_END || scaleType == ImageView.ScaleType.FIT_START || scaleType == ImageView.ScaleType.MATRIX) {
            throw new RuntimeException("Image in CropImageView must be in center");
        }
        this.mDensity = getResources().getDisplayMetrics().density;
        initAttrs(context, attributeSet);
        initPaints();
    }

    private void calibration(Point[] pointArr) {
        if (canMoveLeftTop(pointArr[0].x, pointArr[0].y, pointArr[0].x, pointArr[0].y) && canMoveRightTop(pointArr[1].x, pointArr[1].y, pointArr[1].x, pointArr[1].y) && canMoveRightBottom(pointArr[2].x, pointArr[2].y, pointArr[2].x, pointArr[2].y) && canMoveLeftBottom(pointArr[3].x, pointArr[3].y, pointArr[3].x, pointArr[3].y)) {
            return;
        }
        int i = (((pointArr[0].x + pointArr[1].x) + pointArr[2].x) + pointArr[3].x) / 4;
        int i2 = (((pointArr[0].y + pointArr[1].y) + pointArr[2].y) + pointArr[3].y) / 4;
        if (i < 64) {
            i = 64;
        } else {
            int i3 = this.maxWidth;
            if (i > i3 - 64) {
                i = i3 - 64;
            }
        }
        if (i2 < 64) {
            i2 = 64;
        } else {
            int i4 = this.maxHeight;
            if (i2 > i4 - 64) {
                i2 = i4 - 64;
            }
        }
        int i5 = i - 64;
        if (pointArr[0].x > i5) {
            pointArr[0].x = i5;
        }
        int i6 = i2 - 64;
        if (pointArr[0].y > i6) {
            pointArr[0].y = i6;
        }
        int i7 = i + 64;
        if (pointArr[1].x < i7) {
            pointArr[1].x = i7;
        }
        if (pointArr[1].y > i6) {
            pointArr[1].y = i6;
        }
        if (pointArr[2].x < i7) {
            pointArr[2].x = i7;
        }
        int i8 = i2 + 64;
        if (pointArr[2].y < i8) {
            pointArr[2].y = i8;
        }
        if (pointArr[3].x > i5) {
            pointArr[3].x = i5;
        }
        if (pointArr[3].y < i8) {
            pointArr[3].y = i8;
        }
    }

    private boolean canMoveLeftBottom(int i, int i2, int i3, int i4) {
        Point[] pointArr = this.mCropPoints;
        long jPointSideLine = pointSideLine(pointArr[0], pointArr[2], i, i2);
        Point[] pointArr2 = this.mCropPoints;
        if (jPointSideLine * pointSideLine(pointArr2[0], pointArr2[2], pointArr2[1]) > 0) {
            return false;
        }
        Point[] pointArr3 = this.mCropPoints;
        long jPointSideLine2 = pointSideLine(pointArr3[0], pointArr3[1], i, i2);
        Point[] pointArr4 = this.mCropPoints;
        if (jPointSideLine2 * pointSideLine(pointArr4[0], pointArr4[1], pointArr4[2]) < 0) {
            return false;
        }
        Point[] pointArr5 = this.mCropPoints;
        long jPointSideLine3 = pointSideLine(pointArr5[1], pointArr5[2], i, i2);
        Point[] pointArr6 = this.mCropPoints;
        if (jPointSideLine3 * pointSideLine(pointArr6[1], pointArr6[2], pointArr6[0]) < 0) {
            return false;
        }
        if (-1 != i3) {
            float f = i3;
            if (dp2px(128.0f) + f > this.mCropPoints[1].x || f + dp2px(128.0f) > this.mCropPoints[2].x) {
                return false;
            }
        }
        if (-1 != i4) {
            float f2 = i4;
            if (f2 - dp2px(128.0f) < this.mCropPoints[0].y || f2 - dp2px(128.0f) < this.mCropPoints[1].y) {
                return false;
            }
        }
        return true;
    }

    private boolean canMoveLeftTop(int i, int i2, int i3, int i4) {
        Point[] pointArr = this.mCropPoints;
        long jPointSideLine = pointSideLine(pointArr[1], pointArr[3], i, i2);
        Point[] pointArr2 = this.mCropPoints;
        if (jPointSideLine * pointSideLine(pointArr2[1], pointArr2[3], pointArr2[2]) > 0) {
            return false;
        }
        Point[] pointArr3 = this.mCropPoints;
        long jPointSideLine2 = pointSideLine(pointArr3[1], pointArr3[2], i, i2);
        Point[] pointArr4 = this.mCropPoints;
        if (jPointSideLine2 * pointSideLine(pointArr4[1], pointArr4[2], pointArr4[3]) < 0) {
            return false;
        }
        Point[] pointArr5 = this.mCropPoints;
        long jPointSideLine3 = pointSideLine(pointArr5[3], pointArr5[2], i, i2);
        Point[] pointArr6 = this.mCropPoints;
        if (jPointSideLine3 * pointSideLine(pointArr6[3], pointArr6[2], pointArr6[1]) < 0) {
            return false;
        }
        if (-1 != i3) {
            float f = i3;
            if (dp2px(128.0f) + f > this.mCropPoints[1].x || f + dp2px(128.0f) > this.mCropPoints[2].x) {
                return false;
            }
        }
        if (-1 != i4) {
            float f2 = i4;
            if (dp2px(128.0f) + f2 > this.mCropPoints[3].y || f2 + dp2px(128.0f) > this.mCropPoints[2].y) {
                return false;
            }
        }
        return true;
    }

    private boolean canMoveRightBottom(int i, int i2, int i3, int i4) {
        Point[] pointArr = this.mCropPoints;
        long jPointSideLine = pointSideLine(pointArr[1], pointArr[3], i, i2);
        Point[] pointArr2 = this.mCropPoints;
        if (jPointSideLine * pointSideLine(pointArr2[1], pointArr2[3], pointArr2[0]) > 0) {
            return false;
        }
        Point[] pointArr3 = this.mCropPoints;
        long jPointSideLine2 = pointSideLine(pointArr3[0], pointArr3[1], i, i2);
        Point[] pointArr4 = this.mCropPoints;
        if (jPointSideLine2 * pointSideLine(pointArr4[0], pointArr4[1], pointArr4[3]) < 0) {
            return false;
        }
        Point[] pointArr5 = this.mCropPoints;
        long jPointSideLine3 = pointSideLine(pointArr5[0], pointArr5[3], i, i2);
        Point[] pointArr6 = this.mCropPoints;
        if (jPointSideLine3 * pointSideLine(pointArr6[0], pointArr6[3], pointArr6[1]) < 0) {
            return false;
        }
        if (-1 != i3) {
            float f = i3;
            if (f - dp2px(128.0f) < this.mCropPoints[0].x || f - dp2px(128.0f) < this.mCropPoints[3].x) {
                return false;
            }
        }
        if (-1 != i4) {
            float f2 = i4;
            if (f2 - dp2px(128.0f) < this.mCropPoints[0].y || f2 - dp2px(128.0f) < this.mCropPoints[1].y) {
                return false;
            }
        }
        return true;
    }

    private boolean canMoveRightTop(int i, int i2, int i3, int i4) {
        Point[] pointArr = this.mCropPoints;
        long jPointSideLine = pointSideLine(pointArr[0], pointArr[2], i, i2);
        Point[] pointArr2 = this.mCropPoints;
        if (jPointSideLine * pointSideLine(pointArr2[0], pointArr2[2], pointArr2[3]) > 0) {
            return false;
        }
        Point[] pointArr3 = this.mCropPoints;
        long jPointSideLine2 = pointSideLine(pointArr3[0], pointArr3[3], i, i2);
        Point[] pointArr4 = this.mCropPoints;
        if (jPointSideLine2 * pointSideLine(pointArr4[0], pointArr4[3], pointArr4[2]) < 0) {
            return false;
        }
        Point[] pointArr5 = this.mCropPoints;
        long jPointSideLine3 = pointSideLine(pointArr5[3], pointArr5[2], i, i2);
        Point[] pointArr6 = this.mCropPoints;
        if (jPointSideLine3 * pointSideLine(pointArr6[3], pointArr6[2], pointArr6[0]) < 0) {
            return false;
        }
        if (-1 != i3) {
            float f = i3;
            if (f - dp2px(128.0f) < this.mCropPoints[0].x || f - dp2px(128.0f) < this.mCropPoints[3].x) {
                return false;
            }
        }
        if (-1 == i4) {
            return true;
        }
        float f2 = i4;
        return dp2px(128.0f) + f2 <= ((float) this.mCropPoints[3].y) && f2 + dp2px(128.0f) <= ((float) this.mCropPoints[2].y);
    }

    private float dp2px(float f) {
        return f * this.mDensity;
    }

    private void getDrawablePosition() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            getImageMatrix().getValues(this.mMatrixValue);
            float[] fArr = this.mMatrixValue;
            this.mScaleX = fArr[0];
            this.mScaleY = fArr[4];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.mActWidth = Math.round(intrinsicWidth * this.mScaleX);
            this.mActHeight = Math.round(intrinsicHeight * this.mScaleY);
            this.mActLeft = (getWidth() - this.mActWidth) / 2;
            this.mActTop = (getHeight() - this.mActHeight) / 2;
        }
    }

    private Point[] getFullImgCropPoints() {
        Point[] pointArr = new Point[4];
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            pointArr[0] = new Point(0, 0);
            pointArr[1] = new Point(intrinsicWidth, 0);
            pointArr[2] = new Point(intrinsicWidth, intrinsicHeight);
            pointArr[3] = new Point(0, intrinsicHeight);
        }
        return pointArr;
    }

    private Point getNearbyPoint(MotionEvent motionEvent) {
        if (checkPoints(this.mCropPoints)) {
            for (Point point : this.mCropPoints) {
                if (isTouchPoint(point, motionEvent)) {
                    return point;
                }
            }
        }
        if (!checkPoints(this.mEdgeMidPoints)) {
            return null;
        }
        for (Point point2 : this.mEdgeMidPoints) {
            if (isTouchPoint(point2, motionEvent)) {
                return point2;
            }
        }
        return null;
    }

    private DragPointType getPointType(Point point) {
        if (point == null) {
            return null;
        }
        int i = 0;
        if (checkPoints(this.mCropPoints)) {
            int i2 = 0;
            while (true) {
                Point[] pointArr = this.mCropPoints;
                if (i2 >= pointArr.length) {
                    break;
                }
                if (point == pointArr[i2]) {
                    return DragPointType.values()[i2];
                }
                i2++;
            }
        }
        if (checkPoints(this.mEdgeMidPoints)) {
            while (true) {
                Point[] pointArr2 = this.mEdgeMidPoints;
                if (i >= pointArr2.length) {
                    break;
                }
                if (point == pointArr2[i]) {
                    return DragPointType.values()[i + 4];
                }
                i++;
            }
        }
        return null;
    }

    private float getViewPointX(float f) {
        return (f * this.mScaleX) + this.mActLeft;
    }

    private float getViewPointX(Point point) {
        return getViewPointX(point.x);
    }

    private float getViewPointY(float f) {
        return (f * this.mScaleY) + this.mActTop;
    }

    private float getViewPointY(Point point) {
        return getViewPointY(point.y);
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CropImageView);
        this.mMaskAlpha = Math.min(Math.max(0, typedArrayObtainStyledAttributes.getInt(R.styleable.CropImageView_civMaskAlpha, 86)), 255);
        this.mShowGuideLine = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_civShowGuideLine, this.mShowGuideLine);
        this.mLineColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CropImageView_civLineColor, -15416165);
        this.mLineWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_civLineWidth, dp2px(2.0f));
        this.mPointColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CropImageView_civPointColor, -15416165);
        this.mPointWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_civPointWidth, dp2px(2.0f));
        this.mMagnifierCrossColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CropImageView_civMagnifierCrossColor, -49023);
        this.mShowMagnifier = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_civShowMagnifier, this.mShowMagnifier);
        this.mGuideLineWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_civGuideLineWidth, dp2px(0.3f));
        this.mGuideLineColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CropImageView_civGuideLineColor, -1);
        this.mPointFillColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CropImageView_civPointFillColor, -1);
        this.mShowEdgeMidPoint = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_civShowEdgeMidPoint, this.mShowEdgeMidPoint);
        this.mAutoScanEnable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_civAutoScanEnable, this.mAutoScanEnable);
        this.mPointFillAlpha = Math.min(Math.max(0, typedArrayObtainStyledAttributes.getInt(R.styleable.CropImageView_civPointFillAlpha, 175)), 255);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initMagnifier() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-16777216);
        Bitmap bitmap = getBitmap();
        int i = this.mActLeft;
        int i2 = this.mActTop;
        canvas.drawBitmap(bitmap, (Rect) null, new Rect(i, i2, this.mActWidth + i, this.mActHeight + i2), (Paint) null);
        canvas.save();
        BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        this.mMagnifierDrawable = shapeDrawable;
        shapeDrawable.getPaint().setShader(bitmapShader);
    }

    private void initPaints() {
        Paint paint = new Paint(1);
        this.mPointPaint = paint;
        paint.setColor(this.mPointColor);
        this.mPointPaint.setStrokeWidth(this.mPointWidth);
        this.mPointPaint.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.mPointFillPaint = paint2;
        paint2.setColor(this.mPointFillColor);
        this.mPointFillPaint.setStyle(Paint.Style.FILL);
        this.mPointFillPaint.setAlpha(this.mPointFillAlpha);
        Paint paint3 = new Paint(1);
        this.mLinePaint = paint3;
        paint3.setColor(this.mLineColor);
        this.mLinePaint.setStrokeWidth(this.mLineWidth);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        Paint paint4 = new Paint(1);
        this.mMaskPaint = paint4;
        paint4.setColor(-16777216);
        this.mMaskPaint.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint(1);
        this.mGuideLinePaint = paint5;
        paint5.setColor(this.mGuideLineColor);
        this.mGuideLinePaint.setStyle(Paint.Style.FILL);
        this.mGuideLinePaint.setStrokeWidth(this.mGuideLineWidth);
        Paint paint6 = new Paint(1);
        this.mMagnifierPaint = paint6;
        paint6.setColor(-1);
        this.mMagnifierPaint.setStyle(Paint.Style.FILL);
        Paint paint7 = new Paint(1);
        this.mMagnifierCrossPaint = paint7;
        paint7.setColor(this.mMagnifierCrossColor);
        this.mMagnifierCrossPaint.setStyle(Paint.Style.FILL);
        this.mMagnifierCrossPaint.setStrokeWidth(dp2px(0.8f));
    }

    private boolean isTouchPoint(Point point, MotionEvent motionEvent) {
        return Math.sqrt(Math.pow((double) (motionEvent.getX() - getViewPointX(point)), 2.0d) + Math.pow((double) (motionEvent.getY() - getViewPointY(point)), 2.0d)) < ((double) dp2px(40.0f));
    }

    private void moveEdge(DragPointType dragPointType, int i, int i2) {
        int i3 = AnonymousClass1.$SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[dragPointType.ordinal()];
        if (i3 == 5) {
            movePoint(this.mCropPoints[0], 0, i2);
            movePoint(this.mCropPoints[1], 0, i2);
            return;
        }
        if (i3 == 6) {
            movePoint(this.mCropPoints[1], i, 0);
            movePoint(this.mCropPoints[2], i, 0);
        } else if (i3 == 7) {
            movePoint(this.mCropPoints[3], 0, i2);
            movePoint(this.mCropPoints[2], 0, i2);
        } else {
            if (i3 != 8) {
                return;
            }
            movePoint(this.mCropPoints[0], i, 0);
            movePoint(this.mCropPoints[3], i, 0);
        }
    }

    private void movePoint(Point point, int i, int i2) {
        if (point == null) {
            return;
        }
        int i3 = point.x + i;
        int i4 = point.y + i2;
        if (i3 < 0 || i3 > getDrawable().getIntrinsicWidth() || i4 < 0 || i4 > getDrawable().getIntrinsicHeight()) {
            return;
        }
        point.x = i3;
        point.y = i4;
    }

    private long pointSideLine(Point point, Point point2, int i, int i2) {
        long j = point.x;
        long j2 = point.y;
        return ((i - j) * (point2.y - j2)) - ((i2 - j2) * (point2.x - j));
    }

    private long pointSideLine(Point point, Point point2, Point point3) {
        return pointSideLine(point, point2, point3.x, point3.y);
    }

    private Path resetPointPath() {
        if (!checkPoints(this.mCropPoints)) {
            return null;
        }
        this.mPointLinePath.reset();
        Point[] pointArr = this.mCropPoints;
        Point point = pointArr[0];
        Point point2 = pointArr[1];
        Point point3 = pointArr[2];
        Point point4 = pointArr[3];
        this.mPointLinePath.moveTo(getViewPointX(point), getViewPointY(point));
        this.mPointLinePath.lineTo(getViewPointX(point2), getViewPointY(point2));
        this.mPointLinePath.lineTo(getViewPointX(point3), getViewPointY(point3));
        this.mPointLinePath.lineTo(getViewPointX(point4), getViewPointY(point4));
        this.mPointLinePath.close();
        return this.mPointLinePath;
    }

    private void toImagePointSize(Point point, MotionEvent motionEvent) {
        if (point == null) {
            return;
        }
        DragPointType pointType = getPointType(point);
        int iMin = (int) ((Math.min(Math.max(motionEvent.getX(), this.mActLeft), this.mActLeft + this.mActWidth) - this.mActLeft) / this.mScaleX);
        int iMin2 = (int) ((Math.min(Math.max(motionEvent.getY(), this.mActTop), this.mActTop + this.mActHeight) - this.mActTop) / this.mScaleY);
        if (this.mDragLimit && pointType != null) {
            switch (AnonymousClass1.$SwitchMap$com$xh$module$taskrewardstu$camera$widget$CropView$DragPointType[pointType.ordinal()]) {
                case 1:
                    if (!canMoveLeftTop(iMin, iMin2, iMin, iMin2)) {
                        return;
                    }
                    break;
                case 2:
                    if (!canMoveRightTop(iMin, iMin2, iMin, iMin2)) {
                        return;
                    }
                    break;
                case 3:
                    if (!canMoveRightBottom(iMin, iMin2, iMin, iMin2)) {
                        return;
                    }
                    break;
                case 4:
                    if (!canMoveLeftBottom(iMin, iMin2, iMin, iMin2)) {
                        return;
                    }
                    break;
                case 5:
                    if (!canMoveLeftTop(iMin, iMin2, -1, iMin2 - ((this.mCropPoints[1].y - this.mCropPoints[0].y) / 2)) || !canMoveRightTop(iMin, iMin2, -1, ((this.mCropPoints[1].y - this.mCropPoints[0].y) / 2) + iMin2)) {
                        return;
                    }
                    break;
                case 6:
                    if (!canMoveRightTop(iMin, iMin2, iMin - ((this.mCropPoints[2].x - this.mCropPoints[1].x) / 2), -1) || !canMoveRightBottom(iMin, iMin2, ((this.mCropPoints[2].x - this.mCropPoints[1].x) / 2) + iMin, -1)) {
                        return;
                    }
                    break;
                case 7:
                    if (!canMoveLeftBottom(iMin, iMin2, -1, iMin2 - ((this.mCropPoints[2].y - this.mCropPoints[3].y) / 2)) || !canMoveRightBottom(iMin, iMin2, -1, ((this.mCropPoints[2].y - this.mCropPoints[3].y) / 2) + iMin2)) {
                        return;
                    }
                    break;
                case 8:
                    if (!canMoveLeftBottom(iMin, iMin2, iMin - ((this.mCropPoints[0].x - this.mCropPoints[3].x) / 2), -1) || !canMoveLeftTop(iMin, iMin2, ((this.mCropPoints[0].x - this.mCropPoints[3].x) / 2) + iMin, -1)) {
                        return;
                    }
                    break;
            }
        }
        if (DragPointType.isEdgePoint(pointType)) {
            moveEdge(pointType, iMin - point.x, iMin2 - point.y);
        } else {
            point.y = iMin2;
            point.x = iMin;
        }
    }

    public boolean canRightCrop() {
        if (!checkPoints(this.mCropPoints)) {
            return false;
        }
        Point[] pointArr = this.mCropPoints;
        Point point = pointArr[0];
        Point point2 = pointArr[1];
        Point point3 = pointArr[2];
        Point point4 = pointArr[3];
        return pointSideLine(point, point3, point4) * pointSideLine(point, point3, point2) < 0 && pointSideLine(point4, point2, point) * pointSideLine(point4, point2, point3) < 0;
    }

    public boolean checkPoints(Point[] pointArr) {
        return (pointArr == null || pointArr.length != 4 || pointArr[0] == null || pointArr[1] == null || pointArr[2] == null || pointArr[3] == null) ? false : true;
    }

    public Bitmap crop() {
        return crop(this.mCropPoints);
    }

    public Bitmap crop(Point[] pointArr) {
        Bitmap bitmap;
        if (checkPoints(pointArr) && (bitmap = getBitmap()) != null) {
            return SmartCropper.crop(bitmap, pointArr);
        }
        return null;
    }

    public Bitmap getBitmap() {
        Drawable drawable = getDrawable();
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    public Point[] getCropPoints() {
        return this.mCropPoints;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getDrawablePosition();
        onDrawCropPoint(canvas);
    }

    protected void onDrawCropPoint(Canvas canvas) {
        onDrawMask(canvas);
        onDrawGuideLine(canvas);
        onDrawLines(canvas);
        onDrawPoints(canvas);
        onDrawMagnifier(canvas);
    }

    protected void onDrawCusMagnifier(Canvas canvas) {
        float width;
        DragPointType pointType = getPointType(this.mDraggingPoint);
        if (pointType == null || DragPointType.isEdgePoint(pointType) || !this.mShowMagnifier || this.mDraggingPoint == null) {
            return;
        }
        if (this.mMagnifierDrawable == null) {
            initMagnifier();
        }
        float viewPointX = getViewPointX(this.mDraggingPoint);
        float viewPointY = getViewPointY(this.mDraggingPoint);
        float width2 = getWidth() / 8;
        int iDp2px = (int) dp2px(1.0f);
        if (this.mDraggingPoint.x < 0 || this.mDraggingPoint.x >= getDrawable().getIntrinsicWidth() / 2) {
            int i = (((int) width2) * 2) - iDp2px;
            this.mMagnifierDrawable.setBounds(iDp2px, iDp2px, i, i);
            width = width2;
        } else {
            int i2 = ((int) width2) * 2;
            this.mMagnifierDrawable.setBounds((getWidth() - i2) + iDp2px, iDp2px, getWidth() - iDp2px, i2 - iDp2px);
            width = getWidth() - width2;
        }
        canvas.drawCircle(width, width2, width2, this.mMagnifierPaint);
        this.mMagnifierMatrix.setTranslate(width2 - viewPointX, width2 - viewPointY);
        this.mMagnifierDrawable.getPaint().getShader().setLocalMatrix(this.mMagnifierMatrix);
        this.mMagnifierDrawable.draw(canvas);
        canvas.drawCircle(width, width2, dp2px(10.0f), this.mPointFillPaint);
        canvas.drawCircle(width, width2, dp2px(10.0f), this.mPointPaint);
    }

    protected void onDrawGuideLine(Canvas canvas) {
        if (this.mShowGuideLine) {
            int i = this.mActWidth / 3;
            int i2 = this.mActHeight / 3;
            int i3 = this.mActLeft;
            canvas.drawLine(i3 + i, this.mActTop, i3 + i, r4 + r1, this.mGuideLinePaint);
            int i4 = this.mActLeft;
            int i5 = i * 2;
            canvas.drawLine(i4 + i5, this.mActTop, i4 + i5, r3 + this.mActHeight, this.mGuideLinePaint);
            int i6 = this.mActLeft;
            int i7 = this.mActTop;
            canvas.drawLine(i6, i7 + i2, i6 + this.mActWidth, i7 + i2, this.mGuideLinePaint);
            int i8 = this.mActLeft;
            int i9 = this.mActTop;
            int i10 = i2 * 2;
            canvas.drawLine(i8, i9 + i10, i8 + this.mActWidth, i9 + i10, this.mGuideLinePaint);
        }
    }

    protected void onDrawLines(Canvas canvas) {
        Path pathResetPointPath = resetPointPath();
        if (pathResetPointPath != null) {
            canvas.drawPath(pathResetPointPath, this.mLinePaint);
        }
    }

    protected void onDrawMagnifier(Canvas canvas) {
        float width;
        if (!this.mShowMagnifier || this.mDraggingPoint == null) {
            return;
        }
        if (this.mMagnifierDrawable == null) {
            initMagnifier();
        }
        float viewPointX = getViewPointX(this.mDraggingPoint);
        float viewPointY = getViewPointY(this.mDraggingPoint);
        float width2 = getWidth() / 8;
        int iDp2px = (int) dp2px(1.0f);
        int i = ((int) width2) * 2;
        int i2 = i - iDp2px;
        this.mMagnifierDrawable.setBounds(iDp2px, iDp2px, i2, i2);
        if (CropUtils.getPointsDistance(viewPointX, viewPointY, 0.0f, 0.0f) < width2 * 2.5d) {
            this.mMagnifierDrawable.setBounds((getWidth() - i) + iDp2px, iDp2px, getWidth() - iDp2px, i2);
            width = getWidth() - width2;
        } else {
            width = width2;
        }
        canvas.drawCircle(width, width2, width2, this.mMagnifierPaint);
        this.mMagnifierMatrix.setTranslate(width2 - viewPointX, width2 - viewPointY);
        this.mMagnifierDrawable.getPaint().getShader().setLocalMatrix(this.mMagnifierMatrix);
        this.mMagnifierDrawable.draw(canvas);
        float fDp2px = dp2px(3.0f);
        canvas.drawLine(width, width2 - fDp2px, width, width2 + fDp2px, this.mMagnifierCrossPaint);
        canvas.drawLine(width - fDp2px, width2, width + fDp2px, width2, this.mMagnifierCrossPaint);
    }

    protected void onDrawMask(Canvas canvas) {
        Path pathResetPointPath;
        if (this.mMaskAlpha > 0 && (pathResetPointPath = resetPointPath()) != null) {
            int iSaveLayer = canvas.saveLayer(this.mActLeft, this.mActTop, r1 + this.mActWidth, r2 + this.mActHeight, this.mMaskPaint, 31);
            this.mMaskPaint.setAlpha(this.mMaskAlpha);
            canvas.drawRect(this.mActLeft, this.mActTop, r2 + this.mActWidth, r3 + this.mActHeight, this.mMaskPaint);
            this.mMaskPaint.setXfermode(this.mMaskXfermode);
            this.mMaskPaint.setAlpha(255);
            canvas.drawPath(pathResetPointPath, this.mMaskPaint);
            this.mMaskPaint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
    }

    protected void onDrawPoints(Canvas canvas) {
        if (checkPoints(this.mCropPoints)) {
            for (Point point : this.mCropPoints) {
                canvas.drawCircle(getViewPointX(point), getViewPointY(point), dp2px(10.0f), this.mPointFillPaint);
                canvas.drawCircle(getViewPointX(point), getViewPointY(point), dp2px(10.0f), this.mPointPaint);
            }
            if (this.mShowEdgeMidPoint) {
                setEdgeMidPoints();
                for (Point point2 : this.mEdgeMidPoints) {
                    canvas.drawCircle(getViewPointX(point2), getViewPointY(point2), dp2px(10.0f), this.mPointFillPaint);
                    canvas.drawCircle(getViewPointX(point2), getViewPointY(point2), dp2px(10.0f), this.mPointPaint);
                }
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            Point nearbyPoint = getNearbyPoint(motionEvent);
            this.mDraggingPoint = nearbyPoint;
            boolean z = nearbyPoint != null;
            invalidate();
            return !z || super.onTouchEvent(motionEvent);
        }
        if (action == 1) {
            this.mDraggingPoint = null;
        } else if (action == 2) {
            toImagePointSize(this.mDraggingPoint, motionEvent);
        }
        invalidate();
        if (z) {
        }
    }

    public void setAutoScanEnable(boolean z) {
        this.mAutoScanEnable = z;
    }

    public void setCropPoints(Point[] pointArr) {
        if (getDrawable() == null) {
            Log.w("CropImageView", "should call after set drawable");
        } else {
            if (!checkPoints(pointArr)) {
                setFullImgCrop();
                return;
            }
            this.mCropPoints = pointArr;
            calibration(pointArr);
            invalidate();
        }
    }

    public void setDragLimit(boolean z) {
        this.mDragLimit = z;
    }

    public void setEdgeMidPoints() {
        int i = 0;
        if (this.mEdgeMidPoints == null) {
            this.mEdgeMidPoints = new Point[4];
            int i2 = 0;
            while (true) {
                Point[] pointArr = this.mEdgeMidPoints;
                if (i2 >= pointArr.length) {
                    break;
                }
                pointArr[i2] = new Point();
                i2++;
            }
        }
        int length = this.mCropPoints.length;
        while (i < length) {
            int i3 = i + 1;
            int i4 = i3 % length;
            this.mEdgeMidPoints[i].set(this.mCropPoints[i].x + ((this.mCropPoints[i4].x - this.mCropPoints[i].x) / 2), this.mCropPoints[i].y + ((this.mCropPoints[i4].y - this.mCropPoints[i].y) / 2));
            i = i3;
        }
    }

    public void setFullImgCrop() {
        if (getDrawable() == null) {
            Log.w("CropImageView", "should call after set drawable");
        } else {
            this.mCropPoints = getFullImgCropPoints();
            invalidate();
        }
    }

    public void setGuideLineColor(int i) {
        this.mGuideLineColor = i;
    }

    public void setGuideLineWidth(float f) {
        this.mGuideLineWidth = f;
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.mMagnifierDrawable = null;
    }

    public void setImageToCrop(Bitmap bitmap) {
        setImageBitmap(bitmap);
        this.maxWidth = bitmap.getWidth();
        this.maxHeight = bitmap.getHeight();
        setCropPoints(this.mAutoScanEnable ? SmartCropper.scan(bitmap) : null);
    }

    public void setLineColor(int i) {
        this.mLineColor = i;
        invalidate();
    }

    public void setLineWidth(int i) {
        this.mLineWidth = i;
        invalidate();
    }

    public void setMagnifierCrossColor(int i) {
        this.mMagnifierCrossColor = i;
    }

    public void setMaskAlpha(int i) {
        this.mMaskAlpha = Math.min(Math.max(0, i), 255);
        invalidate();
    }

    public void setPointColor(int i) {
        this.mPointColor = i;
        invalidate();
    }

    public void setPointFillAlpha(int i) {
        this.mPointFillAlpha = i;
    }

    public void setPointFillColor(int i) {
        this.mPointFillColor = i;
    }

    public void setPointWidth(float f) {
        this.mPointWidth = f;
        invalidate();
    }

    public void setShowGuideLine(boolean z) {
        this.mShowGuideLine = z;
        invalidate();
    }

    public void setShowMagnifier(boolean z) {
        this.mShowMagnifier = z;
    }
}
