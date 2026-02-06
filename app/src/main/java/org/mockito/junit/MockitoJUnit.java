package org.mockito.junit;

import org.mockito.Incubating;
import org.mockito.internal.junit.JUnitRule;
import org.mockito.internal.junit.VerificationCollectorImpl;
import org.mockito.internal.util.ConsoleMockitoLogger;
import org.mockito.quality.Strictness;

public class MockitoJUnit {
    @Incubating
    public static VerificationCollector collector() {
        return new VerificationCollectorImpl();
    }

    public static MockitoRule rule() {
        return new JUnitRule(new ConsoleMockitoLogger(), Strictness.WARN);
    }
}
