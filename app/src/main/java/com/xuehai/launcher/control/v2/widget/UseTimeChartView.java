package com.xuehai.launcher.control.v2.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.control.R;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u0001:\u0001jB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020<H\u0002J\b\u0010>\u001a\u00020<H\u0002J\u0010\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010C\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010D\u001a\u00020<2\u0006\u0010@\u001a\u00020AH\u0002J\u001c\u0010E\u001a\u00020\u00162\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000eH\u0002J\u0010\u0010F\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\tH\u0002J\u0010\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020\u0016H\u0002J\u0010\u0010J\u001a\u00020<2\u0006\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020<H\u0002J!\u0010N\u001a\u00020!2\b\u0010O\u001a\u0004\u0018\u00010\u00162\b\b\u0001\u0010P\u001a\u00020\tH\u0002¢\u0006\u0002\u0010QJ\b\u0010R\u001a\u00020<H\u0002J \u0010S\u001a\u00020\u00142\u0006\u0010T\u001a\u00020\u00162\u0006\u0010U\u001a\u00020\u00162\u0006\u0010V\u001a\u00020\u001cH\u0002J\u0012\u0010W\u001a\u00020<2\b\u0010@\u001a\u0004\u0018\u00010AH\u0014J0\u0010X\u001a\u00020<2\u0006\u0010Y\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\t2\u0006\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020\t2\u0006\u0010]\u001a\u00020\tH\u0014J\u0018\u0010^\u001a\u00020<2\u0006\u0010_\u001a\u00020\t2\u0006\u0010`\u001a\u00020\tH\u0014J\u0012\u0010a\u001a\u00020\u00142\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\b\u0010b\u001a\u00020<H\u0002J,\u0010c\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\u00162\u0006\u0010e\u001a\u00020\u00162\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\u000eH\u0002J\u0010\u0010g\u001a\u00020<2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J4\u0010h\u001a\u00020<2\u0006\u0010i\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020\f06X\u0082\u000e¢\u0006\u0004\n\u0002\u00107R\u000e\u00108\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\f0:X\u0082.¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/xuehai/launcher/control/v2/widget/UseTimeChartView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "columnData", "", "downPoint", "Landroid/graphics/Point;", "gestureListener", "Landroid/view/GestureDetector;", "isFillStroke", "", "leftRightPadding", "", "listener", "Lcom/xuehai/launcher/control/v2/widget/UseTimeChartView$IOnCallbackClickChart;", "mChartWidth", "mColumnRadius", "mColumnRectMap", "Landroid/graphics/RectF;", "mColumnStep", "mColumnWidth", "mDefaultViewHeight", "mFillColumnPaint", "Landroid/graphics/Paint;", "mLinePaint", "mLineStep", "mLineTextMargin", "mNoSelectColumnPaint", "mRightTextHeight", "mSelectColumnPaint", "mSelectDay", "mSelectTextPaint", "mTextAreaMap", "mTextHeight", "mTextPaint", "mViewHeight", "mViewWidth", "mXLinePaint", "mYMaxHour", "onGestureListener", "Landroid/view/GestureDetector$OnGestureListener;", "rightTextMargin", "topLineHeight", "weekTextArray", "", "[Ljava/lang/String;", "xLocation", "yTextArray", "", "createColumnRect", "", "createTextRect", "defaultCallback", "drawColumnData", "canvas", "Landroid/graphics/Canvas;", "drawLines", "drawText", "drawXLine", "findMaxUse", "getColumnHeight", "value", "getMaxValue", "dayTotalHour", "handleClick", "event", "Landroid/view/MotionEvent;", "initDefault", "initPaint", "textSize", "color", "(Ljava/lang/Float;I)Landroid/graphics/Paint;", "initView", "isInRect", "x", "y", "rectF", "onDraw", "onLayout", "changed", "left", "top", "right", "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", "reInit", "realDealClick", "clickX", "clickY", "rectMap", "setOnCallbackClickListener", "setShowData", "defaultSelectIndex", "IOnCallbackClickChart", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UseTimeChartView extends View {
    private final String TAG;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Map<Integer, Integer> columnData;
    private Point downPoint;
    private GestureDetector gestureListener;
    private boolean isFillStroke;
    private float leftRightPadding;
    private IOnCallbackClickChart listener;
    private float mChartWidth;
    private float mColumnRadius;
    private Map<Integer, RectF> mColumnRectMap;
    private float mColumnStep;
    private float mColumnWidth;
    private float mDefaultViewHeight;
    private Paint mFillColumnPaint;
    private Paint mLinePaint;
    private float mLineStep;
    private float mLineTextMargin;
    private Paint mNoSelectColumnPaint;
    private float mRightTextHeight;
    private Paint mSelectColumnPaint;
    private int mSelectDay;
    private Paint mSelectTextPaint;
    private Map<Integer, RectF> mTextAreaMap;
    private float mTextHeight;
    private Paint mTextPaint;
    private int mViewHeight;
    private int mViewWidth;
    private Paint mXLinePaint;
    private int mYMaxHour;
    private final GestureDetector.OnGestureListener onGestureListener;
    private float rightTextMargin;
    private float topLineHeight;
    private String[] weekTextArray;
    private float xLocation;
    private List<String> yTextArray;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/control/v2/widget/UseTimeChartView$IOnCallbackClickChart;", "", "onCallbackChartClick", "", "index", "", "centerX", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface IOnCallbackClickChart {
        void onCallbackChartClick(int index, float centerX);
    }

    public UseTimeChartView(Context context) {
        super(context);
        this.TAG = "UseTimeChartView";
        this.mDefaultViewHeight = getResources().getDimension(R.dimen.dp_300);
        this.mTextHeight = getResources().getDimension(R.dimen.dp_20);
        this.leftRightPadding = getResources().getDimension(R.dimen.dp_18);
        this.mColumnWidth = getResources().getDimension(R.dimen.dp_36);
        this.mLineTextMargin = getResources().getDimension(R.dimen.dp_4);
        this.mColumnRadius = getResources().getDimension(R.dimen.dp_2);
        this.weekTextArray = new String[]{"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        this.mYMaxHour = 1;
        this.onGestureListener = new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onSingleTapUp(MotionEvent e) {
                if (e == null) {
                    return true;
                }
                this.this$0.handleClick(e);
                return true;
            }
        };
        initView();
    }

    public UseTimeChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "UseTimeChartView";
        this.mDefaultViewHeight = getResources().getDimension(R.dimen.dp_300);
        this.mTextHeight = getResources().getDimension(R.dimen.dp_20);
        this.leftRightPadding = getResources().getDimension(R.dimen.dp_18);
        this.mColumnWidth = getResources().getDimension(R.dimen.dp_36);
        this.mLineTextMargin = getResources().getDimension(R.dimen.dp_4);
        this.mColumnRadius = getResources().getDimension(R.dimen.dp_2);
        this.weekTextArray = new String[]{"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        this.mYMaxHour = 1;
        this.onGestureListener = new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onSingleTapUp(MotionEvent e) {
                if (e == null) {
                    return true;
                }
                this.this$0.handleClick(e);
                return true;
            }
        };
        initView();
    }

    public UseTimeChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "UseTimeChartView";
        this.mDefaultViewHeight = getResources().getDimension(R.dimen.dp_300);
        this.mTextHeight = getResources().getDimension(R.dimen.dp_20);
        this.leftRightPadding = getResources().getDimension(R.dimen.dp_18);
        this.mColumnWidth = getResources().getDimension(R.dimen.dp_36);
        this.mLineTextMargin = getResources().getDimension(R.dimen.dp_4);
        this.mColumnRadius = getResources().getDimension(R.dimen.dp_2);
        this.weekTextArray = new String[]{"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        this.mYMaxHour = 1;
        this.onGestureListener = new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onSingleTapUp(MotionEvent e) {
                if (e == null) {
                    return true;
                }
                this.this$0.handleClick(e);
                return true;
            }
        };
        initView();
    }

    private final void createColumnRect() {
        Map<Integer, Integer> map = this.columnData;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("columnData");
            map = null;
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            float columnHeight = getColumnHeight(entry.getValue().intValue());
            RectF rectF = new RectF();
            rectF.bottom = this.xLocation;
            float f = iIntValue;
            rectF.left = this.leftRightPadding + ((this.mColumnWidth + this.mColumnStep) * f);
            float f2 = this.leftRightPadding;
            float f3 = this.mColumnWidth;
            rectF.right = f2 + f3 + ((f3 + this.mColumnStep) * f);
            rectF.top = this.xLocation - columnHeight;
            Map<Integer, RectF> map2 = this.mColumnRectMap;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mColumnRectMap");
                map2 = null;
            }
            map2.put(Integer.valueOf(iIntValue), rectF);
        }
    }

    private final void createTextRect() {
        float f = this.leftRightPadding;
        String[] strArr = this.weekTextArray;
        int length = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str = strArr[i];
            int i3 = i2 + 1;
            Rect rect = new Rect();
            Paint paint = this.mTextPaint;
            Map<Integer, RectF> map = null;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextPaint");
                paint = null;
            }
            paint.getTextBounds(str, 0, str.length(), rect);
            Map<Integer, RectF> map2 = this.mTextAreaMap;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextAreaMap");
            } else {
                map = map2;
            }
            Integer numValueOf = Integer.valueOf(i2);
            RectF rectF = new RectF();
            float f2 = i2;
            float f3 = (this.mColumnStep * f2) + f + (this.mColumnWidth * f2);
            rectF.left = f3;
            rectF.top = this.mViewHeight - this.mTextHeight;
            rectF.right = f3 + (rect.right - rect.left);
            rectF.bottom = this.mViewHeight;
            map.put(numValueOf, rectF);
            i++;
            i2 = i3;
        }
    }

    private final void defaultCallback() {
        Map<Integer, RectF> map = this.mColumnRectMap;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mColumnRectMap");
            map = null;
        }
        RectF rectF = map.get(Integer.valueOf(this.mSelectDay));
        if (rectF != null) {
            float f = rectF.right - rectF.left;
            IOnCallbackClickChart iOnCallbackClickChart = this.listener;
            if (iOnCallbackClickChart != null) {
                iOnCallbackClickChart.onCallbackChartClick(this.mSelectDay, rectF.left + (f / 2));
            }
        }
    }

    private final void drawColumnData(Canvas canvas) {
        Paint paint;
        String str;
        Map<Integer, Integer> map = this.columnData;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("columnData");
            map = null;
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Map<Integer, RectF> map2 = this.mColumnRectMap;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mColumnRectMap");
                map2 = null;
            }
            RectF rectF = map2.get(Integer.valueOf(iIntValue));
            if (rectF != null) {
                Path path = new Path();
                float f = this.mColumnRadius;
                boolean z = false;
                path.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
                Paint paint2 = this.mSelectColumnPaint;
                if (paint2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSelectColumnPaint");
                    paint2 = null;
                }
                canvas.drawPath(path, paint2);
                if (this.isFillStroke && entry.getKey().intValue() == this.mSelectDay) {
                    z = true;
                }
                float f2 = this.mColumnRadius;
                if (z) {
                    paint = this.mFillColumnPaint;
                    if (paint == null) {
                        str = "mFillColumnPaint";
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                        paint = null;
                    }
                    canvas.drawRoundRect(rectF, f2, f2, paint);
                } else {
                    paint = this.mNoSelectColumnPaint;
                    if (paint == null) {
                        str = "mNoSelectColumnPaint";
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                        paint = null;
                    }
                    canvas.drawRoundRect(rectF, f2, f2, paint);
                }
            }
        }
    }

    private final void drawLines(Canvas canvas) {
        Paint paint;
        for (int i = 0; i < 5; i++) {
            float f = this.xLocation - (i * this.mLineStep);
            float f2 = this.mChartWidth;
            Paint paint2 = this.mLinePaint;
            Paint paint3 = null;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinePaint");
                paint = null;
            } else {
                paint = paint2;
            }
            canvas.drawLine(0.0f, f, f2, f, paint);
            float f3 = f + (this.mRightTextHeight / 2);
            List<String> list = this.yTextArray;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yTextArray");
                list = null;
            }
            String str = list.get(i);
            float f4 = this.mChartWidth + this.rightTextMargin;
            Paint paint4 = this.mTextPaint;
            if (paint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextPaint");
            } else {
                paint3 = paint4;
            }
            canvas.drawText(str, f4, f3, paint3);
        }
    }

    private final void drawText(Canvas canvas) {
        float f = this.leftRightPadding;
        float f2 = this.xLocation + this.mTextHeight;
        String[] strArr = this.weekTextArray;
        int length = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str = strArr[i];
            int i3 = i2 + 1;
            Paint paint = null;
            if (i2 == this.mSelectDay) {
                float f3 = i2;
                float f4 = (this.mColumnStep * f3) + f + (this.mColumnWidth * f3);
                Paint paint2 = this.mSelectTextPaint;
                if (paint2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSelectTextPaint");
                } else {
                    paint = paint2;
                }
                canvas.drawText(str, f4, f2, paint);
            } else {
                float f5 = i2;
                float f6 = (this.mColumnStep * f5) + f + (this.mColumnWidth * f5);
                Paint paint3 = this.mTextPaint;
                if (paint3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextPaint");
                } else {
                    paint = paint3;
                }
                canvas.drawText(str, f6, f2, paint);
            }
            i++;
            i2 = i3;
        }
    }

    private final void drawXLine(Canvas canvas) {
        float f = this.xLocation;
        float f2 = this.mChartWidth;
        Paint paint = this.mXLinePaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mXLinePaint");
            paint = null;
        }
        canvas.drawLine(0.0f, f, f2, f, paint);
    }

    private final float findMaxUse(Map<Integer, Integer> columnData) {
        if (columnData.isEmpty()) {
            return 0.0f;
        }
        Integer num = columnData.get(0);
        int iIntValue = num != null ? num.intValue() : 0;
        for (Map.Entry<Integer, Integer> entry : columnData.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
            }
        }
        return (iIntValue * 1.0f) / 60;
    }

    private final float getColumnHeight(int value) {
        return value * (1.0f / (this.mYMaxHour * 60)) * (this.xLocation - this.topLineHeight);
    }

    private final int getMaxValue(float dayTotalHour) throws Exception {
        if (dayTotalHour <= 1.0f) {
            return 1;
        }
        if (dayTotalHour > 1.0f && dayTotalHour <= 2.0f) {
            return 2;
        }
        if (dayTotalHour <= 2.0f) {
            throw new Exception("未知的值");
        }
        double dCeil = Math.ceil(dayTotalHour);
        while (true) {
            if (dCeil % ((double) 2) == 0.0d) {
                return (int) dCeil;
            }
            dCeil += 1.0d;
        }
    }

    private final void handleClick(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();
        Map<Integer, RectF> map = this.mTextAreaMap;
        Map<Integer, RectF> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextAreaMap");
            map = null;
        }
        if (realDealClick(x, y, map)) {
            return;
        }
        Map<Integer, RectF> map3 = this.mColumnRectMap;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mColumnRectMap");
        } else {
            map2 = map3;
        }
        realDealClick(x, y, map2);
    }

    private final void initDefault() {
        this.downPoint = new Point();
        this.gestureListener = new GestureDetector(getContext(), this.onGestureListener);
        this.yTextArray = new ArrayList();
        this.mColumnRectMap = new LinkedHashMap();
        this.mTextAreaMap = new LinkedHashMap();
    }

    private final Paint initPaint(Float textSize, int color) {
        Paint paint = new Paint(1);
        if (textSize != null) {
            textSize.floatValue();
            paint.setTextSize(textSize.floatValue());
        }
        paint.setColor(color);
        paint.setStrokeWidth(getResources().getDimension(R.dimen.dp_1));
        return paint;
    }

    private final void initView() {
        initDefault();
        this.mTextPaint = initPaint(Float.valueOf(getResources().getDimension(R.dimen.sp_16)), Color.parseColor("#66000000"));
        this.mSelectTextPaint = initPaint(Float.valueOf(getResources().getDimension(R.dimen.sp_16)), Color.parseColor("#FF57B576"));
        this.mLinePaint = initPaint(Float.valueOf(getResources().getDimension(R.dimen.sp_1)), ContextCompat.getColor(getContext(), R.color.background_grey));
        this.mXLinePaint = initPaint(Float.valueOf(getResources().getDimension(R.dimen.sp_1)), ContextCompat.getColor(getContext(), R.color.edit_stroke));
        Paint paintInitPaint = initPaint(null, Color.parseColor("#FF57B576"));
        this.mSelectColumnPaint = paintInitPaint;
        if (paintInitPaint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSelectColumnPaint");
            paintInitPaint = null;
        }
        paintInitPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mNoSelectColumnPaint = initPaint(null, Color.parseColor("#FFDEF1E4"));
        this.mFillColumnPaint = initPaint(null, Color.parseColor("#FF57B576"));
    }

    private final boolean isInRect(float x, float y, RectF rectF) {
        return x > rectF.left && x < rectF.right;
    }

    private final void reInit() throws Resources.NotFoundException {
        List<String> list = this.yTextArray;
        Paint paint = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yTextArray");
            list = null;
        }
        float fMax = 0.0f;
        for (String str : list) {
            if (fMax == 0.0f) {
                Paint paint2 = this.mTextPaint;
                if (paint2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextPaint");
                    paint2 = null;
                }
                fMax = paint2.measureText(str);
            } else {
                Paint paint3 = this.mTextPaint;
                if (paint3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextPaint");
                    paint3 = null;
                }
                fMax = Math.max(fMax, paint3.measureText(str));
            }
        }
        Paint paint4 = this.mTextPaint;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextPaint");
        } else {
            paint = paint4;
        }
        this.mRightTextHeight = Math.abs(paint.getFontMetrics().ascent);
        float dimension = getResources().getDimension(R.dimen.dp_8);
        this.rightTextMargin = dimension;
        int i = this.mViewWidth;
        this.mChartWidth = (i - fMax) - dimension;
        this.mColumnStep = (((i - (this.leftRightPadding * 2)) - (this.weekTextArray.length * this.mColumnWidth)) - fMax) / (r0 - 1);
        float f = (this.mViewHeight - this.mTextHeight) - this.mLineTextMargin;
        this.xLocation = f;
        float f2 = 4;
        float f3 = (f - this.mRightTextHeight) / f2;
        this.mLineStep = f3;
        this.topLineHeight = f - (f2 * f3);
        createColumnRect();
        createTextRect();
        defaultCallback();
    }

    private final boolean realDealClick(float clickX, float clickY, Map<Integer, RectF> rectMap) {
        for (Map.Entry<Integer, RectF> entry : rectMap.entrySet()) {
            RectF value = entry.getValue();
            if (isInRect(clickX, clickY, entry.getValue())) {
                this.mSelectDay = entry.getKey().intValue();
                float f = (value.left + value.right) / 2;
                IOnCallbackClickChart iOnCallbackClickChart = this.listener;
                if (iOnCallbackClickChart != null) {
                    iOnCallbackClickChart.onCallbackChartClick(entry.getKey().intValue(), f);
                }
                invalidate();
                return true;
            }
        }
        return false;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (canvas != null) {
            drawText(canvas);
            drawLines(canvas);
            drawColumnData(canvas);
            drawXLine(canvas);
        }
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) throws Resources.NotFoundException {
        super.onLayout(changed, left, top, right, bottom);
        this.mViewWidth = getMeasuredWidth();
        this.mViewHeight = getMeasuredHeight();
        reInit();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode != 1073741824) {
            size2 = (int) this.mDefaultViewHeight;
        }
        this.mViewHeight = size2;
        setMeasuredDimension(size, size2);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event == null) {
            return true;
        }
        GestureDetector gestureDetector = this.gestureListener;
        if (gestureDetector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureListener");
            gestureDetector = null;
        }
        gestureDetector.onTouchEvent(event);
        return true;
    }

    public final void setOnCallbackClickListener(IOnCallbackClickChart listener) {
        this.listener = listener;
    }

    public final void setShowData(int defaultSelectIndex, boolean isFillStroke, Map<Integer, Integer> columnData, IOnCallbackClickChart listener) {
        Intrinsics.checkNotNullParameter(columnData, "columnData");
        this.listener = listener;
        this.mSelectDay = defaultSelectIndex;
        this.isFillStroke = isFillStroke;
        List<String> list = this.yTextArray;
        List<String> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yTextArray");
            list = null;
        }
        list.clear();
        this.columnData = columnData;
        this.mYMaxHour = getMaxValue(findMaxUse(columnData));
        List<String> list3 = this.yTextArray;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yTextArray");
        } else {
            list2 = list3;
        }
        list2.add("0小时");
        list2.add("");
        list2.add(NumberFormat.getInstance().format(Float.valueOf((this.mYMaxHour * 1.0f) / 2)) + "小时");
        list2.add("");
        list2.add(this.mYMaxHour + "小时");
        requestLayout();
    }
}
