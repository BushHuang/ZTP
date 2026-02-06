package com.xuehai.launcher.common.base;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.xh.xhcore.common.config.DensityAdaptationMode;
import com.xh.xhcore.common.config.XHAppConfigProxy;
import com.xh.xhcore.common.util.ClearTextHoverCache;
import com.xh.xhcore.common.util.DensityUtil;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.common.widget.dialog.CustomDialogFragment;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.common.widget.loading.LoadingDialog;
import com.xuehai.launcher.common.widget.loading.LoadingView;
import com.xuehai.launcher.component.receiver.SystemReceiver;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.spring.SpringLabel;
import com.xuehai.launcher.data.spring.SpringLabelManager;
import com.xuehai.launcher.data.util.DialogUtil;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.holder.SpringLabelDialogViewHolder;
import com.xuehai.launcher.theme.ThemeUtils;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\f\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u000fJ\b\u0010\u001a\u001a\u00020\u000fH\u0014J\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\b\u0001\u0010\u0019\u001a\u00020\u000f¢\u0006\u0002\u0010\u001eJ\u0012\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010!H&J\b\u0010\"\u001a\u00020\u0012H\u0014J\b\u0010#\u001a\u00020$H\u0014J\b\u0010%\u001a\u00020$H\u0014J\b\u0010&\u001a\u00020$H\u0014J&\u0010'\u001a\u00020\u00122\f\u0010(\u001a\b\u0018\u00010)R\u00020*2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020$H\u0014J\u0010\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/H\u0016J\u0012\u00100\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u00101\u001a\u00020\u0012H\u0014J\b\u00102\u001a\u00020\u0012H\u0016J\u0010\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020$H\u0016J\u0015\u00105\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u00010$¢\u0006\u0002\u00107J\u0012\u00105\u001a\u00020\u00122\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001dJ\u0010\u00109\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010:\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000fJ\u0010\u0010:\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010\u001dJ\b\u0010<\u001a\u00020$H\u0014J\b\u0010=\u001a\u00020>H\u0014J\b\u0010?\u001a\u00020\u000fH\u0014J\b\u0010@\u001a\u00020$H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006A"}, d2 = {"Lcom/xuehai/launcher/common/base/AbsActivity;", "Lcom/xuehai/launcher/common/base/AbsPermissionActivity;", "()V", "loadingDialog", "Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;", "getLoadingDialog", "()Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;", "loadingDialog$delegate", "Lkotlin/Lazy;", "loadingDialogDelegate", "Lkotlin/Lazy;", "systemReceiver", "com/xuehai/launcher/common/base/AbsActivity$systemReceiver$1", "Lcom/xuehai/launcher/common/base/AbsActivity$systemReceiver$1;", "themeResId", "", "Ljava/lang/Integer;", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "checkSpringLabel", "createLoadingView", "Lcom/xuehai/launcher/common/widget/loading/LoadingView;", "getDimen", "resId", "getNavBarColor", "getStringArray", "", "", "(I)[Ljava/lang/String;", "init", "savedInstanceState", "Landroid/os/Bundle;", "initDensityAdaptation", "isFullScreen", "", "isLayoutFullScreen", "isLightStatusBar", "onApplyThemeResource", "theme", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "resid", "first", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "onDestroy", "onHomeKeyDown", "onWindowFocusChanged", "hasFocus", "progress", "isShow", "(Ljava/lang/Boolean;)V", "message", "showCustomDialog", "showToast", "content", "springLabelFlag", "springLabelTimeLillis", "", "statusBarColor", "useEventBus", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AbsActivity extends AbsPermissionActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy loadingDialog;
    private final Lazy<LoadingDialog> loadingDialogDelegate;
    private final AbsActivity$systemReceiver$1 systemReceiver;
    private Integer themeResId;

    public AbsActivity() {
        Lazy<LoadingDialog> lazy = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<LoadingDialog>() {
            {
                super(0);
            }

            @Override
            public final LoadingDialog invoke() {
                AbsActivity absActivity = this.this$0;
                return new LoadingDialog(absActivity, absActivity.createLoadingView());
            }
        });
        this.loadingDialogDelegate = lazy;
        this.loadingDialog = lazy;
        this.systemReceiver = new SystemReceiver() {
            @Override
            public void onHomeKeyDown() {
                if (BaseApplication.INSTANCE.getInstance().isOnTop() && ClientConfig.is2C() && SessionData.isLogin()) {
                    this.this$0.onHomeKeyDown();
                }
            }
        };
    }

    private static final void m498checkSpringLabel$lambda1(SpringLabel springLabel, AbsActivity absActivity) {
        Intrinsics.checkNotNullParameter(absActivity, "this$0");
        DialogProvider.Builder builderTag = new DialogProvider.Builder().tag("springLabel");
        CustomDialogFragment customDialogFragmentBuild = builderTag.build(new SpringLabelDialogViewHolder(builderTag, springLabel, null, 4, null));
        FragmentManager supportFragmentManager = absActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        customDialogFragmentBuild.show(supportFragmentManager);
    }

    private final LoadingDialog getLoadingDialog() {
        return (LoadingDialog) this.loadingDialog.getValue();
    }

    private static final void m500onCreate$lambda0(AbsActivity absActivity, int i) {
        Intrinsics.checkNotNullParameter(absActivity, "this$0");
        if (i == 0) {
            AppCompatActivityExtKt.setImmersionOnWindowFocusChanged(absActivity, absActivity.isFullScreen(), absActivity.isLayoutFullScreen(), true);
        }
    }

    public static void progress$default(AbsActivity absActivity, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: progress");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        absActivity.progress(str);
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
    protected void attachBaseContext(Context newBase) {
        Unit unit;
        if (newBase != null) {
            super.attachBaseContext(ViewPumpContextWrapper.INSTANCE.wrap(newBase));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.attachBaseContext(newBase);
        }
    }

    protected final void checkSpringLabel() {
        long jCurrentTimeMillis;
        final SpringLabel springLabel;
        if (!SessionData.isStu2C() || (springLabel = SpringLabel.INSTANCE.getSpringLabel((jCurrentTimeMillis = System.currentTimeMillis()))) == null || SpringLabelManager.INSTANCE.isHasSpringLabel(jCurrentTimeMillis)) {
            return;
        }
        SpringLabelManager.saveToLocal(springLabel, springLabelFlag());
        ThreadPlugins.runInUIThread(new Runnable() {
            @Override
            public final void run() {
                AbsActivity.m498checkSpringLabel$lambda1(springLabel, this);
            }
        }, 500L);
    }

    public LoadingView createLoadingView() {
        LoadingView loadingViewCreateHorizontalLoading = LoadingView.INSTANCE.createHorizontalLoading(this);
        loadingViewCreateHorizontalLoading.setTextColor(ContextCompat.getColor(loadingViewCreateHorizontalLoading.getContext(), R.color.white));
        return loadingViewCreateHorizontalLoading;
    }

    public final int getDimen(int resId) {
        return getResources().getDimensionPixelSize(resId);
    }

    protected int getNavBarColor() {
        return -1;
    }

    public final String[] getStringArray(int resId) throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(resId);
        Intrinsics.checkNotNullExpressionValue(stringArray, "this.resources.getStringArray(resId)");
        return stringArray;
    }

    public abstract void init(Bundle savedInstanceState);

    protected void initDensityAdaptation() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (XHAppConfigProxy.getInstance().getDensityConfigBuilder().getDensityAdaptationMode() == DensityAdaptationMode.ADAPTATION_MODE_WIDTH) {
            DensityUtil.setDefault(this);
        }
    }

    protected boolean isFullScreen() {
        return false;
    }

    protected boolean isLayoutFullScreen() {
        return false;
    }

    protected boolean isLightStatusBar() {
        int color = ContextCompat.getColor(this, statusBarColor());
        return ((double) 1) - ((((((double) Color.red(color)) * 0.2126d) + (((double) Color.green(color)) * 0.7152d)) + (((double) Color.blue(color)) * 0.0722d)) / ((double) 255)) < 0.3d || ((double) Color.alpha(color)) < 76.5d;
    }

    @Override
    protected void onApplyThemeResource(Resources.Theme theme, int resid, boolean first) {
        View decorView;
        super.onApplyThemeResource(theme, resid, first);
        if (first) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                Window window = getWindow();
                ThemeUtils.INSTANCE.refreshView((window == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewById(16908290), resid);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        DensityUtil.onActivityConfigChange(this);
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super.onCreate(savedInstanceState);
        if (useEventBus()) {
            EventBus.getDefault().register(this);
        }
        initDensityAdaptation();
        init(savedInstanceState);
        AppCompatActivityExtKt.setImmersion(this, isFullScreen(), isLayoutFullScreen(), isLightStatusBar(), statusBarColor(), getNavBarColor());
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            @Override
            public final void onSystemUiVisibilityChange(int i) {
                AbsActivity.m500onCreate$lambda0(this.f$0, i);
            }
        });
        register(this);
    }

    @Override
    protected void onDestroy() {
        unregisterReceiver(this);
        if (this.loadingDialogDelegate.isInitialized()) {
            getLoadingDialog().dismiss();
        }
        ClearTextHoverCache.clearTextHoverCache();
        if (useEventBus()) {
            EventBus.getDefault().unregister(this);
        }
        super.onDestroy();
    }

    public void onHomeKeyDown() {
        finish();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        AppCompatActivityExtKt.setImmersionOnWindowFocusChanged(this, isFullScreen(), isLayoutFullScreen(), hasFocus);
    }

    public final void progress(Boolean isShow) {
        progress((isShow == null || !isShow.booleanValue()) ? null : "加载中");
    }

    public final void progress(String message) {
        if (message == null) {
            getLoadingDialog().dismiss();
        } else {
            getLoadingDialog().setText(message).show();
        }
    }

    public final void showCustomDialog(String message) {
        DialogUtil.showCallBackDialog(this, XHStringUtil.null2Length0(message), "确定", null);
    }

    public final void showToast(int resId) {
        showToast(getString(resId));
    }

    public final void showToast(String content) {
        String str = content;
        if (str == null || str.length() == 0) {
            return;
        }
        CustomToast.showToast(content);
    }

    protected boolean springLabelFlag() {
        return true;
    }

    protected long springLabelTimeLillis() {
        return System.currentTimeMillis();
    }

    protected int statusBarColor() {
        return R.color.dark_blue;
    }

    public boolean useEventBus() {
        return false;
    }
}
