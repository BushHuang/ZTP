package com.xuehai.launcher.control.v2.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.StudentListAdapter;
import com.xuehai.launcher.control.v2.ui.SearchStudentAct;
import com.xuehai.launcher.control.v2.ui.StudentBatchControlListAct;
import com.xuehai.launcher.control.v2.ui.StudentControlAppsAct;
import com.xuehai.launcher.control.v2.utils.StudentInfoCacheUtils;
import com.xuehai.launcher.control.v2.viewmodel.StudentListViewModel;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListControlFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "adapter", "Lcom/xuehai/launcher/control/v2/adapter/StudentListAdapter;", "llEmpty", "Landroid/widget/LinearLayout;", "llSearch", "rootView", "Landroid/view/View;", "rvStudent", "Landroidx/recyclerview/widget/RecyclerView;", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/StudentListViewModel;", "dealIntent", "", "initData", "initEvent", "initObserve", "initView", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "showEmptyView", "isEmpty", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentListControlFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private StudentListAdapter adapter;
    private LinearLayout llEmpty;
    private LinearLayout llSearch;
    private View rootView;
    private RecyclerView rvStudent;
    private StudentListViewModel viewModel;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListControlFragment$Companion;", "", "()V", "newInstance", "Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListControlFragment;", "classId", "", "className", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StudentListControlFragment newInstance(long classId, String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            Bundle bundle = new Bundle();
            StudentListControlFragment studentListControlFragment = new StudentListControlFragment();
            bundle.putLong("classId", classId);
            bundle.putString("className", className);
            studentListControlFragment.setArguments(bundle);
            return studentListControlFragment;
        }
    }

    private final void dealIntent() {
        StudentListViewModel studentListViewModel = this.viewModel;
        if (studentListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            studentListViewModel = null;
        }
        Bundle arguments = getArguments();
        studentListViewModel.setClassId(arguments != null ? Long.valueOf(arguments.getLong("classId")) : null);
        StudentListViewModel studentListViewModel2 = this.viewModel;
        if (studentListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            studentListViewModel2 = null;
        }
        Bundle arguments2 = getArguments();
        studentListViewModel2.setClassName(arguments2 != null ? arguments2.getString("className") : null);
    }

    private final void initData() {
        StudentListViewModel studentListViewModel = this.viewModel;
        if (studentListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            studentListViewModel = null;
        }
        studentListViewModel.loadStudentInfo();
    }

    private final void initEvent() {
        StudentListAdapter studentListAdapter = this.adapter;
        if (studentListAdapter != null) {
            studentListAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(View view, Object obj, int i) {
                    StudentListControlFragment.m843initEvent$lambda2(this.f$0, view, (StudentSimpleInfo) obj, i);
                }
            });
        }
        LinearLayout linearLayout = this.llSearch;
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
                    StudentListViewModel studentListViewModel = StudentListControlFragment.this.viewModel;
                    StudentListViewModel studentListViewModel2 = null;
                    if (studentListViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        studentListViewModel = null;
                    }
                    List<StudentSimpleInfo> list = (List) LiveDataExtKt.get(studentListViewModel.getStudentData());
                    List<StudentSimpleInfo> list2 = list;
                    if (list2 == null || list2.isEmpty()) {
                        StudentListControlFragment.this.showToast("当前暂无学生数据，无需搜索");
                        return;
                    }
                    StudentInfoCacheUtils.INSTANCE.getInstance().clear();
                    StudentInfoCacheUtils companion = StudentInfoCacheUtils.INSTANCE.getInstance();
                    StudentListViewModel studentListViewModel3 = StudentListControlFragment.this.viewModel;
                    if (studentListViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        studentListViewModel3 = null;
                    }
                    Long classId = studentListViewModel3.getClassId();
                    StudentListViewModel studentListViewModel4 = StudentListControlFragment.this.viewModel;
                    if (studentListViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        studentListViewModel2 = studentListViewModel4;
                    }
                    companion.putValue(list, classId, studentListViewModel2.getClassName());
                    Context context = StudentListControlFragment.this.getContext();
                    if (context != null) {
                        SearchStudentAct.INSTANCE.startActivity(context, 0);
                    }
                }
            });
        }
    }

    private static final void m843initEvent$lambda2(StudentListControlFragment studentListControlFragment, View view, StudentSimpleInfo studentSimpleInfo, int i) {
        Intrinsics.checkNotNullParameter(studentListControlFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(studentSimpleInfo, "value");
        FragmentActivity activity = studentListControlFragment.getActivity();
        if (activity != null) {
            StudentControlAppsAct.Companion companion = StudentControlAppsAct.INSTANCE;
            FragmentActivity fragmentActivity = activity;
            StudentListViewModel studentListViewModel = studentListControlFragment.viewModel;
            StudentListViewModel studentListViewModel2 = null;
            if (studentListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                studentListViewModel = null;
            }
            Long classId = studentListViewModel.getClassId();
            long jLongValue = classId != null ? classId.longValue() : 0L;
            StudentListViewModel studentListViewModel3 = studentListControlFragment.viewModel;
            if (studentListViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                studentListViewModel2 = studentListViewModel3;
            }
            companion.open(fragmentActivity, jLongValue, studentListViewModel2.getClassName(), studentSimpleInfo.getId(), studentSimpleInfo.getName());
        }
    }

    private final void initObserve() {
        StudentListViewModel studentListViewModel = this.viewModel;
        if (studentListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            studentListViewModel = null;
        }
        studentListViewModel.getStudentData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentListControlFragment.m844initObserve$lambda0(this.f$0, (List) obj);
            }
        });
    }

    private static final void m844initObserve$lambda0(StudentListControlFragment studentListControlFragment, List list) {
        Intrinsics.checkNotNullParameter(studentListControlFragment, "this$0");
        List list2 = list;
        studentListControlFragment.showEmptyView(list2 == null || list2.isEmpty());
        StudentListAdapter studentListAdapter = studentListControlFragment.adapter;
        if (studentListAdapter != null) {
            studentListAdapter.setDataList(list2);
        }
    }

    private final void initView() {
        TextView textView;
        View view = this.rootView;
        this.rvStudent = view != null ? (RecyclerView) view.findViewById(R.id.rvStudent) : null;
        View view2 = this.rootView;
        this.llEmpty = view2 != null ? (LinearLayout) view2.findViewById(R.id.llEmpty) : null;
        View view3 = this.rootView;
        this.llSearch = view3 != null ? (LinearLayout) view3.findViewById(R.id.ll_search) : null;
        RecyclerView recyclerView = this.rvStudent;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        StudentListAdapter studentListAdapter = new StudentListAdapter(getActivity(), null);
        this.adapter = studentListAdapter;
        RecyclerView recyclerView2 = this.rvStudent;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(studentListAdapter);
        }
        showEmptyView(false);
        View view4 = this.rootView;
        if (view4 == null || (textView = (TextView) view4.findViewById(R.id.tvReview)) == null) {
            return;
        }
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view5) {
                invoke2(view5);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view5) {
                Intrinsics.checkNotNullParameter(view5, "it");
                StudentBatchControlListAct.Companion companion = StudentBatchControlListAct.INSTANCE;
                Context contextRequireContext = StudentListControlFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                StudentListViewModel studentListViewModel = StudentListControlFragment.this.viewModel;
                if (studentListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    studentListViewModel = null;
                }
                Long classId = studentListViewModel.getClassId();
                companion.startToStuBatchControlList(contextRequireContext, Long.valueOf(classId != null ? classId.longValue() : 0L));
            }
        });
    }

    private final void showEmptyView(boolean isEmpty) {
        LinearLayout linearLayout = this.llEmpty;
        if (linearLayout != null) {
            ViewExtKt.showView(linearLayout, Boolean.valueOf(isEmpty));
        }
        RecyclerView recyclerView = this.rvStudent;
        if (recyclerView != null) {
            ViewExtKt.showView(recyclerView, Boolean.valueOf(!isEmpty));
        }
    }

    static void showEmptyView$default(StudentListControlFragment studentListControlFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        studentListControlFragment.showEmptyView(z);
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
        if (this.rootView == null) {
            this.viewModel = (StudentListViewModel) ViewModelFactoryKt.obtainFragViewModel(this, StudentListViewModel.class);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            StudentListViewModel studentListViewModel = this.viewModel;
            if (studentListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                studentListViewModel = null;
            }
            ViewModelFactoryKt.initAbsViewModel(fragmentActivityRequireActivity, studentListViewModel);
            this.rootView = inflater.inflate(R.layout.fragment_student_list_control, container, false);
            dealIntent();
            initView();
            initEvent();
            initObserve();
            initData();
        }
        return this.rootView;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
