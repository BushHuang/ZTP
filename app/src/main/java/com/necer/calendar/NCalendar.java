package com.necer.calendar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingParent;
import com.necer.R;
import com.necer.enumeration.CalendarState;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.enumeration.MultipleCountModel;
import com.necer.listener.OnCalendarChangedListener;
import com.necer.listener.OnCalendarMultipleChangedListener;
import com.necer.listener.OnCalendarScrollingListener;
import com.necer.listener.OnCalendarStateChangedListener;
import com.necer.listener.OnClickDisableDateListener;
import com.necer.listener.OnEndAnimatorListener;
import com.necer.listener.OnMWDateChangeListener;
import com.necer.painter.CalendarAdapter;
import com.necer.painter.CalendarBackground;
import com.necer.painter.CalendarPainter;
import com.necer.painter.InnerPainter;
import com.necer.painter.NumBackground;
import com.necer.painter.WhiteBackground;
import com.necer.utils.Attrs;
import com.necer.utils.AttrsUtil;
import com.necer.utils.ViewUtil;
import java.util.List;
import org.joda.time.LocalDate;

public abstract class NCalendar extends FrameLayout implements IICalendar, NestedScrollingParent, ValueAnimator.AnimatorUpdateListener {
    private static final String TAG = "NCalendar";
    private final Attrs attrs;
    protected CalendarState calendarState;
    protected View childView;
    protected ValueAnimator childViewValueAnimator;
    private float downX;
    private float downY;
    private boolean isFirstScroll;
    private boolean isInflateFinish;
    private boolean isStretchCalendarEnable;
    private boolean isWeekHoldEnable;
    private float lastY;
    protected MonthCalendar monthCalendar;
    protected int monthHeight;
    protected RectF monthRect;
    protected ValueAnimator monthStretchValueAnimator;
    protected ValueAnimator monthValueAnimator;
    private OnCalendarScrollingListener onCalendarScrollingListener;
    private OnCalendarStateChangedListener onCalendarStateChangedListener;
    protected int stretchMonthHeight;
    protected RectF stretchMonthRect;
    private View targetView;
    private final float verticalY;
    protected WeekCalendar weekCalendar;
    protected int weekHeight;
    protected RectF weekRect;

    public NCalendar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NCalendar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.verticalY = 50.0f;
        this.isFirstScroll = true;
        setMotionEventSplittingEnabled(false);
        Attrs attrsInitAttrs = initAttrs(AttrsUtil.getAttrs(context, attributeSet));
        this.attrs = attrsInitAttrs;
        int i2 = attrsInitAttrs.animationDuration;
        this.monthHeight = this.attrs.calendarHeight;
        this.isStretchCalendarEnable = this.attrs.stretchCalendarEnable;
        int i3 = this.attrs.stretchCalendarHeight;
        this.stretchMonthHeight = i3;
        if (this.monthHeight >= i3) {
            throw new RuntimeException(getContext().getString(R.string.N_stretch_month_height));
        }
        this.calendarState = CalendarState.valueOf(this.attrs.defaultCalendar);
        this.weekHeight = this.monthHeight / 5;
        this.monthCalendar = createMonth(context, attributeSet);
        this.weekCalendar = createWeek(context, attributeSet);
        this.monthCalendar.setId(R.id.N_monthCalendar);
        this.weekCalendar.setId(R.id.N_weekCalendar);
        initCalendarPainter();
        OnMWDateChangeListener onMWDateChangeListener = new OnMWDateChangeListener() {
            @Override
            public final void onMwDateChange(BaseCalendar baseCalendar, LocalDate localDate, List list) {
                this.f$0.lambda$new$1$NCalendar(baseCalendar, localDate, list);
            }
        };
        this.monthCalendar.setOnMWDateChangeListener(onMWDateChangeListener);
        this.weekCalendar.setOnMWDateChangeListener(onMWDateChangeListener);
        setMonthCalendarBackground(this.attrs.showNumberBackground ? new NumBackground(this.attrs.numberBackgroundTextSize, this.attrs.numberBackgroundTextColor, this.attrs.numberBackgroundAlphaColor) : this.attrs.calendarBackground != null ? new CalendarBackground() {
            @Override
            public final Drawable getBackgroundDrawable(LocalDate localDate, int i4, int i5) {
                return this.f$0.lambda$new$2$NCalendar(localDate, i4, i5);
            }
        } : new WhiteBackground());
        setWeekCalendarBackground(new WhiteBackground());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.monthHeight);
        layoutParams.leftMargin = this.attrs.calendarLeftMargin;
        layoutParams.rightMargin = this.attrs.calendarRightMargin;
        addView(this.monthCalendar, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, this.weekHeight);
        layoutParams2.leftMargin = this.attrs.calendarLeftMargin;
        layoutParams2.rightMargin = this.attrs.calendarRightMargin;
        addView(this.weekCalendar, layoutParams2);
        this.monthValueAnimator = getValueAnimator(i2);
        this.monthStretchValueAnimator = getValueAnimator(i2);
        this.childViewValueAnimator = getValueAnimator(i2);
        this.childViewValueAnimator.addListener(new OnEndAnimatorListener() {
            @Override
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                NCalendar.this.callBackCalendarState();
            }
        });
        post(new Runnable() {
            @Override
            public void run() {
                NCalendar.this.monthCalendar.setVisibility(NCalendar.this.calendarState == CalendarState.MONTH ? 0 : 4);
                NCalendar.this.weekCalendar.setVisibility(NCalendar.this.calendarState != CalendarState.WEEK ? 4 : 0);
                float monthYOnWeekState = 0.0f;
                NCalendar.this.monthRect = new RectF(0.0f, 0.0f, NCalendar.this.monthCalendar.getMeasuredWidth(), NCalendar.this.monthCalendar.getMeasuredHeight());
                NCalendar.this.weekRect = new RectF(0.0f, 0.0f, NCalendar.this.weekCalendar.getMeasuredWidth(), NCalendar.this.weekCalendar.getMeasuredHeight());
                NCalendar.this.stretchMonthRect = new RectF(0.0f, 0.0f, NCalendar.this.monthCalendar.getMeasuredWidth(), NCalendar.this.stretchMonthHeight);
                MonthCalendar monthCalendar = NCalendar.this.monthCalendar;
                if (NCalendar.this.calendarState != CalendarState.MONTH) {
                    NCalendar nCalendar = NCalendar.this;
                    monthYOnWeekState = nCalendar.getMonthYOnWeekState(nCalendar.weekCalendar.getFirstDate());
                }
                monthCalendar.setY(monthYOnWeekState);
                NCalendar.this.childView.setY(NCalendar.this.calendarState == CalendarState.MONTH ? NCalendar.this.monthHeight : NCalendar.this.weekHeight);
                NCalendar.this.isInflateFinish = true;
            }
        });
    }

    private void autoScroll() {
        int i;
        int y = (int) this.childView.getY();
        if ((this.calendarState == CalendarState.MONTH || this.calendarState == CalendarState.MONTH_STRETCH) && y <= (i = this.monthHeight) && y >= (i * 4) / 5) {
            autoToMonthBySetY();
            return;
        }
        if ((this.calendarState == CalendarState.MONTH || this.calendarState == CalendarState.MONTH_STRETCH) && y <= (this.monthHeight * 4) / 5) {
            autoToWeekBySetY();
            return;
        }
        if ((this.calendarState == CalendarState.WEEK || this.calendarState == CalendarState.MONTH_STRETCH) && y < this.weekHeight * 2) {
            autoToWeekBySetY();
            return;
        }
        if ((this.calendarState == CalendarState.WEEK || this.calendarState == CalendarState.MONTH_STRETCH) && y >= this.weekHeight * 2 && y <= this.monthHeight) {
            autoToMonthBySetY();
            return;
        }
        int i2 = this.monthHeight;
        if (y < ((this.stretchMonthHeight - i2) / 2) + i2 && y >= i2) {
            autoToMonthFromStretch();
            return;
        }
        int i3 = this.monthHeight;
        if (y >= i3 + ((this.stretchMonthHeight - i3) / 2)) {
            autoToStretchFromMonth();
        }
    }

    private void autoToMonthBySetY() {
        this.monthValueAnimator.setFloatValues(this.monthCalendar.getY(), 0.0f);
        this.monthValueAnimator.start();
        this.childViewValueAnimator.setFloatValues(this.childView.getY(), this.monthHeight);
        this.childViewValueAnimator.start();
    }

    private void autoToMonthFromStretch() {
        this.monthStretchValueAnimator.setFloatValues(this.monthCalendar.getLayoutParams().height, this.monthHeight);
        this.monthStretchValueAnimator.start();
        this.childViewValueAnimator.setFloatValues(this.childView.getY(), this.monthHeight);
        this.childViewValueAnimator.start();
    }

    private void autoToStretchFromMonth() {
        this.monthStretchValueAnimator.setFloatValues(this.monthCalendar.getLayoutParams().height, this.stretchMonthHeight);
        this.monthStretchValueAnimator.start();
        this.childViewValueAnimator.setFloatValues(this.childView.getY(), this.stretchMonthHeight);
        this.childViewValueAnimator.start();
    }

    private void autoToWeekBySetY() {
        this.monthValueAnimator.setFloatValues(this.monthCalendar.getY(), getMonthCalendarAutoWeekEndY());
        this.monthValueAnimator.start();
        this.childViewValueAnimator.setFloatValues(this.childView.getY(), this.weekHeight);
        this.childViewValueAnimator.start();
    }

    private void callBackCalendarState() {
        int y = (int) this.childView.getY();
        if (y == this.weekHeight && this.calendarState != CalendarState.WEEK) {
            this.calendarState = CalendarState.WEEK;
            this.weekCalendar.setVisibility(0);
            this.monthCalendar.setVisibility(4);
            OnCalendarStateChangedListener onCalendarStateChangedListener = this.onCalendarStateChangedListener;
            if (onCalendarStateChangedListener != null) {
                onCalendarStateChangedListener.onCalendarStateChange(this.calendarState);
                return;
            }
            return;
        }
        if (y == this.monthHeight && this.calendarState != CalendarState.MONTH) {
            this.calendarState = CalendarState.MONTH;
            this.weekCalendar.setVisibility(4);
            this.monthCalendar.setVisibility(0);
            this.weekCalendar.jump(this.monthCalendar.getPivotDate(), getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
            OnCalendarStateChangedListener onCalendarStateChangedListener2 = this.onCalendarStateChangedListener;
            if (onCalendarStateChangedListener2 != null) {
                onCalendarStateChangedListener2.onCalendarStateChange(this.calendarState);
                return;
            }
            return;
        }
        if (y != this.stretchMonthHeight || this.calendarState == CalendarState.MONTH_STRETCH) {
            return;
        }
        this.calendarState = CalendarState.MONTH_STRETCH;
        this.weekCalendar.setVisibility(4);
        this.monthCalendar.setVisibility(0);
        this.weekCalendar.jump(this.monthCalendar.getPivotDate(), getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
        OnCalendarStateChangedListener onCalendarStateChangedListener3 = this.onCalendarStateChangedListener;
        if (onCalendarStateChangedListener3 != null) {
            onCalendarStateChangedListener3.onCalendarStateChange(this.calendarState);
        }
    }

    private boolean canNotScrollVerticallyTargetView() {
        View view;
        return this.isWeekHoldEnable || (view = this.targetView) == null || !view.canScrollVertically(-1);
    }

    private ValueAnimator getValueAnimator(int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(i);
        valueAnimator.addUpdateListener(this);
        return valueAnimator;
    }

    private boolean isInCalendar(float f, float f2) {
        if (this.calendarState == CalendarState.MONTH) {
            return this.monthRect.contains(f, f2);
        }
        if (this.calendarState == CalendarState.WEEK) {
            return this.weekRect.contains(f, f2);
        }
        if (this.calendarState == CalendarState.MONTH_STRETCH) {
            return this.stretchMonthRect.contains(f, f2);
        }
        return false;
    }

    protected MonthCalendar createMonth(Context context, AttributeSet attributeSet) {
        return new MonthCalendar(context, attributeSet);
    }

    protected WeekCalendar createWeek(Context context, AttributeSet attributeSet) {
        return new WeekCalendar(context, attributeSet);
    }

    protected void gestureMove(float f, int[] iArr) {
        int i;
        float y = this.monthCalendar.getY();
        float y2 = this.childView.getY();
        Log.d("NCalendar", "gestureMove() called with: dy = [" + f + "], consumed = [" + iArr + "]");
        ViewGroup.LayoutParams layoutParams = this.monthCalendar.getLayoutParams();
        int i2 = layoutParams.height;
        if (f > 0.0f) {
            int i3 = this.monthHeight;
            if (y2 == i3 && y == 0.0f) {
                if (this.isStretchCalendarEnable && i2 != i3) {
                    layoutParams.height = i3;
                    this.monthCalendar.setLayoutParams(layoutParams);
                }
                this.monthCalendar.setY((-getGestureMonthUpOffset(f)) + y);
                this.childView.setY((-getGestureChildUpOffset(f)) + y2);
                if (iArr != null) {
                    iArr[1] = (int) f;
                }
                scrolling(f);
                return;
            }
        }
        if (f < 0.0f && y2 == this.monthHeight && y == 0.0f && this.isStretchCalendarEnable) {
            float f2 = -f;
            layoutParams.height = (int) (layoutParams.height + getOffset(f2, this.stretchMonthHeight - i2));
            this.monthCalendar.setLayoutParams(layoutParams);
            this.childView.setY(y2 + getOffset(f2, this.stretchMonthHeight - y2));
            if (iArr != null) {
                iArr[1] = (int) f;
            }
            scrolling(f);
            return;
        }
        if (f > 0.0f) {
            int i4 = this.monthHeight;
            if (y2 <= i4 && y2 != this.weekHeight) {
                if (this.isStretchCalendarEnable && i2 != i4) {
                    layoutParams.height = i4;
                    this.monthCalendar.setLayoutParams(layoutParams);
                }
                this.monthCalendar.setY((-getGestureMonthUpOffset(f)) + y);
                this.childView.setY((-getGestureChildUpOffset(f)) + y2);
                if (iArr != null) {
                    iArr[1] = (int) f;
                }
                scrolling(f);
                return;
            }
        }
        if (f < 0.0f && y2 <= this.monthHeight && y2 >= this.weekHeight && ((!this.isWeekHoldEnable || this.calendarState != CalendarState.WEEK || iArr == null) && canNotScrollVerticallyTargetView())) {
            if (this.isStretchCalendarEnable && i2 != (i = this.monthHeight)) {
                layoutParams.height = i;
                this.monthCalendar.setLayoutParams(layoutParams);
            }
            this.monthCalendar.setY(getGestureMonthDownOffset(f) + y);
            this.childView.setY(getGestureChildDownOffset(f) + y2);
            if (iArr != null) {
                iArr[1] = (int) f;
            }
            scrolling(f);
            return;
        }
        if (f < 0.0f && y2 >= this.monthHeight) {
            if (y2 <= this.stretchMonthHeight && y == 0.0f && this.isStretchCalendarEnable) {
                float f3 = -f;
                layoutParams.height = (int) (layoutParams.height + getOffset(f3, r7 - i2));
                this.monthCalendar.setLayoutParams(layoutParams);
                this.childView.setY(y2 + getOffset(f3, this.stretchMonthHeight - y2));
                if (iArr != null) {
                    iArr[1] = (int) f;
                }
                scrolling(f);
                return;
            }
        }
        if (f <= 0.0f || y2 < this.monthHeight) {
            return;
        }
        if (y2 <= this.stretchMonthHeight && y == 0.0f && this.isStretchCalendarEnable) {
            float f4 = -f;
            layoutParams.height = (int) (layoutParams.height + getOffset(f4, r6 - i2));
            this.monthCalendar.setLayoutParams(layoutParams);
            this.childView.setY(y2 + getOffset(f4, this.stretchMonthHeight - y2));
            if (iArr != null) {
                iArr[1] = (int) f;
            }
            scrolling(f);
        }
    }

    @Override
    public Attrs getAttrs() {
        return this.attrs;
    }

    @Override
    public CalendarAdapter getCalendarAdapter() {
        return this.monthCalendar.getCalendarAdapter();
    }

    @Override
    public CalendarBackground getCalendarBackground() throws IllegalAccessException {
        throw new IllegalAccessException(getContext().getString(R.string.N_NCalendar_calendar_background_illegal));
    }

    @Override
    public CalendarPainter getCalendarPainter() {
        return this.monthCalendar.getCalendarPainter();
    }

    @Override
    public CalendarState getCalendarState() {
        return this.calendarState;
    }

    @Override
    public CheckModel getCheckModel() {
        return this.monthCalendar.getCheckModel();
    }

    @Override
    public List<LocalDate> getCurrPagerCheckDateList() {
        return this.calendarState == CalendarState.WEEK ? this.weekCalendar.getCurrPagerCheckDateList() : this.monthCalendar.getCurrPagerCheckDateList();
    }

    @Override
    public List<LocalDate> getCurrPagerDateList() {
        return this.calendarState == CalendarState.WEEK ? this.weekCalendar.getCurrPagerDateList() : this.monthCalendar.getCurrPagerDateList();
    }

    protected abstract float getGestureChildDownOffset(float f);

    protected abstract float getGestureChildUpOffset(float f);

    protected abstract float getGestureMonthDownOffset(float f);

    protected abstract float getGestureMonthUpOffset(float f);

    protected abstract float getMonthCalendarAutoWeekEndY();

    protected abstract float getMonthYOnWeekState(LocalDate localDate);

    protected float getOffset(float f, float f2) {
        return Math.min(f, f2);
    }

    @Override
    public List<LocalDate> getTotalCheckedDateList() {
        return this.calendarState == CalendarState.WEEK ? this.weekCalendar.getTotalCheckedDateList() : this.monthCalendar.getTotalCheckedDateList();
    }

    protected Attrs initAttrs(Attrs attrs) {
        return attrs;
    }

    protected void initCalendarPainter() {
        setCalendarPainter(new InnerPainter(getContext(), this));
    }

    protected boolean isChildWeekState() {
        return this.childView.getY() <= ((float) this.weekHeight);
    }

    protected boolean isMonthCalendarWeekState() {
        return this.monthCalendar.getY() <= ((float) (-this.monthCalendar.getPivotDistanceFromTop()));
    }

    @Override
    public void jumpDate(int i, int i2, int i3) {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.jumpDate(i, i2, i3);
        } else {
            this.monthCalendar.jumpDate(i, i2, i3);
        }
    }

    @Override
    public void jumpDate(String str) {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.jumpDate(str);
        } else {
            this.monthCalendar.jumpDate(str);
        }
    }

    @Override
    public void jumpDate(LocalDate localDate) {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.jumpDate(localDate);
        } else {
            this.monthCalendar.jumpDate(localDate);
        }
    }

    @Override
    public void jumpMonth(int i, int i2) {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.jumpMonth(i, i2);
        } else {
            this.monthCalendar.jumpMonth(i, i2);
        }
    }

    public void lambda$new$0$NCalendar(LocalDate localDate) {
        this.monthCalendar.setY(getMonthYOnWeekState(localDate));
    }

    public void lambda$new$1$NCalendar(BaseCalendar baseCalendar, final LocalDate localDate, List list) {
        int y = (int) this.childView.getY();
        if (baseCalendar == this.monthCalendar && (y == this.monthHeight || y == this.stretchMonthHeight)) {
            this.weekCalendar.exchangeCheckedDateList(list);
            this.weekCalendar.jump(localDate, getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
        } else if (baseCalendar == this.weekCalendar && y == this.weekHeight) {
            this.monthCalendar.exchangeCheckedDateList(list);
            this.monthCalendar.jump(localDate, getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
            this.monthCalendar.post(new Runnable() {
                @Override
                public final void run() {
                    this.f$0.lambda$new$0$NCalendar(localDate);
                }
            });
        }
    }

    public Drawable lambda$new$2$NCalendar(LocalDate localDate, int i, int i2) {
        return this.attrs.calendarBackground;
    }

    @Override
    public void notifyCalendar() {
        this.monthCalendar.notifyCalendar();
        this.weekCalendar.notifyCalendar();
    }

    @Override
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (valueAnimator == this.monthValueAnimator) {
            this.monthCalendar.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            return;
        }
        if (valueAnimator == this.monthStretchValueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ViewGroup.LayoutParams layoutParams = this.monthCalendar.getLayoutParams();
            layoutParams.height = (int) fFloatValue;
            this.monthCalendar.setLayoutParams(layoutParams);
            return;
        }
        if (valueAnimator == this.childViewValueAnimator) {
            float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float y = fFloatValue2 - this.childView.getY();
            this.childView.setY(fFloatValue2);
            scrolling((int) (-y));
        }
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() != 3) {
            throw new RuntimeException(getContext().getString(R.string.N_NCalendar_child_num));
        }
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) != this.monthCalendar && getChildAt(i) != this.weekCalendar) {
                View childAt = getChildAt(i);
                this.childView = childAt;
                if (childAt.getBackground() == null) {
                    this.childView.setBackgroundColor(-1);
                }
            }
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.isInflateFinish) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downY = motionEvent.getY();
            this.downX = motionEvent.getX();
            this.lastY = this.downY;
            this.targetView = ViewUtil.getTargetView(getContext(), this.childView);
        } else if (action == 2) {
            float fAbs = Math.abs(this.downY - motionEvent.getY());
            boolean zIsInCalendar = isInCalendar(this.downX, this.downY);
            if (fAbs > 50.0f && zIsInCalendar) {
                return true;
            }
            if (this.targetView == null && fAbs > 50.0f) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.monthCalendar.bindChildView(this.childView);
        int measuredWidth = getMeasuredWidth();
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft();
        int paddingLeft3 = getPaddingLeft() + this.attrs.calendarLeftMargin;
        WeekCalendar weekCalendar = this.weekCalendar;
        weekCalendar.layout(paddingLeft3, 0, weekCalendar.getMeasuredWidth() + paddingLeft3, this.weekHeight);
        if (this.childView.getY() < this.monthHeight || !this.isStretchCalendarEnable) {
            MonthCalendar monthCalendar = this.monthCalendar;
            monthCalendar.layout(paddingLeft3, 0, monthCalendar.getMeasuredWidth() + paddingLeft3, this.monthHeight);
        } else {
            MonthCalendar monthCalendar2 = this.monthCalendar;
            monthCalendar2.layout(paddingLeft3, 0, monthCalendar2.getMeasuredWidth() + paddingLeft3, this.stretchMonthHeight);
        }
        View view = this.childView;
        view.layout(paddingLeft, this.monthHeight, measuredWidth - paddingLeft2, view.getMeasuredHeight() + this.monthHeight);
    }

    @Override
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.childView.getLayoutParams().height = getMeasuredHeight() - this.weekHeight;
        super.onMeasure(i, i2);
    }

    @Override
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public boolean onNestedPreFling(View view, float f, float f2) {
        return this.childView.getY() != ((float) this.weekHeight);
    }

    @Override
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        gestureMove(i2, iArr);
    }

    @Override
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
    }

    @Override
    public void onNestedScrollAccepted(View view, View view2, int i) {
    }

    @Override
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return true;
    }

    @Override
    public void onStopNestedScroll(View view) {
        int y = (int) this.childView.getY();
        if (y == this.monthHeight || y == this.weekHeight || y == this.stretchMonthHeight) {
            callBackCalendarState();
        } else {
            autoScroll();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            this.isFirstScroll = true;
            autoScroll();
        } else if (action == 2) {
            float y = motionEvent.getY();
            float f = this.lastY - y;
            if (this.isFirstScroll) {
                if (f > 50.0f) {
                    f -= 50.0f;
                } else if (f < -50.0f) {
                    f += 50.0f;
                }
                this.isFirstScroll = false;
            }
            gestureMove(f, null);
            this.lastY = y;
        } else if (action == 3) {
        }
        return true;
    }

    protected void scrolling(float f) {
        setWeekVisible(f > 0.0f);
        updateSlideDistance((int) this.childView.getY());
        OnCalendarScrollingListener onCalendarScrollingListener = this.onCalendarScrollingListener;
        if (onCalendarScrollingListener != null) {
            onCalendarScrollingListener.onCalendarScrolling(f);
        }
    }

    @Override
    public void setCalendarAdapter(CalendarAdapter calendarAdapter) {
        this.monthCalendar.setCalendarAdapter(calendarAdapter);
        this.weekCalendar.setCalendarAdapter(calendarAdapter);
    }

    @Override
    public void setCalendarBackground(CalendarBackground calendarBackground) throws IllegalAccessException {
        throw new IllegalAccessException(getContext().getString(R.string.N_NCalendar_set_calendar_background_illegal));
    }

    @Override
    public void setCalendarPainter(CalendarPainter calendarPainter) {
        this.monthCalendar.setCalendarPainter(calendarPainter);
        this.weekCalendar.setCalendarPainter(calendarPainter);
    }

    @Override
    public void setCalendarState(CalendarState calendarState) {
        if (calendarState == CalendarState.MONTH_STRETCH) {
            throw new RuntimeException(getContext().getString(R.string.N_calendarState_illegal));
        }
        this.calendarState = calendarState;
    }

    @Override
    public void setCheckMode(CheckModel checkModel) {
        this.monthCalendar.setCheckMode(checkModel);
        this.weekCalendar.setCheckMode(checkModel);
    }

    @Override
    public void setCheckedDates(List<String> list) {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.setCheckedDates(list);
        } else {
            this.monthCalendar.setCheckedDates(list);
        }
    }

    @Override
    public void setDateInterval(String str, String str2) {
        this.monthCalendar.setDateInterval(str, str2);
        this.weekCalendar.setDateInterval(str, str2);
    }

    @Override
    public void setDateInterval(String str, String str2, String str3) {
        this.monthCalendar.setDateInterval(str, str2, str3);
        this.weekCalendar.setDateInterval(str, str2, str3);
    }

    @Override
    public void setDefaultCheckedFirstDate(boolean z) {
        this.monthCalendar.setDefaultCheckedFirstDate(z);
        this.weekCalendar.setDefaultCheckedFirstDate(z);
    }

    @Override
    public void setInitializeDate(String str) {
        this.monthCalendar.setInitializeDate(str);
        this.weekCalendar.setInitializeDate(str);
    }

    @Override
    public void setLastNextMonthClickEnable(boolean z) {
        this.monthCalendar.setLastNextMonthClickEnable(z);
        this.weekCalendar.setLastNextMonthClickEnable(z);
    }

    @Override
    public void setMonthCalendarBackground(CalendarBackground calendarBackground) {
        this.monthCalendar.setCalendarBackground(calendarBackground);
    }

    @Override
    public void setMultipleCount(int i, MultipleCountModel multipleCountModel) {
        this.monthCalendar.setMultipleCount(i, multipleCountModel);
        this.weekCalendar.setMultipleCount(i, multipleCountModel);
    }

    @Override
    public void setOnCalendarChangedListener(OnCalendarChangedListener onCalendarChangedListener) {
        this.monthCalendar.setOnCalendarChangedListener(onCalendarChangedListener);
        this.weekCalendar.setOnCalendarChangedListener(onCalendarChangedListener);
    }

    @Override
    public void setOnCalendarMultipleChangedListener(OnCalendarMultipleChangedListener onCalendarMultipleChangedListener) {
        this.monthCalendar.setOnCalendarMultipleChangedListener(onCalendarMultipleChangedListener);
        this.weekCalendar.setOnCalendarMultipleChangedListener(onCalendarMultipleChangedListener);
    }

    @Override
    public void setOnCalendarScrollingListener(OnCalendarScrollingListener onCalendarScrollingListener) {
        this.onCalendarScrollingListener = onCalendarScrollingListener;
    }

    @Override
    public void setOnCalendarStateChangedListener(OnCalendarStateChangedListener onCalendarStateChangedListener) {
        this.onCalendarStateChangedListener = onCalendarStateChangedListener;
    }

    @Override
    public void setOnClickDisableDateListener(OnClickDisableDateListener onClickDisableDateListener) {
        this.monthCalendar.setOnClickDisableDateListener(onClickDisableDateListener);
        this.weekCalendar.setOnClickDisableDateListener(onClickDisableDateListener);
    }

    @Override
    public void setScrollEnable(boolean z) {
        this.monthCalendar.setScrollEnable(z);
        this.weekCalendar.setScrollEnable(z);
    }

    @Override
    public void setStretchCalendarEnable(boolean z) {
        this.isStretchCalendarEnable = z;
    }

    @Override
    public void setWeekCalendarBackground(CalendarBackground calendarBackground) {
        this.weekCalendar.setCalendarBackground(calendarBackground);
    }

    @Override
    public void setWeekHoldEnable(boolean z) {
        this.isWeekHoldEnable = z;
    }

    protected abstract void setWeekVisible(boolean z);

    @Override
    public void toLastPager() {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.toLastPager();
        } else {
            this.monthCalendar.toLastPager();
        }
    }

    @Override
    public void toMonth() {
        if (this.calendarState == CalendarState.WEEK) {
            autoToMonthBySetY();
        } else if (this.calendarState == CalendarState.MONTH_STRETCH) {
            autoToMonthFromStretch();
        }
    }

    @Override
    public void toNextPager() {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.toNextPager();
        } else {
            this.monthCalendar.toNextPager();
        }
    }

    @Override
    public void toStretch() {
        if (this.calendarState == CalendarState.MONTH) {
            autoToStretchFromMonth();
        }
    }

    @Override
    public void toToday() {
        if (this.calendarState == CalendarState.WEEK) {
            this.weekCalendar.toToday();
        } else {
            this.monthCalendar.toToday();
        }
    }

    @Override
    public void toWeek() {
        if (this.calendarState == CalendarState.MONTH) {
            autoToWeekBySetY();
        }
    }

    @Override
    public void updateSlideDistance(int i) {
        this.monthCalendar.updateSlideDistance(i - this.weekHeight);
        this.weekCalendar.updateSlideDistance(i - this.weekHeight);
    }
}
