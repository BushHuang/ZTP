package org.mockito.internal.invocation;

import java.io.Serializable;
import java.util.concurrent.Callable;
import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;
import org.mockito.invocation.InvocationFactory;

public interface RealMethod extends Serializable {

    public static class FromBehavior implements RealMethod {
        private final InvocationFactory.RealMethodBehavior<?> behavior;

        FromBehavior(InvocationFactory.RealMethodBehavior<?> realMethodBehavior) {
            this.behavior = realMethodBehavior;
        }

        @Override
        public Object invoke() throws Throwable {
            try {
                return this.behavior.call();
            } catch (Throwable th) {
                new ConditionalStackTraceFilter().filter(th);
                throw th;
            }
        }

        @Override
        public boolean isInvokable() {
            return true;
        }
    }

    public static class FromCallable extends FromBehavior implements RealMethod {
        public FromCallable(final Callable<?> callable) {
            super(new InvocationFactory.RealMethodBehavior() {
                @Override
                public Object call() throws Throwable {
                    return callable.call();
                }
            });
        }
    }

    public enum IsIllegal implements RealMethod {
        INSTANCE;

        @Override
        public Object invoke() {
            throw new IllegalStateException();
        }

        @Override
        public boolean isInvokable() {
            return false;
        }
    }

    Object invoke() throws Throwable;

    boolean isInvokable();
}
