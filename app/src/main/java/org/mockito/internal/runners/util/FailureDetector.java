package org.mockito.internal.runners.util;

import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

public class FailureDetector extends RunListener {
    private boolean failed;

    public boolean isSuccessful() {
        return !this.failed;
    }

    @Override
    public void testFailure(Failure failure) throws Exception {
        super.testFailure(failure);
        this.failed = true;
    }
}
