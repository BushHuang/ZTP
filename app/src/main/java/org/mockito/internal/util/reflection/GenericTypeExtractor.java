package org.mockito.internal.util.reflection;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class GenericTypeExtractor {
    private static Class<?> extractGeneric(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return Object.class;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        return (actualTypeArguments.length <= 0 || !(actualTypeArguments[0] instanceof Class)) ? Object.class : (Class) actualTypeArguments[0];
    }

    private static Type findGenericInterface(Class<?> cls, Class<?> cls2) {
        for (int i = 0; i < cls.getInterfaces().length; i++) {
            Class<?> cls3 = cls.getInterfaces()[i];
            if (cls3 == cls2) {
                return cls.getGenericInterfaces()[0];
            }
            Type typeFindGenericInterface = findGenericInterface(cls3, cls2);
            if (typeFindGenericInterface != null) {
                return typeFindGenericInterface;
            }
        }
        return null;
    }

    public static Class<?> genericTypeOf(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        while (cls != Object.class) {
            if (cls.getSuperclass() == cls2) {
                return extractGeneric(cls.getGenericSuperclass());
            }
            Type typeFindGenericInterface = findGenericInterface(cls, cls3);
            if (typeFindGenericInterface != null) {
                return extractGeneric(typeFindGenericInterface);
            }
            cls = cls.getSuperclass();
        }
        return Object.class;
    }
}
