package com.xh.module.taskrewardstu.modules.webview;

import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.helper.TaskRewardComHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/webview/TreasureViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "loadUrl", "", "action", "Lkotlin/Function1;", "", "errorCall", "Lkotlin/Function0;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TreasureViewModel extends BaseViewModel {
    public final void loadUrl(Function1<? super String, Unit> action, Function0<Unit> errorCall) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(errorCall, "errorCall");
        TaskRewardComHelper.Treasure.INSTANCE.loadUrl(this, action, errorCall);
    }
}
