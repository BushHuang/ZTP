package com.xh.module.taskrewardstu.modules.quality.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.event.RefreshDailyTaskListEvent;
import com.xh.module.taskrewardstu.ext.TimeExtKt;
import com.xh.module.taskrewardstu.http.request.DailyTaskEditRequest;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.bean.QualityCatalogBean;
import com.xh.module.taskrewardstu.modules.quality.dialog.QualityTaskSelectRangeDialog;
import com.xh.module.taskrewardstu.modules.quality.dialog.TaskAddChoiceDateAndTimeDialog;
import com.xh.module.taskrewardstu.modules.quality.event.QualitySelectRangeResultEvent;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import com.xh.module.taskrewardstu.pop.ChoiceStarPopupWindow;
import com.xh.module.taskrewardstu.utils.TextViewSpanUtil;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.xhcore.common.util.XHScreenUtil;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.ranges.RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0002J\b\u0010+\u001a\u00020\u0007H\u0016J\b\u0010,\u001a\u00020\u0007H\u0002J\b\u0010-\u001a\u00020%H\u0017J\b\u0010.\u001a\u00020'H\u0002J\u0010\u0010/\u001a\u00020%2\u0006\u00100\u001a\u000201H\u0007J\u001c\u00102\u001a\u00020%2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020%04H\u0002J\b\u00105\u001a\u00020%H\u0002J\"\u00106\u001a\u00020%2\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u00108\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u00109\u001a\u00020%2\b\u0010:\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020\u0007H\u0002J\b\u0010=\u001a\u00020%H\u0002J,\u0010>\u001a\u00020%2\b\u0010?\u001a\u0004\u0018\u00010\u000f2\b\u00108\u001a\u0004\u0018\u00010\f2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u000eH\u0002J\u0010\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u00020\u0005H\u0002J\b\u0010G\u001a\u00020%H\u0002J\u0010\u0010H\u001a\u00020%2\u0006\u0010I\u001a\u00020\u0007H\u0002J\b\u0010J\u001a\u00020'H\u0016J\u001c\u0010K\u001a\u00020%2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020%04H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b\u001e\u0010\u001fR\u0012\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/ui/QualityTaskEditIAct;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "curChoiceDate", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "curChoiceRewardStar", "", "currChoiceCatalog", "", "Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityCatalogBean;", "currChoiceRange", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "currSelectCatalog", "", "", "edit", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "getEdit", "()Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "edit$delegate", "Lkotlin/Lazy;", "mLocalId", "getMLocalId", "()Ljava/lang/String;", "mLocalId$delegate", "mQualityTaskBean", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "mTaskTypeEnum", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "getMTaskTypeEnum", "()Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "mTaskTypeEnum$delegate", "startDate", "", "studyTargetCount", "check", "", "checkEditOtherContent", "", "clickDelete", "clickRangeContent", "clickSave", "getLayoutResId", "getStudyTargetCount", "initView", "isSingleChangeDate", "onQualitySelectRangeResultEvent", "event", "Lcom/xh/module/taskrewardstu/modules/quality/event/QualitySelectRangeResultEvent;", "save", "saveAction", "Lkotlin/Function1;", "saveCurrChoiceRangeToLocal", "setChoiceRangeContent", "list", "range", "setChooseDateText", "text", "setChooseStarText", "rewardStar", "setListener", "setQualitySelectRangeResult", "bookId", "catalogs", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "showChooseStarDialog", "anchorView", "Landroid/view/View;", "showDate", "choiceDateResult", "showTaskTimeEditDialog", "updateStudyTargetCount", "count", "useEventBus", "withQualityTaskBean", "block", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskEditIAct extends BaseActivity<BaseViewModel> {
    private TaskAddChoiceDateAndTimeDialog.Result curChoiceDate;
    private int curChoiceRewardStar;
    private List<QualityCatalogBean> currChoiceCatalog;
    private QualityTaskRangeHelper.SelectRange currChoiceRange;
    private List<String> currSelectCatalog;
    public DailyTaskDto mQualityTaskBean;
    public long startDate;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private int studyTargetCount = 1;

    private final Lazy mLocalId = LazyKt.lazy(new Function0<String>() {
        @Override
        public final String invoke() {
            return UuidUtil.createLocalId();
        }
    });

    private final Lazy mTaskTypeEnum = LazyKt.lazy(new Function0<QualityTaskTypeEnum>() {
        {
            super(0);
        }

        @Override
        public final QualityTaskTypeEnum invoke() {
            DailyTaskDto dailyTaskDto = this.this$0.mQualityTaskBean;
            Integer numValueOf = dailyTaskDto == null ? null : Integer.valueOf(dailyTaskDto.getQualityType());
            return QualityTaskTypeEnum.INSTANCE.valuesOf(numValueOf == null ? QualityTaskTypeEnum.TASK_GU_WEN_TONG.getValue() : numValueOf.intValue());
        }
    });

    private final Lazy edit = LazyKt.lazy(new Function0<DailyTaskEditRequest>() {
        {
            super(0);
        }

        @Override
        public final DailyTaskEditRequest invoke() {
            List<Long> actualDayList;
            String name;
            DailyTaskDto dailyTaskDto = this.this$0.mQualityTaskBean;
            long continueTime = dailyTaskDto == null ? 0L : dailyTaskDto.getContinueTime();
            String mLocalId = this.this$0.getMLocalId();
            DailyTaskDto dailyTaskDto2 = this.this$0.mQualityTaskBean;
            String str = "";
            if (dailyTaskDto2 != null && (name = dailyTaskDto2.getName()) != null) {
                str = name;
            }
            DailyTaskDto dailyTaskDto3 = this.this$0.mQualityTaskBean;
            String remark = dailyTaskDto3 == null ? null : dailyTaskDto3.getRemark();
            DailyTaskDto dailyTaskDto4 = this.this$0.mQualityTaskBean;
            int rewardStar = dailyTaskDto4 == null ? 0 : dailyTaskDto4.getRewardStar();
            Long lValueOf = Long.valueOf(this.this$0.startDate);
            DailyTaskDto dailyTaskDto5 = this.this$0.mQualityTaskBean;
            Long startTaskTime = dailyTaskDto5 == null ? null : dailyTaskDto5.getStartTaskTime();
            DailyTaskDto dailyTaskDto6 = this.this$0.mQualityTaskBean;
            String id = dailyTaskDto6 == null ? null : dailyTaskDto6.getId();
            DailyTaskDto dailyTaskDto7 = this.this$0.mQualityTaskBean;
            List mutableList = (dailyTaskDto7 == null || (actualDayList = dailyTaskDto7.getActualDayList()) == null) ? null : CollectionsKt.toMutableList((Collection) actualDayList);
            Integer numValueOf = Integer.valueOf(this.this$0.getMTaskTypeEnum().getValue());
            DailyTaskDto dailyTaskDto8 = this.this$0.mQualityTaskBean;
            return new DailyTaskEditRequest(continueTime, mLocalId, str, remark, rewardStar, lValueOf, startTaskTime, id, null, 0, null, mutableList, numValueOf, null, null, dailyTaskDto8 == null ? null : dailyTaskDto8.getGradeId(), null, null, null, null, 1009408, null);
        }
    });

    private final void check() {
        TaskAddChoiceDateAndTimeDialog.Result result = this.curChoiceDate;
        boolean z = result == null || result.getDateList().isEmpty();
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvSave);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setEnabled(!z);
    }

    private final boolean checkEditOtherContent() {
        TaskAddChoiceDateAndTimeDialog.TimeResult startTime;
        TaskAddChoiceDateAndTimeDialog.TimeResult endTime;
        DailyTaskDto dailyTaskDto = this.mQualityTaskBean;
        Integer numValueOf = dailyTaskDto == null ? null : Integer.valueOf(dailyTaskDto.getStudyTarget());
        int i = this.studyTargetCount;
        if (numValueOf == null || numValueOf.intValue() != i) {
            return true;
        }
        DailyTaskDto dailyTaskDto2 = this.mQualityTaskBean;
        Integer numValueOf2 = dailyTaskDto2 == null ? null : Integer.valueOf(dailyTaskDto2.getRewardStar());
        int i2 = this.curChoiceRewardStar;
        if (numValueOf2 == null || numValueOf2.intValue() != i2) {
            return true;
        }
        DailyTaskDto dailyTaskDto3 = this.mQualityTaskBean;
        Long startTaskTime = dailyTaskDto3 == null ? null : dailyTaskDto3.getStartTaskTime();
        TaskAddChoiceDateAndTimeDialog.Result result = this.curChoiceDate;
        if (!Intrinsics.areEqual(startTaskTime, (result == null || (startTime = result.getStartTime()) == null) ? null : Long.valueOf(startTime.toTime()))) {
            return true;
        }
        DailyTaskDto dailyTaskDto4 = this.mQualityTaskBean;
        Long endTaskTime = dailyTaskDto4 == null ? null : dailyTaskDto4.getEndTaskTime();
        TaskAddChoiceDateAndTimeDialog.Result result2 = this.curChoiceDate;
        if (!Intrinsics.areEqual(endTaskTime, (result2 == null || (endTime = result2.getEndTime()) == null) ? null : Long.valueOf(endTime.toTime()))) {
            return true;
        }
        DailyTaskDto dailyTaskDto5 = this.mQualityTaskBean;
        ArrayList catalogList = dailyTaskDto5 == null ? null : dailyTaskDto5.getCatalogList();
        if (catalogList == null) {
            catalogList = new ArrayList();
        }
        ArrayList arrayList = this.currChoiceCatalog;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!Intrinsics.areEqual(arrayList, catalogList)) {
            return true;
        }
        DailyTaskDto dailyTaskDto6 = this.mQualityTaskBean;
        String catalogJson = dailyTaskDto6 == null ? null : dailyTaskDto6.getCatalogJson();
        QualityTaskRangeHelper.SelectRange selectRange = this.currChoiceRange;
        return !Intrinsics.areEqual(catalogJson, selectRange != null ? selectRange.toSaveRange() : null);
    }

    private final void clickDelete() {
        withQualityTaskBean(new Function1<DailyTaskDto, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(DailyTaskDto dailyTaskDto) {
                invoke2(dailyTaskDto);
                return Unit.INSTANCE;
            }

            public final void invoke2(DailyTaskDto dailyTaskDto) {
                Intrinsics.checkNotNullParameter(dailyTaskDto, "it");
                QualityTaskHelper qualityTaskHelper = QualityTaskHelper.INSTANCE;
                QualityTaskEditIAct qualityTaskEditIAct = QualityTaskEditIAct.this;
                FragmentManager supportFragmentManager = qualityTaskEditIAct.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                BaseViewModel baseViewModel = (BaseViewModel) QualityTaskEditIAct.this.getMViewModel();
                long j = QualityTaskEditIAct.this.startDate;
                final QualityTaskEditIAct qualityTaskEditIAct2 = QualityTaskEditIAct.this;
                qualityTaskHelper.deleteTask(qualityTaskEditIAct, supportFragmentManager, baseViewModel, dailyTaskDto, j, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        ToastExtendKt.toast$default("删除成功", false, 1, (Object) null);
                        EventBusUtil.send(new RefreshDailyTaskListEvent(Long.valueOf(qualityTaskEditIAct2.startDate)));
                        qualityTaskEditIAct2.finish();
                    }
                });
            }
        });
    }

    private final void clickRangeContent() {
        if (getMTaskTypeEnum() != QualityTaskTypeEnum.TASK_GU_WEN_TONG) {
            int studyTargetCount = getStudyTargetCount();
            QualityTaskSelectRangeDialog.Companion companion = QualityTaskSelectRangeDialog.INSTANCE;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
            companion.showQualityTaskSelectRangeDialog(supportFragmentManager, getMTaskTypeEnum(), studyTargetCount, (64 & 8) != 0 ? null : this.currChoiceRange, (64 & 16) != 0 ? null : this.currSelectCatalog, (64 & 32) != 0 ? null : new Function1<QualitySelectRangeResultEvent, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(QualitySelectRangeResultEvent qualitySelectRangeResultEvent) {
                    invoke2(qualitySelectRangeResultEvent);
                    return Unit.INSTANCE;
                }

                public final void invoke2(QualitySelectRangeResultEvent qualitySelectRangeResultEvent) {
                    Intrinsics.checkNotNullParameter(qualitySelectRangeResultEvent, "it");
                    QualityTaskEditIAct.this.setQualitySelectRangeResult(qualitySelectRangeResultEvent.getBookId(), qualitySelectRangeResultEvent.getRange(), qualitySelectRangeResultEvent.getCatalogs());
                }
            }, (64 & 64) != 0 ? null : null);
        }
    }

    private final void clickSave() {
        final boolean zIsSingleChangeDate = isSingleChangeDate();
        save(new Function1<DailyTaskEditRequest, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(DailyTaskEditRequest dailyTaskEditRequest) {
                invoke2(dailyTaskEditRequest);
                return Unit.INSTANCE;
            }

            public final void invoke2(DailyTaskEditRequest dailyTaskEditRequest) {
                Intrinsics.checkNotNullParameter(dailyTaskEditRequest, "it");
                QualityTaskHelper qualityTaskHelper = QualityTaskHelper.INSTANCE;
                QualityTaskEditIAct qualityTaskEditIAct = QualityTaskEditIAct.this;
                QualityTaskEditIAct qualityTaskEditIAct2 = qualityTaskEditIAct;
                FragmentManager supportFragmentManager = qualityTaskEditIAct.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                BaseViewModel baseViewModel = (BaseViewModel) QualityTaskEditIAct.this.getMViewModel();
                boolean z = zIsSingleChangeDate;
                DailyTaskDto dailyTaskDto = QualityTaskEditIAct.this.mQualityTaskBean;
                ArrayList actualDayList = dailyTaskDto == null ? null : dailyTaskDto.getActualDayList();
                if (actualDayList == null) {
                    actualDayList = new ArrayList();
                }
                final QualityTaskEditIAct qualityTaskEditIAct3 = QualityTaskEditIAct.this;
                qualityTaskHelper.checkAndEditTask(qualityTaskEditIAct2, supportFragmentManager, baseViewModel, dailyTaskEditRequest, z, actualDayList, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        qualityTaskEditIAct3.saveCurrChoiceRangeToLocal();
                        qualityTaskEditIAct3.finish();
                    }
                });
            }
        });
    }

    private final DailyTaskEditRequest getEdit() {
        return (DailyTaskEditRequest) this.edit.getValue();
    }

    private final String getMLocalId() {
        return (String) this.mLocalId.getValue();
    }

    private final QualityTaskTypeEnum getMTaskTypeEnum() {
        return (QualityTaskTypeEnum) this.mTaskTypeEnum.getValue();
    }

    private final int getStudyTargetCount() {
        return this.studyTargetCount;
    }

    private final boolean isSingleChangeDate() {
        return !checkEditOtherContent();
    }

    private final void save(Function1<? super DailyTaskEditRequest, Unit> saveAction) {
        List<LocalDate> dateList;
        TaskAddChoiceDateAndTimeDialog.Result result = this.curChoiceDate;
        List<Long> localDates = (result == null || (dateList = result.getDateList()) == null) ? null : TimeExtKt.formatLocalDates(dateList);
        if (localDates == null || localDates.isEmpty()) {
            ToastExtendKt.toast$default("请选择日期", false, 1, (Object) null);
            return;
        }
        DailyTaskEditRequest edit = getEdit();
        if (getMTaskTypeEnum() != QualityTaskTypeEnum.TASK_GU_WEN_TONG) {
            List<QualityCatalogBean> list = this.currChoiceCatalog;
            List<QualityCatalogBean> list2 = list;
            if (!(list2 == null || list2.isEmpty()) && getMTaskTypeEnum() == QualityTaskTypeEnum.TASK_GU_SHI_TONG && list.size() != getStudyTargetCount()) {
                ToastExtendKt.toast$default("学习目标和所选范围不一致，请重新选择", false, 1, (Object) null);
                return;
            }
            List<QualityCatalogBean> list3 = this.currChoiceCatalog;
            edit.setCatalogList(list3 == null ? null : CollectionsKt.toList(list3));
            QualityTaskRangeHelper.SelectRange selectRange = this.currChoiceRange;
            edit.setCatalogJson(selectRange == null ? null : selectRange.toSaveRange());
            edit.setGradeId(null);
            edit.setGradeName(null);
        } else {
            edit.setCatalogList(null);
            edit.setCatalogJson(null);
            edit.setGradeId(null);
            edit.setGradeName(null);
        }
        edit.setActualDayList(CollectionsKt.toMutableList((Collection) localDates));
        int studyTargetCount = getStudyTargetCount();
        edit.setName(QualityTaskHelper.genQualityTaskName$default(QualityTaskHelper.INSTANCE, getMTaskTypeEnum(), studyTargetCount, null, 4, null));
        edit.setStudyTarget(Integer.valueOf(studyTargetCount));
        edit.setUnit(Integer.valueOf(getMTaskTypeEnum().getUnitEnum().getValue()));
        TaskAddChoiceDateAndTimeDialog.TimeResult startTime = result.getStartTime();
        Long lValueOf = startTime == null ? null : Long.valueOf(startTime.toTime());
        TaskAddChoiceDateAndTimeDialog.TimeResult endTime = result.getEndTime();
        Long lValueOf2 = endTime != null ? Long.valueOf(endTime.toTime()) : null;
        edit.setContinueTime((lValueOf2 == null ? 0L : lValueOf2.longValue()) - (lValueOf != null ? lValueOf.longValue() : 0L));
        edit.setStartTaskTime(lValueOf);
        edit.setEndTaskTime(lValueOf2);
        edit.setRewardStar(this.curChoiceRewardStar);
        saveAction.invoke(edit);
    }

    private final void saveCurrChoiceRangeToLocal() {
        QualityTaskRangeHelper.SelectRange selectRange = this.currChoiceRange;
        if (selectRange == null) {
            return;
        }
        QualityTaskRangeHelper.INSTANCE.saveLocalRange(getMTaskTypeEnum(), selectRange);
    }

    private final void setChoiceRangeContent(List<QualityCatalogBean> list, QualityTaskRangeHelper.SelectRange range) {
        this.currChoiceCatalog = list;
        this.currChoiceRange = range;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                QualityCatalogBean qualityCatalogBean = (QualityCatalogBean) obj;
                if (i != 0) {
                    sb.append("、");
                }
                sb.append("《");
                sb.append(qualityCatalogBean.getCatalogName());
                sb.append("》");
                String catalogId = qualityCatalogBean.getCatalogId();
                if (catalogId != null) {
                    arrayList.add(catalogId);
                }
                i = i2;
            }
        }
        this.currSelectCatalog = arrayList;
        int size = list == null ? 0 : list.size();
        String str = size > 2 ? (char) 31561 + size + getMTaskTypeEnum().getUnitEnum().getUnitName() : "";
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvRangeContent);
        if (fontAdjustTextView != null) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
            TextViewSpanUtil.toggleEllipsize(fontAdjustTextView.getContext(), fontAdjustTextView, 1, string, str, R.color.taskrewardstu_000000_40);
        }
        if (list != null && (!list.isEmpty())) {
            z = true;
        }
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) _$_findCachedViewById(R.id.tvSetScope);
        if (fontAdjustTextView2 == null) {
            return;
        }
        fontAdjustTextView2.setText(z ? "已选范围" : "不限范围");
    }

    private final void setChooseDateText(String text) {
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvTaskDate);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setText(text);
    }

    private final void setChooseStarText(int rewardStar) {
        this.curChoiceRewardStar = rewardStar;
        StringBuilder sb = new StringBuilder();
        sb.append(this.curChoiceRewardStar);
        sb.append((char) 26143);
        String string = sb.toString();
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvStarCount);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setText(string);
    }

    private final void setListener() {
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
                    QualityTaskEditIAct.this.onBackPressed();
                }
            });
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.ivMinusCount);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    QualityTaskEditIAct.m146setListener$lambda1(this.f$0, view);
                }
            });
        }
        ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.ivPlusCount);
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    QualityTaskEditIAct.m147setListener$lambda2(this.f$0, view);
                }
            });
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.llSetStar);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    QualityTaskEditIAct.m148setListener$lambda3(this.f$0, view);
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.llSetDate);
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
                    QualityTaskEditIAct.this.showTaskTimeEditDialog();
                }
            });
        }
        LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R.id.llSetScope);
        if (linearLayout3 != null) {
            ViewExtendKt.shakeClickNoMsg(linearLayout3, new Function1<View, Unit>() {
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
                    QualityTaskEditIAct.this.clickRangeContent();
                }
            });
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvDelete);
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
                    QualityTaskEditIAct.this.clickDelete();
                }
            });
        }
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) _$_findCachedViewById(R.id.tvSave);
        if (fontAdjustTextView2 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                QualityTaskEditIAct.this.clickSave();
            }
        });
    }

    private static final void m146setListener$lambda1(QualityTaskEditIAct qualityTaskEditIAct, View view) {
        Intrinsics.checkNotNullParameter(qualityTaskEditIAct, "this$0");
        int i = qualityTaskEditIAct.studyTargetCount;
        if (i > 1) {
            qualityTaskEditIAct.studyTargetCount = i - 1;
        }
        if (qualityTaskEditIAct.studyTargetCount < 1) {
            qualityTaskEditIAct.studyTargetCount = 1;
        }
        qualityTaskEditIAct.updateStudyTargetCount(qualityTaskEditIAct.studyTargetCount);
    }

    private static final void m147setListener$lambda2(QualityTaskEditIAct qualityTaskEditIAct, View view) {
        Intrinsics.checkNotNullParameter(qualityTaskEditIAct, "this$0");
        int i = qualityTaskEditIAct.studyTargetCount;
        if (i < 20) {
            qualityTaskEditIAct.studyTargetCount = i + 1;
        }
        if (qualityTaskEditIAct.studyTargetCount > 20) {
            qualityTaskEditIAct.studyTargetCount = 20;
        }
        qualityTaskEditIAct.updateStudyTargetCount(qualityTaskEditIAct.studyTargetCount);
    }

    private static final void m148setListener$lambda3(QualityTaskEditIAct qualityTaskEditIAct, View view) {
        Intrinsics.checkNotNullParameter(qualityTaskEditIAct, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        qualityTaskEditIAct.showChooseStarDialog(view);
    }

    private final void setQualitySelectRangeResult(String bookId, QualityTaskRangeHelper.SelectRange range, List<CatalogWarp> catalogs) {
        setChoiceRangeContent(QualityTaskHelper.INSTANCE.catalogWarpToCatalogBean(bookId, catalogs), range);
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
                QualityTaskEditIAct.this.getEdit().setRewardStar(i);
                QualityTaskEditIAct.this.setChooseStarText(i);
            }
        });
        choiceStarPopupWindowOf.setWidth(XHScreenUtil.getScreenWidth());
        choiceStarPopupWindowOf.createPopup();
        choiceStarPopupWindowOf.showAtAnchorView(anchorView, 2, 3, 0, CommonExtendKt.dp2px(Float.valueOf(15.0f)));
    }

    private final void showDate(TaskAddChoiceDateAndTimeDialog.Result choiceDateResult) {
        this.curChoiceDate = choiceDateResult;
        setChooseDateText(TimeUtils.INSTANCE.formatChoiceDateAndTimeText(choiceDateResult));
        check();
    }

    private final void showTaskTimeEditDialog() {
        TaskAddChoiceDateAndTimeDialog.Companion companion = TaskAddChoiceDateAndTimeDialog.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        TaskAddChoiceDateAndTimeDialog.Companion.show$default(companion, supportFragmentManager, this.curChoiceDate, new Function1<TaskAddChoiceDateAndTimeDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(TaskAddChoiceDateAndTimeDialog.Result result) {
                invoke2(result);
                return Unit.INSTANCE;
            }

            public final void invoke2(TaskAddChoiceDateAndTimeDialog.Result result) {
                Intrinsics.checkNotNullParameter(result, "it");
                QualityTaskEditIAct.this.showDate(result);
            }
        }, null, 8, null);
    }

    private final void updateStudyTargetCount(int count) {
        this.studyTargetCount = count;
        String strValueOf = String.valueOf(count);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tvQualityTaskCount);
        if (fontAdjustTextView != null) {
            fontAdjustTextView.setText(strValueOf);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivMinusCount);
        if (imageView != null) {
            imageView.setEnabled(count > 1);
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.ivPlusCount);
        if (imageView2 == null) {
            return;
        }
        imageView2.setEnabled(count < 20);
    }

    private final void withQualityTaskBean(Function1<? super DailyTaskDto, Unit> block) {
        DailyTaskDto dailyTaskDto = this.mQualityTaskBean;
        if (dailyTaskDto == null) {
            return;
        }
        block.invoke(dailyTaskDto);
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
        return R.layout.taskrewardstu_act_quality_task_edit_layout;
    }

    @Override
    public void initView() {
        setListener();
        DailyTaskDto dailyTaskDto = this.mQualityTaskBean;
        if (dailyTaskDto != null) {
            dailyTaskDto.setStartDateTime(this.startDate);
        }
        withQualityTaskBean(new Function1<DailyTaskDto, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(DailyTaskDto dailyTaskDto2) {
                invoke2(dailyTaskDto2);
                return Unit.INSTANCE;
            }

            public final void invoke2(DailyTaskDto dailyTaskDto2) {
                Intrinsics.checkNotNullParameter(dailyTaskDto2, "it");
                QualityTaskEditIAct.this.setChooseStarText(dailyTaskDto2.getRewardStar());
                FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) QualityTaskEditIAct.this._$_findCachedViewById(R.id.tvTitle);
                if (fontAdjustTextView != null) {
                    fontAdjustTextView.setText(Intrinsics.stringPlus("编辑", QualityTaskEditIAct.this.getMTaskTypeEnum().getTypeName()));
                }
                FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) QualityTaskEditIAct.this._$_findCachedViewById(R.id.tvQualityTaskUnit);
                if (fontAdjustTextView2 != null) {
                    fontAdjustTextView2.setText(QualityTaskEditIAct.this.getMTaskTypeEnum().getUnitEnum().getUnitName());
                }
                LinearLayout linearLayout = (LinearLayout) QualityTaskEditIAct.this._$_findCachedViewById(R.id.llSetScope);
                if (linearLayout != null) {
                    ViewExtendKt.show(linearLayout, QualityTaskEditIAct.this.getMTaskTypeEnum() != QualityTaskTypeEnum.TASK_GU_WEN_TONG);
                }
                List<Long> actualDayList = dailyTaskDto2.getActualDayList();
                List<LocalDate> toLocalDates = actualDayList == null ? null : TimeExtKt.formatToLocalDates(actualDayList);
                List<LocalDate> list = toLocalDates;
                if (list == null || list.isEmpty()) {
                    LocalDate localDate = new LocalDate(dailyTaskDto2.getStartDateTime());
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(localDate);
                    toLocalDates = arrayList;
                }
                QualityTaskEditIAct.this.showDate(TaskAddChoiceDateAndTimeDialog.Result.INSTANCE.create(toLocalDates, dailyTaskDto2.getStartTaskTime(), dailyTaskDto2.getEndTaskTime()));
                QualityTaskEditIAct.this.updateStudyTargetCount(RangesKt.coerceAtLeast(dailyTaskDto2.getStudyTarget(), 1));
                List<QualityCatalogBean> catalogList = dailyTaskDto2.getCatalogList();
                QualityTaskEditIAct.this.setChoiceRangeContent(catalogList != null ? CollectionsKt.toMutableList((Collection) catalogList) : null, QualityTaskRangeHelper.INSTANCE.reversalToRange(dailyTaskDto2.getCatalogJson()));
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onQualitySelectRangeResultEvent(QualitySelectRangeResultEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setQualitySelectRangeResult(event.getBookId(), event.getRange(), event.getCatalogs());
    }

    @Override
    public boolean useEventBus() {
        return true;
    }
}
