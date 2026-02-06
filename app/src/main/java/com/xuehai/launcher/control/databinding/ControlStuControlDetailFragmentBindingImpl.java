package com.xuehai.launcher.control.databinding;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.control.BR;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.conflict.ConflictViewModel;

public class ControlStuControlDetailFragmentBindingImpl extends ControlStuControlDetailFragmentBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rvApplication, 3);
        sViewsWithIds.put(R.id.controlStuDetailTv, 4);
        sViewsWithIds.put(R.id.controlStuDetailForceToggleIv, 5);
        sViewsWithIds.put(R.id.tvEffectiveTimeExplain, 6);
        sViewsWithIds.put(R.id.rvEffectiveList, 7);
        sViewsWithIds.put(R.id.tvTimeListExplain, 8);
        sViewsWithIds.put(R.id.rvDetailList, 9);
    }

    public ControlStuControlDetailFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, sIncludes, sViewsWithIds));
    }

    private ControlStuControlDetailFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[5], (TextView) objArr[4], (RecyclerView) objArr[3], (RecyclerView) objArr[9], (RecyclerView) objArr[7], (TextView) objArr[1], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[8]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.tvEffectiveShowAll.setTag(null);
        this.tvListShowAll.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    private boolean onChangeViewModelIsShowAllControlDetail(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelIsShowAllEffectControl(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override
    protected void executeBindings() throws Resources.NotFoundException {
        long j;
        Drawable drawable;
        String string;
        String string2;
        Drawable drawable2;
        Resources resources;
        int i;
        long j2;
        long j3;
        Context context;
        int i2;
        long j4;
        long j5;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ConflictViewModel conflictViewModel = this.mViewModel;
        Drawable drawable3 = null;
        if ((15 & j) != 0) {
            long j6 = j & 13;
            if (j6 != 0) {
                MutableLiveData<Boolean> mutableLiveDataIsShowAllEffectControl = conflictViewModel != null ? conflictViewModel.isShowAllEffectControl() : null;
                updateLiveDataRegistration(0, mutableLiveDataIsShowAllEffectControl);
                boolean zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataIsShowAllEffectControl != null ? mutableLiveDataIsShowAllEffectControl.getValue() : null);
                if (j6 != 0) {
                    if (zSafeUnbox) {
                        j4 = j | 512;
                        j5 = 2048;
                    } else {
                        j4 = j | 256;
                        j5 = 1024;
                    }
                    j = j4 | j5;
                }
                string2 = this.tvEffectiveShowAll.getResources().getString(zSafeUnbox ? R.string.control_pack_up : R.string.control_show_all);
                if (zSafeUnbox) {
                    context = this.tvEffectiveShowAll.getContext();
                    i2 = R.drawable.rec_up_icon;
                } else {
                    context = this.tvEffectiveShowAll.getContext();
                    i2 = R.drawable.rec_dowm_icon;
                }
                drawable2 = AppCompatResources.getDrawable(context, i2);
            } else {
                drawable2 = null;
                string2 = null;
            }
            long j7 = j & 14;
            if (j7 != 0) {
                MutableLiveData<Boolean> mutableLiveDataIsShowAllControlDetail = conflictViewModel != null ? conflictViewModel.isShowAllControlDetail() : null;
                updateLiveDataRegistration(1, mutableLiveDataIsShowAllControlDetail);
                boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveDataIsShowAllControlDetail != null ? mutableLiveDataIsShowAllControlDetail.getValue() : null);
                if (j7 != 0) {
                    if (zSafeUnbox2) {
                        j2 = j | 32;
                        j3 = 128;
                    } else {
                        j2 = j | 16;
                        j3 = 64;
                    }
                    j = j2 | j3;
                }
                Drawable drawable4 = AppCompatResources.getDrawable(this.tvListShowAll.getContext(), zSafeUnbox2 ? R.drawable.rec_up_icon : R.drawable.rec_dowm_icon);
                if (zSafeUnbox2) {
                    resources = this.tvListShowAll.getResources();
                    i = R.string.control_pack_up;
                } else {
                    resources = this.tvListShowAll.getResources();
                    i = R.string.control_show_all;
                }
                Drawable drawable5 = drawable2;
                string = resources.getString(i);
                drawable = drawable4;
                drawable3 = drawable5;
            } else {
                drawable = null;
                drawable3 = drawable2;
                string = null;
            }
        } else {
            drawable = null;
            string = null;
            string2 = null;
        }
        if ((13 & j) != 0) {
            TextViewBindingAdapter.setDrawableRight(this.tvEffectiveShowAll, drawable3);
            TextViewBindingAdapter.setText(this.tvEffectiveShowAll, string2);
        }
        if ((j & 14) != 0) {
            TextViewBindingAdapter.setDrawableRight(this.tvListShowAll, drawable);
            TextViewBindingAdapter.setText(this.tvListShowAll, string);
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
            return onChangeViewModelIsShowAllEffectControl((MutableLiveData) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeViewModelIsShowAllControlDetail((MutableLiveData) obj, i2);
    }

    @Override
    public boolean setVariable(int i, Object obj) {
        if (BR.viewModel != i) {
            return false;
        }
        setViewModel((ConflictViewModel) obj);
        return true;
    }

    @Override
    public void setViewModel(ConflictViewModel conflictViewModel) {
        this.mViewModel = conflictViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }
}
