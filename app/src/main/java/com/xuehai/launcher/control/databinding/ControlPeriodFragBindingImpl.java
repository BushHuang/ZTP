package com.xuehai.launcher.control.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.control.BR;
import com.xuehai.launcher.control.ControlViewModel;
import com.xuehai.launcher.control.R;

public class ControlPeriodFragBindingImpl extends ControlPeriodFragBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.controlPeriodSplitLine, 2);
        sViewsWithIds.put(R.id.controlPeriodHintTv, 3);
        sViewsWithIds.put(R.id.controlPeriodModeTv, 4);
        sViewsWithIds.put(R.id.controlPeriodStatusIv, 5);
        sViewsWithIds.put(R.id.controlTvRefreshTime, 6);
    }

    public ControlPeriodFragBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private ControlPeriodFragBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[3], (TextView) objArr[4], (RecyclerView) objArr[1], (View) objArr[2], (ImageView) objArr[5], (TextView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.controlPeriodRecyclerView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    private boolean onChangeViewModelPeriodAppList(ObservableArrayList<ControlEntity.ControlAppBean> observableArrayList, int i) {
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
        if (j2 != 0) {
            periodAppList = controlViewModel != null ? controlViewModel.getPeriodAppList() : null;
            updateRegistration(0, periodAppList);
        }
        if (j2 != 0) {
            ViewExt.setData(this.controlPeriodRecyclerView, periodAppList);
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
        return onChangeViewModelPeriodAppList((ObservableArrayList) obj, i2);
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
