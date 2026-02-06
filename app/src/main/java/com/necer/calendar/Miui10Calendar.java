package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import com.necer.enumeration.CalendarState;

public class Miui10Calendar extends MiuiCalendar {
    public Miui10Calendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected float getGestureChildDownOffset(float f) {
        return getOffset(Math.abs(f), this.monthHeight - this.childView.getY());
    }

    @Override
    protected float getGestureChildUpOffset(float f) {
        return getOffset(f, this.childView.getY() - this.weekHeight);
    }

    @Override
    protected float getGestureMonthDownOffset(float f) {
        return getOffset(Math.abs(((this.calendarState == CalendarState.MONTH ? this.monthCalendar.getPivotDistanceFromTop() : this.monthCalendar.getDistanceFromTop(this.weekCalendar.getFirstDate())) * f) / (this.monthHeight - this.weekHeight)), Math.abs(this.monthCalendar.getY()));
    }

    @Override
    protected float getGestureMonthUpOffset(float f) {
        float distanceFromTop;
        int distanceFromTop2;
        if (this.calendarState == CalendarState.MONTH) {
            distanceFromTop = this.monthCalendar.getPivotDistanceFromTop() - Math.abs(this.monthCalendar.getY());
            distanceFromTop2 = this.monthCalendar.getPivotDistanceFromTop();
        } else {
            distanceFromTop = this.monthCalendar.getDistanceFromTop(this.weekCalendar.getFirstDate()) - Math.abs(this.monthCalendar.getY());
            distanceFromTop2 = this.monthCalendar.getDistanceFromTop(this.weekCalendar.getFirstDate());
        }
        return getOffset((distanceFromTop2 * f) / (this.monthHeight - this.weekHeight), distanceFromTop);
    }
}
