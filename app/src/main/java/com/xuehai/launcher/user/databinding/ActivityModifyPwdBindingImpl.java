package com.xuehai.launcher.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.user.R;

public class ActivityModifyPwdBindingImpl extends ActivityModifyPwdBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sViewsWithIds.put(R.id.tvTitle, 3);
        sViewsWithIds.put(R.id.scrollView, 4);
        sViewsWithIds.put(R.id.guide_left, 5);
        sViewsWithIds.put(R.id.guide_right, 6);
        sViewsWithIds.put(R.id.view_parent, 7);
        sViewsWithIds.put(R.id.view_hint, 8);
        sViewsWithIds.put(R.id.view_old_password, 9);
        sViewsWithIds.put(R.id.etOldPassword, 10);
        sViewsWithIds.put(R.id.show_old_password_iv, 11);
        sViewsWithIds.put(R.id.user_old_password_err_tv, 12);
        sViewsWithIds.put(R.id.view_new_password, 13);
        sViewsWithIds.put(R.id.etNewPassword, 14);
        sViewsWithIds.put(R.id.show_new_password_iv, 15);
        sViewsWithIds.put(R.id.user_new_password_err_tv, 16);
        sViewsWithIds.put(R.id.view_new_password_again, 17);
        sViewsWithIds.put(R.id.etNewPasswordAgain, 18);
        sViewsWithIds.put(R.id.show_new_re_password_iv, 19);
        sViewsWithIds.put(R.id.user_new_password_again_err_tv, 20);
    }

    public ActivityModifyPwdBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 21, sIncludes, sViewsWithIds));
    }

    private ActivityModifyPwdBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (EditText) objArr[14], (EditText) objArr[18], (EditText) objArr[10], (Guideline) objArr[5], (Guideline) objArr[6], (ScrollView) objArr[4], (ImageView) objArr[15], (ImageView) objArr[19], (ImageView) objArr[11], (Toolbar) objArr[2], (TextView) objArr[1], (TextView) objArr[3], (TextView) objArr[20], (TextView) objArr[16], (TextView) objArr[12], (TextView) objArr[8], (TextView) objArr[13], (TextView) objArr[17], (TextView) objArr[9], (View) objArr[7]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvFinish.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j & 1) != 0) {
            ViewExt.setRippleColor(this.tvFinish, 0);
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
