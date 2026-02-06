package com.xh.response.libcommon.extension;

import android.widget.TextView;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.dialog.PhoneSimpleAlertDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J7\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\u0010\rJ7\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\u0010\rJ(\u0010\u0011\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0006J*\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xh/response/libcommon/extension/SimpleAlertBuilder;", "", "alertProperty", "Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;", "(Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;)V", "cancel", "", "", "cancelColorId", "", "cancelCall", "Lkotlin/Function1;", "Lcom/xh/response/libcommon/base/BaseDialog;", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "confirm", "confirmColorId", "confirmCall", "content", "contentTextViewBlock", "Landroid/widget/TextView;", "disCancelable", "title", "titleTextViewBlock", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SimpleAlertBuilder {
    private final PhoneSimpleAlertDialog.SimpleAlertProperty alertProperty;

    public SimpleAlertBuilder(PhoneSimpleAlertDialog.SimpleAlertProperty simpleAlertProperty) {
        Intrinsics.checkNotNullParameter(simpleAlertProperty, "alertProperty");
        this.alertProperty = simpleAlertProperty;
    }

    public static void cancel$default(SimpleAlertBuilder simpleAlertBuilder, String str, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "取消";
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            function1 = new Function1<BaseDialog, Unit>() {
                @Override
                public Unit invoke(BaseDialog baseDialog) {
                    invoke2(baseDialog);
                    return Unit.INSTANCE;
                }

                public final void invoke2(BaseDialog baseDialog) {
                    Intrinsics.checkNotNullParameter(baseDialog, "it");
                    baseDialog.dismissDialog();
                }
            };
        }
        simpleAlertBuilder.cancel(str, num, function1);
    }

    public static void confirm$default(SimpleAlertBuilder simpleAlertBuilder, String str, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "确定";
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            function1 = new Function1<BaseDialog, Unit>() {
                @Override
                public Unit invoke(BaseDialog baseDialog) {
                    invoke2(baseDialog);
                    return Unit.INSTANCE;
                }

                public final void invoke2(BaseDialog baseDialog) {
                    Intrinsics.checkNotNullParameter(baseDialog, "it");
                    baseDialog.dismissDialog();
                }
            };
        }
        simpleAlertBuilder.confirm(str, num, function1);
    }

    public static void content$default(SimpleAlertBuilder simpleAlertBuilder, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        simpleAlertBuilder.content(str, function1);
    }

    public static void title$default(SimpleAlertBuilder simpleAlertBuilder, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "提示";
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        simpleAlertBuilder.title(str, function1);
    }

    public final void cancel(String cancel, Integer cancelColorId, Function1<? super BaseDialog, Unit> cancelCall) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(cancelCall, "cancelCall");
        this.alertProperty.setCancel(cancel);
        this.alertProperty.setCancelColorId(cancelColorId);
        this.alertProperty.setCancelCall(cancelCall);
    }

    public final void confirm(String confirm, Integer confirmColorId, Function1<? super BaseDialog, Unit> confirmCall) {
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(confirmCall, "confirmCall");
        this.alertProperty.setConfirm(confirm);
        this.alertProperty.setConfirmColorId(confirmColorId);
        this.alertProperty.setConfirmCall(confirmCall);
    }

    public final void content(String content, Function1<? super TextView, Unit> contentTextViewBlock) {
        this.alertProperty.setContent(content);
        this.alertProperty.setContentTextViewBlock(contentTextViewBlock);
    }

    public final void disCancelable() {
        this.alertProperty.setCancelable(false);
        this.alertProperty.setCanceledOnTouchOutside(false);
    }

    public final void title(String title, Function1<? super TextView, Unit> titleTextViewBlock) {
        this.alertProperty.setTitle(title);
        this.alertProperty.setTitleTextViewBlock(titleTextViewBlock);
    }
}
