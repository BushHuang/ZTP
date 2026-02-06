package com.xuehai.launcher.control.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.control.BR;
import com.xuehai.launcher.control.ControlViewModel;
import com.xuehai.launcher.control.R;

public class ControlActBindingImpl extends ControlActBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.controlToolbar, 2);
        sViewsWithIds.put(R.id.controlToolbarTitle, 3);
        sViewsWithIds.put(R.id.controlToolbarClass, 4);
        sViewsWithIds.put(R.id.controlFlFindNothing, 5);
    }

    public ControlActBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    private ControlActBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (FrameLayout) objArr[5], (PullToRefreshView) objArr[1], (Toolbar) objArr[2], (ImageView) objArr[4], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.controlRefreshLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    private boolean onChangeViewModelDragLoading(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ControlViewModel controlViewModel = this.mViewModel;
        long j2 = j & 7;
        boolean zSafeUnbox = false;
        if (j2 != 0) {
            MutableLiveData<Boolean> dragLoading = controlViewModel != null ? controlViewModel.getDragLoading() : null;
            updateLiveDataRegistration(0, dragLoading);
            zSafeUnbox = ViewDataBinding.safeUnbox(dragLoading != null ? dragLoading.getValue() : null);
        }
        if (j2 != 0) {
            this.controlRefreshLayout.setRefreshing(zSafeUnbox);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModelDragLoading((MutableLiveData) obj, i2);
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        if (BR.viewModel != i) {
            return false;
        }
        setViewModel((ControlViewModel) obj);
        return true;
    }

    @Override
    public void setViewModel(ControlViewModel controlViewModel) {
        this.mViewModel = controlViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
