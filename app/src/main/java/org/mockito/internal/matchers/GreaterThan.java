package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class GreaterThan<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    public GreaterThan(T t) {
        super(t);
    }

    @Override
    protected String getName() {
        return "gt";
    }

    @Override
    protected boolean matchResult(int i) {
        return i > 0;
    }
}
