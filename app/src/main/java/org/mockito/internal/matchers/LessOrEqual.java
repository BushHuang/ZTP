package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class LessOrEqual<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    public LessOrEqual(T t) {
        super(t);
    }

    @Override
    protected String getName() {
        return "leq";
    }

    @Override
    protected boolean matchResult(int i) {
        return i <= 0;
    }
}
