package com.xh.module.taskrewardstu.modules.quality.widget.catalog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.module.taskrewardstu.modules.quality.net.QualityBook;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.adapter.CatalogSelectAdapter;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\fJ\b\u0010\u0013\u001a\u0004\u0018\u00010\bJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0011J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/QualityRangeCatalogSelectView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "_qualityBook", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityBook;", "mAdapter", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/adapter/CatalogSelectAdapter;", "bindCallBack", "", "callBack", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/QualityRangeCatalogSelectView$CallBack;", "cancelAllSelect", "notifySelectChange", "", "clearData", "getBook", "getSelect", "", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "getSelectCount", "", "setData", "qualityBook", "supAll", "tileData", "catalogWarps", "CallBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityRangeCatalogSelectView extends RecyclerView {
    public Map<Integer, View> _$_findViewCache;
    private QualityBook _qualityBook;
    private final CatalogSelectAdapter mAdapter;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/QualityRangeCatalogSelectView$CallBack;", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/adapter/CatalogSelectAdapter$CallBack;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack extends CatalogSelectAdapter.CallBack {

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class DefaultImpls {
            public static boolean onCheckCanSelect(CallBack callBack, int i, CatalogWarp catalogWarp, int i2) {
                Intrinsics.checkNotNullParameter(callBack, "this");
                Intrinsics.checkNotNullParameter(catalogWarp, "item");
                return CatalogSelectAdapter.CallBack.DefaultImpls.onCheckCanSelect(callBack, i, catalogWarp, i2);
            }
        }
    }

    public QualityRangeCatalogSelectView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public QualityRangeCatalogSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.mAdapter = new CatalogSelectAdapter();
        setLayoutManager(new LinearLayoutManager(context));
        setHasFixedSize(true);
        setAdapter(this.mAdapter);
    }

    public QualityRangeCatalogSelectView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static void cancelAllSelect$default(QualityRangeCatalogSelectView qualityRangeCatalogSelectView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        qualityRangeCatalogSelectView.cancelAllSelect(z);
    }

    private final List<CatalogWarp> tileData(List<CatalogWarp> catalogWarps) {
        if (catalogWarps == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (CatalogWarp catalogWarp : catalogWarps) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(catalogWarp);
            List<CatalogWarp> child = catalogWarp.getChild();
            if (child == null) {
                child = new ArrayList<>();
            }
            arrayList2.addAll(child);
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void bindCallBack(CallBack callBack) {
        this.mAdapter.bindCallBack(callBack);
    }

    public final void cancelAllSelect(boolean notifySelectChange) {
        this.mAdapter.updateSelect(getSelect(), false, notifySelectChange);
    }

    public final void clearData() {
        this._qualityBook = null;
        scrollToPosition(0);
        this.mAdapter.setList(null);
    }

    public final QualityBook get_qualityBook() {
        return this._qualityBook;
    }

    public final List<CatalogWarp> getSelect() {
        return this.mAdapter.getSelect();
    }

    public final int getSelectCount() {
        return this.mAdapter.getSelectCount();
    }

    public final void setData(QualityBook qualityBook, boolean supAll) {
        Intrinsics.checkNotNullParameter(qualityBook, "qualityBook");
        this._qualityBook = qualityBook;
        scrollToPosition(0);
        this.mAdapter.bindData(tileData(qualityBook.getCatalogWarps()), supAll);
    }
}
