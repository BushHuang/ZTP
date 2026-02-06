package com.xuehai.launcher.application.applock.unlock;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.event.ScreenOffEvent;
import com.xuehai.launcher.common.model.AppLockModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0006\u0010\u0013\u001a\u00020\u000eJ\b\u0010\u0014\u001a\u00020\u000eH\u0002J\"\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0014J\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\b\u0010 \u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/OutAppLockPasswordActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "latelyOpen", "", "toPackageName", "", "viewModel", "Lcom/xuehai/launcher/application/applock/unlock/AppLockPasswordViewModel;", "analysisIntent", "", "intent", "Landroid/content/Intent;", "flowSuccess", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initStatus", "initView", "initViewModel", "onActivityResult", "requestCode", "", "resultCode", "data", "onBackPressed", "onDestroy", "onNewIntent", "screenOff", "screenOffEvent", "Lcom/xuehai/launcher/common/event/ScreenOffEvent;", "toLauncher", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OutAppLockPasswordActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private long latelyOpen;
    private String toPackageName;
    private AppLockPasswordViewModel viewModel;

    private final boolean analysisIntent(Intent intent) {
        BuryDetail.onClick("10035");
        String stringExtra = intent.getStringExtra("android.intent.extra.PACKAGE_NAME");
        boolean z = Intrinsics.areEqual(stringExtra, this.toPackageName) && System.currentTimeMillis() - this.latelyOpen < 10000;
        this.latelyOpen = System.currentTimeMillis();
        this.toPackageName = stringExtra;
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        appLockPasswordViewModel.setObjectiveType(5);
        MyLog.d("[Lc]::App", "外部跳转应用锁解锁页：packageName = " + this.toPackageName);
        return z;
    }

    private final void flowSuccess() {
        ApplicationManager.startXueHaiApp(this, "", this.toPackageName);
        finish();
    }

    private final void initStatus() {
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        appLockPasswordViewModel.initStatus();
    }

    private final void initViewModel() {
        AppLockPasswordViewModel appLockPasswordViewModel = (AppLockPasswordViewModel) ViewModelFactoryKt.obtainViewModel(this, AppLockPasswordViewModel.class);
        appLockPasswordViewModel.isFinish().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                OutAppLockPasswordActivity.m353initViewModel$lambda1$lambda0(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = appLockPasswordViewModel;
    }

    private static final void m353initViewModel$lambda1$lambda0(OutAppLockPasswordActivity outAppLockPasswordActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(outAppLockPasswordActivity, "this$0");
        AppLockModel appLockModel = ModelFactory.getAppLockModel();
        String str = outAppLockPasswordActivity.toPackageName;
        Intrinsics.checkNotNull(str);
        if (appLockModel.getAppLockedAlwaysStatus(str)) {
            AppLockModel appLockModel2 = ModelFactory.getAppLockModel();
            String str2 = outAppLockPasswordActivity.toPackageName;
            Intrinsics.checkNotNull(str2);
            appLockModel2.refreshAppLockAlwaysStatus(false, str2);
        } else {
            ModelFactory.getAppLockModel().refreshGlobalAppLockStatus(false);
        }
        outAppLockPasswordActivity.flowSuccess();
    }

    private final void toLauncher() {
        Postcard postcard = new Postcard("/app/welcome");
        postcard.setAction("com.xh.zhitongyun.launcher");
        Postcard.navigate$default(postcard, this, 0, null, 6, null);
        finish();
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
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        analysisIntent(intent);
        setContentView(R.layout.activity_app_lock_password);
        EventBus.getDefault().register(this);
        initView();
        initStatus();
    }

    public final void initView() {
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setVisibility(8);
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
        BuryDetail.onClick("10036");
        toLauncher();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null || analysisIntent(intent)) {
            return;
        }
        initStatus();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void screenOff(ScreenOffEvent screenOffEvent) {
        Intrinsics.checkNotNullParameter(screenOffEvent, "screenOffEvent");
        AppLockPasswordViewModel appLockPasswordViewModel = this.viewModel;
        if (appLockPasswordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appLockPasswordViewModel = null;
        }
        if (appLockPasswordViewModel.getObjectiveType() == 5) {
            initStatus();
        }
    }
}
