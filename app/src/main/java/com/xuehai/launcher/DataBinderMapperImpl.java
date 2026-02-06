package com.xuehai.launcher;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.databinding.ActivityWebViewBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYWEBVIEW = 1;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(4);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sKeys.put(1, "title");
            sKeys.put(2, "viewModel");
            sKeys.put(3, "viewmodel");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            sKeys = map;
            map.put("layout/activity_web_view_0", 2131492930);
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(2131492930, 1);
    }

    @Override
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(13);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.chad.library.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.common.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.component.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.data.cache.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.db.room.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.log.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.mdm.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.platform.DataBinderMapperImpl());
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
        if (i2 != 1) {
            return null;
        }
        if ("layout/activity_web_view_0".equals(tag)) {
            return new ActivityWebViewBindingImpl(dataBindingComponent, view);
        }
        throw new IllegalArgumentException("The tag for activity_web_view is invalid. Received: " + tag);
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
