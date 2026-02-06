package com.xuehai.launcher.reminder.dialog.utils;

import android.graphics.Color;
import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a;\u0010\u0004\u001a\u00020\u0001*\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0001¢\u0006\u0002\u0010\n\u001a;\u0010\u000b\u001a\u00020\f*\u00020\u00052\u0006\u0010\r\u001a\u00020\f2%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0001¨\u0006\u0012"}, d2 = {"adjustAlpha", "", "alpha", "", "resolveColor", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "res", "attr", "fallback", "Lkotlin/Function0;", "(Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)I", "resolveColors", "", "attrs", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "forAttr", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ColorsKt {
    public static final int adjustAlpha(int i, float f) {
        return Color.argb((int) (255 * f), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final int resolveColor(MaterialDialog materialDialog, Integer num, Integer num2, Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        return MDUtil.INSTANCE.resolveColor(materialDialog.getWindowContext(), num, num2, function0);
    }

    public static int resolveColor$default(MaterialDialog materialDialog, Integer num, Integer num2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        return resolveColor(materialDialog, num, num2, function0);
    }

    public static final int[] resolveColors(MaterialDialog materialDialog, int[] iArr, Function1<? super Integer, Integer> function1) {
        Intrinsics.checkNotNullParameter(materialDialog, "<this>");
        Intrinsics.checkNotNullParameter(iArr, "attrs");
        return MDUtil.INSTANCE.resolveColors(materialDialog.getWindowContext(), iArr, function1);
    }

    public static int[] resolveColors$default(MaterialDialog materialDialog, int[] iArr, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return resolveColors(materialDialog, iArr, function1);
    }
}
