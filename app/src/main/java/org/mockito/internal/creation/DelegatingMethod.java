package org.mockito.internal.creation;

import java.lang.reflect.Method;
import org.mockito.internal.invocation.MockitoMethod;

public class DelegatingMethod implements MockitoMethod {
    static final boolean $assertionsDisabled = false;
    private final Method method;
    private final Class<?>[] parameterTypes;

    public DelegatingMethod(Method method) {
        this.method = method;
        this.parameterTypes = SuspendMethod.trimSuspendParameterTypes(method.getParameterTypes());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj instanceof DelegatingMethod ? this.method.equals(((DelegatingMethod) obj).method) : this.method.equals(obj);
    }

    @Override
    public Class<?>[] getExceptionTypes() {
        return this.method.getExceptionTypes();
    }

    @Override
    public Method getJavaMethod() {
        return this.method;
    }

    @Override
    public String getName() {
        return this.method.getName();
    }

    @Override
    public Class<?>[] getParameterTypes() {
        return this.parameterTypes;
    }

    @Override
    public Class<?> getReturnType() {
        return this.method.getReturnType();
    }

    public int hashCode() {
        return this.method.hashCode();
    }

    @Override
    public boolean isAbstract() {
        return (this.method.getModifiers() & 1024) != 0;
    }

    @Override
    public boolean isVarArgs() {
        return this.method.isVarArgs();
    }
}
