package com.xuehai.launcher.control.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.control.BR;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.period.AppPeriodViewModel;

public class ControlAppPeriodSettingActBindingImpl extends ControlAppPeriodSettingActBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final TextView mboundView1;
    private final TextView mboundView3;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.controlAppPeriodSettingToolbar, 5);
        sViewsWithIds.put(R.id.controlAppPeriodTip, 6);
        sViewsWithIds.put(R.id.controlAppPeriodTipOne, 7);
        sViewsWithIds.put(R.id.controlFlFindNothing, 8);
    }

    public ControlAppPeriodSettingActBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, sIncludes, sViewsWithIds));
    }

    private ControlAppPeriodSettingActBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (RecyclerView) objArr[4], (PullToRefreshView) objArr[2], (Toolbar) objArr[5], (TextView) objArr[6], (TextView) objArr[7], (FrameLayout) objArr[8]);
        this.mDirtyFlags = -1L;
        this.controlAppPeriodSettingRecyclerView.setTag(null);
        this.controlAppPeriodSettingRefreshLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.mboundView1 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[3];
        this.mboundView3 = textView2;
        textView2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    private boolean onChangeViewModelAppPeriodList(ObservableArrayList<ControlEntity.PeriodsBean> observableArrayList, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelControlEditable(LiveData<Boolean> liveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelDragLoading(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override
    protected void executeBindings() {
        long j;
        boolean zSafeUnbox;
        int i;
        ObservableArrayList<ControlEntity.PeriodsBean> appPeriodList;
        int i2;
        long j2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        AppPeriodViewModel appPeriodViewModel = this.mViewModel;
        if ((31 & j) != 0) {
            long j3 = j & 25;
            int i3 = 8;
            if (j3 == 0) {
                i = 0;
                j2 = j & 26;
                if (j2 == 0) {
                    appPeriodList = appPeriodViewModel != null ? appPeriodViewModel.getAppPeriodList() : null;
                    updateRegistration(1, appPeriodList);
                    boolean zIsEmpty = appPeriodList != null ? appPeriodList.isEmpty() : false;
                    if (j2 != 0) {
                        j |= zIsEmpty ? 64L : 32L;
                    }
                    if (zIsEmpty) {
                    }
                    if ((j & 28) != 0) {
                        LiveData<?> dragLoading = appPeriodViewModel != null ? appPeriodViewModel.getDragLoading() : null;
                        updateLiveDataRegistration(2, dragLoading);
                        zSafeUnbox = ViewDataBinding.safeUnbox(dragLoading != null ? dragLoading.getValue() : null);
                        i2 = i3;
                    } else {
                        i2 = i3;
                        zSafeUnbox = false;
                    }
                } else {
                    appPeriodList = null;
                }
                i3 = 0;
                if ((j & 28) != 0) {
                }
            } else {
                LiveData<?> controlEditable = appPeriodViewModel != null ? appPeriodViewModel.getControlEditable() : null;
                updateLiveDataRegistration(0, controlEditable);
                boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(controlEditable != null ? controlEditable.getValue() : null);
                if (j3 != 0) {
                    j |= zSafeUnbox2 ? 256L : 128L;
                }
                if (!zSafeUnbox2) {
                    i = 8;
                }
                j2 = j & 26;
                if (j2 == 0) {
                }
                i3 = 0;
                if ((j & 28) != 0) {
                }
            }
        } else {
            zSafeUnbox = false;
            i = 0;
            appPeriodList = null;
            i2 = 0;
        }
        if ((26 & j) != 0) {
            ViewExt.setData(this.controlAppPeriodSettingRecyclerView, appPeriodList);
            this.mboundView3.setVisibility(i2);
        }
        if ((j & 28) != 0) {
            this.controlAppPeriodSettingRefreshLayout.setRefreshing(zSafeUnbox);
        }
        if ((j & 25) != 0) {
            this.mboundView1.setVisibility(i);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeViewModelControlEditable((LiveData) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModelAppPeriodList((ObservableArrayList) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return onChangeViewModelDragLoading((MutableLiveData) obj, i2);
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        if (BR.viewModel != i) {
            return false;
        }
        setViewModel((AppPeriodViewModel) obj);
        return true;
    }

    @Override
    public void setViewModel(AppPeriodViewModel appPeriodViewModel) {
        this.mViewModel = appPeriodViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
