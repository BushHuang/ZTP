package org.joda.time.field;

import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.ReadablePartial;

public class DelegatedDateTimeField extends DateTimeField implements Serializable {
    private static final long serialVersionUID = -4730164440214502503L;
    private final DateTimeField iField;
    private final DurationField iRangeDurationField;
    private final DateTimeFieldType iType;

    public DelegatedDateTimeField(DateTimeField dateTimeField) {
        this(dateTimeField, null);
    }

    public DelegatedDateTimeField(DateTimeField dateTimeField, DateTimeFieldType dateTimeFieldType) {
        this(dateTimeField, null, dateTimeFieldType);
    }

    public DelegatedDateTimeField(DateTimeField dateTimeField, DurationField durationField, DateTimeFieldType dateTimeFieldType) {
        if (dateTimeField == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        this.iField = dateTimeField;
        this.iRangeDurationField = durationField;
        this.iType = dateTimeFieldType == null ? dateTimeField.getType() : dateTimeFieldType;
    }

    @Override
    public long add(long j, int i) {
        return this.iField.add(j, i);
    }

    @Override
    public long add(long j, long j2) {
        return this.iField.add(j, j2);
    }

    @Override
    public int[] add(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        return this.iField.add(readablePartial, i, iArr, i2);
    }

    @Override
    public long addWrapField(long j, int i) {
        return this.iField.addWrapField(j, i);
    }

    @Override
    public int[] addWrapField(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        return this.iField.addWrapField(readablePartial, i, iArr, i2);
    }

    @Override
    public int[] addWrapPartial(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        return this.iField.addWrapPartial(readablePartial, i, iArr, i2);
    }

    @Override
    public int get(long j) {
        return this.iField.get(j);
    }

    @Override
    public String getAsShortText(int i, Locale locale) {
        return this.iField.getAsShortText(i, locale);
    }

    @Override
    public String getAsShortText(long j) {
        return this.iField.getAsShortText(j);
    }

    @Override
    public String getAsShortText(long j, Locale locale) {
        return this.iField.getAsShortText(j, locale);
    }

    @Override
    public String getAsShortText(ReadablePartial readablePartial, int i, Locale locale) {
        return this.iField.getAsShortText(readablePartial, i, locale);
    }

    @Override
    public String getAsShortText(ReadablePartial readablePartial, Locale locale) {
        return this.iField.getAsShortText(readablePartial, locale);
    }

    @Override
    public String getAsText(int i, Locale locale) {
        return this.iField.getAsText(i, locale);
    }

    @Override
    public String getAsText(long j) {
        return this.iField.getAsText(j);
    }

    @Override
    public String getAsText(long j, Locale locale) {
        return this.iField.getAsText(j, locale);
    }

    @Override
    public String getAsText(ReadablePartial readablePartial, int i, Locale locale) {
        return this.iField.getAsText(readablePartial, i, locale);
    }

    @Override
    public String getAsText(ReadablePartial readablePartial, Locale locale) {
        return this.iField.getAsText(readablePartial, locale);
    }

    @Override
    public int getDifference(long j, long j2) {
        return this.iField.getDifference(j, j2);
    }

    @Override
    public long getDifferenceAsLong(long j, long j2) {
        return this.iField.getDifferenceAsLong(j, j2);
    }

    @Override
    public DurationField getDurationField() {
        return this.iField.getDurationField();
    }

    @Override
    public int getLeapAmount(long j) {
        return this.iField.getLeapAmount(j);
    }

    @Override
    public DurationField getLeapDurationField() {
        return this.iField.getLeapDurationField();
    }

    @Override
    public int getMaximumShortTextLength(Locale locale) {
        return this.iField.getMaximumShortTextLength(locale);
    }

    @Override
    public int getMaximumTextLength(Locale locale) {
        return this.iField.getMaximumTextLength(locale);
    }

    @Override
    public int getMaximumValue() {
        return this.iField.getMaximumValue();
    }

    @Override
    public int getMaximumValue(long j) {
        return this.iField.getMaximumValue(j);
    }

    @Override
    public int getMaximumValue(ReadablePartial readablePartial) {
        return this.iField.getMaximumValue(readablePartial);
    }

    @Override
    public int getMaximumValue(ReadablePartial readablePartial, int[] iArr) {
        return this.iField.getMaximumValue(readablePartial, iArr);
    }

    @Override
    public int getMinimumValue() {
        return this.iField.getMinimumValue();
    }

    @Override
    public int getMinimumValue(long j) {
        return this.iField.getMinimumValue(j);
    }

    @Override
    public int getMinimumValue(ReadablePartial readablePartial) {
        return this.iField.getMinimumValue(readablePartial);
    }

    @Override
    public int getMinimumValue(ReadablePartial readablePartial, int[] iArr) {
        return this.iField.getMinimumValue(readablePartial, iArr);
    }

    @Override
    public String getName() {
        return this.iType.getName();
    }

    @Override
    public DurationField getRangeDurationField() {
        DurationField durationField = this.iRangeDurationField;
        return durationField != null ? durationField : this.iField.getRangeDurationField();
    }

    @Override
    public DateTimeFieldType getType() {
        return this.iType;
    }

    public final DateTimeField getWrappedField() {
        return this.iField;
    }

    @Override
    public boolean isLeap(long j) {
        return this.iField.isLeap(j);
    }

    @Override
    public boolean isLenient() {
        return this.iField.isLenient();
    }

    @Override
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override
    public long remainder(long j) {
        return this.iField.remainder(j);
    }

    @Override
    public long roundCeiling(long j) {
        return this.iField.roundCeiling(j);
    }

    @Override
    public long roundFloor(long j) {
        return this.iField.roundFloor(j);
    }

    @Override
    public long roundHalfCeiling(long j) {
        return this.iField.roundHalfCeiling(j);
    }

    @Override
    public long roundHalfEven(long j) {
        return this.iField.roundHalfEven(j);
    }

    @Override
    public long roundHalfFloor(long j) {
        return this.iField.roundHalfFloor(j);
    }

    @Override
    public long set(long j, int i) {
        return this.iField.set(j, i);
    }

    @Override
    public long set(long j, String str) {
        return this.iField.set(j, str);
    }

    @Override
    public long set(long j, String str, Locale locale) {
        return this.iField.set(j, str, locale);
    }

    @Override
    public int[] set(ReadablePartial readablePartial, int i, int[] iArr, int i2) {
        return this.iField.set(readablePartial, i, iArr, i2);
    }

    @Override
    public int[] set(ReadablePartial readablePartial, int i, int[] iArr, String str, Locale locale) {
        return this.iField.set(readablePartial, i, iArr, str, locale);
    }

    @Override
    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }
}
