package org.hamcrest;

public abstract class DiagnosingMatcher<T> extends BaseMatcher<T> {
    @Override
    public final void describeMismatch(Object obj, Description description) {
        matches(obj, description);
    }

    @Override
    public final boolean matches(Object obj) {
        return matches(obj, Description.NONE);
    }

    protected abstract boolean matches(Object obj, Description description);
}
