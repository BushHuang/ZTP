package com.xuehai.launcher.data.util;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/data/util/SecretUtil;", "", "()V", "createRandomText", "", "length", "", "getAOffsetStr", "index", "add", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SecretUtil {
    public static final SecretUtil INSTANCE = new SecretUtil();

    private SecretUtil() {
    }

    @JvmStatic
    public static final String createRandomText(int length) {
        char[] charArray = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        Random random = new Random();
        String str = "";
        for (int i = 0; i < length; i++) {
            str = str + charArray[random.nextInt(charArray.length)];
        }
        return str;
    }

    @JvmStatic
    public static final String getAOffsetStr(int index, String add) {
        Intrinsics.checkNotNullParameter(add, "add");
        return ((char) (index + 65)) + add;
    }

    public static String getAOffsetStr$default(int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        return getAOffsetStr(i, str);
    }
}
