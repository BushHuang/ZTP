package com.xuehai.launcher.message.util;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.ViewPageModel;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.message.MessageDetailActivity;
import com.xuehai.launcher.message.R;
import com.xuehai.launcher.message.SelfNotificationListActivity;
import com.xuehai.launcher.message.notification.NotificationEntity;
import com.xuehai.launcher.message.notification.NotificationUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J\u0006\u0010\"\u001a\u00020 J\b\u0010#\u001a\u00020$H\u0002J\u0006\u0010%\u001a\u00020 J\r\u0010&\u001a\u00020 H\u0000¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u000bJ\u001f\u0010*\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b-J\u0010\u0010+\u001a\u00020 2\u0006\u0010.\u001a\u00020\u000bH\u0002J\u0012\u0010/\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u00100\u001a\u00020 2\u0006\u0010)\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00061"}, d2 = {"Lcom/xuehai/launcher/message/util/MessageManager;", "", "()V", "TAG", "", "_messageRedCount", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "get_messageRedCount$annotations", "_messageShow", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "invalidMessageRunnable", "Ljava/lang/Runnable;", "getInvalidMessageRunnable", "()Ljava/lang/Runnable;", "invalidMessageRunnable$delegate", "Lkotlin/Lazy;", "messageHandler", "Landroid/os/Handler;", "getMessageHandler", "()Landroid/os/Handler;", "messageHandler$delegate", "messageRedCount", "Lkotlinx/coroutines/flow/SharedFlow;", "getMessageRedCount", "()Lkotlinx/coroutines/flow/SharedFlow;", "messageShow", "Landroidx/lifecycle/LiveData;", "getMessageShow", "()Landroidx/lifecycle/LiveData;", "checkInvalidMessage", "", "clear", "clearMessageShow", "getNotificationManager", "Landroid/app/NotificationManager;", "refreshRedPoint", "sendInvalidMessage", "sendInvalidMessage$module_message_studentToBRelease", "setReadStatus", "message", "showMessage", "showNotification", "", "showMessage$module_message_studentToBRelease", "messageEntity", "showTrafficRemain", "tryRemoveNotification", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageManager {
    public static final MessageManager INSTANCE = new MessageManager();
    private static final String TAG = "MessageManager";
    private static final MutableSharedFlow<Integer> _messageRedCount;
    private static final MutableLiveData<MessageEntity> _messageShow;

    private static final Lazy invalidMessageRunnable;

    private static final Lazy messageHandler;
    private static final SharedFlow<Integer> messageRedCount;
    private static final LiveData<MessageEntity> messageShow;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.message.util.MessageManager$clear$1", f = "MessageManager.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                if (MessageManager._messageRedCount.emit(Boxing.boxInt(0), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.message.util.MessageManager$refreshRedPoint$1", f = "MessageManager.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                long noReadCount = ModelFactory.getNotificationModel().getNoReadCount();
                int noReadMessagesCount = ModelFactory.getMessageModel().getNoReadMessagesCount();
                this.label = 1;
                if (MessageManager._messageRedCount.emit(Boxing.boxInt((int) (noReadMessagesCount + noReadCount)), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.message.util.MessageManager$showTrafficRemain$1", f = "MessageManager.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final MessageEntity $message;
        int label;

        AnonymousClass1(MessageEntity messageEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = messageEntity;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$message, continuation);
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
                ViewPageModel viewPageModel = ModelFactory.getViewPageModel();
                String document = this.$message.getDocument();
                Intrinsics.checkNotNull(document);
                this.label = 1;
                if (viewPageModel.showTrafficDialog(document, new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        MyLog.d("MessageManager", "关闭流量消息弹框");
                    }
                }, this) == coroutine_suspended) {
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

    static {
        MutableLiveData<MessageEntity> mutableLiveData = new MutableLiveData<>();
        _messageShow = mutableLiveData;
        messageShow = mutableLiveData;
        MutableSharedFlow<Integer> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        _messageRedCount = mutableSharedFlowMutableSharedFlow$default;
        messageRedCount = mutableSharedFlowMutableSharedFlow$default;
        messageHandler = LazyKt.lazy(new Function0<Handler>() {
            @Override
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        invalidMessageRunnable = LazyKt.lazy(MessageManager$invalidMessageRunnable$2.INSTANCE);
    }

    private MessageManager() {
    }

    private final Runnable getInvalidMessageRunnable() {
        return (Runnable) invalidMessageRunnable.getValue();
    }

    private final Handler getMessageHandler() {
        return (Handler) messageHandler.getValue();
    }

    private final NotificationManager getNotificationManager() {
        Object systemService = BaseApplication.INSTANCE.getInstance().getSystemService("notification");
        if (systemService != null) {
            return (NotificationManager) systemService;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
    }

    @JvmStatic
    private static void get_messageRedCount$annotations() {
    }

    private static final void m1117setReadStatus$lambda0(MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(messageEntity, "$message");
        BuryDetail.readMessage(messageEntity.getRealId(), messageEntity.getTitle());
        MessageModel messageModel = ModelFactory.getMessageModel();
        messageEntity.setReadStatus(1);
        messageModel.saveMessage(messageEntity);
        INSTANCE.tryRemoveNotification(messageEntity);
        INSTANCE.refreshRedPoint();
    }

    private final void showNotification(MessageEntity messageEntity) {
        Intent intent;
        BaseApplication companion = BaseApplication.INSTANCE.getInstance();
        if (messageEntity.getType() == 4) {
            intent = new Intent(companion, (Class<?>) SelfNotificationListActivity.class);
        } else {
            intent = new Intent(companion, (Class<?>) MessageDetailActivity.class);
            intent.putExtra("messageid", messageEntity.getId());
        }
        intent.addFlags(268435456);
        BaseApplication baseApplication = companion;
        PendingIntent activity = PendingIntent.getActivity(baseApplication, 0, intent, 134217728);
        NotificationEntity.Builder builderTitle = new NotificationEntity.Builder().title(messageEntity.getTitle());
        String id = messageEntity.getId();
        NotificationUtil.showNotification(baseApplication, builderTitle.id(id != null ? id.hashCode() : 0).content(messageEntity.getDocument()).smallIcon(R.mipmap.ic_launcher).largeIcon(ApplicationManager.makeLogoBitmap(R.mipmap.ic_launcher)).appName("智通云").autoCancel(true).ongoing(false).time(System.currentTimeMillis()).contentIntent(activity).build()).subscribe(new MyObserver(null, 1, null));
    }

    private final void showTrafficRemain(MessageEntity message) {
        if ((message != null ? message.getDocument() : null) != null) {
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(message, null), 3, null);
        }
    }

    private final void tryRemoveNotification(MessageEntity message) {
        BaseApplication companion = BaseApplication.INSTANCE.getInstance();
        String id = message.getId();
        NotificationUtil.cancel(companion, id != null ? id.hashCode() : 0);
    }

    public final void checkInvalidMessage() {
        getMessageHandler().removeCallbacks(getInvalidMessageRunnable());
        getMessageHandler().post(getInvalidMessageRunnable());
    }

    public final void clear() {
        clearMessageShow();
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void clearMessageShow() {
        LiveDataExtKt.set(_messageShow, null);
    }

    public final SharedFlow<Integer> getMessageRedCount() {
        return messageRedCount;
    }

    public final LiveData<MessageEntity> getMessageShow() {
        return messageShow;
    }

    public final void refreshRedPoint() {
        ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass1(null));
    }

    public final void sendInvalidMessage$module_message_studentToBRelease() {
        MessageEntity beAboutToExpireMessage = ModelFactory.getMessageModel().getBeAboutToExpireMessage(false);
        if (beAboutToExpireMessage == null) {
            return;
        }
        getMessageHandler().removeCallbacks(getInvalidMessageRunnable());
        getMessageHandler().postDelayed(getInvalidMessageRunnable(), beAboutToExpireMessage.getNoticeStopTime() - System.currentTimeMillis());
    }

    public final void setReadStatus(final MessageEntity message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getReadStatus() == 0) {
            ThreadPlugins.runInIoThread(new Runnable() {
                @Override
                public final void run() {
                    MessageManager.m1117setReadStatus$lambda0(message);
                }
            });
        }
    }

    public final void showMessage$module_message_studentToBRelease(MessageEntity message, boolean showNotification) {
        if (message == null) {
            return;
        }
        if (SessionData.isHomeActivityTop() && messageShow.getValue() == null) {
            LiveDataExtKt.set(_messageShow, message);
        } else if (showNotification) {
            showNotification(message);
        }
        String title = message.getTitle();
        if (title != null && StringsKt.contains$default((CharSequence) title, (CharSequence) "流量", false, 2, (Object) null)) {
            showTrafficRemain(message);
        }
    }
}
