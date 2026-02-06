package com.xh.response.libcommon.base;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.MVVMCommonHelper;
import com.xh.response.libcommon.base.empty.EmptyPresenter;
import com.xh.response.libcommon.base.empty.EmptyView;
import com.xh.response.libcommon.dialog.TipDialog;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.helper.ToastHelper;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.response.libcommon.widget.CustomProgressDialog;
import com.xh.xhcore.common.base.XhBaseFragment;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003B\u0005¢\u0006\u0002\u0010\u0006J\r\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u000bJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J%\u0010\u0018\u001a\u00020\u00112\u0016\u0010\u0019\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001b0\u001a\"\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001cJ%\u0010\u001d\u001a\u00020\u00112\u0016\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001b0\u001a\"\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\u0012\u0010\u001f\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u00028\u0000X\u0086.¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006#"}, d2 = {"Lcom/xh/response/libcommon/base/LibBaseFragment;", "VM", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "Lcom/xh/xhcore/common/base/XhBaseFragment;", "Lcom/xh/response/libcommon/base/empty/EmptyView;", "Lcom/xh/response/libcommon/base/empty/EmptyPresenter;", "()V", "customProgressDialog", "Lcom/xh/response/libcommon/widget/CustomProgressDialog;", "mViewModel", "getMViewModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "setMViewModel", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;)V", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "createViewModel", "hideProgress", "", "initPresenter", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "registerLiveData", "requestFailed", "content", "", "", "([Ljava/lang/String;)V", "showProgress", "args", "showToast", "useEventBus", "", "useSameViewModelForAct", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LibBaseFragment<VM extends LibBaseViewModel> extends XhBaseFragment<EmptyView, EmptyPresenter> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private CustomProgressDialog customProgressDialog;
    public VM mViewModel;

    private final VM createViewModel() {
        Class cls = (Class) CommonExtendKt.getVmClazz(this);
        if (useSameViewModelForAct()) {
            ViewModel viewModel = ViewModelProviders.of(requireActivity()).get(cls);
            Intrinsics.checkNotNullExpressionValue(viewModel, "of(requireActivity()).get(classVm)");
            return (VM) viewModel;
        }
        ViewModel viewModel2 = ViewModelProviders.of(this).get(cls);
        Intrinsics.checkNotNullExpressionValue(viewModel2, "of(this).get(classVm)");
        return (VM) viewModel2;
    }

    private static final void m263hideProgress$lambda4$lambda3(LibBaseFragment libBaseFragment) {
        Intrinsics.checkNotNullParameter(libBaseFragment, "this$0");
        CustomProgressDialog customProgressDialog = libBaseFragment.customProgressDialog;
        if (customProgressDialog != null) {
            try {
                Intrinsics.checkNotNull(customProgressDialog);
                customProgressDialog.dismiss();
                CustomProgressDialog customProgressDialog2 = libBaseFragment.customProgressDialog;
                Intrinsics.checkNotNull(customProgressDialog2);
                customProgressDialog2.hide();
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }

    private static final void m264requestFailed$lambda7$lambda6(FragmentActivity fragmentActivity, String[] strArr, final LibBaseFragment libBaseFragment) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "$this_apply");
        Intrinsics.checkNotNullParameter(strArr, "$content");
        Intrinsics.checkNotNullParameter(libBaseFragment, "this$0");
        TipDialog.show(fragmentActivity, strArr, true, new TipDialog.MessageCallback() {
            @Override
            public final void showMessage(String str) {
                LibBaseFragment.m265requestFailed$lambda7$lambda6$lambda5(this.f$0, str);
            }
        });
    }

    private static final void m265requestFailed$lambda7$lambda6$lambda5(LibBaseFragment libBaseFragment, String str) {
        Intrinsics.checkNotNullParameter(libBaseFragment, "this$0");
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        libBaseFragment.showToast(str);
    }

    private static final void m266showProgress$lambda2$lambda1(LibBaseFragment libBaseFragment, FragmentActivity fragmentActivity, String[] strArr) {
        Intrinsics.checkNotNullParameter(libBaseFragment, "this$0");
        Intrinsics.checkNotNullParameter(fragmentActivity, "$this_apply");
        Intrinsics.checkNotNullParameter(strArr, "$args");
        CustomProgressDialog customProgressDialog = libBaseFragment.customProgressDialog;
        if (customProgressDialog != null && customProgressDialog.isShowing()) {
            customProgressDialog.dismiss();
        }
        if (libBaseFragment.customProgressDialog == null) {
            FragmentActivity fragmentActivity2 = fragmentActivity;
            String str = (String) ArraysKt.firstOrNull(strArr);
            if (str == null) {
                str = "";
            }
            libBaseFragment.customProgressDialog = new CustomProgressDialog(fragmentActivity2, str, R.style.libcommon_Dialog_Fullscreen, R.drawable.loading_48);
        }
        CustomProgressDialog customProgressDialog2 = libBaseFragment.customProgressDialog;
        if (customProgressDialog2 == null) {
            return;
        }
        customProgressDialog2.show();
    }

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

    public final VM getMViewModel() {
        VM vm = this.mViewModel;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    @Override
    public void hideProgress() {
        super.hideProgress();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                LibBaseFragment.m263hideProgress$lambda4$lambda3(this.f$0);
            }
        });
    }

    @Override
    public EmptyPresenter initPresenter() {
        return new EmptyPresenter();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        setMViewModel(createViewModel());
        super.onCreate(savedInstanceState);
        if (useEventBus()) {
            EventBusUtil.register(this);
        }
        registerLiveData();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (useEventBus()) {
            EventBusUtil.unregister(this);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void registerLiveData() {
        MVVMCommonHelper.INSTANCE.handleBaseView(this, getMViewModel(), this);
    }

    @Override
    public void requestFailed(final String... content) {
        Intrinsics.checkNotNullParameter(content, "content");
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                LibBaseFragment.m264requestFailed$lambda7$lambda6(activity, content, this);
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
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                LibBaseFragment.m266showProgress$lambda2$lambda1(this.f$0, activity, args);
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

    public boolean useEventBus() {
        return false;
    }

    public boolean useSameViewModelForAct() {
        return false;
    }
}
