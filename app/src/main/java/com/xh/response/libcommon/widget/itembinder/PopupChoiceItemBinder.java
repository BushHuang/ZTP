package com.xh.response.libcommon.widget.itembinder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drakeet.multitype.ItemViewBinder;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.widget.CommonItemClickCallBack;
import com.xh.response.libcommon.widget.MultiChoicePopWindow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/widget/itembinder/PopupChoiceItemBinder;", "Lcom/drakeet/multitype/ItemViewBinder;", "Lcom/xh/response/libcommon/widget/MultiChoicePopWindow$Item;", "Lcom/xh/response/libcommon/widget/itembinder/PopupChoiceItemBinder$ChildrenInfoViewHolder;", "callback", "Lcom/xh/response/libcommon/widget/CommonItemClickCallBack;", "(Lcom/xh/response/libcommon/widget/CommonItemClickCallBack;)V", "getCallback", "()Lcom/xh/response/libcommon/widget/CommonItemClickCallBack;", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "ChildrenInfoViewHolder", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PopupChoiceItemBinder extends ItemViewBinder<MultiChoicePopWindow.Item, ChildrenInfoViewHolder> {
    private final CommonItemClickCallBack<MultiChoicePopWindow.Item> callback;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/xh/response/libcommon/widget/itembinder/PopupChoiceItemBinder$ChildrenInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "line1", "kotlin.jvm.PlatformType", "getLine1", "()Landroid/view/View;", "textView", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ChildrenInfoViewHolder extends RecyclerView.ViewHolder {
        private final View line1;
        private final TextView textView;

        public ChildrenInfoViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.textView = (TextView) view.findViewById(R.id.tv_name);
            this.line1 = view.findViewById(R.id.line1);
        }

        public final View getLine1() {
            return this.line1;
        }

        public final TextView getTextView() {
            return this.textView;
        }
    }

    public PopupChoiceItemBinder(CommonItemClickCallBack<MultiChoicePopWindow.Item> commonItemClickCallBack) {
        this.callback = commonItemClickCallBack;
    }

    private static final void m286onBindViewHolder$lambda0(PopupChoiceItemBinder popupChoiceItemBinder, MultiChoicePopWindow.Item item, ChildrenInfoViewHolder childrenInfoViewHolder, View view) {
        Intrinsics.checkNotNullParameter(popupChoiceItemBinder, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        Intrinsics.checkNotNullParameter(childrenInfoViewHolder, "$holder");
        CommonItemClickCallBack<MultiChoicePopWindow.Item> commonItemClickCallBack = popupChoiceItemBinder.callback;
        if (commonItemClickCallBack == null) {
            return;
        }
        commonItemClickCallBack.onItemClick(item, childrenInfoViewHolder.getBindingAdapterPosition(), view);
    }

    public final CommonItemClickCallBack<MultiChoicePopWindow.Item> getCallback() {
        return this.callback;
    }

    @Override
    public void onBindViewHolder(final ChildrenInfoViewHolder holder, final MultiChoicePopWindow.Item item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getTextView().setText(item.getName());
        ViewExtendKt.show(holder.getLine1(), holder.getBindingAdapterPosition() != getAdapter().getLength() - 1);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PopupChoiceItemBinder.m286onBindViewHolder$lambda0(this.f$0, item, holder, view);
            }
        });
    }

    @Override
    public ChildrenInfoViewHolder onCreateViewHolder(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = inflater.inflate(R.layout.libcommon_item_popup_choice_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(\n      …      false\n            )");
        return new ChildrenInfoViewHolder(viewInflate);
    }
}
