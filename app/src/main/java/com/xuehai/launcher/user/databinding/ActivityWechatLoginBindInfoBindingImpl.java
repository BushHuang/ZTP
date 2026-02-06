package com.xuehai.launcher.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public class ActivityWechatLoginBindInfoBindingImpl extends ActivityWechatLoginBindInfoBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.wechat_bind_toolbar, 1);
        sViewsWithIds.put(R.id.ll_content, 2);
        sViewsWithIds.put(R.id.scroll_view, 3);
        sViewsWithIds.put(R.id.iv_wechat_head, 4);
        sViewsWithIds.put(R.id.tv_wechat_name, 5);
        sViewsWithIds.put(R.id.icon_test, 6);
        sViewsWithIds.put(R.id.tv_change_account, 7);
        sViewsWithIds.put(R.id.tv_change_phone, 8);
        sViewsWithIds.put(R.id.ll_account_login, 9);
        sViewsWithIds.put(R.id.et_account, 10);
        sViewsWithIds.put(R.id.et_password, 11);
        sViewsWithIds.put(R.id.tv_bind_account, 12);
        sViewsWithIds.put(R.id.ll_phone_login, 13);
        sViewsWithIds.put(R.id.et_mobile, 14);
        sViewsWithIds.put(R.id.et_mobile_code, 15);
        sViewsWithIds.put(R.id.tv_login_mobile_code, 16);
        sViewsWithIds.put(R.id.tv_bind_phone, 17);
        sViewsWithIds.put(R.id.view_place, 18);
    }

    public ActivityWechatLoginBindInfoBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 19, sIncludes, sViewsWithIds));
    }

    private ActivityWechatLoginBindInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (EditText) objArr[10], (EditText) objArr[14], (EditText) objArr[15], (EditText) objArr[11], (ImageView) objArr[6], (ImageView) objArr[4], (LinearLayout) objArr[9], (FrameLayout) objArr[2], (LinearLayout) objArr[13], (NestedScrollView) objArr[3], (TextView) objArr[12], (TextView) objArr[17], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[16], (TextView) objArr[5], (View) objArr[18], (Toolbar) objArr[1]);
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
