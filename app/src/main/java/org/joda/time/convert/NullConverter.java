package org.joda.time.convert;

import org.joda.time.Chronology;
import org.joda.time.DateTimeUtils;
import org.joda.time.Period;
import org.joda.time.ReadWritableInterval;
import org.joda.time.ReadWritablePeriod;

class NullConverter extends AbstractConverter implements InstantConverter, PartialConverter, DurationConverter, PeriodConverter, IntervalConverter {
    static final NullConverter INSTANCE = new NullConverter();

    protected NullConverter() {
    }

    @Override
    public long getDurationMillis(Object obj) {
        return 0L;
    }

    @Override
    public Class<?> getSupportedType() {
        return null;
    }

    @Override
    public void setInto(ReadWritableInterval readWritableInterval, Object obj, Chronology chronology) {
        readWritableInterval.setChronology(chronology);
        long jCurrentTimeMillis = DateTimeUtils.currentTimeMillis();
        readWritableInterval.setInterval(jCurrentTimeMillis, jCurrentTimeMillis);
    }

    @Override
    public void setInto(ReadWritablePeriod readWritablePeriod, Object obj, Chronology chronology) {
        readWritablePeriod.setPeriod((Period) null);
    }
}
