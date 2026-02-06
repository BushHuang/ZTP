package com.xuehai.launcher.user;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.CameraUtils;
import com.xuehai.launcher.common.util.GalleryUtils;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.user.adapter.ApplicationAdapter;
import com.xuehai.launcher.user.databinding.ActivityApplicationBinding;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/user/ApplicationActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/user/adapter/ApplicationAdapter;", "getAdapter", "()Lcom/xuehai/launcher/user/adapter/ApplicationAdapter;", "setAdapter", "(Lcom/xuehai/launcher/user/adapter/ApplicationAdapter;)V", "dataBinding", "Lcom/xuehai/launcher/user/databinding/ActivityApplicationBinding;", "loadAppJob", "Lkotlinx/coroutines/Job;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "loadApplications", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ApplicationAdapter adapter;
    private ActivityApplicationBinding dataBinding;
    private Job loadAppJob;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.ApplicationActivity$init$2", f = "ApplicationActivity.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ApplicationActivity.this.new AnonymousClass2(continuation);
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
                TraceHelper.beginSection("ApplicationActivity:loadApplications");
                Flow flowLoadApplications = ApplicationActivity.this.loadApplications();
                final ApplicationActivity applicationActivity = ApplicationActivity.this;
                this.label = 1;
                if (flowLoadApplications.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((List<AppShortcut>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<AppShortcut> list, Continuation<? super Unit> continuation) {
                        ApplicationAdapter applicationAdapter = new ApplicationAdapter(applicationActivity, list);
                        ApplicationActivity applicationActivity2 = applicationActivity;
                        ActivityApplicationBinding activityApplicationBinding = applicationActivity2.dataBinding;
                        ActivityApplicationBinding activityApplicationBinding2 = null;
                        if (activityApplicationBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                            activityApplicationBinding = null;
                        }
                        activityApplicationBinding.applicationRv.setLayoutManager(new LinearLayoutManager(applicationActivity2));
                        ActivityApplicationBinding activityApplicationBinding3 = applicationActivity2.dataBinding;
                        if (activityApplicationBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                        } else {
                            activityApplicationBinding2 = activityApplicationBinding3;
                        }
                        activityApplicationBinding2.applicationRv.setAdapter(applicationAdapter);
                        TraceHelper.beginSection("ApplicationActivity:loadApplications");
                        return Unit.INSTANCE;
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

    private static final void m1185init$lambda1$lambda0(ApplicationActivity applicationActivity, View view) {
        Intrinsics.checkNotNullParameter(applicationActivity, "this$0");
        applicationActivity.onBackPressed();
    }

    private final Flow<List<AppShortcut>> loadApplications() {
        final Flow flowFlowOn = FlowKt.flowOn(FlowKt.flowOf(ModelFactory.getAppModel().getAppList()), ThreadPlugins.INSTANCE.getIoDispatcher());
        return new Flow<ArrayList<AppShortcut>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.ApplicationActivity$loadApplications$$inlined$map$1$2", f = "ApplicationActivity.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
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
                        ArrayList arrayList = new ArrayList();
                        for (AppInfo appInfo : (List) obj) {
                            String packageName = appInfo.getPackageName();
                            Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName");
                            if (!Intrinsics.areEqual(packageName, GalleryUtils.INSTANCE.getXhGallery()) ? !(!Intrinsics.areEqual(packageName, CameraUtils.INSTANCE.getXhCamera()) || (packageName = CameraUtils.INSTANCE.searchCamera()) != null) : (packageName = GalleryUtils.INSTANCE.searchGallery()) == null) {
                                packageName = "";
                            }
                            AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
                            Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
                            if (!appShortcut.isInstalled()) {
                                appShortcut.setAppName(appInfo.getShowAppName());
                                appShortcut.setVersionName(appInfo.getVersionName());
                                appShortcut.setVersionCode(appInfo.getVersionCode());
                            }
                            appShortcut.setAppIcon(ApplicationManager.getAppIcon(appInfo.getPackageName(), appInfo.getShowBeautifyIcon()));
                            arrayList.add(appShortcut);
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super ArrayList<AppShortcut>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final ApplicationAdapter getAdapter() {
        return this.adapter;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_application);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.l…out.activity_application)");
        ActivityApplicationBinding activityApplicationBinding = (ActivityApplicationBinding) contentView;
        this.dataBinding = activityApplicationBinding;
        if (activityApplicationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityApplicationBinding = null;
        }
        activityApplicationBinding.applicationToolbarInclude.tvTitle.setText(R.string.title_application);
        ActivityApplicationBinding activityApplicationBinding2 = this.dataBinding;
        if (activityApplicationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityApplicationBinding2 = null;
        }
        Toolbar toolbar = activityApplicationBinding2.applicationToolbarInclude.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "it");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(false);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ApplicationActivity.m1185init$lambda1$lambda0(this.f$0, view);
            }
        });
        Job job = this.loadAppJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loadAppJob = LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new AnonymousClass2(null));
    }

    public final void setAdapter(ApplicationAdapter applicationAdapter) {
        this.adapter = applicationAdapter;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
