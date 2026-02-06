package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.user.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\nH\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\nH\u0016J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignaturePreviewAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "", "Lcom/xuehai/launcher/user/adapter/SignaturePreviewAdapter$SignaturePreviewHolder;", "context", "Landroid/content/Context;", "datas", "", "(Landroid/content/Context;Ljava/util/List;)V", "currentWritingIndex", "", "createViewHolder", "convertView", "Landroid/view/View;", "getCurrentWritingIndex", "getViewLayoutId", "onBindView", "", "holder", "value", "position", "setCurrentWritingIndex", "index", "SignaturePreviewHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignaturePreviewAdapter extends BaseRecyclerAdapter<String, SignaturePreviewHolder> {
    private int currentWritingIndex;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignaturePreviewAdapter$SignaturePreviewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "tvPreview", "Landroid/widget/TextView;", "getTvPreview", "()Landroid/widget/TextView;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SignaturePreviewHolder extends RecyclerView.ViewHolder {
        private final TextView tvPreview;

        public SignaturePreviewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tvPreview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.tvPreview)");
            this.tvPreview = (TextView) viewFindViewById;
        }

        public final TextView getTvPreview() {
            return this.tvPreview;
        }
    }

    public SignaturePreviewAdapter(Context context, List<String> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "datas");
        this.currentWritingIndex = -1;
    }

    @Override
    public SignaturePreviewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new SignaturePreviewHolder(convertView);
    }

    public final int getCurrentWritingIndex() {
        return this.currentWritingIndex;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_signature_preview;
    }

    @Override
    public void onBindView(SignaturePreviewHolder holder, String value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvPreview().setText(value);
        holder.getTvPreview().setSelected(position == this.currentWritingIndex);
    }

    public final void setCurrentWritingIndex(int index) {
        int i = this.currentWritingIndex;
        this.currentWritingIndex = index;
        if (i >= 0) {
            notifyItemChanged(i);
        }
        notifyItemChanged(this.currentWritingIndex);
    }
}
