package com.xuehai.launcher.control.v2.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.SearchStudentEntity;
import com.xuehai.launcher.common.data.entity.StudentAuthDto;
import com.xuehai.launcher.common.ext.ToastExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.StudentListBatchControlAdapter;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.data.StudentAuthWarp;
import com.xuehai.launcher.control.v2.ui.SearchStudentAct;
import com.xuehai.launcher.control.v2.ui.StudentControlAppsAct;
import com.xuehai.launcher.control.v2.utils.StudentInfoCacheUtils;
import com.xuehai.launcher.control.v2.viewmodel.StudentListBatchControlViewModel;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 F2\u00020\u0001:\u0001FB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010+\u001a\u00020\u000eH\u0002J\b\u0010,\u001a\u00020\u000eH\u0002J\b\u0010-\u001a\u00020\u000eH\u0002J\b\u0010.\u001a\u00020\u000eH\u0002J\b\u0010/\u001a\u00020\u000eH\u0002J\u0018\u00100\u001a\u00020\u000e2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000bH\u0002J\b\u00102\u001a\u00020\u000eH\u0002J&\u00103\u001a\u0004\u0018\u00010!2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000109H\u0016J\b\u0010:\u001a\u00020\u000eH\u0002J\b\u0010;\u001a\u00020\u000eH\u0002J\u0010\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u0010H\u0002J\u001a\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\t2\b\b\u0002\u0010@\u001a\u00020\u0010H\u0002J\u0016\u0010A\u001a\u00020\u000e2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000bJ\u0012\u0010B\u001a\u00020\u000e2\b\b\u0002\u0010C\u001a\u00020\u0010H\u0002J\u001e\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000bH\u0002R[\u0010\u0003\u001aO\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListBatchControlFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "changeStateAction", "Lkotlin/Function3;", "Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "Lkotlin/ParameterName;", "name", "tabListState", "", "authStatus", "", "", "studentIds", "", "isInitView", "", "ivSelectAll", "Landroid/widget/ImageView;", "llEmpty", "Landroid/widget/LinearLayout;", "llSearch", "mAdapter", "Lcom/xuehai/launcher/control/v2/adapter/StudentListBatchControlAdapter;", "getMAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/StudentListBatchControlAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mStudentAuthWarpData", "Lcom/xuehai/launcher/control/v2/data/StudentAuthWarp;", "onRefreshAction", "Lkotlin/Function0;", "rootView", "Landroid/view/View;", "rvStudent", "Landroidx/recyclerview/widget/RecyclerView;", "srlRefresh", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "tvChangeControlState", "Landroid/widget/TextView;", "tvSelectCount", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/StudentListBatchControlViewModel;", "dealIntent", "initData", "initEvent", "initObserve", "initView", "onBindListData", "data", "onClickCheckAll", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onRefreshData", "resetView", "setCheckAllSelected", "isChecked", "setSelectCountText", "count", "isCheckedAll", "setStudentAuthWarpData", "showEmptyView", "isEmpty", "tileData", "catalogWarps", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentListBatchControlFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_CONTROL_STATE = "KeyControlState";
    private Function3<? super PersonControlStateEnum, ? super Integer, ? super List<Long>, Unit> changeStateAction;
    private boolean isInitView;
    private ImageView ivSelectAll;
    private LinearLayout llEmpty;
    private LinearLayout llSearch;
    private List<StudentAuthWarp> mStudentAuthWarpData;
    private Function0<Unit> onRefreshAction;
    private View rootView;
    private RecyclerView rvStudent;
    private SwipeRefreshLayout srlRefresh;
    private TextView tvChangeControlState;
    private TextView tvSelectCount;
    private StudentListBatchControlViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy mAdapter = LazyKt.lazy(new Function0<StudentListBatchControlAdapter>() {
        @Override
        public final StudentListBatchControlAdapter invoke() {
            return new StudentListBatchControlAdapter();
        }
    });

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jq\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2Q\u0010\f\u001aM\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000b0\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListBatchControlFragment$Companion;", "", "()V", "KEY_CONTROL_STATE", "", "newInstance", "Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListBatchControlFragment;", "controlState", "", "refreshAction", "Lkotlin/Function0;", "", "changeAction", "Lkotlin/Function3;", "Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "Lkotlin/ParameterName;", "name", "tabListState", "authStatus", "", "", "studentIds", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final StudentListBatchControlFragment newInstance(int controlState, Function0<Unit> refreshAction, Function3<? super PersonControlStateEnum, ? super Integer, ? super List<Long>, Unit> changeAction) {
            Intrinsics.checkNotNullParameter(refreshAction, "refreshAction");
            Intrinsics.checkNotNullParameter(changeAction, "changeAction");
            StudentListBatchControlFragment studentListBatchControlFragment = new StudentListBatchControlFragment();
            studentListBatchControlFragment.onRefreshAction = refreshAction;
            studentListBatchControlFragment.changeStateAction = changeAction;
            Bundle bundle = new Bundle();
            bundle.putInt("KeyControlState", controlState);
            studentListBatchControlFragment.setArguments(bundle);
            return studentListBatchControlFragment;
        }
    }

    private final void dealIntent() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("KeyControlState");
            StudentListBatchControlViewModel studentListBatchControlViewModel = this.viewModel;
            if (studentListBatchControlViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                studentListBatchControlViewModel = null;
            }
            studentListBatchControlViewModel.setTabListState(PersonControlStateEnum.INSTANCE.getEnumByCode(Integer.valueOf(i)));
        }
    }

    private final StudentListBatchControlAdapter getMAdapter() {
        return (StudentListBatchControlAdapter) this.mAdapter.getValue();
    }

    private final void initData() {
        List<StudentAuthWarp> list = this.mStudentAuthWarpData;
        if (list != null) {
            onBindListData(list);
        }
    }

    private final void initEvent() {
        SwipeRefreshLayout swipeRefreshLayout = this.srlRefresh;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public final void onRefresh() {
                    StudentListBatchControlFragment.m842initEvent$lambda3(this.f$0);
                }
            });
        }
        ImageView imageView = this.ivSelectAll;
        if (imageView != null) {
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
                    StudentListBatchControlFragment.this.onClickCheckAll();
                }
            });
        }
        TextView textView = this.tvChangeControlState;
        if (textView != null) {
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
                    List<StudentAuthWarp> select = StudentListBatchControlFragment.this.getMAdapter().getSelect();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = select.iterator();
                    while (it.hasNext()) {
                        Long userId = ((StudentAuthWarp) it.next()).getStudent().getUserId();
                        arrayList.add(Long.valueOf(userId != null ? userId.longValue() : 0L));
                    }
                    StudentListBatchControlViewModel studentListBatchControlViewModel = null;
                    if (arrayList.isEmpty()) {
                        ToastExtKt.toast$default("请选择学生", false, 1, (Object) null);
                        return;
                    }
                    int code = PersonControlStateEnum.PERSON_OBEY.getCode();
                    Function3 function3 = StudentListBatchControlFragment.this.changeStateAction;
                    if (function3 != null) {
                        StudentListBatchControlViewModel studentListBatchControlViewModel2 = StudentListBatchControlFragment.this.viewModel;
                        if (studentListBatchControlViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            studentListBatchControlViewModel = studentListBatchControlViewModel2;
                        }
                        function3.invoke(studentListBatchControlViewModel.getTabListState(), Integer.valueOf(code), arrayList);
                    }
                }
            });
        }
        getMAdapter().bindCallBack(new StudentListBatchControlAdapter.CallBack() {
            @Override
            public boolean onCheckCanSelect(int i, StudentAuthWarp studentAuthWarp, int i2) {
                return StudentListBatchControlAdapter.CallBack.DefaultImpls.onCheckCanSelect(this, i, studentAuthWarp, i2);
            }

            @Override
            public void onSelectChange(int count, boolean isCheckedAll) {
                StudentListBatchControlFragment.this.setSelectCountText(count, isCheckedAll);
            }

            @Override
            public void onStudentClick(int position, StudentAuthWarp item) {
                Intrinsics.checkNotNullParameter(item, "item");
                StudentAuthDto student = item.getStudent();
                Long classId = student.getClassId();
                long jLongValue = classId != null ? classId.longValue() : 0L;
                String className = student.getClassName();
                Long userId = student.getUserId();
                String userName = student.getUserName();
                StudentControlAppsAct.Companion companion = StudentControlAppsAct.INSTANCE;
                Context contextRequireContext = StudentListBatchControlFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                companion.open(contextRequireContext, jLongValue, className, userId, userName);
            }
        });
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
                    List<SearchStudentEntity> searchStudentData = StudentListBatchControlFragment.this.getMAdapter().getSearchStudentData();
                    if (searchStudentData.isEmpty()) {
                        StudentListBatchControlFragment.this.showToast("当前暂无学生数据，无需搜索");
                        return;
                    }
                    StudentInfoCacheUtils companion = StudentInfoCacheUtils.INSTANCE.getInstance();
                    companion.clear();
                    companion.putSearchStudentValue(searchStudentData);
                    SearchStudentAct.Companion companion2 = SearchStudentAct.INSTANCE;
                    Context contextRequireContext = StudentListBatchControlFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                    companion2.startActivity(contextRequireContext, 3);
                }
            });
        }
    }

    private static final void m842initEvent$lambda3(StudentListBatchControlFragment studentListBatchControlFragment) {
        Intrinsics.checkNotNullParameter(studentListBatchControlFragment, "this$0");
        studentListBatchControlFragment.onRefreshData();
    }

    private final void initObserve() {
    }

    private final void initView() {
        View view = this.rootView;
        this.llSearch = view != null ? (LinearLayout) view.findViewById(R.id.ll_search) : null;
        View view2 = this.rootView;
        this.srlRefresh = view2 != null ? (SwipeRefreshLayout) view2.findViewById(R.id.srlRefresh) : null;
        View view3 = this.rootView;
        this.rvStudent = view3 != null ? (RecyclerView) view3.findViewById(R.id.rvStudent) : null;
        View view4 = this.rootView;
        this.llEmpty = view4 != null ? (LinearLayout) view4.findViewById(R.id.llEmpty) : null;
        View view5 = this.rootView;
        this.ivSelectAll = view5 != null ? (ImageView) view5.findViewById(R.id.ivSelectAll) : null;
        View view6 = this.rootView;
        this.tvSelectCount = view6 != null ? (TextView) view6.findViewById(R.id.tvSelectCount) : null;
        View view7 = this.rootView;
        this.tvChangeControlState = view7 != null ? (TextView) view7.findViewById(R.id.tvChangeControlState) : null;
        RecyclerView recyclerView = this.rvStudent;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }
        RecyclerView recyclerView2 = this.rvStudent;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        RecyclerView recyclerView3 = this.rvStudent;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(getMAdapter());
        }
        showEmptyView(false);
        resetView();
    }

    @JvmStatic
    public static final StudentListBatchControlFragment newInstance(int i, Function0<Unit> function0, Function3<? super PersonControlStateEnum, ? super Integer, ? super List<Long>, Unit> function3) {
        return INSTANCE.newInstance(i, function0, function3);
    }

    private final void onBindListData(List<StudentAuthWarp> data) {
        resetView();
        StudentListBatchControlAdapter.bindData$default(getMAdapter(), tileData(data), false, 2, null);
        Collection data2 = getMAdapter().getData();
        showEmptyView(data2 == null || data2.isEmpty());
    }

    private final void onClickCheckAll() {
        ImageView imageView;
        Collection data = getMAdapter().getData();
        if ((data == null || data.isEmpty()) || (imageView = this.ivSelectAll) == null) {
            return;
        }
        boolean z = !imageView.isSelected();
        setCheckAllSelected(z);
        getMAdapter().onCheckAll(z);
    }

    private final void onRefreshData() {
        Function0<Unit> function0 = this.onRefreshAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void resetView() {
        SwipeRefreshLayout swipeRefreshLayout = this.srlRefresh;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        setSelectCountText$default(this, 0, false, 2, null);
    }

    private final void setCheckAllSelected(boolean isChecked) {
        ImageView imageView = this.ivSelectAll;
        if (imageView == null) {
            return;
        }
        imageView.setSelected(isChecked);
    }

    private final void setSelectCountText(int count, boolean isCheckedAll) {
        String str = "已选" + count;
        TextView textView = this.tvSelectCount;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.tvChangeControlState;
        if (textView2 != null) {
            textView2.setEnabled(count > 0);
        }
        setCheckAllSelected(isCheckedAll);
    }

    static void setSelectCountText$default(StudentListBatchControlFragment studentListBatchControlFragment, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        studentListBatchControlFragment.setSelectCountText(i, z);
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

    static void showEmptyView$default(StudentListBatchControlFragment studentListBatchControlFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        studentListBatchControlFragment.showEmptyView(z);
    }

    private final List<StudentAuthWarp> tileData(List<StudentAuthWarp> catalogWarps) {
        if (catalogWarps == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (StudentAuthWarp studentAuthWarp : catalogWarps) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(studentAuthWarp);
            List<StudentAuthWarp> children = studentAuthWarp.getChildren();
            if (children == null) {
                children = new ArrayList<>();
            }
            arrayList2.addAll(children);
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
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
            this.viewModel = (StudentListBatchControlViewModel) ViewModelFactoryKt.obtainFragViewModel(this, StudentListBatchControlViewModel.class);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            StudentListBatchControlViewModel studentListBatchControlViewModel = this.viewModel;
            if (studentListBatchControlViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                studentListBatchControlViewModel = null;
            }
            ViewModelFactoryKt.initAbsViewModel(fragmentActivityRequireActivity, studentListBatchControlViewModel);
            this.rootView = inflater.inflate(R.layout.fragment_student_list_batch_control, container, false);
            dealIntent();
            initView();
            initEvent();
            initObserve();
            initData();
        }
        this.isInitView = true;
        return this.rootView;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setStudentAuthWarpData(List<StudentAuthWarp> data) {
        this.mStudentAuthWarpData = data;
        if (this.isInitView) {
            onBindListData(data);
        }
    }
}
