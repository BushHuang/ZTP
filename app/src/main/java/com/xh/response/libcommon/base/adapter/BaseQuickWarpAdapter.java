package com.xh.response.libcommon.base.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B#\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u000eJ\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xh/response/libcommon/base/adapter/BaseQuickWarpAdapter;", "T", "VH", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "layoutResId", "", "data", "", "(ILjava/util/List;)V", "bindViewClickListener", "", "viewHolder", "viewType", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "bindViewShakeClickListener", "isOpenShakeClick", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseQuickWarpAdapter<T, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {
    private final int layoutResId;

    public BaseQuickWarpAdapter(int i) {
        this(i, null, 2, 0 == true ? 1 : 0);
    }

    public BaseQuickWarpAdapter(int i, List<T> list) {
        super(i, list);
        this.layoutResId = i;
    }

    public BaseQuickWarpAdapter(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    private static final boolean m278bindViewShakeClickListener$lambda2$lambda1(BaseViewHolder baseViewHolder, BaseQuickWarpAdapter baseQuickWarpAdapter, View view) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "$viewHolder");
        Intrinsics.checkNotNullParameter(baseQuickWarpAdapter, "this$0");
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        int headerLayoutCount = bindingAdapterPosition - baseQuickWarpAdapter.getHeaderLayoutCount();
        Intrinsics.checkNotNullExpressionValue(view, "v");
        return baseQuickWarpAdapter.setOnItemLongClick(view, headerLayoutCount);
    }

    private static final boolean m279bindViewShakeClickListener$lambda7$lambda6$lambda5(BaseViewHolder baseViewHolder, BaseQuickWarpAdapter baseQuickWarpAdapter, View view) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "$viewHolder");
        Intrinsics.checkNotNullParameter(baseQuickWarpAdapter, "this$0");
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        int headerLayoutCount = bindingAdapterPosition - baseQuickWarpAdapter.getHeaderLayoutCount();
        Intrinsics.checkNotNullExpressionValue(view, "v");
        return baseQuickWarpAdapter.setOnItemChildLongClick(view, headerLayoutCount);
    }

    @Override
    protected void bindViewClickListener(VH viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (isOpenShakeClick()) {
            bindViewShakeClickListener(viewHolder, viewType);
        } else {
            super.bindViewClickListener(viewHolder, viewType);
        }
    }

    public void bindViewShakeClickListener(final VH viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (getMOnItemClickListener() != null) {
            ViewExtendKt.shakeClickNoMsg(viewHolder.itemView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "v");
                    int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
                    if (bindingAdapterPosition != -1) {
                        this.setOnItemClick(view, bindingAdapterPosition - this.getHeaderLayoutCount());
                    }
                }
            });
        }
        if (getMOnItemLongClickListener() != null) {
            viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    return BaseQuickWarpAdapter.m278bindViewShakeClickListener$lambda2$lambda1(viewHolder, this, view);
                }
            });
        }
        if (getMOnItemChildClickListener() != null) {
            Iterator<Integer> it = getChildClickViewIds().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                View view = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(next, "id");
                View viewFindViewById = view.findViewById(next.intValue());
                if (viewFindViewById != null) {
                    if (!viewFindViewById.isClickable()) {
                        viewFindViewById.setClickable(true);
                    }
                    ViewExtendKt.shakeClickNoMsg(viewFindViewById, new Function1<View, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(View view2) {
                            invoke2(view2);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(View view2) {
                            Intrinsics.checkNotNullParameter(view2, "v");
                            int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
                            if (bindingAdapterPosition != -1) {
                                this.setOnItemChildClick(view2, bindingAdapterPosition - this.getHeaderLayoutCount());
                            }
                        }
                    });
                }
            }
        }
        if (getMOnItemChildLongClickListener() == null) {
            return;
        }
        Iterator<Integer> it2 = getChildLongClickViewIds().iterator();
        while (it2.hasNext()) {
            Integer next2 = it2.next();
            View view2 = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(next2, "id");
            View viewFindViewById2 = view2.findViewById(next2.intValue());
            if (viewFindViewById2 != null) {
                if (!viewFindViewById2.isLongClickable()) {
                    viewFindViewById2.setLongClickable(true);
                }
                viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view3) {
                        return BaseQuickWarpAdapter.m279bindViewShakeClickListener$lambda7$lambda6$lambda5(viewHolder, this, view3);
                    }
                });
            }
        }
    }

    public boolean isOpenShakeClick() {
        return true;
    }
}
