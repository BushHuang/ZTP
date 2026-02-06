package com.xuehai.launcher.application.applock.unlock;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0014\u0015B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/UnlockKeyboardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/xuehai/launcher/application/applock/unlock/UnlockKeyboardAdapter$UnlockKeyboardViewHolder;", "keyboardListener", "Lcom/xuehai/launcher/application/applock/unlock/UnlockKeyboardAdapter$KeyboardListener;", "(Lcom/xuehai/launcher/application/applock/unlock/UnlockKeyboardAdapter$KeyboardListener;)V", "getKeyboardListener", "()Lcom/xuehai/launcher/application/applock/unlock/UnlockKeyboardAdapter$KeyboardListener;", "setKeyboardListener", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "p0", "Landroid/view/ViewGroup;", "p1", "positionToNum", "KeyboardListener", "UnlockKeyboardViewHolder", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UnlockKeyboardAdapter extends RecyclerView.Adapter<UnlockKeyboardViewHolder> {
    private KeyboardListener keyboardListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/UnlockKeyboardAdapter$KeyboardListener;", "", "onClear", "", "onDelete", "onNumInput", "num", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface KeyboardListener {
        void onClear();

        void onDelete();

        void onNumInput(int num);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/UnlockKeyboardAdapter$UnlockKeyboardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "ivSymbol", "Landroid/widget/ImageView;", "getIvSymbol", "()Landroid/widget/ImageView;", "tvNum", "Landroid/widget/TextView;", "getTvNum", "()Landroid/widget/TextView;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UnlockKeyboardViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivSymbol;
        private final TextView tvNum;

        public UnlockKeyboardViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.iv_symbol);
            Intrinsics.checkNotNull(viewFindViewById);
            this.ivSymbol = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_num);
            Intrinsics.checkNotNull(viewFindViewById2);
            this.tvNum = (TextView) viewFindViewById2;
        }

        public final ImageView getIvSymbol() {
            return this.ivSymbol;
        }

        public final TextView getTvNum() {
            return this.tvNum;
        }
    }

    public UnlockKeyboardAdapter(KeyboardListener keyboardListener) {
        Intrinsics.checkNotNullParameter(keyboardListener, "keyboardListener");
        this.keyboardListener = keyboardListener;
    }

    private static final void m357onBindViewHolder$lambda0(UnlockKeyboardAdapter unlockKeyboardAdapter, int i, View view) {
        Intrinsics.checkNotNullParameter(unlockKeyboardAdapter, "this$0");
        unlockKeyboardAdapter.keyboardListener.onNumInput(unlockKeyboardAdapter.positionToNum(i));
    }

    private static final void m358onBindViewHolder$lambda1(UnlockKeyboardAdapter unlockKeyboardAdapter, View view) {
        Intrinsics.checkNotNullParameter(unlockKeyboardAdapter, "this$0");
        unlockKeyboardAdapter.keyboardListener.onClear();
    }

    private static final void m359onBindViewHolder$lambda2(UnlockKeyboardAdapter unlockKeyboardAdapter, View view) {
        Intrinsics.checkNotNullParameter(unlockKeyboardAdapter, "this$0");
        unlockKeyboardAdapter.keyboardListener.onDelete();
    }

    private final int positionToNum(int position) {
        return position >= 0 && position < 9 ? position + 1 : position == 10 ? 0 : -1;
    }

    @Override
    public int getLength() {
        return 12;
    }

    public final KeyboardListener getKeyboardListener() {
        return this.keyboardListener;
    }

    @Override
    public void onBindViewHolder(UnlockKeyboardViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = true;
        if (!(position >= 0 && position < 9) && position != 10) {
            z = false;
        }
        if (z) {
            holder.getTvNum().setText(String.valueOf(positionToNum(position)));
            holder.getTvNum().setTextSize(32.0f);
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UnlockKeyboardAdapter.m357onBindViewHolder$lambda0(this.f$0, position, view);
                }
            });
        } else if (position == 9) {
            holder.getTvNum().setText("清除");
            holder.getTvNum().setTextSize(26.0f);
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UnlockKeyboardAdapter.m358onBindViewHolder$lambda1(this.f$0, view);
                }
            });
        } else if (position == 11) {
            holder.getIvSymbol().setImageResource(R.drawable.delete_btn);
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UnlockKeyboardAdapter.m359onBindViewHolder$lambda2(this.f$0, view);
                }
            });
        }
    }

    @Override
    public UnlockKeyboardViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewInflate = LayoutInflater.from(p0.getContext()).inflate(R.layout.item_unlock_keyboard, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(p0.context).inflate…lock_keyboard, p0, false)");
        return new UnlockKeyboardViewHolder(viewInflate);
    }

    public final void setKeyboardListener(KeyboardListener keyboardListener) {
        Intrinsics.checkNotNullParameter(keyboardListener, "<set-?>");
        this.keyboardListener = keyboardListener;
    }
}
