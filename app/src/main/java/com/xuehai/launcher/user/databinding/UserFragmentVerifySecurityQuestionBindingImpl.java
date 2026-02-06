package com.xuehai.launcher.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.user.R;

public class UserFragmentVerifySecurityQuestionBindingImpl extends UserFragmentVerifySecurityQuestionBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.view_parent, 2);
        sViewsWithIds.put(R.id.tv_hint1, 3);
        sViewsWithIds.put(R.id.userRlQuestion1, 4);
        sViewsWithIds.put(R.id.userTvQuestion1, 5);
        sViewsWithIds.put(R.id.line1, 6);
        sViewsWithIds.put(R.id.userTvAnswer1, 7);
        sViewsWithIds.put(R.id.userRlQuestion2, 8);
        sViewsWithIds.put(R.id.userTvQuestion2, 9);
        sViewsWithIds.put(R.id.line2, 10);
        sViewsWithIds.put(R.id.userTvAnswer2, 11);
        sViewsWithIds.put(R.id.userRlQuestion3, 12);
        sViewsWithIds.put(R.id.userTvQuestion3, 13);
        sViewsWithIds.put(R.id.line3, 14);
        sViewsWithIds.put(R.id.userTvAnswer3, 15);
    }

    public UserFragmentVerifySecurityQuestionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 16, sIncludes, sViewsWithIds));
    }

    private UserFragmentVerifySecurityQuestionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[6], (View) objArr[10], (View) objArr[14], (TextView) objArr[3], (RelativeLayout) objArr[4], (RelativeLayout) objArr[8], (RelativeLayout) objArr[12], (ScrollView) objArr[0], (EditText) objArr[7], (EditText) objArr[11], (EditText) objArr[15], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[13], (TextView) objArr[1], (View) objArr[2]);
        this.mDirtyFlags = -1L;
        this.userSvVerifyQuestions.setTag(null);
        this.userTvVerifyQuestionNext.setTag(null);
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
            ViewExt.setRippleColor(this.userTvVerifyQuestionNext, 0);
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
