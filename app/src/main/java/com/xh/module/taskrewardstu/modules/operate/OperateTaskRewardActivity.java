package com.xh.module.taskrewardstu.modules.operate;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.kyleduo.switchbutton.SwitchButton;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskEditRequest;
import com.xh.module.taskrewardstu.http.request.RepeatCheckReq;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangDialog;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangeType;
import com.xh.module.taskrewardstu.modules.operate.dialog.TaskRepeatDialog;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.dialog.ChooseDateDialog;
import com.xh.module.taskrewardstu.modules.usertask.dialog.DialogUtils;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnChooseTaskCallBackListener;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnStartTimeCallBackListener;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnTimeLongCallBackListener;
import com.xh.module.taskrewardstu.utils.KeyBoardUtil;
import com.xh.module.taskrewardstu.utils.KeyBoardUtils;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.ClearEditText;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.InputStatViewAddTask;
import com.xh.response.ext.LocalDateExtKt;
import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.SoftInputUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u000fH\u0002J\"\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0007H\u0002J\b\u0010$\u001a\u00020\u0011H\u0002J\b\u0010%\u001a\u00020\u0011H\u0002J\b\u0010&\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/operate/OperateTaskRewardActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/modules/operate/OperateTaskRewardViewModel;", "()V", "TO_USERTASK", "", "checkTask", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "curChoiceDate", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result;", "data", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "date", "", "isModifyCommonTask", "", "check", "", "any", "", "getDateString", "", "time", "isEmpty", "getLayoutResId", "initView", "isEditMode", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "registerLiveData", "requestEditRewardBatch", "setTask", "task", "showChooseTaskDialog", "showDate", "statusBarColor", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OperateTaskRewardActivity extends BaseActivity<OperateTaskRewardViewModel> {
    private final int TO_USERTASK;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserTaskBean checkTask;
    private ChooseDateDialog.Result curChoiceDate;
    private DailyTaskDto data;
    private long date;
    private boolean isModifyCommonTask;

    private final void check() {
        ((FontAdjustTextView) _$_findCachedViewById(R.id.save)).setEnabled((check(((OperateTaskRewardViewModel) getMViewModel()).getRequest().getActualDayList()) || check(((OperateTaskRewardViewModel) getMViewModel()).getRequest().getName()) || check(Long.valueOf(((OperateTaskRewardViewModel) getMViewModel()).getRequest().getContinueTime()))) ? false : true);
    }

    private final boolean check(Object any) {
        return any == null;
    }

    private final String getDateString(long time, boolean isEmpty) {
        String toDateStr = isEmpty ? DateExtendKt.formatToDateStr(time, "MM月dd日") : DateExtendKt.formatToDateStr(time, "、MM月dd日");
        return LocalDateExtKt.isEqualNow(new LocalDate(time)) ? Intrinsics.stringPlus(toDateStr, "（今天）") : new LocalDate(time).isEqual(LocalDate.now().plusDays(1)) ? Intrinsics.stringPlus(toDateStr, "（明天）") : new LocalDate(time).isEqual(LocalDate.now().plusDays(2)) ? Intrinsics.stringPlus(toDateStr, "（后天）") : toDateStr;
    }

    private static final void m113initView$lambda2$lambda1(OperateTaskRewardActivity operateTaskRewardActivity) {
        Intrinsics.checkNotNullParameter(operateTaskRewardActivity, "this$0");
        KeyBoardUtils.INSTANCE.open((ClearEditText) operateTaskRewardActivity._$_findCachedViewById(R.id.et_name));
    }

    private static final void m114initView$lambda4(OperateTaskRewardActivity operateTaskRewardActivity, List list) {
        Intrinsics.checkNotNullParameter(operateTaskRewardActivity, "this$0");
        operateTaskRewardActivity.showChooseTaskDialog();
    }

    private final boolean isEditMode() {
        return getIntent().getSerializableExtra("PARAMS_BEAN") != null;
    }

    private static final void m120registerLiveData$lambda6(OperateTaskRewardActivity operateTaskRewardActivity, String str) {
        Intrinsics.checkNotNullParameter(operateTaskRewardActivity, "this$0");
        operateTaskRewardActivity.showToast(Intrinsics.stringPlus("创建每日任务成功", str));
        operateTaskRewardActivity.setResult(-1);
        operateTaskRewardActivity.finish();
    }

    private static final void m121registerLiveData$lambda7(OperateTaskRewardActivity operateTaskRewardActivity, String str) {
        Intrinsics.checkNotNullParameter(operateTaskRewardActivity, "this$0");
        operateTaskRewardActivity.showToast(Intrinsics.stringPlus("编辑每日任务成功", str));
        operateTaskRewardActivity.setResult(-1);
        operateTaskRewardActivity.finish();
    }

    private static final void m122registerLiveData$lambda8(OperateTaskRewardActivity operateTaskRewardActivity, String str) {
        Intrinsics.checkNotNullParameter(operateTaskRewardActivity, "this$0");
        operateTaskRewardActivity.showToast(str);
        operateTaskRewardActivity.setResult(-1);
        operateTaskRewardActivity.finish();
    }

    private static final void m123registerLiveData$lambda9(OperateTaskRewardActivity operateTaskRewardActivity, String str) {
        Intrinsics.checkNotNullParameter(operateTaskRewardActivity, "this$0");
        operateTaskRewardActivity.showToast(str);
    }

    private final void requestEditRewardBatch(DailyTaskDto data) {
        if (!DateExtendKt.hasAfterDay(Long.valueOf(this.date), data == null ? null : data.getActualDayList())) {
            ((OperateTaskRewardViewModel) getMViewModel()).editRewardBatch(ChooseRangeType.Single);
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
                ((OperateTaskRewardViewModel) OperateTaskRewardActivity.this.getMViewModel()).getEdit().setRewardStar(((InputStatViewAddTask) OperateTaskRewardActivity.this._$_findCachedViewById(R.id.input_star)).getCurrent());
                ((OperateTaskRewardViewModel) OperateTaskRewardActivity.this.getMViewModel()).getEdit().setName(StringsKt.trim((CharSequence) String.valueOf(((ClearEditText) OperateTaskRewardActivity.this._$_findCachedViewById(R.id.et_name)).getText())).toString());
                ((OperateTaskRewardViewModel) OperateTaskRewardActivity.this.getMViewModel()).editRewardBatch(chooseRangeType);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        chooseRangDialogNewInstance.show(supportFragmentManager);
    }

    private final void setTask(UserTaskBean task) {
        ((ClearEditText) _$_findCachedViewById(R.id.et_name)).setText(task.getTaskName());
        try {
            ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R.id.et_name);
            Editable text = ((ClearEditText) _$_findCachedViewById(R.id.et_name)).getText();
            clearEditText.setSelection(text == null ? 0 : text.length());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (task.getTaskType() != 1) {
            if (task.getRewardStar() > 3) {
                ((InputStatViewAddTask) _$_findCachedViewById(R.id.input_star)).setMaxStar(10);
            } else {
                ((InputStatViewAddTask) _$_findCachedViewById(R.id.input_star)).setMaxStar(3);
            }
            ((InputStatViewAddTask) _$_findCachedViewById(R.id.input_star)).setText(task.getRewardStar());
            if (this.data == null) {
                ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setStudentTaskId(task.getTaskId());
            }
        } else if (this.data == null) {
            ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setStudentTaskId(null);
        }
        if (this.data != null) {
            DailyTaskEditRequest edit = ((OperateTaskRewardViewModel) getMViewModel()).getEdit();
            String taskName = task.getTaskName();
            Intrinsics.checkNotNull(taskName);
            edit.setName(taskName);
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setRewardStar(task.getRewardStar());
            return;
        }
        DailyTaskCreateRequest request = ((OperateTaskRewardViewModel) getMViewModel()).getRequest();
        String taskLabelName = task.getTaskLabelName();
        if (taskLabelName == null) {
            taskLabelName = "";
        }
        request.setLabel(taskLabelName);
        ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setLabelId(task.getTaskLabelId());
        ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setName(task.getTaskName());
        ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setRewardStar(task.getRewardStar());
        check();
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
                OperateTaskRewardActivity.this.checkTask = task;
                OperateTaskRewardActivity.this.setTask(task);
            }

            @Override
            public void onDismiss() {
                if (KeyBoardUtil.INSTANCE.isKeyboardShown(OperateTaskRewardActivity.this.getContext(), OperateTaskRewardActivity.this.getWindow().getDecorView())) {
                    SoftInputUtil.INSTANCE.hideSoftInput(OperateTaskRewardActivity.this.getContext());
                }
            }

            @Override
            public void onModifyTask() {
                OperateTaskRewardActivity.this.isModifyCommonTask = true;
            }
        });
    }

    private final void showDate() {
        ChooseDateDialog.Result result = this.curChoiceDate;
        Intrinsics.checkNotNull(result);
        List<LocalDate> dateList = result.getDateList();
        if (!isEditMode()) {
            ViewExtendKt.show((ConstraintLayout) _$_findCachedViewById(R.id.ll_repeat), dateList.size() > 1);
            ViewExtendKt.show(_$_findCachedViewById(R.id.repeatLine), dateList.size() > 1);
        }
        ArrayList arrayList = new ArrayList();
        String strStringPlus = "";
        for (LocalDate localDate : dateList) {
            arrayList.add(Long.valueOf(localDate.toDate().getTime()));
            strStringPlus = Intrinsics.stringPlus(strStringPlus, getDateString(localDate.toDate().getTime(), TextUtils.isEmpty(strStringPlus)));
        }
        ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start_date)).setText(strStringPlus);
        ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setActualDayList(arrayList);
        check();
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
        return R.layout.taskrewardstu_activity_operate;
    }

    @Override
    public void initView() {
        super.initView();
        this.data = (DailyTaskDto) getIntent().getSerializableExtra("PARAMS_BEAN");
        this.date = getIntent().getLongExtra("PARAMS_DATE", 0L);
        this.checkTask = (UserTaskBean) getIntent().getSerializableExtra("PARAMS_USER_TASK_BEAN");
        final DailyTaskDto dailyTaskDto = this.data;
        if (dailyTaskDto != null) {
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setStudentTaskId(dailyTaskDto.getId());
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setContinueTime(dailyTaskDto.getContinueTime());
            DailyTaskEditRequest edit = ((OperateTaskRewardViewModel) getMViewModel()).getEdit();
            String name = dailyTaskDto.getName();
            if (name == null) {
                name = "";
            }
            edit.setName(name);
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setRemark(dailyTaskDto.getRemark());
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setRewardStar(dailyTaskDto.getRewardStar());
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setStartDateTime(Long.valueOf(this.date));
            ((OperateTaskRewardViewModel) getMViewModel()).getEdit().setStartTaskTime(dailyTaskDto.getStartTaskTime());
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_title)).setText(getResources().getString(R.string.taskrewardstu_edit_daily_task));
            ((ClearEditText) _$_findCachedViewById(R.id.et_name)).setText(dailyTaskDto.getName());
            try {
                ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R.id.et_name);
                Editable text = ((ClearEditText) _$_findCachedViewById(R.id.et_name)).getText();
                clearEditText.setSelection(text == null ? 0 : text.length());
            } catch (Exception e) {
                e.printStackTrace();
            }
            ViewExtendKt.gone((ConstraintLayout) _$_findCachedViewById(R.id.ll_date));
            ViewExtendKt.gone(_$_findCachedViewById(R.id.dateLine));
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_continue_time)).setText(TimeUtils.INSTANCE.getContinueTime(dailyTaskDto.getContinueTime()));
            Long startTaskTime = dailyTaskDto.getStartTaskTime();
            if (startTaskTime == null) {
                ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start_time)).setText("设置任务开始时间，非必填");
                ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start_time)).setTextColor(getResources().getColor(R.color.taskrewardstu_000000_20));
            } else {
                ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start_time)).setText(TimeUtils.INSTANCE.getHourAndMinite(startTaskTime.longValue()));
                ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start_time)).setTextColor(getResources().getColor(R.color.taskrewardstu_000000_80));
            }
            if (dailyTaskDto.getRewardStar() > 3) {
                ((InputStatViewAddTask) _$_findCachedViewById(R.id.input_star)).setMaxStar(10);
            } else {
                ((InputStatViewAddTask) _$_findCachedViewById(R.id.input_star)).setMaxStar(3);
            }
            ((InputStatViewAddTask) _$_findCachedViewById(R.id.input_star)).setText(dailyTaskDto.getRewardStar());
            ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setName(dailyTaskDto.getName());
            ((ClearEditText) _$_findCachedViewById(R.id.et_name)).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            ((FontAdjustTextView) _$_findCachedViewById(R.id.save)).setEnabled(true);
        } else {
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start_time)).setText("设置任务开始时间，非必填");
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start_time)).setTextColor(getResources().getColor(R.color.taskrewardstu_000000_20));
            ((OperateTaskRewardViewModel) getMViewModel()).getRequest().setStartDateTime(Long.valueOf(this.date));
            UserTaskBean userTaskBean = this.checkTask;
            if (userTaskBean != null) {
                setTask(userTaskBean);
            }
        }
        ViewExtendKt.gone((ConstraintLayout) _$_findCachedViewById(R.id.ll_repeat));
        ViewExtendKt.gone(_$_findCachedViewById(R.id.repeatLine));
        if (this.curChoiceDate == null) {
            this.curChoiceDate = ChooseDateDialog.Result.Companion.createDef$default(ChooseDateDialog.Result.INSTANCE, new LocalDate(this.date), null, 2, null);
            showDate();
        }
        if (!isEditMode()) {
            ViewExtendKt.gone(_$_findCachedViewById(R.id.vSpace));
            ViewExtendKt.gone((FontAdjustTextView) _$_findCachedViewById(R.id.delete));
            ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R.id.et_name);
            clearEditText2.requestFocus();
            clearEditText2.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    OperateTaskRewardActivity.m113initView$lambda2$lambda1(this.f$0);
                }
            }, 200L);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.back);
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
                    OperateTaskRewardActivity.this.onBackPressed();
                }
            });
        }
        ViewExtendKt.shakeClickNoMsg((ImageView) _$_findCachedViewById(R.id.ivRepeatHelp), new Function1<View, Unit>() {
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
                TaskRepeatDialog taskRepeatDialogNewInstance = TaskRepeatDialog.INSTANCE.newInstance();
                FragmentManager supportFragmentManager = OperateTaskRewardActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                taskRepeatDialogNewInstance.show(supportFragmentManager);
            }
        });
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) _$_findCachedViewById(R.id.delete), new Function1<View, Unit>() {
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
                Long lValueOf = Long.valueOf(OperateTaskRewardActivity.this.date);
                DailyTaskDto dailyTaskDto2 = dailyTaskDto;
                if (DateExtendKt.hasAfterDay(lValueOf, dailyTaskDto2 == null ? null : dailyTaskDto2.getActualDayList())) {
                    ChooseRangDialog.Companion companion = ChooseRangDialog.INSTANCE;
                    final OperateTaskRewardActivity operateTaskRewardActivity = OperateTaskRewardActivity.this;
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
                            ((OperateTaskRewardViewModel) operateTaskRewardActivity.getMViewModel()).deleteRewardBatch(chooseRangeType);
                        }
                    });
                    FragmentManager supportFragmentManager = OperateTaskRewardActivity.this.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                    chooseRangDialogNewInstance.show(supportFragmentManager);
                    return;
                }
                OperateTaskRewardActivity operateTaskRewardActivity2 = OperateTaskRewardActivity.this;
                DailyTaskDto dailyTaskDto3 = dailyTaskDto;
                String str = "";
                if (dailyTaskDto3 != null && (name2 = dailyTaskDto3.getName()) != null) {
                    str = name2;
                }
                final OperateTaskRewardActivity operateTaskRewardActivity3 = OperateTaskRewardActivity.this;
                Dialogs.showDeletePrompt(operateTaskRewardActivity2, str, new Dialogs.DialogCallback() {
                    @Override
                    public void onConfirm(Object any) {
                        ((OperateTaskRewardViewModel) operateTaskRewardActivity3.getMViewModel()).deleteRewardBatch(ChooseRangeType.Single);
                    }
                });
            }
        });
        ClearEditText clearEditText3 = (ClearEditText) _$_findCachedViewById(R.id.et_name);
        Intrinsics.checkNotNullExpressionValue(clearEditText3, "et_name");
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
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R.id.ll_name);
        if (constraintLayout != null) {
            ViewExtendKt.shakeClickNoMsg(constraintLayout, new Function1<View, Unit>() {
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
                    ClearEditText clearEditText4 = (ClearEditText) OperateTaskRewardActivity.this._$_findCachedViewById(R.id.et_name);
                    if (clearEditText4 != null) {
                        KeyBoardUtils.INSTANCE.close(clearEditText4);
                    }
                    if (!OperateTaskRewardActivity.this.isModifyCommonTask) {
                        List<UserTaskCategoryBean> value = ((OperateTaskRewardViewModel) OperateTaskRewardActivity.this.getMViewModel()).getAllTasks().getValue();
                        if (!(value == null || value.isEmpty())) {
                            OperateTaskRewardActivity.this.showChooseTaskDialog();
                            return;
                        }
                    }
                    ((OperateTaskRewardViewModel) OperateTaskRewardActivity.this.getMViewModel()).getAllTask();
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTaskManager);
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
                    RouterManager routerManager = RouterManager.INSTANCE;
                    OperateTaskRewardActivity operateTaskRewardActivity = OperateTaskRewardActivity.this;
                    routerManager.openUserTaskActivity(operateTaskRewardActivity, Integer.valueOf(operateTaskRewardActivity.TO_USERTASK));
                }
            });
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) _$_findCachedViewById(R.id.ll_time);
        if (constraintLayout2 != null) {
            ViewExtendKt.shakeClickNoMsg(constraintLayout2, new Function1<View, Unit>() {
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
                    Long startTaskTime2 = dailyTaskDto == null ? ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().getStartTaskTime() : ((OperateTaskRewardViewModel) this.getMViewModel()).getEdit().getStartTaskTime();
                    final OperateTaskRewardActivity operateTaskRewardActivity = this;
                    final DailyTaskDto dailyTaskDto2 = dailyTaskDto;
                    DialogUtils.showStartTimeDialog(operateTaskRewardActivity, startTaskTime2, new OnStartTimeCallBackListener() {
                        @Override
                        public void onStartTimeCallBack(long timeStampFromZero) {
                            ((FontAdjustTextView) operateTaskRewardActivity._$_findCachedViewById(R.id.tv_start_time)).setText(TimeUtils.INSTANCE.getHourAndMinite(timeStampFromZero));
                            ((FontAdjustTextView) operateTaskRewardActivity._$_findCachedViewById(R.id.tv_start_time)).setTextColor(operateTaskRewardActivity.getResources().getColor(R.color.taskrewardstu_000000_80));
                            if (dailyTaskDto2 == null) {
                                ((OperateTaskRewardViewModel) operateTaskRewardActivity.getMViewModel()).getRequest().setStartTaskTime(Long.valueOf(timeStampFromZero));
                                operateTaskRewardActivity.check();
                            } else {
                                ((OperateTaskRewardViewModel) operateTaskRewardActivity.getMViewModel()).getEdit().setStartTaskTime(Long.valueOf(timeStampFromZero));
                            }
                            ((FontAdjustTextView) operateTaskRewardActivity._$_findCachedViewById(R.id.tv_start_time)).requestFocus();
                        }
                    });
                }
            });
        }
        ConstraintLayout constraintLayout3 = (ConstraintLayout) _$_findCachedViewById(R.id.ll_continue);
        if (constraintLayout3 != null) {
            ViewExtendKt.shakeClickNoMsg(constraintLayout3, new Function1<View, Unit>() {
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
                    long continueTime = dailyTaskDto == null ? ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().getContinueTime() : ((OperateTaskRewardViewModel) this.getMViewModel()).getEdit().getContinueTime();
                    OperateTaskRewardActivity operateTaskRewardActivity = this;
                    Long lValueOf = Long.valueOf(continueTime);
                    final OperateTaskRewardActivity operateTaskRewardActivity2 = this;
                    final DailyTaskDto dailyTaskDto2 = dailyTaskDto;
                    DialogUtils.showTimeLongDialog(operateTaskRewardActivity, lValueOf, new OnTimeLongCallBackListener() {
                        @Override
                        public void onTimeLongConfirm(long timeLong) {
                            ((FontAdjustTextView) operateTaskRewardActivity2._$_findCachedViewById(R.id.tv_continue_time)).setText(TimeUtils.INSTANCE.getContinueTime(timeLong));
                            if (dailyTaskDto2 != null) {
                                ((OperateTaskRewardViewModel) operateTaskRewardActivity2.getMViewModel()).getEdit().setContinueTime(timeLong);
                            } else {
                                ((OperateTaskRewardViewModel) operateTaskRewardActivity2.getMViewModel()).getRequest().setContinueTime(timeLong);
                                operateTaskRewardActivity2.check();
                            }
                        }
                    });
                }
            });
        }
        ConstraintLayout constraintLayout4 = (ConstraintLayout) _$_findCachedViewById(R.id.ll_date);
        if (constraintLayout4 != null) {
            ViewExtendKt.shakeClickNoMsg(constraintLayout4, new Function1<View, Unit>() {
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
                    if (dailyTaskDto != null) {
                        this.showToast("编辑任务不能修改日期");
                        return;
                    }
                    Context context = this.getContext();
                    ChooseDateDialog.Result result = this.curChoiceDate;
                    final OperateTaskRewardActivity operateTaskRewardActivity = this;
                    DialogUtils.showChooseDateDialog(context, result, new Function1<ChooseDateDialog.Result, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(ChooseDateDialog.Result result2) {
                            invoke2(result2);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(ChooseDateDialog.Result result2) {
                            Intrinsics.checkNotNullParameter(result2, "it");
                            operateTaskRewardActivity.curChoiceDate = result2;
                            operateTaskRewardActivity.showDate();
                        }
                    });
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
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    if (dailyTaskDto != null) {
                        if (0 == ((OperateTaskRewardViewModel) this.getMViewModel()).getEdit().getContinueTime()) {
                            this.showToast("持续时间不能为0");
                            return;
                        }
                        ((OperateTaskRewardViewModel) this.getMViewModel()).getEdit().setRewardStar(((InputStatViewAddTask) this._$_findCachedViewById(R.id.input_star)).getCurrent());
                        ((OperateTaskRewardViewModel) this.getMViewModel()).getEdit().setName(StringsKt.trim((CharSequence) String.valueOf(((ClearEditText) this._$_findCachedViewById(R.id.et_name)).getText())).toString());
                        OperateTaskRewardViewModel operateTaskRewardViewModel = (OperateTaskRewardViewModel) this.getMViewModel();
                        RepeatCheckReq repeatCheckReq = new RepeatCheckReq(Integer.valueOf(dailyTaskDto.getQualityType()), ((OperateTaskRewardViewModel) this.getMViewModel()).getEdit().getStartDateTime(), null, dailyTaskDto.getId(), ((OperateTaskRewardViewModel) this.getMViewModel()).getEdit().getName(), Integer.valueOf(dailyTaskDto.getType()), 2, 4, null);
                        final OperateTaskRewardActivity operateTaskRewardActivity = this;
                        final DailyTaskDto dailyTaskDto2 = dailyTaskDto;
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
                                operateTaskRewardActivity.requestEditRewardBatch(dailyTaskDto2);
                            }
                        };
                        final OperateTaskRewardActivity operateTaskRewardActivity2 = this;
                        final DailyTaskDto dailyTaskDto3 = dailyTaskDto;
                        operateTaskRewardViewModel.repeatCheck(repeatCheckReq, function0, new Function1<String, Unit>() {
                            {
                                super(1);
                            }

                            @Override
                            public Unit invoke(String str) {
                                invoke2(str);
                                return Unit.INSTANCE;
                            }

                            public final void invoke2(String str) {
                                Context context = operateTaskRewardActivity2.getContext();
                                if (str == null) {
                                    str = "编辑任务已存在相同名称，是否继续？";
                                }
                                final OperateTaskRewardActivity operateTaskRewardActivity3 = operateTaskRewardActivity2;
                                final DailyTaskDto dailyTaskDto4 = dailyTaskDto3;
                                Dialogs.showCreateRepeatPrompt(context, "继续编辑", str, new Dialogs.DialogCallback() {
                                    @Override
                                    public void onConfirm(Object any) {
                                        operateTaskRewardActivity3.requestEditRewardBatch(dailyTaskDto4);
                                    }
                                });
                            }
                        });
                        return;
                    }
                    if (0 == ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().getContinueTime()) {
                        this.showToast("持续时间不能为0");
                        return;
                    }
                    List<Long> actualDayList = ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().getActualDayList();
                    boolean z = (actualDayList == null ? 0 : actualDayList.size()) > 1;
                    ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().setRewardStar(((InputStatViewAddTask) this._$_findCachedViewById(R.id.input_star)).getCurrent());
                    ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().setName(StringsKt.trim((CharSequence) String.valueOf(((ClearEditText) this._$_findCachedViewById(R.id.et_name)).getText())).toString());
                    if (((ConstraintLayout) this._$_findCachedViewById(R.id.ll_repeat)).getVisibility() == 0) {
                        ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().setRepeatSwitch(((SwitchButton) this._$_findCachedViewById(R.id.sbRepeat)).isChecked());
                    }
                    if (z) {
                        ((OperateTaskRewardViewModel) this.getMViewModel()).createReward();
                        return;
                    }
                    OperateTaskRewardViewModel operateTaskRewardViewModel2 = (OperateTaskRewardViewModel) this.getMViewModel();
                    RepeatCheckReq repeatCheckReq2 = new RepeatCheckReq(null, ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().getStartDateTime(), null, null, ((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().getName(), Integer.valueOf(((OperateTaskRewardViewModel) this.getMViewModel()).getRequest().getType()), 1, 13, null);
                    final OperateTaskRewardActivity operateTaskRewardActivity3 = this;
                    Function0<Unit> function02 = new Function0<Unit>() {
                        {
                            super(0);
                        }

                        @Override
                        public Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        public final void invoke2() {
                            ((OperateTaskRewardViewModel) operateTaskRewardActivity3.getMViewModel()).createReward();
                        }
                    };
                    final OperateTaskRewardActivity operateTaskRewardActivity4 = this;
                    operateTaskRewardViewModel2.repeatCheck(repeatCheckReq2, function02, new Function1<String, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(String str) {
                            Context context = operateTaskRewardActivity4.getContext();
                            if (str == null) {
                                str = "任务已存在相同名称，是否继续？";
                            }
                            final OperateTaskRewardActivity operateTaskRewardActivity5 = operateTaskRewardActivity4;
                            Dialogs.showCreateRepeatPrompt(context, "继续创建", str, new Dialogs.DialogCallback() {
                                @Override
                                public void onConfirm(Object any) {
                                    ((OperateTaskRewardViewModel) operateTaskRewardActivity5.getMViewModel()).createReward();
                                }
                            });
                        }
                    });
                }
            });
        }
        ((OperateTaskRewardViewModel) getMViewModel()).getAllTasks().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                OperateTaskRewardActivity.m114initView$lambda4(this.f$0, (List) obj);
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
    public void registerLiveData() {
        super.registerLiveData();
        OperateTaskRewardActivity operateTaskRewardActivity = this;
        ((OperateTaskRewardViewModel) getMViewModel()).getCreateState().observe(operateTaskRewardActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                OperateTaskRewardActivity.m120registerLiveData$lambda6(this.f$0, (String) obj);
            }
        });
        ((OperateTaskRewardViewModel) getMViewModel()).getEditState().observe(operateTaskRewardActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                OperateTaskRewardActivity.m121registerLiveData$lambda7(this.f$0, (String) obj);
            }
        });
        ((OperateTaskRewardViewModel) getMViewModel()).getFinishState().observe(operateTaskRewardActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                OperateTaskRewardActivity.m122registerLiveData$lambda8(this.f$0, (String) obj);
            }
        });
        ((OperateTaskRewardViewModel) getMViewModel()).getErrorState().observe(operateTaskRewardActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                OperateTaskRewardActivity.m123registerLiveData$lambda9(this.f$0, (String) obj);
            }
        });
    }

    @Override
    public int statusBarColor() {
        return Color.parseColor("#ffffff");
    }
}
