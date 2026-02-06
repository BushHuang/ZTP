package org.joda.time.field;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.ReadablePartial;

public final class UnsupportedDateTimeField extends DateTimeField implements Serializable {
    private static HashMap<DateTimeFieldType, UnsupportedDateTimeField> cCache = null;
    private static final long serialVersionUID = -1934618396111902255L;
    private final DurationField iDurationField;
    private final DateTimeFieldType iType;

    private UnsupportedDateTimeField(DateTimeFieldType dateTimeFieldType, DurationField durationField) {
        if (dateTimeFieldType == null || durationField == null) {
            throw new IllegalArgumentException();
        }
        this.iType = dateTimeFieldType;
        this.iDurationField = durationField;
    }

    public static synchronized UnsupportedDateTimeField getInstance(DateTimeFieldType dateTimeFieldType, DurationField durationField) {
        UnsupportedDateTimeField unsupportedDateTimeField;
        unsupportedDateTimeField = null;
        if (cCache == null) {
            cCache = new HashMap<>(7);
        } else {
            UnsupportedDateTimeField unsupportedDateTimeField2 = cCache.get(dateTimeFieldType);
            if (unsupportedDateTimeField2 == null || unsupportedDateTimeField2.getDurationField() == durationField) {
                unsupportedDateTimeField = unsupportedDateTimeField2;
            }
        }
        if (unsupportedDateTimeField == null) {
            unsupportedDateTimeField = new UnsupportedDateTimeField(dateTimeFieldType, durationField);
            cCache.put(dateTimeFieldType, unsupportedDateTimeField);
        }
        return unsupportedDateTimeField;
    }

    private Object readResolve() {
        return getInstance(this.iType, this.iDurationField);
    }

    private UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException(this.iType + " field is unsupported");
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
        throw unsupported();
    }

    @Override
    public long addWrapField(long j, int i) {
        throw unsupported();
    }

    @Override
    public int[] addWrapField(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        throw unsupported();
    }

    @Override
    public int[] addWrapPartial(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        throw unsupported();
    }

    @Override
    public int get(long j) {
        throw unsupported();
    }

    @Override
    public String getAsShortText(int i, Locale locale) {
        throw unsupported();
    }

    @Override
    public String getAsShortText(long j) {
        throw unsupported();
    }

    @Override
    public String getAsShortText(long j, Locale locale) {
        throw unsupported();
    }

    @Override
    public String getAsShortText(ReadablePartial readablePartial, int i, Locale locale) {
        throw unsupported();
    }

    @Override
    public String getAsShortText(ReadablePartial readablePartial, Locale locale) {
        throw unsupported();
    }

    @Override
    public String getAsText(int i, Locale locale) {
        throw unsupported();
    }

    @Override
    public String getAsText(long j) {
        throw unsupported();
    }

    @Override
    public String getAsText(long j, Locale locale) {
        throw unsupported();
    }

    @Override
    public String getAsText(ReadablePartial readablePartial, int i, Locale locale) {
        throw unsupported();
    }

    @Override
    public String getAsText(ReadablePartial readablePartial, Locale locale) {
        throw unsupported();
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
    public DurationField getDurationField() {
        return this.iDurationField;
    }

    @Override
    public int getLeapAmount(long j) {
        throw unsupported();
    }

    @Override
    public DurationField getLeapDurationField() {
        return null;
    }

    @Override
    public int getMaximumShortTextLength(Locale locale) {
        throw unsupported();
    }

    @Override
    public int getMaximumTextLength(Locale locale) {
        throw unsupported();
    }

    @Override
    public int getMaximumValue() {
        throw unsupported();
    }

    @Override
    public int getMaximumValue(long j) {
        throw unsupported();
    }

    @Override
    public int getMaximumValue(ReadablePartial readablePartial) {
        throw unsupported();
    }

    @Override
    public int getMaximumValue(ReadablePartial readablePartial, int[] iArr) {
        throw unsupported();
    }

    @Override
    public int getMinimumValue() {
        throw unsupported();
    }

    @Override
    public int getMinimumValue(long j) {
        throw unsupported();
    }

    @Override
    public int getMinimumValue(ReadablePartial readablePartial) {
        throw unsupported();
    }

    @Override
    public int getMinimumValue(ReadablePartial readablePartial, int[] iArr) {
        throw unsupported();
    }

    @Override
    public String getName() {
        return this.iType.getName();
    }

    @Override
    public DurationField getRangeDurationField() {
        return null;
    }

    @Override
    public DateTimeFieldType getType() {
        return this.iType;
    }

    @Override
    public boolean isLeap(long j) {
        throw unsupported();
    }

    @Override
    public boolean isLenient() {
        return false;
    }

    @Override
    public boolean isSupported() {
        return false;
    }

    @Override
    public long remainder(long j) {
        throw unsupported();
    }

    @Override
    public long roundCeiling(long j) {
        throw unsupported();
    }

    @Override
    public long roundFloor(long j) {
        throw unsupported();
    }

    @Override
    public long roundHalfCeiling(long j) {
        throw unsupported();
    }

    @Override
    public long roundHalfEven(long j) {
        throw unsupported();
    }

    @Override
    public long roundHalfFloor(long j) {
        throw unsupported();
    }

    @Override
    public long set(long j, int i) {
        throw unsupported();
    }

    @Override
    public long set(long j, String str) {
        throw unsupported();
    }

    @Override
    public long set(long j, String str, Locale locale) {
        throw unsupported();
    }

    @Override
    public int[] set(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        throw unsupported();
    }

    @Override
    public int[] set(ReadablePartial readablePartial, int i, int[] iArr, String str, Locale locale) {
        throw unsupported();
    }

    @Override
    public String toString() {
        return "UnsupportedDateTimeField";
    }
}
