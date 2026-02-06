package com.necer.listener;

import com.necer.calendar.BaseCalendar;
import java.util.List;
import org.joda.time.LocalDate;

public interface OnMWDateChangeListener {
    void onMwDateChange(BaseCalendar baseCalendar, LocalDate localDate, List<LocalDate> list);
}
