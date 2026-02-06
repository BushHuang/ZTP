package com.xh.response.libcommon.extension;

import android.content.Context;
import com.xh.response.libcommon.helper.ToastHelper;
import com.xh.xhcore.common.base.XhBaseApplication;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\b"}, d2 = {"longToast", "", "", "center", "", "", "", "toast", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ToastExtendKt {
    public static final void longToast(int i, boolean z) {
        Context context = XhBaseApplication.mContext;
        if (context == null) {
            return;
        }
        ToastHelper.showLongToast(context.getText(i).toString(), z);
    }

    public static final void longToast(CharSequence charSequence, boolean z) {
        if (charSequence == null) {
            return;
        }
        ToastHelper.showLongToast(charSequence, z);
    }

    public static final void longToast(String str, boolean z) {
        if (str == null) {
            return;
        }
        ToastHelper.showLongToast(str, z);
    }

    public static void longToast$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        longToast(i, z);
    }

    public static void longToast$default(CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        longToast(charSequence, z);
    }

    public static void longToast$default(String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        longToast(str, z);
    }

    public static final void toast(int i, boolean z) {
        Context context = XhBaseApplication.mContext;
        if (context == null) {
            return;
        }
        ToastHelper.showToast(context.getText(i).toString(), z);
    }

    public static final void toast(CharSequence charSequence, boolean z) {
        if (charSequence == null) {
            return;
        }
        ToastHelper.showToast(charSequence, z);
    }

    public static final void toast(String str, boolean z) {
        if (str == null) {
            return;
        }
        ToastHelper.showToast(str, z);
    }

    public static void toast$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        toast(i, z);
    }

    public static void toast$default(CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        toast(charSequence, z);
    }

    public static void toast$default(String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        toast(str, z);
    }
}
