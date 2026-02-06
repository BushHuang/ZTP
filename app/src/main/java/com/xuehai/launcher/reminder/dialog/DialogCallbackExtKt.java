package com.xuehai.launcher.reminder.dialog;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a*\u0010\u0000\u001a\u00020\u0001*\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u00050\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u001a\"\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005\u001a\"\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005\u001a\"\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005\u001a\"\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005¨\u0006\f"}, d2 = {"invokeAll", "", "", "Lkotlin/Function1;", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "Lcom/xuehai/launcher/reminder/dialog/DialogCallback;", "dialog", "onCancel", "callback", "onDismiss", "onPreShow", "onShow", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class DialogCallbackExtKt {
    public static final void invokeAll(List<Function1<MaterialDialog, Unit>> list, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(materialDialog, "dialog");
        Iterator<Function1<MaterialDialog, Unit>> it = list.iterator();
        while (it.hasNext()) {
            it.next().invoke(materialDialog);
        }
    }

    public static final MaterialDialog onCancel(final MaterialDialog materialDialog, Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        Intrinsics.checkNotNullParameter(function1, "callback");
        materialDialog.getCancelListeners$component_studentToBRelease().add(function1);
        materialDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public final void onCancel(DialogInterface dialogInterface) {
                DialogCallbackExtKt.m1162onCancel$lambda2(materialDialog, dialogInterface);
            }
        });
        return materialDialog;
    }

    private static final void m1162onCancel$lambda2(MaterialDialog materialDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(materialDialog, "$this_onCancel");
        invokeAll(materialDialog.getCancelListeners$component_studentToBRelease(), materialDialog);
    }

    public static final MaterialDialog onDismiss(final MaterialDialog materialDialog, Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        Intrinsics.checkNotNullParameter(function1, "callback");
        materialDialog.getDismissListeners$component_studentToBRelease().add(function1);
        materialDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                DialogCallbackExtKt.m1163onDismiss$lambda1(materialDialog, dialogInterface);
            }
        });
        return materialDialog;
    }

    private static final void m1163onDismiss$lambda1(MaterialDialog materialDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(materialDialog, "$this_onDismiss");
        invokeAll(materialDialog.getDismissListeners$component_studentToBRelease(), materialDialog);
    }

    public static final MaterialDialog onPreShow(MaterialDialog materialDialog, Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        Intrinsics.checkNotNullParameter(function1, "callback");
        materialDialog.getPreShowListeners$component_studentToBRelease().add(function1);
        return materialDialog;
    }

    public static final MaterialDialog onShow(final MaterialDialog materialDialog, Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        Intrinsics.checkNotNullParameter(function1, "callback");
        materialDialog.getShowListeners$component_studentToBRelease().add(function1);
        if (materialDialog.isShowing()) {
            invokeAll(materialDialog.getShowListeners$component_studentToBRelease(), materialDialog);
        }
        materialDialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public final void onShow(DialogInterface dialogInterface) {
                DialogCallbackExtKt.m1164onShow$lambda0(materialDialog, dialogInterface);
            }
        });
        return materialDialog;
    }

    private static final void m1164onShow$lambda0(MaterialDialog materialDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(materialDialog, "$this_onShow");
        invokeAll(materialDialog.getShowListeners$component_studentToBRelease(), materialDialog);
    }
}
