package org.mockito.internal.creation;

import java.util.Arrays;

public class SuspendMethod {
    private static final String KOTLIN_CONTINUATION = "kotlin.coroutines.experimental.Continuation";

    public static Class<?>[] trimSuspendParameterTypes(Class<?>[] clsArr) {
        int length = clsArr.length;
        if (length <= 0) {
            return clsArr;
        }
        int i = length - 1;
        return clsArr[i].getName().equals("kotlin.coroutines.experimental.Continuation") ? (Class[]) Arrays.copyOf(clsArr, i) : clsArr;
    }
}
