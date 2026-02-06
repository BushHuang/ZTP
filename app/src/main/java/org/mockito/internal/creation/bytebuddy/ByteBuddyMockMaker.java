package org.mockito.internal.creation.bytebuddy;

import org.mockito.Incubating;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockMaker;

public class ByteBuddyMockMaker implements ClassCreatingMockMaker {
    private ClassCreatingMockMaker defaultByteBuddyMockMaker = new SubclassByteBuddyMockMaker();

    @Override
    public <T> T createMock(MockCreationSettings<T> mockCreationSettings, MockHandler mockHandler) {
        return (T) this.defaultByteBuddyMockMaker.createMock(mockCreationSettings, mockHandler);
    }

    @Override
    public <T> Class<? extends T> createMockType(MockCreationSettings<T> mockCreationSettings) {
        return this.defaultByteBuddyMockMaker.createMockType(mockCreationSettings);
    }

    @Override
    public MockHandler getHandler(Object obj) {
        return this.defaultByteBuddyMockMaker.getHandler(obj);
    }

    @Override
    @Incubating
    public MockMaker.TypeMockability isTypeMockable(Class<?> cls) {
        return this.defaultByteBuddyMockMaker.isTypeMockable(cls);
    }

    @Override
    public void resetMock(Object obj, MockHandler mockHandler, MockCreationSettings mockCreationSettings) {
        this.defaultByteBuddyMockMaker.resetMock(obj, mockHandler, mockCreationSettings);
    }
}
