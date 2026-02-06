package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import com.necer.adapter.BasePagerAdapter;
import com.necer.adapter.WeekPagerAdapter;
import com.necer.utils.CalendarUtil;
import org.joda.time.LocalDate;

public class WeekCalendar extends BaseCalendar {
    public WeekCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected LocalDate getIntervalDate(LocalDate localDate, int i) {
        return localDate.plusWeeks(i);
    }

    @Override
    protected BasePagerAdapter getPagerAdapter(Context context, BaseCalendar baseCalendar) {
        return new WeekPagerAdapter(context, baseCalendar);
    }

    @Override
    protected int getTwoDateCount(LocalDate localDate, LocalDate localDate2, int i) {
        return CalendarUtil.getIntervalWeek(localDate, localDate2, i);
    }
}
