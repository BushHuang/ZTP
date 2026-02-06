package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.field.FieldUtils;
import org.joda.time.field.ImpreciseDateTimeField;

final class BasicWeekyearDateTimeField extends ImpreciseDateTimeField {
    private static final long WEEK_53 = 31449600000L;
    private static final long serialVersionUID = 6215066916806820644L;
    private final BasicChronology iChronology;

    BasicWeekyearDateTimeField(BasicChronology basicChronology) {
        super(DateTimeFieldType.weekyear(), basicChronology.getAverageMillisPerYear());
        this.iChronology = basicChronology;
    }

    private Object readResolve() {
        return this.iChronology.weekyear();
    }

    @Override
    public long add(long j, int i) {
        return i == 0 ? j : set(j, get(j) + i);
    }

    @Override
    public long add(long j, long j2) {
        return add(j, FieldUtils.safeToInt(j2));
    }

    @Override
    public long addWrapField(long j, int i) {
        return add(j, i);
    }

    @Override
    public int get(long j) {
        return this.iChronology.getWeekyear(j);
    }

    @Override
    public long getDifferenceAsLong(long j, long j2) {
        if (j < j2) {
            return -getDifference(j2, j);
        }
        int i = get(j);
        int i2 = get(j2);
        long jRemainder = remainder(j);
        long jRemainder2 = remainder(j2);
        if (jRemainder2 >= 31449600000L && this.iChronology.getWeeksInYear(i) <= 52) {
            jRemainder2 -= 604800000;
        }
        int i3 = i - i2;
        if (jRemainder < jRemainder2) {
            i3--;
        }
        return i3;
    }

    @Override
    public int getLeapAmount(long j) {
        BasicChronology basicChronology = this.iChronology;
        return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j)) - 52;
    }

    @Override
    public DurationField getLeapDurationField() {
        return this.iChronology.weeks();
    }

    @Override
    public int getMaximumValue() {
        return this.iChronology.getMaxYear();
    }

    @Override
    public int getMinimumValue() {
        return this.iChronology.getMinYear();
    }

    @Override
    public DurationField getRangeDurationField() {
        return null;
    }

    @Override
    public boolean isLeap(long j) {
        BasicChronology basicChronology = this.iChronology;
        return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j)) > 52;
    }

    @Override
    public boolean isLenient() {
        return false;
    }

    @Override
    public long remainder(long j) {
        return j - roundFloor(j);
    }

    @Override
    public long roundFloor(long j) {
        long jRoundFloor = this.iChronology.weekOfWeekyear().roundFloor(j);
        return this.iChronology.getWeekOfWeekyear(jRoundFloor) > 1 ? jRoundFloor - ((r0 - 1) * 604800000) : jRoundFloor;
    }

    @Override
    public long set(long j, int i) {
        FieldUtils.verifyValueBounds(this, Math.abs(i), this.iChronology.getMinYear(), this.iChronology.getMaxYear());
        int i2 = get(j);
        if (i2 == i) {
            return j;
        }
        int dayOfWeek = this.iChronology.getDayOfWeek(j);
        int weeksInYear = this.iChronology.getWeeksInYear(i2);
        int weeksInYear2 = this.iChronology.getWeeksInYear(i);
        if (weeksInYear2 < weeksInYear) {
            weeksInYear = weeksInYear2;
        }
        int weekOfWeekyear = this.iChronology.getWeekOfWeekyear(j);
        if (weekOfWeekyear <= weeksInYear) {
            weeksInYear = weekOfWeekyear;
        }
        long year = this.iChronology.setYear(j, i);
        int i3 = get(year);
        if (i3 < i) {
            year += 604800000;
        } else if (i3 > i) {
            year -= 604800000;
        }
        return this.iChronology.dayOfWeek().set(year + ((weeksInYear - this.iChronology.getWeekOfWeekyear(year)) * 604800000), dayOfWeek);
    }
}
