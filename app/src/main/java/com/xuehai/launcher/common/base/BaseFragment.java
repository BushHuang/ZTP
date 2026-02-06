package com.xuehai.launcher.common.base;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import butterknife.ButterKnife;
import com.xh.xhcore.common.base.XhBaseFragment;
import com.xh.xhcore.common.base.XhBasePresenter;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.common.widget.HeadWidget;
import com.xuehai.launcher.common.widget.loading.LoadingDialog;
import com.xuehai.launcher.data.util.ActivityUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0014J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0017H\u0016J&\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u0017H\u0016J\b\u0010,\u001a\u00020\u0017H\u0016J\u001a\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010/\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0012\u0010/\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u00010 H\u0016J!\u00101\u001a\u00020\u00172\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f\"\u00020 H\u0016¢\u0006\u0002\u00103J\u0010\u00101\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u00104\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0012\u00104\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010 H\u0016J\u001c\u00106\u001a\u00020\u00172\n\u00107\u001a\u0006\u0012\u0002\b\u0003082\u0006\u00109\u001a\u00020\bH\u0016R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/common/base/BaseFragment;", "V", "P", "Lcom/xh/xhcore/common/base/XhBasePresenter;", "Lcom/xh/xhcore/common/base/XhBaseFragment;", "Lcom/xuehai/launcher/common/base/BaseView;", "()V", "isNeedHeadView", "", "()Z", "loadingWidget", "Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;", "getLoadingWidget", "()Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;", "setLoadingWidget", "(Lcom/xuehai/launcher/common/widget/loading/LoadingDialog;)V", "mHeadWidget", "Lcom/xuehai/launcher/common/widget/HeadWidget;", "getMHeadWidget", "()Lcom/xuehai/launcher/common/widget/HeadWidget;", "setMHeadWidget", "(Lcom/xuehai/launcher/common/widget/HeadWidget;)V", "finish", "", "getBundleData", "getContextCompat", "Landroid/content/Context;", "getDimen", "", "resId", "getStringArray", "", "", "(I)[Ljava/lang/String;", "hideProgress", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onDestroyView", "onViewCreated", "view", "showError", "message", "showProgress", "args", "([Ljava/lang/String;)V", "showToast", "content", "startAct", "cls", "Ljava/lang/Class;", "isFinish", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseFragment<V, P extends XhBasePresenter<V>> extends XhBaseFragment<V, P> implements BaseView {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private LoadingDialog loadingWidget;
    private HeadWidget mHeadWidget;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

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
    public void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override
    protected void getBundleData() {
    }

    @Override
    public Context getContextCompat() {
        return getContext();
    }

    @Override
    public int getDimen(int resId) {
        return getResources().getDimensionPixelSize(resId);
    }

    public final LoadingDialog getLoadingWidget() {
        return this.loadingWidget;
    }

    public final HeadWidget getMHeadWidget() {
        return this.mHeadWidget;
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

    protected boolean isNeedHeadView() {
        return true;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.mRootView == null || container == null) {
            if (isNeedHeadView()) {
                HeadWidget headWidget = new HeadWidget(getActivity(), layoutId());
                this.mHeadWidget = headWidget;
                Intrinsics.checkNotNull(headWidget);
                this.mRootView = headWidget.getContentView();
            } else {
                this.mRootView = inflater.inflate(layoutId(), container, false);
            }
            ButterKnife.bind(this, this.mRootView);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                this.loadingWidget = new LoadingDialog(activity, null, 2, null);
            }
        } else {
            container.removeView(this.mRootView);
        }
        this.presenter.attach(this);
        return this.mRootView;
    }

    @Override
    public void onDestroy() {
        LoadingDialog loadingDialog = this.loadingWidget;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        super.onDestroy();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        this.presenter.detach();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    public final void setLoadingWidget(LoadingDialog loadingDialog) {
        this.loadingWidget = loadingDialog;
    }

    public final void setMHeadWidget(HeadWidget headWidget) {
        this.mHeadWidget = headWidget;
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
        Intrinsics.checkNotNullExpressionValue(string, "getString(resId)");
        showProgress(string);
    }

    @Override
    public void showProgress(String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        super.showProgress(new String[0]);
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
        ActivityUtil.startActivity(getActivity(), cls, isFinish);
    }
}
