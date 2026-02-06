package com.xh.module.taskrewardstu.modules.notification;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.helper.SmartRefreshLayoutHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007H$J\b\u0010%\u001a\u00020\u0015H\u0016J\b\u0010&\u001a\u00020\u0015H\u0016J\u0018\u0010'\u001a\u00020\u00152\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010)H\u0004J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020,H\u0004J\u0010\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u000eH\u0004R'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u00078DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b!\u0010\"¨\u0006/"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/notification/BaseRefreshListActivity;", "VM", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "T", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "()V", "listAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "getListAdapter", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "listAdapter$delegate", "Lkotlin/Lazy;", "loadMoreEnable", "", "onRefreshListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pageIndex", "", "getOnRefreshListener", "()Lkotlin/jvm/functions/Function1;", "setOnRefreshListener", "(Lkotlin/jvm/functions/Function1;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "refreshLayout", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "getRefreshLayout", "()Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "refreshLayout$delegate", "createAdapter", "initListener", "initView", "refreshComplete", "list", "", "refreshError", "exception", "", "setLoadMoreEnable", "enable", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseRefreshListActivity<VM extends BaseViewModel, T> extends BaseActivity<VM> {
    private boolean loadMoreEnable;
    private Function1<? super Integer, Unit> onRefreshListener;
    private int pageIndex;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy refreshLayout = LazyKt.lazy(new Function0<SmartRefreshLayout>(this) {
        final BaseRefreshListActivity<VM, T> this$0;

        {
            super(0);
            this.this$0 = this;
        }

        @Override
        public final SmartRefreshLayout invoke() {
            return (SmartRefreshLayout) this.this$0.findViewById(R.id.smartRefreshLayout);
        }
    });

    private final Lazy recyclerView = LazyKt.lazy(new Function0<RecyclerView>(this) {
        final BaseRefreshListActivity<VM, T> this$0;

        {
            super(0);
            this.this$0 = this;
        }

        @Override
        public final RecyclerView invoke() {
            return (RecyclerView) this.this$0.findViewById(R.id.recyclerView);
        }
    });

    private final Lazy listAdapter = LazyKt.lazy(new Function0<BaseQuickAdapter<T, BaseViewHolder>>(this) {
        final BaseRefreshListActivity<VM, T> this$0;

        {
            super(0);
            this.this$0 = this;
        }

        @Override
        public final BaseQuickAdapter<T, BaseViewHolder> invoke() {
            return this.this$0.createAdapter();
        }
    });

    private static final void m96initListener$lambda1(BaseRefreshListActivity baseRefreshListActivity, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(baseRefreshListActivity, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        baseRefreshListActivity.pageIndex = 0;
        Function1<? super Integer, Unit> function1 = baseRefreshListActivity.onRefreshListener;
        if (function1 == null) {
            return;
        }
        function1.invoke(Integer.valueOf(0 + 1));
    }

    private static final void m97initListener$lambda2(BaseRefreshListActivity baseRefreshListActivity, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(baseRefreshListActivity, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        Function1<? super Integer, Unit> function1 = baseRefreshListActivity.onRefreshListener;
        if (function1 == null) {
            return;
        }
        function1.invoke(Integer.valueOf(baseRefreshListActivity.pageIndex + 1));
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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

    protected abstract BaseQuickAdapter<T, BaseViewHolder> createAdapter();

    protected final BaseQuickAdapter<T, BaseViewHolder> getListAdapter() {
        return (BaseQuickAdapter) this.listAdapter.getValue();
    }

    protected final Function1<Integer, Unit> getOnRefreshListener() {
        return this.onRefreshListener;
    }

    protected final RecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-recyclerView>(...)");
        return (RecyclerView) value;
    }

    protected final SmartRefreshLayout getRefreshLayout() {
        Object value = this.refreshLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-refreshLayout>(...)");
        return (SmartRefreshLayout) value;
    }

    public void initListener() {
        getRefreshLayout().setOnRefreshListener(new OnRefreshListener() {
            @Override
            public final void onRefresh(RefreshLayout refreshLayout) {
                BaseRefreshListActivity.m96initListener$lambda1(this.f$0, refreshLayout);
            }
        });
        getRefreshLayout().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public final void onLoadMore(RefreshLayout refreshLayout) {
                BaseRefreshListActivity.m97initListener$lambda2(this.f$0, refreshLayout);
            }
        });
    }

    @Override
    public void initView() {
        SmartRefreshLayoutHelper.INSTANCE.init(getRefreshLayout(), true);
        getRefreshLayout().autoRefresh();
        getRecyclerView().setAdapter(getListAdapter());
        initListener();
    }

    protected final void refreshComplete(List<T> list) {
        getRefreshLayout().setEnableLoadMore(this.loadMoreEnable);
        boolean z = true;
        int i = this.pageIndex + 1;
        this.pageIndex = i;
        if (i != 1) {
            List<T> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                z = false;
            }
            if (z) {
                getRefreshLayout().finishLoadMoreWithNoMoreData();
                return;
            } else {
                getListAdapter().addData((Collection) list2);
                getRefreshLayout().finishLoadMore();
                return;
            }
        }
        List<T> list3 = list;
        if (list3 != null && !list3.isEmpty()) {
            z = false;
        }
        if (z) {
            getListAdapter().setNewInstance(new ArrayList());
            getListAdapter().setEmptyView(R.layout.taskrewardstu_list_empty_layout_message);
            getRefreshLayout().setEnableLoadMore(false);
        } else {
            getListAdapter().setNewInstance(list);
        }
        getRefreshLayout().finishRefresh();
    }

    protected final void refreshError(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        int i = this.pageIndex + 1;
        this.pageIndex = i;
        if (i == 1) {
            getRefreshLayout().finishRefresh();
        } else {
            getRefreshLayout().finishLoadMore();
        }
    }

    protected final void setLoadMoreEnable(boolean enable) {
        this.loadMoreEnable = enable;
    }

    protected final void setOnRefreshListener(Function1<? super Integer, Unit> function1) {
        this.onRefreshListener = function1;
    }
}
