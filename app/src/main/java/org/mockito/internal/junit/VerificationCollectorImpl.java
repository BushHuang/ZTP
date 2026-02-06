package org.mockito.internal.junit;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;
import org.mockito.exceptions.base.MockitoAssertionError;
import org.mockito.internal.progress.MockingProgressImpl;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.junit.VerificationCollector;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationStrategy;

public class VerificationCollectorImpl implements VerificationCollector {
    private StringBuilder builder;
    private int numberOfFailures;

    private class VerificationWrapper implements VerificationMode {
        private final VerificationMode delegate;

        private VerificationWrapper(VerificationMode verificationMode) {
            this.delegate = verificationMode;
        }

        @Override
        public VerificationMode description(String str) {
            throw new IllegalStateException("Should not fail in this mode");
        }

        @Override
        public void verify(VerificationData verificationData) {
            try {
                this.delegate.verify(verificationData);
            } catch (MockitoAssertionError e) {
                VerificationCollectorImpl.this.append(e.getMessage());
            }
        }
    }

    public VerificationCollectorImpl() {
        resetBuilder();
    }

    private void append(String str) {
        this.numberOfFailures++;
        StringBuilder sb = this.builder;
        sb.append('\n');
        sb.append(this.numberOfFailures);
        sb.append(". ");
        sb.append(str.substring(1, str.length()));
    }

    private void resetBuilder() {
        StringBuilder sb = new StringBuilder();
        sb.append("There were multiple verification failures:");
        this.builder = sb;
        this.numberOfFailures = 0;
    }

    @Override
    public Statement apply(final Statement statement, Description description) {
        return new Statement() {
            @Override
            public void evaluate() throws Throwable {
                try {
                    VerificationCollectorImpl.this.assertLazily();
                    statement.evaluate();
                    VerificationCollectorImpl.this.collectAndReport();
                } finally {
                    ThreadSafeMockingProgress.mockingProgress().setVerificationStrategy(MockingProgressImpl.getDefaultVerificationStrategy());
                }
            }
        };
    }

    @Override
    public VerificationCollector assertLazily() {
        ThreadSafeMockingProgress.mockingProgress().setVerificationStrategy(new VerificationStrategy() {
            @Override
            public VerificationMode maybeVerifyLazily(VerificationMode verificationMode) {
                return new VerificationWrapper(verificationMode);
            }
        });
        return this;
    }

    @Override
    public void collectAndReport() throws MockitoAssertionError {
        ThreadSafeMockingProgress.mockingProgress().setVerificationStrategy(MockingProgressImpl.getDefaultVerificationStrategy());
        if (this.numberOfFailures <= 0) {
            return;
        }
        String string = this.builder.toString();
        resetBuilder();
        throw new MockitoAssertionError(string);
    }
}
