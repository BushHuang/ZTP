package com.xuehai.launcher.control.v2.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.TimeAreaAdapter;
import com.xuehai.launcher.control.v2.data.TimeAreaBean;
import com.xuehai.launcher.control.v2.utils.SelectControlTimeDialog;
import com.xuehai.launcher.control.v2.viewmodel.ControlRuleModel;
import com.xuehai.launcher.control.v2.widget.WeekDaySelectView;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010\u001c\u001a\u00020\bJ\u0012\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0006\u0010 \u001a\u00020\u001bJ\u0012\u0010!\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u001bH\u0002J\b\u0010%\u001a\u00020\bH\u0014J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u000bH\u0002J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/ControlRuleAct;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "Landroid/view/View$OnClickListener;", "()V", "configId", "", "disableDays", "", "", "hasCheckDays", "isNewAddRule", "", "isSelectSelf", "isShowEveryDay", "mAppPackageName", "mClassId", "", "Ljava/lang/Long;", "mViewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/ControlRuleModel;", "timeAdapter", "Lcom/xuehai/launcher/control/v2/adapter/TimeAreaAdapter;", "getTimeAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/TimeAreaAdapter;", "timeAdapter$delegate", "Lkotlin/Lazy;", "dealIntent", "", "getLayoutResId", "init", "savedInstanceState", "Landroid/os/Bundle;", "initView", "onClick", "v", "Landroid/view/View;", "onCloseActivity", "statusBarColor", "updateAddShow", "isOverSize", "updateSelect", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlRuleAct extends AbsActivity implements View.OnClickListener {

    public static final Companion INSTANCE = new Companion(null);
    private String configId;
    private boolean isNewAddRule;
    private boolean isSelectSelf;
    private boolean isShowEveryDay;
    private Long mClassId;
    private ControlRuleModel mViewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Set<Integer> disableDays = new LinkedHashSet();
    private Set<Integer> hasCheckDays = new LinkedHashSet();
    private String mAppPackageName = "";

    private final Lazy timeAdapter = LazyKt.lazy(new Function0<TimeAreaAdapter>() {
        @Override
        public final TimeAreaAdapter invoke() {
            return new TimeAreaAdapter();
        }
    });

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jm\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/ControlRuleAct$Companion;", "", "()V", "toAddEditRuleAct", "", "context", "Landroid/content/Context;", "isNewAdd", "", "isShowEveryDay", "disableDay", "Ljava/util/ArrayList;", "", "hasCheckDay", "configId", "", "packageName", "classId", "", "periodJson", "(Landroid/content/Context;ZZLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void toAddEditRuleAct(Context context, boolean isNewAdd, boolean isShowEveryDay, ArrayList<Integer> disableDay, ArrayList<Integer> hasCheckDay, String configId, String packageName, Long classId, String periodJson) {
            Intent intent = new Intent(context, (Class<?>) ControlRuleAct.class);
            if (context instanceof Activity) {
                intent.putExtra("is_new_add", isNewAdd);
                intent.putExtra("is_have_every", isShowEveryDay);
                intent.putExtra("config_id", configId);
                intent.putExtra("packageName", packageName);
                intent.putExtra("class_id", classId);
                intent.putIntegerArrayListExtra("key_disable_week_day", disableDay);
                intent.putIntegerArrayListExtra("key_has_check_day", hasCheckDay);
                intent.putExtra("rule_time_area", periodJson);
                ((Activity) context).startActivityForResult(intent, 1001);
            }
        }
    }

    private final void dealIntent() {
        String stringExtra = getIntent().getStringExtra("rule_time_area");
        this.mClassId = Long.valueOf(getIntent().getLongExtra("class_id", 0L));
        ControlRuleModel controlRuleModel = this.mViewModel;
        ControlRuleModel controlRuleModel2 = null;
        if (controlRuleModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            controlRuleModel = null;
        }
        controlRuleModel.setMClassId(this.mClassId);
        String stringExtra2 = getIntent().getStringExtra("packageName");
        Intrinsics.checkNotNullExpressionValue(stringExtra2, "intent.getStringExtra(Co…olConst.KEY_PACKAGE_NAME)");
        this.mAppPackageName = stringExtra2;
        this.configId = getIntent().getStringExtra("config_id");
        this.isNewAddRule = getIntent().getBooleanExtra("is_new_add", false);
        this.isShowEveryDay = getIntent().getBooleanExtra("is_have_every", false);
        ArrayList<Integer> integerArrayListExtra = getIntent().getIntegerArrayListExtra("key_disable_week_day");
        if (integerArrayListExtra == null) {
            integerArrayListExtra = new ArrayList<>();
        }
        ArrayList<Integer> integerArrayListExtra2 = getIntent().getIntegerArrayListExtra("key_has_check_day");
        if (integerArrayListExtra2 == null) {
            integerArrayListExtra2 = new ArrayList<>();
        }
        this.disableDays.addAll(integerArrayListExtra);
        this.hasCheckDays.addAll(integerArrayListExtra2);
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_everyLayout);
        if (frameLayout != null) {
            ViewExtKt.showView(frameLayout, Boolean.valueOf(this.isShowEveryDay));
        }
        updateSelect(!this.isShowEveryDay);
        WeekDaySelectView weekDaySelectView = (WeekDaySelectView) _$_findCachedViewById(R.id.view_day_select);
        if (weekDaySelectView != null) {
            weekDaySelectView.setData(this.disableDays, this.hasCheckDays);
        }
        if (this.isNewAddRule) {
            ((TextView) _$_findCachedViewById(R.id.tv_delete)).setVisibility(8);
        } else {
            ((TextView) _$_findCachedViewById(R.id.tv_delete)).setVisibility(0);
        }
        ControlRuleModel controlRuleModel3 = this.mViewModel;
        if (controlRuleModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            controlRuleModel2 = controlRuleModel3;
        }
        controlRuleModel2.getDefaultRuleJson(stringExtra);
    }

    private final TimeAreaAdapter getTimeAdapter() {
        return (TimeAreaAdapter) this.timeAdapter.getValue();
    }

    private static final void m770initView$lambda0(ControlRuleAct controlRuleAct, List list) {
        Intrinsics.checkNotNullParameter(controlRuleAct, "this$0");
        TimeAreaAdapter timeAdapter = controlRuleAct.getTimeAdapter();
        Intrinsics.checkNotNullExpressionValue(list, "it");
        timeAdapter.setDataList(list);
        controlRuleAct.getTimeAdapter().notifyDataSetChanged();
    }

    private static final void m771initView$lambda2$lambda1(ControlRuleAct controlRuleAct, View view) {
        Intrinsics.checkNotNullParameter(controlRuleAct, "this$0");
        controlRuleAct.onBackPressed();
    }

    private static final void m772initView$lambda4$lambda3(final ControlRuleAct controlRuleAct, View view, TimeAreaBean timeAreaBean, final int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(controlRuleAct, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(timeAreaBean, "value");
        if (view.getId() != R.id.iv_delete_rule) {
            TimeAreaBean timeAreaBean2 = controlRuleAct.getTimeAdapter().getDataList().get(i);
            SelectControlTimeDialog.Companion companion = SelectControlTimeDialog.INSTANCE;
            String string = controlRuleAct.getResources().getString(R.string.forbid_time_area);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.forbid_time_area)");
            companion.createTimeControlSelector(string, timeAreaBean2.getStartMin(), timeAreaBean2.getOverMin(), new SelectControlTimeDialog.IOnCallbackSelectTime() {
                @Override
                public void callbackTime(long startTime, long endTime) {
                    TimeAreaAdapter timeAdapter = this.this$0.getTimeAdapter();
                    ControlRuleModel controlRuleModel = this.this$0.mViewModel;
                    if (controlRuleModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        controlRuleModel = null;
                    }
                    timeAdapter.updateData(controlRuleModel.getTimeBean(startTime, endTime), i);
                }
            }).show(controlRuleAct.getSupportFragmentManager());
            return;
        }
        controlRuleAct.getTimeAdapter().delData(i);
        ControlRuleModel controlRuleModel = controlRuleAct.mViewModel;
        if (controlRuleModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            controlRuleModel = null;
        }
        controlRuleAct.updateAddShow(controlRuleModel.checkRecyclerData(controlRuleAct.getTimeAdapter().getDataList().size()));
    }

    private static final void m773initView$lambda5(ControlRuleAct controlRuleAct, String str) {
        Intrinsics.checkNotNullParameter(controlRuleAct, "this$0");
        controlRuleAct.onCloseActivity();
    }

    private final void onCloseActivity() {
        setResult(-1, new Intent(this, (Class<?>) AppDetailActivity.class));
        finish();
    }

    private final void updateAddShow(boolean isOverSize) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_add_new_time);
        if (textView == null) {
            return;
        }
        textView.setVisibility(isOverSize ? 8 : 0);
    }

    private final void updateSelect(boolean isSelectSelf) {
        this.isSelectSelf = isSelectSelf;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_check_every);
        if (imageView != null) {
            imageView.setSelected(!isSelectSelf);
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.iv_check_self);
        if (imageView2 != null) {
            imageView2.setSelected(isSelectSelf);
        }
        WeekDaySelectView weekDaySelectView = (WeekDaySelectView) _$_findCachedViewById(R.id.view_day_select);
        if (weekDaySelectView == null) {
            return;
        }
        weekDaySelectView.setVisibility(isSelectSelf ? 0 : 8);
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

    public final int getLayoutResId() {
        return R.layout.act_control_rule_detail_edit;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(getLayoutResId());
        this.mViewModel = (ControlRuleModel) ViewModelFactoryKt.obtainViewModel(this, ControlRuleModel.class);
        initView();
    }

    public final void initView() {
        ControlRuleModel controlRuleModel = this.mViewModel;
        ControlRuleModel controlRuleModel2 = null;
        if (controlRuleModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            controlRuleModel = null;
        }
        ControlRuleAct controlRuleAct = this;
        controlRuleModel.getDefaultTimeArea().observe(controlRuleAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlRuleAct.m770initView$lambda0(this.f$0, (List) obj);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tv_title)).setText("管控规则");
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
                ControlRuleAct.m771initView$lambda2$lambda1(this.f$0, view);
            }
        });
        dealIntent();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.list_time);
        if (recyclerView != null) {
            recyclerView.setAdapter(getTimeAdapter());
            ((RecyclerView) _$_findCachedViewById(R.id.list_time)).setLayoutManager(new LinearLayoutManager(this));
            getTimeAdapter().setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(View view, Object obj, int i) throws Resources.NotFoundException {
                    ControlRuleAct.m772initView$lambda4$lambda3(this.f$0, view, (TimeAreaBean) obj, i);
                }
            });
        }
        ((RecyclerView) _$_findCachedViewById(R.id.list_time)).setNestedScrollingEnabled(false);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_save);
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_delete);
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_everyLayout);
        if (frameLayout != null) {
            frameLayout.setOnClickListener(this);
        }
        FrameLayout frameLayout2 = (FrameLayout) _$_findCachedViewById(R.id.fl_self_make_date);
        if (frameLayout2 != null) {
            frameLayout2.setOnClickListener(this);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.tv_add_new_time);
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        ControlRuleModel controlRuleModel3 = this.mViewModel;
        if (controlRuleModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            controlRuleModel2 = controlRuleModel3;
        }
        controlRuleModel2.getEditRuleResult().observe(controlRuleAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlRuleAct.m773initView$lambda5(this.f$0, (String) obj);
            }
        });
    }

    @Override
    public void onClick(View v) throws Resources.NotFoundException {
        ControlRuleModel controlRuleModel;
        ControlRuleModel controlRuleModel2 = null;
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = R.id.tv_save;
        if (numValueOf == null || numValueOf.intValue() != i) {
            int i2 = R.id.tv_delete;
            if (numValueOf != null && numValueOf.intValue() == i2) {
                ControlRuleModel controlRuleModel3 = this.mViewModel;
                if (controlRuleModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    controlRuleModel2 = controlRuleModel3;
                }
                controlRuleModel2.deleteRule(this.configId);
                return;
            }
            int i3 = R.id.tv_add_new_time;
            if (numValueOf != null && numValueOf.intValue() == i3) {
                SelectControlTimeDialog.Companion companion = SelectControlTimeDialog.INSTANCE;
                String string = getResources().getString(R.string.forbid_time_area);
                Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.forbid_time_area)");
                companion.createTimeControlSelector(string, new SelectControlTimeDialog.IOnCallbackSelectTime() {
                    @Override
                    public void callbackTime(long startTime, long endTime) {
                        TimeAreaAdapter timeAdapter = ControlRuleAct.this.getTimeAdapter();
                        ControlRuleModel controlRuleModel4 = ControlRuleAct.this.mViewModel;
                        ControlRuleModel controlRuleModel5 = null;
                        if (controlRuleModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            controlRuleModel4 = null;
                        }
                        timeAdapter.appendData(controlRuleModel4.getTimeBean(startTime, endTime));
                        ControlRuleAct controlRuleAct = ControlRuleAct.this;
                        ControlRuleModel controlRuleModel6 = controlRuleAct.mViewModel;
                        if (controlRuleModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        } else {
                            controlRuleModel5 = controlRuleModel6;
                        }
                        controlRuleAct.updateAddShow(controlRuleModel5.checkRecyclerData(ControlRuleAct.this.getTimeAdapter().getDataList().size()));
                    }
                }).show(getSupportFragmentManager());
                return;
            }
            int i4 = R.id.fl_everyLayout;
            if (numValueOf != null && numValueOf.intValue() == i4) {
                updateSelect(false);
                return;
            }
            int i5 = R.id.fl_self_make_date;
            if (numValueOf != null && numValueOf.intValue() == i5) {
                updateSelect(true);
                return;
            }
            return;
        }
        WeekDaySelectView weekDaySelectView = (WeekDaySelectView) _$_findCachedViewById(R.id.view_day_select);
        Set<Integer> selectWeekDay = weekDaySelectView != null ? weekDaySelectView.getSelectWeekDay() : null;
        List<TimeAreaBean> dataList = getTimeAdapter().getDataList();
        if (this.isSelectSelf) {
            Set<Integer> set = selectWeekDay;
            if (set == null || set.isEmpty()) {
                ControlRuleModel controlRuleModel4 = this.mViewModel;
                if (controlRuleModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    controlRuleModel2 = controlRuleModel4;
                }
                controlRuleModel2.toastMessage("请设置有效日期");
                return;
            }
        }
        if (dataList.isEmpty()) {
            ControlRuleModel controlRuleModel5 = this.mViewModel;
            if (controlRuleModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                controlRuleModel2 = controlRuleModel5;
            }
            controlRuleModel2.toastMessage("请设置禁用时间段");
            return;
        }
        String str = this.mAppPackageName;
        if (str == null || StringsKt.isBlank(str)) {
            ControlRuleModel controlRuleModel6 = this.mViewModel;
            if (controlRuleModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                controlRuleModel2 = controlRuleModel6;
            }
            controlRuleModel2.toastMessage("包名数据异常");
            return;
        }
        ControlRuleModel controlRuleModel7 = this.mViewModel;
        if (controlRuleModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            controlRuleModel = null;
        } else {
            controlRuleModel = controlRuleModel7;
        }
        controlRuleModel.saveEditRule(this.configId, this.isSelectSelf, getTimeAdapter().getDataList(), selectWeekDay, this.mAppPackageName);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
