package com.xh.lib.camera.util;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eH\u0007J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eH\u0007J>\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eJ*\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b¨\u0006\u001f"}, d2 = {"Lcom/xh/lib/camera/util/CameraUtils;", "", "()V", "addLayoutFullScreen", "", "window", "Landroid/view/Window;", "isAllFull", "", "getDefaultDisplay", "Landroid/util/DisplayMetrics;", "context", "Landroid/content/Context;", "getLayoutFullScreenFlag", "", "getScreenHeight", "getScreenWidth", "isInLeft", "mContext", "xPos", "isInRight", "setImmersion", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "isFullScreen", "isLayoutFullScreen", "isLighting", "statusBarColor", "navBarColor", "setImmersionOnWindowFocusChanged", "hasFocus", "module-camera_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CameraUtils {
    public static final CameraUtils INSTANCE = new CameraUtils();

    private CameraUtils() {
    }

    public static void addLayoutFullScreen$default(CameraUtils cameraUtils, Window window, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cameraUtils.addLayoutFullScreen(window, z);
    }

    public static int getLayoutFullScreenFlag$default(CameraUtils cameraUtils, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return cameraUtils.getLayoutFullScreenFlag(z);
    }

    @JvmStatic
    public static final boolean isInLeft(Context mContext, int xPos) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        return xPos < INSTANCE.getScreenWidth(mContext) / 2;
    }

    @JvmStatic
    public static final boolean isInRight(Context mContext, int xPos) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        return xPos > INSTANCE.getScreenWidth(mContext) / 2;
    }

    public static void setImmersionOnWindowFocusChanged$default(CameraUtils cameraUtils, AppCompatActivity appCompatActivity, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        cameraUtils.setImmersionOnWindowFocusChanged(appCompatActivity, z, z2, z3);
    }

    public final void addLayoutFullScreen(Window window, boolean isAllFull) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | getLayoutFullScreenFlag(isAllFull));
    }

    public final DisplayMetrics getDefaultDisplay(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            Object systemService = context.getSystemService("window");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            displayMetrics.setTo(context.getResources().getDisplayMetrics());
        }
        return displayMetrics;
    }

    public final int getLayoutFullScreenFlag(boolean isAllFull) {
        return isAllFull ? 5894 : 5890;
    }

    public final int getScreenHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getDefaultDisplay(context).heightPixels;
    }

    public final int getScreenWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getDefaultDisplay(context).widthPixels;
    }

    public final void setImmersion(AppCompatActivity activity, boolean isFullScreen, boolean isLayoutFullScreen, boolean isLighting, int statusBarColor, int navBarColor) {
        int layoutFullScreenFlag$default;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (Build.VERSION.SDK_INT < 21) {
            activity.getWindow().addFlags(67108864);
            return;
        }
        int color = 0;
        if (isLayoutFullScreen) {
            layoutFullScreenFlag$default = getLayoutFullScreenFlag$default(INSTANCE, false, 1, null);
        } else {
            layoutFullScreenFlag$default = 4352;
            activity.getWindow().addFlags(Integer.MIN_VALUE);
        }
        if (isFullScreen) {
            layoutFullScreenFlag$default |= 4;
        }
        if (navBarColor > 0) {
            activity.getWindow().setNavigationBarColor(ContextCompat.getColor(activity, navBarColor));
        } else if (isLayoutFullScreen) {
            activity.getWindow().setNavigationBarColor(0);
        }
        Window window = activity.getWindow();
        if (!isLayoutFullScreen) {
            if (!isLighting) {
                color = ContextCompat.getColor(activity, statusBarColor);
            } else if (Build.VERSION.SDK_INT >= 23) {
                layoutFullScreenFlag$default |= 8192;
                color = ContextCompat.getColor(activity, statusBarColor);
            } else {
                color = Color.parseColor("#333333");
            }
        }
        window.setStatusBarColor(color);
        activity.getWindow().getDecorView().setSystemUiVisibility(layoutFullScreenFlag$default);
    }

    public final void setImmersionOnWindowFocusChanged(AppCompatActivity activity, boolean isFullScreen, boolean isLayoutFullScreen, boolean hasFocus) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!hasFocus || Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (isLayoutFullScreen) {
            CameraUtils cameraUtils = INSTANCE;
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "window");
            addLayoutFullScreen$default(cameraUtils, window, false, 2, null);
        }
        if (isFullScreen) {
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 4);
        }
    }
}
