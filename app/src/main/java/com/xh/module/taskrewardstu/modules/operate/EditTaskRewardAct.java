package com.xh.module.taskrewardstu.modules.operate;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.event.RefreshTaskListEvent;
import com.xh.module.taskrewardstu.ext.TimeExtKt;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskEditRequest;
import com.xh.module.taskrewardstu.http.request.RepeatCheckReq;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangDialog;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangeType;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskTimeEditDialog;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.dialog.DialogUtils;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnChooseTaskCallBackListener;
import com.xh.module.taskrewardstu.pop.ChoiceStarPopupWindow;
import com.xh.module.taskrewardstu.utils.KeyBoardUtil;
import com.xh.module.taskrewardstu.utils.KeyBoardUtils;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.ClearEditText;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.flowbus.FlowBusExtKt;
import com.xh.response.libcommon.utils.SoftInputUtil;
import com.xh.xhcore.common.util.XHScreenUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0019H\u0002J\b\u0010!\u001a\u00020\u0012H\u0016J\b\u0010\"\u001a\u00020\u000eH\u0002J\b\u0010#\u001a\u00020\u000eH\u0002J\"\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020\u0012H\u0016J\b\u0010)\u001a\u00020\u0012H\u0014J\b\u0010*\u001a\u00020\u0012H\u0002J\b\u0010+\u001a\u00020\u0012H\u0016J\u0012\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u0010\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0005H\u0002J\u0010\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0007H\u0002J\u0010\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020\u0012H\u0002J\u0010\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020\tH\u0002J\b\u00109\u001a\u00020\u0012H\u0002J\b\u0010:\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/operate/EditTaskRewardAct;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/modules/operate/OperateTaskRewardViewModel;", "()V", "TO_USERTASK", "", "checkTask", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "curChoiceDate", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "curChoiceRewardStar", "data", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "isModifyCommonTask", "", "mTaskTimeEditDialog", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog;", "check", "", "any", "", "checkEditOtherContent", "getLayoutResId", "getWithoutHistoryDate", "", "", "dateList", "", "now", "handleSave", "handleSingleChangeDate", "handleSingleDate", "checkDate", "initView", "isEditMode", "isSingleChangeDate", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "onDestroy", "postRefreshTaskList", "registerLiveData", "setChooseDateText", "text", "", "setChooseStarText", "rewardStar", "setTask", "task", "showChooseStarDialog", "anchorView", "Landroid/view/View;", "showChooseTaskDialog", "showDate", "choiceDateResult", "showTaskTimeEditDialog", "statusBarColor", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EditTaskRewardAct extends BaseActivity<OperateTaskRewardViewModel> {
    private final int TO_USERTASK;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserTaskBean checkTask;
    private TaskTimeEditDialog.Result curChoiceDate;
    private int curChoiceRewardStar;
    private DailyTaskDto data;
    private boolean isModifyCommonTask;
    private TaskTimeEditDialog mTaskTimeEditDialog;

    private final void check() {
        ((FontAdjustTextView) _$_findCachedViewById(R.id.tvSave)).setEnabled(!(check(((OperateTaskRewardViewModel) getMViewModel()).getRequest().getActualDayList()) || check(((OperateTaskRewardViewModel) getMViewModel()).getRequest().getName())));
    }

    private final boolean check(Object any) {
        return any == null || Intrinsics.areEqual("", any);
    }

    private final boolean checkEditOtherContent() {
        DailyTaskDto dailyTaskDto = this.data;
        if (!TextUtils.equals(dailyTaskDto == null ? null : dailyTaskDto.getName(), StringsKt.trim((CharSequence) String.valueOf(((ClearEditText) _$_findCachedViewById(R.id.etName)).getText())).toString())) {
            return true;
        }
        DailyTaskDto dailyTaskDto2 = this.data;
        Integer numValueOf = dailyTaskDto2 == null ? null : Integer.valueOf(dailyTaskDto2.getRewardStar());
        int rewardStar = ((OperateTaskRewardViewModel) getMViewModel()).getEdit().getRewardStar();
        if (numValueOf == null || numValueOf.intValue() != rewardStar) {
            return true;
        }
        DailyTaskDto dailyTaskDto3 = this.data;
        Long lValueOf = dailyTaskDto3 == null ? null : Long.valueOf(dailyTaskDto3.getContinueTime());
        long continueTime = ((OperateTaskRewardViewModel) getMViewModel()).getEdit().getContinueTime();
        if (lValueOf == null || lValueOf.longValue() != continueTime) {
            return true;
        }
        DailyTaskDto dailyTaskDto4 = this.data;
        return !Intrinsics.areEqual(dailyTaskDto4 != null ? dailyTaskDto4.getStartTaskTime() : null, ((OperateTaskRewardViewModel) getMViewModel()).getEdit().getStartTaskTime());
    }

    private final List<Long> getWithoutHistoryDate(List<Long> dateList, long now) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : dateList) {
            if (((Number) obj).longValue() >= now) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void handleSave(DailyTaskDto data) {
        List<Long> actualDayList = ((OperateTaskRewardViewModel) getMViewModel()).getEdit().getActualDayList();
        List<Long> list = actualDayList;
        if (list == null || list.isEmpty()) {
            ToastExtendKt.toast$default("请选择日期", false, 1, (Object) null);
            return;
        }
        List<Long> withoutHistoryDate = getWithoutHistoryDate(actualDayList, LocalDate.now().toDate().getTime());
        if (withoutHistoryDate.size() == 1) {
            handleSingleDate(data, ((Number) CollectionsKt.first((List) withoutHistoryDate)).longValue());
            return;
        }
        if (withoutHistoryDate.isEmpty() || isSingleChangeDate()) {
            handleSingleChangeDate(data, actualDayList);
            return;
        }
        Long startDateTime = ((OperateTaskRewardViewModel) getMViewModel()).getEdit().getStartDateTime();
        if (startDateTime == null) {
            return;
        }
        if (!DateExtendKt.hasAfterDay(Long.valueOf(startDateTime.longValue()), actualDayList)) {
            ((OperateTaskRewardViewModel) getMViewModel()).editRewardBatch(actualDayList.size() <= 1 ? ChooseRangeType.Single : ChooseRangeType.AllInGroup);
            return;
        }
        ChooseRangDialog chooseRangDialogNewInstance = ChooseRangDialog.INSTANCE.newInstance("此任务为周期任务，请选择修改范围", new Function1<ChooseRangeType, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(ChooseRangeType chooseRangeType) {
                invoke2(chooseRangeType);
                return Unit.INSTANCE;
            }

            public final void invoke2(ChooseRangeType chooseRangeType) {
                Intrinsics.checkNotNullParameter(chooseRangeType, "it");
                ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).editRewardBatch(chooseRangeType);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        chooseRangDialogNewInstance.show(supportFragmentManager);
    }

    private final void handleSingleChangeDate(DailyTaskDto data, List<Long> dateList) {
        ((OperateTaskRewardViewModel) getMViewModel()).editRewardBatch(dateList.size() <= 1 ? ChooseRangeType.Single : ChooseRangeType.AllInGroup);
    }

    private final void handleSingleDate(DailyTaskDto data, long checkDate) {
        ((OperateTaskRewardViewModel) getMViewModel()).repeatCheck(new RepeatCheckReq(Integer.valueOf(data.getQualityType()), Long.valueOf(checkDate), null, data.getId(), ((OperateTaskRewardViewModel) getMViewModel()).getEdit().getName(), Integer.valueOf(data.getType()), 2, 4, null), new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).getEdit().setRepeatSwitch(false);
                ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).editRewardBatch(ChooseRangeType.Single);
            }
        }, new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Context context = EditTaskRewardAct.this.getContext();
                if (str == null) {
                    str = "编辑任务已存在相同名称，是否继续？";
                }
                final EditTaskRewardAct editTaskRewardAct = EditTaskRewardAct.this;
                Dialogs.showCreateRepeatPrompt(context, "继续编辑", str, new Dialogs.DialogCallback() {
                    @Override
                    public void onConfirm(Object any) {
                        ((OperateTaskRewardViewModel) editTaskRewardAct.getMViewModel()).getEdit().setRepeatSwitch(false);
                        ((OperateTaskRewardViewModel) editTaskRewardAct.getMViewModel()).editRewardBatch(ChooseRangeType.Single);
                    }
                });
            }
        });
    }

    private static final void m103initView$lambda2$lambda1(EditTaskRewardAct editTaskRewardAct) {
        Intrinsics.checkNotNullParameter(editTaskRewardAct, "this$0");
        KeyBoardUtils.INSTANCE.open((ClearEditText) editTaskRewardAct._$_findCachedViewById(R.id.etName));
    }

    private static final void m104initView$lambda4(EditTaskRewardAct editTaskRewardAct, List list) {
        Intrinsics.checkNotNullParameter(editTaskRewardAct, "this$0");
        editTaskRewardAct.showChooseTaskDialog();
    }

    private final boolean isEditMode() {
        return getIntent().getSerializableExtra("PARAMS_BEAN") != null;
    }

    private final boolean isSingleChangeDate() {
        return !checkEditOtherContent();
    }

    private final void postRefreshTaskList() {
        FlowBusExtKt.postEvent$default(new RefreshTaskListEvent(null, null, 3, null), null, 2, null);
    }

    private static final void m109registerLiveData$lambda11(EditTaskRewardAct editTaskRewardAct, String str) {
        Intrinsics.checkNotNullParameter(editTaskRewardAct, "this$0");
        editTaskRewardAct.showToast(Intrinsics.stringPlus("创建每日任务成功", str));
        editTaskRewardAct.postRefreshTaskList();
        editTaskRewardAct.finish();
    }

    private static final void m110registerLiveData$lambda12(EditTaskRewardAct editTaskRewardAct, String str) {
        Intrinsics.checkNotNullParameter(editTaskRewardAct, "this$0");
        editTaskRewardAct.showToast(Intrinsics.stringPlus("编辑每日任务成功", str));
        editTaskRewardAct.postRefreshTaskList();
        editTaskRewardAct.finish();
    }

    private static final void m111registerLiveData$lambda13(EditTaskRewardAct editTaskRewardAct, String str) {
        Intrinsics.checkNotNullParameter(editTaskRewardAct, "this$0");
        editTaskRewardAct.showToast(str);
        editTaskRewardAct.postRefreshTaskList();
        editTaskRewardAct.finish();
    }

    private static final void m112registerLiveData$lambda14(EditTaskRewardAct editTaskRewardAct, String str) {
        Intrinsics.checkNotNullParameter(editTaskRewardAct, "this$0");
        editTaskRewardAct.showToast(str);
    }

    private final void setChooseDateText(String text) {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivDate);
        if (imageView != null) {
            String str = text;
            imageView.setSelected(!(str == null || str.length() == 0));
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvDate);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setText(text);
    }

    private final void setChooseStarText(int rewardStar) {
        this.curChoiceRewardStar = rewardStar;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivAddStar);
        if (imageView != null) {
            imageView.setSelected(true);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.curChoiceRewardStar);
        sb.append((char) 26143);
        String string = sb.toString();
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvStar);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setText(string);
    }

    private final void setTask(UserTaskBean task) {
        ((ClearEditText) _$_findCachedViewById(R.id.etName)).setText(task.getTaskName());
        try {
            ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R.id.etName);
            Editable text = ((ClearEditText) _$_findCachedViewById(R.id.etName)).getText();
            clearEditText.setSelection(text == null ? 0 : text.length());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (task.getTaskType() != 1) {
            setChooseStarText(task.getRewardStar());
            if (this.data == null) {
                ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setStudentTaskId(task.getTaskId());
            }
        } else if (this.data == null) {
            ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setStudentTaskId(null);
        }
        if (this.data != null) {
            DailyTaskEditRequest edit = ((OperateTaskRewardViewModel) getMViewModel()).getEdit();
            String taskName = task.getTaskName();
            edit.setName(taskName != null ? taskName : "");
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setRewardStar(task.getRewardStar());
            return;
        }
        DailyTaskCreateRequest request = ((OperateTaskRewardViewModel) getMViewModel()).getRequest();
        String taskLabelName = task.getTaskLabelName();
        request.setLabel(taskLabelName != null ? taskLabelName : "");
        ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setLabelId(task.getTaskLabelId());
        ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setName(task.getTaskName());
        ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setRewardStar(task.getRewardStar());
        check();
    }

    private final void showChooseStarDialog(View anchorView) {
        ChoiceStarPopupWindow choiceStarPopupWindowOf = ChoiceStarPopupWindow.INSTANCE.of(getContext(), new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).getRequest().setRewardStar(i);
                ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).getEdit().setRewardStar(i);
                EditTaskRewardAct.this.setChooseStarText(i);
            }
        });
        choiceStarPopupWindowOf.setWidth(XHScreenUtil.getScreenWidth());
        choiceStarPopupWindowOf.createPopup();
        choiceStarPopupWindowOf.showAtAnchorView(anchorView, 2, 3, 0, CommonExtendKt.dp2px(Float.valueOf(15.0f)));
    }

    private final void showChooseTaskDialog() {
        this.isModifyCommonTask = false;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        DialogUtils.showChooseTaskDialog(supportFragmentManager, ((OperateTaskRewardViewModel) getMViewModel()).getAllTasks().getValue(), new OnChooseTaskCallBackListener() {
            @Override
            public void onChooseTask(UserTaskBean task) {
                if (task == null) {
                    return;
                }
                EditTaskRewardAct.this.checkTask = task;
                EditTaskRewardAct.this.setTask(task);
            }

            @Override
            public void onDismiss() {
                if (KeyBoardUtil.INSTANCE.isKeyboardShown(EditTaskRewardAct.this.getContext(), EditTaskRewardAct.this.getWindow().getDecorView())) {
                    SoftInputUtil.INSTANCE.hideSoftInput(EditTaskRewardAct.this.getContext());
                }
            }

            @Override
            public void onModifyTask() {
                EditTaskRewardAct.this.isModifyCommonTask = true;
            }
        });
    }

    private final void showDate(TaskTimeEditDialog.Result choiceDateResult) {
        setChooseDateText(TimeUtils.INSTANCE.formatChoiceTimeText(choiceDateResult));
        List<LocalDate> dateList = choiceDateResult.getDateList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dateList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((LocalDate) it.next()).toDate().getTime()));
        }
        TaskTimeEditDialog.TimeResult startTime = choiceDateResult.getStartTime();
        Long lValueOf = startTime == null ? null : Long.valueOf(startTime.toTime());
        TaskTimeEditDialog.TimeResult continueTime = choiceDateResult.getContinueTime();
        long time = continueTime == null ? 0L : continueTime.toTime();
        Boolean repeat = choiceDateResult.getRepeat();
        boolean zBooleanValue = repeat == null ? true : repeat.booleanValue();
        DailyTaskCreateRequest request = ((OperateTaskRewardViewModel) getMViewModel()).getRequest();
        request.setStartTaskTime(lValueOf);
        request.setContinueTime(time);
        request.setActualDayList(arrayList);
        request.setRepeatSwitch(zBooleanValue);
        DailyTaskEditRequest edit = ((OperateTaskRewardViewModel) getMViewModel()).getEdit();
        edit.setStartTaskTime(lValueOf);
        edit.setContinueTime(time);
        edit.setActualDayList(arrayList);
        edit.setRepeatSwitch(zBooleanValue);
        check();
    }

    private final void showTaskTimeEditDialog() {
        TaskTimeEditDialog taskTimeEditDialog = this.mTaskTimeEditDialog;
        if (taskTimeEditDialog != null) {
            taskTimeEditDialog.dismissDialog();
            this.mTaskTimeEditDialog = null;
        }
        TaskTimeEditDialog.Result result = this.curChoiceDate;
        if (result == null) {
            return;
        }
        TaskTimeEditDialog taskTimeEditDialogNewInstance = TaskTimeEditDialog.INSTANCE.newInstance(result, new Function1<TaskTimeEditDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(TaskTimeEditDialog.Result result2) {
                invoke2(result2);
                return Unit.INSTANCE;
            }

            public final void invoke2(TaskTimeEditDialog.Result result2) {
                Intrinsics.checkNotNullParameter(result2, "it");
                EditTaskRewardAct.this.curChoiceDate = result2;
                EditTaskRewardAct.this.showDate(result2);
                EditTaskRewardAct.this.mTaskTimeEditDialog = null;
            }
        });
        this.mTaskTimeEditDialog = taskTimeEditDialogNewInstance;
        if (taskTimeEditDialogNewInstance == null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        taskTimeEditDialogNewInstance.show(supportFragmentManager);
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
        return R.layout.taskrewardstu_act_edit_task_reward;
    }

    @Override
    public void initView() {
        Long startTaskTime;
        List<Long> actualDayList;
        super.initView();
        this.data = (DailyTaskDto) getIntent().getSerializableExtra("PARAMS_BEAN");
        long continueTime = 0;
        long longExtra = getIntent().getLongExtra("PARAMS_DATE", 0L);
        this.checkTask = (UserTaskBean) getIntent().getSerializableExtra("PARAMS_USER_TASK_BEAN");
        final DailyTaskDto dailyTaskDto = this.data;
        boolean z = true;
        ArrayList arrayList = null;
        if (dailyTaskDto != null) {
            continueTime = dailyTaskDto.getContinueTime();
            startTaskTime = dailyTaskDto.getStartTaskTime();
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setStudentTaskId(dailyTaskDto.getId());
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setContinueTime(continueTime);
            DailyTaskEditRequest edit = ((OperateTaskRewardViewModel) getMViewModel()).getEdit();
            String name = dailyTaskDto.getName();
            if (name == null) {
                name = "";
            }
            edit.setName(name);
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setRemark(dailyTaskDto.getRemark());
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setRewardStar(dailyTaskDto.getRewardStar());
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setStartDateTime(Long.valueOf(longExtra));
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setStartTaskTime(startTaskTime);
            DailyTaskEditRequest edit2 = ((OperateTaskRewardViewModel) getMViewModel()).getEdit();
            List<Long> actualDayList2 = dailyTaskDto.getActualDayList();
            edit2.setActualDayList(actualDayList2 == null ? null : CollectionsKt.toMutableList((Collection) actualDayList2));
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tvTitle)).setText(getResources().getString(R.string.taskrewardstu_edit_daily_task));
            ((ClearEditText) _$_findCachedViewById(R.id.etName)).setText(dailyTaskDto.getName());
            try {
                ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R.id.etName);
                Editable text = ((ClearEditText) _$_findCachedViewById(R.id.etName)).getText();
                clearEditText.setSelection(text == null ? 0 : text.length());
            } catch (Exception e) {
                e.printStackTrace();
            }
            setChooseStarText(dailyTaskDto.getRewardStar());
            ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setName(dailyTaskDto.getName());
            ((ClearEditText) _$_findCachedViewById(R.id.etName)).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tvSave)).setEnabled(true);
        } else {
            ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setStartDateTime(Long.valueOf(longExtra));
            UserTaskBean userTaskBean = this.checkTask;
            if (userTaskBean != null) {
                setTask(userTaskBean);
            }
            startTaskTime = null;
        }
        if (this.curChoiceDate == null) {
            if (dailyTaskDto != null && (actualDayList = dailyTaskDto.getActualDayList()) != null) {
                arrayList = TimeExtKt.formatToLocalDates(actualDayList);
            }
            List<LocalDate> list = arrayList;
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            if (z) {
                arrayList = new ArrayList();
                arrayList.add(new LocalDate(longExtra));
            }
            TaskTimeEditDialog.Result resultCreate = TaskTimeEditDialog.Result.INSTANCE.create(arrayList, startTaskTime, Long.valueOf(continueTime));
            this.curChoiceDate = resultCreate;
            showDate(resultCreate);
        }
        if (!isEditMode()) {
            ViewExtendKt.gone(_$_findCachedViewById(R.id.vSpace));
            ViewExtendKt.gone((FontAdjustTextView) _$_findCachedViewById(R.id.tvDelete));
            ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R.id.etName);
            clearEditText2.requestFocus();
            clearEditText2.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    EditTaskRewardAct.m103initView$lambda2$lambda1(this.f$0);
                }
            }, 200L);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivBack);
        if (imageView != null) {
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
                    EditTaskRewardAct.this.onBackPressed();
                }
            });
        }
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) _$_findCachedViewById(R.id.tvDelete), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                String name2;
                Intrinsics.checkNotNullParameter(view, "it");
                DailyTaskDto dailyTaskDto2 = dailyTaskDto;
                if (dailyTaskDto2 == null ? false : DateExtendKt.hasAfterDay(Long.valueOf(dailyTaskDto2.getStartDateTime()), dailyTaskDto.getActualDayList())) {
                    ChooseRangDialog.Companion companion = ChooseRangDialog.INSTANCE;
                    final EditTaskRewardAct editTaskRewardAct = this;
                    ChooseRangDialog chooseRangDialogNewInstance = companion.newInstance("此任务为周期任务，请选择删除范围", new Function1<ChooseRangeType, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(ChooseRangeType chooseRangeType) {
                            invoke2(chooseRangeType);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(ChooseRangeType chooseRangeType) {
                            Intrinsics.checkNotNullParameter(chooseRangeType, "it");
                            ((OperateTaskRewardViewModel) editTaskRewardAct.getMViewModel()).deleteRewardBatch(chooseRangeType);
                        }
                    });
                    FragmentManager supportFragmentManager = this.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                    chooseRangDialogNewInstance.show(supportFragmentManager);
                    return;
                }
                EditTaskRewardAct editTaskRewardAct2 = this;
                DailyTaskDto dailyTaskDto3 = dailyTaskDto;
                String str = "";
                if (dailyTaskDto3 != null && (name2 = dailyTaskDto3.getName()) != null) {
                    str = name2;
                }
                final EditTaskRewardAct editTaskRewardAct3 = this;
                Dialogs.showDeletePrompt(editTaskRewardAct2, str, new Dialogs.DialogCallback() {
                    @Override
                    public void onConfirm(Object any) {
                        ((OperateTaskRewardViewModel) editTaskRewardAct3.getMViewModel()).deleteRewardBatch(ChooseRangeType.Single);
                    }
                });
            }
        });
        ClearEditText clearEditText3 = (ClearEditText) _$_findCachedViewById(R.id.etName);
        Intrinsics.checkNotNullExpressionValue(clearEditText3, "etName");
        clearEditText3.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                if (s == null) {
                    ((OperateTaskRewardViewModel) this.this$0.getMViewModel()).getRequest().setName(null);
                } else {
                    if (s.length() > 0) {
                        ((OperateTaskRewardViewModel) this.this$0.getMViewModel()).getRequest().setName(StringsKt.trim((CharSequence) s.toString()).toString());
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
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvChoose);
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
                    ClearEditText clearEditText4 = (ClearEditText) EditTaskRewardAct.this._$_findCachedViewById(R.id.etName);
                    if (clearEditText4 != null) {
                        KeyBoardUtils.INSTANCE.close(clearEditText4);
                    }
                    if (!EditTaskRewardAct.this.isModifyCommonTask) {
                        List<UserTaskCategoryBean> value = ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).getAllTasks().getValue();
                        if (!(value == null || value.isEmpty())) {
                            EditTaskRewardAct.this.showChooseTaskDialog();
                            return;
                        }
                    }
                    ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).getAllTask();
                }
            });
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llDate);
        if (linearLayout != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout, new Function1<View, Unit>() {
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
                    EditTaskRewardAct.this.showTaskTimeEditDialog();
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.llAddStar);
        if (linearLayout2 != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout2, new Function1<View, Unit>() {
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
                    EditTaskRewardAct.this.showChooseStarDialog(view);
                }
            });
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvSave);
        if (fontAdjustTextView != null) {
            ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                    DailyTaskDto dailyTaskDto2 = EditTaskRewardAct.this.data;
                    if (dailyTaskDto2 == null) {
                        return;
                    }
                    ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).getEdit().setRewardStar(EditTaskRewardAct.this.curChoiceRewardStar);
                    ((OperateTaskRewardViewModel) EditTaskRewardAct.this.getMViewModel()).getEdit().setName(StringsKt.trim((CharSequence) String.valueOf(((ClearEditText) EditTaskRewardAct.this._$_findCachedViewById(R.id.etName)).getText())).toString());
                    EditTaskRewardAct.this.handleSave(dailyTaskDto2);
                }
            });
        }
        ((OperateTaskRewardViewModel) getMViewModel()).getAllTasks().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                EditTaskRewardAct.m104initView$lambda4(this.f$0, (List) obj);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (-1 == resultCode && requestCode == this.TO_USERTASK) {
            this.isModifyCommonTask = true;
        }
    }

    @Override
    public void onBackPressed() {
        setResult(0);
        finish();
    }

    @Override
    protected void onDestroy() {
        TaskTimeEditDialog taskTimeEditDialog = this.mTaskTimeEditDialog;
        if (taskTimeEditDialog != null) {
            taskTimeEditDialog.dismissDialog();
            this.mTaskTimeEditDialog = null;
        }
        super.onDestroy();
    }

    @Override
    public void registerLiveData() {
        super.registerLiveData();
        EditTaskRewardAct editTaskRewardAct = this;
        ((OperateTaskRewardViewModel) getMViewModel()).getCreateState().observe(editTaskRewardAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                EditTaskRewardAct.m109registerLiveData$lambda11(this.f$0, (String) obj);
            }
        });
        ((OperateTaskRewardViewModel) getMViewModel()).getEditState().observe(editTaskRewardAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                EditTaskRewardAct.m110registerLiveData$lambda12(this.f$0, (String) obj);
            }
        });
        ((OperateTaskRewardViewModel) getMViewModel()).getFinishState().observe(editTaskRewardAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                EditTaskRewardAct.m111registerLiveData$lambda13(this.f$0, (String) obj);
            }
        });
        ((OperateTaskRewardViewModel) getMViewModel()).getErrorState().observe(editTaskRewardAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                EditTaskRewardAct.m112registerLiveData$lambda14(this.f$0, (String) obj);
            }
        });
    }

    @Override
    public int statusBarColor() {
        return Color.parseColor("#ffffff");
    }
}
