package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.user.R;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatrueDeviceInfosAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "", "", "Lcom/xuehai/launcher/user/adapter/SignatrueDeviceInfosAdapter$SignatureDeviceInfoViewHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "SignatureDeviceInfoViewHolder", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatrueDeviceInfosAdapter extends BaseRecyclerAdapter<Map.Entry<? extends String, ? extends String>, SignatureDeviceInfoViewHolder> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatrueDeviceInfosAdapter$SignatureDeviceInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "iteView", "Landroid/view/View;", "(Landroid/view/View;)V", "tvKey", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getTvKey", "()Landroid/widget/TextView;", "tvValue", "getTvValue", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SignatureDeviceInfoViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvKey;
        private final TextView tvValue;

        public SignatureDeviceInfoViewHolder(View view) {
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

    public SignatrueDeviceInfosAdapter(Context context, Collection<? extends Map.Entry<String, String>> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collection, "data");
    }

    @Override
    public SignatureDeviceInfoViewHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new SignatureDeviceInfoViewHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_signature_device_info;
    }

    @Override
    public void onBindView(RecyclerView.ViewHolder viewHolder, Map.Entry<? extends String, ? extends String> entry, int i) {
        onBindView((SignatureDeviceInfoViewHolder) viewHolder, (Map.Entry<String, String>) entry, i);
    }

    public void onBindView(SignatureDeviceInfoViewHolder holder, Map.Entry<String, String> value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getTvKey().setText(value.getKey());
        holder.getTvValue().setText(value.getValue());
    }
}
