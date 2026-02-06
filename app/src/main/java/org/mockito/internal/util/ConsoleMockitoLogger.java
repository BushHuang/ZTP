package org.mockito.internal.util;

public class ConsoleMockitoLogger implements MockitoLogger {
    @Override
    public void log(Object obj) {
        System.out.println(obj);
    }
}
