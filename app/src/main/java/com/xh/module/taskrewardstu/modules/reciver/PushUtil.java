package com.xh.module.taskrewardstu.modules.reciver;

import android.content.Context;
import android.os.Process;
import com.xh.module.taskrewardstu.event.DailyRecommendDisableEvents;
import com.xh.module.taskrewardstu.event.DailyRecommendRefreshEvents;
import com.xh.module.taskrewardstu.event.NotifyMsgEvent;
import com.xh.module.taskrewardstu.event.PrizeExchangeChangeRefreshEvent;
import com.xh.module.taskrewardstu.event.PrizeRefreshEvent;
import com.xh.module.taskrewardstu.event.RefreshTaskListEvent;
import com.xh.module.taskrewardstu.event.StarNumEvent;
import com.xh.module.taskrewardstu.modules.plan.helper.StudyPlanDownHelper;
import com.xh.response.libcommon.flowbus.FlowBusExtKt;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.provider.utils.JsonUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/reciver/PushUtil;", "", "()V", "TAG", "", "onPushData", "", "context", "Landroid/content/Context;", "msgType", "pushMsg", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PushUtil {
    public static final PushUtil INSTANCE = new PushUtil();
    private static final String TAG = "PushUtil";

    private PushUtil() {
    }

    @JvmStatic
    public static final void onPushData(Context context, String msgType, String pushMsg) {
        DailyRecommendDisableEvents dailyRecommendDisableEvents;
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtils.Companion.i$default(LogUtils.INSTANCE, "PushUtil", "收到推送消息（" + ((Object) Thread.currentThread().getName()) + " - " + Process.myPid() + "）：msgType = " + ((Object) msgType) + " ，pushMsg = " + ((Object) pushMsg) + ' ', null, 4, null);
        if (msgType != null) {
            switch (msgType.hashCode()) {
                case 49:
                    if (msgType.equals("1")) {
                        EventBus.getDefault().post(new NotifyMsgEvent());
                        break;
                    }
                    break;
                case 50:
                    if (msgType.equals("2")) {
                        StarBean starBean = (StarBean) JsonUtil.parseJson(pushMsg, StarBean.class);
                        EventBus.getDefault().post(new StarNumEvent(starBean == null ? 0 : starBean.getStar()));
                        break;
                    }
                    break;
                case 51:
                    if (msgType.equals("3")) {
                        FlowBusExtKt.postEvent$default(new PrizeRefreshEvent(null, 1, null), null, 2, null);
                        break;
                    }
                    break;
                case 52:
                    if (msgType.equals("4")) {
                        FlowBusExtKt.postEvent$default(new PrizeExchangeChangeRefreshEvent(null, 1, null), null, 2, null);
                        break;
                    }
                    break;
                case 53:
                    if (msgType.equals("5")) {
                        PushRefreshBean pushRefreshBean = (PushRefreshBean) JsonUtil.parseJson(pushMsg, PushRefreshBean.class);
                        FlowBusExtKt.postEvent$default(new RefreshTaskListEvent(pushRefreshBean == null ? null : pushRefreshBean.getRefreshStartTime(), pushRefreshBean == null ? null : pushRefreshBean.getRefreshEndTime()), null, 2, null);
                        break;
                    }
                    break;
                case 54:
                    if (msgType.equals("6")) {
                        FlowBusExtKt.postEvent$default(new DailyRecommendRefreshEvents(pushMsg), null, 2, null);
                        break;
                    }
                    break;
                case 55:
                    if (msgType.equals("7") && (dailyRecommendDisableEvents = (DailyRecommendDisableEvents) JsonUtil.parseJson(pushMsg, DailyRecommendDisableEvents.class)) != null) {
                        dailyRecommendDisableEvents.setPushMsg(pushMsg);
                        FlowBusExtKt.postEvent$default(dailyRecommendDisableEvents, null, 2, null);
                        break;
                    }
                    break;
                case 56:
                    if (msgType.equals("8")) {
                        StudyPlanDownHelper.INSTANCE.handlePush(pushMsg);
                        break;
                    }
                    break;
            }
        }
    }
}
