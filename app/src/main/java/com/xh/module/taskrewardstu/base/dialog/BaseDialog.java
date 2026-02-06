package com.xh.module.taskrewardstu.base.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.xh.module.taskrewardstu.R;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J#\u0010\b\u001a\u0004\u0018\u0001H\t\"\n\b\u0000\u0010\t*\u0004\u0018\u00010\n2\b\b\u0001\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\fH&J\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0014J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\nH&J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J&\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\u001a\u0010 \u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020#H\u0016J\u0006\u0010$\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "dismiss", "", "dismissDialog", "findViewById", "T", "Landroid/view/View;", "id", "", "(I)Landroid/view/View;", "getLayoutId", "hideCurrentDialog", "initConfiguration", "initData", "initListener", "initView", "view", "isShowing", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onStart", "onViewCreated", "show", "manager", "Landroidx/fragment/app/FragmentManager;", "showCurrentDialog", "Configuration", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseDialog extends DialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final Configuration configuration = new Configuration();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010#\u001a\u00020\u0000J\u0006\u0010$\u001a\u00020\u0000J\u0006\u0010%\u001a\u00020\u0000J\u0006\u0010&\u001a\u00020\u0000J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\rR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u001a\u0010\u001d\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001a\u0010 \u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011¨\u0006'"}, d2 = {"Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "", "()V", "cancelable", "", "getCancelable", "()Z", "setCancelable", "(Z)V", "canceledOnTouchOutside", "getCanceledOnTouchOutside", "setCanceledOnTouchOutside", "dialogAnimation", "", "getDialogAnimation", "()I", "setDialogAnimation", "(I)V", "dialogTheme", "getDialogTheme", "setDialogTheme", "gravity", "getGravity", "setGravity", "height", "getHeight", "setHeight", "isClearBehind", "setClearBehind", "marginTop", "getMarginTop", "setMarginTop", "width", "getWidth", "setWidth", "animFromBottom", "fullHeight", "fullScreen", "fullWidth", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Configuration {
        private boolean isClearBehind;
        private int gravity = 17;
        private int dialogAnimation = -1;
        private int dialogTheme = R.style.TaskRewardStu_Dialog_default_Style;
        private int width = -2;
        private int height = -2;
        private int marginTop = -1;
        private boolean canceledOnTouchOutside = true;
        private boolean cancelable = true;

        public final Configuration animFromBottom() {
            this.dialogAnimation = R.style.TaskRewardStu_AnimBottomInOut;
            return this;
        }

        public final Configuration fullHeight() {
            this.height = -1;
            return this;
        }

        public final Configuration fullScreen() {
            this.height = -1;
            this.width = -1;
            return this;
        }

        public final Configuration fullWidth() {
            this.width = -1;
            return this;
        }

        public final boolean getCancelable() {
            return this.cancelable;
        }

        public final boolean getCanceledOnTouchOutside() {
            return this.canceledOnTouchOutside;
        }

        public final int getDialogAnimation() {
            return this.dialogAnimation;
        }

        public final int getDialogTheme() {
            return this.dialogTheme;
        }

        public final int getGravity() {
            return this.gravity;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getMarginTop() {
            return this.marginTop;
        }

        public final int getWidth() {
            return this.width;
        }

        public final boolean getIsClearBehind() {
            return this.isClearBehind;
        }

        public final void setCancelable(boolean z) {
            this.cancelable = z;
        }

        public final void setCanceledOnTouchOutside(boolean z) {
            this.canceledOnTouchOutside = z;
        }

        public final void setClearBehind(boolean z) {
            this.isClearBehind = z;
        }

        public final void setDialogAnimation(int i) {
            this.dialogAnimation = i;
        }

        public final void setDialogTheme(int i) {
            this.dialogTheme = i;
        }

        public final Configuration setGravity(int gravity) {
            this.gravity = gravity;
            return this;
        }

        public final void m59setGravity(int i) {
            this.gravity = i;
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final void setMarginTop(int i) {
            this.marginTop = i;
        }

        public final void setWidth(int i) {
            this.width = i;
        }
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
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception unused) {
            dismissDialog();
        }
    }

    public void dismissDialog() {
        if (isShowing()) {
            dismissAllowingStateLoss();
        }
    }

    public final <T extends View> T findViewById(int id) {
        View view = getView();
        if (view == null) {
            return null;
        }
        return (T) view.findViewById(id);
    }

    public abstract int getLayoutId();

    public final void hideCurrentDialog() {
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.hide();
    }

    protected void initConfiguration(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
    }

    public void initData() {
    }

    public void initListener() {
    }

    public abstract void initView(View view);

    public boolean isShowing() {
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.isShowing()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initConfiguration(this.configuration);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
        return inflater.inflate(getLayoutId(), container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(this.configuration.getCanceledOnTouchOutside());
            dialog.setCancelable(this.configuration.getCancelable());
            Window window = dialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (this.configuration.getHeight() != 0) {
                    attributes.height = this.configuration.getHeight();
                }
                if (this.configuration.getWidth() != 0) {
                    attributes.width = this.configuration.getWidth();
                }
                if (this.configuration.getMarginTop() != 0) {
                    attributes.y = this.configuration.getMarginTop();
                }
                window.setAttributes(attributes);
                if (this.configuration.getDialogAnimation() != -1) {
                    window.setWindowAnimations(this.configuration.getDialogAnimation());
                }
                if (this.configuration.getIsClearBehind()) {
                    window.clearFlags(2);
                }
                window.setGravity(this.configuration.getGravity());
            }
        }
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        initListener();
        initData();
    }

    public void show(FragmentManager manager) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            if (isShowing()) {
                return;
            }
            Field declaredField = DialogFragment.class.getDeclaredField("mDismissed");
            Intrinsics.checkNotNullExpressionValue(declaredField, "DialogFragment::class.ja…claredField(\"mDismissed\")");
            declaredField.setAccessible(true);
            declaredField.set(this, false);
            Field declaredField2 = DialogFragment.class.getDeclaredField("mShownByMe");
            Intrinsics.checkNotNullExpressionValue(declaredField2, "DialogFragment::class.ja…claredField(\"mShownByMe\")");
            declaredField2.setAccessible(true);
            declaredField2.set(this, true);
            FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "manager.beginTransaction()");
            fragmentTransactionBeginTransaction.add(this, getClass().getName());
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            try {
                e.printStackTrace();
                show(manager, getClass().getName());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void showCurrentDialog() {
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.show();
    }
}
