package org.mockito.configuration;

import org.mockito.internal.configuration.InjectingAnnotationEngine;
import org.mockito.internal.stubbing.defaultanswers.ReturnsEmptyValues;
import org.mockito.stubbing.Answer;

public class DefaultMockitoConfiguration implements IMockitoConfiguration {
    @Override
    public boolean cleansStackTrace() {
        return true;
    }

    @Override
    public boolean enableClassCache() {
        return true;
    }

    @Override
    public AnnotationEngine getAnnotationEngine() {
        return new InjectingAnnotationEngine();
    }

    @Override
    public Answer<Object> getDefaultAnswer() {
        return new ReturnsEmptyValues();
    }
}
