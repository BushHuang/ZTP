package org.antlr.v4.runtime.atn;

public class SingletonPredictionContext extends PredictionContext {
    static final boolean $assertionsDisabled = false;
    public final PredictionContext parent;
    public final int returnState;

    SingletonPredictionContext(PredictionContext predictionContext, int i) {
        super(predictionContext != null ? calculateHashCode(predictionContext, i) : calculateEmptyHashCode());
        this.parent = predictionContext;
        this.returnState = i;
    }

    public static SingletonPredictionContext create(PredictionContext predictionContext, int i) {
        return (i == Integer.MAX_VALUE && predictionContext == null) ? EMPTY : new SingletonPredictionContext(predictionContext, i);
    }

    @Override
    public boolean equals(Object obj) {
        PredictionContext predictionContext;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingletonPredictionContext) || hashCode() != obj.hashCode()) {
            return false;
        }
        SingletonPredictionContext singletonPredictionContext = (SingletonPredictionContext) obj;
        return this.returnState == singletonPredictionContext.returnState && (predictionContext = this.parent) != null && predictionContext.equals(singletonPredictionContext.parent);
    }

    @Override
    public PredictionContext getParent(int i) {
        return this.parent;
    }

    @Override
    public int getReturnState(int i) {
        return this.returnState;
    }

    @Override
    public int size() {
        return 1;
    }

    public String toString() {
        PredictionContext predictionContext = this.parent;
        String string = predictionContext != null ? predictionContext.toString() : "";
        if (string.length() == 0) {
            int i = this.returnState;
            return i == Integer.MAX_VALUE ? "$" : String.valueOf(i);
        }
        return String.valueOf(this.returnState) + " " + string;
    }
}
