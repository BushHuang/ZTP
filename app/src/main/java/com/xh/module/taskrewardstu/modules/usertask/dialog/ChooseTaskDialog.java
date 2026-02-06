package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.event.RefreshChooseTaskEvent;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.usertask.adapter.ChooseTaskAdapter;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.response.libcommon.widget.SizeFrameLayout;
import com.xh.xhcore.common.util.XHScreenUtil;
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
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0001&B\u001d\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$H\u0007J\u0018\u0010%\u001a\u00020\u00142\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseTaskDialog;", "Lcom/xh/response/libcommon/base/BaseDialog;", "tasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "onChooseTaskCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;", "(Ljava/util/List;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;)V", "chooseTaskAdapter", "Lcom/xh/module/taskrewardstu/modules/usertask/adapter/ChooseTaskAdapter;", "getChooseTaskAdapter", "()Lcom/xh/module/taskrewardstu/modules/usertask/adapter/ChooseTaskAdapter;", "chooseTaskAdapter$delegate", "Lkotlin/Lazy;", "rlTask", "Landroidx/recyclerview/widget/RecyclerView;", "getRlTask", "()Landroidx/recyclerview/widget/RecyclerView;", "rlTask$delegate", "bindEmptyView", "", "getLayoutId", "", "initConfiguration", "configuration", "Lcom/xh/response/libcommon/base/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "onConfirmClick", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onRefreshChooseTaskEvent", "event", "Lcom/xh/module/taskrewardstu/event/RefreshChooseTaskEvent;", "setTaskData", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseTaskDialog extends com.xh.response.libcommon.base.BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache;

    private final Lazy chooseTaskAdapter;
    private final OnChooseTaskCallBackListener onChooseTaskCallBackListener;

    private final Lazy rlTask;
    private List<UserTaskCategoryBean> tasks;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseTaskDialog$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseTaskDialog;", "tasks", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "listener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChooseTaskDialog newInstance(List<UserTaskCategoryBean> tasks, OnChooseTaskCallBackListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new ChooseTaskDialog(tasks, listener);
        }
    }

    public ChooseTaskDialog(List<UserTaskCategoryBean> list, OnChooseTaskCallBackListener onChooseTaskCallBackListener) {
        Intrinsics.checkNotNullParameter(onChooseTaskCallBackListener, "onChooseTaskCallBackListener");
        this._$_findViewCache = new LinkedHashMap();
        this.tasks = list;
        this.onChooseTaskCallBackListener = onChooseTaskCallBackListener;
        this.rlTask = LazyKt.lazy(new Function0<RecyclerView>() {
            {
                super(0);
            }

            @Override
            public final RecyclerView invoke() {
                return (RecyclerView) this.this$0.findViewById(R.id.recycle_view_task);
            }
        });
        this.chooseTaskAdapter = LazyKt.lazy(new Function0<ChooseTaskAdapter>() {
            {
                super(0);
            }

            @Override
            public final ChooseTaskAdapter invoke() {
                final ChooseTaskDialog chooseTaskDialog = this.this$0;
                return new ChooseTaskAdapter(new ChooseTaskAdapter.OnCheckChangeListener() {
                    @Override
                    public void onCheckChange() {
                        chooseTaskDialog.onConfirmClick();
                    }
                });
            }
        });
    }

    private final void bindEmptyView() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_choose_task_list_empty_layout, null);
        ChooseTaskAdapter chooseTaskAdapter = getChooseTaskAdapter();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "emptyView");
        chooseTaskAdapter.setEmptyView(viewInflate);
        getChooseTaskAdapter().setUseEmpty(false);
    }

    private final ChooseTaskAdapter getChooseTaskAdapter() {
        return (ChooseTaskAdapter) this.chooseTaskAdapter.getValue();
    }

    private final RecyclerView getRlTask() {
        return (RecyclerView) this.rlTask.getValue();
    }

    private final void onConfirmClick() {
        this.onChooseTaskCallBackListener.onChooseTask((UserTaskBean) CollectionsKt.firstOrNull((List) getChooseTaskAdapter().getCheckTaskBeans()));
        dismissDialog();
    }

    private final void setTaskData(List<UserTaskCategoryBean> tasks) {
        if (getRlTask() == null) {
            return;
        }
        getChooseTaskAdapter().setUseEmpty(true);
        getChooseTaskAdapter().setList(tasks);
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

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_choose_task;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.fullWidth().setGravity(80).animFromBottom();
    }

    @Override
    public void initListener() {
        ImageView imageView = (ImageView) findViewById(R.id.ivTaskManager);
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
                Context context = ChooseTaskDialog.this.getContext();
                if (context == null) {
                    return;
                }
                RouterManager.openUserTaskActivity$default(RouterManager.INSTANCE, context, null, 2, null);
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusUtil.register(this);
        Context context = getContext();
        if (context == null) {
            dismissDialog();
            return;
        }
        SizeFrameLayout sizeFrameLayout = (SizeFrameLayout) findViewById(R.id.sizeLayout);
        if (sizeFrameLayout != null) {
            sizeFrameLayout.setMaxHeight((int) ((XHScreenUtil.getScreenHeight() * 0.8f) - sizeFrameLayout.getResources().getDimensionPixelOffset(R.dimen.dp_86)));
            sizeFrameLayout.setMinimumHeight(sizeFrameLayout.getResources().getDimensionPixelOffset(R.dimen.dp_552));
        }
        RecyclerView rlTask = getRlTask();
        if (rlTask != null) {
            rlTask.setLayoutManager(new LinearLayoutManager(context));
            rlTask.setAdapter(getChooseTaskAdapter());
        }
        bindEmptyView();
        setTaskData(this.tasks);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EventBusUtil.unregister(this);
        this.onChooseTaskCallBackListener.onDismiss();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshChooseTaskEvent(RefreshChooseTaskEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<UserTaskCategoryBean> tasksBeans = event.getTasksBeans();
        this.tasks = tasksBeans;
        setTaskData(tasksBeans);
        this.onChooseTaskCallBackListener.onModifyTask();
    }
}
