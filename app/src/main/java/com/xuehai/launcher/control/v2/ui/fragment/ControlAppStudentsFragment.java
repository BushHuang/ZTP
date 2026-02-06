package com.xuehai.launcher.control.v2.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.databinding.ControlAppStudentsFragmentBinding;
import com.xuehai.launcher.control.v2.adapter.AppStudentUseTimeAdapter;
import com.xuehai.launcher.control.v2.ui.PersonAppControlDetailAct;
import com.xuehai.launcher.control.v2.ui.SearchStudentAct;
import com.xuehai.launcher.control.v2.utils.StudentInfoCacheUtils;
import com.xuehai.launcher.control.v2.viewmodel.ControlAppStudentsViewModel;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001a\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/ControlAppStudentsFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "adapter", "Lcom/xuehai/launcher/control/v2/adapter/AppStudentUseTimeAdapter;", "getAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/AppStudentUseTimeAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "appName", "", "classId", "", "Ljava/lang/Long;", "className", "dataBinding", "Lcom/xuehai/launcher/control/databinding/ControlAppStudentsFragmentBinding;", "packageId", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/ControlAppStudentsViewModel;", "getViewModel", "()Lcom/xuehai/launcher/control/v2/viewmodel/ControlAppStudentsViewModel;", "viewModel$delegate", "dealIntent", "", "initData", "initEvent", "initObserve", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlAppStudentsFragment extends AbsFragment {
    public static final String APP_NAME = "app_name";
    public static final String CLASS_ID = "class_id";
    public static final String CLASS_NAME = "class_name";

    public static final Companion INSTANCE = new Companion(null);
    public static final String PACKAGE_ID = "package_id";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy adapter = LazyKt.lazy(new Function0<AppStudentUseTimeAdapter>() {
        {
            super(0);
        }

        @Override
        public final AppStudentUseTimeAdapter invoke() {
            Context contextRequireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            return new AppStudentUseTimeAdapter(contextRequireContext, null);
        }
    });
    private String appName;
    private Long classId;
    private String className;
    private ControlAppStudentsFragmentBinding dataBinding;
    private String packageId;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/ControlAppStudentsFragment$Companion;", "", "()V", "APP_NAME", "", "CLASS_ID", "CLASS_NAME", "PACKAGE_ID", "newInstance", "Lcom/xuehai/launcher/control/v2/ui/fragment/ControlAppStudentsFragment;", "classID", "", "packageId", "className", "appName", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ControlAppStudentsFragment newInstance(long classID, String packageId, String className, String appName) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(appName, "appName");
            Bundle bundle = new Bundle();
            bundle.putLong("class_id", classID);
            bundle.putString("package_id", packageId);
            bundle.putString("class_name", className);
            bundle.putString("app_name", appName);
            ControlAppStudentsFragment controlAppStudentsFragment = new ControlAppStudentsFragment();
            controlAppStudentsFragment.setArguments(bundle);
            return controlAppStudentsFragment;
        }
    }

    public ControlAppStudentsFragment() {
        final ControlAppStudentsFragment controlAppStudentsFragment = this;
        this.viewModel = FragmentExtKt.createMyViewModelLazy(controlAppStudentsFragment, new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return controlAppStudentsFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(ControlAppStudentsViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = controlAppStudentsFragment.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "this.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        });
    }

    private final void dealIntent() {
        Bundle arguments = getArguments();
        this.classId = arguments != null ? Long.valueOf(arguments.getLong("class_id")) : null;
        Bundle arguments2 = getArguments();
        this.packageId = arguments2 != null ? arguments2.getString("package_id") : null;
        Bundle arguments3 = getArguments();
        this.appName = arguments3 != null ? arguments3.getString("app_name") : null;
        Bundle arguments4 = getArguments();
        this.className = arguments4 != null ? arguments4.getString("class_name") : null;
    }

    private final AppStudentUseTimeAdapter getAdapter() {
        return (AppStudentUseTimeAdapter) this.adapter.getValue();
    }

    private final ControlAppStudentsViewModel getViewModel() {
        return (ControlAppStudentsViewModel) this.viewModel.getValue();
    }

    private final void initData() {
        ControlAppStudentsViewModel viewModel = getViewModel();
        Long l = this.classId;
        long jLongValue = l != null ? l.longValue() : 0L;
        String str = this.packageId;
        if (str == null) {
            str = "";
        }
        viewModel.requestStudentUseTime(jLongValue, str);
    }

    private final void initEvent() {
        getAdapter().setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(View view, Object obj, int i) {
                ControlAppStudentsFragment.m827initEvent$lambda3(this.f$0, view, (StudentControlInfoEntity) obj, i);
            }
        });
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBinding = this.dataBinding;
        if (controlAppStudentsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlAppStudentsFragmentBinding = null;
        }
        LinearLayout linearLayout = controlAppStudentsFragmentBinding.llSearch;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "dataBinding.llSearch");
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
                List<StudentControlInfoEntity> list = (List) LiveDataExtKt.get(ControlAppStudentsFragment.this.getViewModel().getStudentUseTimeInfo());
                List<StudentControlInfoEntity> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    ControlAppStudentsFragment.this.showToast("当前没有数据");
                    return;
                }
                StudentInfoCacheUtils.INSTANCE.getInstance().clear();
                StudentInfoCacheUtils.INSTANCE.getInstance().putTimeValue(list, ControlAppStudentsFragment.this.classId, ControlAppStudentsFragment.this.className, ControlAppStudentsFragment.this.appName, ControlAppStudentsFragment.this.packageId);
                Context context = ControlAppStudentsFragment.this.getContext();
                if (context != null) {
                    SearchStudentAct.INSTANCE.startActivity(context, 1);
                }
            }
        });
    }

    private static final void m827initEvent$lambda3(ControlAppStudentsFragment controlAppStudentsFragment, View view, StudentControlInfoEntity studentControlInfoEntity, int i) {
        Intrinsics.checkNotNullParameter(controlAppStudentsFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(studentControlInfoEntity, "value");
        Context context = controlAppStudentsFragment.getContext();
        if (context != null) {
            PersonAppControlDetailAct.Companion companion = PersonAppControlDetailAct.INSTANCE;
            Long userId = studentControlInfoEntity.getUserId();
            long jLongValue = userId != null ? userId.longValue() : 0L;
            String userName = studentControlInfoEntity.getUserName();
            if (userName == null) {
                userName = "";
            }
            String str = controlAppStudentsFragment.packageId;
            if (str == null) {
                str = "";
            }
            Long l = controlAppStudentsFragment.classId;
            long jLongValue2 = l != null ? l.longValue() : 0L;
            String str2 = controlAppStudentsFragment.className;
            String str3 = str2 == null ? "" : str2;
            String str4 = controlAppStudentsFragment.appName;
            companion.startPersonAppControlDetail(context, jLongValue, userName, str, jLongValue2, str3, str4 == null ? "" : str4);
        }
    }

    private final void initObserve() {
        getViewModel().getStudentUseTimeInfo().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlAppStudentsFragment.m828initObserve$lambda4(this.f$0, (List) obj);
            }
        });
    }

    private static final void m828initObserve$lambda4(ControlAppStudentsFragment controlAppStudentsFragment, List list) {
        Intrinsics.checkNotNullParameter(controlAppStudentsFragment, "this$0");
        controlAppStudentsFragment.getAdapter().setDataList(list);
    }

    private final void initView() {
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBinding = this.dataBinding;
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBinding2 = null;
        if (controlAppStudentsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlAppStudentsFragmentBinding = null;
        }
        controlAppStudentsFragmentBinding.refreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public final void onRefresh() {
                ControlAppStudentsFragment.m829initView$lambda0(this.f$0);
            }
        });
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBinding3 = this.dataBinding;
        if (controlAppStudentsFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlAppStudentsFragmentBinding2 = controlAppStudentsFragmentBinding3;
        }
        RecyclerView recyclerView = controlAppStudentsFragmentBinding2.rvStudent;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(getAdapter());
    }

    private static final void m829initView$lambda0(ControlAppStudentsFragment controlAppStudentsFragment) {
        Intrinsics.checkNotNullParameter(controlAppStudentsFragment, "this$0");
        controlAppStudentsFragment.initData();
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBindingInflate = ControlAppStudentsFragmentBinding.inflate(getLayoutInflater(), container, false);
        Intrinsics.checkNotNullExpressionValue(controlAppStudentsFragmentBindingInflate, "inflate(layoutInflater, container, false)");
        this.dataBinding = controlAppStudentsFragmentBindingInflate;
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBinding = null;
        if (controlAppStudentsFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlAppStudentsFragmentBindingInflate = null;
        }
        controlAppStudentsFragmentBindingInflate.setLifecycleOwner(getViewLifecycleOwner());
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBinding2 = this.dataBinding;
        if (controlAppStudentsFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            controlAppStudentsFragmentBinding2 = null;
        }
        controlAppStudentsFragmentBinding2.setViewModel(getViewModel());
        ControlAppStudentsFragmentBinding controlAppStudentsFragmentBinding3 = this.dataBinding;
        if (controlAppStudentsFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            controlAppStudentsFragmentBinding = controlAppStudentsFragmentBinding3;
        }
        View root = controlAppStudentsFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "dataBinding.root");
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        dealIntent();
        initView();
        initEvent();
        initObserve();
        initData();
    }
}
