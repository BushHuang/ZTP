package com.xuehai.launcher.application.applock.unlock;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.applock.findpassword.VerifyFindPasswordAnswerActivity;
import com.xuehai.launcher.application.applock.unlock.UnlockView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/AppLockPasswordFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "viewModel", "Lcom/xuehai/launcher/application/applock/unlock/AppLockPasswordViewModel;", "forgetPasswordBury", "", "initView", "initViewModel", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setPasswordStatus", "toFindPasswordActivity", "verifyPasswordStatus", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockPasswordFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private AppLockPasswordViewModel viewModel;

    private final void forgetPasswordBury() {
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        AppLockPasswordViewModel appLockPasswordViewModel2 = null;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        if (appLockPasswordViewModel.getObjectiveType() == 2) {
            BuryDetail.onClick("10028");
            return;
        }
        AppLockPasswordViewModel appLockPasswordViewModel3 = this.viewModel;
        if (appLockPasswordViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            appLockPasswordViewModel2 = appLockPasswordViewModel3;
        }
        if (appLockPasswordViewModel2.getObjectiveType() == 5) {
            BuryDetail.onClick("10037");
        }
    }

    private final void initView() {
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).setPasswordInputListener(new UnlockView.OnInputListener() {
            @Override
            public void onFinishInput(String str) {
                Intrinsics.checkNotNullParameter(str, "str");
                AppLockPasswordViewModel appLockPasswordViewModel = AppLockPasswordFragment.this.viewModel;
                if (appLockPasswordViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    appLockPasswordViewModel = null;
                }
                appLockPasswordViewModel.inputFinish(str);
                ((UnlockView) AppLockPasswordFragment.this._$_findCachedViewById(R.id.unlockView)).clearPassword();
            }

            @Override
            public void onStartInput(String str) {
                Intrinsics.checkNotNullParameter(str, "str");
                AppLockPasswordViewModel appLockPasswordViewModel = AppLockPasswordFragment.this.viewModel;
                if (appLockPasswordViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    appLockPasswordViewModel = null;
                }
                LiveDataExtKt.set(appLockPasswordViewModel.getErrorText(), "");
            }
        });
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).setOnForgetPasswordClickListener(new Function1<View, Unit>() {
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
                AppLockPasswordFragment.this.toFindPasswordActivity();
            }
        });
    }

    private final void initViewModel() {
        AppLockPasswordViewModel appLockPasswordViewModel = (AppLockPasswordViewModel) ViewModelFactoryKt.obtainViewModel(this, AppLockPasswordViewModel.class);
        appLockPasswordViewModel.getHintText().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockPasswordFragment.m349initViewModel$lambda5$lambda0(this.f$0, (String) obj);
            }
        });
        appLockPasswordViewModel.getErrorText().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockPasswordFragment.m350initViewModel$lambda5$lambda1(this.f$0, (String) obj);
            }
        });
        appLockPasswordViewModel.getCurrentStatus().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockPasswordFragment.m351initViewModel$lambda5$lambda2(this.f$0, (Integer) obj);
            }
        });
        appLockPasswordViewModel.getNeedVerifyAgain().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockPasswordFragment.m352initViewModel$lambda5$lambda4(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = appLockPasswordViewModel;
    }

    private static final void m349initViewModel$lambda5$lambda0(AppLockPasswordFragment appLockPasswordFragment, String str) {
        Intrinsics.checkNotNullParameter(appLockPasswordFragment, "this$0");
        ((UnlockView) appLockPasswordFragment._$_findCachedViewById(R.id.unlockView)).setHintText(str);
    }

    private static final void m350initViewModel$lambda5$lambda1(AppLockPasswordFragment appLockPasswordFragment, String str) {
        Intrinsics.checkNotNullParameter(appLockPasswordFragment, "this$0");
        ((UnlockView) appLockPasswordFragment._$_findCachedViewById(R.id.unlockView)).setErrorText(str);
    }

    private static final void m351initViewModel$lambda5$lambda2(AppLockPasswordFragment appLockPasswordFragment, Integer num) {
        Intrinsics.checkNotNullParameter(appLockPasswordFragment, "this$0");
        if (num != null && num.intValue() == 1) {
            appLockPasswordFragment.verifyPasswordStatus();
        } else if (num != null && num.intValue() == 2) {
            appLockPasswordFragment.setPasswordStatus();
        }
    }

    private static final void m352initViewModel$lambda5$lambda4(AppLockPasswordFragment appLockPasswordFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(appLockPasswordFragment, "this$0");
        Intrinsics.checkNotNullExpressionValue(bool, "it");
        if (bool.booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putInt("verify_type", 1);
            Postcard postcardBuild = ZRouter.build("/application/applock/verifyUser");
            postcardBuild.setExtras(bundle);
            postcardBuild.setFinish(true);
            Postcard.navigate$default(postcardBuild, appLockPasswordFragment.getActivity(), 0, null, 6, null);
        }
    }

    private final void setPasswordStatus() {
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).hideForgetPassword();
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).clearPassword();
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).setHintText("设置解锁密码");
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).setErrorText("");
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        appLockPasswordViewModel.setFirstInput(null);
    }

    private final void toFindPasswordActivity() {
        forgetPasswordBury();
        if (!SessionData.isLogin()) {
            showToast(R.string.app_current_not_login_please_login);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivityForResult(new Intent(getContext(), (Class<?>) VerifyFindPasswordAnswerActivity.class), 10001);
        }
    }

    private final void verifyPasswordStatus() {
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        AppLockPasswordViewModel appLockPasswordViewModel2 = null;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        if (appLockPasswordViewModel.getObjectiveType() == 2) {
            ((UnlockView) _$_findCachedViewById(R.id.unlockView)).showForgetPassword();
        } else {
            AppLockPasswordViewModel appLockPasswordViewModel3 = this.viewModel;
            if (appLockPasswordViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                appLockPasswordViewModel2 = appLockPasswordViewModel3;
            }
            if (appLockPasswordViewModel2.getObjectiveType() != 5) {
                ((UnlockView) _$_findCachedViewById(R.id.unlockView)).hideForgetPassword();
            }
        }
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).clearPassword();
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).setHintText("输入解锁密码");
        ((UnlockView) _$_findCachedViewById(R.id.unlockView)).setErrorText("");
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
        return inflater.inflate(R.layout.fragment_app_lock, container, false);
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
        initViewModel();
        initView();
    }
}
