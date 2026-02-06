package com.necer.adapter;

import android.content.Context;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarType;
import org.joda.time.LocalDate;

public class WeekPagerAdapter extends BasePagerAdapter {
    public WeekPagerAdapter(Context context, BaseCalendar baseCalendar) {
        super(context, baseCalendar);
    }

    @Override
    protected CalendarType getCalendarType() {
        return CalendarType.WEEK;
    }

    @Override
    protected LocalDate getPageInitializeDate(int i) {
        return getInitializeDate().plusDays((i - getPageCurrIndex()) * 7);
    }
}
