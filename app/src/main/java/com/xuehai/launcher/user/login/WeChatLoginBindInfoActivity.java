package com.xuehai.launcher.user.login;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.bumptech.glide.BitmapTypeRequest;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.widget.CircleBitmapDrawable;
import com.xuehai.launcher.common.widget.IntervalButtonWidget;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.widget.verify.ActivationCodeDialog;
import com.xuehai.launcher.data.entity.WeChatBindRequest;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.manager.CheckSpecialPermissionViewModel;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.login.WeChatLoginBindInfoActivity;
import com.xuehai.launcher.user.utils.SoftKeyBoardListener;
import com.xuehai.launcher.user.vm.WeChatLoginBindModel;
import java.util.LinkedHashMap;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\"\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010 \u001a\u00020\u0016H\u0014J\b\u0010!\u001a\u00020\fH\u0014R\u001c\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/user/login/WeChatLoginBindInfoActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "appSettingsPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "intervalButtonWidget", "Lcom/xuehai/launcher/common/widget/IntervalButtonWidget;", "isFirstShow", "", "placeHeight", "", "specialPermissionViewModel", "Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;", "getSpecialPermissionViewModel", "()Lcom/xuehai/launcher/manager/CheckSpecialPermissionViewModel;", "specialPermissionViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/xuehai/launcher/user/vm/WeChatLoginBindModel;", "checkFloatWindowPermission", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initClick", "initViewModel", "onActivityResult", "requestCode", "resultCode", "data", "onDestroy", "statusBarColor", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeChatLoginBindInfoActivity extends AbsActivity {
    private final ActivityResultLauncher<Intent> appSettingsPermissionLauncher;
    private IntervalButtonWidget intervalButtonWidget;
    private int placeHeight;

    private final Lazy specialPermissionViewModel;
    private WeChatLoginBindModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean isFirstShow = true;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.WeChatLoginBindInfoActivity$checkFloatWindowPermission$1", f = "WeChatLoginBindInfoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/content/Intent;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
        static final class C01601 extends Lambda implements Function1<Intent, Unit> {
            final CoroutineScope $$this$launch;
            final WeChatLoginBindInfoActivity this$0;

            C01601(CoroutineScope coroutineScope, WeChatLoginBindInfoActivity weChatLoginBindInfoActivity) {
                super(1);
                this.$$this$launch = coroutineScope;
                this.this$0 = weChatLoginBindInfoActivity;
            }

            private static final void m1381invoke$lambda1(CoroutineScope coroutineScope, WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, Intent intent) {
                Intrinsics.checkNotNullParameter(coroutineScope, "$$this$launch");
                Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    weChatLoginBindInfoActivity.appSettingsPermissionLauncher.launch(intent);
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
                final WeChatLoginBindInfoActivity weChatLoginBindInfoActivity = this.this$0;
                ThreadPlugins.runInUIThread$default(new Runnable() {
                    @Override
                    public final void run() {
                        WeChatLoginBindInfoActivity.AnonymousClass1.C01601.m1381invoke$lambda1(coroutineScope, weChatLoginBindInfoActivity, intent);
                    }
                }, 0L, 2, null);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = WeChatLoginBindInfoActivity.this.new AnonymousClass1(continuation);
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
            CheckSpecialPermissionViewModel specialPermissionViewModel = WeChatLoginBindInfoActivity.this.getSpecialPermissionViewModel();
            WeChatLoginBindInfoActivity weChatLoginBindInfoActivity = WeChatLoginBindInfoActivity.this;
            specialPermissionViewModel.supportCheckFloatWindowPermission(weChatLoginBindInfoActivity, new C01601(coroutineScope, weChatLoginBindInfoActivity));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/xuehai/launcher/user/login/WeChatLoginBindInfoActivity$initClick$7", "Lcom/xuehai/launcher/user/utils/SoftKeyBoardListener$OnSoftKeyBoardChangeListener;", "keyBoardHide", "", "height", "", "keyBoardShow", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass7 implements SoftKeyBoardListener.OnSoftKeyBoardChangeListener {
        AnonymousClass7() {
        }

        private static final void m1382keyBoardHide$lambda1(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity) {
            Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
            ((NestedScrollView) weChatLoginBindInfoActivity._$_findCachedViewById(R.id.scroll_view)).scrollBy(0, 0);
        }

        private static final void m1383keyBoardShow$lambda0(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity) {
            Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
            ((NestedScrollView) weChatLoginBindInfoActivity._$_findCachedViewById(R.id.scroll_view)).scrollBy(0, 220);
        }

        @Override
        public void keyBoardHide(int height) {
            NestedScrollView nestedScrollView = (NestedScrollView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.scroll_view);
            if (nestedScrollView != null) {
                final WeChatLoginBindInfoActivity weChatLoginBindInfoActivity = WeChatLoginBindInfoActivity.this;
                nestedScrollView.post(new Runnable() {
                    @Override
                    public final void run() {
                        WeChatLoginBindInfoActivity.AnonymousClass7.m1382keyBoardHide$lambda1(weChatLoginBindInfoActivity);
                    }
                });
            }
        }

        @Override
        public void keyBoardShow(int height) {
            NestedScrollView nestedScrollView = (NestedScrollView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.scroll_view);
            if (nestedScrollView != null) {
                final WeChatLoginBindInfoActivity weChatLoginBindInfoActivity = WeChatLoginBindInfoActivity.this;
                nestedScrollView.post(new Runnable() {
                    @Override
                    public final void run() {
                        WeChatLoginBindInfoActivity.AnonymousClass7.m1383keyBoardShow$lambda0(weChatLoginBindInfoActivity);
                    }
                });
            }
        }
    }

    public WeChatLoginBindInfoActivity() {
        final WeChatLoginBindInfoActivity weChatLoginBindInfoActivity = this;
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
                return weChatLoginBindInfoActivity;
            }
        }, Reflection.getOrCreateKotlinClass(CheckSpecialPermissionViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = weChatLoginBindInfoActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = weChatLoginBindInfoActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() {
            @Override
            public final void onActivityResult(Object obj) {
                WeChatLoginBindInfoActivity.m1369appSettingsPermissionLauncher$lambda7(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…)\n            }\n        }");
        this.appSettingsPermissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    private static final void m1369appSettingsPermissionLauncher$lambda7(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
        if (XXPermissionsExtKt.hasFloatWindowPermission((Activity) weChatLoginBindInfoActivity)) {
            weChatLoginBindInfoActivity.getSpecialPermissionViewModel().onGrantComplete();
            weChatLoginBindInfoActivity.showToast("悬浮窗权限已授权成功");
        } else {
            weChatLoginBindInfoActivity.getSpecialPermissionViewModel().onDenied();
            weChatLoginBindInfoActivity.showToast("未授予悬浮窗权限！");
        }
    }

    private final void checkFloatWindowPermission() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    private final CheckSpecialPermissionViewModel getSpecialPermissionViewModel() {
        return (CheckSpecialPermissionViewModel) this.specialPermissionViewModel.getValue();
    }

    private final void initClick() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_change_account);
        if (textView != null) {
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
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_account)).setTextColor(ContextCompat.getColor(WeChatLoginBindInfoActivity.this, R.color.black_dark));
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_phone)).setTextColor(ContextCompat.getColor(WeChatLoginBindInfoActivity.this, R.color.gray));
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_account)).setTypeface(Typeface.defaultFromStyle(1));
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_phone)).setTypeface(Typeface.defaultFromStyle(0));
                    ((LinearLayout) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.ll_account_login)).setVisibility(0);
                    ((LinearLayout) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.ll_phone_login)).setVisibility(8);
                }
            });
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_change_phone);
        if (textView2 != null) {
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
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_account)).setTextColor(ContextCompat.getColor(WeChatLoginBindInfoActivity.this, R.color.gray));
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_phone)).setTextColor(ContextCompat.getColor(WeChatLoginBindInfoActivity.this, R.color.black_dark));
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_account)).setTypeface(Typeface.defaultFromStyle(0));
                    ((TextView) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.tv_change_phone)).setTypeface(Typeface.defaultFromStyle(1));
                    ((LinearLayout) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.ll_account_login)).setVisibility(8);
                    ((LinearLayout) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.ll_phone_login)).setVisibility(0);
                }
            });
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.tv_login_mobile_code);
        if (textView3 != null) {
            ViewExtKt.onClick(textView3, new Function1<View, Unit>() {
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
                    WeChatLoginBindModel weChatLoginBindModel = WeChatLoginBindInfoActivity.this.viewModel;
                    if (weChatLoginBindModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        weChatLoginBindModel = null;
                    }
                    weChatLoginBindModel.sendMobileCode(((EditText) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.et_mobile)).getText().toString());
                }
            });
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.tv_change_account);
        if (textView4 != null) {
            textView4.performClick();
        }
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                ((TextView) this.this$0._$_findCachedViewById(R.id.tv_bind_account)).setEnabled((TextUtils.isEmpty(StringsKt.trim((CharSequence) ((EditText) this.this$0._$_findCachedViewById(R.id.et_account)).getText().toString()).toString()) || TextUtils.isEmpty(StringsKt.trim((CharSequence) ((EditText) this.this$0._$_findCachedViewById(R.id.et_password)).getText().toString()).toString())) ? false : true);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        };
        TextWatcher textWatcher2 = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                TextView textView5;
                ((TextView) this.this$0._$_findCachedViewById(R.id.tv_bind_phone)).setEnabled((TextUtils.isEmpty(StringsKt.trim((CharSequence) ((EditText) this.this$0._$_findCachedViewById(R.id.et_mobile)).getText().toString()).toString()) || TextUtils.isEmpty(StringsKt.trim((CharSequence) ((EditText) this.this$0._$_findCachedViewById(R.id.et_mobile_code)).getText().toString()).toString())) ? false : true);
                IntervalButtonWidget intervalButtonWidget = this.this$0.intervalButtonWidget;
                if (intervalButtonWidget == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("intervalButtonWidget");
                    intervalButtonWidget = null;
                }
                if (intervalButtonWidget.isStart() || (textView5 = (TextView) this.this$0._$_findCachedViewById(R.id.tv_login_mobile_code)) == null) {
                    return;
                }
                textView5.setEnabled(((EditText) this.this$0._$_findCachedViewById(R.id.et_mobile)).getText().toString().length() >= 11);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        };
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.wechat_bind_toolbar);
        if (toolbar != null) {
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
                    WeChatLoginBindInfoActivity.m1370initClick$lambda9$lambda8(this.f$0, view);
                }
            });
        }
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_account);
        if (editText != null) {
            editText.addTextChangedListener(textWatcher);
        }
        EditText editText2 = (EditText) _$_findCachedViewById(R.id.et_password);
        if (editText2 != null) {
            editText2.addTextChangedListener(textWatcher);
        }
        EditText editText3 = (EditText) _$_findCachedViewById(R.id.et_mobile);
        if (editText3 != null) {
            editText3.addTextChangedListener(textWatcher2);
        }
        EditText editText4 = (EditText) _$_findCachedViewById(R.id.et_mobile_code);
        if (editText4 != null) {
            editText4.addTextChangedListener(textWatcher2);
        }
        TextView textView5 = (TextView) _$_findCachedViewById(R.id.tv_bind_account);
        if (textView5 != null) {
            ViewExtKt.onClick(textView5, new Function1<View, Unit>() {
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
                    WeChatLoginBindModel weChatLoginBindModel = WeChatLoginBindInfoActivity.this.viewModel;
                    WeChatLoginBindModel weChatLoginBindModel2 = null;
                    if (weChatLoginBindModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        weChatLoginBindModel = null;
                    }
                    WeChatBindRequest.Companion companion = WeChatBindRequest.INSTANCE;
                    String string = StringsKt.trim((CharSequence) ((EditText) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.et_account)).getText().toString()).toString();
                    WeChatLoginBindModel weChatLoginBindModel3 = WeChatLoginBindInfoActivity.this.viewModel;
                    if (weChatLoginBindModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        weChatLoginBindModel2 = weChatLoginBindModel3;
                    }
                    String authCode = weChatLoginBindModel2.getAuthCode();
                    if (authCode == null) {
                        authCode = "";
                    }
                    String string2 = StringsKt.trim((CharSequence) ((EditText) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.et_password)).getText().toString()).toString();
                    String deviceId = XhApplication.getInstance().getDeviceId();
                    Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
                    String imei = XhApplication.getInstance().getImei();
                    Intrinsics.checkNotNullExpressionValue(imei, "getInstance().imei");
                    weChatLoginBindModel.login(companion.passwordLogin(string, authCode, string2, deviceId, imei));
                }
            });
        }
        TextView textView6 = (TextView) _$_findCachedViewById(R.id.tv_bind_phone);
        if (textView6 != null) {
            ViewExtKt.onClick(textView6, new Function1<View, Unit>() {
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
                    WeChatLoginBindModel weChatLoginBindModel = WeChatLoginBindInfoActivity.this.viewModel;
                    WeChatLoginBindModel weChatLoginBindModel2 = null;
                    if (weChatLoginBindModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        weChatLoginBindModel = null;
                    }
                    WeChatBindRequest.Companion companion = WeChatBindRequest.INSTANCE;
                    String string = StringsKt.trim((CharSequence) ((EditText) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.et_mobile)).getText().toString()).toString();
                    WeChatLoginBindModel weChatLoginBindModel3 = WeChatLoginBindInfoActivity.this.viewModel;
                    if (weChatLoginBindModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        weChatLoginBindModel2 = weChatLoginBindModel3;
                    }
                    String authCode = weChatLoginBindModel2.getAuthCode();
                    if (authCode == null) {
                        authCode = "";
                    }
                    String string2 = StringsKt.trim((CharSequence) ((EditText) WeChatLoginBindInfoActivity.this._$_findCachedViewById(R.id.et_mobile_code)).getText().toString()).toString();
                    String deviceId = XhApplication.getInstance().getDeviceId();
                    Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
                    String imei = XhApplication.getInstance().getImei();
                    Intrinsics.checkNotNullExpressionValue(imei, "getInstance().imei");
                    weChatLoginBindModel.login(companion.phoneLogin(string, authCode, string2, deviceId, imei));
                }
            });
        }
        SoftKeyBoardListener.setListener(this, new AnonymousClass7());
    }

    private static final void m1370initClick$lambda9$lambda8(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, View view) {
        Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
        weChatLoginBindInfoActivity.onBackPressed();
    }

    private final void initViewModel() {
        WeChatLoginBindModel weChatLoginBindModel = (WeChatLoginBindModel) ViewModelFactoryKt.obtainViewModel(this, WeChatLoginBindModel.class);
        weChatLoginBindModel.initExtras(getIntent());
        WeChatLoginBindInfoActivity weChatLoginBindInfoActivity = this;
        weChatLoginBindModel.getStartReqMobileCode().observe(weChatLoginBindInfoActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                WeChatLoginBindInfoActivity.m1371initViewModel$lambda6$lambda1(this.f$0, (Unit) obj);
            }
        });
        weChatLoginBindModel.getShowVerifyDeviceDialog().observe(weChatLoginBindInfoActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                WeChatLoginBindInfoActivity.m1372initViewModel$lambda6$lambda2(this.f$0, (Unit) obj);
            }
        });
        weChatLoginBindModel.getShowSpecialPermission().observe(weChatLoginBindInfoActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                WeChatLoginBindInfoActivity.m1373initViewModel$lambda6$lambda3(this.f$0, (Unit) obj);
            }
        });
        weChatLoginBindModel.getHeadImgUrl().observe(weChatLoginBindInfoActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                WeChatLoginBindInfoActivity.m1374initViewModel$lambda6$lambda4(this.f$0, (String) obj);
            }
        });
        weChatLoginBindModel.getNickName().observe(weChatLoginBindInfoActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                WeChatLoginBindInfoActivity.m1375initViewModel$lambda6$lambda5(this.f$0, (String) obj);
            }
        });
        this.viewModel = weChatLoginBindModel;
    }

    private static final void m1371initViewModel$lambda6$lambda1(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
        IntervalButtonWidget intervalButtonWidget = weChatLoginBindInfoActivity.intervalButtonWidget;
        if (intervalButtonWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intervalButtonWidget");
            intervalButtonWidget = null;
        }
        intervalButtonWidget.start();
    }

    private static final void m1372initViewModel$lambda6$lambda2(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
        ActivationCodeDialog activationCodeDialog = new ActivationCodeDialog();
        FragmentManager supportFragmentManager = weChatLoginBindInfoActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "this.supportFragmentManager");
        activationCodeDialog.show(supportFragmentManager);
    }

    private static final void m1373initViewModel$lambda6$lambda3(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
        weChatLoginBindInfoActivity.checkFloatWindowPermission();
    }

    private static final void m1374initViewModel$lambda6$lambda4(final WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, String str) {
        Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
        Glide.with((FragmentActivity) weChatLoginBindInfoActivity).load(str).asBitmap().into((BitmapTypeRequest<String>) new SimpleTarget<Bitmap>() {
            public void onResourceReady(Bitmap resource, GlideAnimation<? super Bitmap> glideAnimation) {
                ((ImageView) this.this$0._$_findCachedViewById(R.id.iv_wechat_head)).setImageDrawable(new CircleBitmapDrawable(resource));
            }

            @Override
            public void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                onResourceReady((Bitmap) obj, (GlideAnimation<? super Bitmap>) glideAnimation);
            }
        });
    }

    private static final void m1375initViewModel$lambda6$lambda5(WeChatLoginBindInfoActivity weChatLoginBindInfoActivity, String str) {
        Intrinsics.checkNotNullParameter(weChatLoginBindInfoActivity, "this$0");
        ((TextView) weChatLoginBindInfoActivity._$_findCachedViewById(R.id.tv_wechat_name)).setText(str);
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
        setContentView(R.layout.activity_wechat_login_bind_info);
        initViewModel();
        initClick();
        IntervalButtonWidget intervalButtonWidget = new IntervalButtonWidget((TextView) _$_findCachedViewById(R.id.tv_login_mobile_code), "获取验证码");
        intervalButtonWidget.setFormatStr("%s秒后重新发送");
        this.intervalButtonWidget = intervalButtonWidget;
        if (CheckSpecialPermissionViewModel.INSTANCE.checkFloatWindowPermission(this)) {
            return;
        }
        checkFloatWindowPermission();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        WeChatLoginBindModel weChatLoginBindModel = this.viewModel;
        if (weChatLoginBindModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            weChatLoginBindModel = null;
        }
        weChatLoginBindModel.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        getSpecialPermissionViewModel().stop();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
