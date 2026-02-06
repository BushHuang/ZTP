package com.xuehai.launcher.component.ext;

import com.xh.xhcore.common.util.DensityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0007"}, d2 = {"dp2px", "", "", "px2dp", "", "px2sp", "sp2px", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class NumberExtKt {
    public static final int dp2px(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return DensityUtil.dp2px(number.floatValue());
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
