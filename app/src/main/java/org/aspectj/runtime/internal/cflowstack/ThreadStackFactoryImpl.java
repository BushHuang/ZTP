package org.aspectj.runtime.internal.cflowstack;

import java.util.Stack;

public class ThreadStackFactoryImpl implements ThreadStackFactory {

    private static class ThreadCounterImpl extends ThreadLocal implements ThreadCounter {

        static class Counter {
            protected int value = 0;

            Counter() {
            }
        }

        private ThreadCounterImpl() {
        }

        @Override
        public void dec() {
            Counter threadCounter = getThreadCounter();
            threadCounter.value--;
        }

        public Counter getThreadCounter() {
            return (Counter) get();
        }

        @Override
        public void inc() {
            getThreadCounter().value++;
        }

        @Override
        public Object initialValue() {
            return new Counter();
        }

        @Override
        public boolean isNotZero() {
            return getThreadCounter().value != 0;
        }

        @Override
        public void removeThreadCounter() {
            remove();
        }
    }

    private static class ThreadStackImpl extends ThreadLocal implements ThreadStack {
        private ThreadStackImpl() {
        }

        @Override
        public Stack getThreadStack() {
            return (Stack) get();
        }

        @Override
        public Object initialValue() {
            return new Stack();
        }

        @Override
        public void removeThreadStack() {
            remove();
        }
    }

    @Override
    public ThreadCounter getNewThreadCounter() {
        return new ThreadCounterImpl();
    }

    @Override
    public ThreadStack getNewThreadStack() {
        return new ThreadStackImpl();
    }
}
