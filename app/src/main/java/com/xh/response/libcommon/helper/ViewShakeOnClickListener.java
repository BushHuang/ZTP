package com.xh.response.libcommon.helper;

import android.view.View;
import com.xh.response.libcommon.extension.ToastExtendKt;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H&R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/xh/response/libcommon/helper/ViewShakeOnClickListener;", "Landroid/view/View$OnClickListener;", "initialTime", "", "unit", "Ljava/util/concurrent/TimeUnit;", "showShakeMsg", "", "(JLjava/util/concurrent/TimeUnit;Z)V", "getShowShakeMsg", "()Z", "timeIntervalHelper", "Lcom/xh/response/libcommon/helper/TimeIntervalHelper;", "getTimeIntervalHelper", "()Lcom/xh/response/libcommon/helper/TimeIntervalHelper;", "timeIntervalHelper$delegate", "Lkotlin/Lazy;", "onClick", "", "p0", "Landroid/view/View;", "onShakeClick", "view", "viewId", "", "onViewClick", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ViewShakeOnClickListener implements View.OnClickListener {
    private final boolean showShakeMsg;

    private final Lazy timeIntervalHelper;

    public ViewShakeOnClickListener() {
        this(0L, null, false, 7, null);
    }

    public ViewShakeOnClickListener(final long j, final TimeUnit timeUnit, boolean z) {
        Intrinsics.checkNotNullParameter(timeUnit, "unit");
        this.showShakeMsg = z;
        this.timeIntervalHelper = LazyKt.lazy(new Function0<TimeIntervalHelper>() {
            {
                super(0);
            }

            @Override
            public final TimeIntervalHelper invoke() {
                return new TimeIntervalHelper(j, timeUnit);
            }
        });
    }

    public ViewShakeOnClickListener(long j, TimeUnit timeUnit, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 800L : j, (i & 2) != 0 ? TimeUnit.MILLISECONDS : timeUnit, (i & 4) != 0 ? true : z);
    }

    private final TimeIntervalHelper getTimeIntervalHelper() {
        return (TimeIntervalHelper) this.timeIntervalHelper.getValue();
    }

    public final boolean getShowShakeMsg() {
        return this.showShakeMsg;
    }

    @Override
    public void onClick(View p0) {
        if (p0 == null) {
            return;
        }
        if (getTimeIntervalHelper().canDo()) {
            onViewClick(p0, p0.getId());
        } else {
            onShakeClick(p0, p0.getId());
        }
    }

    public void onShakeClick(View view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.showShakeMsg) {
            ToastExtendKt.toast$default("请勿频繁点击", false, 1, (Object) null);
        }
    }

    public abstract void onViewClick(View view, int viewId);
}
