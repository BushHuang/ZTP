package com.xuehai.launcher.reminder;

import android.app.Activity;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.event.LogoutEvent;
import com.xuehai.launcher.common.event.PrepareLogoutEvent;
import com.xuehai.launcher.common.http.request.RealRequest;
import com.xuehai.launcher.common.http.request.SessionState;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.receiver.ScreenReceiver;
import com.xuehai.launcher.component.receiver.ScreenState;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.reminder.NetworkReminderCenter;
import com.xuehai.launcher.reminder.dialog.DialogCallbackExtKt;
import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import com.xuehai.launcher.reminder.dialog.utils.LifecycleExtKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import io.reactivex.functions.Action;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\bH\u0002J\u0011\u0010\u001d\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ\u0011\u0010\u001f\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\bH\u0002J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\bH\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\bH\u0002J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0002JI\u0010)\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\b\b\u0002\u0010+\u001a\u00020\b2\u001c\b\u0002\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0010j\u0004\u0018\u0001`-H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010.J\u0006\u0010/\u001a\u00020\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/xuehai/launcher/reminder/NetworkReminderCenter;", "", "()V", "TAG_NETWORK", "", "TAG_OFFLINE", "TAG_SESSION", "currentNotificationTag", "", "lastLogoutEventOccurAt", "", "noAlertTags", "", "notificationView", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "shouldNotRemindOnActivityDelegate", "Lkotlin/Function1;", "Landroid/app/Activity;", "Lkotlin/ParameterName;", "name", "activity", "", "getShouldNotRemindOnActivityDelegate", "()Lkotlin/jvm/functions/Function1;", "setShouldNotRemindOnActivityDelegate", "(Lkotlin/jvm/functions/Function1;)V", "allowRemind", "", "tag", "checkLoginOffline", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkTokenInvalid", "dismissAlertDialog", "forbidRemind", "isReminderAllowed", "onUserLogout", "event", "Lcom/xuehai/launcher/common/event/LogoutEvent;", "onUserPrepareLogout", "Lcom/xuehai/launcher/common/event/PrepareLogoutEvent;", "shouldNotRemindOnActivity", "showAlertDialog", "message", "btn", "click", "Lcom/xuehai/launcher/reminder/dialog/DialogCallback;", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkReminderCenter {
    private static long lastLogoutEventOccurAt;
    private static MaterialDialog notificationView;
    private static Function1<? super Activity, Boolean> shouldNotRemindOnActivityDelegate;
    public static final NetworkReminderCenter INSTANCE = new NetworkReminderCenter();
    private static CharSequence currentNotificationTag = "";
    private static final Set<CharSequence> noAlertTags = new LinkedHashSet();
    private static final String TAG_OFFLINE = "离线登录";
    private static final String TAG_NETWORK = "网络异常";
    private static final String TAG_SESSION = "会话失效";

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass2 extends Lambda implements Function1<MaterialDialog, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1);
        }

        private static final void m1159invoke$lambda1() {
            Postcard postcardBuild = ZRouter.build("/user/login");
            postcardBuild.setFlags(32768);
            Postcard.navigate$default(postcardBuild, null, 0, null, 7, null);
        }

        private static final void m1160invoke$lambda2() {
        }

        @Override
        public Unit invoke(MaterialDialog materialDialog) {
            invoke2(materialDialog);
            return Unit.INSTANCE;
        }

        public final void invoke2(MaterialDialog materialDialog) {
            Intrinsics.checkNotNullParameter(materialDialog, "it");
            ModelFactory.getAccountModel().userLogout(true, true, false).doOnComplete(new Action() {
                @Override
                public final void run() {
                    NetworkReminderCenter.AnonymousClass2.m1159invoke$lambda1();
                }
            }).doFinally(new Action() {
                @Override
                public final void run() {
                    NetworkReminderCenter.AnonymousClass2.m1160invoke$lambda2();
                }
            }).subscribe(new MyLogoutObserver(null, 1, null));
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter", f = "NetworkReminderCenter.kt", i = {0, 0, 0, 0}, l = {182}, m = "showAlertDialog", n = {"tag", "message", "btn", "click"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkReminderCenter.this.showAlertDialog(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$showAlertDialog$2", f = "NetworkReminderCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final CharSequence $btn;
        final Function1<MaterialDialog, Unit> $click;
        final CharSequence $message;
        final CharSequence $tag;
        int label;

        AnonymousClass2(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1<? super MaterialDialog, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$tag = charSequence;
            this.$message = charSequence2;
            this.$btn = charSequence3;
            this.$click = function1;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$tag, this.$message, this.$btn, this.$click, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (NetworkReminderCenter.notificationView == null) {
                MyLog.d("[Lc]::Http", ((Object) this.$tag) + '-' + ((Object) this.$message) + " 准备显示提醒 " + CollectionsKt.lastOrNull((List) BaseApplication.INSTANCE.getInstance().getActivityList()));
                Activity activity = (Activity) CollectionsKt.lastOrNull((List) BaseApplication.INSTANCE.getInstance().getActivityList());
                if (activity != 0) {
                    final CharSequence charSequence = this.$tag;
                    CharSequence charSequence2 = this.$message;
                    final CharSequence charSequence3 = this.$btn;
                    final Function1<MaterialDialog, Unit> function1 = this.$click;
                    boolean zShouldNotRemindOnActivity = NetworkReminderCenter.INSTANCE.shouldNotRemindOnActivity(activity);
                    Function1<Activity, Boolean> shouldNotRemindOnActivityDelegate = NetworkReminderCenter.INSTANCE.getShouldNotRemindOnActivityDelegate();
                    if (zShouldNotRemindOnActivity || (shouldNotRemindOnActivityDelegate != null ? shouldNotRemindOnActivityDelegate.invoke(activity).booleanValue() : false)) {
                        MyLog.d("[Lc]::Http", ((Object) charSequence) + '-' + ((Object) charSequence2) + " 显示提醒-当前页面无需提示");
                    } else {
                        MyLog.d("[Lc]::Http", ((Object) charSequence) + '-' + ((Object) charSequence2) + " 显示提醒");
                        NetworkReminderCenter networkReminderCenter = NetworkReminderCenter.INSTANCE;
                        MaterialDialog materialDialog = new MaterialDialog(activity, EditionModalDialog.INSTANCE);
                        materialDialog.cancelable(true);
                        MaterialDialog.message$default(materialDialog, null, charSequence2, null, 5, null);
                        DialogCallbackExtKt.onDismiss(materialDialog, new Function1<MaterialDialog, Unit>() {
                            {
                                super(1);
                            }

                            @Override
                            public Unit invoke(MaterialDialog materialDialog2) {
                                invoke2(materialDialog2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke2(MaterialDialog materialDialog2) {
                                Intrinsics.checkNotNullParameter(materialDialog2, "it");
                                MyLog.d("[Lc]::Http", ((Object) charSequence) + "-隐藏提示");
                                NetworkReminderCenter networkReminderCenter2 = NetworkReminderCenter.INSTANCE;
                                NetworkReminderCenter.notificationView = null;
                            }
                        });
                        DialogCallbackExtKt.onCancel(materialDialog, new Function1<MaterialDialog, Unit>() {
                            {
                                super(1);
                            }

                            @Override
                            public Unit invoke(MaterialDialog materialDialog2) {
                                invoke2(materialDialog2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke2(MaterialDialog materialDialog2) {
                                Intrinsics.checkNotNullParameter(materialDialog2, "it");
                                MyLog.d("[Lc]::Http", ((Object) charSequence) + "-取消提示");
                                NetworkReminderCenter networkReminderCenter2 = NetworkReminderCenter.INSTANCE;
                                NetworkReminderCenter.notificationView = null;
                            }
                        });
                        MaterialDialog.positiveButton$default(materialDialog, null, charSequence3, new Function1<MaterialDialog, Unit>() {
                            {
                                super(1);
                            }

                            @Override
                            public Unit invoke(MaterialDialog materialDialog2) {
                                invoke2(materialDialog2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke2(MaterialDialog materialDialog2) {
                                Intrinsics.checkNotNullParameter(materialDialog2, "it");
                                NetworkReminderCenter networkReminderCenter2 = NetworkReminderCenter.INSTANCE;
                                NetworkReminderCenter.notificationView = null;
                                StringBuilder sb = new StringBuilder();
                                sb.append((Object) charSequence);
                                sb.append('-');
                                sb.append((Object) charSequence3);
                                MyLog.d("[Lc]::Http", sb.toString());
                                Function1<MaterialDialog, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(materialDialog2);
                                }
                            }
                        }, 1, null);
                        LifecycleExtKt.lifecycleOwner(materialDialog, (LifecycleOwner) activity);
                        NetworkReminderCenter networkReminderCenter2 = NetworkReminderCenter.INSTANCE;
                        NetworkReminderCenter.currentNotificationTag = charSequence;
                        materialDialog.show();
                        NetworkReminderCenter.notificationView = materialDialog;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$1", f = "NetworkReminderCenter.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/component/receiver/ScreenState;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$1$2", f = "NetworkReminderCenter.kt", i = {}, l = {65, 66}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<ScreenState, Continuation<? super Unit>, Object> {
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(continuation);
            }

            @Override
            public final Object invoke(ScreenState screenState, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(screenState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (NetworkReminderCenter.INSTANCE.checkLoginOffline(this) == coroutine_suspended) {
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
                    ResultKt.throwOnFailure(obj);
                }
                this.label = 2;
                if (NetworkReminderCenter.INSTANCE.checkTokenInvalid(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }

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
                final StateFlow<ScreenState> screenState = ScreenReceiver.INSTANCE.getScreenState();
                this.label = 1;
                if (FlowKt.collectLatest(new Flow<ScreenState>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$1$invokeSuspend$$inlined$filter$1$2", f = "NetworkReminderCenter.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        @Override
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = anonymousClass1.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (((ScreenState) obj) instanceof ScreenState.ScreenOn) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override
                    public Object collect(FlowCollector<? super ScreenState> flowCollector, Continuation continuation) {
                        Object objCollect = screenState.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, new AnonymousClass2(null), this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$2", f = "NetworkReminderCenter.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "netType", "Lcom/xuehai/launcher/common/network/NetworkType;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$2$1", f = "NetworkReminderCenter.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<NetworkType, Continuation<? super Unit>, Object> {
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(continuation);
            }

            @Override
            public final Object invoke(NetworkType networkType, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(networkType, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (NetworkReminderCenter.INSTANCE.checkLoginOffline(this) == coroutine_suspended) {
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

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(NetworkUtil.INSTANCE.getNetworkType(), new AnonymousClass1(null), this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$3", f = "NetworkReminderCenter.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/common/http/request/SessionState;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$3$1", f = "NetworkReminderCenter.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<SessionState, Continuation<? super Unit>, Object> {
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(continuation);
            }

            @Override
            public final Object invoke(SessionState sessionState, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(sessionState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (NetworkReminderCenter.INSTANCE.checkTokenInvalid(this) == coroutine_suspended) {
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

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(RealRequest.INSTANCE.getSessionEvents(), new AnonymousClass1(null), this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$4", f = "NetworkReminderCenter.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "code", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.reminder.NetworkReminderCenter$start$4$1", f = "NetworkReminderCenter.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            int I$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.I$0 = ((Number) obj).intValue();
                return anonymousClass1;
            }

            public final Object invoke(int i, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return invoke(num.intValue(), continuation);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    if (i2 == 107004000 || i2 == 107000006 || i2 == 107004001 || i2 == 107001202 || i2 == -108000001) {
                        if (NetworkReminderCenter.INSTANCE.isReminderAllowed(NetworkReminderCenter.TAG_NETWORK)) {
                            MyLog.d("[Lc]::Http", "网络异常-当前网络信号较差，请耐心等候，或尝试切换网络环境。[" + i2 + ']');
                            this.label = 1;
                            if (NetworkReminderCenter.showAlertDialog$default(NetworkReminderCenter.INSTANCE, NetworkReminderCenter.TAG_NETWORK, "当前网络信号较差，请耐心等候，或尝试切换网络环境。", null, new Function1<MaterialDialog, Unit>() {
                                @Override
                                public Unit invoke(MaterialDialog materialDialog) {
                                    invoke2(materialDialog);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke2(MaterialDialog materialDialog) {
                                    Intrinsics.checkNotNullParameter(materialDialog, "it");
                                    NetworkReminderCenter.INSTANCE.forbidRemind(NetworkReminderCenter.TAG_NETWORK);
                                }
                            }, this, 4, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (i2 <= 107000000) {
                        NetworkReminderCenter.INSTANCE.allowRemind(NetworkReminderCenter.TAG_NETWORK);
                    } else {
                        MyLog.d("[Lc]::Http", "网络异常-[" + i2 + ']');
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

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(RealRequest.INSTANCE.getResponseEvents(), new AnonymousClass1(null), this) == coroutine_suspended) {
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
        EventBus.getDefault().register(INSTANCE);
    }

    private NetworkReminderCenter() {
    }

    private final synchronized void allowRemind(CharSequence tag) {
        noAlertTags.remove(tag);
    }

    private final Object checkLoginOffline(Continuation<? super Unit> continuation) {
        if (!SessionData.isLogin()) {
            return Unit.INSTANCE;
        }
        if (SessionData.isOnline()) {
            allowRemind(TAG_OFFLINE);
            dismissAlertDialog(TAG_OFFLINE);
        } else if (isReminderAllowed(TAG_OFFLINE)) {
            MyLog.d("[Lc]::Http", "离线登录-当前处于离线状态，请检查网络设置或重新登录。");
            Object objShowAlertDialog$default = showAlertDialog$default(this, TAG_OFFLINE, "当前处于离线状态，请检查网络设置或重新登录。", null, new Function1<MaterialDialog, Unit>() {
                @Override
                public Unit invoke(MaterialDialog materialDialog) {
                    invoke2(materialDialog);
                    return Unit.INSTANCE;
                }

                public final void invoke2(MaterialDialog materialDialog) {
                    Intrinsics.checkNotNullParameter(materialDialog, "it");
                    NetworkReminderCenter.INSTANCE.forbidRemind(NetworkReminderCenter.TAG_OFFLINE);
                }
            }, continuation, 4, null);
            return objShowAlertDialog$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShowAlertDialog$default : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final Object checkTokenInvalid(Continuation<? super Unit> continuation) {
        if (!SessionData.isLogin()) {
            return Unit.INSTANCE;
        }
        if (SessionData.INSTANCE.isSessionEnable() || !SessionData.isOnline()) {
            return Unit.INSTANCE;
        }
        MyLog.d("[Lc]::Http", "会话失效——身份认证信息已失效，请重新登录。");
        Object objShowAlertDialog = showAlertDialog(TAG_SESSION, "身份认证信息已失效，请重新登录。", "重新登录", AnonymousClass2.INSTANCE, continuation);
        return objShowAlertDialog == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShowAlertDialog : Unit.INSTANCE;
    }

    private final void dismissAlertDialog(CharSequence tag) {
        MaterialDialog materialDialog = notificationView;
        if (materialDialog == null || !Intrinsics.areEqual(currentNotificationTag, tag)) {
            return;
        }
        MyLog.d("[Lc]::Http", ((Object) tag) + "-自动关闭");
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), Dispatchers.getMain(), null, new NetworkReminderCenter$dismissAlertDialog$1$1(materialDialog, null), 2, null);
        notificationView = null;
    }

    private final synchronized void forbidRemind(CharSequence tag) {
        noAlertTags.add(tag);
    }

    private final synchronized boolean isReminderAllowed(CharSequence tag) {
        return !noAlertTags.contains(tag);
    }

    private final boolean shouldNotRemindOnActivity(Activity activity) {
        return Intrinsics.areEqual(activity.getClass().getSimpleName(), "LoginActivity");
    }

    private final Object showAlertDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1<? super MaterialDialog, Unit> function1, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        CharSequence charSequence4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        Function1<? super MaterialDialog, Unit> function12;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = charSequence;
            anonymousClass1.L$1 = charSequence2;
            anonymousClass1.L$2 = charSequence3;
            anonymousClass1.L$3 = function1;
            anonymousClass1.label = 1;
            if (DelayKt.delay(1500L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            charSequence4 = charSequence;
            charSequence5 = charSequence2;
            charSequence6 = charSequence3;
            function12 = function1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function1<? super MaterialDialog, Unit> function13 = (Function1) anonymousClass1.L$3;
            CharSequence charSequence7 = (CharSequence) anonymousClass1.L$2;
            CharSequence charSequence8 = (CharSequence) anonymousClass1.L$1;
            CharSequence charSequence9 = (CharSequence) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            function12 = function13;
            charSequence6 = charSequence7;
            charSequence5 = charSequence8;
            charSequence4 = charSequence9;
        }
        MyLog.d("[Lc]::Http", "准备提醒 at=" + (System.currentTimeMillis() - lastLogoutEventOccurAt));
        if (System.currentTimeMillis() - lastLogoutEventOccurAt < 3000) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), Dispatchers.getMain(), null, new AnonymousClass2(charSequence4, charSequence5, charSequence6, function12, null), 2, null);
        return Unit.INSTANCE;
    }

    static Object showAlertDialog$default(NetworkReminderCenter networkReminderCenter, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
        }
        CharSequence charSequence4 = charSequence3;
        if ((i & 8) != 0) {
            function1 = null;
        }
        return networkReminderCenter.showAlertDialog(charSequence, charSequence2, charSequence4, function1, continuation);
    }

    public final Function1<Activity, Boolean> getShouldNotRemindOnActivityDelegate() {
        return shouldNotRemindOnActivityDelegate;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserLogout(LogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyLog.d("[Lc]::Http", "用户登出-完成");
        synchronized (this) {
            noAlertTags.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserPrepareLogout(PrepareLogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        lastLogoutEventOccurAt = System.currentTimeMillis();
        MyLog.d("[Lc]::Http", "用户登出-准备 at=" + lastLogoutEventOccurAt);
    }

    public final void setShouldNotRemindOnActivityDelegate(Function1<? super Activity, Boolean> function1) {
        shouldNotRemindOnActivityDelegate = function1;
    }

    public final void start() {
        ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass1(null));
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass4(null), 3, null);
    }
}
