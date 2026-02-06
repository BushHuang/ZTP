package com.xh.module.taskrewardstu.modules.usertask.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.helper.SmartRefreshLayoutHelper;
import com.xh.module.taskrewardstu.helper.TaskRewardHelper;
import com.xh.module.taskrewardstu.modules.usertask.adapter.StandardTaskAdapter;
import com.xh.module.taskrewardstu.modules.usertask.bean.GradeBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnAddCustomTaskCallBack;
import com.xh.module.taskrewardstu.modules.usertask.helper.CustomTaskHelper;
import com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel;
import com.xh.module.taskrewardstu.pop.MenuPopupWindow;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.FontTextView;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.view.ToastUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/ui/StandardTaskLibActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/modules/usertask/viewmodel/UserTaskViewModel;", "()V", "listAdapter", "Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter;", "getListAdapter", "()Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter;", "setListAdapter", "(Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter;)V", "bindEmptyView", "", "getLayoutResId", "", "initData", "initListener", "initView", "onMenuModeChange", "gradeBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "showGradeSelect", "anchorView", "Landroid/view/View;", "statusBarColor", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StandardTaskLibActivity extends BaseActivity<UserTaskViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public StandardTaskAdapter listAdapter;

    private final void bindEmptyView() {
        View viewInflate = View.inflate(getContext(), R.layout.taskrewardstu_list_empty_layout, null);
        StandardTaskAdapter listAdapter = getListAdapter();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "emptyView");
        listAdapter.setEmptyView(viewInflate);
        getListAdapter().setUseEmpty(false);
    }

    private final void initListener() {
        ViewExtendKt.shakeClickNoMsg((ImageView) _$_findCachedViewById(R.id.back), new Function1<View, Unit>() {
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
                StandardTaskLibActivity.this.finish();
            }
        });
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout);
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
                @Override
                public final void onRefresh(RefreshLayout refreshLayout) {
                    StandardTaskLibActivity.m213initListener$lambda2$lambda1(this.f$0, refreshLayout);
                }
            });
        }
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.item_rl_filter);
        if (relativeLayout != null) {
            ViewExtendKt.shakeClickNoMsg(relativeLayout, new Function1<View, Unit>() {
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
                    StandardTaskLibActivity.this.showGradeSelect(view);
                }
            });
        }
        StandardTaskLibActivity standardTaskLibActivity = this;
        ((UserTaskViewModel) getMViewModel()).isRefresh().observe(standardTaskLibActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StandardTaskLibActivity.m214initListener$lambda3(this.f$0, (Boolean) obj);
            }
        });
        ((UserTaskViewModel) getMViewModel()).getStandardOriginal().observe(standardTaskLibActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StandardTaskLibActivity.m215initListener$lambda4(this.f$0, (List) obj);
            }
        });
        ViewExtendKt.shakeClickNoMsg((LinearLayout) _$_findCachedViewById(R.id.ll_add), new Function1<View, Unit>() {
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
                CustomTaskHelper customTaskHelper = CustomTaskHelper.INSTANCE;
                Context context = StandardTaskLibActivity.this.getContext();
                LibBaseViewModel mViewModel = StandardTaskLibActivity.this.getMViewModel();
                UserTaskBean userTaskBean = new UserTaskBean(null, null, 0, 0, null, null, 0, 0, null, null, 0, 2047, null);
                final StandardTaskLibActivity standardTaskLibActivity2 = StandardTaskLibActivity.this;
                customTaskHelper.showAddCustomTask(context, mViewModel, userTaskBean, new OnAddCustomTaskCallBack() {
                    @Override
                    public void onAddCustomConfirm(final UserTaskBean userTaskBean2) {
                        Intrinsics.checkNotNullParameter(userTaskBean2, "userTaskBean");
                        ArrayList arrayList = new ArrayList();
                        String taskName = userTaskBean2.getTaskName();
                        Intrinsics.checkNotNull(taskName);
                        arrayList.add(taskName);
                        TaskRewardHelper taskRewardHelper = TaskRewardHelper.INSTANCE;
                        Context context2 = standardTaskLibActivity2.getContext();
                        ?? mViewModel2 = standardTaskLibActivity2.getMViewModel();
                        final StandardTaskLibActivity standardTaskLibActivity3 = standardTaskLibActivity2;
                        TaskRewardHelper.judgeName$default(taskRewardHelper, context2, mViewModel2, arrayList, null, new Function0<Unit>() {
                            {
                                super(0);
                            }

                            @Override
                            public Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            public final void invoke2() {
                                ((UserTaskViewModel) standardTaskLibActivity3.getMViewModel()).createMyTask(CollectionsKt.mutableListOf(userTaskBean2));
                            }
                        }, 8, null);
                    }

                    @Override
                    public void onDelete(UserTaskBean userTaskBean2) {
                        OnAddCustomTaskCallBack.DefaultImpls.onDelete(this, userTaskBean2);
                    }
                });
            }
        });
        ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_complete)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                StandardTaskLibActivity.m216initListener$lambda6(this.f$0, view);
            }
        });
        ((UserTaskViewModel) getMViewModel()).getCreateState().observe(standardTaskLibActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StandardTaskLibActivity.m217initListener$lambda7(this.f$0, (String) obj);
            }
        });
    }

    private static final void m213initListener$lambda2$lambda1(StandardTaskLibActivity standardTaskLibActivity, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(standardTaskLibActivity, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        ((UserTaskViewModel) standardTaskLibActivity.getMViewModel()).getUserGrade();
    }

    private static final void m214initListener$lambda3(StandardTaskLibActivity standardTaskLibActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(standardTaskLibActivity, "this$0");
        if (bool.booleanValue()) {
            return;
        }
        ((SmartRefreshLayout) standardTaskLibActivity._$_findCachedViewById(R.id.srlRefreshLayout)).finishRefresh();
    }

    private static final void m215initListener$lambda4(StandardTaskLibActivity standardTaskLibActivity, List list) {
        Intrinsics.checkNotNullParameter(standardTaskLibActivity, "this$0");
        standardTaskLibActivity.getListAdapter().setUseEmpty(true);
        FontTextView fontTextView = (FontTextView) standardTaskLibActivity._$_findCachedViewById(R.id.item_tv_filter);
        if (fontTextView != null) {
            GradeBean checkGrade = ((UserTaskViewModel) standardTaskLibActivity.getMViewModel()).getCheckGrade();
            fontTextView.setText(checkGrade == null ? null : checkGrade.getGradeName());
        }
        if (Intrinsics.areEqual((Object) ((UserTaskViewModel) standardTaskLibActivity.getMViewModel()).isRefresh().getValue(), (Object) true)) {
            standardTaskLibActivity.getListAdapter().setNewInstance(list);
        } else {
            standardTaskLibActivity.getListAdapter().notifyDataSetChanged();
        }
    }

    private static final void m216initListener$lambda6(final StandardTaskLibActivity standardTaskLibActivity, View view) {
        Intrinsics.checkNotNullParameter(standardTaskLibActivity, "this$0");
        ArrayList arrayList = new ArrayList();
        for (UserTaskBean userTaskBean : standardTaskLibActivity.getListAdapter().getCheckTaskBeans()) {
            String taskName = userTaskBean == null ? null : userTaskBean.getTaskName();
            Intrinsics.checkNotNull(taskName);
            arrayList.add(taskName);
        }
        TaskRewardHelper.judgeName$default(TaskRewardHelper.INSTANCE, standardTaskLibActivity.getContext(), standardTaskLibActivity.getMViewModel(), arrayList, null, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                ((UserTaskViewModel) this.this$0.getMViewModel()).createMyTask(this.this$0.getListAdapter().getCheckTaskBeans());
            }
        }, 8, null);
    }

    private static final void m217initListener$lambda7(StandardTaskLibActivity standardTaskLibActivity, String str) {
        Intrinsics.checkNotNullParameter(standardTaskLibActivity, "this$0");
        ToastUtil.showLong(standardTaskLibActivity, "添加常用任务成功");
        standardTaskLibActivity.setResult(-1);
        standardTaskLibActivity.finish();
    }

    private final void onMenuModeChange(GradeBean gradeBean) {
        ((UserTaskViewModel) getMViewModel()).filterTaskByGrade(gradeBean);
    }

    private final void showGradeSelect(View anchorView) {
        ((ImageView) _$_findCachedViewById(R.id.iv_arrow)).setRotation(0.0f);
        ArrayList arrayList = new ArrayList();
        for (final GradeBean gradeBean : ((UserTaskViewModel) getMViewModel()).getGradeList()) {
            String gradeName = gradeBean.getGradeName();
            if (gradeName == null) {
                gradeName = "";
            }
            arrayList.add(new MenuPopupWindow.MenuItemSimple(gradeName, Intrinsics.areEqual(gradeBean, ((UserTaskViewModel) getMViewModel()).getCheckGrade()), new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    this.this$0.onMenuModeChange(gradeBean);
                }
            }));
        }
        MenuPopupWindow<MenuPopupWindow.MenuItemSimple> menuPopupWindowOf = MenuPopupWindow.INSTANCE.of(getContext(), arrayList);
        menuPopupWindowOf.setWidth(CommonExtendKt.dp2px(Float.valueOf(128.0f)));
        menuPopupWindowOf.createPopup();
        menuPopupWindowOf.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public final void onDismiss() {
                StandardTaskLibActivity.m220showGradeSelect$lambda10(this.f$0);
            }
        }).showAtAnchorView(anchorView, 2, 4, 0, CommonExtendKt.dp2px(Float.valueOf(15.0f)));
    }

    private static final void m220showGradeSelect$lambda10(StandardTaskLibActivity standardTaskLibActivity) {
        Intrinsics.checkNotNullParameter(standardTaskLibActivity, "this$0");
        ((ImageView) standardTaskLibActivity._$_findCachedViewById(R.id.iv_arrow)).setRotation(180.0f);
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
        return R.layout.taskrewardstu_activity_standard_task;
    }

    public final StandardTaskAdapter getListAdapter() {
        StandardTaskAdapter standardTaskAdapter = this.listAdapter;
        if (standardTaskAdapter != null) {
            return standardTaskAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listAdapter");
        return null;
    }

    @Override
    protected void initData() {
        super.initData();
        ((SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout)).autoRefresh();
        initListener();
    }

    @Override
    public void initView() {
        super.initView();
        SmartRefreshLayoutHelper.INSTANCE.init((SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout), false);
        ((SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout)).setEnableLoadMore(false);
        setListAdapter(new StandardTaskAdapter(new StandardTaskAdapter.OnCheckChangeListener() {
            @Override
            public void onCheckChange() {
                ((FontAdjustTextView) StandardTaskLibActivity.this._$_findCachedViewById(R.id.tv_complete)).setEnabled(!StandardTaskLibActivity.this.getListAdapter().getCheckTaskBeans().isEmpty());
            }
        }));
        ((RecyclerView) _$_findCachedViewById(R.id.recyclerview)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.recyclerview)).setAdapter(getListAdapter());
        bindEmptyView();
    }

    public final void setListAdapter(StandardTaskAdapter standardTaskAdapter) {
        Intrinsics.checkNotNullParameter(standardTaskAdapter, "<set-?>");
        this.listAdapter = standardTaskAdapter;
    }

    @Override
    public int statusBarColor() {
        return Color.parseColor("#f5f5f5");
    }
}
