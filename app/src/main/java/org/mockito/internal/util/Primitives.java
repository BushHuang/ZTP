package org.mockito.internal.util;

import java.util.HashMap;
import java.util.Map;

public class Primitives {
    private static final Map<Class<?>, Class<?>> PRIMITIVE_TYPES = new HashMap();
    private static final Map<Class<?>, Object> PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES = new HashMap();

    static {
        PRIMITIVE_TYPES.put(Boolean.class, Boolean.TYPE);
        PRIMITIVE_TYPES.put(Character.class, Character.TYPE);
        PRIMITIVE_TYPES.put(Byte.class, Byte.TYPE);
        PRIMITIVE_TYPES.put(Short.class, Short.TYPE);
        PRIMITIVE_TYPES.put(Integer.class, Integer.TYPE);
        PRIMITIVE_TYPES.put(Long.class, Long.TYPE);
        PRIMITIVE_TYPES.put(Float.class, Float.TYPE);
        PRIMITIVE_TYPES.put(Double.class, Double.TYPE);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Boolean.class, false);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Character.class, (char) 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Byte.class, (byte) 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Short.class, (short) 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Integer.class, 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Long.class, 0L);
        Map<Class<?>, Object> map = PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES;
        Float fValueOf = Float.valueOf(0.0f);
        map.put(Float.class, fValueOf);
        Map<Class<?>, Object> map2 = PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES;
        Double dValueOf = Double.valueOf(0.0d);
        map2.put(Double.class, dValueOf);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Boolean.TYPE, false);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Character.TYPE, (char) 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Byte.TYPE, (byte) 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Short.TYPE, (short) 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Integer.TYPE, 0);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Long.TYPE, 0L);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Float.TYPE, fValueOf);
        PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.put(Double.TYPE, dValueOf);
    }

    public static <T> T defaultValue(Class<T> cls) {
        return (T) PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.get(cls);
    }

    public static boolean isAssignableFromWrapper(Class<?> cls, Class<?> cls2) {
        if (isPrimitiveOrWrapper(cls) && isPrimitiveOrWrapper(cls2)) {
            return primitiveTypeOf(cls).isAssignableFrom(primitiveTypeOf(cls2));
        }
        return false;
    }

    public static boolean isPrimitiveOrWrapper(Class<?> cls) {
        return PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.containsKey(cls);
    }

    public static <T> Class<T> primitiveTypeOf(Class<T> cls) {
        return cls.isPrimitive() ? cls : (Class) PRIMITIVE_TYPES.get(cls);
    }
}
