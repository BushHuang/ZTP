package com.xuehai.launcher.control.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.ControlModeEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.adapter.ControlModeAdapter;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/control/setting/ControlSettingActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "controlModelAdapter", "Lcom/xuehai/launcher/control/adapter/ControlModeAdapter;", "viewModel", "Lcom/xuehai/launcher/control/setting/ControlSettingViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "showModeList", "dataList", "", "Lcom/xuehai/launcher/common/data/entity/ControlModeEntity;", "statusBarColor", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlSettingActivity extends AbsActivity {
    private static final String CLASS_ID = "CLASS_ID";

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ControlModeAdapter controlModelAdapter;
    private ControlSettingViewModel viewModel;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/setting/ControlSettingActivity$Companion;", "", "()V", "CLASS_ID", "", "startActivity", "", "context", "Landroid/content/Context;", "classId", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void startActivity(Context context, long classId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ControlSettingActivity.class);
            intent.putExtra("CLASS_ID", classId);
            context.startActivity(intent);
        }
    }

    private static final void m742init$lambda1$lambda0(ControlSettingActivity controlSettingActivity, View view) {
        Intrinsics.checkNotNullParameter(controlSettingActivity, "this$0");
        controlSettingActivity.onBackPressed();
    }

    private static final void m743init$lambda5$lambda2(ControlSettingActivity controlSettingActivity, List list) {
        Intrinsics.checkNotNullParameter(controlSettingActivity, "this$0");
        controlSettingActivity.showModeList(list);
    }

    private static final void m744init$lambda5$lambda3(ControlSettingActivity controlSettingActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlSettingActivity, "this$0");
        controlSettingActivity.progress(bool);
    }

    private static final void m745init$lambda5$lambda4(ControlSettingActivity controlSettingActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlSettingActivity, "this$0");
        ControlModeAdapter controlModeAdapter = controlSettingActivity.controlModelAdapter;
        if (controlModeAdapter == null) {
            return;
        }
        controlModeAdapter.setEditable(bool == null ? false : bool.booleanValue());
    }

    private final void showModeList(List<? extends ControlModeEntity> dataList) {
        Unit unit;
        ControlModeAdapter controlModeAdapter = this.controlModelAdapter;
        ControlSettingViewModel controlSettingViewModel = null;
        if (controlModeAdapter != null) {
            controlModeAdapter.setDataList(dataList);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ControlSettingActivity controlSettingActivity = this;
            List<? extends ControlModeEntity> list = dataList;
            ControlSettingViewModel controlSettingViewModel2 = this.viewModel;
            if (controlSettingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                controlSettingViewModel = controlSettingViewModel2;
            }
            this.controlModelAdapter = new ControlModeAdapter(controlSettingActivity, list, controlSettingViewModel);
            ((RecyclerView) _$_findCachedViewById(R.id.controlSettingModeList)).setLayoutManager(new LinearLayoutManager(controlSettingActivity));
            ((RecyclerView) _$_findCachedViewById(R.id.controlSettingModeList)).setAdapter(this.controlModelAdapter);
        }
    }

    @JvmStatic
    public static final void startActivity(Context context, long j) {
        INSTANCE.startActivity(context, j);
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
        setContentView(R.layout.control_setting_act);
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.controlSettingToolbar);
        ControlSettingActivity controlSettingActivity = this;
        Intrinsics.checkNotNullExpressionValue(toolbar, "this");
        AppCompatActivityExtKt.setupActionBar(controlSettingActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlSettingActivity.m742init$lambda1$lambda0(this.f$0, view);
            }
        });
        ControlSettingViewModel controlSettingViewModel = (ControlSettingViewModel) ViewModelFactoryKt.obtainViewModel(controlSettingActivity, ControlSettingViewModel.class);
        ControlSettingActivity controlSettingActivity2 = this;
        controlSettingViewModel.getControlModeListData().observe(controlSettingActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlSettingActivity.m743init$lambda5$lambda2(this.f$0, (List) obj);
            }
        });
        controlSettingViewModel.getDataLoading().observe(controlSettingActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlSettingActivity.m744init$lambda5$lambda3(this.f$0, (Boolean) obj);
            }
        });
        controlSettingViewModel.getControlEditable().observe(controlSettingActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlSettingActivity.m745init$lambda5$lambda4(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = controlSettingViewModel;
        ControlSettingViewModel controlSettingViewModel2 = null;
        if (controlSettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlSettingViewModel = null;
        }
        controlSettingViewModel.init(getIntent().getLongExtra("CLASS_ID", -1L));
        ControlSettingViewModel controlSettingViewModel3 = this.viewModel;
        if (controlSettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            controlSettingViewModel2 = controlSettingViewModel3;
        }
        controlSettingViewModel2.loadControlModelList();
    }

    @Override
    protected int statusBarColor() {
        return R.color.color_white;
    }
}
