package com.xuehai.launcher.common.widget;

import android.content.Context;
import com.xh.view.ToastUtil;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007J\u001a\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\"\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003J\u001c\u0010\u0010\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/widget/CustomToast;", "", "()V", "DURATION_LONG", "", "DURATION_SHORT", "TAG", "", "showErrorToast", "", "resId", "msg", "showLongToast", "", "center", "", "showToast", "message", "duration", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomToast {
    private static final int DURATION_LONG = 1;
    private static final int DURATION_SHORT = 0;
    public static final CustomToast INSTANCE = new CustomToast();
    private static final String TAG = "CustomToast";

    private CustomToast() {
    }

    @JvmStatic
    public static final void showErrorToast(int resId) {
        ToastUtil.showLong((Context) BaseApplication.INSTANCE.getInstance(), resId, true);
    }

    @JvmStatic
    public static final void showErrorToast(String msg) {
        ToastUtil.showLong((Context) BaseApplication.INSTANCE.getInstance(), (CharSequence) msg, true);
    }

    @JvmStatic
    public static final void showLongToast(CharSequence msg, boolean center) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        showToast(msg, 1, center);
    }

    public static void showLongToast$default(CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        showLongToast(charSequence, z);
    }

    @JvmStatic
    private static final void showToast(CharSequence message, int duration, boolean center) {
        Context context = XhBaseApplication.mContext;
        if (context != null) {
            ToastUtil.showToast(context, message, duration, center);
        } else {
            LogUtils.Companion.e$default(LogUtils.INSTANCE, "CustomToast", "XhBaseApplication.mContext is null", null, 4, null);
        }
    }

    @JvmStatic
    public static final void showToast(CharSequence msg, boolean center) {
        if (msg == null || msg.length() == 0) {
            return;
        }
        showToast(msg, 0, center);
    }

    @JvmStatic
    public static final void showToast(String msg) {
        ToastUtil.showShort((Context) BaseApplication.INSTANCE.getInstance(), (CharSequence) msg, true);
    }

    static void showToast$default(CharSequence charSequence, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        showToast(charSequence, i, z);
    }

    public static void showToast$default(CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        showToast(charSequence, z);
    }
}
