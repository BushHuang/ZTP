package com.xh.module.taskrewardstu.base.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.MVVMCommonHelper;
import com.xh.response.libcommon.dialog.TipDialog;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.helper.ToastHelper;
import com.xh.response.libcommon.widget.CustomProgressDialog;
import com.xh.xhcore.common.base.IBaseView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\r\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0011J\b\u0010\u0016\u001a\u00020\nH\u0016J\u0012\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016J%\u0010\u001e\u001a\u00020\n2\u0016\u0010\u001f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010!0 \"\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010\"J%\u0010#\u001a\u00020\n2\u0016\u0010$\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010!0 \"\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010\"J\u0012\u0010%\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010!H\u0016J\b\u0010&\u001a\u00020'H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u00028\u0000X\u0086.¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/xh/module/taskrewardstu/base/dialog/BaseDialogWithViewModel;", "VM", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog;", "Lcom/xh/xhcore/common/base/IBaseView;", "()V", "customProgressDialog", "Lcom/xh/response/libcommon/widget/CustomProgressDialog;", "dismissAction", "Lkotlin/Function0;", "", "getDismissAction", "()Lkotlin/jvm/functions/Function0;", "setDismissAction", "(Lkotlin/jvm/functions/Function0;)V", "mViewModel", "getMViewModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "setMViewModel", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;)V", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "createViewModel", "hideProgress", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "registerLiveData", "requestFailed", "content", "", "", "([Ljava/lang/String;)V", "showProgress", "args", "showToast", "useSameViewModelForAct", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseDialogWithViewModel<VM extends LibBaseViewModel> extends BaseDialog implements IBaseView {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private CustomProgressDialog customProgressDialog;
    private Function0<Unit> dismissAction;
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

    private static final void m60hideProgress$lambda7$lambda6$lambda5(BaseDialogWithViewModel baseDialogWithViewModel) {
        Intrinsics.checkNotNullParameter(baseDialogWithViewModel, "this$0");
        CustomProgressDialog customProgressDialog = baseDialogWithViewModel.customProgressDialog;
        if (customProgressDialog == null) {
            return;
        }
        customProgressDialog.dismiss();
        customProgressDialog.hide();
    }

    private static final void m64requestFailed$lambda12$lambda11$lambda10(FragmentActivity fragmentActivity, String[] strArr, final BaseDialogWithViewModel baseDialogWithViewModel) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "$this_apply");
        Intrinsics.checkNotNullParameter(strArr, "$content");
        Intrinsics.checkNotNullParameter(baseDialogWithViewModel, "this$0");
        TipDialog.show(fragmentActivity, strArr, true, new TipDialog.MessageCallback() {
            @Override
            public final void showMessage(String str) {
                BaseDialogWithViewModel.m65requestFailed$lambda12$lambda11$lambda10$lambda9(this.f$0, str);
            }
        });
    }

    private static final void m65requestFailed$lambda12$lambda11$lambda10$lambda9(BaseDialogWithViewModel baseDialogWithViewModel, String str) {
        Intrinsics.checkNotNullParameter(baseDialogWithViewModel, "this$0");
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        baseDialogWithViewModel.showToast(str);
    }

    private static final void m66showProgress$lambda3$lambda2$lambda1(BaseDialogWithViewModel baseDialogWithViewModel, FragmentActivity fragmentActivity, String[] strArr) {
        Intrinsics.checkNotNullParameter(baseDialogWithViewModel, "this$0");
        Intrinsics.checkNotNullParameter(fragmentActivity, "$this_apply");
        Intrinsics.checkNotNullParameter(strArr, "$args");
        CustomProgressDialog customProgressDialog = baseDialogWithViewModel.customProgressDialog;
        if (customProgressDialog != null && customProgressDialog.isShowing()) {
            customProgressDialog.dismiss();
        }
        if (baseDialogWithViewModel.customProgressDialog == null) {
            FragmentActivity fragmentActivity2 = fragmentActivity;
            String str = (String) ArraysKt.firstOrNull(strArr);
            if (str == null) {
                str = "";
            }
            baseDialogWithViewModel.customProgressDialog = new CustomProgressDialog(fragmentActivity2, str, R.style.libcommon_Dialog_Fullscreen, R.drawable.loading_48);
        }
        CustomProgressDialog customProgressDialog2 = baseDialogWithViewModel.customProgressDialog;
        if (customProgressDialog2 == null) {
            return;
        }
        customProgressDialog2.show();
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

    public final Function0<Unit> getDismissAction() {
        return this.dismissAction;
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
        try {
            Result.Companion companion = Result.INSTANCE;
            FragmentActivity activity = getActivity();
            if (activity == null) {
                activity = null;
            } else {
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public final void run() {
                        BaseDialogWithViewModel.m60hideProgress$lambda7$lambda6$lambda5(this.f$0);
                    }
                });
            }
            Result.m1512constructorimpl(activity);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        setMViewModel(createViewModel());
        super.onCreate(savedInstanceState);
        registerLiveData();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0<Unit> function0 = this.dismissAction;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public void registerLiveData() {
        MVVMCommonHelper.INSTANCE.handleBaseView(this, getMViewModel(), this);
    }

    @Override
    public void requestFailed(final String... content) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            Result.Companion companion = Result.INSTANCE;
            final FragmentActivity activity = getActivity();
            if (activity == null) {
                activity = null;
            } else {
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public final void run() {
                        BaseDialogWithViewModel.m64requestFailed$lambda12$lambda11$lambda10(activity, content, this);
                    }
                });
            }
            Result.m1512constructorimpl(activity);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void setDismissAction(Function0<Unit> function0) {
        this.dismissAction = function0;
    }

    public final void setMViewModel(VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.mViewModel = vm;
    }

    @Override
    public void showProgress(final String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            Result.Companion companion = Result.INSTANCE;
            final FragmentActivity activity = getActivity();
            if (activity == null) {
                activity = null;
            } else {
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public final void run() {
                        BaseDialogWithViewModel.m66showProgress$lambda3$lambda2$lambda1(this.f$0, activity, args);
                    }
                });
            }
            Result.m1512constructorimpl(activity);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override
    public void showToast(String content) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (content == null) {
                return;
            }
            ToastHelper.showToast$default(content, false, 2, null);
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public boolean useSameViewModelForAct() {
        return false;
    }
}
