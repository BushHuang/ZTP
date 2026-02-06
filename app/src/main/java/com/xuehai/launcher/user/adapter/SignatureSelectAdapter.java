package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.user.R;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\fH\u0002J\u0018\u0010\u001a\u001a\u00020\u000f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001cH\u0016J\"\u0010\u001d\u001a\u00020\u000f2\u001a\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatureSelectAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "", "Lcom/xuehai/launcher/user/adapter/SignatureSelectAdapter$SignatureSelectHolder;", "context", "Landroid/content/Context;", "datas", "", "(Landroid/content/Context;Ljava/util/List;)V", "currentSelect", "", "isShowTip", "", "listener", "Lkotlin/Function2;", "", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "onBindView", "holder", "value", "position", "selectItem", "isAuto", "setDataList", "list", "", "setOnItemSelectedListener", "onItemClickListener", "SignatureSelectHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureSelectAdapter extends BaseRecyclerAdapter<Character, SignatureSelectHolder> {
    private int currentSelect;
    private boolean isShowTip;
    private Function2<? super Character, ? super Boolean, Unit> listener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatureSelectAdapter$SignatureSelectHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "ivTip", "Landroid/widget/ImageView;", "getIvTip", "()Landroid/widget/ImageView;", "tagSelect", "getTagSelect", "()Landroid/view/View;", "tvSelect", "Landroid/widget/TextView;", "getTvSelect", "()Landroid/widget/TextView;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SignatureSelectHolder extends RecyclerView.ViewHolder {
        private final ImageView ivTip;
        private final View tagSelect;
        private final TextView tvSelect;

        public SignatureSelectHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tvSelect);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.tvSelect)");
            this.tvSelect = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tagSelect);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.tagSelect)");
            this.tagSelect = viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.iv_tips);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.iv_tips)");
            this.ivTip = (ImageView) viewFindViewById3;
        }

        public final ImageView getIvTip() {
            return this.ivTip;
        }

        public final View getTagSelect() {
            return this.tagSelect;
        }

        public final TextView getTvSelect() {
            return this.tvSelect;
        }
    }

    public SignatureSelectAdapter(Context context, List<Character> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "datas");
        this.currentSelect = -1;
        this.isShowTip = true;
    }

    private static final void m1203onBindView$lambda0(SignatureSelectAdapter signatureSelectAdapter, int i, View view) {
        Intrinsics.checkNotNullParameter(signatureSelectAdapter, "this$0");
        signatureSelectAdapter.selectItem(i, false);
    }

    private static final void m1204onBindView$lambda1(SignatureSelectAdapter signatureSelectAdapter, int i, View view) {
        Intrinsics.checkNotNullParameter(signatureSelectAdapter, "this$0");
        signatureSelectAdapter.isShowTip = false;
        signatureSelectAdapter.notifyItemChanged(i);
    }

    private final void selectItem(int position, boolean isAuto) {
        int i = this.currentSelect;
        this.currentSelect = position;
        notifyItemChanged(i);
        notifyItemChanged(this.currentSelect);
        Function2<? super Character, ? super Boolean, Unit> function2 = this.listener;
        if (function2 != null) {
            Character ch = getDataList().get(this.currentSelect);
            Intrinsics.checkNotNullExpressionValue(ch, "dataList[currentSelect]");
            function2.invoke(ch, Boolean.valueOf(isAuto));
        }
    }

    @Override
    public SignatureSelectHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new SignatureSelectHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_signature_select;
    }

    @Override
    public void onBindView(RecyclerView.ViewHolder viewHolder, Character ch, int i) {
        onBindView((SignatureSelectHolder) viewHolder, ch.charValue(), i);
    }

    public void onBindView(SignatureSelectHolder holder, char value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getTvSelect().setText(String.valueOf(value));
        holder.getTagSelect().setSelected(position == this.currentSelect);
        holder.getTvSelect().setSelected(position == this.currentSelect);
        if (position < 5 || !this.isShowTip) {
            holder.getIvTip().setVisibility(8);
            holder.getTvSelect().setVisibility(0);
        } else {
            holder.getIvTip().setVisibility(0);
            holder.getTvSelect().setVisibility(8);
        }
        if (position >= 5) {
            holder.itemView.setBackgroundResource(R.drawable.bg_rarely_word);
        } else {
            holder.itemView.setBackground(null);
        }
        holder.getTvSelect().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SignatureSelectAdapter.m1203onBindView$lambda0(this.f$0, position, view);
            }
        });
        holder.getIvTip().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SignatureSelectAdapter.m1204onBindView$lambda1(this.f$0, position, view);
            }
        });
    }

    @Override
    public void setDataList(Collection<Character> list) {
        super.setDataList(list);
        if (list != null && (!list.isEmpty())) {
            selectItem(0, true);
        }
        this.isShowTip = true;
    }

    public final void setOnItemSelectedListener(Function2<? super Character, ? super Boolean, Unit> onItemClickListener) {
        this.listener = onItemClickListener;
    }
}
