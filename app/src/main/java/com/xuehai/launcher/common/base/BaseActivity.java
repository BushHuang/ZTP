package com.xuehai.launcher.common.base;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.xh.xhcore.common.base.XhBaseActivity;
import com.xh.xhcore.common.base.XhBasePresenter;
import com.xh.xhcore.common.config.DensityAdaptationMode;
import com.xh.xhcore.common.config.XHAppConfigProxy;
import com.xh.xhcore.common.util.DensityUtil;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.common.widget.HeadWidget;
import com.xuehai.launcher.common.widget.loading.LoadingDialog;
import com.xuehai.launcher.common.widget.loading.LoadingView;
import com.xuehai.launcher.data.util.ActivityUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0014J\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\bH\u0014J\b\u0010%\u001a\u00020\bH\u0014J\u0012\u0010&\u001a\u00020#2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010)\u001a\u00020#H\u0014J\u0006\u0010*\u001a\u00020#J\b\u0010+\u001a\u00020#H\u0014J\u0010\u0010,\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0012\u0010,\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010 H\u0016J!\u0010.\u001a\u00020#2\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f\"\u00020 H\u0016¢\u0006\u0002\u00100J\u0010\u0010.\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0010\u00101\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0012\u00101\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u00010 H\u0016J\u001c\u00103\u001a\u00020#2\n\u00104\u001a\u0006\u0012\u0002\b\u0003052\u0006\u00106\u001a\u00020\bH\u0016R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u00067"}, d2 = {"Lcom/xuehai/launcher/common/base/BaseActivity;", "V", "P", "Lcom/xh/xhcore/common/base/XhBasePresenter;", "Lcom/xh/xhcore/common/base/XhBaseActivity;", "Lcom/xuehai/launcher/common/base/BaseView;", "()V", "isNeedHeadView", "", "()Z", "loadingWidget", "Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;", "getLoadingWidget", "()Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;", "setLoadingWidget", "(Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;)V", "mHeadWidget", "Lcom/xuehai/launcher/common/widget/HeadWidget;", "getMHeadWidget", "()Lcom/xuehai/launcher/common/widget/HeadWidget;", "setMHeadWidget", "(Lcom/xuehai/launcher/common/widget/HeadWidget;)V", "createLoadingView", "Lcom/xuehai/launcher/common/widget/loading/LoadingView;", "getContextCompat", "Landroid/content/Context;", "getDimen", "", "resId", "getStatusBarColor", "getStringArray", "", "", "(I)[Ljava/lang/String;", "hideProgress", "", "isFullScreen", "isLauncherActivity", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "resetDensityAdaptation", "setXHContentView", "showError", "message", "showProgress", "args", "([Ljava/lang/String;)V", "showToast", "content", "startAct", "cls", "Ljava/lang/Class;", "isFinish", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseActivity<V, P extends XhBasePresenter<V>> extends XhBaseActivity<V, P> implements BaseView {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private LoadingDialog loadingWidget;
    public HeadWidget mHeadWidget;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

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

    public LoadingView createLoadingView() {
        LoadingView loadingViewCreateHorizontalLoading = LoadingView.INSTANCE.createHorizontalLoading(this);
        loadingViewCreateHorizontalLoading.setTextColor(ContextCompat.getColor(loadingViewCreateHorizontalLoading.getContext(), R.color.white));
        return loadingViewCreateHorizontalLoading;
    }

    @Override
    public Context getContextCompat() {
        return this;
    }

    @Override
    public int getDimen(int resId) {
        return getResources().getDimensionPixelSize(resId);
    }

    public final LoadingDialog getLoadingWidget() {
        return this.loadingWidget;
    }

    public final HeadWidget getMHeadWidget() {
        HeadWidget headWidget = this.mHeadWidget;
        if (headWidget != null) {
            return headWidget;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mHeadWidget");
        return null;
    }

    protected int getStatusBarColor() {
        return ContextCompat.getColor(this, R.color.dark_blue);
    }

    @Override
    public String[] getStringArray(int resId) throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(resId);
        Intrinsics.checkNotNullExpressionValue(stringArray, "this.resources.getStringArray(resId)");
        return stringArray;
    }

    @Override
    public void hideProgress() {
        super.hideProgress();
        LoadingDialog loadingDialog = this.loadingWidget;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
    }

    protected boolean isFullScreen() {
        return false;
    }

    @Override
    protected boolean isLauncherActivity() {
        return true;
    }

    protected boolean isNeedHeadView() {
        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT < 21) {
            if (Build.VERSION.SDK_INT >= 19) {
                getWindow().addFlags(67108864);
            }
        } else if (!isFullScreen()) {
            getWindow().setStatusBarColor(getStatusBarColor());
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1280);
            getWindow().setStatusBarColor(0);
        }
    }

    @Override
    protected void onDestroy() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        LoadingDialog loadingDialog = this.loadingWidget;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        this.loadingWidget = null;
        super.onDestroy();
    }

    public final void resetDensityAdaptation() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (XHAppConfigProxy.getInstance().getDensityConfigBuilder().getDensityAdaptationMode() == DensityAdaptationMode.ADAPTATION_MODE_WIDTH) {
            DensityUtil.setDefault(this);
        }
    }

    public final void setLoadingWidget(LoadingDialog loadingDialog) {
        this.loadingWidget = loadingDialog;
    }

    public final void setMHeadWidget(HeadWidget headWidget) {
        Intrinsics.checkNotNullParameter(headWidget, "<set-?>");
        this.mHeadWidget = headWidget;
    }

    @Override
    protected void setXHContentView() {
        this.loadingWidget = new LoadingDialog(this, createLoadingView());
        if (!isNeedHeadView()) {
            super.setXHContentView();
        } else {
            setMHeadWidget(new HeadWidget(this, getLayoutResId()));
            setContentView(getMHeadWidget().getContentView());
        }
    }

    @Override
    public void showError(int resId) {
        showError(getString(resId));
    }

    @Override
    public void showError(String message) {
        CustomToast.showErrorToast(XHStringUtil.null2Length0(message));
    }

    @Override
    public void showProgress(int resId) {
        String string = getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "this.getString(resId)");
        showProgress(string);
    }

    @Override
    public void showProgress(String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        LoadingDialog loadingDialog = this.loadingWidget;
        if (loadingDialog != null) {
            if (!(args.length == 0)) {
                loadingDialog.setText(args[0]);
            }
            loadingDialog.show();
        }
    }

    @Override
    public void showToast(int resId) {
        showToast(getString(resId));
    }

    @Override
    public void showToast(String content) {
        CustomToast.showToast(XHStringUtil.null2Length0(content));
    }

    @Override
    public void startAct(Class<?> cls, boolean isFinish) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        ActivityUtil.startActivity(this, cls, isFinish);
    }
}
