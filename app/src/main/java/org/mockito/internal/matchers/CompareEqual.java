package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class CompareEqual<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    public CompareEqual(T t) {
        super(t);
    }

    @Override
    protected String getName() {
        return "cmpEq";
    }

    @Override
    protected boolean matchResult(int i) {
        return i == 0;
    }
}
