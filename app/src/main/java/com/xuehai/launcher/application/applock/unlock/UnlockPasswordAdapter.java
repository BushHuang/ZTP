package com.xuehai.launcher.application.applock.unlock;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/UnlockPasswordAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/xuehai/launcher/application/applock/unlock/UnlockPasswordAdapter$UnlockPasswordViewHolder;", "length", "", "(I)V", "intputLength", "getLength", "()I", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "p0", "Landroid/view/ViewGroup;", "p1", "setInputLengthAndRefresh", "UnlockPasswordViewHolder", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UnlockPasswordAdapter extends RecyclerView.Adapter<UnlockPasswordViewHolder> {
    private int intputLength;
    private final int length;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/UnlockPasswordAdapter$UnlockPasswordViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "ivPassword", "Landroid/widget/ImageView;", "getIvPassword", "()Landroid/widget/ImageView;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UnlockPasswordViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivPassword;

        public UnlockPasswordViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.ivPassword);
            Intrinsics.checkNotNull(viewFindViewById);
            this.ivPassword = (ImageView) viewFindViewById;
        }

        public final ImageView getIvPassword() {
            return this.ivPassword;
        }
    }

    public UnlockPasswordAdapter(int i) {
        this.length = i;
    }

    @Override
    public int getLength() {
        return this.length;
    }

    public final int getLength() {
        return this.length;
    }

    @Override
    public void onBindViewHolder(UnlockPasswordViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getIvPassword().setSelected(position < this.intputLength);
    }

    @Override
    public UnlockPasswordViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewInflate = LayoutInflater.from(p0.getContext()).inflate(R.layout.item_unlock_password, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(p0.context).inflate…lock_password, p0, false)");
        return new UnlockPasswordViewHolder(viewInflate);
    }

    public final void setInputLengthAndRefresh(int intputLength) {
        this.intputLength = intputLength;
        notifyDataSetChanged();
    }
}
