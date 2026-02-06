package org.joda.time.field;

import java.util.Locale;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.ReadablePartial;

public abstract class BaseDateTimeField extends DateTimeField {
    private final DateTimeFieldType iType;

    protected BaseDateTimeField(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.iType = dateTimeFieldType;
    }

    @Override
    public long add(long j, int i) {
        return getDurationField().add(j, i);
    }

    @Override
    public long add(long j, long j2) {
        return getDurationField().add(j, j2);
    }

    @Override
    public int[] add(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        if (i2 != 0) {
            DateTimeField field = null;
            while (true) {
                if (i2 <= 0) {
                    break;
                }
                int maximumValue = getMaximumValue(readablePartial, iArr);
                long j = iArr[i] + i2;
                if (j <= maximumValue) {
                    iArr[i] = (int) j;
                    break;
                }
                if (field == null) {
                    if (i == 0) {
                        throw new IllegalArgumentException("Maximum value exceeded for add");
                    }
                    field = readablePartial.getField(i - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        throw new IllegalArgumentException("Fields invalid for add");
                    }
                }
                i2 -= (maximumValue + 1) - iArr[i];
                iArr = field.add(readablePartial, i - 1, iArr, 1);
                iArr[i] = getMinimumValue(readablePartial, iArr);
            }
        } else {
            return iArr;
        }
    }

    @Override
    public long addWrapField(long j, int i) {
        return set(j, FieldUtils.getWrappedValue(get(j), i, getMinimumValue(j), getMaximumValue(j)));
    }

    @Override
    public int[] addWrapField(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        return set(readablePartial, i, iArr, FieldUtils.getWrappedValue(iArr[i], i2, getMinimumValue(readablePartial), getMaximumValue(readablePartial)));
    }

    @Override
    public int[] addWrapPartial(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        if (i2 != 0) {
            DateTimeField field = null;
            while (true) {
                if (i2 <= 0) {
                    break;
                }
                int maximumValue = getMaximumValue(readablePartial, iArr);
                long j = iArr[i] + i2;
                if (j <= maximumValue) {
                    iArr[i] = (int) j;
                    break;
                }
                if (field == null) {
                    if (i == 0) {
                        i2 -= (maximumValue + 1) - iArr[i];
                        iArr[i] = getMinimumValue(readablePartial, iArr);
                    } else {
                        field = readablePartial.getField(i - 1);
                        if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                            throw new IllegalArgumentException("Fields invalid for add");
                        }
                    }
                }
                i2 -= (maximumValue + 1) - iArr[i];
                iArr = field.addWrapPartial(readablePartial, i - 1, iArr, 1);
                iArr[i] = getMinimumValue(readablePartial, iArr);
            }
        } else {
            return iArr;
        }
    }

    protected int convertText(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalFieldValueException(getType(), str);
        }
    }

    @Override
    public abstract int get(long j);

    @Override
    public String getAsShortText(int i, Locale locale) {
        return getAsText(i, locale);
    }

    @Override
    public final String getAsShortText(long j) {
        return getAsShortText(j, (Locale) null);
    }

    @Override
    public String getAsShortText(long j, Locale locale) {
        return getAsShortText(get(j), locale);
    }

    @Override
    public String getAsShortText(ReadablePartial readablePartial, int i, Locale locale) {
        return getAsShortText(i, locale);
    }

    @Override
    public final String getAsShortText(ReadablePartial readablePartial, Locale locale) {
        return getAsShortText(readablePartial, readablePartial.get(getType()), locale);
    }

    @Override
    public String getAsText(int i, Locale locale) {
        return Integer.toString(i);
    }

    @Override
    public final String getAsText(long j) {
        return getAsText(j, (Locale) null);
    }

    @Override
    public String getAsText(long j, Locale locale) {
        return getAsText(get(j), locale);
    }

    @Override
    public String getAsText(ReadablePartial readablePartial, int i, Locale locale) {
        return getAsText(i, locale);
    }

    @Override
    public final String getAsText(ReadablePartial readablePartial, Locale locale) {
        return getAsText(readablePartial, readablePartial.get(getType()), locale);
    }

    @Override
    public int getDifference(long j, long j2) {
        return getDurationField().getDifference(j, j2);
    }

    @Override
    public long getDifferenceAsLong(long j, long j2) {
        return getDurationField().getDifferenceAsLong(j, j2);
    }

    @Override
    public abstract DurationField getDurationField();

    @Override
    public int getLeapAmount(long j) {
        return 0;
    }

    @Override
    public DurationField getLeapDurationField() {
        return null;
    }

    @Override
    public int getMaximumShortTextLength(Locale locale) {
        return getMaximumTextLength(locale);
    }

    @Override
    public int getMaximumTextLength(Locale locale) {
        int maximumValue = getMaximumValue();
        if (maximumValue >= 0) {
            if (maximumValue < 10) {
                return 1;
            }
            if (maximumValue < 100) {
                return 2;
            }
            if (maximumValue < 1000) {
                return 3;
            }
        }
        return Integer.toString(maximumValue).length();
    }

    @Override
    public abstract int getMaximumValue();

    @Override
    public int getMaximumValue(long j) {
        return getMaximumValue();
    }

    @Override
    public int getMaximumValue(ReadablePartial readablePartial) {
        return getMaximumValue();
    }

    @Override
    public int getMaximumValue(ReadablePartial readablePartial, int[] iArr) {
        return getMaximumValue(readablePartial);
    }

    @Override
    public abstract int getMinimumValue();

    @Override
    public int getMinimumValue(long j) {
        return getMinimumValue();
    }

    @Override
    public int getMinimumValue(ReadablePartial readablePartial) {
        return getMinimumValue();
    }

    @Override
    public int getMinimumValue(ReadablePartial readablePartial, int[] iArr) {
        return getMinimumValue(readablePartial);
    }

    @Override
    public final String getName() {
        return this.iType.getName();
    }

    @Override
    public abstract DurationField getRangeDurationField();

    @Override
    public final DateTimeFieldType getType() {
        return this.iType;
    }

    @Override
    public boolean isLeap(long j) {
        return false;
    }

    @Override
    public final boolean isSupported() {
        return true;
    }

    @Override
    public long remainder(long j) {
        return j - roundFloor(j);
    }

    @Override
    public long roundCeiling(long j) {
        long jRoundFloor = roundFloor(j);
        return jRoundFloor != j ? add(jRoundFloor, 1) : j;
    }

    @Override
    public abstract long roundFloor(long j);

    @Override
    public long roundHalfCeiling(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        return jRoundCeiling - j <= j - jRoundFloor ? jRoundCeiling : jRoundFloor;
    }

    @Override
    public long roundHalfEven(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        long j2 = j - jRoundFloor;
        long j3 = jRoundCeiling - j;
        return j2 < j3 ? jRoundFloor : (j3 >= j2 && (get(jRoundCeiling) & 1) != 0) ? jRoundFloor : jRoundCeiling;
    }

    @Override
    public long roundHalfFloor(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        return j - jRoundFloor <= jRoundCeiling - j ? jRoundFloor : jRoundCeiling;
    }

    @Override
    public abstract long set(long j, int i);

    @Override
    public final long set(long j, String str) {
        return set(j, str, null);
    }

    @Override
    public long set(long j, String str, Locale locale) {
        return set(j, convertText(str, locale));
    }

    @Override
    public int[] set(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        FieldUtils.verifyValueBounds(this, i2, getMinimumValue(readablePartial, iArr), getMaximumValue(readablePartial, iArr));
        iArr[i] = i2;
        while (true) {
            i++;
            if (i >= readablePartial.size()) {
                return iArr;
            }
            DateTimeField field = readablePartial.getField(i);
            if (iArr[i] > field.getMaximumValue(readablePartial, iArr)) {
                iArr[i] = field.getMaximumValue(readablePartial, iArr);
            }
            if (iArr[i] < field.getMinimumValue(readablePartial, iArr)) {
                iArr[i] = field.getMinimumValue(readablePartial, iArr);
            }
        }
    }

    @Override
    public int[] set(ReadablePartial readablePartial, int i, int[] iArr, String str, Locale locale) {
        return set(readablePartial, i, iArr, convertText(str, locale));
    }

    @Override
    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }
}
