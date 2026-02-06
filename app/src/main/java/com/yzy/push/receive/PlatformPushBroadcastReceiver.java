package com.yzy.push.receive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.yzy.push.receive.bean.PushMsgBean;
import com.yzy.push.receive.bean.PushWrapBean;
import com.yzy.push.receive.listener.IPushReceiverEventListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/yzy/push/receive/PlatformPushBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "filterAction", "", "listener", "Lcom/yzy/push/receive/listener/IPushReceiverEventListener;", "(Ljava/lang/String;Lcom/yzy/push/receive/listener/IPushReceiverEventListener;)V", "getFilterAction", "getPushReceiverListener", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "onReceivePayload", "Companion", "yzy_push_rceive.kotlin_module"}, k = 1, mv = {1, 4, 1})
public class PlatformPushBroadcastReceiver extends BroadcastReceiver {

    public static final Companion INSTANCE = new Companion(null);
    private static PlatformPushBroadcastReceiver pushBroadcastReceiver;
    private String filterAction;
    private IPushReceiverEventListener listener;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/yzy/push/receive/PlatformPushBroadcastReceiver$Companion;", "", "()V", "pushBroadcastReceiver", "Lcom/yzy/push/receive/PlatformPushBroadcastReceiver;", "registerPushReceiver", "", "context", "Landroid/content/Context;", "action", "", "listener", "Lcom/yzy/push/receive/listener/IPushReceiverEventListener;", "unregisterPushReceiver", "yzy_push_rceive.kotlin_module"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void registerPushReceiver(Context context, String action, IPushReceiverEventListener listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (PlatformPushBroadcastReceiver.pushBroadcastReceiver == null) {
                PlatformPushBroadcastReceiver.pushBroadcastReceiver = new PlatformPushBroadcastReceiver(action, listener);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(action);
            try {
                context.getApplicationContext().registerReceiver(PlatformPushBroadcastReceiver.pushBroadcastReceiver, intentFilter);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final void unregisterPushReceiver(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (PlatformPushBroadcastReceiver.pushBroadcastReceiver != null) {
                try {
                    context.getApplicationContext().unregisterReceiver(PlatformPushBroadcastReceiver.pushBroadcastReceiver);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public PlatformPushBroadcastReceiver() {
    }

    public PlatformPushBroadcastReceiver(String str, IPushReceiverEventListener iPushReceiverEventListener) {
        Intrinsics.checkNotNullParameter(str, "filterAction");
        Intrinsics.checkNotNullParameter(iPushReceiverEventListener, "listener");
        this.filterAction = str;
        this.listener = iPushReceiverEventListener;
    }

    public String getFilterAction() {
        return null;
    }

    public IPushReceiverEventListener getPushReceiverListener() {
        return null;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        String action = intent.getAction();
        String str = this.filterAction;
        if (str == null || StringsKt.isBlank(str)) {
            this.filterAction = getFilterAction();
        }
        if (this.listener == null) {
            this.listener = getPushReceiverListener();
        }
        String str2 = this.filterAction;
        if ((str2 == null || StringsKt.isBlank(str2)) || !Intrinsics.areEqual(this.filterAction, action) || this.listener == null) {
            onReceivePayload(context, intent);
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString(this.filterAction);
            PushWrapBean pushWrapBean = (PushWrapBean) null;
            Gson gsonCreate = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
            try {
                pushWrapBean = (PushWrapBean) gsonCreate.fromJson(string, PushWrapBean.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (pushWrapBean != null) {
                PushMsgBean pushMsgBean = (PushMsgBean) null;
                try {
                    pushMsgBean = (PushMsgBean) gsonCreate.fromJson(pushWrapBean.getPayload(), PushMsgBean.class);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                IPushReceiverEventListener iPushReceiverEventListener = this.listener;
                if (iPushReceiverEventListener != null) {
                    iPushReceiverEventListener.onReceiverMsg(context, pushWrapBean.getUserId(), pushMsgBean != null ? pushMsgBean.getMsgType() : null, pushMsgBean != null ? pushMsgBean.getSelfMsg() : null);
                }
            }
        }
    }

    public void onReceivePayload(Context context, Intent intent) {
    }
}
