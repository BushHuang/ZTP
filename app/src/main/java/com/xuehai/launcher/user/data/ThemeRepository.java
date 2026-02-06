package com.xuehai.launcher.user.data;

import android.graphics.drawable.BitmapDrawable;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.AppModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.glide.GlideUtils;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.ThemeApp;
import com.xuehai.launcher.db.room.entities.ThemeDetail;
import com.xuehai.launcher.user.data.ThemeDataSource;
import com.zaze.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rJ\u0011\u0010\u000e\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\u0014J \u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120\u00160\u00142\u0006\u0010\t\u001a\u00020\nJ\u0019\u0010\u0018\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014J\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014J\b\u0010\u001d\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0014J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014J\u0011\u0010 \u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/user/data/ThemeRepository;", "", "()V", "localDataSource", "Lcom/xuehai/launcher/user/data/ThemeDataSource$Local;", "remoteDataSource", "Lcom/xuehai/launcher/user/data/ThemeDataSource$Remote;", "changeUsingThemeDetail", "", "themeDetail", "Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "(Lcom/xuehai/launcher/db/room/entities/ThemeDetail;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalThemeDetails", "", "initUsingThemeDetails", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseUserUsingTheme", "json", "", "reqThemesAsFlow", "Lkotlinx/coroutines/flow/Flow;", "reqUpdateThemeIdAsFlow", "Lkotlin/Pair;", "", "updateUsingThemeDetail", "usingCommonBgAsFlow", "Landroid/graphics/drawable/BitmapDrawable;", "usingDesktopBgAsFlow", "usingDesktopBgZjyAsFlow", "usingThemeDetail", "usingThemeDetailAsFlow", "usingUserCenterBgAsFlow", "waitForThemeBgFinish", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeRepository {
    private static Job usingCommonBgJob;
    private static Job usingDesktopBgJob;
    private static Job usingDesktopBgZjyJob;
    private static Job usingUserCenterBgJob;
    private final ThemeDataSource.Local localDataSource = new ThemeLocalDataSource();
    private final ThemeDataSource.Remote remoteDataSource = new ThemeRemoteDataSource();

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MutableSharedFlow<ThemeDetail>> usingThemeDetail$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<ThemeDetail>>() {
        @Override
        public final MutableSharedFlow<ThemeDetail> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final Lazy<MutableSharedFlow<BitmapDrawable>> usingDesktopBg$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<BitmapDrawable>>() {
        @Override
        public final MutableSharedFlow<BitmapDrawable> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final Lazy<MutableSharedFlow<BitmapDrawable>> usingDesktopBgZjy$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<BitmapDrawable>>() {
        @Override
        public final MutableSharedFlow<BitmapDrawable> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final Lazy<MutableSharedFlow<BitmapDrawable>> usingUserCenterBg$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<BitmapDrawable>>() {
        @Override
        public final MutableSharedFlow<BitmapDrawable> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final Lazy<MutableSharedFlow<BitmapDrawable>> usingCommonBg$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<BitmapDrawable>>() {
        @Override
        public final MutableSharedFlow<BitmapDrawable> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R#\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\r\u0010\u0007R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0016\u0010\u0007R#\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0019\u0010\u0007R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/user/data/ThemeRepository$Companion;", "", "()V", "usingCommonBg", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Landroid/graphics/drawable/BitmapDrawable;", "getUsingCommonBg", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "usingCommonBg$delegate", "Lkotlin/Lazy;", "usingCommonBgJob", "Lkotlinx/coroutines/Job;", "usingDesktopBg", "getUsingDesktopBg", "usingDesktopBg$delegate", "usingDesktopBgJob", "usingDesktopBgZjy", "getUsingDesktopBgZjy", "usingDesktopBgZjy$delegate", "usingDesktopBgZjyJob", "usingThemeDetail", "Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "getUsingThemeDetail", "usingThemeDetail$delegate", "usingUserCenterBg", "getUsingUserCenterBg", "usingUserCenterBg$delegate", "usingUserCenterBgJob", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MutableSharedFlow<BitmapDrawable> getUsingCommonBg() {
            return (MutableSharedFlow) ThemeRepository.usingCommonBg$delegate.getValue();
        }

        private final MutableSharedFlow<BitmapDrawable> getUsingDesktopBg() {
            return (MutableSharedFlow) ThemeRepository.usingDesktopBg$delegate.getValue();
        }

        private final MutableSharedFlow<BitmapDrawable> getUsingDesktopBgZjy() {
            return (MutableSharedFlow) ThemeRepository.usingDesktopBgZjy$delegate.getValue();
        }

        private final MutableSharedFlow<ThemeDetail> getUsingThemeDetail() {
            return (MutableSharedFlow) ThemeRepository.usingThemeDetail$delegate.getValue();
        }

        private final MutableSharedFlow<BitmapDrawable> getUsingUserCenterBg() {
            return (MutableSharedFlow) ThemeRepository.usingUserCenterBg$delegate.getValue();
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository", f = "ThemeRepository.kt", i = {1}, l = {149, 196, 200}, m = "changeUsingThemeDetail", n = {"curUsingThemeDetail"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ThemeRepository.this.changeUsingThemeDetail(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository", f = "ThemeRepository.kt", i = {}, l = {74}, m = "initUsingThemeDetails", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ThemeRepository.this.initUsingThemeDetails(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository$parseUserUsingTheme$1", f = "ThemeRepository.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final String $json;
        int label;
        final ThemeRepository this$0;

        AnonymousClass1(String str, ThemeRepository themeRepository, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$json = str;
            this.this$0 = themeRepository;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$json, this.this$0, continuation);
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
                ThemeDetail themeDetail = (ThemeDetail) JsonUtil.parseJson(this.$json, ThemeDetail.class);
                if (themeDetail != null) {
                    ThemeRepository themeRepository = this.this$0;
                    this.label = 1;
                    if (themeRepository.changeUsingThemeDetail(themeDetail, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/http/LResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository$reqThemesAsFlow$1", f = "ThemeRepository.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LResponse>, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ThemeRepository.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super LResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(ThemeRepository.this.remoteDataSource.reqThemes(), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/http/LResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository$reqUpdateThemeIdAsFlow$1", f = "ThemeRepository.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LResponse>, Continuation<? super Unit>, Object> {
        final ThemeDetail $themeDetail;
        private Object L$0;
        int label;

        AnonymousClass1(ThemeDetail themeDetail, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$themeDetail = themeDetail;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ThemeRepository.this.new AnonymousClass1(this.$themeDetail, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super LResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(ThemeRepository.this.remoteDataSource.reqUpdateThemeId(this.$themeDetail.getId()), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Pair;", "", "", "e", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository$reqUpdateThemeIdAsFlow$3", f = "ThemeRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Pair<? extends Boolean, ? extends String>>, Throwable, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override
        public Object invoke(FlowCollector<? super Pair<? extends Boolean, ? extends String>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Pair<Boolean, String>>) flowCollector, th, continuation);
        }

        public final Object invoke2(FlowCollector<? super Pair<Boolean, String>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyLog.e("[Lc]::Theme", "更新用户皮肤Id错误：" + ((Throwable) this.L$0).getLocalizedMessage());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository", f = "ThemeRepository.kt", i = {0}, l = {207}, m = "updateUsingThemeDetail", n = {"themeDetail"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ThemeRepository.this.updateUsingThemeDetail(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository", f = "ThemeRepository.kt", i = {3}, l = {231, 232, 233, 240}, m = "waitForThemeBgFinish", n = {"isSuccess"}, s = {"I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ThemeRepository.this.waitForThemeBgFinish(this);
        }
    }

    private final Object changeUsingThemeDetail(ThemeDetail themeDetail, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ThemeDetail themeDetailById;
        AppModel appModel;
        List<ThemeApp> appIcons;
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
            ThemeDetail selectedThemeDetail = this.localDataSource.getSelectedThemeDetail();
            themeDetailById = this.localDataSource.getThemeDetailById(themeDetail.getId());
            if (themeDetailById == null) {
                themeDetailById = themeDetail;
            }
            boolean z = false;
            if (selectedThemeDetail != null && selectedThemeDetail.getId() == themeDetail.getId()) {
                z = true;
            }
            if (z) {
                anonymousClass1.label = 1;
                if (updateUsingThemeDetail(themeDetail, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                MyLog.w("[Lc]::Theme", "使用中的皮肤Id一致，无需更改！");
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            if (selectedThemeDetail != null) {
                Boxing.boxBoolean(arrayList.add(new ThemeDetail(selectedThemeDetail.getId(), selectedThemeDetail.getName(), selectedThemeDetail.getPublicity(), selectedThemeDetail.getPreviews(), selectedThemeDetail.getDesktopBackground(), selectedThemeDetail.getDesktopBackgroundZjy(), selectedThemeDetail.getPersonalCenter(), selectedThemeDetail.getUniversal(), false, selectedThemeDetail.getAppIcons())));
            }
            arrayList.add(new ThemeDetail(themeDetailById.getId(), themeDetailById.getName(), themeDetailById.getPublicity(), themeDetailById.getPreviews(), themeDetailById.getDesktopBackground(), themeDetailById.getDesktopBackgroundZjy(), themeDetailById.getPersonalCenter(), themeDetailById.getUniversal(), true, themeDetailById.getAppIcons()));
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = arrayList;
                this.localDataSource.saveThemeDetails(arrayList2);
                ThemeDetail themeDetail2 = (ThemeDetail) CollectionsKt.last((List) arrayList2);
                anonymousClass1.L$0 = themeDetailById;
                anonymousClass1.label = 2;
                if (updateUsingThemeDetail(themeDetail2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            appModel = ModelFactory.getAppModel();
            appIcons = themeDetailById.getAppIcons();
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 3;
            if (appModel.updateAppInfoByThemeApp(appIcons, anonymousClass1) == coroutine_suspended) {
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                MyLog.w("[Lc]::Theme", "使用中的皮肤Id一致，无需更改！");
                return Unit.INSTANCE;
            }
            if (i == 2) {
                themeDetailById = (ThemeDetail) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                appModel = ModelFactory.getAppModel();
                appIcons = themeDetailById.getAppIcons();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                if (appModel.updateAppInfoByThemeApp(appIcons, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        return Unit.INSTANCE;
    }

    private final Object updateUsingThemeDetail(ThemeDetail themeDetail, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
            MutableSharedFlow usingThemeDetail = INSTANCE.getUsingThemeDetail();
            anonymousClass1.L$0 = themeDetail;
            anonymousClass1.label = 1;
            if (usingThemeDetail.emit(themeDetail, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            themeDetail = (ThemeDetail) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Job job = usingDesktopBgJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        usingDesktopBgJob = GlideUtils.INSTANCE.load2Bitmap(themeDetail.getDesktopBackground(), INSTANCE.getUsingDesktopBg());
        Job job2 = usingUserCenterBgJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        usingUserCenterBgJob = GlideUtils.INSTANCE.load2Bitmap(themeDetail.getPersonalCenter(), INSTANCE.getUsingUserCenterBg());
        Job job3 = usingCommonBgJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        usingCommonBgJob = GlideUtils.INSTANCE.load2Bitmap(themeDetail.getUniversal(), INSTANCE.getUsingCommonBg());
        if (SessionData.INSTANCE.isCooperationZS() || SessionData.INSTANCE.isQiWang()) {
            Job job4 = usingDesktopBgZjyJob;
            if (job4 != null) {
                Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
            }
            usingDesktopBgZjyJob = GlideUtils.INSTANCE.load2Bitmap(themeDetail.getDesktopBackgroundZjy(), INSTANCE.getUsingDesktopBgZjy());
        }
        return Unit.INSTANCE;
    }

    private final Object waitForThemeBgFinish(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Job job;
        Job job2;
        int i;
        Job job3;
        int i2;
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
        int i3 = anonymousClass1.label;
        boolean z = false;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Job job4 = usingDesktopBgJob;
            if (job4 != null) {
                anonymousClass1.label = 1;
                if (job4.join(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    ResultKt.throwOnFailure(obj);
                    job = usingCommonBgJob;
                    if (job != null) {
                        anonymousClass1.label = 3;
                        if (job.join(anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    job2 = usingDesktopBgJob;
                    if (job2 != null) {
                        if (job2 != null && job2.isCompleted()) {
                        }
                    }
                    return Boxing.boxBoolean(z);
                }
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = anonymousClass1.I$0;
                    ResultKt.throwOnFailure(obj);
                    i = i2;
                    if (i != 0) {
                        Job job5 = usingDesktopBgZjyJob;
                        if (job5 != null && job5.isCompleted()) {
                            z = true;
                        }
                    }
                    return Boxing.boxBoolean(z);
                }
                ResultKt.throwOnFailure(obj);
                job2 = usingDesktopBgJob;
                if (job2 != null && job2.isCompleted()) {
                    Job job6 = usingUserCenterBgJob;
                    if (job6 != null && job6.isCompleted()) {
                        Job job7 = usingCommonBgJob;
                        if (job7 != null && job7.isCompleted()) {
                            i = 1;
                        }
                        if (SessionData.INSTANCE.isCooperationZS()) {
                        }
                        job3 = usingDesktopBgZjyJob;
                        if (job3 != null) {
                        }
                        if (i != 0) {
                        }
                    }
                } else {
                    i = 0;
                    if (!SessionData.INSTANCE.isCooperationZS() || SessionData.INSTANCE.isQiWang()) {
                        job3 = usingDesktopBgZjyJob;
                        if (job3 != null) {
                            anonymousClass1.I$0 = i == true ? 1 : 0;
                            anonymousClass1.label = 4;
                            if (job3.join(anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i2 = i == true ? 1 : 0;
                            i = i2;
                        }
                        if (i != 0) {
                        }
                    } else {
                        z = i == true ? 1 : 0;
                    }
                }
                return Boxing.boxBoolean(z);
            }
            ResultKt.throwOnFailure(obj);
        }
        Job job8 = usingUserCenterBgJob;
        if (job8 != null) {
            anonymousClass1.label = 2;
            if (job8.join(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        job = usingCommonBgJob;
        if (job != null) {
        }
        job2 = usingDesktopBgJob;
        return Boxing.boxBoolean(z);
    }

    public final List<ThemeDetail> getLocalThemeDetails() {
        return this.localDataSource.getThemeDetails();
    }

    public final Object initUsingThemeDetails(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
            MyLog.i("[Lc]::Theme", "初始化当前正在使用的主题！");
            ThemeDetail selectedThemeDetail = this.localDataSource.getSelectedThemeDetail();
            if (selectedThemeDetail != null) {
                anonymousClass1.label = 1;
                if (updateUsingThemeDetail(selectedThemeDetail, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final void parseUserUsingTheme(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(json, this, null));
    }

    public final Flow<List<ThemeDetail>> reqThemesAsFlow() {
        final Flow flow = FlowKt.flow(new AnonymousClass1(null));
        return FlowKt.flowOn(new Flow<List<? extends ThemeDetail>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final ThemeRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository$reqThemesAsFlow$$inlined$map$1$2", f = "ThemeRepository.kt", i = {}, l = {237}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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

                public AnonymousClass2(FlowCollector flowCollector, ThemeRepository themeRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = themeRepository;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    List<ThemeDetail> jsonToList;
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
                        LResponse lResponse = (LResponse) obj;
                        if (lResponse.isSuccessful()) {
                            jsonToList = JsonUtil.parseJsonToList(lResponse.getResponseBody(), ThemeDetail.class);
                            this.this$0.localDataSource.deleteAllThemeDetails();
                            ThemeDataSource.Local local = this.this$0.localDataSource;
                            Intrinsics.checkNotNullExpressionValue(jsonToList, "themeDetails");
                            local.saveThemeDetails(jsonToList);
                        } else {
                            MyLog.w("[Lc]::Theme", "获取服务端主题列表错误，加载本地缓存数据！");
                            jsonToList = this.this$0.localDataSource.getThemeDetails();
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(jsonToList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
            public Object collect(FlowCollector<? super List<? extends ThemeDetail>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
    }

    public final Flow<Pair<Boolean, String>> reqUpdateThemeIdAsFlow(final ThemeDetail themeDetail) {
        Intrinsics.checkNotNullParameter(themeDetail, "themeDetail");
        final Flow flow = FlowKt.flow(new AnonymousClass1(themeDetail, null));
        return FlowKt.m2971catch(FlowKt.flowOn(new Flow<Pair<? extends Boolean, ? extends String>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final ThemeDetail $themeDetail$inlined;
                final FlowCollector $this_unsafeFlow;
                final ThemeRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.ThemeRepository$reqUpdateThemeIdAsFlow$$inlined$map$1$2", f = "ThemeRepository.kt", i = {0, 0, 1, 1}, l = {227, 228, 239}, m = "emit", n = {"this", "errorMsg", "this", "errorMsg"}, s = {"L$0", "L$2", "L$0", "L$2"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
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

                public AnonymousClass2(FlowCollector flowCollector, ThemeRepository themeRepository, ThemeDetail themeDetail) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = themeRepository;
                    this.$themeDetail$inlined = themeDetail;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    boolean zIsSuccessful;
                    String strPrintError;
                    AnonymousClass2<T> anonymousClass2;
                    AnonymousClass2<T> anonymousClass22;
                    FlowCollector flowCollector2;
                    Pair pair;
                    boolean zBooleanValue;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object objWaitForThemeBgFinish = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(objWaitForThemeBgFinish);
                        flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        zIsSuccessful = lResponse.isSuccessful();
                        strPrintError = lResponse.printError();
                        if (!zIsSuccessful) {
                            anonymousClass2 = this;
                            MyLog.i("[Lc]::Theme", '[' + anonymousClass2.$themeDetail$inlined.getName() + ',' + anonymousClass2.$themeDetail$inlined.getId() + "]用户皮肤更新完成！" + zIsSuccessful);
                            pair = new Pair(Boxing.boxBoolean(zIsSuccessful), strPrintError);
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 3;
                            if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        ThemeRepository themeRepository = this.this$0;
                        ThemeDetail themeDetail = this.$themeDetail$inlined;
                        anonymousClass1.L$0 = this;
                        anonymousClass1.L$1 = flowCollector;
                        anonymousClass1.L$2 = strPrintError;
                        anonymousClass1.label = 1;
                        if (themeRepository.changeUsingThemeDetail(themeDetail, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anonymousClass22 = this;
                        flowCollector2 = flowCollector;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(objWaitForThemeBgFinish);
                                return Unit.INSTANCE;
                            }
                            strPrintError = (String) anonymousClass1.L$2;
                            flowCollector2 = (FlowCollector) anonymousClass1.L$1;
                            anonymousClass2 = (AnonymousClass2) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objWaitForThemeBgFinish);
                            zBooleanValue = ((Boolean) objWaitForThemeBgFinish).booleanValue();
                            if (!zBooleanValue) {
                                strPrintError = "主题背景下载失败！";
                            }
                            FlowCollector flowCollector3 = flowCollector2;
                            zIsSuccessful = zBooleanValue;
                            flowCollector = flowCollector3;
                            MyLog.i("[Lc]::Theme", '[' + anonymousClass2.$themeDetail$inlined.getName() + ',' + anonymousClass2.$themeDetail$inlined.getId() + "]用户皮肤更新完成！" + zIsSuccessful);
                            pair = new Pair(Boxing.boxBoolean(zIsSuccessful), strPrintError);
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 3;
                            if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        strPrintError = (String) anonymousClass1.L$2;
                        flowCollector2 = (FlowCollector) anonymousClass1.L$1;
                        anonymousClass22 = (AnonymousClass2) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWaitForThemeBgFinish);
                    }
                    ThemeRepository themeRepository2 = anonymousClass22.this$0;
                    anonymousClass1.L$0 = anonymousClass22;
                    anonymousClass1.L$1 = flowCollector2;
                    anonymousClass1.L$2 = strPrintError;
                    anonymousClass1.label = 2;
                    objWaitForThemeBgFinish = themeRepository2.waitForThemeBgFinish(anonymousClass1);
                    if (objWaitForThemeBgFinish == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass2 = anonymousClass22;
                    zBooleanValue = ((Boolean) objWaitForThemeBgFinish).booleanValue();
                    if (!zBooleanValue) {
                    }
                    FlowCollector flowCollector32 = flowCollector2;
                    zIsSuccessful = zBooleanValue;
                    flowCollector = flowCollector32;
                    MyLog.i("[Lc]::Theme", '[' + anonymousClass2.$themeDetail$inlined.getName() + ',' + anonymousClass2.$themeDetail$inlined.getId() + "]用户皮肤更新完成！" + zIsSuccessful);
                    pair = new Pair(Boxing.boxBoolean(zIsSuccessful), strPrintError);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                    if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super Pair<? extends Boolean, ? extends String>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this, themeDetail), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher()), new AnonymousClass3(null));
    }

    public final Flow<BitmapDrawable> usingCommonBgAsFlow() {
        return INSTANCE.getUsingCommonBg();
    }

    public final Flow<BitmapDrawable> usingDesktopBgAsFlow() {
        return INSTANCE.getUsingDesktopBg();
    }

    public final Flow<BitmapDrawable> usingDesktopBgZjyAsFlow() {
        return INSTANCE.getUsingDesktopBgZjy();
    }

    public final ThemeDetail usingThemeDetail() {
        List<T> replayCache = INSTANCE.getUsingThemeDetail().getReplayCache();
        List<T> list = replayCache;
        return list == null || list.isEmpty() ? (ThemeDetail) null : (ThemeDetail) replayCache.get(0);
    }

    public final Flow<ThemeDetail> usingThemeDetailAsFlow() {
        return INSTANCE.getUsingThemeDetail();
    }

    public final Flow<BitmapDrawable> usingUserCenterBgAsFlow() {
        return INSTANCE.getUsingUserCenterBg();
    }
}
