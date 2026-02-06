package com.xuehai.launcher.user.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xh.xhcore.common.util.XhSecretKeyUtils;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.model.AppUpdateModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.utils.SafeCheckUtils;
import com.xuehai.launcher.component.widget.verify.ActivationCodeDialog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.manager.CheckSpecialPermissionViewModel;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.UserLoginActBinding;
import com.xuehai.launcher.user.device.DeviceInfoActivity;
import com.xuehai.launcher.user.utils.LogoWidget;
import com.xuehai.system.mdm.MdmRouter;
import com.xuehai.system.mdm.ZTYLoginStatus;
import java.util.Arrays;
import java.util.LinkedHashMap;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\bH\u0014J\b\u0010\u001a\u001a\u00020\bH\u0014J\"\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010 \u001a\u00020\u0015H\u0014J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0015H\u0014J\b\u0010&\u001a\u00020\u0015H\u0014R\u001c\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/xuehai/launcher/user/login/LoginActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "appSettingsPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "canDeleteSecretFile", "", "specialPermissionViewModel", "Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;", "getSpecialPermissionViewModel", "()Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;", "specialPermissionViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/xuehai/launcher/user/login/LoginViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/login/LoginViewModel;", "viewModel$delegate", "checkFloatWindowPermission", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "isFullScreen", "isLayoutFullScreen", "onActivityResult", "requestCode", "", "resultCode", "data", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onResume", "onStop", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final ActivityResultLauncher<Intent> appSettingsPermissionLauncher;
    private boolean canDeleteSecretFile;

    private final Lazy specialPermissionViewModel;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginActivity$checkFloatWindowPermission$1", f = "LoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LoginActivity.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CheckSpecialPermissionViewModel specialPermissionViewModel = LoginActivity.this.getSpecialPermissionViewModel();
            LoginActivity loginActivity = LoginActivity.this;
            specialPermissionViewModel.supportCheckFloatWindowPermission(loginActivity, new LoginActivity$checkFloatWindowPermission$1$result$1(coroutineScope, loginActivity));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginActivity$init$15", f = "LoginActivity.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass15 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final UserLoginActBinding $dataBinding;
        int label;

        AnonymousClass15(UserLoginActBinding userLoginActBinding, Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
            this.$dataBinding = userLoginActBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginActivity.this.new AnonymousClass15(this.$dataBinding, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass15) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<NetworkType> networkType = LoginActivity.this.getViewModel().getNetworkType();
                final UserLoginActBinding userLoginActBinding = this.$dataBinding;
                final LoginActivity loginActivity = LoginActivity.this;
                this.label = 1;
                if (networkType.collect(new FlowCollector() {
                    public final Object emit(NetworkType networkType2, Continuation<? super Unit> continuation) {
                        if (networkType2.isDisable() || !networkType2.getAuthState()) {
                            userLoginActBinding.loginWifiTv.setTextColor(ContextCompat.getColor(loginActivity, R.color.text_red));
                        } else {
                            userLoginActBinding.loginWifiTv.setTextColor(ContextCompat.getColor(loginActivity, R.color.text_light));
                        }
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((NetworkType) obj2, (Continuation<? super Unit>) continuation);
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

    public LoginActivity() {
        final LoginActivity loginActivity = this;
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
                return loginActivity;
            }
        }, Reflection.getOrCreateKotlinClass(LoginViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = loginActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = loginActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.specialPermissionViewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return loginActivity;
            }
        }, Reflection.getOrCreateKotlinClass(CheckSpecialPermissionViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = loginActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = loginActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
        this.canDeleteSecretFile = true;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() {
            @Override
            public final void onActivityResult(Object obj) {
                LoginActivity.m1332appSettingsPermissionLauncher$lambda8(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…)\n            }\n        }");
        this.appSettingsPermissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    private static final void m1332appSettingsPermissionLauncher$lambda8(LoginActivity loginActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        if (XXPermissionsExtKt.hasFloatWindowPermission((Activity) loginActivity)) {
            loginActivity.getSpecialPermissionViewModel().onGrantComplete();
            loginActivity.showToast("悬浮窗权限已授权成功");
        } else {
            loginActivity.getSpecialPermissionViewModel().onDenied();
            loginActivity.showToast("未授予悬浮窗权限！");
        }
    }

    private final void checkFloatWindowPermission() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    private final CheckSpecialPermissionViewModel getSpecialPermissionViewModel() {
        return (CheckSpecialPermissionViewModel) this.specialPermissionViewModel.getValue();
    }

    private final LoginViewModel getViewModel() {
        return (LoginViewModel) this.viewModel.getValue();
    }

    private static final boolean m1333init$lambda0(LoginActivity loginActivity, View view) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "重置网络", 0, 2, null), null, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                PolicyManager.getWifiPolicyProxy().resetNetworkSetting();
            }
        }, 1, null), null, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
            }
        }, 1, null).cancelable(true), loginActivity, null, 2, null).show();
        return true;
    }

    private static final void m1334init$lambda1(LoginActivity loginActivity, View view) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        loginActivity.getViewModel().a();
    }

    private static final void m1335init$lambda2(LoginActivity loginActivity, View view) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        loginActivity.getViewModel().b();
    }

    private static final void m1336init$lambda3(LoginActivity loginActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        ActivationCodeDialog activationCodeDialog = new ActivationCodeDialog();
        FragmentManager supportFragmentManager = loginActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "this.supportFragmentManager");
        activationCodeDialog.show(supportFragmentManager);
    }

    private static final void m1337init$lambda4(LoginActivity loginActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        loginActivity.checkFloatWindowPermission();
    }

    private static final void m1338init$lambda5(UserLoginActBinding userLoginActBinding, final LoginActivity loginActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        if (!Intrinsics.areEqual((Object) bool, (Object) true)) {
            userLoginActBinding.loginUserAgreementTv.setOnClickListener(null);
            userLoginActBinding.loginUserAgreementTv.setVisibility(4);
        } else {
            userLoginActBinding.loginUserAgreementTv.setVisibility(0);
            TextView textView = userLoginActBinding.loginUserAgreementTv;
            Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.loginUserAgreementTv");
            ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                    this.this$0.getViewModel().showUserAgreement();
                }
            });
        }
    }

    private static final void m1339init$lambda6(LoginActivity loginActivity, Void r1) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        new MdmRouter().initGuideView(loginActivity);
    }

    private static final void m1340init$lambda7(LoginActivity loginActivity, Void r1) {
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        new MdmRouter().initSafeView(loginActivity);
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
        ModelFactory.getMdmModel().initMdmRules();
        final UserLoginActBinding userLoginActBinding = (UserLoginActBinding) DataBindingUtil.setContentView(this, R.layout.user_login_act);
        AppUpdateModel appUpdateModel = ModelFactory.getAppUpdateModel();
        String str = XhApplication.sPackageName;
        Intrinsics.checkNotNullExpressionValue(str, "sPackageName");
        AppConfig appConfig = appUpdateModel.getAppConfig(str);
        LogoWidget logoWidget = LogoWidget.INSTANCE;
        ImageView imageView = userLoginActBinding.loginLogoIv;
        Intrinsics.checkNotNullExpressionValue(imageView, "dataBinding.loginLogoIv");
        logoWidget.addClearListener(imageView, appConfig != null && appConfig.clearDataEnable());
        if (Permission.isDebugMode()) {
            userLoginActBinding.loginDebugBtn.setVisibility(0);
            userLoginActBinding.loginDebugBtn.setText(Configuration.getEnvironmentDesc$default(0, 1, null));
            TextView textView = userLoginActBinding.loginDebugBtn;
            Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.loginDebugBtn");
            ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                    Postcard.navigate$default(ZRouter.build("/app/config"), LoginActivity.this, 0, null, 6, null);
                    LoginActivity.this.finish();
                }
            });
            userLoginActBinding.loginSwitchLineBtn.setVisibility(0);
            TextView textView2 = userLoginActBinding.loginSwitchLineBtn;
            Intrinsics.checkNotNullExpressionValue(textView2, "dataBinding.loginSwitchLineBtn");
            ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                    Postcard.navigate$default(ZRouter.build("/app/network/lines"), LoginActivity.this, 0, null, 6, null);
                }
            });
        }
        TextView textView3 = userLoginActBinding.loginVersionTv;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("版本号: " + ClientConfig.INSTANCE.getAppVersion(), Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        textView3.setText(str2);
        TextView textView4 = userLoginActBinding.loginVersionTv;
        Intrinsics.checkNotNullExpressionValue(textView4, "dataBinding.loginVersionTv");
        ViewExtKt.onClick(textView4, new Function1<View, Unit>() {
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
                BuryDetail.onClick("10014");
                LoginActivity.this.startActivity(new Intent(LoginActivity.this, (Class<?>) DeviceInfoActivity.class));
            }
        });
        if (SpecialApp.isUseXhSettings()) {
            View view = userLoginActBinding.loginDivider4;
            Intrinsics.checkNotNullExpressionValue(view, "dataBinding.loginDivider4");
            ViewExtKt.visible(view);
            TextView textView5 = userLoginActBinding.loginSettingsTv;
            Intrinsics.checkNotNullExpressionValue(textView5, "dataBinding.loginSettingsTv");
            ViewExtKt.visible(textView5);
            TextView textView6 = userLoginActBinding.loginSettingsTv;
            Intrinsics.checkNotNullExpressionValue(textView6, "dataBinding.loginSettingsTv");
            ViewExtKt.onClick(textView6, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view2) {
                    invoke2(view2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "it");
                    LoginActivity.this.getViewModel().startSettings();
                }
            });
        } else {
            TextView textView7 = userLoginActBinding.loginSettingsTv;
            Intrinsics.checkNotNullExpressionValue(textView7, "dataBinding.loginSettingsTv");
            ViewExtKt.gone(textView7);
            View view2 = userLoginActBinding.loginDivider4;
            Intrinsics.checkNotNullExpressionValue(view2, "dataBinding.loginDivider4");
            ViewExtKt.gone(view2);
        }
        TextView textView8 = userLoginActBinding.loginNetCheckTv;
        Intrinsics.checkNotNullExpressionValue(textView8, "dataBinding.loginNetCheckTv");
        ViewExtKt.onClick(textView8, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view3) {
                invoke2(view3);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view3) {
                Intrinsics.checkNotNullParameter(view3, "it");
                LoginActivity.this.getViewModel().startNetCheck();
            }
        });
        userLoginActBinding.loginWifiTv.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view3) {
                return LoginActivity.m1333init$lambda0(this.f$0, view3);
            }
        });
        TextView textView9 = userLoginActBinding.loginWifiTv;
        Intrinsics.checkNotNullExpressionValue(textView9, "dataBinding.loginWifiTv");
        ViewExtKt.onClick(textView9, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view3) {
                invoke2(view3);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view3) {
                Intrinsics.checkNotNullParameter(view3, "it");
                LoginActivity.this.getViewModel().selectWifi();
            }
        });
        userLoginActBinding.loginAView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                LoginActivity.m1334init$lambda1(this.f$0, view3);
            }
        });
        userLoginActBinding.loginBView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                LoginActivity.m1335init$lambda2(this.f$0, view3);
            }
        });
        AppCompatActivityExtKt.replaceFragmentInActivity(this, R.id.loginInputLayout, new LoginModeFragment());
        LoginActivity loginActivity = this;
        getViewModel().getShowVerifyDeviceDialog().observe(loginActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginActivity.m1336init$lambda3(this.f$0, (Unit) obj);
            }
        });
        getViewModel().getShowSpecialPermission().observe(loginActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginActivity.m1337init$lambda4(this.f$0, (Unit) obj);
            }
        });
        getViewModel().getUserAgreementVisible().observe(loginActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginActivity.m1338init$lambda5(userLoginActBinding, this, (Boolean) obj);
            }
        });
        getViewModel().getActiveAdmin().observe(loginActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginActivity.m1339init$lambda6(this.f$0, (Void) obj);
            }
        });
        getViewModel().getSkipToMdmVerify().observe(loginActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                LoginActivity.m1340init$lambda7(this.f$0, (Void) obj);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(loginActivity), null, null, new AnonymousClass15(userLoginActBinding, null), 3, null);
        getViewModel().loadLocalCache();
        getViewModel().clearBlackApp();
        SafeCheckUtils.INSTANCE.check();
        if (CheckSpecialPermissionViewModel.INSTANCE.checkFloatWindowPermission(this)) {
            return;
        }
        checkFloatWindowPermission();
    }

    @Override
    protected boolean isFullScreen() {
        return true;
    }

    @Override
    protected boolean isLayoutFullScreen() {
        return true;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.canDeleteSecretFile = false;
        MyLog.i("[Lc]::", "LoginActivity onActivityResult: " + requestCode + ' ' + resultCode);
        getViewModel().onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        getSpecialPermissionViewModel().stop();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    @Override
    protected void onResume() {
        super.onResume();
        MyLog.i("LoginActivity", "isStudent=" + SessionData.isStudent() + ",isStudentLauncher=" + SessionData.isStudentLauncher() + ",is2B=" + ClientConfig.is2B() + ",isZtyLogin=" + ZTYLoginStatus.INSTANCE.isZTYLogin());
        if (!DeviceSupportCompat.INSTANCE.isLenovoSupportDevice() && SessionData.isStudentLauncher() && ClientConfig.is2B()) {
            MyLog.w("LoginActivity", "wipeRecentTasks");
            ModelFactory.getMdmModel().wipeRecentTasks();
        }
        if (this.canDeleteSecretFile) {
            XhSecretKeyUtils.deleteSecretFile();
            this.canDeleteSecretFile = false;
        }
        if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            return;
        }
        PolicyManager.getApplicationPolicyProxy().setDisableApplication("com.samsung.android.MtpApplication");
    }

    @Override
    protected void onStop() {
        super.onStop();
        this.canDeleteSecretFile = SessionData.isHomeActivityTop();
    }
}
