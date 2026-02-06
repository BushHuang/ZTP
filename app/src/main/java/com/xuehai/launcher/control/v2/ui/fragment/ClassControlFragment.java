package com.xuehai.launcher.control.v2.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.common.widget.SegmentedGroup;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.ClassSubTabEnum;
import com.xuehai.launcher.control.v2.ui.fragment.PackageListControlFragment;
import com.xuehai.launcher.control.v2.ui.fragment.StudentListControlFragment;
import com.xuehai.launcher.control.v2.viewmodel.ClassControlFrgViewModel;
import com.xuehai.launcher.data.util.SegmentGroupHelper;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\tH\u0002J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001fH\u0016J\u001a\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010$\u001a\u00020\u0011H\u0002R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/ClassControlFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "classId", "", "Ljava/lang/Long;", "className", "", "currentCheckEnum", "Lcom/xuehai/launcher/control/v2/data/ClassSubTabEnum;", "packageFragment", "Lcom/xuehai/launcher/control/v2/ui/fragment/PackageListControlFragment;", "studentFragment", "Lcom/xuehai/launcher/control/v2/ui/fragment/StudentListControlFragment;", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/ClassControlFrgViewModel;", "hideAllFragment", "", "beginTransaction", "Landroidx/fragment/app/FragmentTransaction;", "initEvent", "initObserve", "loadFragmentByTab", "tabEnum", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "onViewCreated", "view", "removeAllChildFragment", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClassControlFragment extends AbsFragment {
    public static final String CLASS_ID = "class_id";
    public static final String CLASS_NAME = "class_name";

    public static final Companion INSTANCE = new Companion(null);
    public static final String DEFAULT_TAB = "default_tab";
    private Long classId;
    private String className;
    private PackageListControlFragment packageFragment;
    private StudentListControlFragment studentFragment;
    private ClassControlFrgViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ClassSubTabEnum currentCheckEnum = ClassSubTabEnum.PACKAGE_TAB;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/fragment/ClassControlFragment$Companion;", "", "()V", "CLASS_ID", "", "CLASS_NAME", "DEFAULT_TAB", "newInstance", "Lcom/xuehai/launcher/control/v2/ui/fragment/ClassControlFragment;", "entity", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClassControlFragment newInstance(ClassInfoEntity entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            Bundle bundle = new Bundle();
            ClassControlFragment classControlFragment = new ClassControlFragment();
            bundle.putString("class_name", entity.getClazzName());
            Long clazzId = entity.getClazzId();
            bundle.putLong("class_id", clazzId != null ? clazzId.longValue() : 0L);
            classControlFragment.setArguments(bundle);
            return classControlFragment;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ClassSubTabEnum.values().length];
            iArr[ClassSubTabEnum.PACKAGE_TAB.ordinal()] = 1;
            iArr[ClassSubTabEnum.STUDENT_TAB.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void hideAllFragment(FragmentTransaction beginTransaction) {
        PackageListControlFragment packageListControlFragment = this.packageFragment;
        if (packageListControlFragment != null) {
            beginTransaction.hide(packageListControlFragment);
        }
        StudentListControlFragment studentListControlFragment = this.studentFragment;
        if (studentListControlFragment != null) {
            beginTransaction.hide(studentListControlFragment);
        }
    }

    private final void initEvent() {
        ((SegmentedGroup) _$_findCachedViewById(R.id.segmentGroup)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                ClassControlFragment.m825initEvent$lambda1(this.f$0, radioGroup, i);
            }
        });
    }

    private static final void m825initEvent$lambda1(ClassControlFragment classControlFragment, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(classControlFragment, "this$0");
        classControlFragment.loadFragmentByTab(ClassSubTabEnum.INSTANCE.valueOf(i));
    }

    private final void initObserve() {
        ClassControlFrgViewModel classControlFrgViewModel = this.viewModel;
        if (classControlFrgViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            classControlFrgViewModel = null;
        }
        classControlFrgViewModel.getTabList().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ClassControlFragment.m826initObserve$lambda3(this.f$0, (ClassSubTabEnum[]) obj);
            }
        });
    }

    private static final void m826initObserve$lambda3(ClassControlFragment classControlFragment, ClassSubTabEnum[] classSubTabEnumArr) {
        Intrinsics.checkNotNullParameter(classControlFragment, "this$0");
        ((SegmentedGroup) classControlFragment._$_findCachedViewById(R.id.segmentGroup)).removeAllViews();
        Intrinsics.checkNotNullExpressionValue(classSubTabEnumArr, "list");
        for (ClassSubTabEnum classSubTabEnum : classSubTabEnumArr) {
            RadioButton radioButtonCreateRadioButton = SegmentGroupHelper.createRadioButton(classControlFragment.getActivity(), classSubTabEnum.getId(), classSubTabEnum.getTitle(), R.layout.layout_control_sub_tab_radio);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-2, classControlFragment.getResources().getDimensionPixelOffset(R.dimen.dp_54));
            layoutParams.weight = 1.0f;
            if (classSubTabEnum == classControlFragment.currentCheckEnum) {
                radioButtonCreateRadioButton.setChecked(true);
            }
            ((SegmentedGroup) classControlFragment._$_findCachedViewById(R.id.segmentGroup)).addView(radioButtonCreateRadioButton, layoutParams);
        }
        classControlFragment.loadFragmentByTab(classControlFragment.currentCheckEnum);
    }

    private final void loadFragmentByTab(ClassSubTabEnum tabEnum) {
        Fragment fragment;
        long jLongValue;
        this.currentCheckEnum = tabEnum;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "childFragmentManager.beginTransaction()");
        hideAllFragment(fragmentTransactionBeginTransaction);
        int i = WhenMappings.$EnumSwitchMapping$0[tabEnum.ordinal()];
        Fragment fragment2 = null;
        if (i == 1) {
            if (this.packageFragment == null) {
                PackageListControlFragment.Companion companion = PackageListControlFragment.INSTANCE;
                Long l = this.classId;
                jLongValue = l != null ? l.longValue() : 0L;
                String str = this.className;
                PackageListControlFragment packageListControlFragmentNewInstance = companion.newInstance(jLongValue, str != null ? str : "");
                this.packageFragment = packageListControlFragmentNewInstance;
                if (packageListControlFragmentNewInstance != null) {
                    int i2 = R.id.flContent;
                    PackageListControlFragment packageListControlFragment = packageListControlFragmentNewInstance;
                    StringBuilder sb = new StringBuilder();
                    sb.append("package");
                    Long l2 = this.classId;
                    sb.append(l2 != null ? l2.toString() : null);
                    fragmentTransactionBeginTransaction.add(i2, packageListControlFragment, sb.toString());
                }
            }
            fragment = this.packageFragment;
            if (fragment != null) {
            }
        } else if (i == 2) {
            if (this.studentFragment == null) {
                StudentListControlFragment.Companion companion2 = StudentListControlFragment.INSTANCE;
                Long l3 = this.classId;
                jLongValue = l3 != null ? l3.longValue() : 0L;
                String str2 = this.className;
                StudentListControlFragment studentListControlFragmentNewInstance = companion2.newInstance(jLongValue, str2 != null ? str2 : "");
                this.studentFragment = studentListControlFragmentNewInstance;
                if (studentListControlFragmentNewInstance != null) {
                    int i3 = R.id.flContent;
                    StudentListControlFragment studentListControlFragment = studentListControlFragmentNewInstance;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("student");
                    Long l4 = this.classId;
                    sb2.append(l4 != null ? l4.toString() : null);
                    fragmentTransactionBeginTransaction.add(i3, studentListControlFragment, sb2.toString());
                }
            }
            fragment = this.studentFragment;
            if (fragment != null) {
                fragment2 = fragment;
            }
        }
        Fragment fragment3 = fragment2;
        if (fragment3 != null) {
            fragmentTransactionBeginTransaction.show(fragment3);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void removeAllChildFragment() {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "childFragmentManager.beginTransaction()");
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "childFragmentManager.fragments");
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            fragmentTransactionBeginTransaction.remove((Fragment) it.next());
        }
        fragmentTransactionBeginTransaction.commit();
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
        this.viewModel = (ClassControlFrgViewModel) ViewModelFactoryKt.obtainViewModel(this, ClassControlFrgViewModel.class);
        Bundle arguments = getArguments();
        this.classId = arguments != null ? Long.valueOf(arguments.getLong("class_id")) : null;
        Bundle arguments2 = getArguments();
        this.className = arguments2 != null ? arguments2.getString("class_name") : null;
        return inflater.inflate(R.layout.fragment_control_class, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        StringBuilder sb = new StringBuilder();
        sb.append("default_tab");
        Long l = this.classId;
        sb.append(l != null ? l.toString() : null);
        outState.putInt(sb.toString(), this.currentCheckEnum.getId());
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        StringBuilder sb = new StringBuilder();
        sb.append("id :");
        Bundle arguments = getArguments();
        ClassControlFrgViewModel classControlFrgViewModel = null;
        sb.append(arguments != null ? Long.valueOf(arguments.getLong("class_id")) : null);
        sb.append("----- className :");
        Bundle arguments2 = getArguments();
        sb.append(arguments2 != null ? arguments2.getString("class_name") : null);
        MyLog.d("ClassControlFragment", sb.toString());
        initObserve();
        ClassControlFrgViewModel classControlFrgViewModel2 = this.viewModel;
        if (classControlFrgViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            classControlFrgViewModel = classControlFrgViewModel2;
        }
        classControlFrgViewModel.initTabInfo();
        initEvent();
    }
}
