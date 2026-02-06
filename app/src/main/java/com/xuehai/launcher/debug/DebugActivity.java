package com.xuehai.launcher.debug;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.model.LoginSdkModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.dialog.CustomDialog;
import com.xuehai.launcher.common.widget.dialog.DialogFactory;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.widget.verify.ActivationCodeDialog;
import com.xuehai.launcher.data.util.CheckDataUtil;
import com.xuehai.launcher.data.util.FormatUtil;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.debug.DebugActivity;
import com.xuehai.launcher.manager.CheckSpecialPermissionViewModel;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.service.upgrade.ReleaseNoteReminder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/debug/DebugActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/debug/DebugAdapter;", "appSettingsPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "debugLog", "Lcom/xuehai/launcher/debug/DebugLog;", "specialPermissionViewModel", "Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;", "getSpecialPermissionViewModel", "()Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;", "specialPermissionViewModel$delegate", "Lkotlin/Lazy;", "storageFullDialog", "Lcom/xuehai/launcher/common/widget/dialog/CustomDialog;", "viewModel", "Lcom/xuehai/launcher/debug/DebugViewModel;", "checkFloatWindowPermission", "", "checkMinSpace", "dispatchTakePictureIntent", "init", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DebugActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private DebugAdapter adapter;
    private final ActivityResultLauncher<Intent> appSettingsPermissionLauncher;
    private final DebugLog debugLog;

    private final Lazy specialPermissionViewModel;
    private CustomDialog storageFullDialog;
    private DebugViewModel viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.debug.DebugActivity$checkFloatWindowPermission$1", f = "DebugActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/content/Intent;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
        static final class C01271 extends Lambda implements Function1<Intent, Unit> {
            final CoroutineScope $$this$launch;
            final DebugActivity this$0;

            C01271(CoroutineScope coroutineScope, DebugActivity debugActivity) {
                super(1);
                this.$$this$launch = coroutineScope;
                this.this$0 = debugActivity;
            }

            private static final void m961invoke$lambda1(CoroutineScope coroutineScope, DebugActivity debugActivity, Intent intent) {
                Intrinsics.checkNotNullParameter(coroutineScope, "$$this$launch");
                Intrinsics.checkNotNullParameter(debugActivity, "this$0");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    debugActivity.appSettingsPermissionLauncher.launch(intent);
                    Result.m1512constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override
            public Unit invoke(Intent intent) {
                invoke2(intent);
                return Unit.INSTANCE;
            }

            public final void invoke2(final Intent intent) {
                final CoroutineScope coroutineScope = this.$$this$launch;
                final DebugActivity debugActivity = this.this$0;
                ThreadPlugins.runInUIThread$default(new Runnable() {
                    @Override
                    public final void run() {
                        DebugActivity.AnonymousClass1.C01271.m961invoke$lambda1(coroutineScope, debugActivity, intent);
                    }
                }, 0L, 2, null);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DebugActivity.this.new AnonymousClass1(continuation);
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
            CheckSpecialPermissionViewModel specialPermissionViewModel = DebugActivity.this.getSpecialPermissionViewModel();
            DebugActivity debugActivity = DebugActivity.this;
            specialPermissionViewModel.forceRequestFloatWindowPermission(debugActivity, new C01271(coroutineScope, debugActivity));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.debug.DebugActivity$init$4", f = "DebugActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugActivity.this.new AnonymousClass4(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DebugViewModel debugViewModel = DebugActivity.this.viewModel;
            if (debugViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                debugViewModel = null;
            }
            debugViewModel.initDebug(DebugActivity.this);
            return Unit.INSTANCE;
        }
    }

    public DebugActivity() {
        final DebugActivity debugActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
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
                return debugActivity;
            }
        }, Reflection.getOrCreateKotlinClass(CheckSpecialPermissionViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = debugActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = debugActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        this.debugLog = new DebugLog();
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() {
            @Override
            public final void onActivityResult(Object obj) {
                DebugActivity.m946appSettingsPermissionLauncher$lambda12(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…)\n            }\n        }");
        this.appSettingsPermissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    private static final void m946appSettingsPermissionLauncher$lambda12(DebugActivity debugActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        if (XXPermissionsExtKt.hasFloatWindowPermission((Activity) debugActivity)) {
            debugActivity.getSpecialPermissionViewModel().onGrantComplete();
            debugActivity.showToast("悬浮窗权限已授权成功");
        } else {
            debugActivity.getSpecialPermissionViewModel().onDenied();
            debugActivity.showToast("未授予悬浮窗权限！");
        }
    }

    private final void checkFloatWindowPermission() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    private final void checkMinSpace() {
        if (!CheckDataUtil.checkSdcardIsFull(new Function0<Long>() {
            @Override
            public final Long invoke() {
                MyLog.i("[Lc]::Debug", "平板最小存储空间检测==>最小设置为" + FormatUtil.toByteUnit$default(53687091200L, 0, 2, null));
                return 53687091200L;
            }
        })) {
            MyLog.i("[Lc]::Debug", "平板最小存储空间检测==>剩下空间足够");
            return;
        }
        MyLog.i("[Lc]::Debug", "平板最小存储空间检测==>剩下空间已小于最小存储空间");
        CustomDialog customDialog = this.storageFullDialog;
        if (customDialog != null) {
            customDialog.show();
            return;
        }
        CustomDialog customDialogBuildCustomDialog$default = DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogFactory.INSTANCE.createStorageFullDialog(), null, new Function1<View, Unit>() {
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
                Postcard.navigate$default(ZRouter.build("/application/storage"), this.this$0, 0, null, 6, null);
            }
        }, 1, null), this, null, 2, null);
        this.storageFullDialog = customDialogBuildCustomDialog$default;
        if (customDialogBuildCustomDialog$default != null) {
            customDialogBuildCustomDialog$default.show();
        }
    }

    private final void dispatchTakePictureIntent() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        ComponentName componentNameResolveActivity = intent.resolveActivity(getPackageManager());
        if (componentNameResolveActivity != null) {
            Intrinsics.checkNotNullExpressionValue(componentNameResolveActivity, "resolveActivity(packageManager)");
            startActivityForResult(intent, 1);
        }
    }

    private final CheckSpecialPermissionViewModel getSpecialPermissionViewModel() {
        return (CheckSpecialPermissionViewModel) this.specialPermissionViewModel.getValue();
    }

    private static final void m947init$lambda10(DebugActivity debugActivity, View view) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        debugActivity.debugLog.clear();
    }

    private static final void m948init$lambda11(DebugActivity debugActivity, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        if (z) {
            ((TextView) debugActivity._$_findCachedViewById(R.id.debugErrorContent)).setVisibility(0);
        } else {
            ((TextView) debugActivity._$_findCachedViewById(R.id.debugErrorContent)).setVisibility(4);
        }
    }

    private static final void m949init$lambda9$lambda1(DebugActivity debugActivity, List list) {
        Unit unit;
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        DebugAdapter debugAdapter = debugActivity.adapter;
        if (debugAdapter != null) {
            debugAdapter.setDataList(list);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            DebugActivity debugActivity2 = debugActivity;
            debugActivity.adapter = new DebugAdapter(debugActivity2, list);
            ((RecyclerView) debugActivity._$_findCachedViewById(R.id.debugRecyclerView)).setLayoutManager(new GridLayoutManager(debugActivity2, 2));
            ((RecyclerView) debugActivity._$_findCachedViewById(R.id.debugRecyclerView)).setAdapter(debugActivity.adapter);
        }
    }

    private static final void m950init$lambda9$lambda2(DebugActivity debugActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        ActivationCodeDialog activationCodeDialog = new ActivationCodeDialog();
        FragmentManager supportFragmentManager = debugActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "this.supportFragmentManager");
        activationCodeDialog.show(supportFragmentManager);
    }

    private static final void m951init$lambda9$lambda4(DebugActivity debugActivity, Object obj) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        ModelFactory.getLoginSdkModel().toLoginTY(debugActivity, new LoginSdkModel.OnTYLoginCallback() {
            @Override
            public final void onSuccess(String str, String str2) {
                DebugActivity.m952init$lambda9$lambda4$lambda3(str, str2);
            }
        });
    }

    private static final void m952init$lambda9$lambda4$lambda3(String str, String str2) {
        Toast.makeText(XhApplication.mContext, "登录成功,code=" + str + ",state=" + str2, 1).show();
    }

    private static final void m953init$lambda9$lambda5(DebugActivity debugActivity, Object obj) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        debugActivity.checkMinSpace();
    }

    private static final void m954init$lambda9$lambda6(DebugActivity debugActivity, Object obj) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        if (Intrinsics.areEqual(obj, (Object) 2)) {
            ReleaseNoteReminder.showVersionHistoryList(debugActivity);
        } else {
            ReleaseNoteReminder.INSTANCE.checkAndShow(debugActivity);
        }
    }

    private static final void m955init$lambda9$lambda7(DebugActivity debugActivity, Object obj) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        debugActivity.dispatchTakePictureIntent();
    }

    private static final void m956init$lambda9$lambda8(DebugActivity debugActivity, Object obj) {
        Intrinsics.checkNotNullParameter(debugActivity, "this$0");
        debugActivity.checkFloatWindowPermission();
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
        setContentView(2131492984);
        this.debugLog.bind((TextView) _$_findCachedViewById(R.id.debugLogContent));
        ((TextView) _$_findCachedViewById(R.id.debugLogContent)).setMovementMethod(ScrollingMovementMethod.getInstance());
        ((TextView) _$_findCachedViewById(R.id.debugErrorContent)).setMovementMethod(ScrollingMovementMethod.getInstance());
        DebugViewModel debugViewModel = (DebugViewModel) ViewModelFactoryKt.obtainViewModel(this, DebugViewModel.class);
        DebugActivity debugActivity = this;
        debugViewModel.getDebugData().observe(debugActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DebugActivity.m949init$lambda9$lambda1(this.f$0, (List) obj);
            }
        });
        debugViewModel.getActivationCodeDialog().observe(debugActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DebugActivity.m950init$lambda9$lambda2(this.f$0, (Unit) obj);
            }
        });
        debugViewModel.getDevelopWuchuang().observe(debugActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DebugActivity.m951init$lambda9$lambda4(this.f$0, obj);
            }
        });
        debugViewModel.getDebugMinSpace().observe(debugActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DebugActivity.m953init$lambda9$lambda5(this.f$0, obj);
            }
        });
        debugViewModel.getDebugReleaseNoteReminder().observe(debugActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DebugActivity.m954init$lambda9$lambda6(this.f$0, obj);
            }
        });
        debugViewModel.getCamera().observe(debugActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DebugActivity.m955init$lambda9$lambda7(this.f$0, obj);
            }
        });
        debugViewModel.getFloatWindowPermission().observe(debugActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DebugActivity.m956init$lambda9$lambda8(this.f$0, obj);
            }
        });
        this.viewModel = debugViewModel;
        ((Button) _$_findCachedViewById(R.id.debugClearBtn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DebugActivity.m947init$lambda10(this.f$0, view);
            }
        });
        ((CheckBox) _$_findCachedViewById(R.id.debugErrorLogBtn)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DebugActivity.m948init$lambda11(this.f$0, compoundButton, z);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(debugActivity), Dispatchers.getDefault(), null, new AnonymousClass4(null), 2, null);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        DebugViewModel debugViewModel = this.viewModel;
        if (debugViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            debugViewModel = null;
        }
        debugViewModel.destroy(this);
        CustomDialog customDialog = this.storageFullDialog;
        if (customDialog != null) {
            customDialog.dismiss();
            this.storageFullDialog = null;
        }
        this.debugLog.unBind();
        DownloadManager.start();
        getSpecialPermissionViewModel().stop();
    }
}
