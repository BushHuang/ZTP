package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.BaseDateTimeField;
import org.joda.time.field.FieldUtils;
import org.joda.time.field.UnsupportedDurationField;

final class BasicSingleEraDateTimeField extends BaseDateTimeField {
    private static final int ERA_VALUE = 1;
    private final String iEraText;

    BasicSingleEraDateTimeField(String str) {
        super(DateTimeFieldType.era());
        this.iEraText = str;
    }

    @Override
    public int get(long j) {
        return 1;
    }

    @Override
    public String getAsText(int i, Locale locale) {
        return this.iEraText;
    }

    @Override
    public DurationField getDurationField() {
        return UnsupportedDurationField.getInstance(DurationFieldType.eras());
    }

    @Override
    public int getMaximumTextLength(Locale locale) {
        return this.iEraText.length();
    }

    @Override
    public int getMaximumValue() {
        return 1;
    }

    @Override
    public int getMinimumValue() {
        return 1;
    }

    @Override
    public DurationField getRangeDurationField() {
        return null;
    }

    @Override
    public boolean isLenient() {
        return false;
    }

    @Override
    public long roundCeiling(long j) {
        return Long.MAX_VALUE;
    }

    @Override
    public long roundFloor(long j) {
        return Long.MIN_VALUE;
    }

    @Override
    public long roundHalfCeiling(long j) {
        return Long.MIN_VALUE;
    }

    @Override
    public long roundHalfEven(long j) {
        return Long.MIN_VALUE;
    }

    @Override
    public long roundHalfFloor(long j) {
        return Long.MIN_VALUE;
    }

    @Override
    public long set(long j, int i) {
        FieldUtils.verifyValueBounds(this, i, 1, 1);
        return j;
    }

    @Override
    public long set(long j, String str, Locale locale) {
        if (this.iEraText.equals(str) || "1".equals(str)) {
            return j;
        }
        throw new IllegalFieldValueException(DateTimeFieldType.era(), str);
    }
}
