package com.xh.module.taskrewardstu.modules.plan.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.helper.SmartRefreshLayoutHelper;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.plan.adapter.MyStudyPlanAdapter;
import com.xh.module.taskrewardstu.modules.plan.http.res.StudyPlanBean;
import com.xh.module.taskrewardstu.modules.plan.util.ScreenUtils;
import com.xh.module.taskrewardstu.modules.plan.viewmodels.MyStudyPlanViewModel;
import com.xh.module.taskrewardstu.pop.PlanPopupWindow;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.SmartRefreshLayoutExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/ui/MyStudyPlanAct;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/modules/plan/viewmodels/MyStudyPlanViewModel;", "Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter$CallBack;", "()V", "listAdapter", "Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter;", "getListAdapter", "()Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter;", "listAdapter$delegate", "Lkotlin/Lazy;", "getLayoutResId", "", "goPlanDetail", "", "item", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;", "goPoP", "view", "Landroid/view/View;", "initList", "initListener", "initRegisterLiveData", "initView", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyStudyPlanAct extends BaseActivity<MyStudyPlanViewModel> implements MyStudyPlanAdapter.CallBack {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy listAdapter = LazyKt.lazy(new Function0<MyStudyPlanAdapter>() {
        {
            super(0);
        }

        @Override
        public final MyStudyPlanAdapter invoke() {
            MyStudyPlanAdapter myStudyPlanAdapter = new MyStudyPlanAdapter();
            myStudyPlanAdapter.setCallBack(this.this$0);
            return myStudyPlanAdapter;
        }
    });

    private final MyStudyPlanAdapter getListAdapter() {
        return (MyStudyPlanAdapter) this.listAdapter.getValue();
    }

    private final void initList() {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout);
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setEnableLoadMore(false);
            SmartRefreshLayoutHelper.INSTANCE.init(smartRefreshLayout, false);
            smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
                @Override
                public final void onRefresh(RefreshLayout refreshLayout) {
                    MyStudyPlanAct.m133initList$lambda1$lambda0(this.f$0, refreshLayout);
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rcv);
        if (recyclerView == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setHasFixedSize(true);
        final int iDp2px = CommonExtendKt.dp2px((Number) 10);
        final int iDp2px2 = CommonExtendKt.dp2px((Number) 0);
        final int iDp2px3 = CommonExtendKt.dp2px((Number) 10);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.top = iDp2px;
                outRect.left = iDp2px2;
                outRect.right = iDp2px2;
                outRect.bottom = iDp2px3;
            }
        });
        MyStudyPlanAdapter listAdapter = getListAdapter();
        View viewInflate = View.inflate(recyclerView.getContext(), R.layout.taskrewardstu_view_my_plan_empty, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(\n               …   null\n                )");
        listAdapter.setEmptyView(viewInflate);
        getListAdapter().setUseEmpty(false);
        recyclerView.setAdapter(getListAdapter());
    }

    private static final void m133initList$lambda1$lambda0(MyStudyPlanAct myStudyPlanAct, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(myStudyPlanAct, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        ((MyStudyPlanViewModel) myStudyPlanAct.getMViewModel()).onRefresh();
    }

    private final void initListener() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.back);
        if (imageView == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                MyStudyPlanAct.this.finish();
            }
        });
    }

    private final void initRegisterLiveData() {
        ((MyStudyPlanViewModel) getMViewModel()).getListDataLV().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                MyStudyPlanAct.m134initRegisterLiveData$lambda3(this.f$0, (MyStudyPlanViewModel.ListResult) obj);
            }
        });
    }

    private static final void m134initRegisterLiveData$lambda3(MyStudyPlanAct myStudyPlanAct, MyStudyPlanViewModel.ListResult listResult) {
        Intrinsics.checkNotNullParameter(myStudyPlanAct, "this$0");
        myStudyPlanAct.getListAdapter().setUseEmpty(true);
        myStudyPlanAct.getListAdapter().setList(listResult.getListData());
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) myStudyPlanAct._$_findCachedViewById(R.id.srlRefreshLayout);
        if (smartRefreshLayout == null) {
            return;
        }
        SmartRefreshLayoutExtendKt.finish(smartRefreshLayout);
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

    @Override
    public int getLayoutResId() {
        return R.layout.taskrewardstu_act_my_study_plan;
    }

    @Override
    public void goPlanDetail(StudyPlanBean item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isWorking() && item.isExiting()) {
            ToastExtendKt.toast$default("计划已开始", false, 1, (Object) null);
        } else {
            RouterManager.INSTANCE.openPlanDetail(this, Integer.valueOf(item.getPlanType()), item.getPlanId(), item.getSubPlanId());
        }
    }

    @Override
    public void goPoP(StudyPlanBean item, View view) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        boolean z = ScreenUtils.INSTANCE.getScreenHeight(this) / 2 > iArr[1];
        PlanPopupWindow.Companion companion = PlanPopupWindow.INSTANCE;
        Context context = getContext();
        ArrayList planGoals = item.getPlanGoals();
        if (planGoals == null) {
            planGoals = new ArrayList();
        }
        PlanPopupWindow planPopupWindowOf = companion.of(context, planGoals);
        planPopupWindowOf.setWidth(CommonExtendKt.dp2px(Float.valueOf(270.0f)));
        planPopupWindowOf.createPopup();
        planPopupWindowOf.showAtAnchorView(view, z ? 3 : 4, 3, view.getWidth() + CommonExtendKt.dp2px(Float.valueOf(20.0f)), CommonExtendKt.dp2px(Float.valueOf(z ? -12.0f : 12.0f)));
    }

    @Override
    public void initView() {
        super.initView();
        initList();
        initRegisterLiveData();
        initListener();
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout);
        if (smartRefreshLayout == null) {
            return;
        }
        smartRefreshLayout.autoRefresh();
    }
}
