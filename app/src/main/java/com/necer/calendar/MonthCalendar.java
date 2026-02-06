package com.necer.calendar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.necer.adapter.BasePagerAdapter;
import com.necer.adapter.MonthPagerAdapter;
import com.necer.utils.CalendarUtil;
import org.joda.time.LocalDate;

public class MonthCalendar extends BaseCalendar {
    private View childView;
    public Rect clipBounds;
    public float clipMonthAddSize;
    public boolean openClipMonth;

    public MonthCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.clipMonthAddSize = 0.0f;
        this.clipBounds = new Rect();
        this.openClipMonth = getAttrs().openClipMonth;
        this.clipMonthAddSize = getAttrs().clipMonthAddSize;
    }

    private void clip() {
        float vBottom = getVBottom() - getChildVTop();
        if (vBottom <= 0.0f) {
            setClipBounds(null);
            return;
        }
        this.clipBounds.left = 0;
        this.clipBounds.right = getMeasuredWidth();
        this.clipBounds.top = 0;
        this.clipBounds.bottom = ((int) (getMeasuredHeight() - vBottom)) + 1;
        setClipBounds(this.clipBounds);
    }

    private float getChildVTop() {
        View view = this.childView;
        if (view == null) {
            return 0.0f;
        }
        return view.getY() + this.clipMonthAddSize;
    }

    private float getVBottom() {
        return (getBottom() - getPaddingTop()) + getY();
    }

    public void bindChildView(View view) {
        this.childView = view;
    }

    @Override
    protected LocalDate getIntervalDate(LocalDate localDate, int i) {
        return localDate.plusMonths(i);
    }

    @Override
    protected BasePagerAdapter getPagerAdapter(Context context, BaseCalendar baseCalendar) {
        return new MonthPagerAdapter(context, baseCalendar);
    }

    @Override
    protected int getTwoDateCount(LocalDate localDate, LocalDate localDate2, int i) {
        return CalendarUtil.getIntervalMonths(localDate, localDate2);
    }

    @Override
    public void setY(float f) {
        super.setY(f);
        if (this.openClipMonth) {
            clip();
        }
    }
}
