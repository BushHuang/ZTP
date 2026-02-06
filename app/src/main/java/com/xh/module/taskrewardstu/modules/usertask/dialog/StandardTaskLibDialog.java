package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.adapter.StandardTaskAdapter;
import com.xh.module.taskrewardstu.modules.usertask.bean.GradeBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.TaskLabelInfo;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.dialog.StandardTaskLibDialog;
import com.xh.module.taskrewardstu.pop.MenuPopupWindow;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.xhcore.common.util.XHScreenUtil;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 N2\u00020\u0001:\u0002NOB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010@\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010B\u001a\u00020CH\u0016J\u0010\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020FH\u0014J\b\u0010G\u001a\u00020\u0006H\u0016J\u0010\u0010H\u001a\u00020\u00062\u0006\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020\u0006H\u0002J\u0010\u0010L\u001a\u00020\u00062\u0006\u0010M\u001a\u00020JH\u0002R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001d\u0010!\u001a\u0004\u0018\u00010\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b#\u0010$R\"\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010\u0011R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001d\u001a\u0004\b-\u0010.R\u001d\u00100\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001d\u001a\u0004\b2\u00103R\u001a\u00105\u001a\u000206X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001d\u0010;\u001a\u0004\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u001d\u001a\u0004\b=\u0010>¨\u0006P"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/StandardTaskLibDialog;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "callBack", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/StandardTaskLibDialog$Result;", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "categoryTasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "getCategoryTasks", "()Ljava/util/List;", "setCategoryTasks", "(Ljava/util/List;)V", "checkGrade", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "getCheckGrade", "()Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "setCheckGrade", "(Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;)V", "flFilterItem", "Landroid/widget/RelativeLayout;", "getFlFilterItem", "()Landroid/widget/RelativeLayout;", "flFilterItem$delegate", "Lkotlin/Lazy;", "gradeFilters", "getGradeFilters", "setGradeFilters", "ivArrow", "Landroid/widget/ImageView;", "getIvArrow", "()Landroid/widget/ImageView;", "ivArrow$delegate", "labelInfoList", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "getLabelInfoList", "setLabelInfoList", "listAdapter", "Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter;", "getListAdapter", "()Lcom/xh/module/taskrewardstu/modules/usertask/adapter/StandardTaskAdapter;", "listAdapter$delegate", "lvList", "Landroidx/recyclerview/widget/RecyclerView;", "getLvList", "()Landroidx/recyclerview/widget/RecyclerView;", "lvList$delegate", "manager", "Landroidx/fragment/app/FragmentManager;", "getManager", "()Landroidx/fragment/app/FragmentManager;", "setManager", "(Landroidx/fragment/app/FragmentManager;)V", "tvComplete", "Landroid/widget/TextView;", "getTvComplete", "()Landroid/widget/TextView;", "tvComplete$delegate", "filterTaskByGrade", "gradeBean", "getLayoutId", "", "initConfiguration", "configuration", "Lcom/xh/response/libcommon/base/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "onConfirm", "showGradeSelect", "anchorView", "Companion", "Result", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StandardTaskLibDialog extends com.xh.response.libcommon.base.BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super Result, Unit> callBack;
    private List<UserTaskCategoryBean> categoryTasks;
    private GradeBean checkGrade;
    private List<GradeBean> gradeFilters;
    private List<TaskLabelInfo> labelInfoList;
    public FragmentManager manager;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy flFilterItem = LazyKt.lazy(new Function0<RelativeLayout>() {
        {
            super(0);
        }

        @Override
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.this$0.findViewById(R.id.item_rl_filter);
        }
    });

    private final Lazy ivArrow = LazyKt.lazy(new Function0<ImageView>() {
        {
            super(0);
        }

        @Override
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R.id.iv_arrow);
        }
    });

    private final Lazy lvList = LazyKt.lazy(new Function0<RecyclerView>() {
        {
            super(0);
        }

        @Override
        public final RecyclerView invoke() {
            return (RecyclerView) this.this$0.findViewById(R.id.recyclerview);
        }
    });

    private final Lazy tvComplete = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_complete);
        }
    });

    private final Lazy listAdapter = LazyKt.lazy(new Function0<StandardTaskAdapter>() {
        {
            super(0);
        }

        @Override
        public final StandardTaskAdapter invoke() {
            final StandardTaskLibDialog standardTaskLibDialog = this.this$0;
            return new StandardTaskAdapter(new StandardTaskAdapter.OnCheckChangeListener() {
                @Override
                public void onCheckChange() {
                    TextView tvComplete = standardTaskLibDialog.getTvComplete();
                    if (tvComplete == null) {
                        return;
                    }
                    tvComplete.setEnabled(!standardTaskLibDialog.getListAdapter().getCheckTaskBeans().isEmpty());
                }
            });
        }
    });

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JZ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00040\u0011¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/StandardTaskLibDialog$Companion;", "", "()V", "showStandardTaskLibDialog", "", "fm", "Landroidx/fragment/app/FragmentManager;", "allTasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "gradeBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "gradeList", "taskLabelInfoList", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "result", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/StandardTaskLibDialog$Result;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void showStandardTaskLibDialog(FragmentManager fm, List<UserTaskCategoryBean> allTasks, GradeBean gradeBean, List<GradeBean> gradeList, List<TaskLabelInfo> taskLabelInfoList, final Function1<? super Result, Unit> result) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(gradeList, "gradeList");
            Intrinsics.checkNotNullParameter(result, "result");
            StandardTaskLibDialog standardTaskLibDialog = new StandardTaskLibDialog();
            standardTaskLibDialog.setCategoryTasks(allTasks);
            standardTaskLibDialog.setManager(fm);
            standardTaskLibDialog.setCheckGrade(gradeBean);
            standardTaskLibDialog.setGradeFilters(gradeList);
            standardTaskLibDialog.setLabelInfoList(taskLabelInfoList);
            standardTaskLibDialog.setCallBack(new Function1<Result, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(StandardTaskLibDialog.Result result2) {
                    invoke2(result2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(StandardTaskLibDialog.Result result2) {
                    Intrinsics.checkNotNullParameter(result2, "it");
                    result.invoke(result2);
                }
            });
            standardTaskLibDialog.show(fm);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/StandardTaskLibDialog$Result;", "", "taskResult", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "(Ljava/util/List;)V", "getTaskResult", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {
        private final List<UserTaskBean> taskResult;

        public Result(List<UserTaskBean> list) {
            Intrinsics.checkNotNullParameter(list, "taskResult");
            this.taskResult = list;
        }

        public static Result copy$default(Result result, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.taskResult;
            }
            return result.copy(list);
        }

        public final List<UserTaskBean> component1() {
            return this.taskResult;
        }

        public final Result copy(List<UserTaskBean> taskResult) {
            Intrinsics.checkNotNullParameter(taskResult, "taskResult");
            return new Result(taskResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Result) && Intrinsics.areEqual(this.taskResult, ((Result) other).taskResult);
        }

        public final List<UserTaskBean> getTaskResult() {
            return this.taskResult;
        }

        public int hashCode() {
            return this.taskResult.hashCode();
        }

        public String toString() {
            return "Result(taskResult=" + this.taskResult + ')';
        }
    }

    private final void filterTaskByGrade(GradeBean gradeBean) {
        List<UserTaskBean> filterTasks;
        this.checkGrade = gradeBean;
        TextView textView = (TextView) findViewById(R.id.item_tv_filter);
        if (textView != null) {
            GradeBean gradeBean2 = this.checkGrade;
            textView.setText(gradeBean2 == null ? null : gradeBean2.getGradeName());
        }
        List<UserTaskCategoryBean> list = this.categoryTasks;
        if (list == null) {
            return;
        }
        for (UserTaskCategoryBean userTaskCategoryBean : list) {
            List<UserTaskBean> filterTasks2 = userTaskCategoryBean.getFilterTasks();
            if (filterTasks2 != null) {
                filterTasks2.clear();
            }
            List<UserTaskBean> userTasks = userTaskCategoryBean.getUserTasks();
            if (userTasks != null) {
                for (UserTaskBean userTaskBean : userTasks) {
                    GradeBean checkGrade = getCheckGrade();
                    if (Intrinsics.areEqual(checkGrade == null ? null : checkGrade.getGradeId(), userTaskBean == null ? null : Integer.valueOf(userTaskBean.getPeriodId())) && (filterTasks = userTaskCategoryBean.getFilterTasks()) != null) {
                        filterTasks.add(userTaskBean);
                    }
                }
            }
        }
    }

    private final RelativeLayout getFlFilterItem() {
        return (RelativeLayout) this.flFilterItem.getValue();
    }

    private final ImageView getIvArrow() {
        return (ImageView) this.ivArrow.getValue();
    }

    private final StandardTaskAdapter getListAdapter() {
        return (StandardTaskAdapter) this.listAdapter.getValue();
    }

    private final RecyclerView getLvList() {
        return (RecyclerView) this.lvList.getValue();
    }

    private final TextView getTvComplete() {
        return (TextView) this.tvComplete.getValue();
    }

    private static final void m210initListener$lambda0(StandardTaskLibDialog standardTaskLibDialog, View view) {
        Intrinsics.checkNotNullParameter(standardTaskLibDialog, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        standardTaskLibDialog.showGradeSelect(view);
    }

    private final void onConfirm() {
        List<UserTaskBean> checkTaskBeans = getListAdapter().getCheckTaskBeans();
        if (checkTaskBeans.isEmpty()) {
            ToastExtendKt.toast$default("暂无选择的任务", false, 1, (Object) null);
            return;
        }
        Function1<? super Result, Unit> function1 = this.callBack;
        if (function1 != null) {
            function1.invoke(new Result(checkTaskBeans));
        }
        dismissDialog();
    }

    private final void showGradeSelect(View anchorView) {
        Context context = getContext();
        List<GradeBean> list = this.gradeFilters;
        if (list == null || context == null) {
            return;
        }
        ImageView ivArrow = getIvArrow();
        if (ivArrow != null) {
            ivArrow.setRotation(0.0f);
        }
        ArrayList arrayList = new ArrayList();
        for (final GradeBean gradeBean : list) {
            String gradeName = gradeBean.getGradeName();
            if (gradeName == null) {
                gradeName = "";
            }
            arrayList.add(new MenuPopupWindow.MenuItemSimple(gradeName, Intrinsics.areEqual(gradeBean, getCheckGrade()), new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    this.this$0.filterTaskByGrade(gradeBean);
                    this.this$0.getListAdapter().notifyDataSetChanged();
                }
            }));
        }
        MenuPopupWindow<MenuPopupWindow.MenuItemSimple> menuPopupWindowOf = MenuPopupWindow.INSTANCE.of(context, arrayList);
        menuPopupWindowOf.setWidth(CommonExtendKt.dp2px(Float.valueOf(128.0f)));
        menuPopupWindowOf.createPopup();
        menuPopupWindowOf.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public final void onDismiss() {
                StandardTaskLibDialog.m212showGradeSelect$lambda3(this.f$0);
            }
        }).showAtAnchorView(anchorView, 2, 4, 0, CommonExtendKt.dp2px(Float.valueOf(15.0f)));
    }

    private static final void m212showGradeSelect$lambda3(StandardTaskLibDialog standardTaskLibDialog) {
        Intrinsics.checkNotNullParameter(standardTaskLibDialog, "this$0");
        ImageView ivArrow = standardTaskLibDialog.getIvArrow();
        if (ivArrow == null) {
            return;
        }
        ivArrow.setRotation(180.0f);
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final Function1<Result, Unit> getCallBack() {
        return this.callBack;
    }

    public final List<UserTaskCategoryBean> getCategoryTasks() {
        return this.categoryTasks;
    }

    public final GradeBean getCheckGrade() {
        return this.checkGrade;
    }

    public final List<GradeBean> getGradeFilters() {
        return this.gradeFilters;
    }

    public final List<TaskLabelInfo> getLabelInfoList() {
        return this.labelInfoList;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_standard_task;
    }

    public final FragmentManager getManager() {
        FragmentManager fragmentManager = this.manager;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("manager");
        return null;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.setHeight((int) (XHScreenUtil.getScreenHeight() * 0.85f));
        configuration.fullWidth().setGravity(80).animFromBottom();
    }

    @Override
    public void initListener() {
        super.initListener();
        TextView textView = (TextView) findViewById(R.id.tv_dialog_cancel);
        if (textView != null) {
            ViewExtendKt.shakeClickNoMsg(textView, new Function1<View, Unit>() {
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
                    StandardTaskLibDialog.this.dismissDialog();
                }
            });
        }
        TextView tvComplete = getTvComplete();
        if (tvComplete != null) {
            ViewExtendKt.shakeClickNoMsg(tvComplete, new Function1<View, Unit>() {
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
                    StandardTaskLibDialog.this.onConfirm();
                }
            });
        }
        RelativeLayout flFilterItem = getFlFilterItem();
        if (flFilterItem == null) {
            return;
        }
        flFilterItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                StandardTaskLibDialog.m210initListener$lambda0(this.f$0, view);
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        if (context == null) {
            dismissDialog();
            return;
        }
        RecyclerView lvList = getLvList();
        if (lvList != null) {
            lvList.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView lvList2 = getLvList();
        if (lvList2 != null) {
            lvList2.setAdapter(getListAdapter());
        }
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_list_empty_layout, null);
        View viewFindViewById = viewInflate.findViewById(R.id.tvEmptyTips);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "emptyView.findViewById(R.id.tvEmptyTips)");
        ((TextView) viewFindViewById).setText(getString(R.string.taskrewardstu_empty_tips));
        StandardTaskAdapter listAdapter = getListAdapter();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "emptyView");
        listAdapter.setEmptyView(viewInflate);
        boolean z = true;
        getListAdapter().setUseEmpty(true);
        if (this.checkGrade == null) {
            List<GradeBean> list = this.gradeFilters;
            this.checkGrade = list != null ? (GradeBean) CollectionsKt.first((List) list) : null;
        }
        List<GradeBean> list2 = this.gradeFilters;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        }
        if (z) {
            RelativeLayout flFilterItem = getFlFilterItem();
            if (flFilterItem != null) {
                ViewExtendKt.gone(flFilterItem);
            }
        } else {
            RelativeLayout flFilterItem2 = getFlFilterItem();
            if (flFilterItem2 != null) {
                ViewExtendKt.visible(flFilterItem2);
            }
        }
        filterTaskByGrade(this.checkGrade);
        getListAdapter().setNewInstance(this.categoryTasks);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallBack(Function1<? super Result, Unit> function1) {
        this.callBack = function1;
    }

    public final void setCategoryTasks(List<UserTaskCategoryBean> list) {
        this.categoryTasks = list;
    }

    public final void setCheckGrade(GradeBean gradeBean) {
        this.checkGrade = gradeBean;
    }

    public final void setGradeFilters(List<GradeBean> list) {
        this.gradeFilters = list;
    }

    public final void setLabelInfoList(List<TaskLabelInfo> list) {
        this.labelInfoList = list;
    }

    public final void setManager(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<set-?>");
        this.manager = fragmentManager;
    }
}
