package com.necer.adapter;

import android.content.Context;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarType;
import org.joda.time.LocalDate;

public class MonthPagerAdapter extends BasePagerAdapter {
    public MonthPagerAdapter(Context context, BaseCalendar baseCalendar) {
        super(context, baseCalendar);
    }

    @Override
    protected CalendarType getCalendarType() {
        return CalendarType.MONTH;
    }

    @Override
    protected LocalDate getPageInitializeDate(int i) {
        return getInitializeDate().plusMonths(i - getPageCurrIndex());
    }
}
