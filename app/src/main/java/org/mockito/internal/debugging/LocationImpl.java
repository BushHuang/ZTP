package org.mockito.internal.debugging;

import java.io.Serializable;
import org.mockito.internal.exceptions.stacktrace.StackTraceFilter;
import org.mockito.invocation.Location;

public class LocationImpl implements Location, Serializable {
    private static final StackTraceFilter defaultStackTraceFilter = new StackTraceFilter();
    private static final long serialVersionUID = -9054861157390980624L;
    private final StackTraceFilter stackTraceFilter;
    private final Throwable stackTraceHolder;

    public LocationImpl() {
        this(defaultStackTraceFilter);
    }

    public LocationImpl(Throwable th) {
        this(defaultStackTraceFilter, th);
    }

    public LocationImpl(StackTraceFilter stackTraceFilter) {
        this(stackTraceFilter, new Throwable());
    }

    private LocationImpl(StackTraceFilter stackTraceFilter, Throwable th) {
        this.stackTraceFilter = stackTraceFilter;
        this.stackTraceHolder = th;
    }

    @Override
    public String toString() {
        StackTraceElement[] stackTraceElementArrFilter = this.stackTraceFilter.filter(this.stackTraceHolder.getStackTrace(), false);
        if (stackTraceElementArrFilter.length == 0) {
            return "-> at <<unknown line>>";
        }
        return "-> at " + stackTraceElementArrFilter[0].toString();
    }
}
