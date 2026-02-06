package org.mockito.internal.junit;

import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.util.MockitoLogger;
import org.mockito.mock.MockCreationSettings;

public class MismatchReportingTestListener implements MockitoTestListener {
    private final MockitoLogger logger;
    private List<Object> mocks = new LinkedList();

    public MismatchReportingTestListener(MockitoLogger mockitoLogger) {
        this.logger = mockitoLogger;
    }

    @Override
    public void onMockCreated(Object obj, MockCreationSettings mockCreationSettings) {
        this.mocks.add(obj);
    }

    @Override
    public void testFinished(TestFinishedEvent testFinishedEvent) {
        List<Object> list = this.mocks;
        this.mocks = new LinkedList();
        if (testFinishedEvent.getFailure() != null) {
            new ArgMismatchFinder().getStubbingArgMismatches(list).format(testFinishedEvent.getTestName(), this.logger);
        }
    }
}
