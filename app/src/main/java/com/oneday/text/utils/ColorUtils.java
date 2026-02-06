package com.oneday.text.utils;

import android.graphics.Color;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0005H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oneday/text/utils/ColorUtils;", "", "()V", "COLORS", "Ljava/util/HashMap;", "", "", "buildColorMap", "getHtmlColor", "color", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class ColorUtils {
    private static final HashMap<String, Integer> COLORS;
    public static final ColorUtils INSTANCE;

    static {
        ColorUtils colorUtils = new ColorUtils();
        INSTANCE = colorUtils;
        COLORS = colorUtils.buildColorMap();
    }

    private ColorUtils() {
    }

    private final HashMap<String, Integer> buildColorMap() {
        HashMap<String, Integer> map = new HashMap<>();
        HashMap<String, Integer> map2 = map;
        map2.put("aqua", 65535);
        map2.put("black", 0);
        map2.put("blue", 255);
        map2.put("fuchsia", 16711935);
        map2.put("green", 32768);
        map2.put("grey", 8421504);
        map2.put("lime", 65280);
        map2.put("maroon", 8388608);
        map2.put("navy", 128);
        map2.put("olive", 8421376);
        map2.put("purple", 8388736);
        map2.put("red", 16711680);
        map2.put("silver", 12632256);
        map2.put("teal", 32896);
        map2.put("white", 16777215);
        map2.put("yellow", 16776960);
        return map;
    }

    public final int getHtmlColor(String color) {
        Intrinsics.checkParameterIsNotNull(color, "color");
        HashMap<String, Integer> map = COLORS;
        String lowerCase = color.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        if (lowerCase == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        Integer num = map.get(StringsKt.trim((CharSequence) lowerCase).toString());
        if (num != null) {
            return num.intValue();
        }
        try {
            return Color.parseColor(color);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}
