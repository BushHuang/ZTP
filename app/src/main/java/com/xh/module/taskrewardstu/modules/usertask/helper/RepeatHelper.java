package com.xh.module.taskrewardstu.modules.usertask.helper;

import android.content.Context;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.dialog.RepeatBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/helper/RepeatHelper;", "", "()V", "getRepeatList", "", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/RepeatBean;", "context", "Landroid/content/Context;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RepeatHelper {
    public static final RepeatHelper INSTANCE = new RepeatHelper();

    private RepeatHelper() {
    }

    @JvmStatic
    public static final List<RepeatBean> getRepeatList(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iOrdinal = RepeatMode.TODAY.ordinal();
        String string = context.getString(R.string.taskrewardstu_repeat_today);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…skrewardstu_repeat_today)");
        int iOrdinal2 = RepeatMode.WEEKEND.ordinal();
        String string2 = context.getString(R.string.taskrewardstu_repeat_weekend);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…rewardstu_repeat_weekend)");
        int iOrdinal3 = RepeatMode.WORK_DAY.ordinal();
        String string3 = context.getString(R.string.taskrewardstu_repeat_work_day);
        Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…ewardstu_repeat_work_day)");
        int iOrdinal4 = RepeatMode.EVERY_DAY.ordinal();
        String string4 = context.getString(R.string.taskrewardstu_repeat_every_day);
        Intrinsics.checkNotNullExpressionValue(string4, "context.getString(R.stri…wardstu_repeat_every_day)");
        int iOrdinal5 = RepeatMode.EVERY_WEEK.ordinal();
        String string5 = context.getString(R.string.taskrewardstu_repeat_every_week);
        Intrinsics.checkNotNullExpressionValue(string5, "context.getString(R.stri…ardstu_repeat_every_week)");
        String string6 = context.getString(R.string.taskrewardstu_repeat_every_week_tip);
        Intrinsics.checkNotNullExpressionValue(string6, "context.getString(R.stri…tu_repeat_every_week_tip)");
        int iOrdinal6 = RepeatMode.EVERY_MONTH.ordinal();
        String string7 = context.getString(R.string.taskrewardstu_repeat_every_month);
        Intrinsics.checkNotNullExpressionValue(string7, "context.getString(R.stri…rdstu_repeat_every_month)");
        String string8 = context.getString(R.string.taskrewardstu_repeat_every_month_tip);
        Intrinsics.checkNotNullExpressionValue(string8, "context.getString(R.stri…u_repeat_every_month_tip)");
        return CollectionsKt.mutableListOf(new RepeatBean(iOrdinal, string, "", 0), new RepeatBean(iOrdinal2, string2, "", 1), new RepeatBean(iOrdinal3, string3, "", 2), new RepeatBean(iOrdinal4, string4, "", 3), new RepeatBean(iOrdinal5, string5, string6, 4), new RepeatBean(iOrdinal6, string7, string8, 5));
    }
}
