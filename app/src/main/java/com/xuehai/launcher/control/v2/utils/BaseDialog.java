package com.xuehai.launcher.control.v2.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.xuehai.launcher.control.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\bH&J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0004H\u0002J&\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016J\u001a\u0010#\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u000e\u0010$\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\bJ\u001a\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0014\u0010%\u001a\u0004\u0018\u00010\u00002\b\u0010&\u001a\u0004\u0018\u00010'H\u0016R\u0012\u0010\u0007\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/BaseDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "isShowBottom", "", "isNeedMargin", "(ZZ)V", "animStyle", "", "dimAmount", "", "margin", "outCancel", "dismiss", "", "dp2px", "context", "Landroid/content/Context;", "dipValue", "getLayoutId", "getScreenWidth", "(Landroid/content/Context;)Ljava/lang/Integer;", "initParams", "initView", "view", "Landroid/view/View;", "isActFinish", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onViewCreated", "setMargin", "show", "manager", "Landroidx/fragment/app/FragmentManager;", "tag", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseDialog extends DialogFragment {
    public Map<Integer, View> _$_findViewCache;
    private int animStyle;
    private float dimAmount;
    private boolean isNeedMargin;
    private boolean isShowBottom;
    private int margin;
    private boolean outCancel;

    public BaseDialog() {
        this(false, true);
    }

    public BaseDialog(boolean z, boolean z2) {
        this._$_findViewCache = new LinkedHashMap();
        this.dimAmount = 0.5f;
        this.outCancel = true;
        this.isShowBottom = z;
        this.isNeedMargin = z2;
    }

    private final void initParams() {
        Window window;
        if (isActFinish()) {
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = this.dimAmount;
            if (this.isShowBottom) {
                attributes.gravity = 80;
                if (this.animStyle == 0) {
                    this.animStyle = R.style.DefaultAnimation;
                }
            }
            Integer screenWidth = getScreenWidth(getContext());
            attributes.width = (screenWidth != null ? screenWidth.intValue() : 0) - (dp2px(getContext(), this.margin) * 2);
            attributes.height = -2;
            attributes.horizontalMargin = 0.0f;
            attributes.verticalMargin = 0.0f;
            if (isActFinish()) {
                return;
            }
            window.setWindowAnimations(this.animStyle);
            window.setAttributes(attributes);
            if (!this.isNeedMargin) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
        if (isActFinish() || dialog == null) {
            return;
        }
        dialog.setCanceledOnTouchOutside(this.outCancel);
    }

    private final boolean isActFinish() {
        if (getContext() instanceof Activity) {
            Activity activity = (Activity) getContext();
            Intrinsics.checkNotNull(activity);
            return activity.isFinishing();
        }
        if (!(getContext() instanceof ContextThemeWrapper)) {
            return false;
        }
        ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) getContext();
        Intrinsics.checkNotNull(contextThemeWrapper);
        Context baseContext = contextThemeWrapper.getBaseContext();
        if (baseContext instanceof Activity) {
            return ((Activity) baseContext).isFinishing();
        }
        return false;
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
        dismissAllowingStateLoss();
    }

    public int dp2px(Context context, float dipValue) {
        return context == null ? (int) dipValue : (int) ((dipValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public abstract int getLayoutId();

    public Integer getScreenWidth(Context context) {
        Resources resources;
        DisplayMetrics displayMetrics = (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics();
        if (displayMetrics != null) {
            return Integer.valueOf(displayMetrics.widthPixels);
        }
        return null;
    }

    public abstract void initView(View view);

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(getLayoutId(), container, false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        return viewInflate;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onStart() {
        initParams();
        super.onStart();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView(view);
    }

    public final void setMargin(int margin) {
        this.margin = margin;
    }

    public BaseDialog show(FragmentManager manager) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (manager == null || isActFinish()) {
            return this;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(new Random().nextInt(100000000));
            show(manager, sb.toString());
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
        return this;
    }

    @Override
    public void show(FragmentManager manager, String tag) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            Class<?> cls = Class.forName("androidx.fragment.app.DialogFragment");
            Intrinsics.checkNotNullExpressionValue(cls, "forName(\"androidx.fragment.app.DialogFragment\")");
            Constructor<?> constructor = cls.getConstructor(new Class[0]);
            Intrinsics.checkNotNullExpressionValue(constructor, "c.getConstructor()");
            Object objNewInstance = constructor.newInstance(new Object[0]);
            Field declaredField = cls.getDeclaredField("mDismissed");
            Intrinsics.checkNotNullExpressionValue(declaredField, "c.getDeclaredField(\"mDismissed\")");
            declaredField.setAccessible(true);
            declaredField.set(objNewInstance, false);
            Field declaredField2 = cls.getDeclaredField("mShownByMe");
            Intrinsics.checkNotNullExpressionValue(declaredField2, "c.getDeclaredField(\"mShownByMe\")");
            declaredField2.setAccessible(true);
            declaredField2.set(objNewInstance, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "manager.beginTransaction()");
        fragmentTransactionBeginTransaction.add(this, tag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
