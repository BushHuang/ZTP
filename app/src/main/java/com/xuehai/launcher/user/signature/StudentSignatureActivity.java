package com.xuehai.launcher.user.signature;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.customview.widget.Openable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.ActivityKt;
import androidx.navigation.ui.AppBarConfiguration;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.SignatureActBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/user/signature/StudentSignatureActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "myNavController", "Landroidx/navigation/NavController;", "partsStatus", "", "topLevelDestinationIds", "", "getTopLevelDestinationIds", "()Ljava/util/Set;", "topLevelDestinationIds$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/xuehai/launcher/user/signature/SignatureViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/signature/SignatureViewModel;", "viewModel$delegate", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "onSupportNavigateUp", "statusBarColor", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentSignatureActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private NavController myNavController;
    private int partsStatus;

    private final Lazy topLevelDestinationIds;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.StudentSignatureActivity$init$5", f = "StudentSignatureActivity.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final SignatureActBinding $dataBinding;
        int label;

        AnonymousClass5(SignatureActBinding signatureActBinding, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$dataBinding = signatureActBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StudentSignatureActivity.this.new AnonymousClass5(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Boolean> signIgnoreEnable = StudentSignatureActivity.this.getViewModel().getSignIgnoreEnable();
                final SignatureActBinding signatureActBinding = this.$dataBinding;
                this.label = 1;
                if (signIgnoreEnable.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        TextView textView = signatureActBinding.signatureIgnoreTv;
                        Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.signatureIgnoreTv");
                        ViewExtKt.showView(textView, Boxing.boxBoolean(z));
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
            throw new KotlinNothingValueException();
        }
    }

    public StudentSignatureActivity() {
        final StudentSignatureActivity studentSignatureActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return studentSignatureActivity;
            }
        }, Reflection.getOrCreateKotlinClass(SignatureViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = studentSignatureActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = studentSignatureActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        this.topLevelDestinationIds = LazyKt.lazy(new Function0<Set<? extends Integer>>() {
            @Override
            public final Set<? extends Integer> invoke() {
                return SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R.id.signature_device_info_dest), Integer.valueOf(R.id.signature_finish_dest)});
            }
        });
    }

    private final Set<Integer> getTopLevelDestinationIds() {
        return (Set) this.topLevelDestinationIds.getValue();
    }

    private final SignatureViewModel getViewModel() {
        return (SignatureViewModel) this.viewModel.getValue();
    }

    private static final void m1453init$lambda1(StudentSignatureActivity studentSignatureActivity, SignatureActBinding signatureActBinding, NavController navController, NavDestination navDestination, Bundle bundle) {
        Intrinsics.checkNotNullParameter(studentSignatureActivity, "this$0");
        Intrinsics.checkNotNullParameter(navController, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(navDestination, "destination");
        if (!studentSignatureActivity.getTopLevelDestinationIds().contains(Integer.valueOf(navDestination.getId()))) {
            signatureActBinding.toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        }
        studentSignatureActivity.getViewModel().canIgnore(navDestination.getId() != R.id.signature_finish_dest);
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

    @Override
    public void init(Bundle savedInstanceState) {
        NavController navController;
        final SignatureActBinding signatureActBinding = (SignatureActBinding) DataBindingUtil.setContentView(this, R.layout.signature_act);
        this.partsStatus = getIntent().getIntExtra("partsStatus", 0);
        StudentSignatureActivity studentSignatureActivity = this;
        Toolbar toolbar = signatureActBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "dataBinding.toolbar");
        AppCompatActivityExtKt.setupActionBar(studentSignatureActivity, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
            }
        });
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host);
        if (navHostFragment == null || (navController = navHostFragment.getNavController()) == null) {
            return;
        }
        int i = R.navigation.nav_signature;
        Bundle bundle = new Bundle();
        bundle.putInt("partsStatus", this.partsStatus);
        Unit unit = Unit.INSTANCE;
        navController.setGraph(i, bundle);
        Set<Integer> topLevelDestinationIds = getTopLevelDestinationIds();
        final StudentSignatureActivity$init$$inlined$AppBarConfiguration$default$1 studentSignatureActivity$init$$inlined$AppBarConfiguration$default$1 = new Function0<Boolean>() {
            @Override
            public Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            public final boolean invoke2() {
                return false;
            }
        };
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(topLevelDestinationIds).setOpenableLayout((Openable) null).setFallbackOnNavigateUpListener(new AppBarConfiguration.OnNavigateUpListener() {
            @Override
            public final boolean onNavigateUp() {
                Object objInvoke = studentSignatureActivity$init$$inlined$AppBarConfiguration$default$1.invoke();
                Intrinsics.checkExpressionValueIsNotNull(objInvoke, "invoke(...)");
                return ((Boolean) objInvoke).booleanValue();
            }
        }).build();
        Intrinsics.checkExpressionValueIsNotNull(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        ActivityKt.setupActionBarWithNavController(studentSignatureActivity, navController, appBarConfigurationBuild);
        navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() {
            @Override
            public final void onDestinationChanged(NavController navController2, NavDestination navDestination, Bundle bundle2) {
                StudentSignatureActivity.m1453init$lambda1(this.f$0, signatureActBinding, navController2, navDestination, bundle2);
            }
        });
        this.myNavController = navController;
        TextView textView = signatureActBinding.signatureIgnoreTv;
        Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.signatureIgnoreTv");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xuehai.launcher.user.signature.StudentSignatureActivity$init$4$1", f = "StudentSignatureActivity.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final StudentSignatureActivity this$0;

                AnonymousClass1(StudentSignatureActivity studentSignatureActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = studentSignatureActivity;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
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
                        Flow<Boolean> flowIgnore = this.this$0.getViewModel().ignore();
                        final StudentSignatureActivity studentSignatureActivity = this.this$0;
                        this.label = 1;
                        if (flowIgnore.collect(new FlowCollector() {
                            @Override
                            public Object emit(Object obj2, Continuation continuation) {
                                return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                                if (z) {
                                    studentSignatureActivity.finish();
                                }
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

            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(StudentSignatureActivity.this), null, null, new AnonymousClass1(StudentSignatureActivity.this, null), 3, null);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass5(signatureActBinding, null), 3, null);
        getViewModel().canIgnore(true);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (4 == keyCode) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = this.myNavController;
        return navController != null ? navController.navigateUp() : super.onSupportNavigateUp();
    }

    @Override
    protected int statusBarColor() {
        return R.color.color_white;
    }
}
