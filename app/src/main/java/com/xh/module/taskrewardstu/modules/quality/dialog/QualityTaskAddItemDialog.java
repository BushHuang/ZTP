package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.module.taskrewardstu.base.dialog.BaseDialogWithViewModel;
import com.xh.module.taskrewardstu.ext.TimeExtKt;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.bean.QualityCatalogBean;
import com.xh.module.taskrewardstu.modules.quality.dialog.TaskAddChoiceDateAndTimeDialog;
import com.xh.module.taskrewardstu.modules.quality.event.QualitySelectRangeResultEvent;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import com.xh.module.taskrewardstu.utils.TextViewSpanUtil;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.module.taskrewardstu.widget.SelectStarView;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 }2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001}B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\b\u0010N\u001a\u00020\u000bH\u0002J\b\u0010O\u001a\u00020\u000bH\u0002J\b\u0010P\u001a\u00020\u000bH\u0002J\b\u0010Q\u001a\u00020\u0010H\u0016J\b\u0010R\u001a\u00020\u0010H\u0002J\b\u0010S\u001a\u00020\u000bH\u0002J\u0010\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020VH\u0014J\b\u0010W\u001a\u00020\u000bH\u0016J\u0010\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020ZH\u0016J\b\u0010[\u001a\u00020\\H\u0002J\u0012\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010`H\u0016J\u0010\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020cH\u0016J\u0010\u0010d\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020fH\u0007J\u001c\u0010g\u001a\u00020\u000b2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020\u000b0iH\u0002J\b\u0010k\u001a\u00020\u000bH\u0002J\"\u0010l\u001a\u00020\u000b2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010o\u001a\u00020\u000b2\b\u0010p\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010q\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020\u0010H\u0002J,\u0010s\u001a\u00020\u000b2\b\u0010t\u001a\u0004\u0018\u00010\u00182\b\u0010n\u001a\u0004\u0018\u00010\u00152\u000e\u0010u\u001a\n\u0012\u0004\u0012\u00020v\u0018\u00010\u0017H\u0002J\b\u0010w\u001a\u00020\u000bH\u0002J\u0010\u0010x\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000eH\u0002J\b\u0010z\u001a\u00020\u000bH\u0002J\u0010\u0010{\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020\u0010H\u0003R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001cR\u001d\u0010%\u001a\u0004\u0018\u00010&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b'\u0010(R\u001b\u0010*\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b+\u0010,R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010/\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001e\u001a\u0004\b1\u00102R\u001d\u00104\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u001e\u001a\u0004\b6\u00107R\u001d\u00109\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u001e\u001a\u0004\b:\u00107R\u001d\u0010<\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001e\u001a\u0004\b=\u00107R\u001d\u0010?\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\u001e\u001a\u0004\b@\u00107R\u001d\u0010B\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\u001e\u001a\u0004\bC\u00107R\u001d\u0010E\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\u001e\u001a\u0004\bF\u00107R\u001d\u0010H\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\u001e\u001a\u0004\bI\u00107R\u001d\u0010K\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\u001e\u001a\u0004\bL\u00107¨\u0006~"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskAddItemDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialogWithViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "manager", "Landroidx/fragment/app/FragmentManager;", "date", "Lorg/joda/time/LocalDate;", "mTaskTypeEnum", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "successAction", "Lkotlin/Function0;", "", "(Landroidx/fragment/app/FragmentManager;Lorg/joda/time/LocalDate;Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;Lkotlin/jvm/functions/Function0;)V", "curChoiceDate", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "curChoiceRewardStar", "", "currChoiceCatalog", "", "Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityCatalogBean;", "currChoiceRange", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "currSelectCatalog", "", "", "ivDate", "Landroid/widget/ImageView;", "getIvDate", "()Landroid/widget/ImageView;", "ivDate$delegate", "Lkotlin/Lazy;", "ivMinusCount", "getIvMinusCount", "ivMinusCount$delegate", "ivPlusCount", "getIvPlusCount", "ivPlusCount$delegate", "llSetScope", "Landroid/widget/LinearLayout;", "getLlSetScope", "()Landroid/widget/LinearLayout;", "llSetScope$delegate", "mLocalId", "getMLocalId", "()Ljava/lang/String;", "mLocalId$delegate", "studyTargetCount", "svSelectStar", "Lcom/xh/module/taskrewardstu/widget/SelectStarView;", "getSvSelectStar", "()Lcom/xh/module/taskrewardstu/widget/SelectStarView;", "svSelectStar$delegate", "tvQualityTaskCount", "Landroid/widget/TextView;", "getTvQualityTaskCount", "()Landroid/widget/TextView;", "tvQualityTaskCount$delegate", "tvQualityTaskName", "getTvQualityTaskName", "tvQualityTaskName$delegate", "tvQualityTaskUnit", "getTvQualityTaskUnit", "tvQualityTaskUnit$delegate", "tvRangeContent", "getTvRangeContent", "tvRangeContent$delegate", "tvSave", "getTvSave", "tvSave$delegate", "tvSetScope", "getTvSetScope", "tvSetScope$delegate", "tvStarCount", "getTvStarCount", "tvStarCount$delegate", "tvTaskDate", "getTvTaskDate", "tvTaskDate$delegate", "check", "clickRangeContent", "clickSave", "getLayoutId", "getStudyTargetCount", "hideSelectStarView", "initConfiguration", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "isShowSelectStar", "", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onQualitySelectRangeResultEvent", "event", "Lcom/xh/module/taskrewardstu/modules/quality/event/QualitySelectRangeResultEvent;", "save", "saveAction", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "saveCurrChoiceRangeToLocal", "setChoiceRangeContent", "list", "range", "setChooseDateText", "text", "setChooseStarText", "rewardStar", "setQualitySelectRangeResult", "bookId", "catalogs", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "showChooseStarDialog", "showDate", "choiceDateResult", "showTaskTimeEditDialog", "updateStudyTargetCount", "count", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskAddItemDialog extends BaseDialogWithViewModel<BaseViewModel> {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache;
    private TaskAddChoiceDateAndTimeDialog.Result curChoiceDate;
    private int curChoiceRewardStar;
    private List<QualityCatalogBean> currChoiceCatalog;
    private QualityTaskRangeHelper.SelectRange currChoiceRange;
    private List<String> currSelectCatalog;
    private final LocalDate date;

    private final Lazy ivDate;

    private final Lazy ivMinusCount;

    private final Lazy ivPlusCount;

    private final Lazy llSetScope;

    private final Lazy mLocalId;
    private final QualityTaskTypeEnum mTaskTypeEnum;
    private final FragmentManager manager;
    private int studyTargetCount;
    private final Function0<Unit> successAction;

    private final Lazy svSelectStar;

    private final Lazy tvQualityTaskCount;

    private final Lazy tvQualityTaskName;

    private final Lazy tvQualityTaskUnit;

    private final Lazy tvRangeContent;

    private final Lazy tvSave;

    private final Lazy tvSetScope;

    private final Lazy tvStarCount;

    private final Lazy tvTaskDate;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0007¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/QualityTaskAddItemDialog$Companion;", "", "()V", "showQualityTaskAddItemDialog", "", "fm", "Landroidx/fragment/app/FragmentManager;", "date", "Lorg/joda/time/LocalDate;", "type", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "dismiss", "Lkotlin/Function0;", "successAction", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void showQualityTaskAddItemDialog(FragmentManager fm, LocalDate date, QualityTaskTypeEnum type, Function0<Unit> dismiss, Function0<Unit> successAction) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(dismiss, "dismiss");
            Intrinsics.checkNotNullParameter(successAction, "successAction");
            QualityTaskAddItemDialog qualityTaskAddItemDialog = new QualityTaskAddItemDialog(fm, date, type, successAction);
            qualityTaskAddItemDialog.setDismissAction(dismiss);
            qualityTaskAddItemDialog.show(fm);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QualityTaskTypeEnum.values().length];
            iArr[QualityTaskTypeEnum.TASK_GU_WEN_TONG.ordinal()] = 1;
            iArr[QualityTaskTypeEnum.TASK_GU_SHI_TONG.ordinal()] = 2;
            iArr[QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public QualityTaskAddItemDialog(FragmentManager fragmentManager, LocalDate localDate, QualityTaskTypeEnum qualityTaskTypeEnum, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragmentManager, "manager");
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(qualityTaskTypeEnum, "mTaskTypeEnum");
        Intrinsics.checkNotNullParameter(function0, "successAction");
        this._$_findViewCache = new LinkedHashMap();
        this.manager = fragmentManager;
        this.date = localDate;
        this.mTaskTypeEnum = qualityTaskTypeEnum;
        this.successAction = function0;
        this.studyTargetCount = 1;
        this.curChoiceRewardStar = 1;
        this.mLocalId = LazyKt.lazy(new Function0<String>() {
            @Override
            public final String invoke() {
                return UuidUtil.createLocalId();
            }
        });
        this.svSelectStar = LazyKt.lazy(new Function0<SelectStarView>() {
            {
                super(0);
            }

            @Override
            public final SelectStarView invoke() {
                return (SelectStarView) this.this$0.findViewById(R.id.svSelectStar);
            }
        });
        this.ivMinusCount = LazyKt.lazy(new Function0<ImageView>() {
            {
                super(0);
            }

            @Override
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R.id.ivMinusCount);
            }
        });
        this.ivPlusCount = LazyKt.lazy(new Function0<ImageView>() {
            {
                super(0);
            }

            @Override
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R.id.ivPlusCount);
            }
        });
        this.tvQualityTaskName = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvQualityTaskName);
            }
        });
        this.tvQualityTaskCount = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvQualityTaskCount);
            }
        });
        this.tvQualityTaskUnit = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvQualityTaskUnit);
            }
        });
        this.tvRangeContent = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvRangeContent);
            }
        });
        this.tvStarCount = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvStarCount);
            }
        });
        this.ivDate = LazyKt.lazy(new Function0<ImageView>() {
            {
                super(0);
            }

            @Override
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R.id.ivDate);
            }
        });
        this.tvTaskDate = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvTaskDate);
            }
        });
        this.llSetScope = LazyKt.lazy(new Function0<LinearLayout>() {
            {
                super(0);
            }

            @Override
            public final LinearLayout invoke() {
                return (LinearLayout) this.this$0.findViewById(R.id.llSetScope);
            }
        });
        this.tvSetScope = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvSetScope);
            }
        });
        this.tvSave = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvSave);
            }
        });
    }

    private final void check() {
        TaskAddChoiceDateAndTimeDialog.Result result = this.curChoiceDate;
        boolean z = result == null || result.getDateList().isEmpty();
        TextView tvSave = getTvSave();
        if (tvSave == null) {
            return;
        }
        tvSave.setEnabled(!z);
    }

    private final void clickRangeContent() {
        if (this.mTaskTypeEnum != QualityTaskTypeEnum.TASK_GU_WEN_TONG) {
            hideCurrentDialog();
            QualityTaskSelectRangeDialog.INSTANCE.showQualityTaskSelectRangeDialog(this.manager, this.mTaskTypeEnum, getStudyTargetCount(), this.currChoiceRange, this.currSelectCatalog, new Function1<QualitySelectRangeResultEvent, Unit>() {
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
                    QualityTaskAddItemDialog.this.setQualitySelectRangeResult(qualitySelectRangeResultEvent.getBookId(), qualitySelectRangeResultEvent.getRange(), qualitySelectRangeResultEvent.getCatalogs());
                }
            }, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    QualityTaskAddItemDialog.this.showCurrentDialog();
                }
            });
        }
    }

    private final void clickSave() {
        save(new Function1<DailyTaskCreateRequest, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(DailyTaskCreateRequest dailyTaskCreateRequest) {
                invoke2(dailyTaskCreateRequest);
                return Unit.INSTANCE;
            }

            public final void invoke2(DailyTaskCreateRequest dailyTaskCreateRequest) {
                Intrinsics.checkNotNullParameter(dailyTaskCreateRequest, "it");
                Context context = QualityTaskAddItemDialog.this.getContext();
                if (context == null) {
                    return;
                }
                final QualityTaskAddItemDialog qualityTaskAddItemDialog = QualityTaskAddItemDialog.this;
                QualityTaskHelper.INSTANCE.createTask(context, qualityTaskAddItemDialog.getMViewModel(), dailyTaskCreateRequest, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        qualityTaskAddItemDialog.saveCurrChoiceRangeToLocal();
                        qualityTaskAddItemDialog.setDismissAction(null);
                        qualityTaskAddItemDialog.successAction.invoke();
                        qualityTaskAddItemDialog.dismissDialog();
                    }
                });
            }
        });
    }

    private final ImageView getIvDate() {
        return (ImageView) this.ivDate.getValue();
    }

    private final ImageView getIvMinusCount() {
        return (ImageView) this.ivMinusCount.getValue();
    }

    private final ImageView getIvPlusCount() {
        return (ImageView) this.ivPlusCount.getValue();
    }

    private final LinearLayout getLlSetScope() {
        return (LinearLayout) this.llSetScope.getValue();
    }

    private final String getMLocalId() {
        return (String) this.mLocalId.getValue();
    }

    private final int getStudyTargetCount() {
        return this.studyTargetCount;
    }

    private final SelectStarView getSvSelectStar() {
        return (SelectStarView) this.svSelectStar.getValue();
    }

    private final TextView getTvQualityTaskCount() {
        return (TextView) this.tvQualityTaskCount.getValue();
    }

    private final TextView getTvQualityTaskName() {
        return (TextView) this.tvQualityTaskName.getValue();
    }

    private final TextView getTvQualityTaskUnit() {
        return (TextView) this.tvQualityTaskUnit.getValue();
    }

    private final TextView getTvRangeContent() {
        return (TextView) this.tvRangeContent.getValue();
    }

    private final TextView getTvSave() {
        return (TextView) this.tvSave.getValue();
    }

    private final TextView getTvSetScope() {
        return (TextView) this.tvSetScope.getValue();
    }

    private final TextView getTvStarCount() {
        return (TextView) this.tvStarCount.getValue();
    }

    private final TextView getTvTaskDate() {
        return (TextView) this.tvTaskDate.getValue();
    }

    private final void hideSelectStarView() {
        SelectStarView svSelectStar = getSvSelectStar();
        if (svSelectStar == null) {
            return;
        }
        ViewExtendKt.invisible(svSelectStar);
    }

    private static final void m135initListener$lambda0(QualityTaskAddItemDialog qualityTaskAddItemDialog, View view) {
        Intrinsics.checkNotNullParameter(qualityTaskAddItemDialog, "this$0");
        if (qualityTaskAddItemDialog.isShowSelectStar()) {
            return;
        }
        qualityTaskAddItemDialog.dismissDialog();
    }

    private static final void m136initListener$lambda1(QualityTaskAddItemDialog qualityTaskAddItemDialog, View view) {
        Intrinsics.checkNotNullParameter(qualityTaskAddItemDialog, "this$0");
        qualityTaskAddItemDialog.hideSelectStarView();
        int i = qualityTaskAddItemDialog.studyTargetCount;
        if (i > 1) {
            qualityTaskAddItemDialog.studyTargetCount = i - 1;
        }
        if (qualityTaskAddItemDialog.studyTargetCount < 1) {
            qualityTaskAddItemDialog.studyTargetCount = 1;
        }
        qualityTaskAddItemDialog.updateStudyTargetCount(qualityTaskAddItemDialog.studyTargetCount);
    }

    private static final void m137initListener$lambda2(QualityTaskAddItemDialog qualityTaskAddItemDialog, View view) {
        Intrinsics.checkNotNullParameter(qualityTaskAddItemDialog, "this$0");
        qualityTaskAddItemDialog.hideSelectStarView();
        int i = qualityTaskAddItemDialog.studyTargetCount;
        if (i < 20) {
            qualityTaskAddItemDialog.studyTargetCount = i + 1;
        }
        if (qualityTaskAddItemDialog.studyTargetCount > 20) {
            qualityTaskAddItemDialog.studyTargetCount = 20;
        }
        qualityTaskAddItemDialog.updateStudyTargetCount(qualityTaskAddItemDialog.studyTargetCount);
    }

    private static final void m138initListener$lambda3(QualityTaskAddItemDialog qualityTaskAddItemDialog, View view) {
        Intrinsics.checkNotNullParameter(qualityTaskAddItemDialog, "this$0");
        qualityTaskAddItemDialog.showChooseStarDialog();
    }

    private final boolean isShowSelectStar() {
        SelectStarView svSelectStar = getSvSelectStar();
        return svSelectStar != null && svSelectStar.getVisibility() == 0;
    }

    private final void save(Function1<? super DailyTaskCreateRequest, Unit> saveAction) {
        List<LocalDate> dateList;
        TaskAddChoiceDateAndTimeDialog.Result result = this.curChoiceDate;
        List<Long> localDates = (result == null || (dateList = result.getDateList()) == null) ? null : TimeExtKt.formatLocalDates(dateList);
        if (localDates == null || localDates.isEmpty()) {
            ToastExtendKt.toast$default("请选择日期", false, 1, (Object) null);
            return;
        }
        DailyTaskCreateRequest dailyTaskCreateRequest = new DailyTaskCreateRequest(null, 0L, null, 0, getMLocalId(), null, null, 0, Long.valueOf(this.date.toDate().getTime()), null, 0L, null, 1, null, this.mTaskTypeEnum.getValue(), 0, 0, null, null, 1, null, null, null, null, 0, null, 66563823, null);
        if (this.mTaskTypeEnum != QualityTaskTypeEnum.TASK_GU_WEN_TONG) {
            List<QualityCatalogBean> list = this.currChoiceCatalog;
            List<QualityCatalogBean> list2 = list;
            if (!(list2 == null || list2.isEmpty()) && this.mTaskTypeEnum == QualityTaskTypeEnum.TASK_GU_SHI_TONG && list.size() != getStudyTargetCount()) {
                ToastExtendKt.toast$default("学习目标和所选范围不一致，请重新选择", false, 1, (Object) null);
                return;
            }
            List<QualityCatalogBean> list3 = this.currChoiceCatalog;
            dailyTaskCreateRequest.setCatalogList(list3 == null ? null : CollectionsKt.toList(list3));
            QualityTaskRangeHelper.SelectRange selectRange = this.currChoiceRange;
            dailyTaskCreateRequest.setCatalogJson(selectRange == null ? null : selectRange.toSaveRange());
            dailyTaskCreateRequest.setGradeId(null);
            dailyTaskCreateRequest.setGradeName(null);
        } else {
            dailyTaskCreateRequest.setCatalogList(null);
            dailyTaskCreateRequest.setCatalogJson(null);
            dailyTaskCreateRequest.setGradeId(null);
            dailyTaskCreateRequest.setGradeName(null);
        }
        dailyTaskCreateRequest.setActualDayList(CollectionsKt.toMutableList((Collection) localDates));
        int studyTargetCount = getStudyTargetCount();
        dailyTaskCreateRequest.setName(QualityTaskHelper.genQualityTaskName$default(QualityTaskHelper.INSTANCE, this.mTaskTypeEnum, studyTargetCount, null, 4, null));
        dailyTaskCreateRequest.setStudyTarget(studyTargetCount);
        dailyTaskCreateRequest.setUnit(Integer.valueOf(this.mTaskTypeEnum.getUnitEnum().getValue()));
        TaskAddChoiceDateAndTimeDialog.TimeResult startTime = result.getStartTime();
        Long lValueOf = startTime == null ? null : Long.valueOf(startTime.toTime());
        TaskAddChoiceDateAndTimeDialog.TimeResult endTime = result.getEndTime();
        Long lValueOf2 = endTime != null ? Long.valueOf(endTime.toTime()) : null;
        dailyTaskCreateRequest.setContinueTime((lValueOf2 == null ? 0L : lValueOf2.longValue()) - (lValueOf != null ? lValueOf.longValue() : 0L));
        dailyTaskCreateRequest.setStartTaskTime(lValueOf);
        dailyTaskCreateRequest.setEndTaskTime(lValueOf2);
        dailyTaskCreateRequest.setRewardStar(this.curChoiceRewardStar);
        saveAction.invoke(dailyTaskCreateRequest);
    }

    private final void saveCurrChoiceRangeToLocal() {
        QualityTaskRangeHelper.SelectRange selectRange = this.currChoiceRange;
        if (selectRange == null) {
            return;
        }
        QualityTaskRangeHelper.INSTANCE.saveLocalRange(this.mTaskTypeEnum, selectRange);
    }

    private final void setChoiceRangeContent(List<QualityCatalogBean> list, QualityTaskRangeHelper.SelectRange range) {
        String str;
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
        if (size > 2) {
            str = (char) 31561 + size + (this.mTaskTypeEnum == QualityTaskTypeEnum.TASK_GU_SHI_TONG ? this.mTaskTypeEnum.getUnitEnum().getUnitName() : "篇");
        } else {
            str = "";
        }
        String str2 = str;
        TextView tvRangeContent = getTvRangeContent();
        if (tvRangeContent != null) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
            TextViewSpanUtil.toggleEllipsize(tvRangeContent.getContext(), tvRangeContent, 1, string, str2, R.color.taskrewardstu_000000_40);
        }
        if (list != null && (!list.isEmpty())) {
            z = true;
        }
        TextView tvSetScope = getTvSetScope();
        if (tvSetScope == null) {
            return;
        }
        tvSetScope.setText(z ? "已选范围" : "不限范围");
    }

    private final void setChooseDateText(String text) {
        ImageView ivDate = getIvDate();
        if (ivDate != null) {
            String str = text;
            ivDate.setSelected(!(str == null || str.length() == 0));
        }
        TextView tvTaskDate = getTvTaskDate();
        if (tvTaskDate == null) {
            return;
        }
        tvTaskDate.setText(text);
    }

    private final void setChooseStarText(int rewardStar) {
        this.curChoiceRewardStar = rewardStar;
        StringBuilder sb = new StringBuilder();
        sb.append(this.curChoiceRewardStar);
        sb.append((char) 26143);
        String string = sb.toString();
        TextView tvStarCount = getTvStarCount();
        if (tvStarCount == null) {
            return;
        }
        tvStarCount.setText(string);
    }

    private final void setQualitySelectRangeResult(String bookId, QualityTaskRangeHelper.SelectRange range, List<CatalogWarp> catalogs) {
        setChoiceRangeContent(QualityTaskHelper.INSTANCE.catalogWarpToCatalogBean(bookId, catalogs), range);
    }

    private final void showChooseStarDialog() {
        SelectStarView svSelectStar = getSvSelectStar();
        if (svSelectStar == null) {
            return;
        }
        if (isShowSelectStar()) {
            hideSelectStarView();
        } else {
            ViewExtendKt.visible(svSelectStar);
        }
    }

    private final void showDate(TaskAddChoiceDateAndTimeDialog.Result choiceDateResult) {
        this.curChoiceDate = choiceDateResult;
        setChooseDateText(TimeUtils.INSTANCE.formatChoiceDateAndTimeText(choiceDateResult));
        check();
    }

    @JvmStatic
    public static final void showQualityTaskAddItemDialog(FragmentManager fragmentManager, LocalDate localDate, QualityTaskTypeEnum qualityTaskTypeEnum, Function0<Unit> function0, Function0<Unit> function02) {
        INSTANCE.showQualityTaskAddItemDialog(fragmentManager, localDate, qualityTaskTypeEnum, function0, function02);
    }

    private final void showTaskTimeEditDialog() {
        hideCurrentDialog();
        TaskAddChoiceDateAndTimeDialog.Companion companion = TaskAddChoiceDateAndTimeDialog.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        companion.show(childFragmentManager, this.curChoiceDate, new Function1<TaskAddChoiceDateAndTimeDialog.Result, Unit>() {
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
                QualityTaskAddItemDialog.this.showDate(result);
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                QualityTaskAddItemDialog.this.showCurrentDialog();
            }
        });
    }

    private final void updateStudyTargetCount(int count) {
        this.studyTargetCount = count;
        TextView tvQualityTaskCount = getTvQualityTaskCount();
        if (tvQualityTaskCount != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(' ');
            sb.append(count);
            sb.append(' ');
            tvQualityTaskCount.setText(sb.toString());
        }
        ImageView ivMinusCount = getIvMinusCount();
        if (ivMinusCount != null) {
            ivMinusCount.setEnabled(count > 1);
        }
        ImageView ivPlusCount = getIvPlusCount();
        if (ivPlusCount == null) {
            return;
        }
        ivPlusCount.setEnabled(count < 20);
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
        return R.layout.taskrewardstu_dialog_quality_task_add_item;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.fullWidth().setGravity(80).animFromBottom();
    }

    @Override
    public void initListener() {
        super.initListener();
        SelectStarView svSelectStar = getSvSelectStar();
        if (svSelectStar != null) {
            svSelectStar.setCallBack(new Function1<Integer, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    QualityTaskAddItemDialog.this.setChooseStarText(i);
                    QualityTaskAddItemDialog.this.hideSelectStarView();
                }
            });
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.llItemRoot);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    QualityTaskAddItemDialog.m135initListener$lambda0(this.f$0, view);
                }
            });
        }
        ViewExtendKt.shakeClickNoMsg(findViewById(R.id.rlContentItem), new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        });
        ImageView ivMinusCount = getIvMinusCount();
        if (ivMinusCount != null) {
            ivMinusCount.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    QualityTaskAddItemDialog.m136initListener$lambda1(this.f$0, view);
                }
            });
        }
        ImageView ivPlusCount = getIvPlusCount();
        if (ivPlusCount != null) {
            ivPlusCount.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    QualityTaskAddItemDialog.m137initListener$lambda2(this.f$0, view);
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.llSetStar);
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    QualityTaskAddItemDialog.m138initListener$lambda3(this.f$0, view);
                }
            });
        }
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.llSetDate);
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
                    QualityTaskAddItemDialog.this.hideSelectStarView();
                    QualityTaskAddItemDialog.this.showTaskTimeEditDialog();
                }
            });
        }
        LinearLayout llSetScope = getLlSetScope();
        if (llSetScope != null) {
            ViewExtendKt.shakeClickNoMsg(llSetScope, new Function1<View, Unit>() {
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
                    QualityTaskAddItemDialog.this.hideSelectStarView();
                    QualityTaskAddItemDialog.this.clickRangeContent();
                }
            });
        }
        TextView tvSave = getTvSave();
        if (tvSave == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(tvSave, new Function1<View, Unit>() {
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
                QualityTaskAddItemDialog.this.hideSelectStarView();
                QualityTaskAddItemDialog.this.clickSave();
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusUtil.register(this);
        TextView tvQualityTaskName = getTvQualityTaskName();
        if (tvQualityTaskName != null) {
            tvQualityTaskName.setText(this.mTaskTypeEnum.getTypeName());
        }
        TextView tvQualityTaskUnit = getTvQualityTaskUnit();
        if (tvQualityTaskUnit != null) {
            tvQualityTaskUnit.setText(this.mTaskTypeEnum.getUnitEnum().getUnitName());
        }
        updateStudyTargetCount(this.studyTargetCount);
        setChooseStarText(this.curChoiceRewardStar);
        int i = WhenMappings.$EnumSwitchMapping$0[this.mTaskTypeEnum.ordinal()];
        if (i == 1) {
            ViewExtendKt.gone(getTvRangeContent());
            ViewExtendKt.gone(getLlSetScope());
        } else if (i == 2 || i == 3) {
            ViewExtendKt.visible(getTvRangeContent());
            ViewExtendKt.visible(getLlSetScope());
            setChoiceRangeContent(this.currChoiceCatalog, this.currChoiceRange);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.date);
        showDate(TaskAddChoiceDateAndTimeDialog.Result.Companion.create$default(TaskAddChoiceDateAndTimeDialog.Result.INSTANCE, arrayList, null, null, 6, null));
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        return new CustomDialog(contextRequireContext, getTheme(), new Function0<Boolean>() {
            {
                super(0);
            }

            @Override
            public final Boolean invoke() {
                boolean z;
                if (QualityTaskAddItemDialog.this.isShowSelectStar()) {
                    QualityTaskAddItemDialog.this.hideSelectStarView();
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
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
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onQualitySelectRangeResultEvent(QualitySelectRangeResultEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setQualitySelectRangeResult(event.getBookId(), event.getRange(), event.getCatalogs());
    }
}
