package com.xh.response.libcommon.base.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B/\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0016J(\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/xh/response/libcommon/base/adapter/BaseFragmentPagerAdapter;", "F", "Landroidx/fragment/app/Fragment;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "data", "", "titles", "", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;Ljava/util/List;)V", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "getTitles", "setTitles", "getCount", "", "getItem", "i", "getPageTitle", "", "position", "setNewData", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BaseFragmentPagerAdapter<F extends Fragment> extends FragmentPagerAdapter {
    private List<? extends F> data;
    private List<String> titles;

    public BaseFragmentPagerAdapter(FragmentManager fragmentManager) {
        this(fragmentManager, null, null, 6, null);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
    }

    public BaseFragmentPagerAdapter(FragmentManager fragmentManager, List<? extends F> list) {
        this(fragmentManager, list, null, 4, null);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    public BaseFragmentPagerAdapter(FragmentManager fragmentManager, List<? extends F> list, List<String> list2) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(list, "data");
        Intrinsics.checkNotNullParameter(list2, "titles");
        this.data = new ArrayList();
        this.titles = new ArrayList();
        this.data = list;
        this.titles = list2;
    }

    public BaseFragmentPagerAdapter(FragmentManager fragmentManager, ArrayList arrayList, ArrayList arrayList2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, (i & 2) != 0 ? new ArrayList() : arrayList, (i & 4) != 0 ? new ArrayList() : arrayList2);
    }

    public static void setNewData$default(BaseFragmentPagerAdapter baseFragmentPagerAdapter, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = new ArrayList();
        }
        if ((i & 2) != 0) {
            list2 = new ArrayList();
        }
        baseFragmentPagerAdapter.setNewData(list, list2);
    }

    @Override
    public int getCount() {
        return this.data.size();
    }

    public final List<F> getData() {
        return this.data;
    }

    @Override
    public Fragment getItem(int i) {
        return this.data.get(i);
    }

    @Override
    public CharSequence getPageTitle(int position) {
        String str = (String) CollectionsKt.getOrNull(this.titles, position);
        if (str == null) {
            str = "";
        }
        return str;
    }

    public final List<String> getTitles() {
        return this.titles;
    }

    public final void setData(List<? extends F> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public final void setNewData() {
        setNewData$default(this, null, null, 3, null);
    }

    public final void setNewData(List<? extends F> list) {
        Intrinsics.checkNotNullParameter(list, "data");
        setNewData$default(this, list, null, 2, null);
    }

    public final void setNewData(List<? extends F> data, List<String> titles) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(titles, "titles");
        this.data = data;
        this.titles = titles;
        notifyDataSetChanged();
    }

    public final void setTitles(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.titles = list;
    }
}
