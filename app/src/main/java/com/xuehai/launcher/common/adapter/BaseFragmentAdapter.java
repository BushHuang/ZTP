package com.xuehai.launcher.common.adapter;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.xuehai.launcher.component.MyLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\"\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\b\b\u0002\u0010\u0019\u001a\u00020\u0011H\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/common/adapter/BaseFragmentAdapter;", "V", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "list", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/Collection;)V", "dataList", "Ljava/util/ArrayList;", "getDataList", "()Ljava/util/ArrayList;", "ids", "", "containsItem", "", "itemId", "getItemCount", "", "getItemId", "position", "setDataList", "", "notify", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseFragmentAdapter<V> extends FragmentStateAdapter {
    private final ArrayList<V> dataList;
    private final ArrayList<Long> ids;

    public BaseFragmentAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, Collection<? extends V> collection) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.dataList = new ArrayList<>();
        this.ids = new ArrayList<>();
        setDataList(collection, false);
    }

    public static void setDataList$default(BaseFragmentAdapter baseFragmentAdapter, Collection collection, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDataList");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        baseFragmentAdapter.setDataList(collection, z);
    }

    @Override
    public boolean containsItem(long itemId) {
        return this.ids.contains(Long.valueOf(itemId));
    }

    public final ArrayList<V> getDataList() {
        return this.dataList;
    }

    @Override
    public int getLength() {
        return this.dataList.size();
    }

    @Override
    public long getItemId(int position) {
        Long l = this.ids.get(position);
        Intrinsics.checkNotNullExpressionValue(l, "ids[position]");
        return l.longValue();
    }

    public final void setDataList(Collection<? extends V> list, boolean notify) {
        this.dataList.clear();
        this.ids.clear();
        if (list != null) {
            this.dataList.addAll(list);
        }
        Iterator<T> it = this.dataList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ArrayList<Long> arrayList = this.ids;
            StringBuilder sb = new StringBuilder();
            sb.append(next != null ? next.hashCode() : 0);
            sb.append('_');
            sb.append(i);
            arrayList.add(Long.valueOf(sb.toString().hashCode()));
            i = i2;
        }
        MyLog.i("[Lc]::", "AppPagerAdapter setDataList:" + CollectionsKt.joinToString$default(this.dataList, null, null, null, 0, null, null, 63, null) + "; ids:" + CollectionsKt.joinToString$default(this.ids, null, null, null, 0, null, null, 63, null));
        if (notify) {
            notifyDataSetChanged();
        }
    }
}
