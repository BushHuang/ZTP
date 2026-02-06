package com.xuehai.launcher.common.widget.dialog;

import android.content.Context;
import android.view.View;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004JD\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J:\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010JB\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/widget/dialog/DialogFactory;", "", "()V", "createStorageFullDialog", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "showActiveAlertDialog", "", "context", "Landroid/content/Context;", "message", "", "positiveText", "negativeText", "cancelable", "", "onConfirm", "Lkotlin/Function0;", "showAlertDialog", "title", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DialogFactory {
    public static final DialogFactory INSTANCE = new DialogFactory();

    private DialogFactory() {
    }

    public static void showActiveAlertDialog$default(DialogFactory dialogFactory, Context context, String str, String str2, String str3, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "激活当前设备";
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str3 = "再想想";
        }
        String str5 = str3;
        boolean z2 = (i & 16) != 0 ? false : z;
        if ((i & 32) != 0) {
            function0 = new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                }
            };
        }
        dialogFactory.showActiveAlertDialog(context, str, str4, str5, z2, function0);
    }

    public static void showAlertDialog$default(DialogFactory dialogFactory, Context context, String str, String str2, String str3, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "我知道了";
        }
        String str4 = str3;
        boolean z2 = (i & 16) != 0 ? false : z;
        if ((i & 32) != 0) {
            function0 = new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                }
            };
        }
        dialogFactory.showAlertDialog(context, str, str2, str4, z2, function0);
    }

    public static void showAlertDialog$default(DialogFactory dialogFactory, Context context, String str, String str2, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "我知道了";
        }
        String str3 = str2;
        boolean z2 = (i & 8) != 0 ? false : z;
        if ((i & 16) != 0) {
            function0 = new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                }
            };
        }
        dialogFactory.showAlertDialog(context, str, str3, z2, function0);
    }

    public final DialogProvider.Builder createStorageFullDialog() {
        return DialogProvider.Builder.negative$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder().title("存储空间不足"), BaseApplication.INSTANCE.getInstance().getString(R.string.sdcard_is_full_warn), 0, 2, null), "立即清理", null, 2, null), "忽略", null, 2, null);
    }

    public final void showActiveAlertDialog(Context context, String message, String positiveText, String negativeText, boolean cancelable, final Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        try {
            DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), message, 0, 2, null).positive(positiveText, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    onConfirm.invoke();
                }
            }), negativeText, null, 2, null).cancelable(cancelable), context, null, 2, null).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void showAlertDialog(Context context, String message, String title, String positiveText, boolean cancelable, final Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        try {
            DialogProvider.Builder.buildCustomDialog$default(new DialogProvider.Builder().message(message, 3).title(title).positive(positiveText, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    onConfirm.invoke();
                }
            }).cancelable(cancelable), context, null, 2, null).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void showAlertDialog(Context context, String message, String positiveText, boolean cancelable, final Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        try {
            DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), message, 0, 2, null).positive(positiveText, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    onConfirm.invoke();
                }
            }).cancelable(cancelable), context, null, 2, null).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
