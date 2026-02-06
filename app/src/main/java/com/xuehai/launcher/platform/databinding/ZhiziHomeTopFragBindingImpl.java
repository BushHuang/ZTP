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
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.home.zhizi.ZhiZiHomeTopViewModel;
import com.xuehai.launcher.platform.BR;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;

public class ZhiziHomeTopFragBindingImpl extends ZhiziHomeTopFragBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.homeNetStatusIv, 5);
        sViewsWithIds.put(R.id.homeBatteryStatusIv, 6);
        sViewsWithIds.put(R.id.homeLogoutIv, 7);
        sViewsWithIds.put(R.id.homeLogoTv, 8);
        sViewsWithIds.put(R.id.homePlatformEditionTv, 9);
        sViewsWithIds.put(R.id.homeUserInfoGroup, 10);
        sViewsWithIds.put(R.id.ivRedPoint, 11);
    }

    public ZhiziHomeTopFragBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, sIncludes, sViewsWithIds));
    }

    private ZhiziHomeTopFragBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TintImageView) objArr[6], (TintTextView) objArr[1], (TintTextView) objArr[2], (TintTextView) objArr[4], (TintTextView) objArr[8], (TintImageView) objArr[7], (TintImageView) objArr[5], (TintTextView) objArr[9], (Group) objArr[10], (TintTextView) objArr[3], (ImageView) objArr[11]);
        this.mDirtyFlags = -1L;
        this.homeClockTv.setTag(null);
        this.homeDateTimeTv.setTag(null);
        this.homeDebugBtn.setTag(null);
        this.homeUserInfoTv.setTag(null);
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
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelDateTimeData(MutableLiveData<String> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelUserInfoData(MutableLiveData<String> mutableLiveData, int i) {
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
        String value;
        String value2;
        String str;
        String value3;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ZhiZiHomeTopViewModel zhiZiHomeTopViewModel = this.mViewModel;
        if ((31 & j) == 0) {
            value = null;
            value2 = null;
            str = null;
        } else if ((j & 25) == 0) {
            value2 = null;
            if ((j & 26) == 0) {
                value3 = null;
                if ((j & 28) == 0) {
                    str = value3;
                    value = null;
                } else {
                    MutableLiveData<String> dateTimeData = zhiZiHomeTopViewModel != null ? zhiZiHomeTopViewModel.getDateTimeData() : null;
                    updateLiveDataRegistration(2, dateTimeData);
                    if (dateTimeData != null) {
                        value = dateTimeData.getValue();
                        str = value3;
                    }
                }
            } else {
                MutableLiveData<String> clockData = zhiZiHomeTopViewModel != null ? zhiZiHomeTopViewModel.getClockData() : null;
                updateLiveDataRegistration(1, clockData);
                if (clockData != null) {
                    value3 = clockData.getValue();
                }
                if ((j & 28) == 0) {
                }
            }
        } else {
            MutableLiveData<String> userInfoData = zhiZiHomeTopViewModel != null ? zhiZiHomeTopViewModel.getUserInfoData() : null;
            updateLiveDataRegistration(0, userInfoData);
            if (userInfoData != null) {
                value2 = userInfoData.getValue();
            }
            if ((j & 26) == 0) {
            }
        }
        if ((26 & j) != 0) {
            TextViewBindingAdapter.setText(this.homeClockTv, str);
        }
        if ((28 & j) != 0) {
            TextViewBindingAdapter.setText(this.homeDateTimeTv, value);
        }
        if ((16 & j) != 0) {
            ViewExt.setRippleColor(this.homeDebugBtn, 0);
        }
        if ((j & 25) != 0) {
            TextViewBindingAdapter.setText(this.homeUserInfoTv, value2);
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
            return onChangeViewModelUserInfoData((MutableLiveData) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModelClockData((MutableLiveData) obj, i2);
        }
        if (i != 2) {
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
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
