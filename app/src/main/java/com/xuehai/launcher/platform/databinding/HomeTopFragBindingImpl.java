package com.xuehai.launcher.platform.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;

public class HomeTopFragBindingImpl extends HomeTopFragBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.home_logo_iv, 2);
        sViewsWithIds.put(R.id.home_platform_edition_tv, 3);
        sViewsWithIds.put(R.id.home_user_info_tv, 4);
        sViewsWithIds.put(R.id.home_red_point, 5);
        sViewsWithIds.put(R.id.home_user_info_group, 6);
        sViewsWithIds.put(R.id.home_net_status_iv, 7);
        sViewsWithIds.put(R.id.home_battery_status_iv, 8);
        sViewsWithIds.put(R.id.home_battery_percent_tv, 9);
        sViewsWithIds.put(R.id.home_clock_tv, 10);
        sViewsWithIds.put(R.id.home_date_time_tv, 11);
    }

    public HomeTopFragBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, sIncludes, sViewsWithIds));
    }

    private HomeTopFragBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TintTextView) objArr[9], (TintImageView) objArr[8], (TintTextView) objArr[10], (TintTextView) objArr[11], (TintTextView) objArr[1], (TintImageView) objArr[2], (TintImageView) objArr[7], (TintTextView) objArr[3], (ImageView) objArr[5], (Group) objArr[6], (TintTextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.homeDebugBtn.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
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
            ViewExt.setRippleColor(this.homeDebugBtn, 0);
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
