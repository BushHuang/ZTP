package org.mockito.internal.junit;

import org.mockito.exceptions.verification.junit.ArgumentsAreDifferent;

public class ExceptionFactory {
    private static final boolean hasJUnit = canLoadJunitClass();

    private static class JUnitArgsAreDifferent {
        private JUnitArgsAreDifferent() {
        }

        static AssertionError create(String str, String str2, String str3) {
            return new ArgumentsAreDifferent(str, str2, str3);
        }
    }

    private ExceptionFactory() {
    }

    private static boolean canLoadJunitClass() {
        try {
            JUnitArgsAreDifferent.create("message", "wanted", "actual");
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public static AssertionError createArgumentsAreDifferentException(String str, String str2, String str3) {
        return hasJUnit ? createJUnitArgumentsAreDifferent(str, str2, str3) : new org.mockito.exceptions.verification.ArgumentsAreDifferent(str);
    }

    private static AssertionError createJUnitArgumentsAreDifferent(String str, String str2, String str3) {
        return JUnitArgsAreDifferent.create(str, str2, str3);
    }
}
