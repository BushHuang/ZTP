package com.xh.module.taskrewardstu.calendar.month;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.xh.module.taskrewardstu.R;
import com.xh.response.calendar.DayDate;
import com.xh.response.calendar.MonthDate;
import com.xh.response.ext.LocalDateExtKt;
import com.xh.response.libcommon.extension.CommonExtendKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J&\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nJ\u000e\u00101\u001a\u0002022\u0006\u0010.\u001a\u00020\u001bJ\b\u00103\u001a\u00020+H\u0002J\u0010\u00104\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0014J\u0010\u00105\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J&\u00106\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\nJ\u0018\u0010:\u001a\u00020+2\u0006\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020\nH\u0014J(\u0010=\u001a\u00020+2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020\nH\u0014J\u000e\u0010B\u001a\u00020+2\u0006\u0010#\u001a\u00020$R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0015\u0010\u000eR\u000e\u0010\u0017\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b'\u0010\u000eR\u000e\u0010)\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/month/MainYearMonthDayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "TAG", "", "curDayColor", "", "dayTextPaint", "Landroid/graphics/Paint;", "getDayTextPaint", "()Landroid/graphics/Paint;", "dayTextPaint$delegate", "Lkotlin/Lazy;", "itemPadding", "lunarLineHeight", "lunarLineWidth", "lunarPaint", "getLunarPaint", "lunarPaint$delegate", "mItemHeight", "mItemWidth", "mItems", "", "Lcom/xh/response/calendar/DayDate;", "getMItems", "()Ljava/util/List;", "setMItems", "(Ljava/util/List;)V", "mLineCount", "mTextBaseLine", "", "monthDate", "Lcom/xh/response/calendar/MonthDate;", "otherMonthDayColor", "testPaint", "getTestPaint", "testPaint$delegate", "todayRadius", "draw", "", "canvas", "Landroid/graphics/Canvas;", "calendar", "row", "column", "isCurrentMonth", "", "measureTextBase", "onDraw", "onDrawMonthView", "onDrawText", "dayDate", "x", "y", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", "w", "h", "oldw", "oldh", "setData", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MainYearMonthDayView extends View {
    private final String TAG;
    public Map<Integer, View> _$_findViewCache;
    private final int curDayColor;

    private final Lazy dayTextPaint;
    private final int itemPadding;
    private final int lunarLineHeight;
    private final int lunarLineWidth;

    private final Lazy lunarPaint;
    private final int mItemHeight;
    private int mItemWidth;
    private List<DayDate> mItems;
    private int mLineCount;
    private float mTextBaseLine;
    private MonthDate monthDate;
    private final int otherMonthDayColor;

    private final Lazy testPaint;
    private final int todayRadius;

    public MainYearMonthDayView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MainYearMonthDayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.TAG = "MainYearMonthDayView";
        this.dayTextPaint = LazyKt.lazy(new Function0<Paint>() {
            @Override
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(CommonExtendKt.dp2px(Float.valueOf(14.0f)));
                return paint;
            }
        });
        this.lunarPaint = LazyKt.lazy(new Function0<Paint>() {
            @Override
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(Color.parseColor("#3091F2"));
                return paint;
            }
        });
        this.lunarLineHeight = CommonExtendKt.dp2px(Float.valueOf(2.0f));
        this.testPaint = LazyKt.lazy(new Function0<Paint>() {
            @Override
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(-16776961);
                return paint;
            }
        });
        this.curDayColor = ContextCompat.getColor(context, R.color.taskrewardstu_000000_80);
        this.otherMonthDayColor = ContextCompat.getColor(context, R.color.taskrewardstu_000000_20);
        this.mItems = new ArrayList();
        this.mItemHeight = CommonExtendKt.dp2px(Float.valueOf(32.0f));
        this.itemPadding = CommonExtendKt.dp2px(Float.valueOf(0.0f));
        this.lunarLineWidth = CommonExtendKt.dp2px(Float.valueOf(16.0f));
        this.todayRadius = CommonExtendKt.dp2px(Float.valueOf(12.0f));
        this.mLineCount = 6;
    }

    public MainYearMonthDayView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final Paint getDayTextPaint() {
        return (Paint) this.dayTextPaint.getValue();
    }

    private final Paint getLunarPaint() {
        return (Paint) this.lunarPaint.getValue();
    }

    private final Paint getTestPaint() {
        return (Paint) this.testPaint.getValue();
    }

    private final void measureTextBase() {
        Paint.FontMetrics fontMetrics = getDayTextPaint().getFontMetrics();
        this.mTextBaseLine = ((this.mItemHeight / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2);
        invalidate();
    }

    private final void onDrawMonthView(Canvas canvas) {
        if (this.mItems.isEmpty()) {
            return;
        }
        int i = this.mLineCount;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i2 + 1;
            for (int i5 = 0; i5 < 7; i5++) {
                draw(canvas, this.mItems.get(i3), i2, i5);
                i3++;
            }
            i2 = i4;
        }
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

    public final void draw(Canvas canvas, DayDate calendar, int row, int column) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        onDrawText(canvas, calendar, column * this.mItemWidth, (this.mItemHeight * row) + (row * this.itemPadding));
    }

    public final List<DayDate> getMItems() {
        return this.mItems;
    }

    public final boolean isCurrentMonth(DayDate calendar) {
        LocalDate month;
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        MonthDate monthDate = this.monthDate;
        if (monthDate == null || (month = monthDate.getMonth()) == null) {
            return false;
        }
        return LocalDateExtKt.isEqualMonth(month, calendar.getLocalDate());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.mItemWidth = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / 7;
        onDrawMonthView(canvas);
    }

    public final void onDrawText(Canvas canvas, DayDate dayDate, int x, int y) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(dayDate, "dayDate");
        String strValueOf = String.valueOf(dayDate.getLocalDate().getDayOfMonth());
        float f = y;
        float f2 = this.mTextBaseLine + f;
        int i = (this.mItemWidth / 2) + x;
        if (isCurrentMonth(dayDate)) {
            getDayTextPaint().setColor(this.curDayColor);
            if (LocalDateExtKt.isEqualNow(dayDate.getLocalDate())) {
                getDayTextPaint().setColor(Color.parseColor("#ffffff"));
                canvas.drawCircle((this.mItemWidth / 2) + x, y + (this.mItemHeight / 2), this.todayRadius, getLunarPaint());
            }
            canvas.drawText(strValueOf, i, f2, getDayTextPaint());
            if (dayDate.getLunar().lunarDay == 1) {
                float f3 = f + this.mItemHeight;
                float f4 = x;
                float f5 = this.mItemWidth;
                int i2 = this.lunarLineWidth;
                float f6 = f4 + ((f5 - i2) / 2);
                canvas.drawRect(f6, f3, f6 + i2, f3 + this.lunarLineHeight, getLunarPaint());
            }
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i = this.mItemHeight;
        int i2 = this.mLineCount;
        int i3 = (i * i2) + (this.itemPadding * (i2 - 1));
        Log.i(this.TAG, Intrinsics.stringPlus("onMeasure ", Integer.valueOf(i3)));
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec), i3);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        Log.i(this.TAG, Intrinsics.stringPlus("onSizeChanged ", Integer.valueOf(h)));
        measureTextBase();
    }

    public final void setData(MonthDate monthDate) {
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        this.monthDate = monthDate;
        this.mItems = monthDate.getDates();
    }

    public final void setMItems(List<DayDate> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mItems = list;
    }
}
