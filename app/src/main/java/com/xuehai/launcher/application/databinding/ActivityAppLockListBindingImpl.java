package com.xuehai.launcher.application.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.BR;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.applock.locklist.AppLockListViewModel;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;

public class ActivityAppLockListBindingImpl extends ActivityAppLockListBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sViewsWithIds.put(R.id.tvTitle, 4);
        sViewsWithIds.put(R.id.refreshlayout, 5);
        sViewsWithIds.put(R.id.flCloseAppLock, 6);
        sViewsWithIds.put(R.id.tvHintCloseAppLock, 7);
        sViewsWithIds.put(R.id.flChangePassword, 8);
        sViewsWithIds.put(R.id.tvAppLockHint, 9);
        sViewsWithIds.put(R.id.rvCanLockAppList, 10);
        sViewsWithIds.put(R.id.tvRefreshButton, 11);
    }

    public ActivityAppLockListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, sIncludes, sViewsWithIds));
    }

    private ActivityAppLockListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (FrameLayout) objArr[8], (FrameLayout) objArr[6], (LinearLayout) objArr[2], (LinearLayout) objArr[1], (PullToRefreshView) objArr[5], (RecyclerView) objArr[10], (Toolbar) objArr[3], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[11], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.llEmpty.setTag(null);
        this.llNetworkError.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    private boolean onChangeViewmodelIsShowEmptyPage(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewmodelIsShowErrorPage(MutableLiveData<Boolean> mutableLiveData, int i) {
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
        int i;
        long j2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        AppLockListViewModel appLockListViewModel = this.mViewmodel;
        int i2 = 0;
        if ((15 & j) != 0) {
            long j3 = j & 13;
            if (j3 == 0) {
                i = 0;
                j2 = j & 14;
                if (j2 != 0) {
                    MutableLiveData<Boolean> mutableLiveDataIsShowEmptyPage = appLockListViewModel != null ? appLockListViewModel.isShowEmptyPage() : null;
                    updateLiveDataRegistration(1, mutableLiveDataIsShowEmptyPage);
                    boolean z = true == ViewDataBinding.safeUnbox(mutableLiveDataIsShowEmptyPage != null ? mutableLiveDataIsShowEmptyPage.getValue() : null);
                    if (j2 != 0) {
                        j |= z ? 128L : 64L;
                    }
                    if (!z) {
                        i2 = 8;
                    }
                }
            } else {
                MutableLiveData<Boolean> mutableLiveDataIsShowErrorPage = appLockListViewModel != null ? appLockListViewModel.isShowErrorPage() : null;
                updateLiveDataRegistration(0, mutableLiveDataIsShowErrorPage);
                boolean z2 = true == ViewDataBinding.safeUnbox(mutableLiveDataIsShowErrorPage != null ? mutableLiveDataIsShowErrorPage.getValue() : null);
                if (j3 != 0) {
                    j |= z2 ? 32L : 16L;
                }
                if (!z2) {
                    i = 8;
                }
                j2 = j & 14;
                if (j2 != 0) {
                }
            }
        } else {
            i = 0;
        }
        if ((14 & j) != 0) {
            this.llEmpty.setVisibility(i2);
        }
        if ((j & 13) != 0) {
            this.llNetworkError.setVisibility(i);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeViewmodelIsShowErrorPage((MutableLiveData) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeViewmodelIsShowEmptyPage((MutableLiveData) obj, i2);
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        if (BR.viewmodel != i) {
            return false;
        }
        setViewmodel((AppLockListViewModel) obj);
        return true;
    }

    @Override
    public void setViewmodel(AppLockListViewModel appLockListViewModel) {
        this.mViewmodel = appLockListViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }
}
