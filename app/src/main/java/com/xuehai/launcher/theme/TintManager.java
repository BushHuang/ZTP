package com.xuehai.launcher.theme;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0004J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0004J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0004J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\u000b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/theme/TintManager;", "", "()V", "attrToColorId", "", "context", "Landroid/content/Context;", "attrRes", "attrToResourceId", "getColorStateList", "Landroid/content/res/ColorStateList;", "resId", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TintManager {
    public static final TintManager INSTANCE = new TintManager();

    private TintManager() {
    }

    public final int attrToColorId(Context context, int attrRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{attrRes});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public final int attrToResourceId(Context context, int attrRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{attrRes});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public final ColorStateList getColorStateList(int resId) {
        if (resId == 0) {
            return null;
        }
        return ColorStateList.valueOf(resId);
    }

    public final ColorStateList getColorStateList(Context context, int attrRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (attrRes == 0) {
            return null;
        }
        return context.obtainStyledAttributes(new int[]{attrRes}).getColorStateList(0);
    }
}
