package org.joda.time;

import java.util.SimpleTimeZone;
import java.util.TimeZone;

final class UTCDateTimeZone extends DateTimeZone {
    static final DateTimeZone INSTANCE = new UTCDateTimeZone();
    private static final long serialVersionUID = -3513011772763289092L;

    public UTCDateTimeZone() {
        super("UTC");
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof UTCDateTimeZone;
    }

    @Override
    public String getNameKey(long j) {
        return "UTC";
    }

    @Override
    public int getOffset(long j) {
        return 0;
    }

    @Override
    public int getOffsetFromLocal(long j) {
        return 0;
    }

    @Override
    public int getStandardOffset(long j) {
        return 0;
    }

    @Override
    public int hashCode() {
        return getID().hashCode();
    }

    @Override
    public boolean isFixed() {
        return true;
    }

    @Override
    public long nextTransition(long j) {
        return j;
    }

    @Override
    public long previousTransition(long j) {
        return j;
    }

    @Override
    public TimeZone toTimeZone() {
        return new SimpleTimeZone(0, getID());
    }
}
