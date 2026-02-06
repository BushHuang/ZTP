package kotlin.time;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ\b\u0010\r\u001a\u00020\u0004H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lkotlin/time/TestTimeSource;", "Lkotlin/time/AbstractLongTimeSource;", "()V", "reading", "", "overflow", "", "duration", "Lkotlin/time/Duration;", "overflow-LRDsOJo", "(J)V", "plusAssign", "plusAssign-LRDsOJo", "read", "kotlin-stdlib"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestTimeSource extends AbstractLongTimeSource {
    private long reading;

    public TestTimeSource() {
        super(DurationUnit.NANOSECONDS);
    }

    private final void m2922overflowLRDsOJo(long duration) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.reading + "ns is advanced by " + ((Object) Duration.m2844toStringimpl(duration)) + '.');
    }

    public final void m2923plusAssignLRDsOJo(long duration) {
        long j;
        long jM2841toLongimpl = Duration.m2841toLongimpl(duration, getUnit());
        if (jM2841toLongimpl == Long.MIN_VALUE || jM2841toLongimpl == Long.MAX_VALUE) {
            double dM2838toDoubleimpl = this.reading + Duration.m2838toDoubleimpl(duration, getUnit());
            if (dM2838toDoubleimpl > 9.223372036854776E18d || dM2838toDoubleimpl < -9.223372036854776E18d) {
                m2922overflowLRDsOJo(duration);
            }
            j = (long) dM2838toDoubleimpl;
        } else {
            long j2 = this.reading;
            j = j2 + jM2841toLongimpl;
            if ((jM2841toLongimpl ^ j2) >= 0 && (j2 ^ j) < 0) {
                m2922overflowLRDsOJo(duration);
            }
        }
        this.reading = j;
    }

    @Override
    protected long getReading() {
        return this.reading;
    }
}
