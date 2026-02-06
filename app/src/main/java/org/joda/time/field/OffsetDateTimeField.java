package org.joda.time.field;

import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;

public class OffsetDateTimeField extends DecoratedDateTimeField {
    private static final long serialVersionUID = 3145790132623583142L;
    private final int iMax;
    private final int iMin;
    private final int iOffset;

    public OffsetDateTimeField(DateTimeField dateTimeField, int i) {
        this(dateTimeField, dateTimeField == null ? null : dateTimeField.getType(), i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public OffsetDateTimeField(DateTimeField dateTimeField, DateTimeFieldType dateTimeFieldType, int i) {
        this(dateTimeField, dateTimeFieldType, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public OffsetDateTimeField(DateTimeField dateTimeField, DateTimeFieldType dateTimeFieldType, int i, int i2, int i3) {
        super(dateTimeField, dateTimeFieldType);
        if (i == 0) {
            throw new IllegalArgumentException("The offset cannot be zero");
        }
        this.iOffset = i;
        if (i2 < dateTimeField.getMinimumValue() + i) {
            this.iMin = dateTimeField.getMinimumValue() + i;
        } else {
            this.iMin = i2;
        }
        if (i3 > dateTimeField.getMaximumValue() + i) {
            this.iMax = dateTimeField.getMaximumValue() + i;
        } else {
            this.iMax = i3;
        }
    }

    @Override
    public long add(long j, int i) {
        long jAdd = super.add(j, i);
        FieldUtils.verifyValueBounds(this, get(jAdd), this.iMin, this.iMax);
        return jAdd;
    }

    @Override
    public long add(long j, long j2) {
        long jAdd = super.add(j, j2);
        FieldUtils.verifyValueBounds(this, get(jAdd), this.iMin, this.iMax);
        return jAdd;
    }

    @Override
    public long addWrapField(long j, int i) {
        return set(j, FieldUtils.getWrappedValue(get(j), i, this.iMin, this.iMax));
    }

    @Override
    public int get(long j) {
        return super.get(j) + this.iOffset;
    }

    @Override
    public int getLeapAmount(long j) {
        return getWrappedField().getLeapAmount(j);
    }

    @Override
    public DurationField getLeapDurationField() {
        return getWrappedField().getLeapDurationField();
    }

    @Override
    public int getMaximumValue() {
        return this.iMax;
    }

    @Override
    public int getMinimumValue() {
        return this.iMin;
    }

    public int getOffset() {
        return this.iOffset;
    }

    @Override
    public boolean isLeap(long j) {
        return getWrappedField().isLeap(j);
    }

    @Override
    public long remainder(long j) {
        return getWrappedField().remainder(j);
    }

    @Override
    public long roundCeiling(long j) {
        return getWrappedField().roundCeiling(j);
    }

    @Override
    public long roundFloor(long j) {
        return getWrappedField().roundFloor(j);
    }

    @Override
    public long roundHalfCeiling(long j) {
        return getWrappedField().roundHalfCeiling(j);
    }

    @Override
    public long roundHalfEven(long j) {
        return getWrappedField().roundHalfEven(j);
    }

    @Override
    public long roundHalfFloor(long j) {
        return getWrappedField().roundHalfFloor(j);
    }

    @Override
    public long set(long j, int i) {
        FieldUtils.verifyValueBounds(this, i, this.iMin, this.iMax);
        return super.set(j, i - this.iOffset);
    }
}
