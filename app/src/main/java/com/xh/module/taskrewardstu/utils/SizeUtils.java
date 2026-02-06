package com.xh.module.taskrewardstu.utils;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002J \u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006¨\u0006$"}, d2 = {"Lcom/xh/module/taskrewardstu/utils/SizeUtils;", "", "()V", "adaptationDimens", "", "srcWidth", "", "srcHeight", "multi", "imgMaxWidthPx", "imgMaxHeightPx", "adaptationMaxHeight", "adaptationMaxHeightPx", "", "adaptationHeight", "adaptationWidth", "adaptationMaxWidth", "adaptationMaxWidthPx", "dp2px", "dpVal", "getDimensionPixelSize", "context", "Landroid/content/Context;", "id", "getScreenHeight", "getScreenWidth", "oddIntToUpperEven", "number", "px2dp", "pxVal", "px2sp", "sizeToFloat", "size", "", "sp2px", "spVal", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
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
        int iOddIntToUpperEven = srcWidth > 0.0f ? (int) (oddIntToUpperEven(srcWidth) * multi) : -1;
        int iOddIntToUpperEven2 = srcHeight > 0.0f ? (int) (oddIntToUpperEven(srcHeight) * multi) : -1;
        int iOddIntToUpperEven3 = imgMaxWidthPx > 0.0f ? oddIntToUpperEven(imgMaxWidthPx) : -1;
        int iOddIntToUpperEven4 = imgMaxHeightPx > 0.0f ? oddIntToUpperEven(imgMaxHeightPx) : -1;
        if (iOddIntToUpperEven3 <= 0 || iOddIntToUpperEven4 <= 0 || iOddIntToUpperEven <= iOddIntToUpperEven3 || iOddIntToUpperEven2 <= iOddIntToUpperEven4) {
            return (iOddIntToUpperEven3 <= 0 || iOddIntToUpperEven <= iOddIntToUpperEven3) ? (iOddIntToUpperEven4 <= 0 || iOddIntToUpperEven2 <= iOddIntToUpperEven4) ? new int[]{iOddIntToUpperEven, iOddIntToUpperEven2} : adaptationMaxHeight(iOddIntToUpperEven4, iOddIntToUpperEven2, iOddIntToUpperEven) : adaptationMaxWidth(iOddIntToUpperEven3, iOddIntToUpperEven, iOddIntToUpperEven2);
        }
        float f = iOddIntToUpperEven;
        float f2 = iOddIntToUpperEven2;
        float fMin = Math.min((iOddIntToUpperEven3 * 1.0f) / f, (iOddIntToUpperEven4 * 1.0f) / f2);
        return new int[]{(int) (f * fMin), (int) (f2 * fMin)};
    }

    public final float dp2px(float dpVal) {
        return TypedValue.applyDimension(1, dpVal, Resources.getSystem().getDisplayMetrics());
    }

    public final int getDimensionPixelSize(Context context, int id) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(id);
    }

    public final int getScreenHeight(Context context) {
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(context, "context");
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    public final int getScreenWidth(Context context) {
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(context, "context");
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels;
    }

    public final int oddIntToUpperEven(float number) {
        double d = number;
        boolean z = false;
        if (0.0d <= d && d <= 1.0d) {
            z = true;
        }
        if (z) {
            return 1;
        }
        int i = (int) number;
        return (i & 1) != 0 ? i + 1 : i;
    }

    public final float px2dp(float pxVal) {
        return pxVal / Resources.getSystem().getDisplayMetrics().density;
    }

    public final float px2sp(float pxVal) {
        return pxVal / Resources.getSystem().getDisplayMetrics().scaledDensity;
    }

    public final float sizeToFloat(String size) {
        Intrinsics.checkNotNullParameter(size, "size");
        if (TextUtils.isEmpty(size)) {
            return -1.0f;
        }
        try {
            String string = StringsKt.trim((CharSequence) size).toString();
            if (!StringsKt.endsWith$default(string, "px", false, 2, (Object) null)) {
                return Float.parseFloat(string);
            }
            String strSubstring = string.substring(0, string.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return Float.parseFloat(strSubstring);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return -1.0f;
        }
    }

    public final float sp2px(float spVal) {
        return TypedValue.applyDimension(2, spVal, Resources.getSystem().getDisplayMetrics());
    }
}
