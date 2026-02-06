package com.xuehai.message.sdk.task;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xuehai.message.sdk.PushCore;
import com.xuehai.message.sdk.proto.PullProto;
import com.xuehai.message.utils.PnLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/message/sdk/task/MyTaskHandler;", "Landroid/os/Handler;", "looper", "Landroid/os/Looper;", "(Landroid/os/Looper;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class MyTaskHandler extends Handler {
    public MyTaskHandler(Looper looper) {
        super(looper);
        Intrinsics.checkParameterIsNotNull(looper, "looper");
    }

    @Override
    public void handleMessage(Message msg) {
        super.handleMessage(msg);
        Integer numValueOf = msg != null ? Integer.valueOf(msg.what) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            PushCore.INSTANCE.initialize();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            PushCore.INSTANCE.closeSocket();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            PushCore.INSTANCE.connect();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            PnLog.i("PnMessage[]", "拉取离线消息");
            PushCore.INSTANCE.send(new PullProto());
        } else if (numValueOf != null && numValueOf.intValue() == 4) {
            PnLog.i("PnMessage[]", "检测到连接超时，标记为断开，立即执行重连");
            PushCore.INSTANCE.reconnect(0L, true);
        }
    }
}
