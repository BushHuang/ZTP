package org.antlr.v4.runtime.atn;

public class EmptyPredictionContext extends SingletonPredictionContext {
    public EmptyPredictionContext() {
        super(null, Integer.MAX_VALUE);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override
    public PredictionContext getParent(int i) {
        return null;
    }

    @Override
    public int getReturnState(int i) {
        return this.returnState;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public String toString() {
        return "$";
    }
}
