package com.necer.utils;

import com.necer.entity.CalendarDate;
import com.necer.entity.Lunar;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.LocalDate;
import org.joda.time.Months;
import org.joda.time.Weeks;

public class CalendarUtil {
    public static CalendarDate getCalendarDate(LocalDate localDate) {
        StringBuilder sb;
        CalendarDate calendarDate = new CalendarDate();
        int year = localDate.getYear();
        int monthOfYear = localDate.getMonthOfYear();
        int dayOfMonth = localDate.getDayOfMonth();
        Lunar lunar = LunarUtil.getLunar(year, monthOfYear, dayOfMonth);
        LocalDate localDatePlusDays = localDate.plusDays(1);
        Lunar lunar2 = LunarUtil.getLunar(localDatePlusDays.getYear(), localDatePlusDays.getMonthOfYear(), localDatePlusDays.getDayOfMonth());
        calendarDate.lunar = lunar;
        calendarDate.localDate = localDate;
        StringBuilder sb2 = new StringBuilder();
        if (monthOfYear < 10) {
            sb = new StringBuilder();
            sb.append("0");
            sb.append(monthOfYear);
        } else {
            sb = new StringBuilder();
            sb.append(monthOfYear);
            sb.append("");
        }
        sb2.append(sb.toString());
        sb2.append(dayOfMonth);
        calendarDate.solarTerm = SolarTermUtil.getSolatName(year, sb2.toString());
        calendarDate.solarHoliday = HolidayUtil.getSolarHoliday(year, monthOfYear, dayOfMonth);
        calendarDate.lunarHoliday = HolidayUtil.getLunarHoliday(lunar, lunar2);
        return calendarDate;
    }

    public static List<String> getHolidayList() {
        return HolidayUtil.holidayList;
    }

    public static int getIntervalMonths(LocalDate localDate, LocalDate localDate2) {
        return Months.monthsBetween(localDate.withDayOfMonth(1), localDate2.withDayOfMonth(1)).getMonths();
    }

    public static int getIntervalWeek(LocalDate localDate, LocalDate localDate2, int i) {
        LocalDate sunFirstDayOfWeek;
        LocalDate sunFirstDayOfWeek2;
        if (i == 301) {
            sunFirstDayOfWeek = getMonFirstDayOfWeek(localDate);
            sunFirstDayOfWeek2 = getMonFirstDayOfWeek(localDate2);
        } else {
            sunFirstDayOfWeek = getSunFirstDayOfWeek(localDate);
            sunFirstDayOfWeek2 = getSunFirstDayOfWeek(localDate2);
        }
        return Weeks.weeksBetween(sunFirstDayOfWeek, sunFirstDayOfWeek2).getWeeks();
    }

    public static LocalDate getMonFirstDayOfWeek(LocalDate localDate) {
        return localDate.dayOfWeek().withMinimumValue();
    }

    public static List<LocalDate> getMonthCalendar(LocalDate localDate, int i, boolean z) {
        LocalDate localDatePlusMonths = localDate.plusMonths(-1);
        LocalDate localDatePlusMonths2 = localDate.plusMonths(1);
        int maximumValue = localDate.dayOfMonth().getMaximumValue();
        int maximumValue2 = localDatePlusMonths.dayOfMonth().getMaximumValue();
        int dayOfWeek = new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), 1).getDayOfWeek();
        int dayOfWeek2 = new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), maximumValue).getDayOfWeek();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (i == 301) {
            for (int i3 = 0; i3 < dayOfWeek - 1; i3++) {
                arrayList.add(new LocalDate(localDatePlusMonths.getYear(), localDatePlusMonths.getMonthOfYear(), maximumValue2 - ((dayOfWeek - i3) - 2)));
            }
            int i4 = 0;
            while (i4 < maximumValue) {
                i4++;
                arrayList.add(new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), i4));
            }
            int i5 = 0;
            while (i5 < 7 - dayOfWeek2) {
                i5++;
                arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i5));
            }
        } else {
            if (dayOfWeek != 7) {
                for (int i6 = 0; i6 < dayOfWeek; i6++) {
                    arrayList.add(new LocalDate(localDatePlusMonths.getYear(), localDatePlusMonths.getMonthOfYear(), maximumValue2 - ((dayOfWeek - i6) - 1)));
                }
            }
            int i7 = 0;
            while (i7 < maximumValue) {
                i7++;
                arrayList.add(new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), i7));
            }
            if (dayOfWeek2 == 7) {
                dayOfWeek2 = 0;
            }
            int i8 = 0;
            while (i8 < 6 - dayOfWeek2) {
                i8++;
                arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i8));
            }
        }
        if (arrayList.size() == 28) {
            int i9 = 0;
            while (i9 < 7) {
                i9++;
                arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i9));
            }
        }
        if (z && arrayList.size() == 35) {
            int dayOfMonth = ((LocalDate) arrayList.get(arrayList.size() - 1)).getDayOfMonth();
            if (dayOfMonth == maximumValue) {
                while (i2 < 7) {
                    i2++;
                    arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i2));
                }
            } else {
                while (i2 < 7) {
                    arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), dayOfMonth + i2 + 1));
                    i2++;
                }
            }
        }
        return arrayList;
    }

    public static LocalDate getSunFirstDayOfWeek(LocalDate localDate) {
        return localDate.dayOfWeek().get() == 7 ? localDate : localDate.minusWeeks(1).withDayOfWeek(7);
    }

    public static List<LocalDate> getWeekCalendar(LocalDate localDate, int i) {
        ArrayList arrayList = new ArrayList();
        LocalDate monFirstDayOfWeek = i == 301 ? getMonFirstDayOfWeek(localDate) : getSunFirstDayOfWeek(localDate);
        for (int i2 = 0; i2 < 7; i2++) {
            arrayList.add(monFirstDayOfWeek.plusDays(i2));
        }
        return arrayList;
    }

    public static List<String> getWorkdayList() {
        return HolidayUtil.workdayList;
    }

    public static boolean isEqualsMonth(LocalDate localDate, LocalDate localDate2) {
        return localDate.getYear() == localDate2.getYear() && localDate.getMonthOfYear() == localDate2.getMonthOfYear();
    }

    public static boolean isLastMonth(LocalDate localDate, LocalDate localDate2) {
        return localDate.getMonthOfYear() == localDate2.plusMonths(-1).getMonthOfYear();
    }

    public static boolean isNextMonth(LocalDate localDate, LocalDate localDate2) {
        return localDate.getMonthOfYear() == localDate2.plusMonths(1).getMonthOfYear();
    }

    public static boolean isToday(LocalDate localDate) {
        return new LocalDate().equals(localDate);
    }

    public static String toFormat(LocalDate localDate) {
        return localDate.toString("yyyy-MM-dd");
    }
}
