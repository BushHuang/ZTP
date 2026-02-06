package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import com.necer.enumeration.CalendarState;

public class Miui9Calendar extends MiuiCalendar {
    public Miui9Calendar(Context context, AttributeSet attributeSet) {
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
        return getOffset(Math.abs(f), Math.abs(this.monthCalendar.getY()));
    }

    @Override
    protected float getGestureMonthUpOffset(float f) {
        float distanceFromTop;
        float fAbs;
        if (this.calendarState == CalendarState.MONTH) {
            distanceFromTop = this.monthCalendar.getPivotDistanceFromTop();
            fAbs = Math.abs(this.monthCalendar.getY());
        } else {
            distanceFromTop = this.monthCalendar.getDistanceFromTop(this.weekCalendar.getFirstDate());
            fAbs = Math.abs(this.monthCalendar.getY());
        }
        return getOffset(f, distanceFromTop - fAbs);
    }
}
