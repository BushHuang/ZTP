package com.xuehai.launcher.message.push;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.model.AppUpdateModel;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.NotificationModel;
import com.xuehai.launcher.common.util.WakeLockUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.box.BoxManager;
import com.xuehai.launcher.data.cache.MessageCache;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.message.notification.NotificationUtil;
import com.xuehai.launcher.message.util.MessageManager;
import com.xuehai.message.PushMessageReceiver;
import com.xuehai.message.sdk.entity.MessageStyle;
import com.xuehai.message.sdk.entity.PushMessage;
import com.xuehai.message.sdk.proto.Message;
import com.xuehai.provider.constants.BroadcastAction;
import com.xuehai.provider.core.CPVDProcess;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceStatus;
import com.zaze.utils.JsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002J\"\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/message/push/LauncherPushService;", "Lcom/xuehai/message/PushMessageReceiver;", "()V", "filterPackageNames", "", "", "consume", "", "pushMessage", "Lcom/xuehai/message/sdk/entity/PushMessage;", "dealNotificationMessage", "", "payload", "disposeMessage", "msgType", "onReceiveAuth", "context", "Landroid/content/Context;", "code", "", "clientId", "onReceiveMessageData", "messageList", "receiverModuleMessage", "target", "transMessage", "Companion", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LauncherPushService extends PushMessageReceiver {
    private static String mClientId;
    private final List<String> filterPackageNames;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.message.push.LauncherPushService$disposeMessage$1", f = "LauncherPushService.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final ControlModel $controlModel;
        int label;

        AnonymousClass1(ControlModel controlModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$controlModel = controlModel;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$controlModel, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collect(ControlModel.DefaultImpls.reqStudentControlModes$default(this.$controlModel, false, 1, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public LauncherPushService() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.xh.arespunc");
        this.filterPackageNames = arrayList;
    }

    private final boolean consume(PushMessage pushMessage) {
        return TextUtils.equals(pushMessage.getAppId(), pushMessage.getSubAppId());
    }

    private final void dealNotificationMessage(String payload) {
        MyLog.i("[Lc]::PushMsg", "是通知消息, 需要解析处理！");
        NotificationMessage notificationMessage = (NotificationMessage) JsonUtil.parseJson(payload, NotificationMessage.class);
        if (notificationMessage == null || !notificationMessage.isEffective()) {
            MyLog.w("[Lc]::PushMsg", "异常的通知消息: " + payload);
            return;
        }
        MyLog.i("[Lc]::PushMsg", "通知消息解析成功: " + notificationMessage);
        AppNotification appNotificationTransform = notificationMessage.transform();
        if (this.filterPackageNames.contains(notificationMessage.getPackageName()) && ClientConfig.is2C()) {
            appNotificationTransform.setId(-1L);
        } else {
            NotificationModel notificationModel = ModelFactory.getNotificationModel();
            Intrinsics.checkNotNullExpressionValue(appNotificationTransform, "notification");
            notificationModel.save(appNotificationTransform);
            MessageManager.INSTANCE.refreshRedPoint();
            NotificationUtil.showNotificationByRx(BaseApplication.INSTANCE.getInstance(), appNotificationTransform).subscribe(new MyObserver(null, 1, null));
        }
        if (notificationMessage.needWakeUp()) {
            SpecialApp.wakeUp(BaseApplication.INSTANCE.getInstance(), notificationMessage.getPackageName(), notificationMessage.getWakeUpAction());
        }
        if (notificationMessage.isScreenOn()) {
            PowerManager.WakeLock wakeLockNewScreenWakeLock = WakeLockUtil.newScreenWakeLock(BaseApplication.INSTANCE.getInstance());
            WakeLockUtil.acquire(wakeLockNewScreenWakeLock, 3000L);
            WakeLockUtil.release(wakeLockNewScreenWakeLock);
        }
    }

    private final void disposeMessage(String msgType, String payload) {
        PrepareAppUpgradeNotification prepareAppUpgradeNotification;
        switch (msgType.hashCode()) {
            case -1533761747:
                if (msgType.equals("assist-notify")) {
                    ModelFactory.getAssistModel().sendAssistMessage(payload);
                    break;
                }
                break;
            case -1435711830:
                if (msgType.equals("app-upgrade-prepare") && (prepareAppUpgradeNotification = (PrepareAppUpgradeNotification) JsonUtil.parseJson(payload, PrepareAppUpgradeNotification.class)) != null) {
                    AppUpdateModel appUpdateModel = ModelFactory.getAppUpdateModel();
                    AppUpdateTask appUpdateTaskTransformAppUpdateTask = prepareAppUpgradeNotification.transformAppUpdateTask();
                    Intrinsics.checkNotNullExpressionValue(appUpdateTaskTransformAppUpdateTask, "prepareAppUpgradeNotific….transformAppUpdateTask()");
                    appUpdateModel.preDownloadApp(appUpdateTaskTransformAppUpdateTask);
                    break;
                }
                break;
            case 657941061:
                if (msgType.equals("control-service")) {
                    ControlModel controlModel = ModelFactory.getControlModel();
                    controlModel.startControlMode();
                    if (SessionData.isLogin()) {
                        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(controlModel, null), 3, null);
                        break;
                    }
                }
                break;
            case 1569146480:
                if (msgType.equals("app-upgrade") && SessionData.isLogin()) {
                    BoxManager.checkBox(new ServiceCallback.ServerCheck() {
                        @Override
                        public final void onFinish(ServiceStatus serviceStatus) {
                            LauncherPushService.m1104disposeMessage$lambda3(serviceStatus);
                        }
                    }, false);
                    break;
                }
                break;
            case 1741343552:
                if (msgType.equals("app-syncMessage")) {
                    MyLog.d("[Lc]::PushMsg", "收到资源同步消息: version = " + payload);
                    try {
                        ModelFactory.getResourceUpdateModel().resourceUpdate(Long.parseLong(payload));
                        break;
                    } catch (Exception unused) {
                        MyLog.d("[Lc]::PushMsg", "解析资源更新版本错误,message = " + payload);
                        return;
                    }
                }
                break;
        }
    }

    private static final void m1104disposeMessage$lambda3(ServiceStatus serviceStatus) {
        Intrinsics.checkNotNullParameter(serviceStatus, "it");
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new LauncherPushService$disposeMessage$2$1(null), 3, null);
    }

    private static final void m1106onReceiveMessageData$lambda2(String str, LauncherPushService launcherPushService) {
        Intrinsics.checkNotNullParameter(launcherPushService, "this$0");
        String strValueOf = String.valueOf(SessionData.getUserId());
        List jsonToList = JsonUtil.parseJsonToList(str, Message.Entry.class);
        if (jsonToList != null) {
            Iterator it = jsonToList.iterator();
            while (it.hasNext()) {
                PushMessage pushMessage = (PushMessage) JsonUtil.parseJson(((Message.Entry) it.next()).getContent(), PushMessage.class);
                if (pushMessage != null) {
                    String userId = pushMessage.getUserId();
                    if (Intrinsics.areEqual(userId, strValueOf)) {
                        String subMsgType = pushMessage.getSubMsgType();
                        String payload = pushMessage.getPayload();
                        if (Intrinsics.areEqual("app-notification", subMsgType)) {
                            Intrinsics.checkNotNullExpressionValue(payload, "payload");
                            launcherPushService.dealNotificationMessage(payload);
                        }
                        if (launcherPushService.consume(pushMessage)) {
                            MyLog.i("[Lc]::PushMsg", "是平台内部消息, 开始处理消息！>>> " + subMsgType);
                            Intrinsics.checkNotNullExpressionValue(subMsgType, "msgType");
                            Intrinsics.checkNotNullExpressionValue(payload, "payload");
                            launcherPushService.disposeMessage(subMsgType, payload);
                        } else {
                            launcherPushService.transMessage(pushMessage);
                        }
                    } else {
                        MyLog.w("[Lc]::PushMsg", "过滤不匹配消息remote> (" + userId + "); local> (" + strValueOf + ')');
                    }
                }
            }
        }
    }

    private final void receiverModuleMessage(Context context, String target, String pushMessage) {
        String strMessageTrans = BroadcastAction.messageTrans(target);
        Intent intent = new Intent(strMessageTrans);
        intent.setPackage(context.getPackageName());
        intent.putExtra(strMessageTrans, pushMessage);
        CPVDProcess.sendBroadcast(context, intent);
    }

    private final void transMessage(PushMessage pushMessage) {
        String subAppId = pushMessage.getSubAppId();
        MyLog.i("[Lc]::PushMsg", "转发消息:" + subAppId);
        String strObjToJson = JsonUtil.objToJson(pushMessage);
        BaseApplication companion = BaseApplication.INSTANCE.getInstance();
        Intrinsics.checkNotNullExpressionValue(subAppId, "subAppId");
        boolean zIsCalculate = MessageStyle.isCalculate(pushMessage.getStyle());
        Intrinsics.checkNotNullExpressionValue(strObjToJson, "message");
        MessageCache.updateMessage(companion, subAppId, zIsCalculate, strObjToJson);
        if (ClientConfig.is2C() && Intrinsics.areEqual(subAppId, "com.xh.taskrewardstu")) {
            receiverModuleMessage(BaseApplication.INSTANCE.getInstance(), subAppId, strObjToJson);
        }
    }

    @Override
    public void onReceiveAuth(Context context, int code, String clientId) {
        Intrinsics.checkNotNullParameter(context, "context");
        MyLog.i("[Lc]::PushMsg", "获取到clientId: " + clientId + "; code: " + code);
        MessageModel messageModel = ModelFactory.getMessageModel();
        if (mClientId == null) {
            mClientId = messageModel.getClientId();
        }
        MyLog.d("[Lc]::PushMsg", "local clientId: " + mClientId);
        String str = clientId;
        if ((str == null || str.length() == 0) || TextUtils.equals(mClientId, str)) {
            return;
        }
        mClientId = clientId;
        messageModel.saveClientId(clientId);
        messageModel.registerClient(clientId);
    }

    @Override
    public void onReceiveMessageData(Context context, final String messageList) {
        Intrinsics.checkNotNullParameter(context, "context");
        MyLog.d("[Lc]::PushMsg", "messageList: " + messageList);
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                LauncherPushService.m1106onReceiveMessageData$lambda2(messageList, this);
            }
        });
    }
}
