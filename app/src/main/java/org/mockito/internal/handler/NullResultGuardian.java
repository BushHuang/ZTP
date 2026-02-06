package org.mockito.internal.handler;

import org.mockito.internal.util.Primitives;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationContainer;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;

class NullResultGuardian<T> implements MockHandler<T> {
    private final MockHandler<T> delegate;

    public NullResultGuardian(MockHandler<T> mockHandler) {
        this.delegate = mockHandler;
    }

    @Override
    public InvocationContainer getInvocationContainer() {
        return this.delegate.getInvocationContainer();
    }

    @Override
    public MockCreationSettings<T> getMockSettings() {
        return this.delegate.getMockSettings();
    }

    @Override
    public Object handle(Invocation invocation) throws Throwable {
        Object objHandle = this.delegate.handle(invocation);
        Class<?> returnType = invocation.getMethod().getReturnType();
        return (objHandle == null && returnType.isPrimitive()) ? Primitives.defaultValue(returnType) : objHandle;
    }
}
