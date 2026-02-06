package com.xuehai.launcher.control.v2.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.widget.DividerItemDecoration;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.PersonalControlTimeAdapter;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import com.xuehai.launcher.control.v2.viewmodel.PersonalAppControlTimeViewModel;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J \u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\u0018\u0010\u0016\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/PersonalAppControlTimeActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/PersonalAppControlTimeViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/PersonalAppControlTimeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "setAdapter", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "list", "", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "statusBarColor", "", "updateActualControl", "updateClassControlList", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppControlTimeActivity extends AbsActivity {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/PersonalAppControlTimeActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "studentId", "", "studentName", "", "packageName", "appName", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(Context context, long studentId, String studentName, String packageName, String appName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(studentName, "studentName");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intent intent = new Intent(context, (Class<?>) PersonalAppControlTimeActivity.class);
            intent.putExtra("studentId", studentId);
            intent.putExtra("studentName", studentName);
            intent.putExtra("packageName", packageName);
            intent.putExtra("appName", appName);
            ActivityUtil.startActivity(context, intent);
        }
    }

    public PersonalAppControlTimeActivity() {
        final PersonalAppControlTimeActivity personalAppControlTimeActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return personalAppControlTimeActivity;
            }
        }, Reflection.getOrCreateKotlinClass(PersonalAppControlTimeViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = personalAppControlTimeActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = personalAppControlTimeActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
    }

    private static final void m790init$lambda0(PersonalAppControlTimeActivity personalAppControlTimeActivity, View view) {
        Intrinsics.checkNotNullParameter(personalAppControlTimeActivity, "this$0");
        personalAppControlTimeActivity.onBackPressed();
    }

    private static final void m791init$lambda3$lambda1(PersonalAppControlTimeActivity personalAppControlTimeActivity, List list) {
        Intrinsics.checkNotNullParameter(personalAppControlTimeActivity, "this$0");
        personalAppControlTimeActivity.updateActualControl(list);
    }

    private static final void m792init$lambda3$lambda2(PersonalAppControlTimeActivity personalAppControlTimeActivity, List list) {
        Intrinsics.checkNotNullParameter(personalAppControlTimeActivity, "this$0");
        personalAppControlTimeActivity.updateClassControlList(list);
    }

    private final void setAdapter(RecyclerView recyclerView, List<ControlTimeEntity> list) {
        PersonalAppControlTimeActivity personalAppControlTimeActivity = this;
        recyclerView.setLayoutManager(new LinearLayoutManager(personalAppControlTimeActivity));
        recyclerView.addItemDecoration(new DividerItemDecoration(personalAppControlTimeActivity, 1, getDimen(R.dimen.dp_24), Color.parseColor("#f5f5f5")));
        recyclerView.setAdapter(new PersonalControlTimeAdapter(list));
    }

    private final void updateActualControl(List<ControlTimeEntity> list) {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.personalAppControlTimeActualRecyclerView);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "personalAppControlTimeActualRecyclerView");
        setAdapter(recyclerView, list);
    }

    private final void updateClassControlList(List<ControlTimeEntity> list) {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.personalAppControlTimeClassRecyclerView);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "personalAppControlTimeClassRecyclerView");
        setAdapter(recyclerView, list);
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

    public final PersonalAppControlTimeViewModel getViewModel() {
        return (PersonalAppControlTimeViewModel) this.viewModel.getValue();
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.personal_app_control_time_act);
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.personalAppControlTimeToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "personalAppControlTimeToolbar");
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
        ((Toolbar) _$_findCachedViewById(R.id.personalAppControlTimeToolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        ((Toolbar) _$_findCachedViewById(R.id.personalAppControlTimeToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PersonalAppControlTimeActivity.m790init$lambda0(this.f$0, view);
            }
        });
        PersonalAppControlTimeViewModel viewModel = getViewModel();
        PersonalAppControlTimeActivity personalAppControlTimeActivity = this;
        viewModel.getActualControlData().observe(personalAppControlTimeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PersonalAppControlTimeActivity.m791init$lambda3$lambda1(this.f$0, (List) obj);
            }
        });
        viewModel.getClassControlData().observe(personalAppControlTimeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                PersonalAppControlTimeActivity.m792init$lambda3$lambda2(this.f$0, (List) obj);
            }
        });
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("studentId", -1L) : -1L;
        Intent intent2 = getIntent();
        String stringExtra = intent2 != null ? intent2.getStringExtra("studentName") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intent intent3 = getIntent();
        String stringExtra2 = intent3 != null ? intent3.getStringExtra("packageName") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        Intent intent4 = getIntent();
        String stringExtra3 = intent4 != null ? intent4.getStringExtra("appName") : null;
        String str = stringExtra3 != null ? stringExtra3 : "";
        ((TextView) _$_findCachedViewById(R.id.personalAppControlTimeTitleTv)).setText(stringExtra + '|' + str);
        getViewModel().loadControlData(longExtra, stringExtra2);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
