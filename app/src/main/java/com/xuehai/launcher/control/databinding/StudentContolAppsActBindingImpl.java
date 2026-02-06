package com.xuehai.launcher.control.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xuehai.launcher.control.BR;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.viewmodel.StudentControlAppsViewModel;

public class StudentContolAppsActBindingImpl extends StudentContolAppsActBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sViewsWithIds.put(R.id.tv_title, 3);
        sViewsWithIds.put(R.id.line_1, 4);
        sViewsWithIds.put(R.id.fl_school_control, 5);
        sViewsWithIds.put(R.id.school_control_persion, 6);
        sViewsWithIds.put(R.id.fl_curfew, 7);
        sViewsWithIds.put(R.id.tv_curfew_time, 8);
        sViewsWithIds.put(R.id.student_control_apps_recycler_view, 9);
        sViewsWithIds.put(R.id.tvViewOperationRecords, 10);
    }

    public StudentContolAppsActBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private StudentContolAppsActBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (FrameLayout) objArr[7], (FrameLayout) objArr[5], (View) objArr[4], (SwipeRefreshLayout) objArr[1], (TextView) objArr[6], (RecyclerView) objArr[9], (Toolbar) objArr[2], (TextView) objArr[8], (TextView) objArr[3], (TextView) objArr[10]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.refreshLayout.setTag(null);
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
        StudentControlAppsViewModel studentControlAppsViewModel = this.mViewModel;
        long j2 = j & 7;
        boolean zSafeUnbox = false;
        if (j2 != 0) {
            MutableLiveData<Boolean> dragLoading = studentControlAppsViewModel != null ? studentControlAppsViewModel.getDragLoading() : null;
            updateLiveDataRegistration(0, dragLoading);
            zSafeUnbox = ViewDataBinding.safeUnbox(dragLoading != null ? dragLoading.getValue() : null);
        }
        if (j2 != 0) {
            this.refreshLayout.setRefreshing(zSafeUnbox);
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
        setViewModel((StudentControlAppsViewModel) obj);
        return true;
    }

    @Override
    public void setViewModel(StudentControlAppsViewModel studentControlAppsViewModel) {
        this.mViewModel = studentControlAppsViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
