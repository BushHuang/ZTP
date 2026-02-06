package org.mockito.internal.util.reflection;

import java.lang.reflect.AccessibleObject;

public class AccessibilityChanger {
    static final boolean $assertionsDisabled = false;
    private Boolean wasAccessible = null;

    public void enableAccess(AccessibleObject accessibleObject) throws SecurityException {
        this.wasAccessible = Boolean.valueOf(accessibleObject.isAccessible());
        accessibleObject.setAccessible(true);
    }

    public void safelyDisableAccess(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(this.wasAccessible.booleanValue());
        } catch (Throwable unused) {
        }
    }
}
