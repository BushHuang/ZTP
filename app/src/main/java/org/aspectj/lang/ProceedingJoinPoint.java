package org.aspectj.lang;

import org.aspectj.runtime.internal.AroundClosure;

public interface ProceedingJoinPoint extends JoinPoint {

    public final class CC {
        public static void $default$stack$AroundClosure(ProceedingJoinPoint proceedingJoinPoint, AroundClosure aroundClosure) {
            throw new UnsupportedOperationException();
        }
    }

    Object proceed() throws Throwable;

    Object proceed(Object[] objArr) throws Throwable;

    void set$AroundClosure(AroundClosure aroundClosure);

    void stack$AroundClosure(AroundClosure aroundClosure);
}
