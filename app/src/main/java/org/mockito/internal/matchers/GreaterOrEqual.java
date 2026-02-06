package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class GreaterOrEqual<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    public GreaterOrEqual(T t) {
        super(t);
    }

    @Override
    protected String getName() {
        return "geq";
    }

    @Override
    protected boolean matchResult(int i) {
        return i >= 0;
    }
}
