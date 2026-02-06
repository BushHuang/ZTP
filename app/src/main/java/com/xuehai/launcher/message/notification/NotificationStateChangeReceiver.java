package com.xuehai.launcher.message.notification;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.xuehai.launcher.common.config.LaunchActivityPolicy;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.NotificationModel;
import com.xuehai.launcher.common.model.ViewPageModel;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.message.R;
import com.zaze.utils.JsonUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/message/notification/NotificationStateChangeReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationStateChangeReceiver extends BroadcastReceiver {
    private static final String ACTION_CANCEL = "edm.intent.action.notification_cancel";
    private static final String ACTION_CLICK = "edm.intent.action.notification_click";

    public static final Companion INSTANCE = new Companion(null);
    private static final String ID = "id";

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/message/notification/NotificationStateChangeReceiver$Companion;", "", "()V", "ACTION_CANCEL", "", "ACTION_CLICK", "ID", "createClickIntent", "Landroid/content/Intent;", "id", "", "createContentIntent", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "createDeleteIntent", "registerReceiver", "", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createClickIntent(long id) {
            Intent intentPutExtra = new Intent("edm.intent.action.notification_click").putExtra("id", id);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(ACTION_CLICK).put…     ID, id\n            )");
            return intentPutExtra;
        }

        public final PendingIntent createContentIntent(Context context, long id) {
            Intrinsics.checkNotNullParameter(context, "context");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) id, createClickIntent(id), 134217728);
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(\n          …ATE_CURRENT\n            )");
            return broadcast;
        }

        public final PendingIntent createDeleteIntent(Context context, long id) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("edm.intent.action.notification_cancel");
            intent.putExtra("id", id);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) id, intent, 134217728);
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(\n          …ATE_CURRENT\n            )");
            return broadcast;
        }

        public final void registerReceiver(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NotificationStateChangeReceiver notificationStateChangeReceiver = new NotificationStateChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("edm.intent.action.notification_cancel");
            intentFilter.addAction("edm.intent.action.notification_click");
            Unit unit = Unit.INSTANCE;
            context.registerReceiver(notificationStateChangeReceiver, intentFilter);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.message.notification.NotificationStateChangeReceiver$onReceive$1", f = "NotificationStateChangeReceiver.kt", i = {0}, l = {94, 96}, m = "invokeSuspend", n = {"appName"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Context $context;
        final AppNotification $notification;
        Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.message.notification.NotificationStateChangeReceiver$onReceive$1$1", f = "NotificationStateChangeReceiver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01451 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;

            C01451(Continuation<? super C01451> continuation) {
                super(3, continuation);
            }

            @Override
            public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C01451 c01451 = new C01451(continuation);
                c01451.L$0 = th;
                return c01451.invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CustomToast.showToast(((Throwable) this.L$0).getMessage());
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(AppNotification appNotification, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$notification = appNotification;
            this.$context = context;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$notification, this.$context, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            final String appNameHasDefault;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                appNameHasDefault = ApplicationManager.getAppNameHasDefault(this.$notification.getPackageName(), this.$notification.getPackageName());
                ViewPageModel viewPageModel = ModelFactory.getViewPageModel();
                String packageName = this.$notification.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "notification.packageName");
                Intrinsics.checkNotNullExpressionValue(appNameHasDefault, "appName");
                this.L$0 = appNameHasDefault;
                this.label = 1;
                obj = viewPageModel.checkAppLaunch(packageName, appNameHasDefault, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                appNameHasDefault = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Flow flowM2971catch = FlowKt.m2971catch((Flow) obj, new C01451(null));
            final Context context = this.$context;
            final AppNotification appNotification = this.$notification;
            this.L$0 = null;
            this.label = 2;
            if (flowM2971catch.collect(new FlowCollector() {
                @Override
                public Object emit(Object obj2, Continuation continuation) {
                    return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                    ApplicationManager.startXueHaiApp(context, appNameHasDefault, appNotification.getPackageName());
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        try {
            long longExtra = intent.getLongExtra("id", -1L);
            if (longExtra < 0) {
                return;
            }
            String action = intent.getAction();
            MyLog.i("[Lc]::Debug", "notification: " + action + ", " + longExtra);
            NotificationModel notificationModel = ModelFactory.getNotificationModel();
            AppNotification appNotificationSearch = notificationModel.search(longExtra);
            if (appNotificationSearch == null) {
                return;
            }
            notificationModel.read(appNotificationSearch);
            if (!Intrinsics.areEqual(action, "edm.intent.action.notification_click")) {
                if (Intrinsics.areEqual(action, "edm.intent.action.notification_cancel")) {
                    MyLog.i("[Lc]::Debug", "notification cancel: " + longExtra);
                    return;
                }
                return;
            }
            if (LaunchActivityPolicy.INSTANCE.isCalleeSecure(appNotificationSearch.getPackageName())) {
                new Bundle().putString("payload", JsonUtil.objToJson(appNotificationSearch));
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(appNotificationSearch, context, null), 3, null);
            } else {
                MyLog.i("[Lc]::Error", "notification click: " + longExtra + ", disallow launch activity: " + appNotificationSearch.getPackageName());
                CustomToast.showErrorToast(R.string.message_disallow_launch_activity);
            }
            MyLog.i("[Lc]::Debug", "notification click: " + longExtra);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
