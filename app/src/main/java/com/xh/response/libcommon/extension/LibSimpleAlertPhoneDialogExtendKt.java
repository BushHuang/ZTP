package com.xh.response.libcommon.extension;

import androidx.fragment.app.FragmentManager;
import com.xh.response.libcommon.dialog.PhoneSimpleAlertDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"showLibSimplePhoneAlert", "", "Landroidx/fragment/app/FragmentManager;", "builder", "Lkotlin/Function1;", "Lcom/xh/response/libcommon/extension/SimpleAlertBuilder;", "Lkotlin/ExtensionFunctionType;", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class LibSimpleAlertPhoneDialogExtendKt {
    public static final void showLibSimplePhoneAlert(FragmentManager fragmentManager, Function1<? super SimpleAlertBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.checkNotNullParameter(function1, "builder");
        PhoneSimpleAlertDialog.SimpleAlertProperty simpleAlertProperty = new PhoneSimpleAlertDialog.SimpleAlertProperty(null, null, null, null, null, null, null, null, false, false, null, null, 4095, null);
        function1.invoke(new SimpleAlertBuilder(simpleAlertProperty));
        PhoneSimpleAlertDialog.INSTANCE.create(simpleAlertProperty).show(fragmentManager);
    }
}
