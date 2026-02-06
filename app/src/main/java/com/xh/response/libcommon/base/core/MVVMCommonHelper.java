package com.xh.response.libcommon.base.core;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.BaseViewState;
import com.xh.xhcore.common.base.IBaseView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/xh/response/libcommon/base/core/MVVMCommonHelper;", "", "()V", "handleBaseView", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "view", "Lcom/xh/xhcore/common/base/IBaseView;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MVVMCommonHelper {
    public static final MVVMCommonHelper INSTANCE = new MVVMCommonHelper();

    private MVVMCommonHelper() {
    }

    private static final void m281handleBaseView$lambda0(IBaseView iBaseView, BaseViewState baseViewState) {
        Intrinsics.checkNotNullParameter(iBaseView, "$view");
        if (Intrinsics.areEqual(baseViewState, BaseViewState.HideProgress.INSTANCE)) {
            iBaseView.hideProgress();
            return;
        }
        if (baseViewState instanceof BaseViewState.RequestFailed) {
            Object[] array = ((BaseViewState.RequestFailed) baseViewState).getContent().toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            String[] strArr = (String[]) array;
            iBaseView.requestFailed((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        if (!(baseViewState instanceof BaseViewState.ShowProgress)) {
            if (baseViewState instanceof BaseViewState.Toast) {
                iBaseView.showToast(((BaseViewState.Toast) baseViewState).getMsg());
            }
        } else {
            Object[] array2 = ((BaseViewState.ShowProgress) baseViewState).getArgs().toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            String[] strArr2 = (String[]) array2;
            iBaseView.showProgress((String[]) Arrays.copyOf(strArr2, strArr2.length));
        }
    }

    public final void handleBaseView(LifecycleOwner owner, LibBaseViewModel viewModel, final IBaseView view) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(view, "view");
        viewModel.getBaseViewState().observe(owner, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                MVVMCommonHelper.m281handleBaseView$lambda0(view, (BaseViewState) obj);
            }
        });
    }
}
