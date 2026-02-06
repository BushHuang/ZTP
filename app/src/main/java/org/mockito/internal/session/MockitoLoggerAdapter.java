package org.mockito.internal.session;

import org.mockito.internal.util.MockitoLogger;
import org.mockito.session.MockitoSessionLogger;

class MockitoLoggerAdapter implements MockitoLogger {
    private final MockitoSessionLogger logger;

    MockitoLoggerAdapter(MockitoSessionLogger mockitoSessionLogger) {
        this.logger = mockitoSessionLogger;
    }

    @Override
    public void log(Object obj) {
        this.logger.log(String.valueOf(obj));
    }
}
