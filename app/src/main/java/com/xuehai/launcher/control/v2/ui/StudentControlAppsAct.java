package com.xuehai.launcher.control.v2.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.IData;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.databinding.StudentContolAppsActBinding;
import com.xuehai.launcher.control.event.ChangePersonControlStateEvent;
import com.xuehai.launcher.control.v2.adapter.StudentControlAppsAdapter;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.ui.ControlModifyRecordAct;
import com.xuehai.launcher.control.v2.ui.CurfewTimeActivity;
import com.xuehai.launcher.control.v2.ui.PersonAppControlDetailAct;
import com.xuehai.launcher.control.v2.utils.OtherUtils;
import com.xuehai.launcher.control.v2.utils.PersonChangeCallBack;
import com.xuehai.launcher.control.v2.utils.RelieveCallback;
import com.xuehai.launcher.control.v2.viewmodel.PackageListViewModel;
import com.xuehai.launcher.control.v2.viewmodel.StudentControlAppsViewModel;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.VMStore;
import com.xuehai.launcher.data.util.ext.ViewModelFactory;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0007J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020!H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/StudentControlAppsAct;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/control/v2/adapter/StudentControlAppsAdapter;", "getAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/StudentControlAppsAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "dataBinding", "Lcom/xuehai/launcher/control/databinding/StudentContolAppsActBinding;", "packageListViewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "getPackageListViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "packageListViewModel$delegate", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/StudentControlAppsViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/StudentControlAppsViewModel;", "viewModel$delegate", "getClassId", "", "getClassName", "", "getUserId", "getUserName", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "load", "isSowProgress", "", "onChangePersonControlStateEvent", "event", "Lcom/xuehai/launcher/control/event/ChangePersonControlStateEvent;", "statusBarColor", "", "useEventBus", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentControlAppsAct extends AbsActivity {
    public static final String CLASS_NAME = "class_name";

    public static final Companion INSTANCE = new Companion(null);
    public static final String USER_ID = "user_id";
    public static final String USER_NAME = "user_name";
    private static Long sClassId;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy adapter;
    private StudentContolAppsActBinding dataBinding;

    private final Lazy packageListViewModel;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J9\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/StudentControlAppsAct$Companion;", "", "()V", "CLASS_NAME", "", "USER_ID", "USER_NAME", "sClassId", "", "Ljava/lang/Long;", "open", "", "context", "Landroid/content/Context;", "classId", "className", "userId", "userName", "(Landroid/content/Context;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void open(Context context, long classId, String className, Long userId, String userName) {
            Intrinsics.checkNotNullParameter(context, "context");
            StudentControlAppsAct.sClassId = Long.valueOf(classId);
            Intent intent = new Intent(context, (Class<?>) StudentControlAppsAct.class);
            intent.putExtra("user_id", userId);
            intent.putExtra("user_name", userName);
            intent.putExtra("class_name", className);
            intent.addFlags(67108864);
            context.startActivity(intent);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PersonControlStateEnum.values().length];
            iArr[PersonControlStateEnum.PERSON_CLOSE.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public StudentControlAppsAct() {
        final VMStore vMStore;
        final StudentControlAppsAct studentControlAppsAct = this;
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
                return studentControlAppsAct;
            }
        }, Reflection.getOrCreateKotlinClass(StudentControlAppsViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = studentControlAppsAct.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = studentControlAppsAct.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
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
        vMStore.register(studentControlAppsAct);
        this.packageListViewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return studentControlAppsAct;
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
        this.adapter = LazyKt.lazy(new Function0<StudentControlAppsAdapter>() {
            @Override
            public final StudentControlAppsAdapter invoke() {
                return new StudentControlAppsAdapter(null, 0, 3, null);
            }
        });
    }

    private final StudentControlAppsAdapter getAdapter() {
        return (StudentControlAppsAdapter) this.adapter.getValue();
    }

    private final long getClassId() {
        Long l = sClassId;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private final String getClassName() {
        String stringExtra = getIntent().getStringExtra("class_name");
        return stringExtra == null ? "" : stringExtra;
    }

    private final PackageListViewModel getPackageListViewModel() {
        return (PackageListViewModel) this.packageListViewModel.getValue();
    }

    private final long getUserId() {
        return getIntent().getLongExtra("user_id", 0L);
    }

    private final String getUserName() {
        String stringExtra = getIntent().getStringExtra("user_name");
        return stringExtra == null ? "" : stringExtra;
    }

    private final StudentControlAppsViewModel getViewModel() {
        return (StudentControlAppsViewModel) this.viewModel.getValue();
    }

    private static final void m810init$lambda1$lambda0(StudentControlAppsAct studentControlAppsAct, View view) {
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        studentControlAppsAct.onBackPressed();
    }

    private static final void m811init$lambda10(StudentControlAppsAct studentControlAppsAct, List list) {
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        studentControlAppsAct.getAdapter().setAuthResponseInfo(list);
    }

    private static final void m812init$lambda11(StudentControlAppsAct studentControlAppsAct, String str) {
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        StudentContolAppsActBinding studentContolAppsActBinding = studentControlAppsAct.dataBinding;
        StudentContolAppsActBinding studentContolAppsActBinding2 = null;
        if (studentContolAppsActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding = null;
        }
        FrameLayout frameLayout = studentContolAppsActBinding.flCurfew;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "dataBinding.flCurfew");
        ViewExtKt.showView(frameLayout, true);
        StudentContolAppsActBinding studentContolAppsActBinding3 = studentControlAppsAct.dataBinding;
        if (studentContolAppsActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            studentContolAppsActBinding2 = studentContolAppsActBinding3;
        }
        studentContolAppsActBinding2.tvCurfewTime.setText(str);
    }

    private static final void m813init$lambda2(StudentControlAppsAct studentControlAppsAct) {
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        load$default(studentControlAppsAct, false, 1, null);
    }

    private static final void m814init$lambda4(StudentControlAppsAct studentControlAppsAct, StudentControlInfoEntity.UserAuthResponse userAuthResponse) {
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        StudentContolAppsActBinding studentContolAppsActBinding = studentControlAppsAct.dataBinding;
        if (studentContolAppsActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding = null;
        }
        FrameLayout frameLayout = studentContolAppsActBinding.flSchoolControl;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "dataBinding.flSchoolControl");
        ViewExtKt.showView(frameLayout, Boolean.valueOf(userAuthResponse != null));
    }

    private static final void m815init$lambda7(StudentControlAppsAct studentControlAppsAct, StudentControlInfoEntity.UserAuthResponse userAuthResponse) {
        Long personDisableUntil;
        Integer forceAll;
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        int iIntValue = (userAuthResponse == null || (forceAll = userAuthResponse.getForceAll()) == null) ? 0 : forceAll.intValue();
        long closeTemporaryTime$default = PersonControlStateEnum.Companion.getCloseTemporaryTime$default(PersonControlStateEnum.INSTANCE, Integer.valueOf(iIntValue), Long.valueOf((userAuthResponse == null || (personDisableUntil = userAuthResponse.getPersonDisableUntil()) == null) ? 0L : personDisableUntil.longValue()), 0L, false, 8, null);
        StudentContolAppsActBinding studentContolAppsActBinding = null;
        if (closeTemporaryTime$default <= 0) {
            PersonControlStateEnum enumByCode = PersonControlStateEnum.INSTANCE.getEnumByCode(Integer.valueOf(iIntValue));
            StudentContolAppsActBinding studentContolAppsActBinding2 = studentControlAppsAct.dataBinding;
            if (studentContolAppsActBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            } else {
                studentContolAppsActBinding = studentContolAppsActBinding2;
            }
            TextView textView = studentContolAppsActBinding.schoolControlPersion;
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), WhenMappings.$EnumSwitchMapping$0[enumByCode.ordinal()] == 1 ? R.color.red : R.color.black_opaque_80));
            textView.setText(enumByCode.getDec());
            return;
        }
        StudentContolAppsActBinding studentContolAppsActBinding3 = studentControlAppsAct.dataBinding;
        if (studentContolAppsActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            studentContolAppsActBinding = studentContolAppsActBinding3;
        }
        TextView textView2 = studentContolAppsActBinding.schoolControlPersion;
        textView2.setTextColor(ContextCompat.getColor(textView2.getContext(), R.color.black_opaque_80));
        textView2.setText("临时解禁至" + DateExtKt.toCloseTemporaryText(closeTemporaryTime$default));
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        ViewExtKt.showView(textView2, true);
    }

    private static final void m816init$lambda8(StudentControlAppsAct studentControlAppsAct, Boolean bool) {
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        StudentContolAppsActBinding studentContolAppsActBinding = studentControlAppsAct.dataBinding;
        if (studentContolAppsActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = studentContolAppsActBinding.refreshLayout;
        Intrinsics.checkNotNullExpressionValue(bool, "it");
        swipeRefreshLayout.setRefreshing(bool.booleanValue());
    }

    private static final void m817init$lambda9(StudentControlAppsAct studentControlAppsAct, List list) {
        Intrinsics.checkNotNullParameter(studentControlAppsAct, "this$0");
        studentControlAppsAct.getAdapter().setDataList(list);
    }

    private final void load(boolean isSowProgress) {
        if (isSowProgress) {
            getViewModel().showProgress("请求数据中");
        }
        getViewModel().loadData(getUserId());
    }

    static void load$default(StudentControlAppsAct studentControlAppsAct, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        studentControlAppsAct.load(z);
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.student_contol_apps_act);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.l….student_contol_apps_act)");
        StudentContolAppsActBinding studentContolAppsActBinding = (StudentContolAppsActBinding) contentView;
        this.dataBinding = studentContolAppsActBinding;
        if (studentContolAppsActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding = null;
        }
        StudentControlAppsAct studentControlAppsAct = this;
        studentContolAppsActBinding.setLifecycleOwner(studentControlAppsAct);
        StudentContolAppsActBinding studentContolAppsActBinding2 = this.dataBinding;
        if (studentContolAppsActBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding2 = null;
        }
        studentContolAppsActBinding2.setViewModel(getViewModel());
        StudentContolAppsActBinding studentContolAppsActBinding3 = this.dataBinding;
        if (studentContolAppsActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding3 = null;
        }
        Toolbar toolbar = studentContolAppsActBinding3.toolbar;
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
        toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                StudentControlAppsAct.m810init$lambda1$lambda0(this.f$0, view);
            }
        });
        StudentContolAppsActBinding studentContolAppsActBinding4 = this.dataBinding;
        if (studentContolAppsActBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding4 = null;
        }
        studentContolAppsActBinding4.refreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public final void onRefresh() {
                StudentControlAppsAct.m813init$lambda2(this.f$0);
            }
        });
        StudentContolAppsActBinding studentContolAppsActBinding5 = this.dataBinding;
        if (studentContolAppsActBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding5 = null;
        }
        RecyclerView recyclerView = studentContolAppsActBinding5.studentControlAppsRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(getAdapter());
        getViewModel().getCampusModeUserAuth().observe(studentControlAppsAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentControlAppsAct.m814init$lambda4(this.f$0, (StudentControlInfoEntity.UserAuthResponse) obj);
            }
        });
        getViewModel().getChangePersonSchoolControlState().observe(studentControlAppsAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentControlAppsAct.m815init$lambda7(this.f$0, (StudentControlInfoEntity.UserAuthResponse) obj);
            }
        });
        StudentContolAppsActBinding studentContolAppsActBinding6 = this.dataBinding;
        if (studentContolAppsActBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding6 = null;
        }
        FrameLayout frameLayout = studentContolAppsActBinding6.flSchoolControl;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "dataBinding.flSchoolControl");
        ViewExtKt.onClick(frameLayout, new Function1<View, Unit>() {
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
                PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(StudentControlAppsAct.this.getPackageListViewModel().getPageInfo());
                if (packageListInfoEntity == null) {
                    return;
                }
                PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
                if (!(teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getSchoolModeSwitchEnabled(), (Object) true) : false)) {
                    StudentControlAppsAct.this.showToast("暂无权限");
                    return;
                }
                OtherUtils otherUtils = OtherUtils.INSTANCE;
                StudentControlAppsAct studentControlAppsAct2 = StudentControlAppsAct.this;
                StudentControlAppsAct studentControlAppsAct3 = studentControlAppsAct2;
                StudentContolAppsActBinding studentContolAppsActBinding7 = studentControlAppsAct2.dataBinding;
                if (studentContolAppsActBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
                    studentContolAppsActBinding7 = null;
                }
                SwipeRefreshLayout swipeRefreshLayout = studentContolAppsActBinding7.refreshLayout;
                final StudentControlAppsAct studentControlAppsAct4 = StudentControlAppsAct.this;
                otherUtils.singlePersonControlPopWindow(studentControlAppsAct3, swipeRefreshLayout, new PersonChangeCallBack() {
                    @Override
                    public void changePersonState(int forceAll) {
                        if (forceAll != PersonControlStateEnum.PERSON_CLOSE_TEMPORARY.getCode()) {
                            StudentControlAppsViewModel.requestChangePersonSchoolControlState$default(studentControlAppsAct4.getViewModel(), studentControlAppsAct4.getUserId(), forceAll, null, 4, null);
                            return;
                        }
                        OtherUtils otherUtils2 = OtherUtils.INSTANCE;
                        final StudentControlAppsAct studentControlAppsAct5 = studentControlAppsAct4;
                        otherUtils2.showPauseSelectTimeDialog(studentControlAppsAct5, "", new RelieveCallback() {
                            @Override
                            public void switchStateCallback(String packageName, ControlStatus status, Long disableUntil) {
                                Intrinsics.checkNotNullParameter(packageName, "packageName");
                                Intrinsics.checkNotNullParameter(status, "status");
                                studentControlAppsAct5.getViewModel().requestChangePersonSchoolControlState(studentControlAppsAct5.getUserId(), PersonControlStateEnum.PERSON_OBEY.getCode(), disableUntil);
                            }
                        });
                    }
                });
            }
        });
        StudentContolAppsActBinding studentContolAppsActBinding7 = this.dataBinding;
        if (studentContolAppsActBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding7 = null;
        }
        FrameLayout frameLayout2 = studentContolAppsActBinding7.flCurfew;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "dataBinding.flCurfew");
        ViewExtKt.onClick(frameLayout2, new Function1<View, Unit>() {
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
                CurfewTimeActivity.Companion companion = CurfewTimeActivity.INSTANCE;
                StudentControlAppsAct studentControlAppsAct2 = StudentControlAppsAct.this;
                companion.start(studentControlAppsAct2, studentControlAppsAct2.getUserId());
            }
        });
        StudentContolAppsActBinding studentContolAppsActBinding8 = this.dataBinding;
        if (studentContolAppsActBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding8 = null;
        }
        TextView textView = studentContolAppsActBinding8.tvViewOperationRecords;
        Intrinsics.checkNotNullExpressionValue(textView, "dataBinding.tvViewOperationRecords");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                ControlModifyRecordAct.Companion companion = ControlModifyRecordAct.INSTANCE;
                StudentControlAppsAct studentControlAppsAct2 = StudentControlAppsAct.this;
                companion.startActivity(studentControlAppsAct2, studentControlAppsAct2.getClassId(), (28 & 4) != 0 ? null : Long.valueOf(StudentControlAppsAct.this.getUserId()), (28 & 8) != 0 ? null : StudentControlAppsAct.this.getUserName(), (28 & 16) != 0 ? null : null);
            }
        });
        getViewModel().getDragLoading().observe(studentControlAppsAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentControlAppsAct.m816init$lambda8(this.f$0, (Boolean) obj);
            }
        });
        getViewModel().getAppsData().observe(studentControlAppsAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentControlAppsAct.m817init$lambda9(this.f$0, (List) obj);
            }
        });
        getViewModel().getUserAuthResponsesData().observe(studentControlAppsAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentControlAppsAct.m811init$lambda10(this.f$0, (List) obj);
            }
        });
        getViewModel().getCurfewData().observe(studentControlAppsAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentControlAppsAct.m812init$lambda11(this.f$0, (String) obj);
            }
        });
        String str = getClassName() + "  |  " + getUserName();
        StudentContolAppsActBinding studentContolAppsActBinding9 = this.dataBinding;
        if (studentContolAppsActBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            studentContolAppsActBinding9 = null;
        }
        studentContolAppsActBinding9.tvTitle.setText(str);
        getAdapter().setClickAppItem(new Function3<View, IData, Integer, Unit>() {
            {
                super(3);
            }

            @Override
            public Unit invoke(View view, IData iData, Integer num) {
                invoke(view, iData, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(View view, IData iData, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(iData, "value");
                PersonAppControlDetailAct.Companion companion = PersonAppControlDetailAct.INSTANCE;
                StudentControlAppsAct studentControlAppsAct2 = StudentControlAppsAct.this;
                companion.startPersonAppControlDetail(studentControlAppsAct2, studentControlAppsAct2.getUserId(), StudentControlAppsAct.this.getUserName(), iData.getDataPackName(), StudentControlAppsAct.this.getClassId(), StudentControlAppsAct.this.getClassName(), iData.getDataAppName());
            }
        });
        load$default(this, false, 1, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangePersonControlStateEvent(ChangePersonControlStateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        load(false);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }

    @Override
    public boolean useEventBus() {
        return true;
    }
}
