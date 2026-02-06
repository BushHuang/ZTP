package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.user.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0006\u0010\u0019\u001a\u00020\u0002J\b\u0010\u001a\u001a\u00020\nH\u0016J \u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\nH\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatureContactAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "", "Lcom/xuehai/launcher/user/adapter/SignatureContactAdapter$SignatureContactViewHolder;", "context", "Landroid/content/Context;", "list", "", "(Landroid/content/Context;Ljava/util/List;)V", "choiceIndex", "", "getChoiceIndex", "()I", "setChoiceIndex", "(I)V", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getChoiced", "getViewLayoutId", "onBindView", "holder", "value", "position", "SignatureContactViewHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureContactAdapter extends BaseRecyclerAdapter<String, SignatureContactViewHolder> {
    private int choiceIndex;
    private Function1<? super String, Unit> onItemClickListener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatureContactAdapter$SignatureContactViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvContact", "Landroid/widget/TextView;", "getTvContact", "()Landroid/widget/TextView;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SignatureContactViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvContact;

        public SignatureContactViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.tvContact);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.tvContact)");
            this.tvContact = (TextView) viewFindViewById;
        }

        public final TextView getTvContact() {
            return this.tvContact;
        }
    }

    public SignatureContactAdapter(Context context, List<String> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        this.choiceIndex = -1;
    }

    private static final void m1197onBindView$lambda0(SignatureContactAdapter signatureContactAdapter, int i, String str, View view) {
        Intrinsics.checkNotNullParameter(signatureContactAdapter, "this$0");
        Intrinsics.checkNotNullParameter(str, "$value");
        int i2 = signatureContactAdapter.choiceIndex;
        if (i2 != i) {
            signatureContactAdapter.choiceIndex = i;
            signatureContactAdapter.notifyItemChanged(i2);
            signatureContactAdapter.notifyItemChanged(i);
            Function1<? super String, Unit> function1 = signatureContactAdapter.onItemClickListener;
            if (function1 != null) {
                function1.invoke(str);
            }
        }
    }

    @Override
    public SignatureContactViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new SignatureContactViewHolder(convertView);
    }

    public final int getChoiceIndex() {
        return this.choiceIndex;
    }

    public final String getChoiced() {
        int i = this.choiceIndex;
        if (i < 0 || i >= getDataList().size()) {
            return "";
        }
        String str = getDataList().get(this.choiceIndex);
        Intrinsics.checkNotNullExpressionValue(str, "{\n            dataList[choiceIndex]\n        }");
        return str;
    }

    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_signature_contact_choice;
    }

    @Override
    public void onBindView(SignatureContactViewHolder holder, final String value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvContact().setText(value);
        holder.getTvContact().setSelected(position == this.choiceIndex);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SignatureContactAdapter.m1197onBindView$lambda0(this.f$0, position, value, view);
            }
        });
    }

    public final void setChoiceIndex(int i) {
        this.choiceIndex = i;
    }

    public final void setOnItemClickListener(Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }
}
