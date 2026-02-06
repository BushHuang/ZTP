package com.xuehai.launcher.common.ext;

import android.content.Context;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.widget.CustomToast;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\b"}, d2 = {"longToast", "", "", "center", "", "", "", "toast", "common_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ToastExtKt {
    public static final void longToast(int i, boolean z) {
        Context context = XhBaseApplication.mContext;
        if (context != null) {
            CustomToast.showLongToast(context.getText(i).toString(), z);
        }
    }

    public static final void longToast(CharSequence charSequence, boolean z) {
        if (charSequence != null) {
            CustomToast.showLongToast(charSequence, z);
        }
    }

    public static final void longToast(String str, boolean z) {
        if (str != null) {
            CustomToast.showLongToast(str, z);
        }
    }

    public static void longToast$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        longToast(i, z);
    }

    public static void longToast$default(CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        longToast(charSequence, z);
    }

    public static void longToast$default(String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        longToast(str, z);
    }

    public static final void toast(int i, boolean z) {
        Context context = XhBaseApplication.mContext;
        if (context != null) {
            CustomToast.showToast(context.getText(i).toString(), z);
        }
    }

    public static final void toast(CharSequence charSequence, boolean z) {
        if (charSequence != null) {
            CustomToast.showToast(charSequence, z);
        }
    }

    public static final void toast(String str, boolean z) {
        if (str != null) {
            CustomToast.showToast(str, z);
        }
    }

    public static void toast$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        toast(i, z);
    }

    public static void toast$default(CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        toast(charSequence, z);
    }

    public static void toast$default(String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        toast(str, z);
    }
}
