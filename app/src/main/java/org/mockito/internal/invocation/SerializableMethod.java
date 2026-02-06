package org.mockito.internal.invocation;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.creation.SuspendMethod;

public class SerializableMethod implements Serializable, MockitoMethod {
    private static final long serialVersionUID = 6005610965006048445L;
    private final Class<?> declaringClass;
    private final Class<?>[] exceptionTypes;
    private final boolean isAbstract;
    private final boolean isVarArgs;
    private volatile transient Method method;
    private final String methodName;
    private final Class<?>[] parameterTypes;
    private final Class<?> returnType;

    public SerializableMethod(Method method) {
        this.method = method;
        this.declaringClass = method.getDeclaringClass();
        this.methodName = method.getName();
        this.parameterTypes = SuspendMethod.trimSuspendParameterTypes(method.getParameterTypes());
        this.returnType = method.getReturnType();
        this.exceptionTypes = method.getExceptionTypes();
        this.isVarArgs = method.isVarArgs();
        this.isAbstract = (method.getModifiers() & 1024) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SerializableMethod serializableMethod = (SerializableMethod) obj;
        Class<?> cls = this.declaringClass;
        if (cls == null) {
            if (serializableMethod.declaringClass != null) {
                return false;
            }
        } else if (!cls.equals(serializableMethod.declaringClass)) {
            return false;
        }
        String str = this.methodName;
        if (str == null) {
            if (serializableMethod.methodName != null) {
                return false;
            }
        } else if (!str.equals(serializableMethod.methodName)) {
            return false;
        }
        if (!Arrays.equals(this.parameterTypes, serializableMethod.parameterTypes)) {
            return false;
        }
        Class<?> cls2 = this.returnType;
        if (cls2 == null) {
            if (serializableMethod.returnType != null) {
                return false;
            }
        } else if (!cls2.equals(serializableMethod.returnType)) {
            return false;
        }
        return true;
    }

    @Override
    public Class<?>[] getExceptionTypes() {
        return this.exceptionTypes;
    }

    @Override
    public Method getJavaMethod() {
        if (this.method != null) {
            return this.method;
        }
        try {
            this.method = this.declaringClass.getDeclaredMethod(this.methodName, this.parameterTypes);
            return this.method;
        } catch (NoSuchMethodException e) {
            throw new MockitoException(String.format("The method %1$s.%2$s does not exists and you should not get to this point.\nPlease report this as a defect with an example of how to reproduce it.", this.declaringClass, this.methodName), e);
        } catch (SecurityException e2) {
            throw new MockitoException(String.format("The method %1$s.%2$s is probably private or protected and cannot be mocked.\nPlease report this as a defect with an example of how to reproduce it.", this.declaringClass, this.methodName), e2);
        }
    }

    @Override
    public String getName() {
        return this.methodName;
    }

    @Override
    public Class<?>[] getParameterTypes() {
        return this.parameterTypes;
    }

    @Override
    public Class<?> getReturnType() {
        return this.returnType;
    }

    public int hashCode() {
        return 1;
    }

    @Override
    public boolean isAbstract() {
        return this.isAbstract;
    }

    @Override
    public boolean isVarArgs() {
        return this.isVarArgs;
    }
}
