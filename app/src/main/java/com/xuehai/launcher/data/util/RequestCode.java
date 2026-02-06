package com.xuehai.launcher.data.util;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\f\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R.\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00040\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/data/util/RequestCode;", "", "()V", "CAMERA", "", "getCAMERA", "()I", "codeMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "nextCode", "get", "clazz", "Ljava/lang/Class;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RequestCode {
    public static final RequestCode INSTANCE = new RequestCode();
    private static final int CAMERA = 19;
    private static int nextCode = 20;
    private static final HashMap<String, Integer> codeMap = new HashMap<>();

    private RequestCode() {
    }

    public final int get(Class<?> clazz) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        synchronized (codeMap) {
            String name = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
            numValueOf = codeMap.get(name);
            if (numValueOf == null) {
                codeMap.put(name, Integer.valueOf(nextCode));
                int i = nextCode;
                nextCode = i + 1;
                numValueOf = Integer.valueOf(i);
            }
        }
        Intrinsics.checkNotNullExpressionValue(numValueOf, "synchronized(codeMap) {\n…+\n            }\n        }");
        return numValueOf.intValue();
    }

    public final int getCAMERA() {
        return CAMERA;
    }
}
