package com.xuehai.launcher.user.login;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.model.LoginSdkModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.adapter.LoginModelAdapter;
import com.xuehai.launcher.user.databinding.UserLoginModeFragBinding;
import com.xuehai.launcher.user.login.StuLoginViewModel;
import com.zaze.utils.DisplayUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/user/login/LoginModeFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "dataBinding", "Lcom/xuehai/launcher/user/databinding/UserLoginModeFragBinding;", "loginViewModel", "Lcom/xuehai/launcher/user/login/LoginViewModel;", "getLoginViewModel", "()Lcom/xuehai/launcher/user/login/LoginViewModel;", "loginViewModel$delegate", "Lkotlin/Lazy;", "scrollerPosition", "", "loadLoginModes", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginModeFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserLoginModeFragBinding dataBinding;

    private final Lazy loginViewModel;
    private int scrollerPosition;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginModeFragment$onViewCreated$5", f = "LoginModeFragment.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/common/network/NetworkType;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginModeFragment$onViewCreated$5$1", f = "LoginModeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<NetworkType, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;
            final LoginModeFragment this$0;

            AnonymousClass1(LoginModeFragment loginModeFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = loginModeFragment;
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override
            public final Object invoke(NetworkType networkType, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(networkType, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (((NetworkType) this.L$0).getIsAvailable()) {
                    this.this$0.getLoginViewModel().syncLoginModes();
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginModeFragment.this.new AnonymousClass5(continuation);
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
                this.label = 1;
                if (FlowKt.collectLatest(NetworkUtil.INSTANCE.getNetworkType(), new AnonymousClass1(LoginModeFragment.this, null), this) == coroutine_suspended) {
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

    public LoginModeFragment() {
        final LoginModeFragment loginModeFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return loginModeFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.loginViewModel = FragmentExtKt.createMyViewModelLazy(loginModeFragment, function0, Reflection.getOrCreateKotlinClass(LoginViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = loginModeFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = loginModeFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final LoginViewModel getLoginViewModel() {
        return (LoginViewModel) this.loginViewModel.getValue();
    }

    private final void loadLoginModes() {
        getLoginViewModel().loadLoginModes(Boolean.valueOf(ModelFactory.getSystemModel().getSysAuthority().getLoginTypeFlags().contains(15)));
    }

    private static final void m1359onViewCreated$lambda0(LoginModeFragment loginModeFragment, LoginMode loginMode) {
        Intrinsics.checkNotNullParameter(loginModeFragment, "this$0");
        if (loginMode == null || loginMode.getFragment() == null) {
            return;
        }
        FragmentTransaction customAnimations = loginModeFragment.getChildFragmentManager().beginTransaction().setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        int i = R.id.loginModeContentLayout;
        Fragment fragment = loginMode.getFragment();
        Intrinsics.checkNotNull(fragment);
        customAnimations.replace(i, fragment).commitAllowingStateLoss();
    }

    private static final void m1360onViewCreated$lambda5(final LoginModeFragment loginModeFragment, final List list) {
        Intrinsics.checkNotNullParameter(loginModeFragment, "this$0");
        UserLoginModeFragBinding userLoginModeFragBinding = null;
        if (list == null || list.size() <= 1) {
            UserLoginModeFragBinding userLoginModeFragBinding2 = loginModeFragment.dataBinding;
            if (userLoginModeFragBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            } else {
                userLoginModeFragBinding = userLoginModeFragBinding2;
            }
            NoScrollRecyclerView noScrollRecyclerView = userLoginModeFragBinding.loginModeSwitchView;
            Intrinsics.checkNotNullExpressionValue(noScrollRecyclerView, "dataBinding.loginModeSwitchView");
            ViewExtKt.showView(noScrollRecyclerView, false);
            return;
        }
        UserLoginModeFragBinding userLoginModeFragBinding3 = loginModeFragment.dataBinding;
        if (userLoginModeFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginModeFragBinding3 = null;
        }
        NoScrollRecyclerView noScrollRecyclerView2 = userLoginModeFragBinding3.loginModeSwitchView;
        Intrinsics.checkNotNullExpressionValue(noScrollRecyclerView2, "dataBinding.loginModeSwitchView");
        ViewExtKt.showView(noScrollRecyclerView2, true);
        UserLoginModeFragBinding userLoginModeFragBinding4 = loginModeFragment.dataBinding;
        if (userLoginModeFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginModeFragBinding4 = null;
        }
        final NoScrollRecyclerView noScrollRecyclerView3 = userLoginModeFragBinding4.loginModeSwitchView;
        Intrinsics.checkNotNullExpressionValue(noScrollRecyclerView3, "dataBinding.loginModeSwitchView");
        ViewGroup.LayoutParams layoutParams = noScrollRecyclerView3.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        layoutParams.width = (int) (DisplayUtil.pxFromDp$default(88.0f, null, 2, null) * RangesKt.coerceAtLeast(list.size() - 1, 0));
        Context contextRequireContext = loginModeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        LoginModelAdapter loginModelAdapter = new LoginModelAdapter(contextRequireContext, list);
        loginModelAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(View view, Object obj, int i) {
                LoginModeFragment.m1361onViewCreated$lambda5$lambda3$lambda2(this.f$0, view, (LoginMode) obj, i);
            }
        });
        noScrollRecyclerView3.setAdapter(loginModelAdapter);
        noScrollRecyclerView3.post(new Runnable() {
            @Override
            public final void run() {
                LoginModeFragment.m1363onViewCreated$lambda5$lambda4(this.f$0, noScrollRecyclerView3, list);
            }
        });
    }

    private static final void m1361onViewCreated$lambda5$lambda3$lambda2(final LoginModeFragment loginModeFragment, View view, LoginMode loginMode, int i) {
        Intrinsics.checkNotNullParameter(loginModeFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(loginMode, "value");
        if (loginMode.getLoginType() == 15) {
            ModelFactory.getLoginSdkModel().toLoginTY(loginModeFragment.getActivity(), new LoginSdkModel.OnTYLoginCallback() {
                @Override
                public final void onSuccess(String str, String str2) {
                    LoginModeFragment.m1362onViewCreated$lambda5$lambda3$lambda2$lambda1(this.f$0, str, str2);
                }
            });
        } else {
            loginModeFragment.getLoginViewModel().switchLoginMode(loginMode, i);
        }
    }

    private static final void m1362onViewCreated$lambda5$lambda3$lambda2$lambda1(LoginModeFragment loginModeFragment, String str, String str2) {
        Intrinsics.checkNotNullParameter(loginModeFragment, "this$0");
        LoginViewModel loginViewModel = loginModeFragment.getLoginViewModel();
        LoginRequest.Companion companion = LoginRequest.INSTANCE;
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        loginViewModel.login(companion.tianYiLogin(str, str2, deviceId));
    }

    private static final void m1363onViewCreated$lambda5$lambda4(LoginModeFragment loginModeFragment, NoScrollRecyclerView noScrollRecyclerView, List list) {
        Intrinsics.checkNotNullParameter(loginModeFragment, "this$0");
        Intrinsics.checkNotNullParameter(noScrollRecyclerView, "$recyclerView");
        loginModeFragment.scrollerPosition = 0;
        noScrollRecyclerView.smoothScrollToPosition(list.size() - 1);
    }

    private static final void m1364onViewCreated$lambda7(LoginModeFragment loginModeFragment, StuLoginViewModel.RefreshStatus refreshStatus) {
        Intrinsics.checkNotNullParameter(loginModeFragment, "this$0");
        if (refreshStatus == StuLoginViewModel.RefreshStatus.Succeed) {
            loginModeFragment.loadLoginModes();
        }
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        UserLoginModeFragBinding userLoginModeFragBindingInflate = UserLoginModeFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(userLoginModeFragBindingInflate, "inflate(inflater, container, false)");
        this.dataBinding = userLoginModeFragBindingInflate;
        if (userLoginModeFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginModeFragBindingInflate = null;
        }
        View root = userLoginModeFragBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "dataBinding.root");
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getLoginViewModel().getLatelyLoginModelData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginModeFragment.m1359onViewCreated$lambda0(this.f$0, (LoginMode) obj);
            }
        });
        getLoginViewModel().getLoginModesData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginModeFragment.m1360onViewCreated$lambda5(this.f$0, (List) obj);
            }
        });
        UserLoginModeFragBinding userLoginModeFragBinding = this.dataBinding;
        if (userLoginModeFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            userLoginModeFragBinding = null;
        }
        NoScrollRecyclerView noScrollRecyclerView = userLoginModeFragBinding.loginModeSwitchView;
        final Context contextRequireContext = requireContext();
        noScrollRecyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext) {
            @Override
            public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                final Context context = recyclerView.getContext();
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) {
                    @Override
                    protected int calculateTimeForScrolling(int dx) {
                        return 100;
                    }
                };
                linearSmoothScroller.setTargetPosition(position);
                startSmoothScroll(linearSmoothScroller);
            }
        });
        noScrollRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                int childCount = recyclerView.getChildCount() - 1;
                if (newState != 0 || this.this$0.scrollerPosition == childCount) {
                    return;
                }
                this.this$0.scrollerPosition = childCount;
                recyclerView.smoothScrollToPosition(childCount);
            }
        });
        getLoginViewModel().getRefreshStatus().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginModeFragment.m1364onViewCreated$lambda7(this.f$0, (StuLoginViewModel.RefreshStatus) obj);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass5(null), 3, null);
        loadLoginModes();
        getLoginViewModel().syncLoginModes();
    }
}
