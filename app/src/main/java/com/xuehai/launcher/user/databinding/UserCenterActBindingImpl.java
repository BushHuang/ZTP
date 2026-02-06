package com.xuehai.launcher.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.theme.widgets.TintTextView;
import com.xuehai.launcher.theme.widgets.TintView;
import com.xuehai.launcher.user.BR;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.center.UserCenterViewModel;

public class UserCenterActBindingImpl extends UserCenterActBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ScrollView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.userCenterAccountView, 3);
        sViewsWithIds.put(R.id.userCenterToolbar, 4);
        sViewsWithIds.put(R.id.userCenterBackIv, 5);
        sViewsWithIds.put(R.id.userCenterTitle, 6);
        sViewsWithIds.put(R.id.userCenterMessageView, 7);
        sViewsWithIds.put(R.id.userCenterMessageCountTv, 8);
        sViewsWithIds.put(R.id.userCenterAvatarFrameIv, 9);
        sViewsWithIds.put(R.id.userCenterAvatarIv, 10);
        sViewsWithIds.put(R.id.userCenterContentLl, 11);
        sViewsWithIds.put(R.id.userCenterLogoutTv, 12);
    }

    public UserCenterActBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    private UserCenterActBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[3], (TintView) objArr[9], (TintImageView) objArr[10], (TintImageView) objArr[5], (LinearLayout) objArr[11], (TextView) objArr[12], (TextView) objArr[8], (FrameLayout) objArr[7], (TintTextView) objArr[1], (TintTextView) objArr[2], (TintTextView) objArr[6], (Toolbar) objArr[4]);
        this.mDirtyFlags = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.userCenterNickNameTv.setTag(null);
        this.userCenterSchoolNameTv.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    private boolean onChangeViewModelUserNicknameAndRole(MutableLiveData<String> mutableLiveData, int i) {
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
        UserCenterViewModel userCenterViewModel = this.mViewModel;
        long j2 = 7 & j;
        String value = null;
        if (j2 != 0) {
            MutableLiveData<String> userNicknameAndRole = userCenterViewModel != null ? userCenterViewModel.getUserNicknameAndRole() : null;
            updateLiveDataRegistration(0, userNicknameAndRole);
            if (userNicknameAndRole != null) {
                value = userNicknameAndRole.getValue();
            }
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.userCenterNickNameTv, value);
        }
        if ((j & 4) != 0) {
            TextViewBindingAdapter.setText(this.userCenterSchoolNameTv, SessionData.getSchoolName());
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
        return onChangeViewModelUserNicknameAndRole((MutableLiveData) obj, i2);
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        if (BR.viewModel != i) {
            return false;
        }
        setViewModel((UserCenterViewModel) obj);
        return true;
    }

    @Override
    public void setViewModel(UserCenterViewModel userCenterViewModel) {
        this.mViewModel = userCenterViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
