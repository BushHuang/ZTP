package com.xuehai.launcher.common.base;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.xuehai.launcher.component.R;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0002J\u001f\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0011H&J\u0006\u0010\u0014\u001a\u00020\u0011J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0014J\b\u0010\u0016\u001a\u00020\fH\u0014J\b\u0010\u0017\u001a\u00020\fH\u0014J\b\u0010\u0018\u001a\u00020\fH\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010#\u001a\u00020\fH\u0016J\u001a\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020(H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/common/base/BaseDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "configuration", "Lcom/xuehai/launcher/common/base/BaseDialogFragment$Configuration;", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "dismiss", "", "dismissDialog", "findViewById", "T", "id", "", "(I)Landroid/view/View;", "getLayoutId", "getScreenHeight", "initConfiguration", "initData", "initListener", "initView", "isShowing", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onStart", "onViewCreated", "view", "show", "manager", "Landroidx/fragment/app/FragmentManager;", "Configuration", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseDialogFragment extends DialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final Configuration configuration = new Configuration(0, 0, 0, 0, 0, 0, false, false, false, 511, null);
    private View rootView;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0002\u0010\rJ\u0006\u0010#\u001a\u00020\u0000J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003Jc\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001J\u0013\u0010.\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u00100\u001a\u00020\u0000J\u0006\u00101\u001a\u00020\u0000J\u0006\u00102\u001a\u00020\u0000J\t\u00103\u001a\u00020\u0003HÖ\u0001J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\t\u00104\u001a\u000205HÖ\u0001R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017¨\u00066"}, d2 = {"Lcom/xuehai/launcher/common/base/BaseDialogFragment$Configuration;", "", "gravity", "", "dialogAnimation", "dialogTheme", "width", "height", "marginTop", "isClearBehind", "", "canceledOnTouchOutside", "cancelable", "(IIIIIIZZZ)V", "getCancelable", "()Z", "setCancelable", "(Z)V", "getCanceledOnTouchOutside", "setCanceledOnTouchOutside", "getDialogAnimation", "()I", "setDialogAnimation", "(I)V", "getDialogTheme", "setDialogTheme", "getGravity", "setGravity", "getHeight", "setHeight", "setClearBehind", "getMarginTop", "setMarginTop", "getWidth", "setWidth", "animFromBottom", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "fullHeight", "fullScreen", "fullWidth", "hashCode", "toString", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Configuration {
        private boolean cancelable;
        private boolean canceledOnTouchOutside;
        private int dialogAnimation;
        private int dialogTheme;
        private int gravity;
        private int height;
        private boolean isClearBehind;
        private int marginTop;
        private int width;

        public Configuration() {
            this(0, 0, 0, 0, 0, 0, false, false, false, 511, null);
        }

        public Configuration(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3) {
            this.gravity = i;
            this.dialogAnimation = i2;
            this.dialogTheme = i3;
            this.width = i4;
            this.height = i5;
            this.marginTop = i6;
            this.isClearBehind = z;
            this.canceledOnTouchOutside = z2;
            this.cancelable = z3;
        }

        public Configuration(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? 17 : i, (i7 & 2) != 0 ? -1 : i2, (i7 & 4) != 0 ? R.style.Dialog_Default : i3, (i7 & 8) != 0 ? -2 : i4, (i7 & 16) == 0 ? i5 : -2, (i7 & 32) == 0 ? i6 : -1, (i7 & 64) != 0 ? false : z, (i7 & 128) != 0 ? true : z2, (i7 & 256) == 0 ? z3 : true);
        }

        public final Configuration animFromBottom() {
            this.dialogAnimation = R.style.Dialog_AnimBottomInOut;
            return this;
        }

        public final int getGravity() {
            return this.gravity;
        }

        public final int getDialogAnimation() {
            return this.dialogAnimation;
        }

        public final int getDialogTheme() {
            return this.dialogTheme;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getMarginTop() {
            return this.marginTop;
        }

        public final boolean getIsClearBehind() {
            return this.isClearBehind;
        }

        public final boolean getCanceledOnTouchOutside() {
            return this.canceledOnTouchOutside;
        }

        public final boolean getCancelable() {
            return this.cancelable;
        }

        public final Configuration copy(int gravity, int dialogAnimation, int dialogTheme, int width, int height, int marginTop, boolean isClearBehind, boolean canceledOnTouchOutside, boolean cancelable) {
            return new Configuration(gravity, dialogAnimation, dialogTheme, width, height, marginTop, isClearBehind, canceledOnTouchOutside, cancelable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.gravity == configuration.gravity && this.dialogAnimation == configuration.dialogAnimation && this.dialogTheme == configuration.dialogTheme && this.width == configuration.width && this.height == configuration.height && this.marginTop == configuration.marginTop && this.isClearBehind == configuration.isClearBehind && this.canceledOnTouchOutside == configuration.canceledOnTouchOutside && this.cancelable == configuration.cancelable;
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

        public int hashCode() {
            int i = ((((((((((this.gravity * 31) + this.dialogAnimation) * 31) + this.dialogTheme) * 31) + this.width) * 31) + this.height) * 31) + this.marginTop) * 31;
            boolean z = this.isClearBehind;
            int i2 = z;
            if (z != 0) {
                i2 = 1;
            }
            int i3 = (i + i2) * 31;
            boolean z2 = this.canceledOnTouchOutside;
            int i4 = z2;
            if (z2 != 0) {
                i4 = 1;
            }
            int i5 = (i3 + i4) * 31;
            boolean z3 = this.cancelable;
            return i5 + (z3 ? 1 : z3 ? 1 : 0);
        }

        public final boolean isClearBehind() {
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

        public final void m509setGravity(int i) {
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

        public String toString() {
            return "Configuration(gravity=" + this.gravity + ", dialogAnimation=" + this.dialogAnimation + ", dialogTheme=" + this.dialogTheme + ", width=" + this.width + ", height=" + this.height + ", marginTop=" + this.marginTop + ", isClearBehind=" + this.isClearBehind + ", canceledOnTouchOutside=" + this.canceledOnTouchOutside + ", cancelable=" + this.cancelable + ')';
        }
    }

    private final void dismissDialog() {
        if (isShowing()) {
            dismissAllowingStateLoss();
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

    public final <T extends View> T findViewById(int id) {
        T t = (T) requireView().findViewById(id);
        Intrinsics.checkNotNullExpressionValue(t, "requireView().findViewById<T>(id)");
        return t;
    }

    public abstract int getLayoutId();

    protected final View getRootView() {
        return this.rootView;
    }

    public final int getScreenHeight() {
        Display defaultDisplay;
        Context context = getContext();
        WindowManager windowManager = (WindowManager) (context != null ? context.getSystemService("window") : null);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    protected void initConfiguration(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
    }

    protected void initData() {
    }

    protected void initListener() {
    }

    protected void initView() {
    }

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
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewInflate = inflater.inflate(getLayoutId(), container, false);
        this.rootView = viewInflate;
        return viewInflate;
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
                attributes.dimAmount = 0.5f;
                window.setAttributes(attributes);
                if (this.configuration.getDialogAnimation() != -1) {
                    window.setWindowAnimations(this.configuration.getDialogAnimation());
                }
                if (this.configuration.isClearBehind()) {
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
        initView();
        initListener();
        initData();
    }

    protected final void setRootView(View view) {
        this.rootView = view;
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
}
