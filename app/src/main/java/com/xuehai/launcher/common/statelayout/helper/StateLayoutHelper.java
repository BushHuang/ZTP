package com.xuehai.launcher.common.statelayout.helper;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.common.statelayout.StateLayout;
import com.xuehai.launcher.common.statelayout.bean.StateItemInfo;
import com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder;
import com.xuehai.launcher.common.statelayout.holder.StateLoadingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\"\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\"\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\"\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\"\u0010\u000f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0007¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/common/statelayout/helper/StateLayoutHelper;", "", "()V", "getEmptyView", "Landroid/view/View;", "layoutInflater", "Landroid/view/LayoutInflater;", "item", "Lcom/xuehai/launcher/common/statelayout/bean/StateItemInfo;", "layout", "Lcom/xuehai/launcher/common/statelayout/StateLayout;", "getErrorView", "getLoadingView", "getNoNetworkView", "getTimeOutView", "getView", "view", "parseAttr", "", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "stateLayout", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StateLayoutHelper {
    public static final StateLayoutHelper INSTANCE = new StateLayoutHelper();

    private StateLayoutHelper() {
    }

    @JvmStatic
    public static final View getEmptyView(LayoutInflater layoutInflater, StateItemInfo item, StateLayout layout) {
        ImageView imageView;
        TextView textView;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewInflate = layoutInflater.inflate(R.layout.layout_state_empty, (ViewGroup) layout, false);
        if (item != null) {
            Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
            StateItemViewHolder stateItemViewHolder = new StateItemViewHolder(viewInflate);
            viewInflate.setTag(stateItemViewHolder);
            if (!TextUtils.isEmpty(item.getTip()) && (textView = stateItemViewHolder.tvTip) != null) {
                textView.setText(item.getTip());
            }
            if (item.getResId() != -1 && (imageView = stateItemViewHolder.ivImg) != null) {
                imageView.setImageResource(item.getResId());
            }
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return viewInflate;
    }

    @JvmStatic
    public static final View getErrorView(LayoutInflater layoutInflater, StateItemInfo item, StateLayout layout) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewInflate = layoutInflater.inflate(R.layout.layout_state_error, (ViewGroup) layout, false);
        StateLayoutHelper stateLayoutHelper = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return stateLayoutHelper.getView(item, layout, viewInflate);
    }

    @JvmStatic
    public static final View getLoadingView(LayoutInflater layoutInflater, StateItemInfo item, StateLayout layout) {
        TextView textView;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewInflate = layoutInflater.inflate(R.layout.layout_state_loading, (ViewGroup) layout, false);
        if (item != null) {
            Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
            StateLoadingViewHolder stateLoadingViewHolder = new StateLoadingViewHolder(viewInflate);
            viewInflate.setTag(stateLoadingViewHolder);
            ProgressBar progressBar = new ProgressBar(viewInflate.getContext());
            FrameLayout frameLayout = stateLoadingViewHolder.frameLayout;
            if (frameLayout != null) {
                frameLayout.addView(progressBar);
            }
            if (!TextUtils.isEmpty(item.getTip()) && (textView = stateLoadingViewHolder.tvTip) != null) {
                textView.setText(item.getTip());
            }
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return viewInflate;
    }

    @JvmStatic
    public static final View getNoNetworkView(LayoutInflater layoutInflater, StateItemInfo item, StateLayout layout) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewInflate = layoutInflater.inflate(R.layout.layout_state_no_network, (ViewGroup) layout, false);
        StateLayoutHelper stateLayoutHelper = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return stateLayoutHelper.getView(item, layout, viewInflate);
    }

    @JvmStatic
    public static final View getTimeOutView(LayoutInflater layoutInflater, StateItemInfo item, StateLayout layout) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewInflate = layoutInflater.inflate(R.layout.layout_state_error, (ViewGroup) layout, false);
        StateLayoutHelper stateLayoutHelper = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return stateLayoutHelper.getView(item, layout, viewInflate);
    }

    private final View getView(StateItemInfo item, final StateLayout layout, View view) {
        ImageView imageView;
        TextView textView;
        if (item != null) {
            StateItemViewHolder stateItemViewHolder = new StateItemViewHolder(view);
            view.setTag(stateItemViewHolder);
            if (!TextUtils.isEmpty(item.getTip()) && (textView = stateItemViewHolder.tvTip) != null) {
                textView.setText(item.getTip());
            }
            if (item.getResId() != -1 && (imageView = stateItemViewHolder.ivImg) != null) {
                imageView.setImageResource(item.getResId());
            }
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    StateLayoutHelper.m540getView$lambda0(layout, view2);
                }
            });
        }
        return view;
    }

    private static final void m540getView$lambda0(StateLayout stateLayout, View view) {
        Intrinsics.checkNotNullParameter(stateLayout, "$layout");
        StateLayout.OnViewRefreshListener refreshLListener = stateLayout.getRefreshLListener();
        if (refreshLListener != null) {
            refreshLListener.refreshClick();
        }
    }

    @JvmStatic
    public static final void parseAttr(Context context, AttributeSet attrs, StateLayout stateLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stateLayout, "stateLayout");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.StateLayout, 0, 0);
        try {
            stateLayout.setErrorItem(new StateItemInfo(typedArrayObtainStyledAttributes.getResourceId(R.styleable.StateLayout_errorImg, -1), typedArrayObtainStyledAttributes.getString(R.styleable.StateLayout_errorText)));
            stateLayout.setTimeOutItem(new StateItemInfo(typedArrayObtainStyledAttributes.getResourceId(R.styleable.StateLayout_timeOutImg, -1), typedArrayObtainStyledAttributes.getString(R.styleable.StateLayout_timeOutText)));
            stateLayout.setEmptyItem(new StateItemInfo(typedArrayObtainStyledAttributes.getResourceId(R.styleable.StateLayout_emptyImg, -1), typedArrayObtainStyledAttributes.getString(R.styleable.StateLayout_emptyText)));
            stateLayout.setNoNetworkItem(new StateItemInfo(typedArrayObtainStyledAttributes.getResourceId(R.styleable.StateLayout_noNetworkImg, -1), typedArrayObtainStyledAttributes.getString(R.styleable.StateLayout_noNetworkText)));
            stateLayout.setLoginItem(new StateItemInfo(typedArrayObtainStyledAttributes.getResourceId(R.styleable.StateLayout_loginImg, -1), typedArrayObtainStyledAttributes.getString(R.styleable.StateLayout_loginText)));
            stateLayout.setLoadingItem(new StateItemInfo(0, typedArrayObtainStyledAttributes.getString(R.styleable.StateLayout_loadingText), 1, null));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
