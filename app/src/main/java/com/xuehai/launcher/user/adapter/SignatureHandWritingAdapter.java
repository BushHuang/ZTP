package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.wwengine.hw.SelfAbsoluteLayout;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.user.R;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001a\u001bB\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\nH\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatureHandWritingAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "", "Lcom/xuehai/launcher/user/adapter/SignatureHandWritingAdapter$SignatureHandWritingHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "currentWritingIndex", "", "listener", "Lcom/xuehai/launcher/user/adapter/SignatureHandWritingAdapter$SignatureHandWritingListener;", "createViewHolder", "convertView", "Landroid/view/View;", "formatResult", "", "result", "getViewLayoutId", "onBindView", "", "holder", "value", "position", "setListener", "SignatureHandWritingHolder", "SignatureHandWritingListener", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureHandWritingAdapter extends BaseRecyclerAdapter<String, SignatureHandWritingHolder> {
    private int currentWritingIndex;
    private SignatureHandWritingListener listener;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatureHandWritingAdapter$SignatureHandWritingHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "flSelectBackground", "Landroid/widget/LinearLayout;", "getFlSelectBackground", "()Landroid/widget/LinearLayout;", "handWritingView", "Lcom/wwengine/hw/SelfAbsoluteLayout;", "getHandWritingView", "()Lcom/wwengine/hw/SelfAbsoluteLayout;", "tvRewriting", "Landroid/widget/TextView;", "getTvRewriting", "()Landroid/widget/TextView;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SignatureHandWritingHolder extends RecyclerView.ViewHolder {
        private final LinearLayout flSelectBackground;
        private final SelfAbsoluteLayout handWritingView;
        private final TextView tvRewriting;

        public SignatureHandWritingHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.salHandwriting);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.salHandwriting)");
            this.handWritingView = (SelfAbsoluteLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tvRewriting);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.tvRewriting)");
            this.tvRewriting = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.flSelectBackground);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.flSelectBackground)");
            this.flSelectBackground = (LinearLayout) viewFindViewById3;
        }

        public final LinearLayout getFlSelectBackground() {
            return this.flSelectBackground;
        }

        public final SelfAbsoluteLayout getHandWritingView() {
            return this.handWritingView;
        }

        public final TextView getTvRewriting() {
            return this.tvRewriting;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/adapter/SignatureHandWritingAdapter$SignatureHandWritingListener;", "", "onHandWritingResult", "", "charArray", "", "index", "", "onRewritingClick", "isSelected", "", "onStartWriting", "oldIndex", "currentIndex", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface SignatureHandWritingListener {
        void onHandWritingResult(char[] charArray, int index);

        void onRewritingClick(int index, boolean isSelected);

        void onStartWriting(int oldIndex, int currentIndex);
    }

    public SignatureHandWritingAdapter(Context context, Collection<String> collection) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collection, "data");
    }

    private final char[] formatResult(char[] result) {
        if (result.length >= 5) {
            return ArraysKt.copyOfRange(result, 0, 5);
        }
        char[] cArr = new char[5];
        int length = result.length;
        for (int i = 0; i < length; i++) {
            cArr[i] = result[i];
        }
        for (int length2 = result.length; length2 < 5; length2++) {
            cArr[length2] = ' ';
        }
        return cArr;
    }

    private static final void m1198onBindView$lambda0(SignatureHandWritingHolder signatureHandWritingHolder, SignatureHandWritingAdapter signatureHandWritingAdapter, int i, View view) {
        Intrinsics.checkNotNullParameter(signatureHandWritingHolder, "$holder");
        Intrinsics.checkNotNullParameter(signatureHandWritingAdapter, "this$0");
        signatureHandWritingHolder.getHandWritingView().resetRecognize();
        signatureHandWritingAdapter.notifyItemChanged(i);
        SignatureHandWritingListener signatureHandWritingListener = signatureHandWritingAdapter.listener;
        if (signatureHandWritingListener != null) {
            signatureHandWritingListener.onRewritingClick(i, i == signatureHandWritingAdapter.currentWritingIndex);
        }
    }

    private static final void m1199onBindView$lambda1(SignatureHandWritingAdapter signatureHandWritingAdapter, int i, char[] cArr, short[] sArr, int i2) {
        SignatureHandWritingListener signatureHandWritingListener;
        Intrinsics.checkNotNullParameter(signatureHandWritingAdapter, "this$0");
        if (cArr == null || (signatureHandWritingListener = signatureHandWritingAdapter.listener) == null) {
            return;
        }
        signatureHandWritingListener.onHandWritingResult(signatureHandWritingAdapter.formatResult(cArr), i);
    }

    private static final void m1200onBindView$lambda2(SignatureHandWritingAdapter signatureHandWritingAdapter, int i) {
        Intrinsics.checkNotNullParameter(signatureHandWritingAdapter, "this$0");
        int i2 = signatureHandWritingAdapter.currentWritingIndex;
        signatureHandWritingAdapter.currentWritingIndex = i;
        signatureHandWritingAdapter.notifyItemChanged(i2);
        signatureHandWritingAdapter.notifyItemChanged(signatureHandWritingAdapter.currentWritingIndex);
        SignatureHandWritingListener signatureHandWritingListener = signatureHandWritingAdapter.listener;
        if (signatureHandWritingListener != null) {
            signatureHandWritingListener.onStartWriting(i2, signatureHandWritingAdapter.currentWritingIndex);
        }
    }

    @Override
    public SignatureHandWritingHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new SignatureHandWritingHolder(convertView);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_signature_handwriting;
    }

    @Override
    public void onBindView(final SignatureHandWritingHolder holder, String value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getFlSelectBackground().setSelected(this.currentWritingIndex == position);
        holder.getTvRewriting().setVisibility(holder.getHandWritingView().mCount == 0 ? 4 : 0);
        holder.getTvRewriting().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SignatureHandWritingAdapter.m1198onBindView$lambda0(holder, this, position, view);
            }
        });
        holder.getHandWritingView().setCallBack(new SelfAbsoluteLayout.SelfResultCallBack() {
            @Override
            public final void result(char[] cArr, short[] sArr, int i) {
                SignatureHandWritingAdapter.m1199onBindView$lambda1(this.f$0, position, cArr, sArr, i);
            }
        });
        holder.getHandWritingView().setStartWritingCallBack(new SelfAbsoluteLayout.StartWritingCallBack() {
            @Override
            public final void startWriting() {
                SignatureHandWritingAdapter.m1200onBindView$lambda2(this.f$0, position);
            }
        });
    }

    public final void setListener(SignatureHandWritingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
