package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.utils.Fittings;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatrueFittingsAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/user/utils/Fittings;", "Lcom/xuehai/launcher/user/adapter/SignatrueFittingsAdapter$SignatureFittingsViewHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "SignatureFittingsViewHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatrueFittingsAdapter extends BaseRecyclerAdapter<Fittings, SignatureFittingsViewHolder> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatrueFittingsAdapter$SignatureFittingsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "iteView", "Landroid/view/View;", "(Landroid/view/View;)V", "tvKey", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getTvKey", "()Landroid/widget/TextView;", "tvValue", "getTvValue", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SignatureFittingsViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvKey;
        private final TextView tvValue;

        public SignatureFittingsViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "iteView");
            this.tvKey = (TextView) this.itemView.findViewById(R.id.tvKey);
            this.tvValue = (TextView) this.itemView.findViewById(R.id.tvValue);
        }

        public final TextView getTvKey() {
            return this.tvKey;
        }

        public final TextView getTvValue() {
            return this.tvValue;
        }
    }

    public SignatrueFittingsAdapter(Context context, Collection<Fittings> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collection, "data");
    }

    @Override
    public SignatureFittingsViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new SignatureFittingsViewHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_signature_fittings;
    }

    @Override
    public void onBindView(SignatureFittingsViewHolder holder, Fittings value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvKey().setText(value.getName());
        holder.getTvValue().setText('x' + value.getNum());
    }
}
