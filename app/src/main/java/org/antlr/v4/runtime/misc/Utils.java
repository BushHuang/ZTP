package org.antlr.v4.runtime.misc;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Utils {
    public static int count(String str, char c) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == c) {
                i++;
            }
        }
        return i;
    }

    public static String escapeWhitespace(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c == ' ' && z) {
                sb.append((char) 183);
            } else if (c == '\t') {
                sb.append("\\t");
            } else if (c == '\n') {
                sb.append("\\n");
            } else if (c == '\r') {
                sb.append("\\r");
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String expandTabs(String str, int i) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\t') {
                int i4 = i - (i2 % i);
                i2 += i4;
                sb.append(spaces(i4));
            } else if (cCharAt != '\n') {
                i2++;
                sb.append(cCharAt);
            } else {
                sb.append(cCharAt);
                i2 = 0;
            }
        }
        return sb.toString();
    }

    public static <T> String join(Iterator<T> it, String str) {
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static <T> String join(T[] tArr, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tArr.length; i++) {
            sb.append(tArr[i]);
            if (i < tArr.length - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static String newlines(int i) {
        return sequence(i, "\n");
    }

    public static int numNonnull(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        int i = 0;
        for (Object obj : objArr) {
            if (obj != null) {
                i++;
            }
        }
        return i;
    }

    public static char[] readFile(String str) throws IOException {
        return readFile(str, null);
    }

    public static char[] readFile(String str, String str2) throws IOException {
        int length = (int) new File(str).length();
        FileInputStream fileInputStream = new FileInputStream(str);
        InputStreamReader inputStreamReader = str2 != null ? new InputStreamReader(fileInputStream, str2) : new InputStreamReader(fileInputStream);
        try {
            char[] cArrCopyOf = new char[length];
            int i = inputStreamReader.read(cArrCopyOf);
            if (i < length) {
                cArrCopyOf = Arrays.copyOf(cArrCopyOf, i);
            }
            return cArrCopyOf;
        } finally {
            inputStreamReader.close();
        }
    }

    public static <T> void removeAllElements(Collection<T> collection, T t) {
        if (collection == null) {
            return;
        }
        while (collection.contains(t)) {
            collection.remove(t);
        }
    }

    public static String sequence(int i, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 1; i2 <= i; i2++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static String spaces(int i) {
        return sequence(i, " ");
    }

    public static char[] toCharArray(IntegerList integerList) {
        if (integerList == null) {
            return null;
        }
        return integerList.toCharArray();
    }

    public static Map<String, Integer> toMap(String[] strArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < strArr.length; i++) {
            map.put(strArr[i], Integer.valueOf(i));
        }
        return map;
    }

    public static IntervalSet toSet(BitSet bitSet) {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        int iNextSetBit = bitSet.nextSetBit(0);
        while (iNextSetBit >= 0) {
            intervalSet.add(iNextSetBit);
            iNextSetBit = bitSet.nextSetBit(iNextSetBit + 1);
        }
        return intervalSet;
    }

    public static void writeFile(String str, String str2) throws IOException {
        writeFile(str, str2, null);
    }

    public static void writeFile(String str, String str2, String str3) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        OutputStreamWriter outputStreamWriter = str3 != null ? new OutputStreamWriter(fileOutputStream, str3) : new OutputStreamWriter(fileOutputStream);
        try {
            outputStreamWriter.write(str2);
        } finally {
            outputStreamWriter.close();
        }
    }
}
