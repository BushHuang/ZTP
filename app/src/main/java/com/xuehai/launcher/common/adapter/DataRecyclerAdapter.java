package com.xuehai.launcher.common.adapter;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.xuehai.launcher.component.MyLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u0017\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006J\u0006\u0010\u0015\u001a\u00020\u0014J\u0018\u0010\u0016\u001a\u00020\u00142\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006H\u0016J \u0010\u0016\u001a\u00020\u00142\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/common/adapter/DataRecyclerAdapter;", "V", "H", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "list", "", "(Ljava/util/Collection;)V", "dataList", "", "getDataList", "()Ljava/util/List;", "getItem", "position", "", "(I)Ljava/lang/Object;", "getItemCount", "getItemId", "", "loadMoreList", "", "notifyChangedAll", "setDataList", "isNotify", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class DataRecyclerAdapter<V, H extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<H> {
    private final List<V> dataList;

    public DataRecyclerAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DataRecyclerAdapter(Collection<? extends V> collection) {
        this.dataList = new ArrayList();
        setDataList(collection, false);
    }

    public DataRecyclerAdapter(Collection collection, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : collection);
    }

    public final List<V> getDataList() {
        return this.dataList;
    }

    public final V getItem(int position) {
        if (position < 0 || position >= this.dataList.size()) {
            return null;
        }
        return this.dataList.get(position);
    }

    @Override
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public final void loadMoreList(Collection<? extends V> list) {
        if (list == null || list.isEmpty()) {
            MyLog.w("[Lc]::", "上拉加载更多数据为空！");
            return;
        }
        int size = this.dataList.size();
        this.dataList.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public final void notifyChangedAll() {
        notifyItemRangeChanged(0, getItemCount());
    }

    public void setDataList(Collection<? extends V> list) {
        setDataList(list, true);
    }

    public final void setDataList(Collection<? extends V> list, boolean isNotify) {
        this.dataList.clear();
        if (!(list == null || list.isEmpty())) {
            this.dataList.addAll(list);
        }
        if (isNotify) {
            notifyDataSetChanged();
        }
    }
}
