package org.mockito.internal.framework;

import java.util.Iterator;
import java.util.List;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.MockitoSession;
import org.mockito.exceptions.misusing.RedundantListenerException;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.junit.TestFinishedEvent;
import org.mockito.internal.junit.UniversalTestListener;
import org.mockito.internal.util.MockitoLogger;
import org.mockito.quality.Strictness;

public class DefaultMockitoSession implements MockitoSession {
    private final UniversalTestListener listener;
    private final String name;
    private final List<Object> testClassInstances;

    public DefaultMockitoSession(List<Object> list, String str, Strictness strictness, MockitoLogger mockitoLogger) {
        this.testClassInstances = list;
        this.name = str;
        this.listener = new UniversalTestListener(strictness, mockitoLogger);
        try {
            Mockito.framework().addListener(this.listener);
        } catch (RedundantListenerException unused) {
            Reporter.unfinishedMockingSession();
        }
        Iterator<Object> it = list.iterator();
        while (it.hasNext()) {
            MockitoAnnotations.initMocks(it.next());
        }
    }

    @Override
    public void finishMocking() {
        finishMocking(null);
    }

    @Override
    public void finishMocking(final Throwable th) {
        Mockito.framework().removeListener(this.listener);
        this.listener.testFinished(new TestFinishedEvent() {
            @Override
            public Throwable getFailure() {
                return th;
            }

            @Override
            public String getTestName() {
                return DefaultMockitoSession.this.name;
            }
        });
        if (th == null) {
            Mockito.validateMockitoUsage();
        }
    }

    @Override
    public void setStrictness(Strictness strictness) {
        this.listener.setStrictness(strictness);
    }
}
