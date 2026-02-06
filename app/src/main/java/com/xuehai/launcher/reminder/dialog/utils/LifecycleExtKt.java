package com.xuehai.launcher.reminder.dialog.utils;

import androidx.lifecycle.LifecycleOwner;
import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import com.xuehai.launcher.reminder.dialog.internal.DialogLifecycleObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"lifecycleOwner", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class LifecycleExtKt {
    public static final MaterialDialog lifecycleOwner(MaterialDialog materialDialog, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        DialogLifecycleObserver dialogLifecycleObserver = new DialogLifecycleObserver(new LifecycleExtKt$lifecycleOwner$observer$1(materialDialog));
        if (lifecycleOwner == null) {
            Object windowContext = materialDialog.getWindowContext();
            lifecycleOwner = windowContext instanceof LifecycleOwner ? (LifecycleOwner) windowContext : null;
            if (lifecycleOwner == null) {
                throw new IllegalStateException(materialDialog.getWindowContext() + " is not a LifecycleOwner.");
            }
        }
        lifecycleOwner.getLifecycle().addObserver(dialogLifecycleObserver);
        return materialDialog;
    }

    public static MaterialDialog lifecycleOwner$default(MaterialDialog materialDialog, LifecycleOwner lifecycleOwner, int i, Object obj) {
        if ((i & 1) != 0) {
            lifecycleOwner = null;
        }
        return lifecycleOwner(materialDialog, lifecycleOwner);
    }
}
