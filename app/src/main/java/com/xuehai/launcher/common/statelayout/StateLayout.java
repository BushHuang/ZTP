package com.xuehai.launcher.common.statelayout;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xh.xhcore.common.util.DensityUtil;
import com.xuehai.launcher.common.statelayout.anim.StateViewAnimProvider;
import com.xuehai.launcher.common.statelayout.bean.StateItemInfo;
import com.xuehai.launcher.common.statelayout.helper.StateAnimHelper;
import com.xuehai.launcher.common.statelayout.helper.StateLayoutHelper;
import com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder;
import com.xuehai.launcher.common.statelayout.holder.StateLoadingViewHolder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 ^2\u00020\u0001:\u0002^_B\u001b\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u000200H\u0016J\u0018\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\bH\u0016J \u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u000200H\u0016J \u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\bH\u0016J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0016J \u00104\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u000200H\u0014J(\u00104\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u0002002\u0006\u00105\u001a\u00020\u0016H\u0014J\u0010\u00106\u001a\u00020-2\u0006\u00107\u001a\u00020\u000bH\u0002J\u0014\u00108\u001a\u00020-2\f\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010:J\u001a\u0010;\u001a\u00020-2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010<\u001a\u00020-2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010=\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010>\u001a\u00020-2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010?\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u00010\u000b2\u0006\u0010@\u001a\u00020\u0016J\u0010\u0010A\u001a\u00020-2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010B\u001a\u00020-2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010C\u001a\u00020-2\b\u0010D\u001a\u0004\u0018\u00010 J\u0010\u0010E\u001a\u00020-2\b\u0010F\u001a\u0004\u0018\u00010)J\u0010\u0010G\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010H\u001a\u00020-2\u0006\u0010I\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010KJ\u0016\u0010H\u001a\u00020-2\u0006\u0010I\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bJ\u0016\u0010M\u001a\u00020-2\u0006\u0010I\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bJ\u0018\u0010M\u001a\u00020-2\u0006\u0010I\u001a\u00020\b2\b\u0010O\u001a\u0004\u0018\u00010PJ\u0010\u0010Q\u001a\u00020-2\b\u0010R\u001a\u0004\u0018\u00010$J\u0006\u0010S\u001a\u00020-J\u000e\u0010T\u001a\u00020-2\u0006\u00107\u001a\u00020\u000bJ\u0006\u0010U\u001a\u00020-J\u000e\u0010U\u001a\u00020-2\u0006\u0010V\u001a\u00020\bJ\u0016\u0010U\u001a\u00020-2\u0006\u0010V\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bJ\u0010\u0010U\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010PJ\u0018\u0010U\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010P2\u0006\u0010L\u001a\u00020\bJ\u0006\u0010X\u001a\u00020-J\u000e\u0010X\u001a\u00020-2\u0006\u0010V\u001a\u00020\bJ\u0016\u0010X\u001a\u00020-2\u0006\u0010V\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bJ\u0010\u0010X\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010PJ\u0018\u0010X\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010P2\u0006\u0010L\u001a\u00020\bJ\u0006\u0010Y\u001a\u00020-J\u0010\u0010Y\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010Y\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u00010\u000b2\u0006\u0010@\u001a\u00020\u0016J\u000e\u0010Y\u001a\u00020-2\u0006\u0010V\u001a\u00020\bJ\u0010\u0010Y\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010PJ\u0006\u0010Z\u001a\u00020-J\u000e\u0010Z\u001a\u00020-2\u0006\u0010V\u001a\u00020\bJ\u0016\u0010Z\u001a\u00020-2\u0006\u0010V\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bJ\u0010\u0010Z\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010PJ\u0018\u0010Z\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010P2\u0006\u0010L\u001a\u00020\bJ\u0006\u0010[\u001a\u00020-J\u000e\u0010[\u001a\u00020-2\u0006\u0010V\u001a\u00020\bJ\u0016\u0010[\u001a\u00020-2\u0006\u0010V\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bJ\u0010\u0010[\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010PJ\u0006\u0010\\\u001a\u00020-J\u0006\u0010]\u001a\u00020-J\u000e\u0010]\u001a\u00020-2\u0006\u0010V\u001a\u00020\bJ\u0016\u0010]\u001a\u00020-2\u0006\u0010V\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bJ\u0010\u0010]\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010PJ\u0018\u0010]\u001a\u00020-2\b\u0010W\u001a\u0004\u0018\u00010P2\u0006\u0010L\u001a\u00020\bR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u000f\u001a\u0004\u0018\u00010 @BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\"\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u000f\u001a\u0004\u0018\u00010$@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/xuehai/launcher/common/statelayout/StateLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "contentView", "Landroid/view/View;", "currentShowingView", "emptyItem", "Lcom/xuehai/launcher/common/statelayout/bean/StateItemInfo;", "<set-?>", "emptyView", "getEmptyView", "()Landroid/view/View;", "errorItem", "errorView", "isUseAnimation", "", "()Z", "setUseAnimation", "(Z)V", "loadingItem", "loadingView", "loginItem", "loginView", "noNetworkItem", "notNetworkView", "Lcom/xuehai/launcher/common/statelayout/StateLayout$OnViewRefreshListener;", "refreshLListener", "getRefreshLListener", "()Lcom/xuehai/launcher/common/statelayout/StateLayout$OnViewRefreshListener;", "Lcom/xuehai/launcher/common/statelayout/anim/StateViewAnimProvider;", "stateViewAnimProvider", "getStateViewAnimProvider", "()Lcom/xuehai/launcher/common/statelayout/anim/StateViewAnimProvider;", "swipeRefreshView", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "timeOutItem", "timeOutView", "addView", "", "child", "params", "Landroid/view/ViewGroup$LayoutParams;", "index", "width", "height", "addViewInLayout", "preventRequestLayout", "checkIsContentView", "view", "correctEmpty", "list", "", "init", "setEmptyItem", "setErrorItem", "setLoadingItem", "setLoadingView", "showTip", "setLoginItem", "setNoNetworkItem", "setRefreshListener", "listener", "setRefreshView", "swipeRefreshLayout", "setTimeOutItem", "setTipImg", "type", "drawable", "Landroid/graphics/drawable/Drawable;", "imgId", "setTipText", "textId", "text", "", "setViewSwitchAnimProvider", "animProviderState", "showContentView", "showCustomView", "showEmptyView", "msgId", "msg", "showErrorView", "showLoadingView", "showLoginView", "showNoNetworkView", "showRefreshView", "showTimeoutView", "Companion", "OnViewRefreshListener", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StateLayout extends FrameLayout {
    public static final int EMPTY = 2;
    public static final int ERROR = 1;
    public static final int LOADING = 5;
    public static final int LOGIN = 6;
    public static final int NOT_NETWORK = 4;
    public static final int TIMEOUT = 3;
    public Map<Integer, View> _$_findViewCache;
    private View contentView;
    private View currentShowingView;
    private StateItemInfo emptyItem;
    private View emptyView;
    private StateItemInfo errorItem;
    private View errorView;
    private boolean isUseAnimation;
    private StateItemInfo loadingItem;
    private View loadingView;
    private StateItemInfo loginItem;
    private final View loginView;
    private StateItemInfo noNetworkItem;
    private View notNetworkView;
    private OnViewRefreshListener refreshLListener;
    private StateViewAnimProvider stateViewAnimProvider;
    private SwipeRefreshLayout swipeRefreshView;
    private StateItemInfo timeOutItem;
    private View timeOutView;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/common/statelayout/StateLayout$OnViewRefreshListener;", "", "loginClick", "", "refreshClick", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnViewRefreshListener {
        void loginClick();

        void refreshClick();
    }

    public StateLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public StateLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        init(context, attributeSet);
    }

    public StateLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        init(context, attributeSet);
    }

    public StateLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void checkIsContentView(View view) {
        if (this.contentView != null || view == this.errorView || view == this.notNetworkView || view == this.loadingView || view == this.timeOutView || view == this.loginView || view == this.emptyView) {
            return;
        }
        this.contentView = view;
        this.currentShowingView = view;
    }

    private final void init(Context context, AttributeSet attrs) {
        StateLayoutHelper.parseAttr(context, attrs, this);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "inflater");
        this.errorView = StateLayoutHelper.getErrorView(layoutInflaterFrom, this.errorItem, this);
        this.emptyView = StateLayoutHelper.getEmptyView(layoutInflaterFrom, this.emptyItem, this);
        this.notNetworkView = StateLayoutHelper.getNoNetworkView(layoutInflaterFrom, this.noNetworkItem, this);
        this.timeOutView = StateLayoutHelper.getTimeOutView(layoutInflaterFrom, this.timeOutItem, this);
        this.loadingView = StateLayoutHelper.getLoadingView(layoutInflaterFrom, this.loadingItem, this);
    }

    private static final void m539showRefreshView$lambda0(StateLayout stateLayout) {
        Intrinsics.checkNotNullParameter(stateLayout, "this$0");
        SwipeRefreshLayout swipeRefreshLayout = stateLayout.swipeRefreshView;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(true);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public void addView(View child) {
        if (child == null) {
            return;
        }
        checkIsContentView(child);
        super.addView(child);
    }

    @Override
    public void addView(View child, int index) {
        Intrinsics.checkNotNullParameter(child, "child");
        checkIsContentView(child);
        super.addView(child, index);
    }

    @Override
    public void addView(View child, int width, int height) {
        Intrinsics.checkNotNullParameter(child, "child");
        checkIsContentView(child);
        super.addView(child, width, height);
    }

    @Override
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        checkIsContentView(child);
        super.addView(child, index, params);
    }

    @Override
    public void addView(View child, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        checkIsContentView(child);
        super.addView(child, params);
    }

    @Override
    protected boolean addViewInLayout(View child, int index, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        checkIsContentView(child);
        return super.addViewInLayout(child, index, params);
    }

    @Override
    protected boolean addViewInLayout(View child, int index, ViewGroup.LayoutParams params, boolean preventRequestLayout) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        checkIsContentView(child);
        return super.addViewInLayout(child, index, params, preventRequestLayout);
    }

    public final void correctEmpty(List<?> list) {
        if (list == null || list.isEmpty()) {
            View view = this.emptyView;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = DensityUtil.dp2px(160.0f);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public final View getEmptyView() {
        return this.emptyView;
    }

    public final OnViewRefreshListener getRefreshLListener() {
        return this.refreshLListener;
    }

    public final StateViewAnimProvider getStateViewAnimProvider() {
        return this.stateViewAnimProvider;
    }

    public final boolean getIsUseAnimation() {
        return this.isUseAnimation;
    }

    public final void setEmptyItem(StateItemInfo emptyItem) {
        this.emptyItem = emptyItem;
    }

    public final void setErrorItem(StateItemInfo errorItem) {
        this.errorItem = errorItem;
    }

    public final void setLoadingItem(StateItemInfo loadingItem) {
        this.loadingItem = loadingItem;
    }

    public final void setLoadingView(View view, boolean showTip) {
        View view2 = this.loadingView;
        Object tag = view2 != null ? view2.getTag() : null;
        if (tag == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateLoadingViewHolder");
        }
        StateLoadingViewHolder stateLoadingViewHolder = (StateLoadingViewHolder) tag;
        if (view != null) {
            FrameLayout frameLayout = stateLoadingViewHolder.frameLayout;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            FrameLayout frameLayout2 = stateLoadingViewHolder.frameLayout;
            if (frameLayout2 != null) {
                frameLayout2.addView(view);
            }
        }
        if (showTip) {
            TextView textView = stateLoadingViewHolder.tvTip;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        TextView textView2 = stateLoadingViewHolder.tvTip;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void setLoginItem(StateItemInfo loginItem) {
        this.loginItem = loginItem;
    }

    public final void setNoNetworkItem(StateItemInfo noNetworkItem) {
        this.noNetworkItem = noNetworkItem;
    }

    public final void setRefreshListener(OnViewRefreshListener listener) {
        this.refreshLListener = listener;
    }

    public final void setRefreshView(SwipeRefreshLayout swipeRefreshLayout) {
        if (swipeRefreshLayout != null) {
            this.swipeRefreshView = swipeRefreshLayout;
        }
    }

    public final void setTimeOutItem(StateItemInfo timeOutItem) {
        this.timeOutItem = timeOutItem;
    }

    public final void setTipImg(int type, int imgId) {
        Object tag;
        if (type == 1) {
            View view = this.errorView;
            tag = view != null ? view.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView = ((StateItemViewHolder) tag).ivImg;
            if (imageView != null) {
                imageView.setImageResource(imgId);
                return;
            }
            return;
        }
        if (type == 2) {
            View view2 = this.emptyView;
            tag = view2 != null ? view2.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView2 = ((StateItemViewHolder) tag).ivImg;
            if (imageView2 != null) {
                imageView2.setImageResource(imgId);
                return;
            }
            return;
        }
        if (type == 3) {
            View view3 = this.timeOutView;
            tag = view3 != null ? view3.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView3 = ((StateItemViewHolder) tag).ivImg;
            if (imageView3 != null) {
                imageView3.setImageResource(imgId);
                return;
            }
            return;
        }
        if (type == 4) {
            View view4 = this.notNetworkView;
            tag = view4 != null ? view4.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView4 = ((StateItemViewHolder) tag).ivImg;
            if (imageView4 != null) {
                imageView4.setImageResource(imgId);
                return;
            }
            return;
        }
        if (type != 6) {
            return;
        }
        View view5 = this.loginView;
        tag = view5 != null ? view5.getTag() : null;
        if (tag == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
        }
        ImageView imageView5 = ((StateItemViewHolder) tag).ivImg;
        if (imageView5 != null) {
            imageView5.setImageResource(imgId);
        }
    }

    public final void setTipImg(int type, Drawable drawable) {
        Object tag;
        if (type == 1) {
            View view = this.errorView;
            tag = view != null ? view.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView = ((StateItemViewHolder) tag).ivImg;
            if (imageView == null) {
                return;
            }
            imageView.setBackground(drawable);
            return;
        }
        if (type == 2) {
            View view2 = this.emptyView;
            tag = view2 != null ? view2.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView2 = ((StateItemViewHolder) tag).ivImg;
            if (imageView2 == null) {
                return;
            }
            imageView2.setBackground(drawable);
            return;
        }
        if (type == 3) {
            View view3 = this.timeOutView;
            tag = view3 != null ? view3.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView3 = ((StateItemViewHolder) tag).ivImg;
            if (imageView3 == null) {
                return;
            }
            imageView3.setBackground(drawable);
            return;
        }
        if (type == 4) {
            View view4 = this.notNetworkView;
            tag = view4 != null ? view4.getTag() : null;
            if (tag == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
            }
            ImageView imageView4 = ((StateItemViewHolder) tag).ivImg;
            if (imageView4 == null) {
                return;
            }
            imageView4.setBackground(drawable);
            return;
        }
        if (type != 6) {
            return;
        }
        View view5 = this.loginView;
        tag = view5 != null ? view5.getTag() : null;
        if (tag == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
        }
        ImageView imageView5 = ((StateItemViewHolder) tag).ivImg;
        if (imageView5 == null) {
            return;
        }
        imageView5.setBackground(drawable);
    }

    public final void setTipText(int type, int textId) {
        Object tag;
        switch (type) {
            case 1:
                View view = this.errorView;
                tag = view != null ? view.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView = ((StateItemViewHolder) tag).tvTip;
                if (textView != null) {
                    textView.setText(textId);
                    return;
                }
                return;
            case 2:
                View view2 = this.emptyView;
                tag = view2 != null ? view2.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView2 = ((StateItemViewHolder) tag).tvTip;
                if (textView2 != null) {
                    textView2.setText(textId);
                    return;
                }
                return;
            case 3:
                View view3 = this.timeOutView;
                tag = view3 != null ? view3.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView3 = ((StateItemViewHolder) tag).tvTip;
                if (textView3 != null) {
                    textView3.setText(textId);
                    return;
                }
                return;
            case 4:
                View view4 = this.notNetworkView;
                tag = view4 != null ? view4.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView4 = ((StateItemViewHolder) tag).tvTip;
                if (textView4 != null) {
                    textView4.setText(textId);
                    return;
                }
                return;
            case 5:
                View view5 = this.loadingView;
                tag = view5 != null ? view5.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateLoadingViewHolder");
                }
                TextView textView5 = ((StateLoadingViewHolder) tag).tvTip;
                if (textView5 != null) {
                    textView5.setText(textId);
                    return;
                }
                return;
            case 6:
                View view6 = this.loginView;
                tag = view6 != null ? view6.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView6 = ((StateItemViewHolder) tag).tvTip;
                if (textView6 != null) {
                    textView6.setText(textId);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void setTipText(int type, String text) {
        Object tag;
        if (text == null) {
            return;
        }
        switch (type) {
            case 1:
                View view = this.errorView;
                tag = view != null ? view.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView = ((StateItemViewHolder) tag).tvTip;
                if (textView == null) {
                    return;
                }
                textView.setText(text);
                return;
            case 2:
                View view2 = this.emptyView;
                tag = view2 != null ? view2.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView2 = ((StateItemViewHolder) tag).tvTip;
                if (textView2 == null) {
                    return;
                }
                textView2.setText(text);
                return;
            case 3:
                View view3 = this.timeOutView;
                tag = view3 != null ? view3.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView3 = ((StateItemViewHolder) tag).tvTip;
                if (textView3 == null) {
                    return;
                }
                textView3.setText(text);
                return;
            case 4:
                View view4 = this.notNetworkView;
                tag = view4 != null ? view4.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView4 = ((StateItemViewHolder) tag).tvTip;
                if (textView4 == null) {
                    return;
                }
                textView4.setText(text);
                return;
            case 5:
                View view5 = this.loadingView;
                tag = view5 != null ? view5.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateLoadingViewHolder");
                }
                TextView textView5 = ((StateLoadingViewHolder) tag).tvTip;
                if (textView5 == null) {
                    return;
                }
                textView5.setText(text);
                return;
            case 6:
                View view6 = this.loginView;
                tag = view6 != null ? view6.getTag() : null;
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.statelayout.holder.StateItemViewHolder");
                }
                TextView textView6 = ((StateItemViewHolder) tag).tvTip;
                if (textView6 == null) {
                    return;
                }
                textView6.setText(text);
                return;
            default:
                return;
        }
    }

    public final void setUseAnimation(boolean z) {
        this.isUseAnimation = z;
    }

    public final void setViewSwitchAnimProvider(StateViewAnimProvider animProviderState) {
        if (animProviderState != null) {
            this.stateViewAnimProvider = animProviderState;
        }
    }

    public final void showContentView() {
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.contentView);
        this.currentShowingView = this.contentView;
    }

    public final void showCustomView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() == null) {
            addView(view);
        } else {
            view.setLayoutParams(getLayoutParams());
        }
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, view);
        this.currentShowingView = view;
    }

    public final void showEmptyView() {
        View view = this.emptyView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.emptyView);
        }
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.emptyView);
        this.currentShowingView = this.emptyView;
    }

    public final void showEmptyView(int msgId) {
        View view = this.emptyView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.emptyView);
        }
        setTipText(2, msgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.emptyView);
        this.currentShowingView = this.emptyView;
    }

    public final void showEmptyView(int msgId, int imgId) {
        View view = this.emptyView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.emptyView);
        }
        setTipText(2, msgId);
        setTipImg(2, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.emptyView);
        this.currentShowingView = this.emptyView;
    }

    public final void showEmptyView(String msg) {
        View view = this.emptyView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.emptyView);
        }
        setTipText(2, msg);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.emptyView);
        this.currentShowingView = this.emptyView;
    }

    public final void showEmptyView(String msg, int imgId) {
        View view = this.emptyView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.emptyView);
        }
        setTipText(2, msg);
        setTipImg(2, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.emptyView);
        this.currentShowingView = this.emptyView;
    }

    public final void showErrorView() {
        View view = this.errorView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.errorView);
        }
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.errorView);
        this.currentShowingView = this.errorView;
    }

    public final void showErrorView(int msgId) {
        View view = this.errorView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.errorView);
        }
        setTipText(1, msgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.errorView);
        this.currentShowingView = this.errorView;
    }

    public final void showErrorView(int msgId, int imgId) {
        View view = this.errorView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.errorView);
        }
        setTipText(1, msgId);
        setTipImg(1, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.errorView);
        this.currentShowingView = this.errorView;
    }

    public final void showErrorView(String msg) {
        View view = this.errorView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.errorView);
        }
        setTipText(1, msg);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.errorView);
        this.currentShowingView = this.errorView;
    }

    public final void showErrorView(String msg, int imgId) {
        View view = this.errorView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.errorView);
        }
        setTipText(1, msg);
        setTipImg(1, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.errorView);
        this.currentShowingView = this.errorView;
    }

    public final void showLoadingView() {
        View view = this.loadingView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loadingView);
        }
        setLoadingView(null, true);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loadingView);
        this.currentShowingView = this.loadingView;
    }

    public final void showLoadingView(int msgId) {
        View view = this.loadingView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loadingView);
        }
        setTipText(5, msgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loadingView);
        this.currentShowingView = this.loadingView;
    }

    public final void showLoadingView(View view) {
        View view2 = this.loadingView;
        if ((view2 != null ? view2.getParent() : null) == null) {
            addView(this.loadingView);
        }
        setLoadingView(view, true);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loadingView);
        this.currentShowingView = this.loadingView;
    }

    public final void showLoadingView(View view, boolean showTip) {
        View view2 = this.loadingView;
        if ((view2 != null ? view2.getParent() : null) == null) {
            addView(this.loadingView);
        }
        setLoadingView(view, showTip);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loadingView);
        this.currentShowingView = this.loadingView;
    }

    public final void showLoadingView(String msg) {
        View view = this.loadingView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loadingView);
        }
        setTipText(5, msg);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loadingView);
        this.currentShowingView = this.loadingView;
    }

    public final void showLoginView() {
        View view = this.loginView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loginView);
        }
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loginView);
        this.currentShowingView = this.loginView;
    }

    public final void showLoginView(int msgId) {
        View view = this.loginView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loginView);
        }
        setTipText(6, msgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loginView);
        this.currentShowingView = this.loginView;
    }

    public final void showLoginView(int msgId, int imgId) {
        View view = this.loginView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loginView);
        }
        setTipText(6, msgId);
        setTipImg(6, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loginView);
        this.currentShowingView = this.loginView;
    }

    public final void showLoginView(String msg) {
        View view = this.loginView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loginView);
        }
        setTipText(6, msg);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loginView);
        this.currentShowingView = this.loginView;
    }

    public final void showLoginView(String msg, int imgId) {
        View view = this.loginView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.loginView);
        }
        setTipText(6, msg);
        setTipImg(6, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.loginView);
        this.currentShowingView = this.loginView;
    }

    public final void showNoNetworkView() {
        View view = this.notNetworkView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.notNetworkView);
        }
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.notNetworkView);
        this.currentShowingView = this.notNetworkView;
    }

    public final void showNoNetworkView(int msgId) {
        View view = this.notNetworkView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.notNetworkView);
        }
        setTipText(4, msgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.notNetworkView);
        this.currentShowingView = this.notNetworkView;
    }

    public final void showNoNetworkView(int msgId, int imgId) {
        View view = this.notNetworkView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.notNetworkView);
        }
        setTipText(4, msgId);
        setTipImg(4, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.notNetworkView);
        this.currentShowingView = this.notNetworkView;
    }

    public final void showNoNetworkView(String msg) {
        View view = this.notNetworkView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.notNetworkView);
        }
        setTipText(4, msg);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.notNetworkView);
        this.currentShowingView = this.notNetworkView;
    }

    public final void showRefreshView() {
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshView;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.post(new Runnable() {
                @Override
                public final void run() {
                    StateLayout.m539showRefreshView$lambda0(this.f$0);
                }
            });
        }
    }

    public final void showTimeoutView() {
        View view = this.timeOutView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.timeOutView);
        }
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.timeOutView);
        this.currentShowingView = this.timeOutView;
    }

    public final void showTimeoutView(int msgId) {
        View view = this.timeOutView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.timeOutView);
        }
        setTipText(3, msgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.timeOutView);
        this.currentShowingView = this.timeOutView;
    }

    public final void showTimeoutView(int msgId, int imgId) {
        View view = this.timeOutView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.timeOutView);
        }
        setTipText(3, msgId);
        setTipImg(3, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.timeOutView);
        this.currentShowingView = this.timeOutView;
    }

    public final void showTimeoutView(String msg) {
        View view = this.timeOutView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.timeOutView);
        }
        setTipText(3, msg);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.timeOutView);
        this.currentShowingView = this.timeOutView;
    }

    public final void showTimeoutView(String msg, int imgId) {
        View view = this.timeOutView;
        if ((view != null ? view.getParent() : null) == null) {
            addView(this.timeOutView);
        }
        setTipText(3, msg);
        setTipImg(3, imgId);
        StateAnimHelper.switchViewByAnim(this.isUseAnimation, this.stateViewAnimProvider, this.currentShowingView, this.timeOutView);
        this.currentShowingView = this.timeOutView;
    }
}
