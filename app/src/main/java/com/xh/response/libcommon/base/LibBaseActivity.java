package com.xh.response.libcommon.base;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.alibaba.android.arouter.launcher.ARouter;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.MVVMCommonHelper;
import com.xh.response.libcommon.base.empty.EmptyPresenter;
import com.xh.response.libcommon.base.empty.EmptyView;
import com.xh.response.libcommon.compat.StatusBarCompat;
import com.xh.response.libcommon.dialog.TipDialog;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.helper.ToastHelper;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.response.libcommon.widget.CustomProgressDialog;
import com.xh.xhcore.common.base.XhBaseActivity;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003B\u0005¢\u0006\u0002\u0010\u0006J\r\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0013H\u0014J\b\u0010\u001e\u001a\u00020\u0013H\u0016J%\u0010\u001f\u001a\u00020\u00132\u0016\u0010 \u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\"0!\"\u0004\u0018\u00010\"H\u0016¢\u0006\u0002\u0010#J%\u0010$\u001a\u00020\u00132\u0016\u0010%\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\"0!\"\u0004\u0018\u00010\"H\u0016¢\u0006\u0002\u0010#J\u0012\u0010&\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\"H\u0016J\b\u0010'\u001a\u00020\u0011H\u0016J\b\u0010(\u001a\u00020\u0017H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u00028\u0000X\u0086.¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006)"}, d2 = {"Lcom/xh/response/libcommon/base/LibBaseActivity;", "VM", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "Lcom/xh/xhcore/common/base/XhBaseActivity;", "Lcom/xh/response/libcommon/base/empty/EmptyView;", "Lcom/xh/response/libcommon/base/empty/EmptyPresenter;", "()V", "customProgressDialog", "Lcom/xh/response/libcommon/widget/CustomProgressDialog;", "mViewModel", "getMViewModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "setMViewModel", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;)V", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "createViewModel", "getStatusBarHeight", "", "hideProgress", "", "initPresenter", "initStatusBar", "isARouterInject", "", "isDark", "isInitStatusBar", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "registerLiveData", "requestFailed", "content", "", "", "([Ljava/lang/String;)V", "showProgress", "args", "showToast", "statusBarColor", "useEventBus", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LibBaseActivity<VM extends LibBaseViewModel> extends XhBaseActivity<EmptyView, EmptyPresenter> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private CustomProgressDialog customProgressDialog;
    public VM mViewModel;

    private final VM createViewModel() {
        ViewModel viewModel = ViewModelProviders.of(this).get((Class) CommonExtendKt.getVmClazz(this));
        Intrinsics.checkNotNullExpressionValue(viewModel, "of(this).get(classVm)");
        return (VM) viewModel;
    }

    private static final void m257hideProgress$lambda2(LibBaseActivity libBaseActivity) {
        Intrinsics.checkNotNullParameter(libBaseActivity, "this$0");
        CustomProgressDialog customProgressDialog = libBaseActivity.customProgressDialog;
        if (customProgressDialog != null) {
            try {
                Intrinsics.checkNotNull(customProgressDialog);
                customProgressDialog.dismiss();
                CustomProgressDialog customProgressDialog2 = libBaseActivity.customProgressDialog;
                Intrinsics.checkNotNull(customProgressDialog2);
                customProgressDialog2.hide();
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }

    private static final void m260requestFailed$lambda4(final LibBaseActivity libBaseActivity, String[] strArr) {
        Intrinsics.checkNotNullParameter(libBaseActivity, "this$0");
        Intrinsics.checkNotNullParameter(strArr, "$content");
        TipDialog.show(libBaseActivity, strArr, true, new TipDialog.MessageCallback() {
            @Override
            public final void showMessage(String str) {
                LibBaseActivity.m261requestFailed$lambda4$lambda3(this.f$0, str);
            }
        });
    }

    private static final void m261requestFailed$lambda4$lambda3(LibBaseActivity libBaseActivity, String str) {
        Intrinsics.checkNotNullParameter(libBaseActivity, "this$0");
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        libBaseActivity.showToast(str);
    }

    private static final void m262showProgress$lambda1(LibBaseActivity libBaseActivity, String[] strArr) {
        Intrinsics.checkNotNullParameter(libBaseActivity, "this$0");
        Intrinsics.checkNotNullParameter(strArr, "$args");
        CustomProgressDialog customProgressDialog = libBaseActivity.customProgressDialog;
        if (customProgressDialog != null && customProgressDialog.isShowing()) {
            customProgressDialog.dismiss();
        }
        if (libBaseActivity.customProgressDialog == null) {
            LibBaseActivity libBaseActivity2 = libBaseActivity;
            String str = (String) ArraysKt.firstOrNull(strArr);
            if (str == null) {
                str = "";
            }
            libBaseActivity.customProgressDialog = new CustomProgressDialog(libBaseActivity2, str, R.style.libcommon_Dialog_Fullscreen, R.drawable.loading_48);
        }
        CustomProgressDialog customProgressDialog2 = libBaseActivity.customProgressDialog;
        if (customProgressDialog2 == null) {
            return;
        }
        customProgressDialog2.show();
    }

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

    public final VM getMViewModel() {
        VM vm = this.mViewModel;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public final int getStatusBarHeight() {
        return StatusBarCompat.getStatusBarHeight(this);
    }

    @Override
    public void hideProgress() {
        super.hideProgress();
        runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                LibBaseActivity.m257hideProgress$lambda2(this.f$0);
            }
        });
    }

    @Override
    public EmptyPresenter initPresenter() {
        return new EmptyPresenter();
    }

    public void initStatusBar() {
        LibBaseActivity<VM> libBaseActivity = this;
        StatusBarCompat.setStatusBarColor(libBaseActivity, statusBarColor());
        StatusBarCompat.compatStatusBarColor(libBaseActivity, isDark());
    }

    public boolean isARouterInject() {
        return true;
    }

    public boolean isDark() {
        return true;
    }

    public boolean isInitStatusBar() {
        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setMViewModel(createViewModel());
        if (isARouterInject()) {
            ARouter.getInstance().inject(this);
        }
        super.onCreate(savedInstanceState);
        if (isInitStatusBar()) {
            initStatusBar();
        }
        if (useEventBus()) {
            EventBusUtil.register(this);
        }
        registerLiveData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (useEventBus()) {
            EventBusUtil.unregister(this);
        }
    }

    public void registerLiveData() {
        MVVMCommonHelper.INSTANCE.handleBaseView(this, getMViewModel(), this);
    }

    @Override
    public void requestFailed(final String... content) {
        Intrinsics.checkNotNullParameter(content, "content");
        runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                LibBaseActivity.m260requestFailed$lambda4(this.f$0, content);
            }
        });
    }

    public final void setMViewModel(VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.mViewModel = vm;
    }

    @Override
    public void showProgress(final String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        super.showProgress((String[]) Arrays.copyOf(args, args.length));
        runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                LibBaseActivity.m262showProgress$lambda1(this.f$0, args);
            }
        });
    }

    @Override
    public void showToast(String content) {
        if (content == null) {
            return;
        }
        ToastHelper.showToast$default(content, false, 2, null);
    }

    public int statusBarColor() {
        return -1;
    }

    public boolean useEventBus() {
        return false;
    }
}
