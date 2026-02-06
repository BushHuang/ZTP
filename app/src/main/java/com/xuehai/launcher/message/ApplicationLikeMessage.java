package com.xuehai.launcher.message;

import android.content.Context;
import android.view.View;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.message.notification.AppNotificationReceiver;
import com.xuehai.launcher.message.notification.BannerNotificationReceiver;
import com.xuehai.launcher.message.notification.NotificationStateChangeReceiver;
import com.xuehai.launcher.message.notification.NotificationUtil;
import com.xuehai.launcher.message.push.LauncherPushService;
import com.xuehai.launcher.message.push.PushUtil;
import com.xuehai.launcher.message.receiver.NotificationMessageReadReceiver;
import com.xuehai.launcher.message.util.MessageDialogUtils;
import com.xuehai.launcher.router.ApplicationLike;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.message.PushMessageReceiver;
import com.xuehai.message.utils.PnLog;
import com.xuehai.provider.core.db.CPVDMessageData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\u000b\u0018\u00010\nH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/message/ApplicationLikeMessage;", "Lcom/xuehai/launcher/router/ApplicationLike;", "()V", "notifyId", "", "getNotifyId", "()J", "setNotifyId", "(J)V", "getDebug", "", "Lkotlin/Pair;", "", "Lkotlin/Function1;", "Landroid/view/View;", "", "onCreateOnMainProcess", "whenOnTop", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationLikeMessage extends ApplicationLike {
    private long notifyId = (long) (Math.random() * 10000000);

    private static final void m1058onCreateOnMainProcess$lambda0() {
        ModelFactory.getMessageModel().initializePushMessage(false);
    }

    @Override
    public List<Pair<String, Function1<View, Unit>>> getDebug() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("初始化消息推送", ApplicationLikeMessage$getDebug$1$1.INSTANCE));
        arrayList.add(new Pair("关闭推送", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                PushUtil.INSTANCE.release();
            }
        }));
        arrayList.add(new Pair("发送推送", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                PushUtil.INSTANCE.sendMessageRequest("test message");
            }
        }));
        arrayList.add(new Pair("添加通知栏消息", new ApplicationLikeMessage$getDebug$1$4(this)));
        arrayList.add(new Pair("显示未读消息", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                NotificationUtil.showNoReadNotification(view.getContext()).subscribe(new MyObserver(null, 1, null));
            }
        }));
        arrayList.add(new Pair("所有消息通知置为未读", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                MessageModel messageModel = ModelFactory.getMessageModel();
                List<MessageEntity> allMessages = messageModel.getAllMessages();
                Iterator<T> it = allMessages.iterator();
                while (it.hasNext()) {
                    ((MessageEntity) it.next()).setReadStatus(0);
                }
                messageModel.batchSaveMessages(allMessages);
            }
        }));
        arrayList.add(new Pair("新增消息通知", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                MessageEntity messageEntity = new MessageEntity();
                messageEntity.setId("文本消息");
                messageEntity.setTitle("标题 测试文本标题");
                messageEntity.setDocument("测试文本标题 测试文本标题测试文本标题测试文本标题测试文本标题");
                messageEntity.setImage("image");
                messageEntity.setNoticeStopTime(System.currentTimeMillis() + 100000);
                messageEntity.setType(4);
                messageEntity.setStatus(0);
                ModelFactory.getMessageModel().batchSaveMessages(CollectionsKt.listOf(messageEntity));
            }
        }));
        arrayList.add(new Pair("显示弹窗消息通知", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                MessageEntity messageEntityQueryMessage = ModelFactory.getMessageModel().queryMessage("弹窗消息通知");
                if (messageEntityQueryMessage != null) {
                    MessageDialogUtils messageDialogUtils = MessageDialogUtils.INSTANCE;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "view.context");
                    messageDialogUtils.showMessageDialog(context, messageEntityQueryMessage);
                }
            }
        }));
        arrayList.add(new Pair("显示图片消息通知", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                MessageEntity messageEntityQueryMessage = ModelFactory.getMessageModel().queryMessage("图片消息通知");
                if (messageEntityQueryMessage != null) {
                    MessageDialogUtils messageDialogUtils = MessageDialogUtils.INSTANCE;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "view.context");
                    messageDialogUtils.showMessageDialog(context, messageEntityQueryMessage);
                }
            }
        }));
        arrayList.add(new Pair("显示详情消息", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                MessageEntity messageEntityQueryMessage = ModelFactory.getMessageModel().queryMessage("详情消息");
                if (messageEntityQueryMessage != null) {
                    MessageDialogUtils messageDialogUtils = MessageDialogUtils.INSTANCE;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "view.context");
                    messageDialogUtils.showMessageDialog(context, messageEntityQueryMessage);
                }
            }
        }));
        arrayList.add(new Pair("跳转通知中心", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Postcard.navigate$default(ZRouter.build("/message"), view.getContext(), 0, null, 6, null);
            }
        }));
        arrayList.add(new Pair("模拟启动响应消除通知栏显示", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                CPVDMessageData.readNotificationMessage(this.this$0.getContext(), "com.xh.arespunc");
            }
        }));
        return arrayList;
    }

    public final long getNotifyId() {
        return this.notifyId;
    }

    @Override
    public void onCreateOnMainProcess() {
        MyLog.i("[Lc]::Debug", "初始化 Message 模块");
        LogUtils.Companion companion = LogUtils.INSTANCE;
        String name = PnLog.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "PnLog::class.java.name");
        companion.registerLogClass(name);
        NotificationStateChangeReceiver.INSTANCE.registerReceiver(getContext());
        BannerNotificationReceiver.INSTANCE.registerReceiver(getContext());
        AppNotificationReceiver.INSTANCE.registerReceiver(getContext());
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(new LauncherPushService(), PushMessageReceiver.INSTANCE.createIntentFilter());
        NotificationMessageReadReceiver.INSTANCE.registerReceiver(getContext());
        if (!SessionData.isLogin()) {
            MyLog.w("[Lc]::PushMsg", "ApplicationLikeMessage: 未登录，不连接消息推送！！");
        } else {
            MyLog.d("[Lc]::PushMsg", "ApplicationLikeMessage: 已登录，连接消息推送");
            ThreadPlugins.runInWorkThread(new Runnable() {
                @Override
                public final void run() {
                    ApplicationLikeMessage.m1058onCreateOnMainProcess$lambda0();
                }
            }, 3000L);
        }
    }

    public final void setNotifyId(long j) {
        this.notifyId = j;
    }

    @Override
    public void whenOnTop() {
        super.whenOnTop();
        if (SessionData.isLogin() && BaseApplication.INSTANCE.getInstance().isMainProcess()) {
            MyLog.d("[Lc]::PushMsg", "切前台，初始化消息推送");
            ModelFactory.getMessageModel().initializePushMessage(false);
        }
    }
}
