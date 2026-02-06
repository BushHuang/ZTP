package org.mockito.internal.junit;

import org.mockito.mock.MockCreationSettings;

public class NoOpTestListener implements MockitoTestListener {
    @Override
    public void onMockCreated(Object obj, MockCreationSettings mockCreationSettings) {
    }

    @Override
    public void testFinished(TestFinishedEvent testFinishedEvent) {
    }
}
