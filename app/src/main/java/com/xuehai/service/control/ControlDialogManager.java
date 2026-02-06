package com.xuehai.service.control;

import android.app.Activity;
import android.content.Context;
import com.xuehai.service.control.ControlDialog;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/service/control/ControlDialogManager;", "", "()V", "controlDialogWeakReference", "Ljava/lang/ref/WeakReference;", "Lcom/xuehai/service/control/ControlDialog;", "resetDialog", "context", "Landroid/content/Context;", "controlCallBack", "Lcom/xuehai/service/control/ControlDialog$ControlCallBack;", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ControlDialogManager {
    public static final ControlDialogManager INSTANCE = new ControlDialogManager();
    private static WeakReference<ControlDialog> controlDialogWeakReference;

    private ControlDialogManager() {
    }

    public final ControlDialog resetDialog(Context context, ControlDialog.ControlCallBack controlCallBack) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        WeakReference<ControlDialog> weakReference = controlDialogWeakReference;
        ControlDialog controlDialog = weakReference != null ? weakReference.get() : null;
        if (controlDialog != null && controlDialog.isShowing()) {
            Context context2 = controlDialog.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "controlDialog.context");
            if ((context2 instanceof Activity) && !((Activity) context2).isFinishing()) {
                controlDialog.dismiss();
            }
        }
        ControlDialog controlDialog2 = new ControlDialog(context, controlCallBack);
        controlDialogWeakReference = new WeakReference<>(controlDialog2);
        return controlDialog2;
    }
}
