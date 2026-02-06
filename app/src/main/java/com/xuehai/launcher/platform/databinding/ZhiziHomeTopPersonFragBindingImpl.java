package com.xuehai.launcher.platform.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.home.zhizi.ZhiZiHomeTopViewModel;
import com.xuehai.launcher.platform.BR;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;

public class ZhiziHomeTopPersonFragBindingImpl extends ZhiziHomeTopPersonFragBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.homeNetStatusIv, 4);
        sViewsWithIds.put(R.id.homeBatteryStatusIv, 5);
        sViewsWithIds.put(R.id.homeLogoutIv, 6);
        sViewsWithIds.put(R.id.homeLogoIv, 7);
        sViewsWithIds.put(R.id.homeUserAvatarIv, 8);
        sViewsWithIds.put(R.id.homePlatformEditionTv, 9);
        sViewsWithIds.put(R.id.homeUserInfoGroup, 10);
    }

    public ZhiziHomeTopPersonFragBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private ZhiziHomeTopPersonFragBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TintImageView) objArr[5], (TintTextView) objArr[1], (TintTextView) objArr[2], (ImageView) objArr[7], (TintImageView) objArr[6], (TintImageView) objArr[4], (TintTextView) objArr[9], (ImageView) objArr[8], (Group) objArr[10], (TintTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.homeClockTv.setTag(null);
        this.homeDateTimeTv.setTag(null);
        this.homeUserNameTv.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    private boolean onChangeViewModelClockData(MutableLiveData<String> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelDateTimeData(MutableLiveData<String> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override
    protected void executeBindings() {
        long j;
        String str;
        String value;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ZhiZiHomeTopViewModel zhiZiHomeTopViewModel = this.mViewModel;
        String value2 = null;
        if ((15 & j) == 0) {
            str = null;
        } else if ((j & 13) == 0) {
            value = null;
            if ((j & 14) != 0) {
                MutableLiveData<String> dateTimeData = zhiZiHomeTopViewModel != null ? zhiZiHomeTopViewModel.getDateTimeData() : null;
                updateLiveDataRegistration(1, dateTimeData);
                if (dateTimeData != null) {
                    value2 = dateTimeData.getValue();
                }
            }
            str = value2;
            value2 = value;
        } else {
            MutableLiveData<String> clockData = zhiZiHomeTopViewModel != null ? zhiZiHomeTopViewModel.getClockData() : null;
            updateLiveDataRegistration(0, clockData);
            if (clockData != null) {
                value = clockData.getValue();
            }
            if ((j & 14) != 0) {
            }
            str = value2;
            value2 = value;
        }
        if ((j & 13) != 0) {
            TextViewBindingAdapter.setText(this.homeClockTv, value2);
        }
        if ((j & 14) != 0) {
            TextViewBindingAdapter.setText(this.homeDateTimeTv, str);
        }
        if ((j & 8) != 0) {
            TextViewBindingAdapter.setText(this.homeUserNameTv, SessionData.getUsername());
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
            return onChangeViewModelClockData((MutableLiveData) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeViewModelDateTimeData((MutableLiveData) obj, i2);
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        if (BR.viewModel != i) {
            return false;
        }
        setViewModel((ZhiZiHomeTopViewModel) obj);
        return true;
    }

    @Override
    public void setViewModel(ZhiZiHomeTopViewModel zhiZiHomeTopViewModel) {
        this.mViewModel = zhiZiHomeTopViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
