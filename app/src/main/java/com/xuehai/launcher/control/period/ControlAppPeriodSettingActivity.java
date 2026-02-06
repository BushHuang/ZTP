package com.xuehai.launcher.control.period;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.ControlPolicy;
import com.xuehai.launcher.common.data.entity.ControlResponseEntity;
import com.xuehai.launcher.common.widget.TimePickerWidget;
import com.xuehai.launcher.common.widget.TransItemDecoration;
import com.xuehai.launcher.common.widget.UnusualStatusFragment;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.adapter.ConflictAdapter;
import com.xuehai.launcher.control.adapter.PeriodAdapter;
import com.xuehai.launcher.control.conflict.ChoiceStudentActivity;
import com.xuehai.launcher.control.databinding.ControlAppPeriodSettingActBinding;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0014J\u001e\u0010\u0013\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/control/period/ControlAppPeriodSettingActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/control/adapter/PeriodAdapter;", "dataBinding", "Lcom/xuehai/launcher/control/databinding/ControlAppPeriodSettingActBinding;", "timePickerWidget", "Lcom/xuehai/launcher/common/widget/TimePickerWidget;", "viewModel", "Lcom/xuehai/launcher/control/period/AppPeriodViewModel;", "addPeriod", "", "view", "Landroid/view/View;", "init", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "showConflictDialog", "conflictList", "", "Lcom/xuehai/launcher/common/data/entity/ControlResponseEntity$StuListBean;", "periodsBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$PeriodsBean;", "showTimePicker", "timeRange", "Lcom/xuehai/launcher/common/data/entity/ControlPolicy$PeriodsTimeRange;", "statusBarColor", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlAppPeriodSettingActivity extends AbsActivity {
    private static final String APP_NAME = "app_name";
    private static final String CLASS_ENTITY = "class_entity";

    public static final Companion INSTANCE = new Companion(null);
    private static final String PACKAGE_NAME = "package_name";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private PeriodAdapter adapter;
    private ControlAppPeriodSettingActBinding dataBinding;
    private TimePickerWidget timePickerWidget;
    private AppPeriodViewModel viewModel;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/control/period/ControlAppPeriodSettingActivity$Companion;", "", "()V", "APP_NAME", "", "CLASS_ENTITY", "PACKAGE_NAME", "startForResult", "", "activity", "Landroid/app/Activity;", "appName", "packageName", "classEntity", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startForResult(Activity activity, String appName, String packageName, ClassEntity classEntity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(classEntity, "classEntity");
            Intent intent = new Intent(activity, (Class<?>) ControlAppPeriodSettingActivity.class);
            intent.putExtra("app_name", appName);
            intent.putExtra("package_name", packageName);
            intent.putExtra("class_entity", classEntity);
            activity.startActivityForResult(intent, 0);
        }
    }

    private static final void m726init$lambda14$lambda12(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        AppPeriodViewModel appPeriodViewModel = controlAppPeriodSettingActivity.viewModel;
        if (appPeriodViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel = null;
        }
        AppPeriodViewModel.loadAppPeriod$default(appPeriodViewModel, null, 1, null);
    }

    private static final void m727init$lambda14$lambda13(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        AppPeriodViewModel appPeriodViewModel = controlAppPeriodSettingActivity.viewModel;
        if (appPeriodViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel = null;
        }
        AppPeriodViewModel.loadAppPeriod$default(appPeriodViewModel, null, 1, null);
    }

    private static final void m728init$lambda7$lambda0(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        controlAppPeriodSettingActivity.progress(bool);
    }

    private static final void m729init$lambda7$lambda1(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity, ControlPolicy.PeriodsTimeRange periodsTimeRange) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        controlAppPeriodSettingActivity.showTimePicker(periodsTimeRange);
    }

    private static final void m730init$lambda7$lambda2(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        PeriodAdapter periodAdapter = controlAppPeriodSettingActivity.adapter;
        if (periodAdapter != null) {
            periodAdapter.setEditable(bool == null ? false : bool.booleanValue());
        }
    }

    private static final void m731init$lambda7$lambda6(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity, UnusualStatusFragment.UnusualStatus unusualStatus) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        if (unusualStatus == null) {
            ((FrameLayout) controlAppPeriodSettingActivity._$_findCachedViewById(R.id.controlFlFindNothing)).setVisibility(8);
            return;
        }
        ((FrameLayout) controlAppPeriodSettingActivity._$_findCachedViewById(R.id.controlFlFindNothing)).setVisibility(0);
        Fragment fragmentFindFragmentById = controlAppPeriodSettingActivity.getSupportFragmentManager().findFragmentById(R.id.controlFragmentUnusual);
        if (fragmentFindFragmentById != null) {
            UnusualStatusFragment unusualStatusFragment = (UnusualStatusFragment) fragmentFindFragmentById;
            String text = unusualStatus.getText();
            if (text != null) {
                unusualStatus.setText(StringsKt.replace$default(text, "「课时设置」", "「添加课时」", false, 4, (Object) null));
            }
            unusualStatusFragment.setUi(unusualStatus);
        }
    }

    private static final void m732init$lambda9$lambda8(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity, View view) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        controlAppPeriodSettingActivity.onBackPressed();
    }

    private final void showConflictDialog(List<ControlResponseEntity.StuListBean> conflictList, final ControlEntity.PeriodsBean periodsBean) {
        ControlAppPeriodSettingActivity controlAppPeriodSettingActivity = this;
        final Dialog dialog = new Dialog(controlAppPeriodSettingActivity, com.xuehai.launcher.common.R.style.TransparentDialog);
        View viewInflate = View.inflate(controlAppPeriodSettingActivity, R.layout.control_conflict_list_dialog, null);
        dialog.setCancelable(false);
        dialog.setContentView(viewInflate);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rvContent);
        recyclerView.setLayoutManager(new GridLayoutManager(controlAppPeriodSettingActivity, 3));
        recyclerView.setAdapter(new ConflictAdapter(controlAppPeriodSettingActivity, conflictList));
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvSure);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tvCancel);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tvLookOverDetail);
        textView3.getPaint().setFlags(8);
        textView3.getPaint().setAntiAlias(true);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlAppPeriodSettingActivity.m739showConflictDialog$lambda18(dialog, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlAppPeriodSettingActivity.m740showConflictDialog$lambda19(this.f$0, periodsBean, dialog, view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlAppPeriodSettingActivity.m741showConflictDialog$lambda20(this.f$0, view);
            }
        });
        dialog.show();
    }

    private static final void m739showConflictDialog$lambda18(Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    private static final void m740showConflictDialog$lambda19(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity, ControlEntity.PeriodsBean periodsBean, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        Intrinsics.checkNotNullParameter(periodsBean, "$periodsBean");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        AppPeriodViewModel appPeriodViewModel = controlAppPeriodSettingActivity.viewModel;
        if (appPeriodViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel = null;
        }
        appPeriodViewModel.modifyPeriodStatus(periodsBean, 0, 1);
        dialog.dismiss();
    }

    private static final void m741showConflictDialog$lambda20(ControlAppPeriodSettingActivity controlAppPeriodSettingActivity, View view) {
        Intrinsics.checkNotNullParameter(controlAppPeriodSettingActivity, "this$0");
        ChoiceStudentActivity.Companion companion = ChoiceStudentActivity.INSTANCE;
        ControlAppPeriodSettingActivity controlAppPeriodSettingActivity2 = controlAppPeriodSettingActivity;
        AppPeriodViewModel appPeriodViewModel = controlAppPeriodSettingActivity.viewModel;
        if (appPeriodViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel = null;
        }
        companion.skipToThis(controlAppPeriodSettingActivity2, appPeriodViewModel.getClassEntity().getClassId());
    }

    private final void showTimePicker(ControlPolicy.PeriodsTimeRange timeRange) {
        if (timeRange != null) {
            TimePickerWidget.Builder builderEndPicker = new TimePickerWidget.Builder().startPicker(timeRange.getBeginTimeStr(), timeRange.getEndTimeStr()).endPicker(timeRange.getBeginTimeStr(), timeRange.getEndTimeStr());
            AppPeriodViewModel appPeriodViewModel = this.viewModel;
            if (appPeriodViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                appPeriodViewModel = null;
            }
            ControlEntity.PeriodsBean modifyPeriods = appPeriodViewModel.getModifyPeriods();
            if (modifyPeriods != null) {
                builderEndPicker.title("修改课时");
                builderEndPicker.beginAt(modifyPeriods.getBeginTime()).endAt(modifyPeriods.getEndTime());
            }
            TimePickerWidget timePickerWidgetBuild = builderEndPicker.build(this, new TimePickerWidget.TimePickerListener() {
                @Override
                public void onCancel() {
                }

                @Override
                public void onSure(Dialog dialog, long beginTime, long endTime) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    AppPeriodViewModel appPeriodViewModel2 = this.this$0.viewModel;
                    if (appPeriodViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        appPeriodViewModel2 = null;
                    }
                    AppPeriodViewModel appPeriodViewModel3 = appPeriodViewModel2;
                    appPeriodViewModel3.addOrModifyPeriodTime(appPeriodViewModel3.getModifyPeriods(), beginTime, endTime);
                    dialog.dismiss();
                }
            });
            this.timePickerWidget = timePickerWidgetBuild;
            timePickerWidgetBuild.show();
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

    public final void addPeriod(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AppPeriodViewModel appPeriodViewModel = this.viewModel;
        AppPeriodViewModel appPeriodViewModel2 = null;
        if (appPeriodViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel = null;
        }
        appPeriodViewModel.setModifyPeriods(null);
        AppPeriodViewModel appPeriodViewModel3 = this.viewModel;
        if (appPeriodViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            appPeriodViewModel2 = appPeriodViewModel3;
        }
        appPeriodViewModel2.reqControlPolicy();
    }

    @Override
    public void init(Bundle savedInstanceState) {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.control_app_period_setting_act);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.l…l_app_period_setting_act)");
        ControlAppPeriodSettingActBinding controlAppPeriodSettingActBinding = (ControlAppPeriodSettingActBinding) contentView;
        this.dataBinding = controlAppPeriodSettingActBinding;
        AppPeriodViewModel appPeriodViewModel = null;
        if (controlAppPeriodSettingActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlAppPeriodSettingActBinding = null;
        }
        ControlAppPeriodSettingActivity controlAppPeriodSettingActivity = this;
        controlAppPeriodSettingActBinding.setLifecycleOwner(controlAppPeriodSettingActivity);
        ControlAppPeriodSettingActBinding controlAppPeriodSettingActBinding2 = this.dataBinding;
        if (controlAppPeriodSettingActBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlAppPeriodSettingActBinding2 = null;
        }
        AppPeriodViewModel appPeriodViewModel2 = (AppPeriodViewModel) ViewModelFactoryKt.obtainViewModel(this, AppPeriodViewModel.class);
        String stringExtra = getIntent().getStringExtra("app_name");
        Intrinsics.checkNotNullExpressionValue(stringExtra, "intent.getStringExtra(APP_NAME)");
        String stringExtra2 = getIntent().getStringExtra("package_name");
        Intrinsics.checkNotNullExpressionValue(stringExtra2, "intent.getStringExtra(PACKAGE_NAME)");
        Parcelable parcelableExtra = getIntent().getParcelableExtra("class_entity");
        Intrinsics.checkNotNullExpressionValue(parcelableExtra, "intent.getParcelableExtra(CLASS_ENTITY)");
        appPeriodViewModel2.init(stringExtra, stringExtra2, (ClassEntity) parcelableExtra);
        appPeriodViewModel2.getDataLoading().observe(controlAppPeriodSettingActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlAppPeriodSettingActivity.m728init$lambda7$lambda0(this.f$0, (Boolean) obj);
            }
        });
        appPeriodViewModel2.getPeriodTimeRange().observe(controlAppPeriodSettingActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlAppPeriodSettingActivity.m729init$lambda7$lambda1(this.f$0, (ControlPolicy.PeriodsTimeRange) obj);
            }
        });
        appPeriodViewModel2.getControlEditable().observe(controlAppPeriodSettingActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlAppPeriodSettingActivity.m730init$lambda7$lambda2(this.f$0, (Boolean) obj);
            }
        });
        appPeriodViewModel2.getUnusualStatus().observe(controlAppPeriodSettingActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlAppPeriodSettingActivity.m731init$lambda7$lambda6(this.f$0, (UnusualStatusFragment.UnusualStatus) obj);
            }
        });
        this.viewModel = appPeriodViewModel2;
        controlAppPeriodSettingActBinding2.setViewModel(appPeriodViewModel2);
        AppPeriodViewModel appPeriodViewModel3 = this.viewModel;
        if (appPeriodViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel3 = null;
        }
        appPeriodViewModel3.setOnConflictListener(new Function2<List<ControlResponseEntity.StuListBean>, ControlEntity.PeriodsBean, Unit>() {
            {
                super(2);
            }

            @Override
            public Unit invoke(List<ControlResponseEntity.StuListBean> list, ControlEntity.PeriodsBean periodsBean) {
                invoke2(list, periodsBean);
                return Unit.INSTANCE;
            }

            public final void invoke2(List<ControlResponseEntity.StuListBean> list, ControlEntity.PeriodsBean periodsBean) {
                Intrinsics.checkNotNullParameter(list, "conflictList");
                Intrinsics.checkNotNullParameter(periodsBean, "periodsBean");
                ControlAppPeriodSettingActivity.this.showConflictDialog(list, periodsBean);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.controlAppPeriodSettingToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlAppPeriodSettingActivity.m732init$lambda9$lambda8(this.f$0, view);
            }
        });
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.controlAppPeriodSettingRecyclerView);
        recyclerView.addItemDecoration(new TransItemDecoration());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Context context = recyclerView.getContext();
        AppPeriodViewModel appPeriodViewModel4 = this.viewModel;
        if (appPeriodViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel4 = null;
        }
        ObservableArrayList<ControlEntity.PeriodsBean> appPeriodList = appPeriodViewModel4.getAppPeriodList();
        AppPeriodViewModel appPeriodViewModel5 = this.viewModel;
        if (appPeriodViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            appPeriodViewModel = appPeriodViewModel5;
        }
        PeriodAdapter periodAdapter = new PeriodAdapter(context, appPeriodList, appPeriodViewModel);
        this.adapter = periodAdapter;
        recyclerView.setAdapter(periodAdapter);
        PullToRefreshView pullToRefreshView = (PullToRefreshView) _$_findCachedViewById(R.id.controlAppPeriodSettingRefreshLayout);
        pullToRefreshView.setOnRefreshListener(new PullToRefreshView.OnRefreshListener() {
            @Override
            public final void onRefresh() {
                ControlAppPeriodSettingActivity.m726init$lambda14$lambda12(this.f$0);
            }
        });
        pullToRefreshView.post(new Runnable() {
            @Override
            public final void run() {
                ControlAppPeriodSettingActivity.m727init$lambda14$lambda13(this.f$0);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        AppPeriodViewModel appPeriodViewModel = this.viewModel;
        if (appPeriodViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            appPeriodViewModel = null;
        }
        appPeriodViewModel.setOnConflictListener(null);
        PeriodAdapter periodAdapter = this.adapter;
        if (periodAdapter != null) {
            periodAdapter.dismiss();
        }
        TimePickerWidget timePickerWidget = this.timePickerWidget;
        if (timePickerWidget != null) {
            timePickerWidget.dismiss();
        }
    }

    @Override
    protected int statusBarColor() {
        return R.color.color_white;
    }
}
