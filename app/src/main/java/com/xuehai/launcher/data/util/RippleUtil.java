package com.xuehai.launcher.data.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import com.xh.xhcore.common.base.XhBaseApplication;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u001a\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\t2\b\b\u0001\u0010\b\u001a\u00020\tH\u0007J(\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/data/util/RippleUtil;", "", "()V", "convertToRippleDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "background", "pressed", "", "", "view", "Landroid/view/View;", "getColorStateList", "Landroid/content/res/ColorStateList;", "getRippleDrawable", "drawable", "setHotspotBounds", "centerX", "centerY", "radius", "rippleDrawable", "Landroid/graphics/drawable/RippleDrawable;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RippleUtil {
    public static final RippleUtil INSTANCE = new RippleUtil();

    private RippleUtil() {
    }

    @JvmStatic
    public static final Drawable convertToRippleDrawable(Context context, Drawable background, int pressed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(background, "background");
        return Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(getColorStateList(context.getResources().getColor(pressed)), background, null) : background;
    }

    @JvmStatic
    public static final void convertToRippleDrawable(View view, int pressed) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackground(new RippleDrawable(getColorStateList(view.getContext().getResources().getColor(pressed)), view.getBackground(), null));
    }

    @JvmStatic
    public static final ColorStateList getColorStateList(int pressed) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(pressed);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(pressed)");
        return colorStateListValueOf;
    }

    @JvmStatic
    public static final Drawable getRippleDrawable(int drawable, int pressed) {
        Context context = XhBaseApplication.mContext;
        return new RippleDrawable(getColorStateList(context.getResources().getColor(pressed)), context.getDrawable(drawable), null);
    }

    @JvmStatic
    public static final void setHotspotBounds(int centerX, int centerY, int radius, RippleDrawable rippleDrawable) {
        Intrinsics.checkNotNullParameter(rippleDrawable, "rippleDrawable");
        int iSqrt = (int) (radius / Math.sqrt(2.0d));
        rippleDrawable.setHotspotBounds(centerX - iSqrt, centerY - iSqrt, centerX + iSqrt, centerY + iSqrt);
    }
}
