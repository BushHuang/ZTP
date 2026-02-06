package com.oneday.text.utils;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import com.oneday.text.PowerTextCore;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002J \u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0010\u0010\u0014\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006¨\u0006\""}, d2 = {"Lcom/oneday/text/utils/SizeUtils;", "", "()V", "adaptationDimens", "", "srcWidth", "", "srcHeight", "multi", "imgMaxWidthPx", "imgMaxHeightPx", "adaptationMaxHeight", "adaptationMaxHeightPx", "", "adaptationHeight", "adaptationWidth", "adaptationMaxWidth", "adaptationMaxWidthPx", "dp2px", "dpVal", "getDimensionPixelSize", "id", "getScreenHeight", "getScreenWidth", "oddIntToUpperEven", "number", "px2dp", "pxVal", "px2sp", "sizeToFloat", "size", "", "sp2px", "spVal", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class SizeUtils {
    public static final SizeUtils INSTANCE = new SizeUtils();

    private SizeUtils() {
    }

    private final int[] adaptationMaxHeight(int adaptationMaxHeightPx, int adaptationHeight, int adaptationWidth) {
        return new int[]{(int) (adaptationWidth * ((adaptationMaxHeightPx * 1.0f) / adaptationHeight)), adaptationMaxHeightPx};
    }

    private final int[] adaptationMaxWidth(int adaptationMaxWidthPx, int adaptationWidth, int adaptationHeight) {
        return new int[]{adaptationMaxWidthPx, (int) (adaptationHeight * ((adaptationMaxWidthPx * 1.0f) / adaptationWidth))};
    }

    public final int[] adaptationDimens(float srcWidth, float srcHeight, float multi, float imgMaxWidthPx, float imgMaxHeightPx) {
        float f = 0;
        int iOddIntToUpperEven = srcWidth > f ? (int) (oddIntToUpperEven(srcWidth) * multi) : -1;
        int iOddIntToUpperEven2 = srcHeight > f ? (int) (oddIntToUpperEven(srcHeight) * multi) : -1;
        int iOddIntToUpperEven3 = imgMaxWidthPx > f ? oddIntToUpperEven(imgMaxWidthPx) : -1;
        int iOddIntToUpperEven4 = imgMaxHeightPx > f ? oddIntToUpperEven(imgMaxHeightPx) : -1;
        if (iOddIntToUpperEven3 <= 0 || iOddIntToUpperEven4 <= 0 || iOddIntToUpperEven <= iOddIntToUpperEven3 || iOddIntToUpperEven2 <= iOddIntToUpperEven4) {
            return (iOddIntToUpperEven3 <= 0 || iOddIntToUpperEven <= iOddIntToUpperEven3) ? (iOddIntToUpperEven4 <= 0 || iOddIntToUpperEven2 <= iOddIntToUpperEven4) ? new int[]{iOddIntToUpperEven, iOddIntToUpperEven2} : adaptationMaxHeight(iOddIntToUpperEven4, iOddIntToUpperEven2, iOddIntToUpperEven) : adaptationMaxWidth(iOddIntToUpperEven3, iOddIntToUpperEven, iOddIntToUpperEven2);
        }
        float f2 = iOddIntToUpperEven;
        float f3 = iOddIntToUpperEven2;
        float fMin = Math.min((iOddIntToUpperEven3 * 1.0f) / f2, (iOddIntToUpperEven4 * 1.0f) / f3);
        return new int[]{(int) (f2 * fMin), (int) (f3 * fMin)};
    }

    public final float dp2px(float dpVal) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(1, dpVal, system.getDisplayMetrics());
    }

    public final int getDimensionPixelSize(int id) {
        return PowerTextCore.INSTANCE.getContext().getResources().getDimensionPixelSize(id);
    }

    public final int getScreenHeight() {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) PowerTextCore.INSTANCE.getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    public final int getScreenWidth() {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) PowerTextCore.INSTANCE.getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels;
    }

    public final int oddIntToUpperEven(float number) {
        double d = number;
        if (d >= 0.0d && d <= 1.0d) {
            return 1;
        }
        int i = (int) number;
        return (i & 1) != 0 ? i + 1 : i;
    }

    public final float px2dp(float pxVal) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return pxVal / system.getDisplayMetrics().density;
    }

    public final float px2sp(float pxVal) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return pxVal / system.getDisplayMetrics().scaledDensity;
    }

    public final float sizeToFloat(String size) {
        Intrinsics.checkParameterIsNotNull(size, "size");
        if (TextUtils.isEmpty(size)) {
            return -1.0f;
        }
        try {
            String string = StringsKt.trim((CharSequence) size).toString();
            if (!StringsKt.endsWith$default(string, "px", false, 2, (Object) null)) {
                return Float.parseFloat(string);
            }
            int length = string.length() - 2;
            if (string == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = string.substring(0, length);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return Float.parseFloat(strSubstring);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return -1.0f;
        }
    }

    public final float sp2px(float spVal) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return TypedValue.applyDimension(2, spVal, system.getDisplayMetrics());
    }
}
