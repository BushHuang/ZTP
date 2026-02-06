package com.yzy.push.receive.listener;

import android.content.Context;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¨\u0006\n"}, d2 = {"Lcom/yzy/push/receive/listener/IPushReceiverEventListener;", "", "onReceiverMsg", "", "context", "Landroid/content/Context;", "userId", "", "msgType", "pushMsg", "yzy_push_rceive.kotlin_module"}, k = 1, mv = {1, 4, 1})
public interface IPushReceiverEventListener {
    void onReceiverMsg(Context context, String userId, String msgType, String pushMsg);
}
