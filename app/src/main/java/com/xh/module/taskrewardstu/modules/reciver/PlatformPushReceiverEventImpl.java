package com.xh.module.taskrewardstu.modules.reciver;

import android.content.Context;
import com.yzy.push.receive.listener.IPushReceiverEventListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/reciver/PlatformPushReceiverEventImpl;", "Lcom/yzy/push/receive/listener/IPushReceiverEventListener;", "()V", "onReceiverMsg", "", "context", "Landroid/content/Context;", "userId", "", "msgType", "pushMsg", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PlatformPushReceiverEventImpl implements IPushReceiverEventListener {
    public static final String PUSH_ACTION = "com.xh.push.message.trans.com.xh.taskrewardstu";

    @Override
    public void onReceiverMsg(Context context, String userId, String msgType, String pushMsg) {
        Intrinsics.checkNotNullParameter(context, "context");
        PushUtil.onPushData(context, msgType, pushMsg);
    }
}
