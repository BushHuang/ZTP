package com.xuehai.launcher.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public class UserLoginActBindingImpl extends UserLoginActBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.login_debug_btn, 1);
        sViewsWithIds.put(R.id.login_switch_line_btn, 2);
        sViewsWithIds.put(R.id.login_logo_iv, 3);
        sViewsWithIds.put(R.id.loginAView, 4);
        sViewsWithIds.put(R.id.loginBView, 5);
        sViewsWithIds.put(R.id.login_content_layout, 6);
        sViewsWithIds.put(R.id.loginInputLayout, 7);
        sViewsWithIds.put(R.id.login_user_agreement_tv, 8);
        sViewsWithIds.put(R.id.login_version_tv, 9);
        sViewsWithIds.put(R.id.llMoreAction, 10);
        sViewsWithIds.put(R.id.login_settings_tv, 11);
        sViewsWithIds.put(R.id.login_divider4, 12);
        sViewsWithIds.put(R.id.login_net_check_tv, 13);
        sViewsWithIds.put(R.id.login_divider3, 14);
        sViewsWithIds.put(R.id.login_wifi_tv, 15);
    }

    public UserLoginActBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 16, sIncludes, sViewsWithIds));
    }

    private UserLoginActBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[10], (View) objArr[4], (View) objArr[5], (CardView) objArr[6], (TextView) objArr[1], (View) objArr[14], (View) objArr[12], (FrameLayout) objArr[7], (ImageView) objArr[3], (TextView) objArr[13], (TextView) objArr[11], (TextView) objArr[2], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[15]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }

    @Override
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        return true;
    }
}
