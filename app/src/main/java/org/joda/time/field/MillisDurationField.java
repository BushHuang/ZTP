package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

public final class MillisDurationField extends DurationField implements Serializable {
    public static final DurationField INSTANCE = new MillisDurationField();
    private static final long serialVersionUID = 2656707858124633367L;

    private MillisDurationField() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override
    public long add(long j, int i) {
        return FieldUtils.safeAdd(j, i);
    }

    @Override
    public long add(long j, long j2) {
        return FieldUtils.safeAdd(j, j2);
    }

    @Override
    public int compareTo(DurationField durationField) {
        long unitMillis = durationField.getUnitMillis();
        long unitMillis2 = getUnitMillis();
        if (unitMillis2 == unitMillis) {
            return 0;
        }
        return unitMillis2 < unitMillis ? -1 : 1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MillisDurationField) && getUnitMillis() == ((MillisDurationField) obj).getUnitMillis();
    }

    @Override
    public int getDifference(long j, long j2) {
        return FieldUtils.safeToInt(FieldUtils.safeSubtract(j, j2));
    }

    @Override
    public long getDifferenceAsLong(long j, long j2) {
        return FieldUtils.safeSubtract(j, j2);
    }

    @Override
    public long getMillis(int i) {
        return i;
    }

    @Override
    public long getMillis(int i, long j) {
        return i;
    }

    @Override
    public long getMillis(long j) {
        return j;
    }

    @Override
    public long getMillis(long j, long j2) {
        return j;
    }

    @Override
    public String getName() {
        return "millis";
    }

    @Override
    public DurationFieldType getType() {
        return DurationFieldType.millis();
    }

    @Override
    public final long getUnitMillis() {
        return 1L;
    }

    @Override
    public int getValue(long j) {
        return FieldUtils.safeToInt(j);
    }

    @Override
    public int getValue(long j, long j2) {
        return FieldUtils.safeToInt(j);
    }

    @Override
    public long getValueAsLong(long j) {
        return j;
    }

    @Override
    public long getValueAsLong(long j, long j2) {
        return j;
    }

    public int hashCode() {
        return (int) getUnitMillis();
    }

    @Override
    public final boolean isPrecise() {
        return true;
    }

    @Override
    public boolean isSupported() {
        return true;
    }

    @Override
    public String toString() {
        return "DurationField[millis]";
    }
}
