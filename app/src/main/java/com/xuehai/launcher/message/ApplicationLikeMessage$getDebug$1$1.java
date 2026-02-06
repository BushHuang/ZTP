package com.xuehai.launcher.message;

import android.view.View;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.message.push.PushUtil;
import com.xuehai.message.oberver.PnObserver;
import com.xuehai.message.oberver.PnServer;
import com.xuehai.message.oberver.PnStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class ApplicationLikeMessage$getDebug$1$1 extends Lambda implements Function1<View, Unit> {
    public static final ApplicationLikeMessage$getDebug$1$1 INSTANCE = new ApplicationLikeMessage$getDebug$1$1();

    ApplicationLikeMessage$getDebug$1$1() {
        super(1);
    }

    private static final void m1059invoke$lambda0(View view, PnStatus pnStatus) {
        Intrinsics.checkNotNullParameter(view, "$view");
        MyLog.d("[Lc]::", "PnStatus onPnStatusChanged: " + pnStatus + "，PnStatus getCurrPnStatus:" + PnServer.getCurrPnStatus(view.getContext()));
    }

    @Override
    public Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    public final void invoke2(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PushUtil.INSTANCE.initialize(true);
        PnServer.startWatching(new PnObserver() {
            @Override
            public final void onPnStatusChanged(PnStatus pnStatus) {
                ApplicationLikeMessage$getDebug$1$1.m1059invoke$lambda0(view, pnStatus);
            }
        });
    }
}
