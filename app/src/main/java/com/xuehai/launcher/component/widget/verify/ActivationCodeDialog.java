package com.xuehai.launcher.component.widget.verify;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.common.widget.IntervalButtonWidget;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.zaze.utils.DisplayUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u001a\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/component/widget/verify/ActivationCodeDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "intervalButtonWidget", "Lcom/xuehai/launcher/common/widget/IntervalButtonWidget;", "hideErrorInfo", "", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onStart", "onViewCreated", "view", "show", "manager", "Landroidx/fragment/app/FragmentManager;", "showErrorInfo", "verify", "code", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ActivationCodeDialog extends DialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private IntervalButtonWidget intervalButtonWidget;

    private final void hideErrorInfo() {
        ((TextView) _$_findCachedViewById(R.id.activationCodeErrorView)).setVisibility(4);
    }

    private static final void m588onViewCreated$lambda1(ActivationCodeDialog activationCodeDialog, View view) {
        Intrinsics.checkNotNullParameter(activationCodeDialog, "this$0");
        activationCodeDialog.dismiss();
        IntervalButtonWidget intervalButtonWidget = activationCodeDialog.intervalButtonWidget;
        if (intervalButtonWidget != null) {
            intervalButtonWidget.stop();
        }
    }

    private static final void m589onViewCreated$lambda2(ActivationCodeDialog activationCodeDialog, View view) {
        Intrinsics.checkNotNullParameter(activationCodeDialog, "this$0");
        if (((CodeEditText) activationCodeDialog._$_findCachedViewById(R.id.activationCodeInputEt)).getMaxLength() != ((CodeEditText) activationCodeDialog._$_findCachedViewById(R.id.activationCodeInputEt)).getEditableText().length()) {
            activationCodeDialog.showErrorInfo();
        } else {
            activationCodeDialog.hideErrorInfo();
            activationCodeDialog.verify(((CodeEditText) activationCodeDialog._$_findCachedViewById(R.id.activationCodeInputEt)).getEditableText().toString());
        }
    }

    private final void showErrorInfo() {
        ((TextView) _$_findCachedViewById(R.id.activationCodeErrorView)).setVisibility(0);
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

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        setStyle(0, R.style.TransparentDialog);
        setCancelable(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.setCancelable(false);
        return dialogOnCreateDialog;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.activation_code_dialog, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        IntervalButtonWidget intervalButtonWidget = this.intervalButtonWidget;
        if (intervalButtonWidget != null) {
            intervalButtonWidget.stop();
        }
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout((int) DisplayUtil.pxFromDp$default(480.0f, null, 2, null), -2);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        IntervalButtonWidget intervalButtonWidget = new IntervalButtonWidget((TextView) _$_findCachedViewById(R.id.activationCodeSureBtn), ((TextView) _$_findCachedViewById(R.id.activationCodeSureBtn)).getText().toString(), 30L);
        intervalButtonWidget.setFormatStr("%ss");
        this.intervalButtonWidget = intervalButtonWidget;
        ((TextView) _$_findCachedViewById(R.id.activationCodeCancelBtn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ActivationCodeDialog.m588onViewCreated$lambda1(this.f$0, view2);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.activationCodeSureBtn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ActivationCodeDialog.m589onViewCreated$lambda2(this.f$0, view2);
            }
        });
    }

    public final void show(FragmentManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, getTag());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void verify(final String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        IntervalButtonWidget intervalButtonWidget = this.intervalButtonWidget;
        if (intervalButtonWidget != null) {
            intervalButtonWidget.start();
        }
        ModelFactory.getAccountModel().activeDevice(code).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<Boolean>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                MyLog.w("[Lc]::", "verifyActivationCode onError", e);
                CustomToast.showToast(e.getMessage());
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass1) Boolean.valueOf(result));
                MyLog.i("[Lc]::", "verifyActivationCode: " + result);
                if (!result) {
                    this.showErrorInfo();
                    return;
                }
                ModelFactory.getAccountModel().updateActivationCode(code);
                try {
                    this.dismiss();
                    MyLog.i("[Lc]::", "dismiss成功");
                } catch (Exception e) {
                    this.dismissAllowingStateLoss();
                    e.printStackTrace();
                }
            }
        });
    }
}
