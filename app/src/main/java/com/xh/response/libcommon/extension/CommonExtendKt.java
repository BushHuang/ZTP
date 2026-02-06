package com.xh.response.libcommon.extension;

import com.xh.xhcore.common.util.DensityUtil;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\u001aC\u0010\b\u001a\u00020\t\"\u0006\b\u0000\u0010\n\u0018\u0001*\u0004\u0018\u0001H\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\t0\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0007\u001a\n\u0010\u0012\u001a\u00020\u0011*\u00020\u0007\u001a\n\u0010\u0013\u001a\u00020\u0006*\u00020\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"getVmClazz", "VM", "obj", "", "(Ljava/lang/Object;)Ljava/lang/Object;", "dp2px", "", "", "notNull", "", "T", "notNullAction", "Lkotlin/Function1;", "nullAction", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "px2dp", "", "px2sp", "sp2px", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class CommonExtendKt {
    public static final int dp2px(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return DensityUtil.dp2px(number.floatValue());
    }

    public static final <VM> VM getVmClazz(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return (VM) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
    }

    public static final <T> void notNull(T t, Function1<? super T, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function1, "notNullAction");
        Intrinsics.checkNotNullParameter(function0, "nullAction");
        if (t != null) {
            function1.invoke(t);
        } else {
            function0.invoke();
        }
    }

    public static void notNull$default(Object obj, Function1 function1, Function0 function0, int i, Object obj2) {
        if ((i & 2) != 0) {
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
        Intrinsics.checkNotNullParameter(function1, "notNullAction");
        Intrinsics.checkNotNullParameter(function0, "nullAction");
        if (obj != null) {
            function1.invoke(obj);
        } else {
            function0.invoke();
        }
    }

    public static final float px2dp(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return DensityUtil.px2dp(number.floatValue());
    }

    public static final float px2sp(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return DensityUtil.px2sp(number.floatValue());
    }

    public static final int sp2px(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return DensityUtil.sp2px(number.floatValue());
    }
}
