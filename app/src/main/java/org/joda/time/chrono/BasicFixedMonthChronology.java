package org.joda.time.chrono;

import org.joda.time.Chronology;

abstract class BasicFixedMonthChronology extends BasicChronology {
    static final long MILLIS_PER_MONTH = 2592000000L;
    static final long MILLIS_PER_YEAR = 31557600000L;
    static final int MONTH_LENGTH = 30;
    private static final long serialVersionUID = 261387371998L;

    BasicFixedMonthChronology(Chronology chronology, Object obj, int i) {
        super(chronology, obj, i);
    }

    @Override
    long getAverageMillisPerMonth() {
        return 2592000000L;
    }

    @Override
    long getAverageMillisPerYear() {
        return 31557600000L;
    }

    @Override
    long getAverageMillisPerYearDividedByTwo() {
        return 15778800000L;
    }

    @Override
    int getDayOfMonth(long j) {
        return ((getDayOfYear(j) - 1) % 30) + 1;
    }

    @Override
    int getDaysInMonthMax() {
        return 30;
    }

    @Override
    int getDaysInMonthMax(int i) {
        return i != 13 ? 30 : 6;
    }

    @Override
    int getDaysInYearMonth(int i, int i2) {
        if (i2 != 13) {
            return 30;
        }
        return isLeapYear(i) ? 6 : 5;
    }

    @Override
    int getMaxMonth() {
        return 13;
    }

    @Override
    int getMonthOfYear(long j) {
        return ((getDayOfYear(j) - 1) / 30) + 1;
    }

    @Override
    int getMonthOfYear(long j, int i) {
        return ((int) ((j - getYearMillis(i)) / 2592000000L)) + 1;
    }

    @Override
    long getTotalMillisByYearMonth(int i, int i2) {
        return (i2 - 1) * 2592000000L;
    }

    @Override
    long getYearDifference(long j, long j2) {
        int year = getYear(j);
        int year2 = getYear(j2);
        long yearMillis = j - getYearMillis(year);
        int i = year - year2;
        if (yearMillis < j2 - getYearMillis(year2)) {
            i--;
        }
        return i;
    }

    @Override
    boolean isLeapYear(int i) {
        return (i & 3) == 3;
    }

    @Override
    long setYear(long j, int i) {
        int dayOfYear = getDayOfYear(j, getYear(j));
        int millisOfDay = getMillisOfDay(j);
        if (dayOfYear > 365 && !isLeapYear(i)) {
            dayOfYear--;
        }
        return getYearMonthDayMillis(i, 1, dayOfYear) + millisOfDay;
    }
}
