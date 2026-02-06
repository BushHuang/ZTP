package com.xuehai.launcher.user.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.user.BR;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.generated.callback.OnClickListener;
import com.xuehai.launcher.user.login.LoginByAccountViewModel;

public class UserLoginByAccountFragBindingImpl extends UserLoginByAccountFragBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback1;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.loginInputTopLayout, 2);
        sViewsWithIds.put(R.id.loginTv, 3);
        sViewsWithIds.put(R.id.loginQrScannerIv, 4);
        sViewsWithIds.put(R.id.loginPointIv, 5);
        sViewsWithIds.put(R.id.loginTipTv, 6);
        sViewsWithIds.put(R.id.loginAccountTv, 7);
        sViewsWithIds.put(R.id.loginAccountEdt, 8);
        sViewsWithIds.put(R.id.loginPasswordTv, 9);
        sViewsWithIds.put(R.id.loginPasswordEdt, 10);
        sViewsWithIds.put(R.id.loginShowPasswordIv, 11);
        sViewsWithIds.put(R.id.loginForgetPwdTv, 12);
        sViewsWithIds.put(R.id.loginByAccountBtn, 13);
    }

    public UserLoginByAccountFragBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 14, sIncludes, sViewsWithIds));
    }

    private UserLoginByAccountFragBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (EditText) objArr[8], (TextView) objArr[7], (TextView) objArr[13], (TextView) objArr[12], (ConstraintLayout) objArr[2], (EditText) objArr[10], (TextView) objArr[9], (ImageView) objArr[5], (ImageView) objArr[4], (TextView) objArr[1], (ImageView) objArr[11], (TextView) objArr[6], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.loginRememberPwdTv.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.mCallback1 = new OnClickListener(this, 1);
        invalidateAll();
    }

    private boolean onChangeViewModelRememberPasswordStatus(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override
    public final void _internalCallbackOnClick(int i, View view) {
        LoginByAccountViewModel loginByAccountViewModel = this.mViewModel;
        if (loginByAccountViewModel != null) {
            loginByAccountViewModel.changeRememberPwdStatus();
        }
    }

    @Override
    protected void executeBindings() {
        long j;
        Context context;
        int i;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        LoginByAccountViewModel loginByAccountViewModel = this.mViewModel;
        long j2 = j & 7;
        Drawable drawable = null;
        if (j2 != 0) {
            MutableLiveData<Boolean> rememberPasswordStatus = loginByAccountViewModel != null ? loginByAccountViewModel.getRememberPasswordStatus() : null;
            updateLiveDataRegistration(0, rememberPasswordStatus);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(rememberPasswordStatus != null ? rememberPasswordStatus.getValue() : null);
            if (j2 != 0) {
                j |= zSafeUnbox ? 16L : 8L;
            }
            if (zSafeUnbox) {
                context = this.loginRememberPwdTv.getContext();
                i = R.drawable.user_password_unremember_ic;
            } else {
                context = this.loginRememberPwdTv.getContext();
                i = R.drawable.user_password_remember_ic;
            }
            drawable = AppCompatResources.getDrawable(context, i);
        }
        if ((j & 7) != 0) {
            TextViewBindingAdapter.setDrawableStart(this.loginRememberPwdTv, drawable);
            TextViewBindingAdapter.setDrawableLeft(this.loginRememberPwdTv, drawable);
        }
        if ((j & 4) != 0) {
            this.loginRememberPwdTv.setOnClickListener(this.mCallback1);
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
        return onChangeViewModelRememberPasswordStatus((MutableLiveData) obj, i2);
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        if (BR.viewModel != i) {
            return false;
        }
        setViewModel((LoginByAccountViewModel) obj);
        return true;
    }

    @Override
    public void setViewModel(LoginByAccountViewModel loginByAccountViewModel) {
        this.mViewModel = loginByAccountViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
