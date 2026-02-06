package com.xh.module.taskrewardstu.modules.operate.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.RepeatCheckReq;
import com.xh.module.taskrewardstu.modules.models.BatchReqModel;
import com.xh.module.taskrewardstu.modules.operate.dialog.AddTaskDialogFragment;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListModel;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskTimeEditDialog;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryResp;
import com.xh.module.taskrewardstu.modules.usertask.dialog.DialogUtils;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnChooseTaskCallBackListener;
import com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel;
import com.xh.module.taskrewardstu.utils.KeyBoardUtils;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.FontEditText;
import com.xh.module.taskrewardstu.widget.SelectStarView;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.helper.ToastHelper;
import com.yzy.http.exception.BusinessBean;
import com.yzy.http.exception.XhNetException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020\u000fH\u0002J\u0012\u0010'\u001a\u00020\u001a2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0006\u0010*\u001a\u00020\u000fJ\b\u0010+\u001a\u00020\u000fH\u0002J\b\u0010,\u001a\u00020\u000bH\u0016J\u0010\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/H\u0014J\b\u00100\u001a\u00020\u000fH\u0016J\u0010\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u000203H\u0016J2\u00104\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f072\u0014\u00108\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u000f0\nJ\u0010\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u000bH\u0002J\u0010\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020\u000fH\u0002J\u0010\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u0015H\u0002J \u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u00010\u0005H\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR7\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006D"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/operate/dialog/AddTaskDialogFragment;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "allTasks", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "getAllTasks", "()Landroidx/lifecycle/MutableLiveData;", "callBack", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "type", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "curChoiceDate", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "date", "", "Ljava/lang/Long;", "isModifyCommonTask", "", "request", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "getRequest", "()Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "uuid", "", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "getViewModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "setViewModel", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;)V", "check", "any", "", "createReward", "getAllTask", "getLayoutId", "initConfiguration", "configuration", "Lcom/xh/response/libcommon/base/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "repeatCheck", "Lcom/xh/module/taskrewardstu/http/request/RepeatCheckReq;", "successCallback", "Lkotlin/Function0;", "failCallback", "setChooseStarText", "star", "setTask", "task", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "showChooseTaskDialog", "showDate", "choiceDateResult", "transformData", "it", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AddTaskDialogFragment extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final MutableLiveData<List<UserTaskCategoryBean>> allTasks;
    private Function1<? super Integer, Unit> callBack;
    private TaskTimeEditDialog.Result curChoiceDate;
    private Long date;
    private boolean isModifyCommonTask;
    private final DailyTaskCreateRequest request;
    private final String uuid;
    private LibBaseViewModel viewModel;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J=\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2%\b\u0002\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/operate/dialog/AddTaskDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/modules/operate/dialog/AddTaskDialogFragment;", "date", "", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "callBack", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "type", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static AddTaskDialogFragment newInstance$default(Companion companion, long j, LibBaseViewModel libBaseViewModel, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            return companion.newInstance(j, libBaseViewModel, function1);
        }

        public final AddTaskDialogFragment newInstance(long date, LibBaseViewModel viewModel, Function1<? super Integer, Unit> callBack) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            AddTaskDialogFragment addTaskDialogFragment = new AddTaskDialogFragment();
            addTaskDialogFragment.setCallBack(callBack);
            addTaskDialogFragment.date = Long.valueOf(date);
            addTaskDialogFragment.setViewModel(viewModel);
            return addTaskDialogFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/xh/module/taskrewardstu/modules/operate/dialog/AddTaskDialogFragment$showChooseTaskDialog$2", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;", "onChooseTask", "", "task", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "onDismiss", "onModifyTask", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass2 implements OnChooseTaskCallBackListener {
        AnonymousClass2() {
        }

        private static final void m127onChooseTask$lambda1$lambda0(AddTaskDialogFragment addTaskDialogFragment) {
            Intrinsics.checkNotNullParameter(addTaskDialogFragment, "this$0");
            KeyBoardUtils.INSTANCE.open((FontEditText) addTaskDialogFragment._$_findCachedViewById(R.id.et_name));
        }

        private static final void m128onDismiss$lambda3$lambda2(AddTaskDialogFragment addTaskDialogFragment) {
            Intrinsics.checkNotNullParameter(addTaskDialogFragment, "this$0");
            KeyBoardUtils.INSTANCE.open((FontEditText) addTaskDialogFragment._$_findCachedViewById(R.id.et_name));
        }

        @Override
        public void onChooseTask(UserTaskBean task) {
            if (task == null) {
                return;
            }
            AddTaskDialogFragment.this.setTask(task);
            Dialog dialog = AddTaskDialogFragment.this.getDialog();
            if (dialog != null) {
                dialog.show();
            }
            FontEditText fontEditText = (FontEditText) AddTaskDialogFragment.this._$_findCachedViewById(R.id.et_name);
            if (fontEditText == null) {
                return;
            }
            final AddTaskDialogFragment addTaskDialogFragment = AddTaskDialogFragment.this;
            fontEditText.requestFocus();
            fontEditText.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    AddTaskDialogFragment.AnonymousClass2.m127onChooseTask$lambda1$lambda0(addTaskDialogFragment);
                }
            }, 200L);
        }

        @Override
        public void onDismiss() {
            Dialog dialog = AddTaskDialogFragment.this.getDialog();
            if (dialog != null) {
                dialog.show();
            }
            FontEditText fontEditText = (FontEditText) AddTaskDialogFragment.this._$_findCachedViewById(R.id.et_name);
            if (fontEditText == null) {
                return;
            }
            final AddTaskDialogFragment addTaskDialogFragment = AddTaskDialogFragment.this;
            fontEditText.requestFocus();
            fontEditText.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    AddTaskDialogFragment.AnonymousClass2.m128onDismiss$lambda3$lambda2(addTaskDialogFragment);
                }
            }, 200L);
        }

        @Override
        public void onModifyTask() {
            AddTaskDialogFragment.this.isModifyCommonTask = true;
        }
    }

    public AddTaskDialogFragment() {
        String strCreateLocalId = UuidUtil.createLocalId();
        this.uuid = strCreateLocalId;
        this.request = new DailyTaskCreateRequest(null, 1800000L, "", 0, strCreateLocalId, null, "", 1, Long.valueOf(TimeUtils.INSTANCE.getStartOfToday()), null, 0L, null, 0, null, 0, 0, 0, null, null, null, null, null, null, null, 0, null, 67104768, null);
        this.allTasks = new MutableLiveData<>();
    }

    private final void check() {
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.save);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setEnabled((check(this.request.getActualDayList()) || check(this.request.getName()) || check(Long.valueOf(this.request.getContinueTime()))) ? false : true);
    }

    private final boolean check(Object any) {
        return any == null || Intrinsics.areEqual("", any);
    }

    private final void getAllTask() {
        Flow<UserTaskCategoryResp> userAllTask = new UserTaskModel().getUserAllTask();
        LibBaseViewModel libBaseViewModel = this.viewModel;
        if (libBaseViewModel == null) {
            return;
        }
        ViewModelReqsKt.request$default(libBaseViewModel, userAllTask, null, new Function1<ViewModelReqBuilder<UserTaskCategoryResp>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.dialog.AddTaskDialogFragment$getAllTask$1$1", f = "AddTaskDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00511 extends SuspendLambda implements Function2<UserTaskCategoryResp, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final AddTaskDialogFragment this$0;

                C00511(AddTaskDialogFragment addTaskDialogFragment, Continuation<? super C00511> continuation) {
                    super(2, continuation);
                    this.this$0 = addTaskDialogFragment;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00511 c00511 = new C00511(this.this$0, continuation);
                    c00511.L$0 = obj;
                    return c00511;
                }

                @Override
                public final Object invoke(UserTaskCategoryResp userTaskCategoryResp, Continuation<? super Unit> continuation) {
                    return ((C00511) create(userTaskCategoryResp, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getAllTasks().setValue(this.this$0.transformData(((UserTaskCategoryResp) this.L$0).getUserTaskList()));
                    this.this$0.showChooseTaskDialog();
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<UserTaskCategoryResp> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<UserTaskCategoryResp> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00511(AddTaskDialogFragment.this, null));
            }
        }, 2, null);
    }

    private static final void m124initView$lambda2$lambda1$lambda0(AddTaskDialogFragment addTaskDialogFragment) {
        Intrinsics.checkNotNullParameter(addTaskDialogFragment, "this$0");
        KeyBoardUtils.INSTANCE.open((FontEditText) addTaskDialogFragment._$_findCachedViewById(R.id.et_name));
    }

    private final void setChooseStarText(int star) {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_star);
        if (imageView != null) {
            imageView.setSelected(true);
        }
        SelectStarView selectStarView = (SelectStarView) _$_findCachedViewById(R.id.select_star);
        if (selectStarView != null) {
            ViewExtendKt.invisible(selectStarView);
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_star);
        if (fontAdjustTextView == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(star);
        sb.append((char) 26143);
        fontAdjustTextView.setText(sb.toString());
    }

    private final void setTask(UserTaskBean task) {
        FontEditText fontEditText = (FontEditText) _$_findCachedViewById(R.id.et_name);
        if (fontEditText != null) {
            fontEditText.setText(task.getTaskName());
        }
        try {
            FontEditText fontEditText2 = (FontEditText) _$_findCachedViewById(R.id.et_name);
            if (fontEditText2 != null) {
                Editable text = ((FontEditText) _$_findCachedViewById(R.id.et_name)).getText();
                fontEditText2.setSelection(text == null ? 0 : text.length());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (task.getTaskType() == 1) {
            this.request.setStudentTaskId(null);
        } else {
            setChooseStarText(task.getRewardStar());
            this.request.setStudentTaskId(task.getTaskId());
        }
        DailyTaskCreateRequest dailyTaskCreateRequest = this.request;
        String taskLabelName = task.getTaskLabelName();
        if (taskLabelName == null) {
            taskLabelName = "";
        }
        dailyTaskCreateRequest.setLabel(taskLabelName);
        this.request.setLabelId(task.getTaskLabelId());
        this.request.setName(task.getTaskName());
        this.request.setRewardStar(task.getRewardStar());
        check();
    }

    private final void showChooseTaskDialog() {
        this.isModifyCommonTask = false;
        FontEditText fontEditText = (FontEditText) _$_findCachedViewById(R.id.et_name);
        if (fontEditText != null) {
            KeyBoardUtils.INSTANCE.close(fontEditText);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.hide();
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        DialogUtils.showChooseTaskDialog(childFragmentManager, this.allTasks.getValue(), new AnonymousClass2());
    }

    private final void showDate(TaskTimeEditDialog.Result choiceDateResult) {
        String choiceTimeText = TimeUtils.INSTANCE.formatChoiceTimeText(choiceDateResult);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_time);
        if (imageView != null) {
            String str = choiceTimeText;
            imageView.setSelected(!(str == null || str.length() == 0));
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_time);
        if (fontAdjustTextView != null) {
            fontAdjustTextView.setText(choiceTimeText);
        }
        List<LocalDate> dateList = choiceDateResult.getDateList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dateList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((LocalDate) it.next()).toDate().getTime()));
        }
        this.request.setActualDayList(arrayList);
        this.request.setRepeatSwitch(Intrinsics.areEqual((Object) choiceDateResult.getRepeat(), (Object) true) ? 1 : 2);
        DailyTaskCreateRequest dailyTaskCreateRequest = this.request;
        TaskTimeEditDialog.TimeResult startTime = choiceDateResult.getStartTime();
        dailyTaskCreateRequest.setStartTaskTime(startTime == null ? null : Long.valueOf(startTime.toTime()));
        DailyTaskCreateRequest dailyTaskCreateRequest2 = this.request;
        TaskTimeEditDialog.TimeResult continueTime = choiceDateResult.getContinueTime();
        dailyTaskCreateRequest2.setContinueTime(continueTime == null ? 0L : continueTime.toTime());
        check();
    }

    private final List<UserTaskCategoryBean> transformData(List<UserTaskBean> it) {
        String imgUrl;
        List<UserTaskBean> userTasks;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        if (it != null && (it.isEmpty() ^ true)) {
            for (UserTaskBean userTaskBean : it) {
                Integer numValueOf = userTaskBean == null ? null : Integer.valueOf(userTaskBean.getTaskLabelId());
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                if (linkedHashMap2.containsKey(numValueOf)) {
                    UserTaskCategoryBean userTaskCategoryBean = (UserTaskCategoryBean) linkedHashMap2.get(numValueOf);
                    if (userTaskCategoryBean != null && (userTasks = userTaskCategoryBean.getUserTasks()) != null) {
                        userTasks.add(userTaskBean);
                    }
                } else {
                    UserTaskCategoryBean userTaskCategoryBean2 = new UserTaskCategoryBean(userTaskBean == null ? null : userTaskBean.getTaskLabelName(), userTaskBean == null ? 0 : userTaskBean.getTaskLabelId(), new ArrayList(), (userTaskBean == null || (imgUrl = userTaskBean.getImgUrl()) == null) ? "" : imgUrl, null, userTaskBean == null ? 0 : userTaskBean.getSort(), 16, null);
                    List<UserTaskBean> userTasks2 = userTaskCategoryBean2.getUserTasks();
                    if (userTasks2 != null) {
                        userTasks2.add(userTaskBean);
                    }
                    linkedHashMap2.put(Integer.valueOf(numValueOf == null ? 0 : numValueOf.intValue()), userTaskCategoryBean2);
                }
                if (!map.containsKey(userTaskBean != null ? Integer.valueOf(userTaskBean.getPeriodId()) : null) && userTaskBean != null) {
                    Integer numValueOf2 = Integer.valueOf(Integer.valueOf(userTaskBean.getPeriodId()).intValue());
                    String period = userTaskBean.getPeriod();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList.add((UserTaskCategoryBean) ((Map.Entry) it2.next()).getValue());
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() {
                @Override
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((UserTaskCategoryBean) t).getSort()), Integer.valueOf(((UserTaskCategoryBean) t2).getSort()));
                }
            });
        }
        return arrayList;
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

    public final void createReward() {
        Flow<String> flowCreateReward = new TaskRewardListModel().createReward(this.request);
        LibBaseViewModel libBaseViewModel = this.viewModel;
        if (libBaseViewModel == null) {
            return;
        }
        ViewModelReqsKt.request$default(libBaseViewModel, flowCreateReward, null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.dialog.AddTaskDialogFragment$createReward$1$1", f = "AddTaskDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00501 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                int label;
                final AddTaskDialogFragment this$0;

                C00501(AddTaskDialogFragment addTaskDialogFragment, Continuation<? super C00501> continuation) {
                    super(2, continuation);
                    this.this$0 = addTaskDialogFragment;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00501(this.this$0, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00501) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.dismiss();
                    Function1<Integer, Unit> callBack = this.this$0.getCallBack();
                    if (callBack != null) {
                        callBack.invoke(Boxing.boxInt(0));
                    }
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00501(AddTaskDialogFragment.this, null));
                viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        Intrinsics.checkNotNullParameter(th, "it");
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        ToastHelper.showToast$default(message, false, 2, null);
                    }
                });
            }
        }, 2, null);
    }

    public final MutableLiveData<List<UserTaskCategoryBean>> getAllTasks() {
        return this.allTasks;
    }

    public final Function1<Integer, Unit> getCallBack() {
        return this.callBack;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_add_task;
    }

    public final DailyTaskCreateRequest getRequest() {
        return this.request;
    }

    public final LibBaseViewModel getViewModel() {
        return this.viewModel;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.animFromBottom().fullWidth().setGravity(80);
    }

    @Override
    public void initListener() {
        super.initListener();
        final View view = getView();
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_star);
        if (linearLayout != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view2) {
                    invoke2(view2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "it");
                    ViewExtendKt.visible((SelectStarView) this.this$0._$_findCachedViewById(R.id.select_star));
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_choose);
        if (textView != null) {
            ViewExtendKt.shakeClickNoMsg(textView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view2) {
                    invoke2(view2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "it");
                    ViewExtendKt.invisible((SelectStarView) this.this$0._$_findCachedViewById(R.id.select_star));
                    if (!this.this$0.isModifyCommonTask) {
                        List<UserTaskCategoryBean> value = this.this$0.getAllTasks().getValue();
                        if (!(value == null || value.isEmpty())) {
                            this.this$0.showChooseTaskDialog();
                            return;
                        }
                    }
                    this.this$0.getAllTask();
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_time);
        if (linearLayout2 != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout2, new Function1<View, Unit>() {

                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
                static final class AnonymousClass2 extends Lambda implements Function1<TaskTimeEditDialog.Result, Unit> {
                    final AddTaskDialogFragment this$0;

                    AnonymousClass2(AddTaskDialogFragment addTaskDialogFragment) {
                        super(1);
                        this.this$0 = addTaskDialogFragment;
                    }

                    private static final void m126invoke$lambda1$lambda0(AddTaskDialogFragment addTaskDialogFragment) {
                        Intrinsics.checkNotNullParameter(addTaskDialogFragment, "this$0");
                        KeyBoardUtils.INSTANCE.open((FontEditText) addTaskDialogFragment._$_findCachedViewById(R.id.et_name));
                    }

                    @Override
                    public Unit invoke(TaskTimeEditDialog.Result result) {
                        invoke2(result);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(TaskTimeEditDialog.Result result) {
                        Intrinsics.checkNotNullParameter(result, "it");
                        Dialog dialog = this.this$0.getDialog();
                        if (dialog != null) {
                            dialog.show();
                        }
                        FontEditText fontEditText = (FontEditText) this.this$0._$_findCachedViewById(R.id.et_name);
                        if (fontEditText != null) {
                            final AddTaskDialogFragment addTaskDialogFragment = this.this$0;
                            fontEditText.requestFocus();
                            fontEditText.postDelayed(
                            throw new UnsupportedOperationException("Method not decompiled: com.xh.module.taskrewardstu.modules.operate.dialog.AddTaskDialogFragment$initListener$1$3.AnonymousClass2.invoke2(com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskTimeEditDialog$Result):void");
                        }
                    }

                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view2) {
                        invoke2(view2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view2) {
                        Intrinsics.checkNotNullParameter(view2, "it");
                        ViewExtendKt.invisible((SelectStarView) this.this$0._$_findCachedViewById(R.id.select_star));
                        Dialog dialog = this.this$0.getDialog();
                        if (dialog != null) {
                            dialog.hide();
                        }
                        FontEditText fontEditText = (FontEditText) this.this$0._$_findCachedViewById(R.id.et_name);
                        if (fontEditText != null) {
                            KeyBoardUtils.INSTANCE.close(fontEditText);
                        }
                        FragmentManager parentFragmentManager = this.this$0.getParentFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
                        DialogUtils.showTaskTimeEditDialog(parentFragmentManager, this.this$0.curChoiceDate, new AnonymousClass2(this.this$0));
                    }
                });
            }
            FontEditText fontEditText = (FontEditText) _$_findCachedViewById(R.id.et_name);
            if (fontEditText != null) {
                fontEditText.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void afterTextChanged(Editable s) {
                        ViewExtendKt.invisible((SelectStarView) this.this$0._$_findCachedViewById(R.id.select_star));
                        if (s == null) {
                            this.this$0.getRequest().setName(null);
                        } else {
                            if (s.length() > 0) {
                                this.this$0.getRequest().setName(StringsKt.trim((CharSequence) s.toString()).toString());
                            }
                        }
                        this.this$0.check();
                    }

                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }
                });
            }
            FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.save);
            if (fontAdjustTextView != null) {
                ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view2) {
                        invoke2(view2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view2) {
                        Intrinsics.checkNotNullParameter(view2, "it");
                        List<Long> actualDayList = this.this$0.getRequest().getActualDayList();
                        boolean z = (actualDayList == null ? 0 : actualDayList.size()) > 1;
                        this.this$0.getRequest().setName(StringsKt.trim((CharSequence) String.valueOf(((FontEditText) this.this$0._$_findCachedViewById(R.id.et_name)).getText())).toString());
                        if (z) {
                            this.this$0.createReward();
                            return;
                        }
                        AddTaskDialogFragment addTaskDialogFragment = this.this$0;
                        String name = addTaskDialogFragment.getRequest().getName();
                        int type = this.this$0.getRequest().getType();
                        List<Long> actualDayList2 = this.this$0.getRequest().getActualDayList();
                        RepeatCheckReq repeatCheckReq = new RepeatCheckReq(null, actualDayList2 == null ? null : (Long) CollectionsKt.first((List) actualDayList2), null, null, name, Integer.valueOf(type), 1, 13, null);
                        final AddTaskDialogFragment addTaskDialogFragment2 = this.this$0;
                        Function0<Unit> function0 = new Function0<Unit>() {
                            {
                                super(0);
                            }

                            @Override
                            public Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            public final void invoke2() {
                                addTaskDialogFragment2.createReward();
                            }
                        };
                        final View view3 = view;
                        final AddTaskDialogFragment addTaskDialogFragment3 = this.this$0;
                        addTaskDialogFragment.repeatCheck(repeatCheckReq, function0, new Function1<String, Unit>() {
                            {
                                super(1);
                            }

                            @Override
                            public Unit invoke(String str) {
                                invoke2(str);
                                return Unit.INSTANCE;
                            }

                            public final void invoke2(String str) {
                                Context context = view3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "context");
                                if (str == null) {
                                    str = "任务已存在相同名称，是否继续？";
                                }
                                final AddTaskDialogFragment addTaskDialogFragment4 = addTaskDialogFragment3;
                                Dialogs.showCreateRepeatPrompt(context, "继续创建", str, new Dialogs.DialogCallback() {
                                    @Override
                                    public void onConfirm(Object any) {
                                        addTaskDialogFragment4.getRequest().setRepeatSwitch(2);
                                        addTaskDialogFragment4.createReward();
                                    }
                                });
                            }
                        });
                    }
                });
            }
            SelectStarView selectStarView = (SelectStarView) _$_findCachedViewById(R.id.select_star);
            if (selectStarView == null) {
                return;
            }
            selectStarView.setCallBack(new Function1<Integer, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    this.this$0.getRequest().setRewardStar(i);
                    this.this$0.setChooseStarText(i);
                }
            });
        }

        @Override
        public void initView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_star);
            if (imageView != null) {
                imageView.setSelected(true);
            }
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.iv_time);
            if (imageView2 != null) {
                imageView2.setSelected(true);
            }
            FontEditText fontEditText = (FontEditText) _$_findCachedViewById(R.id.et_name);
            if (fontEditText != null) {
                fontEditText.requestFocus();
                fontEditText.postDelayed(new Runnable() {
                    @Override
                    public final void run() {
                        AddTaskDialogFragment.m124initView$lambda2$lambda1$lambda0(this.f$0);
                    }
                }, 200L);
            }
            getRequest().setStartDateTime(this.date);
            if (this.curChoiceDate == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new LocalDate(this.date));
                TaskTimeEditDialog.Result resultCreate = TaskTimeEditDialog.Result.INSTANCE.create(arrayList, null, 0L);
                this.curChoiceDate = resultCreate;
                showDate(resultCreate);
            }
        }

        @Override
        public void onDestroyView() {
            super.onDestroyView();
            _$_clearFindViewByIdCache();
        }

        public final void repeatCheck(RepeatCheckReq request, final Function0<Unit> successCallback, final Function1<? super String, Unit> failCallback) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(successCallback, "successCallback");
            Intrinsics.checkNotNullParameter(failCallback, "failCallback");
            Flow<String> flowRepeatCheck = new BatchReqModel().repeatCheck(request);
            LibBaseViewModel libBaseViewModel = this.viewModel;
            if (libBaseViewModel == null) {
                return;
            }
            ViewModelReqsKt.request$default(libBaseViewModel, flowRepeatCheck, null, new Function1<ViewModelReqBuilder<String>, Unit>() {

                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.dialog.AddTaskDialogFragment$repeatCheck$1$1", f = "AddTaskDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C00521 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                    final Function0<Unit> $successCallback;
                    int label;

                    C00521(Function0<Unit> function0, Continuation<? super C00521> continuation) {
                        super(2, continuation);
                        this.$successCallback = function0;
                    }

                    @Override
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C00521(this.$successCallback, continuation);
                    }

                    @Override
                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return ((C00521) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.$successCallback.invoke();
                        return Unit.INSTANCE;
                    }
                }

                @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "business", "Lcom/yzy/http/exception/BusinessBean;", "cause", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.dialog.AddTaskDialogFragment$repeatCheck$1$2", f = "AddTaskDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass2 extends SuspendLambda implements Function4<FlowCollector<? super String>, BusinessBean, XhNetException, Continuation<? super Unit>, Object> {
                    final Function1<String, Unit> $failCallback;
                    Object L$0;
                    int label;

                    AnonymousClass2(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
                        super(4, continuation);
                        this.$failCallback = function1;
                    }

                    @Override
                    public final Object invoke(FlowCollector<? super String> flowCollector, BusinessBean businessBean, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$failCallback, continuation);
                        anonymousClass2.L$0 = businessBean;
                        return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.$failCallback.invoke(((BusinessBean) this.L$0).getMsg());
                        return Unit.INSTANCE;
                    }
                }

                {
                    super(1);
                }

                @Override
                public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                    invoke2(viewModelReqBuilder);
                    return Unit.INSTANCE;
                }

                public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                    Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                    viewModelReqBuilder.success(new C00521(successCallback, null));
                    viewModelReqBuilder.onBusinessCode(10101020304L, new AnonymousClass2(failCallback, null));
                    viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                        @Override
                        public Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(Throwable th) {
                            Intrinsics.checkNotNullParameter(th, "it");
                            String message = th.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            ToastHelper.showToast$default(message, false, 2, null);
                        }
                    });
                }
            }, 2, null);
        }

        public final void setCallBack(Function1<? super Integer, Unit> function1) {
            this.callBack = function1;
        }

        public final void setViewModel(LibBaseViewModel libBaseViewModel) {
            this.viewModel = libBaseViewModel;
        }
    }
