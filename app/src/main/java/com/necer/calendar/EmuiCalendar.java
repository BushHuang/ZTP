package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import com.necer.enumeration.CalendarState;
import org.joda.time.LocalDate;

public class EmuiCalendar extends NCalendar {
    public EmuiCalendar(Context context, AttributeSet attributeSet) {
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
        return getGestureChildDownOffset(f);
    }

    @Override
    protected float getGestureMonthUpOffset(float f) {
        return getGestureChildUpOffset(f);
    }

    @Override
    protected float getMonthCalendarAutoWeekEndY() {
        return ((-this.monthHeight) * 4.0f) / 5.0f;
    }

    @Override
    protected float getMonthYOnWeekState(LocalDate localDate) {
        return this.weekHeight - this.monthHeight;
    }

    @Override
    protected void setWeekVisible(boolean z) {
        if (this.monthCalendar.getVisibility() != 0) {
            this.monthCalendar.setVisibility(0);
        }
        if (this.calendarState == CalendarState.MONTH && isMonthCalendarWeekState() && z && this.weekCalendar.getVisibility() != 0) {
            this.weekCalendar.setVisibility(0);
            return;
        }
        if (this.calendarState == CalendarState.WEEK && this.monthCalendar.getY() <= (-this.monthCalendar.getDistanceFromTop(this.weekCalendar.getFirstDate())) && this.weekCalendar.getVisibility() != 0) {
            this.weekCalendar.setVisibility(0);
        } else {
            if (this.monthCalendar.getY() < (-this.monthCalendar.getDistanceFromTop(this.weekCalendar.getFirstDate())) || z || this.weekCalendar.getVisibility() == 4) {
                return;
            }
            this.weekCalendar.setVisibility(4);
        }
    }
}
