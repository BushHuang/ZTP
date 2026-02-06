package com.xuehai.launcher.control;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.control.databinding.ActStudentBatchControlListLayoutBindingImpl;
import com.xuehai.launcher.control.databinding.ActivityControlV2BindingImpl;
import com.xuehai.launcher.control.databinding.ControlActBindingImpl;
import com.xuehai.launcher.control.databinding.ControlAppItemBindingImpl;
import com.xuehai.launcher.control.databinding.ControlAppPeriodActBindingImpl;
import com.xuehai.launcher.control.databinding.ControlAppPeriodSettingActBindingImpl;
import com.xuehai.launcher.control.databinding.ControlAppStudentsFragmentBindingImpl;
import com.xuehai.launcher.control.databinding.ControlCurfewFragBindingImpl;
import com.xuehai.launcher.control.databinding.ControlPeriodFragBindingImpl;
import com.xuehai.launcher.control.databinding.ControlStuControlDetailFragmentBindingImpl;
import com.xuehai.launcher.control.databinding.StudentContolAppsActBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYCONTROLV2 = 2;
    private static final int LAYOUT_ACTSTUDENTBATCHCONTROLLISTLAYOUT = 1;
    private static final int LAYOUT_CONTROLACT = 3;
    private static final int LAYOUT_CONTROLAPPITEM = 4;
    private static final int LAYOUT_CONTROLAPPPERIODACT = 5;
    private static final int LAYOUT_CONTROLAPPPERIODSETTINGACT = 6;
    private static final int LAYOUT_CONTROLAPPSTUDENTSFRAGMENT = 7;
    private static final int LAYOUT_CONTROLCURFEWFRAG = 8;
    private static final int LAYOUT_CONTROLPERIODFRAG = 9;
    private static final int LAYOUT_CONTROLSTUCONTROLDETAILFRAGMENT = 10;
    private static final int LAYOUT_STUDENTCONTOLAPPSACT = 11;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sKeys.put(1, "viewModel");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap<String, Integer> map = new HashMap<>(11);
            sKeys = map;
            map.put("layout/act_student_batch_control_list_layout_0", Integer.valueOf(R.layout.act_student_batch_control_list_layout));
            sKeys.put("layout/activity_control_v2_0", Integer.valueOf(R.layout.activity_control_v2));
            sKeys.put("layout/control_act_0", Integer.valueOf(R.layout.control_act));
            sKeys.put("layout/control_app_item_0", Integer.valueOf(R.layout.control_app_item));
            sKeys.put("layout/control_app_period_act_0", Integer.valueOf(R.layout.control_app_period_act));
            sKeys.put("layout/control_app_period_setting_act_0", Integer.valueOf(R.layout.control_app_period_setting_act));
            sKeys.put("layout/control_app_students_fragment_0", Integer.valueOf(R.layout.control_app_students_fragment));
            sKeys.put("layout/control_curfew_frag_0", Integer.valueOf(R.layout.control_curfew_frag));
            sKeys.put("layout/control_period_frag_0", Integer.valueOf(R.layout.control_period_frag));
            sKeys.put("layout/control_stu_control_detail_fragment_0", Integer.valueOf(R.layout.control_stu_control_detail_fragment));
            sKeys.put("layout/student_contol_apps_act_0", Integer.valueOf(R.layout.student_contol_apps_act));
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(11);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.act_student_batch_control_list_layout, 1);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_control_v2, 2);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_act, 3);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_app_item, 4);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_app_period_act, 5);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_app_period_setting_act, 6);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_app_students_fragment, 7);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_curfew_frag, 8);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_period_frag, 9);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.control_stu_control_detail_fragment, 10);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.student_contol_apps_act, 11);
    }

    @Override
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.chad.library.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.common.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.component.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.data.cache.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.db.room.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.mdm.config.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.system.mdm.DataBinderMapperImpl());
        arrayList.add(new com.xuehal.launcher.mdm.proxy.DataBinderMapperImpl());
        arrayList.add(new com.zaze.utils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override
    public String convertBrIdToString(int i) {
        return InnerBrLookup.sKeys.get(i);
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i2) {
            case 1:
                if ("layout/act_student_batch_control_list_layout_0".equals(tag)) {
                    return new ActStudentBatchControlListLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for act_student_batch_control_list_layout is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_control_v2_0".equals(tag)) {
                    return new ActivityControlV2BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_control_v2 is invalid. Received: " + tag);
            case 3:
                if ("layout/control_act_0".equals(tag)) {
                    return new ControlActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_act is invalid. Received: " + tag);
            case 4:
                if ("layout/control_app_item_0".equals(tag)) {
                    return new ControlAppItemBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_app_item is invalid. Received: " + tag);
            case 5:
                if ("layout/control_app_period_act_0".equals(tag)) {
                    return new ControlAppPeriodActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_app_period_act is invalid. Received: " + tag);
            case 6:
                if ("layout/control_app_period_setting_act_0".equals(tag)) {
                    return new ControlAppPeriodSettingActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_app_period_setting_act is invalid. Received: " + tag);
            case 7:
                if ("layout/control_app_students_fragment_0".equals(tag)) {
                    return new ControlAppStudentsFragmentBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_app_students_fragment is invalid. Received: " + tag);
            case 8:
                if ("layout/control_curfew_frag_0".equals(tag)) {
                    return new ControlCurfewFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_curfew_frag is invalid. Received: " + tag);
            case 9:
                if ("layout/control_period_frag_0".equals(tag)) {
                    return new ControlPeriodFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_period_frag is invalid. Received: " + tag);
            case 10:
                if ("layout/control_stu_control_detail_fragment_0".equals(tag)) {
                    return new ControlStuControlDetailFragmentBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for control_stu_control_detail_fragment is invalid. Received: " + tag);
            case 11:
                if ("layout/student_contol_apps_act_0".equals(tag)) {
                    return new StudentContolAppsActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for student_contol_apps_act is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
