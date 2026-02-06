package com.xuehai.launcher.application.applock.unlock;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.event.ScreenOffEvent;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\"\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0014J \u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u0010H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/AppLockPasswordActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/application/applock/unlock/AppLockPasswordViewModel;", "analysisIntent", "", "flowSuccess", "init", "savedInstanceState", "Landroid/os/Bundle;", "initStatus", "initView", "initViewModel", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onDestroy", "quitBruy", "type", "status", "isFirstSet", "", "screenOff", "screenOffEvent", "Lcom/xuehai/launcher/common/event/ScreenOffEvent;", "statusBarColor", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockPasswordActivity extends AbsActivity {
    public static final int START_FIND_PASSWORD_PAGE = 10001;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private AppLockPasswordViewModel viewModel;

    private final void analysisIntent() {
        int intExtra = getIntent().getIntExtra("type", -1);
        boolean z = false;
        if (1 <= intExtra && intExtra < 5) {
            z = true;
        }
        if (!z) {
            MyLog.e("[Lc]::App", "缺少必要参数!");
            showToast("缺少必要参数！");
            finish();
        } else {
            AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
            if (appLockPasswordViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                appLockPasswordViewModel = null;
            }
            appLockPasswordViewModel.setObjectiveType(intExtra);
        }
    }

    private final void flowSuccess() {
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        int objectiveType = appLockPasswordViewModel.getObjectiveType();
        if (objectiveType == 1 || objectiveType == 2) {
            Postcard postcardBuild = ZRouter.build("/application/applock/list");
            postcardBuild.setFinish(true);
            Postcard.navigate$default(postcardBuild, this, 0, null, 6, null);
        } else if (objectiveType == 3) {
            finish();
        } else {
            if (objectiveType != 4) {
                return;
            }
            setResult(-1);
            finish();
        }
    }

    private final void initStatus() {
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        appLockPasswordViewModel.initStatus();
    }

    private final void initView() {
        ((TextView) _$_findCachedViewById(R.id.tvCancel)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppLockPasswordActivity.m346initView$lambda0(this.f$0, view);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationIcon((Drawable) null);
    }

    private static final void m346initView$lambda0(AppLockPasswordActivity appLockPasswordActivity, View view) {
        Intrinsics.checkNotNullParameter(appLockPasswordActivity, "this$0");
        appLockPasswordActivity.onBackPressed();
    }

    private final void initViewModel() {
        AppLockPasswordViewModel appLockPasswordViewModel = (AppLockPasswordViewModel) ViewModelFactoryKt.obtainViewModel(this, AppLockPasswordViewModel.class);
        AppLockPasswordActivity appLockPasswordActivity = this;
        appLockPasswordViewModel.isFinish().observe(appLockPasswordActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockPasswordActivity.m347initViewModel$lambda3$lambda1(this.f$0, (Boolean) obj);
            }
        });
        appLockPasswordViewModel.getCurrentStatus().observe(appLockPasswordActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppLockPasswordActivity.m348initViewModel$lambda3$lambda2(this.f$0, (Integer) obj);
            }
        });
        this.viewModel = appLockPasswordViewModel;
    }

    private static final void m347initViewModel$lambda3$lambda1(AppLockPasswordActivity appLockPasswordActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(appLockPasswordActivity, "this$0");
        appLockPasswordActivity.flowSuccess();
    }

    private static final void m348initViewModel$lambda3$lambda2(AppLockPasswordActivity appLockPasswordActivity, Integer num) {
        Intrinsics.checkNotNullParameter(appLockPasswordActivity, "this$0");
        if (num != null && num.intValue() == 1) {
            ((TextView) appLockPasswordActivity._$_findCachedViewById(R.id.tvTitle)).setText("校验密码");
        } else if (num != null && num.intValue() == 2) {
            ((TextView) appLockPasswordActivity._$_findCachedViewById(R.id.tvTitle)).setText("设置密码");
        }
    }

    private final void quitBruy(int type, int status, boolean isFirstSet) {
        if (type == 1) {
            if (status == 2) {
                if (isFirstSet) {
                    BuryDetail.onClick("10058");
                    return;
                } else {
                    BuryDetail.onClick("10061");
                    return;
                }
            }
            return;
        }
        if (type == 2) {
            if (status == 1) {
                BuryDetail.onClick("10052");
                return;
            } else {
                if (status != 2) {
                    return;
                }
                if (isFirstSet) {
                    BuryDetail.onClick("10031");
                    return;
                } else {
                    BuryDetail.onClick("10033");
                    return;
                }
            }
        }
        if (type != 3) {
            if (type == 4 && status == 1) {
                BuryDetail.onClick("10050");
                return;
            }
            return;
        }
        if (status == 1) {
            BuryDetail.onClick("10042");
        } else {
            if (status != 2) {
                return;
            }
            if (isFirstSet) {
                BuryDetail.onClick("10043");
            } else {
                BuryDetail.onClick("10045");
            }
        }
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
        initViewModel();
        analysisIntent();
        setContentView(R.layout.activity_app_lock_password);
        EventBus.getDefault().register(this);
        initView();
        initStatus();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10001 && resultCode == -1) {
            AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
            if (appLockPasswordViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                appLockPasswordViewModel = null;
            }
            LiveDataExtKt.set(appLockPasswordViewModel.getCurrentStatus(), 2);
        }
    }

    @Override
    public void onBackPressed() {
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        AppLockPasswordViewModel appLockPasswordViewModel2 = null;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        int objectiveType = appLockPasswordViewModel.getObjectiveType();
        AppLockPasswordViewModel appLockPasswordViewModel3 = this.viewModel;
        if (appLockPasswordViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel3 = null;
        }
        Integer num = (Integer) LiveDataExtKt.get(appLockPasswordViewModel3.getCurrentStatus());
        int iIntValue = num != null ? num.intValue() : 0;
        AppLockPasswordViewModel appLockPasswordViewModel4 = this.viewModel;
        if (appLockPasswordViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            appLockPasswordViewModel2 = appLockPasswordViewModel4;
        }
        quitBruy(objectiveType, iIntValue, TextUtils.isEmpty(appLockPasswordViewModel2.getFirstInput()));
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void screenOff(ScreenOffEvent screenOffEvent) {
        Intrinsics.checkNotNullParameter(screenOffEvent, "screenOffEvent");
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        AppLockPasswordViewModel appLockPasswordViewModel2 = null;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        int objectiveType = appLockPasswordViewModel.getObjectiveType();
        if (objectiveType == 1) {
            finish();
            return;
        }
        if (objectiveType == 2) {
            AppLockPasswordViewModel appLockPasswordViewModel3 = this.viewModel;
            if (appLockPasswordViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                appLockPasswordViewModel2 = appLockPasswordViewModel3;
            }
            Integer num = (Integer) LiveDataExtKt.get(appLockPasswordViewModel2.getCurrentStatus());
            if (num != null && 2 == num.intValue()) {
                finish();
                return;
            }
            return;
        }
        if (objectiveType == 3) {
            AppLockPasswordViewModel appLockPasswordViewModel4 = this.viewModel;
            if (appLockPasswordViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                appLockPasswordViewModel2 = appLockPasswordViewModel4;
            }
            Integer num2 = (Integer) LiveDataExtKt.get(appLockPasswordViewModel2.getCurrentStatus());
            if (num2 != null && 2 == num2.intValue()) {
                finish();
                return;
            }
            return;
        }
        if (objectiveType != 5) {
            return;
        }
        AppLockPasswordViewModel appLockPasswordViewModel5 = this.viewModel;
        if (appLockPasswordViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel5 = null;
        }
        Integer num3 = (Integer) LiveDataExtKt.get(appLockPasswordViewModel5.getCurrentStatus());
        if (num3 != null && 2 == num3.intValue()) {
            AppLockPasswordViewModel appLockPasswordViewModel6 = this.viewModel;
            if (appLockPasswordViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                appLockPasswordViewModel2 = appLockPasswordViewModel6;
            }
            LiveDataExtKt.set(appLockPasswordViewModel2.getCurrentStatus(), 1);
        }
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
