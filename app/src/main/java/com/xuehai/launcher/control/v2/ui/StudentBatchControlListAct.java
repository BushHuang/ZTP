package com.xuehai.launcher.control.v2.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.databinding.ActStudentBatchControlListLayoutBinding;
import com.xuehai.launcher.control.event.ChangePersonControlStateEvent;
import com.xuehai.launcher.control.v2.adapter.StudentBatchControlTabAdapter;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.data.StuBatchControlTabBean;
import com.xuehai.launcher.control.v2.ui.fragment.StudentListBatchControlFragment;
import com.xuehai.launcher.control.v2.viewmodel.StudentBatchControlViewModel;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0007JS\u0010\u001d\u001aM\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b($\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020&0%¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00120\u001eH\u0002J\u0012\u0010(\u001a\u00020\u00122\b\b\u0002\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020#H\u0014J\b\u0010,\u001a\u00020*H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006."}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/StudentBatchControlListAct;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "dataBinding", "Lcom/xuehai/launcher/control/databinding/ActStudentBatchControlListLayoutBinding;", "personCloseFragment", "Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListBatchControlFragment;", "personCloseTemporaryFragment", "personOpenFragment", "tabAdapter", "Lcom/xuehai/launcher/control/v2/adapter/StudentBatchControlTabAdapter;", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/StudentBatchControlViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/StudentBatchControlViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "initEvent", "initIntentParams", "initObserve", "initTab", "onChangePersonControlStateEvent", "event", "Lcom/xuehai/launcher/control/event/ChangePersonControlStateEvent;", "onChangeState", "Lkotlin/Function3;", "Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "Lkotlin/ParameterName;", "name", "tabListState", "", "authStatus", "", "", "studentIds", "onRefresh", "showLoading", "", "statusBarColor", "useEventBus", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentBatchControlListAct extends AbsActivity {

    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_CLASS_ID = "KeyClassId";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ActStudentBatchControlListLayoutBinding dataBinding;
    private StudentListBatchControlFragment personCloseFragment;
    private StudentListBatchControlFragment personCloseTemporaryFragment;
    private StudentListBatchControlFragment personOpenFragment;
    private StudentBatchControlTabAdapter tabAdapter;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/StudentBatchControlListAct$Companion;", "", "()V", "KEY_CLASS_ID", "", "startToStuBatchControlList", "", "context", "Landroid/content/Context;", "classId", "", "(Landroid/content/Context;Ljava/lang/Long;)V", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void startToStuBatchControlList(Context context, Long classId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) StudentBatchControlListAct.class);
            intent.putExtra("KeyClassId", classId != null ? classId.longValue() : 0L);
            context.startActivity(intent);
        }
    }

    public StudentBatchControlListAct() {
        final StudentBatchControlListAct studentBatchControlListAct = this;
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
                return studentBatchControlListAct;
            }
        }, Reflection.getOrCreateKotlinClass(StudentBatchControlViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = studentBatchControlListAct.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = studentBatchControlListAct.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
    }

    private final StudentBatchControlViewModel getViewModel() {
        return (StudentBatchControlViewModel) this.viewModel.getValue();
    }

    private static final void m805init$lambda1$lambda0(StudentBatchControlListAct studentBatchControlListAct, View view) {
        Intrinsics.checkNotNullParameter(studentBatchControlListAct, "this$0");
        studentBatchControlListAct.onBackPressed();
    }

    private final void initData() {
        onRefresh$default(this, false, 1, null);
    }

    private final void initEvent() {
    }

    private final void initIntentParams() {
        getViewModel().setClassId(Long.valueOf(getIntent().getLongExtra("KeyClassId", 0L)));
    }

    private final void initObserve() {
        StudentBatchControlListAct studentBatchControlListAct = this;
        getViewModel().getControlList().observe(studentBatchControlListAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentBatchControlListAct.m806initObserve$lambda6(this.f$0, (List) obj);
            }
        });
        getViewModel().getDisabledList().observe(studentBatchControlListAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentBatchControlListAct.m807initObserve$lambda7(this.f$0, (List) obj);
            }
        });
        getViewModel().getTemporaryDisabledList().observe(studentBatchControlListAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentBatchControlListAct.m808initObserve$lambda8(this.f$0, (List) obj);
            }
        });
    }

    private static final void m806initObserve$lambda6(StudentBatchControlListAct studentBatchControlListAct, List list) {
        Intrinsics.checkNotNullParameter(studentBatchControlListAct, "this$0");
        StudentListBatchControlFragment studentListBatchControlFragment = studentBatchControlListAct.personOpenFragment;
        if (studentListBatchControlFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personOpenFragment");
            studentListBatchControlFragment = null;
        }
        studentListBatchControlFragment.setStudentAuthWarpData(list);
    }

    private static final void m807initObserve$lambda7(StudentBatchControlListAct studentBatchControlListAct, List list) {
        Intrinsics.checkNotNullParameter(studentBatchControlListAct, "this$0");
        StudentListBatchControlFragment studentListBatchControlFragment = studentBatchControlListAct.personCloseFragment;
        if (studentListBatchControlFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personCloseFragment");
            studentListBatchControlFragment = null;
        }
        studentListBatchControlFragment.setStudentAuthWarpData(list);
    }

    private static final void m808initObserve$lambda8(StudentBatchControlListAct studentBatchControlListAct, List list) {
        Intrinsics.checkNotNullParameter(studentBatchControlListAct, "this$0");
        StudentListBatchControlFragment studentListBatchControlFragment = studentBatchControlListAct.personCloseTemporaryFragment;
        if (studentListBatchControlFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personCloseTemporaryFragment");
            studentListBatchControlFragment = null;
        }
        studentListBatchControlFragment.setStudentAuthWarpData(list);
    }

    private final void initTab() throws Resources.NotFoundException {
        this.personCloseFragment = StudentListBatchControlFragment.INSTANCE.newInstance(PersonControlStateEnum.PERSON_CLOSE.getCode(), new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                StudentBatchControlListAct.this.onRefresh(false);
            }
        }, onChangeState());
        ArrayList arrayList = new ArrayList();
        StudentListBatchControlFragment studentListBatchControlFragment = this.personCloseFragment;
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding = null;
        if (studentListBatchControlFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personCloseFragment");
            studentListBatchControlFragment = null;
        }
        arrayList.add(new StuBatchControlTabBean("单独解除", studentListBatchControlFragment));
        StudentListBatchControlFragment studentListBatchControlFragmentNewInstance = StudentListBatchControlFragment.INSTANCE.newInstance(PersonControlStateEnum.PERSON_CLOSE_TEMPORARY.getCode(), new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                StudentBatchControlListAct.this.onRefresh(false);
            }
        }, onChangeState());
        this.personCloseTemporaryFragment = studentListBatchControlFragmentNewInstance;
        if (studentListBatchControlFragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personCloseTemporaryFragment");
            studentListBatchControlFragmentNewInstance = null;
        }
        arrayList.add(new StuBatchControlTabBean("临时解除", studentListBatchControlFragmentNewInstance));
        StudentListBatchControlFragment studentListBatchControlFragmentNewInstance2 = StudentListBatchControlFragment.INSTANCE.newInstance(PersonControlStateEnum.PERSON_OPEN.getCode(), new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                StudentBatchControlListAct.this.onRefresh(false);
            }
        }, onChangeState());
        this.personOpenFragment = studentListBatchControlFragmentNewInstance2;
        if (studentListBatchControlFragmentNewInstance2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personOpenFragment");
            studentListBatchControlFragmentNewInstance2 = null;
        }
        arrayList.add(new StuBatchControlTabBean("单独管控", studentListBatchControlFragmentNewInstance2));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        StudentBatchControlTabAdapter studentBatchControlTabAdapter = new StudentBatchControlTabAdapter(supportFragmentManager, arrayList);
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding2 = this.dataBinding;
        if (actStudentBatchControlListLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            actStudentBatchControlListLayoutBinding2 = null;
        }
        actStudentBatchControlListLayoutBinding2.viewPager.setOverScrollMode(2);
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding3 = this.dataBinding;
        if (actStudentBatchControlListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            actStudentBatchControlListLayoutBinding3 = null;
        }
        actStudentBatchControlListLayoutBinding3.viewPager.setOffscreenPageLimit(arrayList.size());
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding4 = this.dataBinding;
        if (actStudentBatchControlListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            actStudentBatchControlListLayoutBinding4 = null;
        }
        actStudentBatchControlListLayoutBinding4.viewPager.setAdapter(studentBatchControlTabAdapter);
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding5 = this.dataBinding;
        if (actStudentBatchControlListLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            actStudentBatchControlListLayoutBinding5 = null;
        }
        SmartTabLayout smartTabLayout = actStudentBatchControlListLayoutBinding5.appTab;
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding6 = this.dataBinding;
        if (actStudentBatchControlListLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            actStudentBatchControlListLayoutBinding = actStudentBatchControlListLayoutBinding6;
        }
        smartTabLayout.setViewPager(actStudentBatchControlListLayoutBinding.viewPager);
        this.tabAdapter = studentBatchControlTabAdapter;
    }

    private final Function3<PersonControlStateEnum, Integer, List<Long>, Unit> onChangeState() {
        return (Function3) new Function3<PersonControlStateEnum, Integer, List<? extends Long>, Unit>() {
            {
                super(3);
            }

            @Override
            public Unit invoke(PersonControlStateEnum personControlStateEnum, Integer num, List<? extends Long> list) {
                invoke(personControlStateEnum, num.intValue(), (List<Long>) list);
                return Unit.INSTANCE;
            }

            public final void invoke(PersonControlStateEnum personControlStateEnum, int i, List<Long> list) {
                Intrinsics.checkNotNullParameter(personControlStateEnum, "tabListState");
                Intrinsics.checkNotNullParameter(list, "studentIds");
                StudentBatchControlListAct.this.getViewModel().onBatchStudentAuthControl(i, list);
            }
        };
    }

    private final void onRefresh(boolean showLoading) {
        getViewModel().loadStudentInfo(showLoading);
    }

    static void onRefresh$default(StudentBatchControlListAct studentBatchControlListAct, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        studentBatchControlListAct.onRefresh(z);
    }

    @JvmStatic
    public static final void startToStuBatchControlList(Context context, Long l) {
        INSTANCE.startToStuBatchControlList(context, l);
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
    public void init(Bundle savedInstanceState) throws Resources.NotFoundException {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.act_student_batch_control_list_layout);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.l…atch_control_list_layout)");
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding = (ActStudentBatchControlListLayoutBinding) contentView;
        this.dataBinding = actStudentBatchControlListLayoutBinding;
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding2 = null;
        if (actStudentBatchControlListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            actStudentBatchControlListLayoutBinding = null;
        }
        actStudentBatchControlListLayoutBinding.setLifecycleOwner(this);
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding3 = this.dataBinding;
        if (actStudentBatchControlListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            actStudentBatchControlListLayoutBinding3 = null;
        }
        actStudentBatchControlListLayoutBinding3.setViewModel(getViewModel());
        initIntentParams();
        ActStudentBatchControlListLayoutBinding actStudentBatchControlListLayoutBinding4 = this.dataBinding;
        if (actStudentBatchControlListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            actStudentBatchControlListLayoutBinding2 = actStudentBatchControlListLayoutBinding4;
        }
        Toolbar toolbar = actStudentBatchControlListLayoutBinding2.toolbar;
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
                StudentBatchControlListAct.m805init$lambda1$lambda0(this.f$0, view);
            }
        });
        initEvent();
        initObserve();
        initTab();
        initData();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangePersonControlStateEvent(ChangePersonControlStateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onRefresh(false);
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
