package org.mockito.internal.runners;

import org.junit.runner.Description;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.BlockJUnit4ClassRunner;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.Statement;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.exceptions.misusing.RedundantListenerException;
import org.mockito.internal.junit.DefaultTestFinishedEvent;
import org.mockito.internal.junit.MockitoTestListener;
import org.mockito.internal.util.Supplier;

public class DefaultInternalRunner implements InternalRunner {
    private final BlockJUnit4ClassRunner runner;

    class AnonymousClass1 extends BlockJUnit4ClassRunner {
        private MockitoTestListener mockitoTestListener;
        public Object target;
        final Supplier val$listenerSupplier;

        AnonymousClass1(Class cls, Supplier supplier) throws InitializationError {
            super(cls);
            this.val$listenerSupplier = supplier;
        }

        @Override
        public void run(final RunNotifier runNotifier) {
            runNotifier.addListener(new RunListener() {
                Throwable failure;
                private boolean started;

                @Override
                public void testFailure(Failure failure) throws Exception {
                    this.failure = failure.getException();
                    if (this.started || AnonymousClass1.this.mockitoTestListener == null) {
                        return;
                    }
                    Mockito.framework().removeListener(AnonymousClass1.this.mockitoTestListener);
                }

                @Override
                public void testFinished(Description description) throws Exception {
                    try {
                        if (AnonymousClass1.this.mockitoTestListener != null) {
                            Mockito.framework().removeListener(AnonymousClass1.this.mockitoTestListener);
                            AnonymousClass1.this.mockitoTestListener.testFinished(new DefaultTestFinishedEvent(AnonymousClass1.this.target, description.getMethodName(), this.failure));
                        }
                        Mockito.validateMockitoUsage();
                    } catch (Throwable th) {
                        runNotifier.fireTestFailure(new Failure(description, th));
                    }
                }

                @Override
                public void testStarted(Description description) throws Exception {
                    this.started = true;
                }
            });
            super.run(runNotifier);
        }

        @Override
        protected Statement withBefores(FrameworkMethod frameworkMethod, Object obj, Statement statement) throws RedundantListenerException {
            this.target = obj;
            this.mockitoTestListener = (MockitoTestListener) this.val$listenerSupplier.get();
            Mockito.framework().addListener(this.mockitoTestListener);
            MockitoAnnotations.initMocks(obj);
            return super.withBefores(frameworkMethod, obj, statement);
        }
    }

    public DefaultInternalRunner(Class<?> cls, Supplier<MockitoTestListener> supplier) throws InitializationError {
        this.runner = new AnonymousClass1(cls, supplier);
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
        this.runner.run(runNotifier);
    }
}
