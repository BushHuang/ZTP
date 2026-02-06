package org.mockito.internal.util.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

public class BeanPropertySetter {
    private static final String SET_PREFIX = "set";
    private final Field field;
    private final boolean reportNoSetterFound;
    private final Object target;

    public BeanPropertySetter(Object obj, Field field) {
        this(obj, field, false);
    }

    public BeanPropertySetter(Object obj, Field field, boolean z) {
        this.field = field;
        this.target = obj;
        this.reportNoSetterFound = z;
    }

    private void reportNoSetterFound() {
        if (this.reportNoSetterFound) {
            throw new RuntimeException("Problems setting value on object: [" + this.target + "] for property : [" + this.field.getName() + "], setter not found");
        }
    }

    private String setterName(String str) {
        return "set" + str.substring(0, 1).toUpperCase(Locale.ENGLISH) + str.substring(1);
    }

    public boolean set(Object obj) {
        AccessibilityChanger accessibilityChanger = new AccessibilityChanger();
        Method method = null;
        try {
            try {
                try {
                    method = this.target.getClass().getMethod(setterName(this.field.getName()), this.field.getType());
                    accessibilityChanger.enableAccess(method);
                    method.invoke(this.target, obj);
                    if (method != null) {
                        accessibilityChanger.safelyDisableAccess(method);
                    }
                    return true;
                } catch (NoSuchMethodException unused) {
                    reportNoSetterFound();
                    if (method != null) {
                        accessibilityChanger.safelyDisableAccess(method);
                    }
                    reportNoSetterFound();
                    return false;
                } catch (InvocationTargetException e) {
                    throw new RuntimeException("Setter '" + method + "' of '" + this.target + "' with value '" + obj + "' threw exception : '" + e.getTargetException() + "'", e);
                }
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("Access not authorized on field '" + this.field + "' of object '" + this.target + "' with value: '" + obj + "'", e2);
            }
        } catch (Throwable th) {
            if (method != null) {
                accessibilityChanger.safelyDisableAccess(method);
            }
            throw th;
        }
    }
}
