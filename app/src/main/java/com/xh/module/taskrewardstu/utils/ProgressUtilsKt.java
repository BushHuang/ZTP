package com.xh.module.taskrewardstu.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isMainProcess", "", "Landroid/content/Context;", "module_task_reward_stu_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ProgressUtilsKt {
    public static final boolean isMainProcess(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return ProgressUtils.INSTANCE.isMainProcess(context);
    }
}
