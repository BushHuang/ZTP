package com.xh.module.taskrewardstu.modules.usertask.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.event.RefreshChooseTaskEvent;
import com.xh.module.taskrewardstu.guide.CommonTaskGuideView;
import com.xh.module.taskrewardstu.guide.GuideView;
import com.xh.module.taskrewardstu.helper.SmartRefreshLayoutHelper;
import com.xh.module.taskrewardstu.helper.TaskRewardHelper;
import com.xh.module.taskrewardstu.mmkv.MMKVHelper;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.module.taskrewardstu.modules.usertask.adapter.MyTaskAdapter;
import com.xh.module.taskrewardstu.modules.usertask.adapter.OnChildItemClickListener;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnAddCustomTaskCallBack;
import com.xh.module.taskrewardstu.modules.usertask.dialog.StandardTaskLibDialog;
import com.xh.module.taskrewardstu.modules.usertask.helper.CustomTaskHelper;
import com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0014J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\"\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u000fH\u0016J\u0018\u0010\u001d\u001a\u00020\u000f2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002J\b\u0010!\u001a\u00020\u0013H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/ui/UserTaskActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/modules/usertask/viewmodel/UserTaskViewModel;", "()V", "guideView", "Lcom/xh/module/taskrewardstu/guide/CommonTaskGuideView;", "listAdapter", "Lcom/xh/module/taskrewardstu/modules/usertask/adapter/MyTaskAdapter;", "getListAdapter", "()Lcom/xh/module/taskrewardstu/modules/usertask/adapter/MyTaskAdapter;", "listAdapter$delegate", "Lkotlin/Lazy;", "modify", "", "addCustomTask", "", "bindEmptyView", "checkShowGuide", "getLayoutResId", "", "initData", "initListener", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "showStandardTaskLibDialog", "allTasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "statusBarColor", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserTaskActivity extends BaseActivity<UserTaskViewModel> {
    private CommonTaskGuideView guideView;
    private boolean modify;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy listAdapter = LazyKt.lazy(new Function0<MyTaskAdapter>() {
        @Override
        public final MyTaskAdapter invoke() {
            return new MyTaskAdapter();
        }
    });

    private final void addCustomTask() {
        CustomTaskHelper.INSTANCE.showAddCustomTask(getContext(), getMViewModel(), new UserTaskBean(null, null, 0, 0, null, null, 0, 0, null, null, 0, 2047, null), new OnAddCustomTaskCallBack() {
            @Override
            public void onAddCustomConfirm(final UserTaskBean userTaskBean) {
                Intrinsics.checkNotNullParameter(userTaskBean, "userTaskBean");
                TaskRewardHelper taskRewardHelper = TaskRewardHelper.INSTANCE;
                Context context = UserTaskActivity.this.getContext();
                ?? mViewModel = UserTaskActivity.this.getMViewModel();
                ArrayList arrayList = new ArrayList();
                String taskName = userTaskBean.getTaskName();
                Intrinsics.checkNotNull(taskName);
                arrayList.add(taskName);
                Unit unit = Unit.INSTANCE;
                final UserTaskActivity userTaskActivity = UserTaskActivity.this;
                TaskRewardHelper.judgeName$default(taskRewardHelper, context, mViewModel, arrayList, null, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        ((UserTaskViewModel) userTaskActivity.getMViewModel()).createMyTask(CollectionsKt.mutableListOf(userTaskBean));
                    }
                }, 8, null);
            }

            @Override
            public void onDelete(UserTaskBean userTaskBean) {
                OnAddCustomTaskCallBack.DefaultImpls.onDelete(this, userTaskBean);
            }
        });
    }

    private final void bindEmptyView() {
        View viewInflate = View.inflate(getContext(), R.layout.taskrewardstu_list_empty_layout1, null);
        ViewExtendKt.shakeClickNoMsg(viewInflate.findViewById(R.id.tvAdd), new Function1<View, Unit>() {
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
                this.this$0.addCustomTask();
            }
        });
        MyTaskAdapter listAdapter = getListAdapter();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "emptyView");
        listAdapter.setEmptyView(viewInflate);
        getListAdapter().setUseEmpty(false);
    }

    private final void checkShowGuide() {
        if (MMKVHelper.getBoolean$default("GUIDE_COMMON_TASK_MAIN", true, null, 4, null)) {
            if (this.guideView == null) {
                this.guideView = new CommonTaskGuideView(this);
            }
            CommonTaskGuideView commonTaskGuideView = this.guideView;
            if (commonTaskGuideView != null) {
                GuideView.showWith$default(commonTaskGuideView, this, false, 2, null);
            }
        }
        MMKVHelper.put$default("GUIDE_COMMON_TASK_MAIN", false, null, 4, null);
    }

    private final MyTaskAdapter getListAdapter() {
        return (MyTaskAdapter) this.listAdapter.getValue();
    }

    private final void initListener() {
        getListAdapter().setChildClickListener(new OnChildItemClickListener() {
            @Override
            public void onCreateCallBack(int action, final int categoryPosition, final UserTaskBean taskBean) {
                Intrinsics.checkNotNullParameter(taskBean, "taskBean");
                if (action == 1) {
                    CustomTaskHelper customTaskHelper = CustomTaskHelper.INSTANCE;
                    Context context = UserTaskActivity.this.getContext();
                    LibBaseViewModel mViewModel = UserTaskActivity.this.getMViewModel();
                    final UserTaskActivity userTaskActivity = UserTaskActivity.this;
                    customTaskHelper.showAddCustomTask(context, mViewModel, taskBean, new OnAddCustomTaskCallBack() {
                        @Override
                        public void onAddCustomConfirm(final UserTaskBean userTaskBean) {
                            Intrinsics.checkNotNullParameter(userTaskBean, "userTaskBean");
                            TaskRewardHelper taskRewardHelper = TaskRewardHelper.INSTANCE;
                            Context context2 = userTaskActivity.getContext();
                            LibBaseViewModel mViewModel2 = userTaskActivity.getMViewModel();
                            ArrayList arrayList = new ArrayList();
                            String taskName = taskBean.getTaskName();
                            Intrinsics.checkNotNull(taskName);
                            arrayList.add(taskName);
                            Unit unit = Unit.INSTANCE;
                            String taskId = taskBean.getTaskId();
                            final UserTaskActivity userTaskActivity2 = userTaskActivity;
                            taskRewardHelper.judgeName(context2, mViewModel2, arrayList, taskId, new Function0<Unit>() {
                                {
                                    super(0);
                                }

                                @Override
                                public Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                public final void invoke2() {
                                    ((UserTaskViewModel) userTaskActivity2.getMViewModel()).editUserTask(userTaskBean);
                                }
                            });
                        }

                        @Override
                        public void onDelete(final UserTaskBean userTaskBean) {
                            Intrinsics.checkNotNullParameter(userTaskBean, "userTaskBean");
                            OnAddCustomTaskCallBack.DefaultImpls.onDelete(this, userTaskBean);
                            Context context2 = userTaskActivity.getContext();
                            String taskName = taskBean.getTaskName();
                            Intrinsics.checkNotNull(taskName);
                            final UserTaskActivity userTaskActivity2 = userTaskActivity;
                            final int i = categoryPosition;
                            Dialogs.showDeletePrompt(context2, taskName, new Dialogs.DialogCallback() {
                                @Override
                                public void onConfirm(Object any) {
                                    ((UserTaskViewModel) userTaskActivity2.getMViewModel()).deleteTask(i, userTaskBean);
                                }
                            });
                        }
                    });
                    return;
                }
                if (action != 2) {
                    return;
                }
                Context context2 = UserTaskActivity.this.getContext();
                String taskName = taskBean.getTaskName();
                Intrinsics.checkNotNull(taskName);
                final UserTaskActivity userTaskActivity2 = UserTaskActivity.this;
                Dialogs.showDeletePrompt(context2, taskName, new Dialogs.DialogCallback() {
                    @Override
                    public void onConfirm(Object any) {
                        ((UserTaskViewModel) userTaskActivity2.getMViewModel()).deleteTask(categoryPosition, taskBean);
                    }
                });
            }
        });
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
                if (UserTaskActivity.this.modify) {
                    UserTaskActivity.this.setResult(-1);
                    EventBusUtil.send(new RefreshChooseTaskEvent(UserTaskActivity.this.getListAdapter().getData()));
                }
                UserTaskActivity.this.finish();
            }
        });
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout);
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
                @Override
                public final void onRefresh(RefreshLayout refreshLayout) {
                    UserTaskActivity.m221initListener$lambda3$lambda2(this.f$0, refreshLayout);
                }
            });
        }
        UserTaskActivity userTaskActivity = this;
        ((UserTaskViewModel) getMViewModel()).isRefresh().observe(userTaskActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserTaskActivity.m222initListener$lambda4(this.f$0, (Boolean) obj);
            }
        });
        ((UserTaskViewModel) getMViewModel()).getListData().observe(userTaskActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserTaskActivity.m223initListener$lambda5(this.f$0, (List) obj);
            }
        });
        ((UserTaskViewModel) getMViewModel()).getDeleteState().observe(userTaskActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserTaskActivity.m224initListener$lambda6(this.f$0, (Integer) obj);
            }
        });
        ((UserTaskViewModel) getMViewModel()).getCreateState().observe(userTaskActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserTaskActivity.m225initListener$lambda7(this.f$0, (String) obj);
            }
        });
        ((UserTaskViewModel) getMViewModel()).getStandardOriginal().observe(userTaskActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserTaskActivity.m226initListener$lambda8(this.f$0, (List) obj);
            }
        });
        ViewExtendKt.shakeClick((TextView) _$_findCachedViewById(R.id.tvCreate), new Function1<View, Unit>() {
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
                ((UserTaskViewModel) UserTaskActivity.this.getMViewModel()).getUserGrade();
            }
        });
        ViewExtendKt.shakeClick((FontAdjustTextView) _$_findCachedViewById(R.id.tvAddTask), new Function1<View, Unit>() {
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
                UserTaskActivity.this.addCustomTask();
            }
        });
    }

    private static final void m221initListener$lambda3$lambda2(UserTaskActivity userTaskActivity, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(userTaskActivity, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        ((UserTaskViewModel) userTaskActivity.getMViewModel()).getUserTasks();
    }

    private static final void m222initListener$lambda4(UserTaskActivity userTaskActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(userTaskActivity, "this$0");
        ((SmartRefreshLayout) userTaskActivity._$_findCachedViewById(R.id.srlRefreshLayout)).finishRefresh();
    }

    private static final void m223initListener$lambda5(UserTaskActivity userTaskActivity, List list) {
        Intrinsics.checkNotNullParameter(userTaskActivity, "this$0");
        boolean z = true;
        userTaskActivity.getListAdapter().setUseEmpty(true);
        userTaskActivity.getListAdapter().setNewInstance(list);
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        }
        if (z) {
            ViewExtendKt.gone((FontAdjustTextView) userTaskActivity._$_findCachedViewById(R.id.tvAddTask));
        } else {
            ViewExtendKt.visible((FontAdjustTextView) userTaskActivity._$_findCachedViewById(R.id.tvAddTask));
        }
    }

    private static final void m224initListener$lambda6(UserTaskActivity userTaskActivity, Integer num) {
        Intrinsics.checkNotNullParameter(userTaskActivity, "this$0");
        ((SmartRefreshLayout) userTaskActivity._$_findCachedViewById(R.id.srlRefreshLayout)).autoRefresh();
        userTaskActivity.modify = true;
    }

    private static final void m225initListener$lambda7(UserTaskActivity userTaskActivity, String str) {
        Intrinsics.checkNotNullParameter(userTaskActivity, "this$0");
        ((SmartRefreshLayout) userTaskActivity._$_findCachedViewById(R.id.srlRefreshLayout)).autoRefresh();
        userTaskActivity.modify = true;
    }

    private static final void m226initListener$lambda8(UserTaskActivity userTaskActivity, List list) {
        Intrinsics.checkNotNullParameter(userTaskActivity, "this$0");
        userTaskActivity.showStandardTaskLibDialog(list);
    }

    private static final void m227initView$lambda0(UserTaskActivity userTaskActivity) {
        Intrinsics.checkNotNullParameter(userTaskActivity, "this$0");
        userTaskActivity.checkShowGuide();
    }

    private final void showStandardTaskLibDialog(List<UserTaskCategoryBean> allTasks) {
        StandardTaskLibDialog.Companion companion = StandardTaskLibDialog.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        companion.showStandardTaskLibDialog(supportFragmentManager, allTasks, ((UserTaskViewModel) getMViewModel()).getDefaultGrade(), ((UserTaskViewModel) getMViewModel()).getGradeList(), ((UserTaskViewModel) getMViewModel()).getTaskLabelInfoList(), new Function1<StandardTaskLibDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(StandardTaskLibDialog.Result result) {
                invoke2(result);
                return Unit.INSTANCE;
            }

            public final void invoke2(StandardTaskLibDialog.Result result) {
                Intrinsics.checkNotNullParameter(result, "result");
                final List<UserTaskBean> taskResult = result.getTaskResult();
                ArrayList arrayList = new ArrayList();
                for (UserTaskBean userTaskBean : taskResult) {
                    String taskName = userTaskBean == null ? null : userTaskBean.getTaskName();
                    if (taskName != null) {
                        arrayList.add(taskName);
                    }
                }
                ArrayList arrayList2 = arrayList;
                TaskRewardHelper taskRewardHelper = TaskRewardHelper.INSTANCE;
                Context context = UserTaskActivity.this.getContext();
                ?? mViewModel = UserTaskActivity.this.getMViewModel();
                final UserTaskActivity userTaskActivity = UserTaskActivity.this;
                TaskRewardHelper.judgeName$default(taskRewardHelper, context, mViewModel, arrayList2, null, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        ((UserTaskViewModel) userTaskActivity.getMViewModel()).createMyTask(taskResult);
                    }
                }, 8, null);
            }
        });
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
        return R.layout.taskrewardstu_activity_user_task;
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
        ((RecyclerView) _$_findCachedViewById(R.id.recyclerview)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.recyclerview)).setAdapter(getListAdapter());
        bindEmptyView();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvCreate);
        if (textView == null) {
            return;
        }
        textView.post(new Runnable() {
            @Override
            public final void run() {
                UserTaskActivity.m227initView$lambda0(this.f$0);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        if (requestCode == 0) {
            ((SmartRefreshLayout) _$_findCachedViewById(R.id.srlRefreshLayout)).autoRefresh();
        } else {
            if (requestCode != 1) {
                return;
            }
            setResult(-1);
            EventBusUtil.send(new RefreshChooseTaskEvent(getListAdapter().getData()));
            finish();
        }
    }

    @Override
    public void onBackPressed() {
        CommonTaskGuideView commonTaskGuideView = this.guideView;
        boolean z = false;
        if (commonTaskGuideView != null && commonTaskGuideView.canBack()) {
            z = true;
        }
        if (z) {
            return;
        }
        if (this.modify) {
            setResult(-1);
            EventBusUtil.send(new RefreshChooseTaskEvent(getListAdapter().getData()));
        }
        super.onBackPressed();
    }

    @Override
    public int statusBarColor() {
        return Color.parseColor("#ffffff");
    }
}
