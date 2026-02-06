package com.xh.response.libcommon.base.adapter;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0015\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J/\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH&¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\n2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xh/response/libcommon/base/adapter/BaseViewPagerAdapter;", "T", "Landroidx/viewpager/widget/PagerAdapter;", "()V", "mData", "", "mViews", "Landroid/util/SparseArray;", "Landroid/view/View;", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "getCount", "getItem", "(I)Ljava/lang/Object;", "instantiateItem", "isViewFromObject", "", "view", "newView", "item", "layoutInflater", "Landroid/view/LayoutInflater;", "(Ljava/lang/Object;ILandroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "setNewData", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseViewPagerAdapter<T> extends PagerAdapter {
    private List<? extends T> mData;
    private final SparseArray<View> mViews = new SparseArray<>();

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        container.removeView(this.mViews.get(position));
    }

    @Override
    public int getCount() {
        List<? extends T> list = this.mData;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final T getItem(int position) {
        List<? extends T> list = this.mData;
        if (list == null) {
            return null;
        }
        return (T) CollectionsKt.getOrNull(list, position);
    }

    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewNewView = this.mViews.get(position);
        if (viewNewView == null) {
            T item = getItem(position);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(container.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(container.context)");
            viewNewView = newView(item, position, container, layoutInflaterFrom);
            this.mViews.put(position, viewNewView);
        }
        container.addView(viewNewView);
        Intrinsics.checkNotNullExpressionValue(viewNewView, "view");
        return viewNewView;
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    public abstract View newView(T item, int position, ViewGroup container, LayoutInflater layoutInflater);

    public final void setNewData(List<? extends T> mData) {
        this.mData = mData;
        notifyDataSetChanged();
    }
}
