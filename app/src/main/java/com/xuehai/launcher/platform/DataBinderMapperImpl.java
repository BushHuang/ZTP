package com.xuehai.launcher.platform;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.platform.databinding.AppFragBindingImpl;
import com.xuehai.launcher.platform.databinding.AppFragQwBindingImpl;
import com.xuehai.launcher.platform.databinding.HomeAppCardItem1x1BindingImpl;
import com.xuehai.launcher.platform.databinding.HomeAppCardItem1x2BindingImpl;
import com.xuehai.launcher.platform.databinding.HomeDayWordItemBindingImpl;
import com.xuehai.launcher.platform.databinding.HomeTopFragBindingImpl;
import com.xuehai.launcher.platform.databinding.NetworkAuthActBindingImpl;
import com.xuehai.launcher.platform.databinding.ZhiziHomeTopFragBindingImpl;
import com.xuehai.launcher.platform.databinding.ZhiziHomeTopPersonFragBindingImpl;
import com.xuehai.launcher.platform.databinding.ZhiziPersonalBackgroundFragBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_APPFRAG = 1;
    private static final int LAYOUT_APPFRAGQW = 2;
    private static final int LAYOUT_HOMEAPPCARDITEM1X1 = 3;
    private static final int LAYOUT_HOMEAPPCARDITEM1X2 = 4;
    private static final int LAYOUT_HOMEDAYWORDITEM = 5;
    private static final int LAYOUT_HOMETOPFRAG = 6;
    private static final int LAYOUT_NETWORKAUTHACT = 7;
    private static final int LAYOUT_ZHIZIHOMETOPFRAG = 8;
    private static final int LAYOUT_ZHIZIHOMETOPPERSONFRAG = 9;
    private static final int LAYOUT_ZHIZIPERSONALBACKGROUNDFRAG = 10;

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
            HashMap<String, Integer> map = new HashMap<>(10);
            sKeys = map;
            map.put("layout/app_frag_0", Integer.valueOf(R.layout.app_frag));
            sKeys.put("layout/app_frag_qw_0", Integer.valueOf(R.layout.app_frag_qw));
            sKeys.put("layout/home_app_card_item_1x1_0", Integer.valueOf(R.layout.home_app_card_item_1x1));
            sKeys.put("layout/home_app_card_item_1x2_0", Integer.valueOf(R.layout.home_app_card_item_1x2));
            sKeys.put("layout/home_day_word_item_0", Integer.valueOf(R.layout.home_day_word_item));
            sKeys.put("layout/home_top_frag_0", Integer.valueOf(R.layout.home_top_frag));
            sKeys.put("layout/network_auth_act_0", Integer.valueOf(R.layout.network_auth_act));
            sKeys.put("layout/zhizi_home_top_frag_0", Integer.valueOf(R.layout.zhizi_home_top_frag));
            sKeys.put("layout/zhizi_home_top_person_frag_0", Integer.valueOf(R.layout.zhizi_home_top_person_frag));
            sKeys.put("layout/zhizi_personal_background_frag_0", Integer.valueOf(R.layout.zhizi_personal_background_frag));
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(10);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.app_frag, 1);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.app_frag_qw, 2);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.home_app_card_item_1x1, 3);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.home_app_card_item_1x2, 4);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.home_day_word_item, 5);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.home_top_frag, 6);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.network_auth_act, 7);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.zhizi_home_top_frag, 8);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.zhizi_home_top_person_frag, 9);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.zhizi_personal_background_frag, 10);
    }

    @Override
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(17);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.chad.library.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.application.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.assist.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.common.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.component.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.control.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.data.cache.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.db.room.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.log.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.mdm.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.message.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.user.DataBinderMapperImpl());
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
                if ("layout/app_frag_0".equals(tag)) {
                    return new AppFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for app_frag is invalid. Received: " + tag);
            case 2:
                if ("layout/app_frag_qw_0".equals(tag)) {
                    return new AppFragQwBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for app_frag_qw is invalid. Received: " + tag);
            case 3:
                if ("layout/home_app_card_item_1x1_0".equals(tag)) {
                    return new HomeAppCardItem1x1BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for home_app_card_item_1x1 is invalid. Received: " + tag);
            case 4:
                if ("layout/home_app_card_item_1x2_0".equals(tag)) {
                    return new HomeAppCardItem1x2BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for home_app_card_item_1x2 is invalid. Received: " + tag);
            case 5:
                if ("layout/home_day_word_item_0".equals(tag)) {
                    return new HomeDayWordItemBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for home_day_word_item is invalid. Received: " + tag);
            case 6:
                if ("layout/home_top_frag_0".equals(tag)) {
                    return new HomeTopFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for home_top_frag is invalid. Received: " + tag);
            case 7:
                if ("layout/network_auth_act_0".equals(tag)) {
                    return new NetworkAuthActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for network_auth_act is invalid. Received: " + tag);
            case 8:
                if ("layout/zhizi_home_top_frag_0".equals(tag)) {
                    return new ZhiziHomeTopFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for zhizi_home_top_frag is invalid. Received: " + tag);
            case 9:
                if ("layout/zhizi_home_top_person_frag_0".equals(tag)) {
                    return new ZhiziHomeTopPersonFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for zhizi_home_top_person_frag is invalid. Received: " + tag);
            case 10:
                if ("layout/zhizi_personal_background_frag_0".equals(tag)) {
                    return new ZhiziPersonalBackgroundFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for zhizi_personal_background_frag is invalid. Received: " + tag);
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
