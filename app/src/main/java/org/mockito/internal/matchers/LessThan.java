package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class LessThan<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    public LessThan(T t) {
        super(t);
    }

    @Override
    protected String getName() {
        return "lt";
    }

    @Override
    protected boolean matchResult(int i) {
        return i < 0;
    }
}
