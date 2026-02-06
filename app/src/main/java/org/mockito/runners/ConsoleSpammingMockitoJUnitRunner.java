package org.mockito.runners;

import java.lang.reflect.InvocationTargetException;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;
import org.junit.runner.notification.RunNotifier;
import org.mockito.internal.debugging.WarningsCollector;
import org.mockito.internal.runners.InternalRunner;
import org.mockito.internal.runners.RunnerFactory;
import org.mockito.internal.util.ConsoleMockitoLogger;
import org.mockito.internal.util.MockitoLogger;

@Deprecated
public class ConsoleSpammingMockitoJUnitRunner extends Runner implements Filterable {
    private final MockitoLogger logger;
    private final InternalRunner runner;

    public ConsoleSpammingMockitoJUnitRunner(Class<?> cls) throws InvocationTargetException {
        this(new ConsoleMockitoLogger(), new RunnerFactory().create(cls));
    }

    ConsoleSpammingMockitoJUnitRunner(MockitoLogger mockitoLogger, InternalRunner internalRunner) {
        this.runner = internalRunner;
        this.logger = mockitoLogger;
    }

    @Override
    public void filter(Filter filter) throws NoTestsRemainException {
        this.runner.filter(filter);
    }

    @Override
    public Description getDescription() {
        return this.runner.getDescription();
    }

    @Override
    public void run(RunNotifier runNotifier) {
        runNotifier.addListener(new RunListener() {
            WarningsCollector warningsCollector;

            @Override
            public void testFailure(Failure failure) throws Exception {
                ConsoleSpammingMockitoJUnitRunner.this.logger.log(this.warningsCollector.getWarnings());
            }

            @Override
            public void testStarted(Description description) throws Exception {
                this.warningsCollector = new WarningsCollector();
            }
        });
        this.runner.run(runNotifier);
    }
}
