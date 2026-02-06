package com.xh.module.taskrewardstu.modules.quality.widget.catalog.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\f\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014J&\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000eH\u0014J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u0018\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u001e\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eJ\u0006\u0010\u001f\u001a\u00020\u0013J\u0018\u0010 \u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\"\u001a\u00020\nH\u0002J \u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\bJ&\u0010#\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010%\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\bJ\u0018\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/adapter/CatalogSelectAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "_callBack", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/adapter/CatalogSelectAdapter$CallBack;", "_supAll", "", "bindCallBack", "", "callBack", "bindData", "data", "", "supAll", "checkCanSelect", "item", "position", "", "convert", "holder", "payloads", "", "convertL0", "convertL1", "findTopLevel", "Lkotlin/Pair;", "parentCatalogId", "", "getSelect", "getSelectCount", "handleLevel0Click", "handleLevel1Click", "notifySelectChange", "updateSelect", "catalog", "isSelect", "list", "updateSelectView", "view", "Landroid/view/View;", "CallBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CatalogSelectAdapter extends BaseMultiItemQuickAdapter<CatalogWarp, BaseViewHolder> {
    private CallBack _callBack;
    private boolean _supAll;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/adapter/CatalogSelectAdapter$CallBack;", "", "onCheckCanSelect", "", "count", "", "item", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "position", "onSelectChange", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack {

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class DefaultImpls {
            public static boolean onCheckCanSelect(CallBack callBack, int i, CatalogWarp catalogWarp, int i2) {
                Intrinsics.checkNotNullParameter(callBack, "this");
                Intrinsics.checkNotNullParameter(catalogWarp, "item");
                return true;
            }
        }

        boolean onCheckCanSelect(int count, CatalogWarp item, int position);

        void onSelectChange(int count);
    }

    public CatalogSelectAdapter() {
        super(null, 1, 0 == true ? 1 : 0);
        addItemType(0, R.layout.taskrewardstu_rcv_item_catalog_level_0);
        addItemType(1, R.layout.taskrewardstu_rcv_item_catalog_level_1);
        setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CatalogSelectAdapter.m149_init_$lambda0(this.f$0, baseQuickAdapter, view, i);
            }
        });
    }

    private static final void m149_init_$lambda0(CatalogSelectAdapter catalogSelectAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(catalogSelectAdapter, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Object itemOrNull = baseQuickAdapter.getItemOrNull(i);
        CatalogWarp catalogWarp = itemOrNull instanceof CatalogWarp ? (CatalogWarp) itemOrNull : null;
        if (catalogWarp == null) {
            return;
        }
        int level = catalogWarp.getLevel();
        if (level != 0) {
            if (level != 1) {
                return;
            }
            catalogSelectAdapter.handleLevel1Click(catalogWarp, i);
        } else if (catalogSelectAdapter._supAll && catalogWarp.hasSon()) {
            catalogSelectAdapter.handleLevel0Click(catalogWarp, i);
        }
    }

    private final boolean checkCanSelect(CatalogWarp item, int position) {
        if (!this._supAll) {
            CallBack callBack = this._callBack;
            if (!(callBack != null && callBack.onCheckCanSelect(getSelectCount(), item, position))) {
                return false;
            }
        }
        return true;
    }

    private final void convertL0(BaseViewHolder holder, CatalogWarp item) {
        holder.setGone(R.id.iv_l0_select, (this._supAll && item.hasSon()) ? false : true);
        updateSelectView(holder.getView(R.id.iv_l0_select), item);
        int i = R.id.tv_l0_name;
        String catalogName = item.getCatalog().getCatalogName();
        if (catalogName == null) {
            catalogName = "";
        }
        holder.setText(i, catalogName);
    }

    private final void convertL1(BaseViewHolder holder, CatalogWarp item) {
        updateSelectView(holder.getView(R.id.iv_l1_select), item);
        int i = R.id.tv_l1_name;
        String catalogName = item.getCatalog().getCatalogName();
        if (catalogName == null) {
            catalogName = "";
        }
        holder.setText(i, catalogName);
        int successNum = item.getCatalog().getSuccessNum();
        if (successNum > 0) {
            holder.setText(R.id.tv_success_count, "已练" + successNum + (char) 27425);
            holder.setVisible(R.id.tv_success_count, true);
        } else {
            holder.setText(R.id.tv_success_count, "");
            holder.setGone(R.id.tv_success_count, true);
        }
        ((TextView) holder.getView(R.id.tv_l1_name)).requestLayout();
    }

    private final Pair<Integer, CatalogWarp> findTopLevel(String parentCatalogId) {
        Iterator it = getData().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(((CatalogWarp) it.next()).getCatalogId(), parentCatalogId)) {
                break;
            }
            i++;
        }
        if (i != -1) {
            return new Pair<>(Integer.valueOf(getHeaderLayoutCount() + i), getData().get(i));
        }
        return null;
    }

    private final void handleLevel0Click(CatalogWarp item, int position) {
        ArrayList arrayList;
        boolean z = !item.isSelect();
        List<CatalogWarp> child = item.getChild();
        if (child == null) {
            arrayList = null;
        } else {
            List<CatalogWarp> list = child;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((CatalogWarp) it.next()).getCatalogId());
            }
            arrayList = arrayList2;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            return;
        }
        Iterator<T> it2 = child.iterator();
        while (it2.hasNext()) {
            ((CatalogWarp) it2.next()).setSelect(z);
        }
        item.setSelect(z);
        notifyItemRangeChanged(position, arrayList.size() + 1, Boolean.valueOf(z));
        notifySelectChange();
    }

    private final void handleLevel1Click(CatalogWarp item, int position) {
        Pair<Integer, CatalogWarp> pairFindTopLevel;
        boolean z = !item.isSelect();
        if (!z || checkCanSelect(item, position)) {
            item.setSelect(z);
            notifyItemChanged(position, Boolean.valueOf(z));
            notifySelectChange();
            if (!this._supAll || (pairFindTopLevel = findTopLevel(item.getParentCatalogId())) == null) {
                return;
            }
            pairFindTopLevel.getSecond().bindSelectWithChild();
            notifyItemChanged(pairFindTopLevel.getFirst().intValue(), Boolean.valueOf(pairFindTopLevel.getSecond().isSelect()));
        }
    }

    private final void notifySelectChange() {
        CallBack callBack = this._callBack;
        if (callBack == null) {
            return;
        }
        callBack.onSelectChange(getSelectCount());
    }

    public static void updateSelect$default(CatalogSelectAdapter catalogSelectAdapter, CatalogWarp catalogWarp, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        catalogSelectAdapter.updateSelect(catalogWarp, z, z2);
    }

    public static void updateSelect$default(CatalogSelectAdapter catalogSelectAdapter, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        catalogSelectAdapter.updateSelect((List<CatalogWarp>) list, z, z2);
    }

    private final void updateSelectView(View view, CatalogWarp item) {
        view.setSelected(item.isSelect());
    }

    public final void bindCallBack(CallBack callBack) {
        this._callBack = callBack;
    }

    public final void bindData(List<CatalogWarp> data, boolean supAll) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._supAll = supAll;
        setList(data);
        notifySelectChange();
    }

    @Override
    protected void convert(BaseViewHolder holder, CatalogWarp item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 0) {
            convertL0(holder, item);
        } else {
            if (itemViewType != 1) {
                return;
            }
            convertL1(holder, item);
        }
    }

    protected void convert(BaseViewHolder holder, CatalogWarp item, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 0) {
            updateSelectView(holder.getView(R.id.iv_l0_select), item);
        } else {
            if (itemViewType != 1) {
                return;
            }
            updateSelectView(holder.getView(R.id.iv_l1_select), item);
        }
    }

    @Override
    public void convert(BaseViewHolder baseViewHolder, Object obj, List list) {
        convert(baseViewHolder, (CatalogWarp) obj, (List<? extends Object>) list);
    }

    public final List<CatalogWarp> getSelect() {
        Iterable data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            CatalogWarp catalogWarp = (CatalogWarp) obj;
            if (!catalogWarp.isTopLevel() && catalogWarp.isSelect()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int getSelectCount() {
        Iterable<CatalogWarp> data = getData();
        if ((data instanceof Collection) && ((Collection) data).isEmpty()) {
            return 0;
        }
        int i = 0;
        for (CatalogWarp catalogWarp : data) {
            if ((!catalogWarp.isTopLevel() && catalogWarp.isSelect()) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final void updateSelect(CatalogWarp catalog, boolean isSelect, boolean notifySelectChange) {
        CallBack callBack;
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        catalog.setSelect(isSelect);
        Iterator it = getData().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(((CatalogWarp) it.next()).getCatalogId(), catalog.getCatalogId())) {
                break;
            } else {
                i++;
            }
        }
        notifyItemChanged(i + getHeaderLayoutCount(), Boolean.valueOf(catalog.isSelect()));
        if (!notifySelectChange || (callBack = this._callBack) == null) {
            return;
        }
        callBack.onSelectChange(getSelectCount());
    }

    public final void updateSelect(List<CatalogWarp> list, boolean isSelect, boolean notifySelectChange) {
        CallBack callBack;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            updateSelect((CatalogWarp) it.next(), isSelect, false);
        }
        if (!notifySelectChange || (callBack = this._callBack) == null) {
            return;
        }
        callBack.onSelectChange(getSelectCount());
    }
}
