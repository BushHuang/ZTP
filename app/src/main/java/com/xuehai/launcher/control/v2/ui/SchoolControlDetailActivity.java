package com.xuehai.launcher.control.v2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.ClassModeConfigResponse;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.data.entity.Period;
import com.xuehai.launcher.common.data.entity.PeriodConfig;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.common.widget.dialog.CustomDialogFragment;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.pop.PopUtil;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.SchoolControlPeriodConfigAdapter;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.control.v2.utils.OtherUtils;
import com.xuehai.launcher.control.v2.utils.RelieveCallback;
import com.xuehai.launcher.control.v2.utils.SelectControlTimeDialog;
import com.xuehai.launcher.control.v2.viewmodel.PackageListViewModel;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.VMStore;
import com.xuehai.launcher.data.util.ext.ViewModelFactory;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\b\u0010\u001c\u001a\u00020\u0012H\u0014J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\u0012\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/SchoolControlDetailActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/control/v2/adapter/SchoolControlPeriodConfigAdapter;", "className", "", "packageListViewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "getPackageListViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "packageListViewModel$delegate", "Lkotlin/Lazy;", "schoolControlContentView", "Landroid/view/View;", "doModifyPeriods", "", "startMinutes", "", "endMinutes", "ignoreSelected", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initSchoolControl", "initTitle", "resetBatchLayoutVisible", "statusBarColor", "updateBatchLayoutVisible", "updateSchoolControl", "classModeConfigResponse", "Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SchoolControlDetailActivity extends AbsActivity {
    public static final String CLASS_NAME = "class_name";

    public static final Companion INSTANCE = new Companion(null);
    private static Long sClassId;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final SchoolControlPeriodConfigAdapter adapter;
    private String className;

    private final Lazy packageListViewModel;
    private View schoolControlContentView;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/SchoolControlDetailActivity$Companion;", "", "()V", "CLASS_NAME", "", "sClassId", "", "Ljava/lang/Long;", "launch", "", "context", "Landroid/content/Context;", "classId", "className", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void launch(Context context, long classId, String className) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(className, "className");
            SchoolControlDetailActivity.sClassId = Long.valueOf(classId);
            Bundle bundle = new Bundle();
            bundle.putString("class_name", className);
            Postcard.navigate$default(ZRouter.build(SchoolControlDetailActivity.class, bundle), context, 0, null, 6, null);
        }
    }

    public SchoolControlDetailActivity() {
        final VMStore vMStore;
        final SchoolControlDetailActivity schoolControlDetailActivity = this;
        String str = "control_classes_" + sClassId;
        final ViewModelFactory viewModelFactoryObtainViewModelFactory = ViewModelFactoryKt.obtainViewModelFactory();
        if (AppCompatActivityExtKt.getVMStores().keySet().contains(str)) {
            VMStore vMStore2 = AppCompatActivityExtKt.getVMStores().get(str);
            Intrinsics.checkNotNull(vMStore2);
            vMStore = vMStore2;
        } else {
            VMStore vMStore3 = new VMStore();
            AppCompatActivityExtKt.getVMStores().put(str, vMStore3);
            vMStore = vMStore3;
        }
        vMStore.register(schoolControlDetailActivity);
        this.packageListViewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return schoolControlDetailActivity;
            }
        }, Reflection.getOrCreateKotlinClass(PackageListViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                return vMStore.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory factory = viewModelFactoryObtainViewModelFactory;
                return factory == null ? new ViewModelProvider.NewInstanceFactory() : factory;
            }
        });
        this.adapter = new SchoolControlPeriodConfigAdapter(this, CollectionsKt.emptyList());
    }

    private final void doModifyPeriods(int startMinutes, int endMinutes, boolean ignoreSelected) {
        if (this.adapter.getDataList().isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.adapter.getDataList().size());
        List<PeriodConfig> dataList = this.adapter.getDataList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : dataList) {
            if (ignoreSelected || ((PeriodConfig) obj).getSelected()) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(new PeriodConfig(((PeriodConfig) it.next()).getDay(), new Period(startMinutes, endMinutes), false, 4, null));
        }
        getPackageListViewModel().requestSchoolControlPeriods(arrayList);
    }

    static void doModifyPeriods$default(SchoolControlDetailActivity schoolControlDetailActivity, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        schoolControlDetailActivity.doModifyPeriods(i, i2, z);
    }

    private final PackageListViewModel getPackageListViewModel() {
        return (PackageListViewModel) this.packageListViewModel.getValue();
    }

    private final void initSchoolControl() {
        ((RecyclerView) _$_findCachedViewById(R.id.periodRv)).setLayoutManager(new LinearLayoutManager(this));
        SchoolControlPeriodConfigAdapter schoolControlPeriodConfigAdapter = this.adapter;
        schoolControlPeriodConfigAdapter.setItemCallback(new Function2<PeriodConfig, Integer, Unit>() {
            @Override
            public Unit invoke(PeriodConfig periodConfig, Integer num) throws Resources.NotFoundException {
                invoke(periodConfig, num.intValue());
                return Unit.INSTANCE;
            }

            public void invoke(final PeriodConfig value, final int position) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(value, "value");
                if (this.this$0.getPackageListViewModel().hasSchoolControlSwitchPermission()) {
                    SelectControlTimeDialog.Companion companion = SelectControlTimeDialog.INSTANCE;
                    String string = this.this$0.getResources().getString(R.string.forbid_time_area);
                    Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.forbid_time_area)");
                    long start = value.getPeriods().getStart();
                    long end = value.getPeriods().getEnd();
                    final SchoolControlDetailActivity schoolControlDetailActivity = this.this$0;
                    companion.createTimeControlSelector(string, start, end, new SelectControlTimeDialog.IOnCallbackSelectTime() {
                        @Override
                        public void callbackTime(long startTime, long endTime) {
                            Period periods = value.getPeriods();
                            periods.setStart((int) DateTimeUtils.INSTANCE.getMinutesFromDayStart(startTime));
                            periods.setEnd((int) DateTimeUtils.INSTANCE.getMinutesFromDayStart(endTime));
                            schoolControlDetailActivity.adapter.notifyItemChanged(position);
                            schoolControlDetailActivity.getPackageListViewModel().requestSchoolControlPeriods(CollectionsKt.listOf(value));
                        }
                    }).show(this.this$0.getSupportFragmentManager());
                }
            }
        });
        schoolControlPeriodConfigAdapter.setItemSelectedCallback(new Function1<Boolean, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                ((ImageView) this.this$0._$_findCachedViewById(R.id.selectAllIv)).setSelected(z);
                this.this$0.updateBatchLayoutVisible();
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.periodRv)).setAdapter(schoolControlPeriodConfigAdapter);
        getPackageListViewModel().getClassModeConfigResponse().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SchoolControlDetailActivity.m794initSchoolControl$lambda4(this.f$0, (ClassModeConfigResponse) obj);
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R.id.closeBatchTv);
        Intrinsics.checkNotNullExpressionValue(textView, "");
        TextView textView2 = textView;
        ViewExt.setRippleColor$default(textView2, null, 1, null);
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                Iterator<T> it = this.this$0.adapter.getDataList().iterator();
                while (it.hasNext()) {
                    ((PeriodConfig) it.next()).setSelected(false);
                }
                this.this$0.resetBatchLayoutVisible();
            }
        });
        final TextView textView3 = (TextView) _$_findCachedViewById(R.id.batchConfigTv);
        Intrinsics.checkNotNullExpressionValue(textView3, "");
        TextView textView4 = textView3;
        ViewExt.setRippleColor$default(textView4, null, 1, null);
        ViewExtKt.onClick(textView4, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) throws Resources.NotFoundException {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(view, "it");
                if (this.this$0.getPackageListViewModel().hasSchoolControlSwitchPermission()) {
                    SelectControlTimeDialog.Companion companion = SelectControlTimeDialog.INSTANCE;
                    String string = textView3.getResources().getString(R.string.forbid_time_area);
                    Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.forbid_time_area)");
                    final SchoolControlDetailActivity schoolControlDetailActivity = this.this$0;
                    companion.createTimeControlSelector(string, new SelectControlTimeDialog.IOnCallbackSelectTime() {
                        @Override
                        public void callbackTime(long startTime, long endTime) {
                            SchoolControlDetailActivity.doModifyPeriods$default(schoolControlDetailActivity, (int) DateTimeUtils.INSTANCE.getMinutesFromDayStart(startTime), (int) DateTimeUtils.INSTANCE.getMinutesFromDayStart(endTime), false, 4, null);
                        }
                    }).show(this.this$0.getSupportFragmentManager());
                }
            }
        });
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.selectAllIv);
        Intrinsics.checkNotNullExpressionValue(imageView, "selectAllIv");
        ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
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
                SchoolControlPeriodConfigAdapter schoolControlPeriodConfigAdapter2 = SchoolControlDetailActivity.this.adapter;
                SchoolControlDetailActivity schoolControlDetailActivity = SchoolControlDetailActivity.this;
                view.setSelected(!view.isSelected());
                Iterator<T> it = schoolControlPeriodConfigAdapter2.getDataList().iterator();
                while (it.hasNext()) {
                    ((PeriodConfig) it.next()).setSelected(view.isSelected());
                }
                schoolControlDetailActivity.adapter.notifyChangedAll();
                ((TextView) schoolControlDetailActivity._$_findCachedViewById(R.id.batchConfigTv)).setEnabled(view.isSelected());
            }
        });
        updateBatchLayoutVisible();
        TextView textView5 = (TextView) _$_findCachedViewById(R.id.batchOperateTv);
        Intrinsics.checkNotNullExpressionValue(textView5, "batchOperateTv");
        ViewExtKt.onClick(textView5, new Function1<View, Unit>() {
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
                SchoolControlDetailActivity.this.adapter.switchBatchOperating(!SchoolControlDetailActivity.this.adapter.getBatchOperating());
                SchoolControlDetailActivity.this.updateBatchLayoutVisible();
            }
        });
        TextView textView6 = (TextView) _$_findCachedViewById(R.id.clearPeriodConfigTv);
        Intrinsics.checkNotNullExpressionValue(textView6, "clearPeriodConfigTv");
        ViewExtKt.onClick(textView6, new Function1<View, Unit>() {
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
                if (SchoolControlDetailActivity.this.getPackageListViewModel().hasSchoolControlSwitchPermission()) {
                    DialogProvider.Builder builderNegative$default = DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder().title("清空当前所有时段设置？"), "清空后，设置将恢复为默认全天24小时", 0, 2, null), null, null, 3, null);
                    final SchoolControlDetailActivity schoolControlDetailActivity = SchoolControlDetailActivity.this;
                    CustomDialogFragment customDialogFragmentBuild$default = DialogProvider.Builder.build$default(builderNegative$default.positive("清空", new Function1<View, Unit>() {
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
                            schoolControlDetailActivity.doModifyPeriods(0, 1440, true);
                        }
                    }), null, 1, null);
                    FragmentManager supportFragmentManager = SchoolControlDetailActivity.this.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                    customDialogFragmentBuild$default.show(supportFragmentManager);
                }
            }
        });
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.school_control);
        if (linearLayout != null) {
            ViewExtKt.onClick(linearLayout, new Function1<View, Unit>() {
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
                    View view_$_findCachedViewById = SchoolControlDetailActivity.this._$_findCachedViewById(R.id.school_control_tip);
                    if (view_$_findCachedViewById != null) {
                        PopUtil.INSTANCE.getControlV2Explain(view_$_findCachedViewById, PopUtil.INSTANCE.getCONTROL_V2_SCHOOL_EXPLAIN(), true);
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.school_control_switch);
        if (imageView2 != null) {
            ViewExtKt.onClick(imageView2, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    ClassModeConfigResponse classModeConfigResponse;
                    Intrinsics.checkNotNullParameter(view, "it");
                    PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(SchoolControlDetailActivity.this.getPackageListViewModel().getPageInfo());
                    if (packageListInfoEntity == null || (classModeConfigResponse = packageListInfoEntity.getClassModeConfigResponse()) == null || !SchoolControlDetailActivity.this.getPackageListViewModel().hasSchoolControlSwitchPermission()) {
                        return;
                    }
                    View view2 = null;
                    if (Intrinsics.areEqual((Object) classModeConfigResponse.getLocked(), (Object) false)) {
                        SchoolControlDetailActivity.this.getPackageListViewModel().requestSchoolControlState(true, null, ControlStatus.OPEN_CONTROL);
                        return;
                    }
                    OtherUtils otherUtils = OtherUtils.INSTANCE;
                    SchoolControlDetailActivity schoolControlDetailActivity = SchoolControlDetailActivity.this;
                    SchoolControlDetailActivity schoolControlDetailActivity2 = schoolControlDetailActivity;
                    View view3 = schoolControlDetailActivity.schoolControlContentView;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("schoolControlContentView");
                    } else {
                        view2 = view3;
                    }
                    final SchoolControlDetailActivity schoolControlDetailActivity3 = SchoolControlDetailActivity.this;
                    otherUtils.showRelievePopWindow(schoolControlDetailActivity2, view2, "", new RelieveCallback() {
                        @Override
                        public void switchStateCallback(String packageName, ControlStatus status, Long disableUntil) {
                            Intrinsics.checkNotNullParameter(packageName, "packageName");
                            Intrinsics.checkNotNullParameter(status, "status");
                            if (status == ControlStatus.OPEN_CONTROL) {
                                status = ControlStatus.PAUSE_CONTROL;
                            }
                            schoolControlDetailActivity3.getPackageListViewModel().requestSchoolControlState(false, disableUntil, status);
                        }
                    });
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.school_holiday_root);
        if (linearLayout2 != null) {
            ViewExtKt.onClick(linearLayout2, new Function1<View, Unit>() {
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
                    PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(SchoolControlDetailActivity.this.getPackageListViewModel().getPageInfo());
                    if (packageListInfoEntity == null) {
                        return;
                    }
                    PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                    if (!(teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getSchoolModeEditEnabled(), (Object) true) : false)) {
                        SchoolControlDetailActivity.this.showToast("暂无权限");
                        return;
                    }
                    PackageListViewModel packageListViewModel = SchoolControlDetailActivity.this.getPackageListViewModel();
                    ImageView imageView3 = (ImageView) SchoolControlDetailActivity.this._$_findCachedViewById(R.id.school_holiday_switch);
                    packageListViewModel.requestSchoolControlHolidayState(true ^ (imageView3 != null ? imageView3.isSelected() : false));
                }
            });
        }
    }

    private static final void m794initSchoolControl$lambda4(SchoolControlDetailActivity schoolControlDetailActivity, ClassModeConfigResponse classModeConfigResponse) {
        Intrinsics.checkNotNullParameter(schoolControlDetailActivity, "this$0");
        schoolControlDetailActivity.updateSchoolControl(classModeConfigResponse);
        schoolControlDetailActivity.adapter.setDataList(classModeConfigResponse != null ? classModeConfigResponse.getPeriodConfigs() : null);
        schoolControlDetailActivity.resetBatchLayoutVisible();
    }

    private final void initTitle() {
        this.className = getIntent().getStringExtra("class_name");
        ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(this.className + " | 校园管控");
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(true);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        Toolbar toolbar2 = (Toolbar) _$_findCachedViewById(R.id.toolbar);
        toolbar2.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SchoolControlDetailActivity.m795initTitle$lambda2$lambda1(this.f$0, view);
            }
        });
    }

    private static final void m795initTitle$lambda2$lambda1(SchoolControlDetailActivity schoolControlDetailActivity, View view) {
        Intrinsics.checkNotNullParameter(schoolControlDetailActivity, "this$0");
        schoolControlDetailActivity.onBackPressed();
    }

    private final void resetBatchLayoutVisible() {
        this.adapter.switchBatchOperating(false);
        ((ImageView) _$_findCachedViewById(R.id.selectAllIv)).setSelected(false);
        updateBatchLayoutVisible();
    }

    private final void updateBatchLayoutVisible() {
        Object next;
        SchoolControlPeriodConfigAdapter schoolControlPeriodConfigAdapter = this.adapter;
        boolean batchOperating = schoolControlPeriodConfigAdapter.getBatchOperating();
        TextView textView = (TextView) _$_findCachedViewById(R.id.clearPeriodConfigTv);
        Intrinsics.checkNotNullExpressionValue(textView, "clearPeriodConfigTv");
        ViewExtKt.showView(textView, Boolean.valueOf(!batchOperating));
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.batchOperateRoot);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "batchOperateRoot");
        ViewExtKt.showView(linearLayout, Boolean.valueOf(batchOperating));
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.batchConfigTv);
        Iterator<T> it = schoolControlPeriodConfigAdapter.getDataList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((PeriodConfig) next).getSelected()) {
                    break;
                }
            }
        }
        textView2.setEnabled(next != null);
        ((ImageView) _$_findCachedViewById(R.id.school_control_switch)).setEnabled(!batchOperating);
        ((LinearLayout) _$_findCachedViewById(R.id.school_holiday_root)).setEnabled(true ^ batchOperating);
    }

    private final void updateSchoolControl(ClassModeConfigResponse classModeConfigResponse) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.school_control_root);
        if (linearLayout != null) {
            ViewExtKt.showView(linearLayout, Boolean.valueOf(classModeConfigResponse != null));
        }
        if (classModeConfigResponse != null) {
            if (Intrinsics.areEqual((Object) classModeConfigResponse.getLocked(), (Object) true)) {
                ImageView imageView = (ImageView) _$_findCachedViewById(R.id.school_control_switch);
                if (imageView != null) {
                    imageView.setSelected(true);
                }
                TextView textView = (TextView) _$_findCachedViewById(R.id.school_control_switch_state);
                if (textView != null) {
                    textView.setText("开启管控");
                }
            } else {
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.school_control_switch);
                if (imageView2 != null) {
                    imageView2.setSelected(false);
                }
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.school_control_switch_state);
                if (textView2 != null) {
                    Long unlockUntil = classModeConfigResponse.getUnlockUntil();
                    if (unlockUntil != null) {
                        String str = "临时解禁至" + DateExtKt.toCloseTemporaryText(unlockUntil.longValue());
                        String str2 = str != null ? str : "未启用";
                        textView2.setText(str2);
                    }
                }
            }
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.school_holiday_switch);
            if (imageView3 == null) {
                return;
            }
            imageView3.setSelected(Intrinsics.areEqual((Object) classModeConfigResponse.getHolidayCancel(), (Object) true));
        }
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
    public void init(Bundle savedInstanceState) {
        View view = null;
        View viewInflate = View.inflate(this, R.layout.act_school_control_detail, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(this, R.layout.a…ool_control_detail, null)");
        this.schoolControlContentView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schoolControlContentView");
        } else {
            view = viewInflate;
        }
        setContentView(view);
        initTitle();
        initSchoolControl();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
