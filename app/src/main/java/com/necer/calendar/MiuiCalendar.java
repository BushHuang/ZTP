package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import com.necer.enumeration.CalendarState;
import org.joda.time.LocalDate;

public abstract class MiuiCalendar extends NCalendar {
    public MiuiCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected float getMonthCalendarAutoWeekEndY() {
        return -(this.calendarState == CalendarState.MONTH ? this.monthCalendar.getPivotDistanceFromTop() : this.monthCalendar.getDistanceFromTop(this.weekCalendar.getFirstDate()));
    }

    @Override
    protected float getMonthYOnWeekState(LocalDate localDate) {
        return -this.monthCalendar.getDistanceFromTop(localDate);
    }

    @Override
    protected void setWeekVisible(boolean z) {
        if (isChildWeekState()) {
            if (this.weekCalendar.getVisibility() != 0) {
                this.weekCalendar.setVisibility(0);
            }
            if (this.monthCalendar.getVisibility() != 4) {
                this.monthCalendar.setVisibility(4);
                return;
            }
            return;
        }
        if (this.weekCalendar.getVisibility() != 4) {
            this.weekCalendar.setVisibility(4);
        }
        if (this.monthCalendar.getVisibility() != 0) {
            this.monthCalendar.setVisibility(0);
        }
    }
}
