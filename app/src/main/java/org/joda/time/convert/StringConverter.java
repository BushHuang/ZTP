package org.joda.time.convert;

import org.joda.time.Chronology;
import org.joda.time.DateTime;
import org.joda.time.Period;
import org.joda.time.ReadWritableInterval;
import org.joda.time.ReadWritablePeriod;
import org.joda.time.ReadablePartial;
import org.joda.time.field.FieldUtils;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.ISODateTimeFormat;
import org.joda.time.format.ISOPeriodFormat;
import org.joda.time.format.PeriodFormatter;

class StringConverter extends AbstractConverter implements InstantConverter, PartialConverter, DurationConverter, PeriodConverter, IntervalConverter {
    static final StringConverter INSTANCE = new StringConverter();

    protected StringConverter() {
    }

    @Override
    public long getDurationMillis(Object obj) throws NumberFormatException {
        long j;
        long j2;
        String str = (String) obj;
        int length = str.length();
        if (length >= 4 && ((str.charAt(0) == 'P' || str.charAt(0) == 'p') && (str.charAt(1) == 'T' || str.charAt(1) == 't'))) {
            int i = length - 1;
            if (str.charAt(i) == 'S' || str.charAt(i) == 's') {
                String strSubstring = str.substring(2, i);
                int i2 = 0;
                int i3 = -1;
                for (int i4 = 0; i4 < strSubstring.length(); i4++) {
                    if (strSubstring.charAt(i4) < '0' || strSubstring.charAt(i4) > '9') {
                        if (i4 == 0 && strSubstring.charAt(0) == '-') {
                            i2 = 1;
                        } else {
                            if (i4 <= i2 || strSubstring.charAt(i4) != '.' || i3 != -1) {
                                throw new IllegalArgumentException("Invalid format: \"" + str + '\"');
                            }
                            i3 = i4;
                        }
                    }
                }
                if (i3 > 0) {
                    j = Long.parseLong(strSubstring.substring(i2, i3));
                    String strSubstring2 = strSubstring.substring(i3 + 1);
                    if (strSubstring2.length() != 3) {
                        strSubstring2 = (strSubstring2 + "000").substring(0, 3);
                    }
                    j2 = Integer.parseInt(strSubstring2);
                } else {
                    j = i2 != 0 ? Long.parseLong(strSubstring.substring(i2, strSubstring.length())) : Long.parseLong(strSubstring);
                    j2 = 0;
                }
                return i2 != 0 ? FieldUtils.safeAdd(FieldUtils.safeMultiply(-j, 1000), -j2) : FieldUtils.safeAdd(FieldUtils.safeMultiply(j, 1000), j2);
            }
        }
        throw new IllegalArgumentException("Invalid format: \"" + str + '\"');
    }

    @Override
    public long getInstantMillis(Object obj, Chronology chronology) {
        return ISODateTimeFormat.dateTimeParser().withChronology(chronology).parseMillis((String) obj);
    }

    @Override
    public int[] getPartialValues(ReadablePartial readablePartial, Object obj, Chronology chronology, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter.getZone() != null) {
            chronology = chronology.withZone(dateTimeFormatter.getZone());
        }
        return chronology.get(readablePartial, dateTimeFormatter.withChronology(chronology).parseMillis((String) obj));
    }

    @Override
    public Class<?> getSupportedType() {
        return String.class;
    }

    @Override
    public void setInto(ReadWritableInterval readWritableInterval, Object obj, Chronology chronology) {
        Period period;
        long jAdd;
        String str = (String) obj;
        int iIndexOf = str.indexOf(47);
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Format requires a '/' separator: " + str);
        }
        String strSubstring = str.substring(0, iIndexOf);
        if (strSubstring.length() <= 0) {
            throw new IllegalArgumentException("Format invalid: " + str);
        }
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() <= 0) {
            throw new IllegalArgumentException("Format invalid: " + str);
        }
        DateTimeFormatter dateTimeFormatterWithChronology = ISODateTimeFormat.dateTimeParser().withChronology(chronology);
        PeriodFormatter periodFormatterStandard = ISOPeriodFormat.standard();
        long jAdd2 = 0;
        char cCharAt = strSubstring.charAt(0);
        Chronology chronology2 = null;
        if (cCharAt == 'P' || cCharAt == 'p') {
            period = periodFormatterStandard.withParseType(getPeriodType(strSubstring)).parsePeriod(strSubstring);
        } else {
            DateTime dateTime = dateTimeFormatterWithChronology.parseDateTime(strSubstring);
            jAdd2 = dateTime.getMillis();
            chronology2 = dateTime.getChronology();
            period = null;
        }
        char cCharAt2 = strSubstring2.charAt(0);
        if (cCharAt2 != 'P' && cCharAt2 != 'p') {
            DateTime dateTime2 = dateTimeFormatterWithChronology.parseDateTime(strSubstring2);
            jAdd = dateTime2.getMillis();
            if (chronology2 == null) {
                chronology2 = dateTime2.getChronology();
            }
            if (chronology != null) {
                chronology2 = chronology;
            }
            if (period != null) {
                jAdd2 = chronology2.add(period, jAdd, -1);
            }
        } else {
            if (period != null) {
                throw new IllegalArgumentException("Interval composed of two durations: " + str);
            }
            Period period2 = periodFormatterStandard.withParseType(getPeriodType(strSubstring2)).parsePeriod(strSubstring2);
            if (chronology != null) {
                chronology2 = chronology;
            }
            jAdd = chronology2.add(period2, jAdd2, 1);
        }
        readWritableInterval.setInterval(jAdd2, jAdd);
        readWritableInterval.setChronology(chronology2);
    }

    @Override
    public void setInto(ReadWritablePeriod readWritablePeriod, Object obj, Chronology chronology) {
        String str = (String) obj;
        PeriodFormatter periodFormatterStandard = ISOPeriodFormat.standard();
        readWritablePeriod.clear();
        int into = periodFormatterStandard.parseInto(readWritablePeriod, str, 0);
        if (into < str.length()) {
            if (into < 0) {
                periodFormatterStandard.withParseType(readWritablePeriod.getPeriodType()).parseMutablePeriod(str);
            }
            throw new IllegalArgumentException("Invalid format: \"" + str + '\"');
        }
    }
}
