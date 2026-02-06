package com.xuehai.launcher.reminder.dialog.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0002\u001a+\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00072\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"safeGetFont", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "res", "", "font", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "attr", "(Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/Typeface;", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class FontsKt {
    public static final Typeface font(MaterialDialog materialDialog, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        MDUtil.INSTANCE.assertOneSet("font", num2, num);
        if (num != null) {
            return safeGetFont(materialDialog.getWindowContext(), num.intValue());
        }
        if (num2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        TypedArray typedArrayObtainStyledAttributes = materialDialog.getWindowContext().getTheme().obtainStyledAttributes(new int[]{num2.intValue()});
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId == 0) {
                return null;
            }
            return safeGetFont(materialDialog.getWindowContext(), resourceId);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static Typeface font$default(MaterialDialog materialDialog, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        return font(materialDialog, num, num2);
    }

    private static final Typeface safeGetFont(Context context, int i) {
        try {
            return ResourcesCompat.getFont(context, i);
        } catch (Throwable th) {
            th.printStackTrace();
            return (Typeface) null;
        }
    }
}
