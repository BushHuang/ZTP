package org.junit.rules;

import org.junit.runner.Description;

public class TestName extends TestWatcher {
    private String name;

    public String getMethodName() {
        return this.name;
    }

    @Override
    protected void starting(Description description) {
        this.name = description.getMethodName();
    }
}
