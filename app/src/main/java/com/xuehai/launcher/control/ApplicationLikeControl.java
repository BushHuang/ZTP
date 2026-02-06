package com.xuehai.launcher.control;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.receiver.ScreenReceiver;
import com.xuehai.launcher.component.receiver.ScreenState;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.eyeshield.EyeShieldManager;
import com.xuehai.launcher.control.receiver.ControlReceiver;
import com.xuehai.launcher.control.scene.ExamModeStatus;
import com.xuehai.launcher.control.scene.SceneControlManager;
import com.xuehai.launcher.control.scene.SceneControlStatus;
import com.xuehai.launcher.control.v2.ui.CurfewTimeActivity;
import com.xuehai.launcher.control.v2.ui.PersonalAppControlTimeActivity;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.router.ApplicationLike;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\r\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u000f0\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/control/ApplicationLikeControl;", "Lcom/xuehai/launcher/router/ApplicationLike;", "()V", "TAG", "", "screenOffDisparity", "", "timeObservable", "Lio/reactivex/Observable;", "getTimeObservable", "()Lio/reactivex/Observable;", "timeObservable$delegate", "Lkotlin/Lazy;", "getDebug", "", "Lkotlin/Pair;", "Lkotlin/Function1;", "Landroid/view/View;", "", "onCreateOnMainProcess", "whenOnTop", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationLikeControl extends ApplicationLike {
    private long screenOffDisparity;
    private final String TAG = "ApplicationLikeControl";

    private final Lazy timeObservable = LazyKt.lazy(new Function0<Observable<Long>>() {
        @Override
        public final Observable<Long> invoke() {
            return Observable.interval(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread());
        }
    });

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.ApplicationLikeControl$onCreateOnMainProcess$2", f = "ApplicationLikeControl.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ApplicationLikeControl.this.new AnonymousClass2(continuation);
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
                StateFlow<ScreenState> screenState = ScreenReceiver.INSTANCE.getScreenState();
                final ApplicationLikeControl applicationLikeControl = ApplicationLikeControl.this;
                this.label = 1;
                if (screenState.collect(new FlowCollector() {
                    public final Object emit(ScreenState screenState2, Continuation<? super Unit> continuation) {
                        if (!Intrinsics.areEqual(screenState2, ScreenState.ScreenOn.INSTANCE)) {
                            if (Intrinsics.areEqual(screenState2, ScreenState.ScreenOff.INSTANCE)) {
                                applicationLikeControl.screenOffDisparity = System.currentTimeMillis() - SystemClock.uptimeMillis();
                                EyeShieldManager.screenOff();
                            } else if (Intrinsics.areEqual(screenState2, ScreenState.UserPresent.INSTANCE)) {
                                MyLog.i(applicationLikeControl.TAG, "设备解锁，重新检查情景管控和护眼");
                                if (Math.abs((System.currentTimeMillis() - SystemClock.uptimeMillis()) - applicationLikeControl.screenOffDisparity) > 100) {
                                    SceneControlStatus.INSTANCE.checkSceneControlStatus();
                                    ExamModeStatus.postNextCheck$default(ExamModeStatus.INSTANCE, 0L, 1, null);
                                }
                                EyeShieldManager.userPresent();
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((ScreenState) obj2, (Continuation<? super Unit>) continuation);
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
            throw new KotlinNothingValueException();
        }
    }

    private final Observable<Long> getTimeObservable() {
        Object value = this.timeObservable.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-timeObservable>(...)");
        return (Observable) value;
    }

    @Override
    public List<Pair<String, Function1<View, Unit>>> getDebug() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("护眼", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                EyeShieldManager.checkEyeShield();
            }
        }));
        arrayList.add(new Pair("个体管控页面", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ActivityUtil.startActivity(view.getContext(), (Class<?>) PersonalAppControlTimeActivity.class);
            }
        }));
        arrayList.add(new Pair("夜禁时段页面", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ActivityUtil.startActivity(view.getContext(), (Class<?>) CurfewTimeActivity.class);
            }
        }));
        arrayList.add(new Pair("发送开启考试模式广播", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Context applicationContext = BaseApplication.INSTANCE.getInstance().getApplicationContext();
                Intent intent = new Intent("com.xh.zhitongyun.action.start_exam_mode");
                intent.putExtra("packageName", BaseApplication.INSTANCE.getInstance().getApplicationContext().getPackageName());
                intent.putExtra("duration", 3600000L);
                applicationContext.sendBroadcast(intent);
            }
        }));
        arrayList.add(new Pair("发送关闭考试模式广播", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Context applicationContext = BaseApplication.INSTANCE.getInstance().getApplicationContext();
                Intent intent = new Intent("com.xh.zhitongyun.action.stop_exam_mode");
                intent.putExtra("packageName", BaseApplication.INSTANCE.getInstance().getApplicationContext().getPackageName());
                applicationContext.sendBroadcast(intent);
            }
        }));
        return arrayList;
    }

    @Override
    public void onCreateOnMainProcess() {
        ControlReceiver.INSTANCE.register(getContext());
        boolean z = ClientConfig.INSTANCE.isStudentClient() && Permission.checkPermission(4096L);
        MyLog.i("[Lc]::Control", "初始化 Control 模块 >>> " + z);
        if (z) {
            SceneControlManager.registerSceneBroadCast(getContext());
            SceneControlStatus.INSTANCE.init();
            ExamModeStatus.INSTANCE.initExamModeStatus(getContext());
            if (SessionData.getSysAuthority().isEyeShieldEnable()) {
                getTimeObservable().subscribe(new MyObserver<Long>() {
                    public void onNext(long result) {
                        super.onNext((AnonymousClass1) Long.valueOf(result));
                        EyeShieldManager.increaseElapsedTime();
                    }

                    @Override
                    public void onNext(Object obj) {
                        onNext(((Number) obj).longValue());
                    }
                });
                EyeShieldManager.checkEyeShield();
            }
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), Dispatchers.getMain(), null, new AnonymousClass2(null), 2, null);
            if (SessionData.isLogin()) {
                MyLog.w("[Lc]::Control", "ApplicationLikeControl==>startControlMode");
                new ControlRepository().startControlMode();
            }
        }
    }

    @Override
    public void whenOnTop() {
        super.whenOnTop();
        MyLog.w("[Lc]::Control", "ApplicationLikeControl isLogin=" + SessionData.isLogin() + ",isMainProcess=" + BaseApplication.INSTANCE.getInstance().isMainProcess());
        if (SessionData.isLogin() && BaseApplication.INSTANCE.getInstance().isMainProcess()) {
            MyLog.w("[Lc]::Control", "ApplicationLikeControl==>startControlMode");
            new ControlRepository().startControlMode();
        }
    }
}
