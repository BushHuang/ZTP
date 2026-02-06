package com.xuehai.launcher.common.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xuehai.launcher.common.adapter.BaseOtherViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00042\u00020\u0005B\u001f\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t¢\u0006\u0002\u0010\nJ%\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/common/adapter/BaseOtherRecyclerAdapter;", "T", "VH", "Lcom/xuehai/launcher/common/adapter/BaseOtherViewHolder;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/module/LoadMoreModule;", "layoutResId", "", "data", "", "(ILjava/util/List;)V", "bindHolder", "", "holder", "value", "position", "(Lcom/xuehai/launcher/common/adapter/BaseOtherViewHolder;Ljava/lang/Object;I)V", "convert", "helper", "item", "(Lcom/xuehai/launcher/common/adapter/BaseOtherViewHolder;Ljava/lang/Object;)V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseOtherRecyclerAdapter<T, VH extends BaseOtherViewHolder> extends BaseQuickAdapter<T, VH> implements LoadMoreModule {
    public BaseOtherRecyclerAdapter(int i, List<T> list) {
        super(i, list);
    }

    @Override
    public BaseLoadMoreModule addLoadMoreModule(BaseQuickAdapter<?, ?> baseQuickAdapter) {
        return LoadMoreModule.DefaultImpls.addLoadMoreModule(this, baseQuickAdapter);
    }

    public abstract void bindHolder(VH holder, T value, int position);

    @Override
    public void convert(BaseViewHolder baseViewHolder, Object obj) {
        convert((BaseOtherRecyclerAdapter<T, VH>) baseViewHolder, (BaseOtherViewHolder) obj);
    }

    protected void convert(VH helper, T item) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        bindHolder(helper, item, helper.getAdapterPosition() - getHeaderLayoutCount());
    }
}
