package com.xh.response.libcommon.widget.tab;

import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016J;\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H&¢\u0006\u0002\u0010\u0017J)\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0002\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0016H\u0016¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u0016H\u0016J\u0015\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00028\u0000H&¢\u0006\u0002\u0010 J\u001c\u0010!\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\"\u001a\u00020#H\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006$"}, d2 = {"Lcom/xh/response/libcommon/widget/tab/BaseTabAdapter2;", "T", "", "data", "", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "setData", "bindTextView", "", "textView", "Landroid/widget/TextView;", "isSelect", "", "stl", "Lcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout2;", "convert", "view", "Landroid/view/View;", "item", "position", "", "(Landroid/view/View;Ljava/lang/Object;IZLcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout2;)V", "createAndBindView", "(Ljava/lang/Object;ILcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout2;)Landroid/view/View;", "getIndicatorWidth", "", "getItem", "(I)Ljava/lang/Object;", "getItemCount", "getLayoutId", "(Ljava/lang/Object;)I", "measureText", "text", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseTabAdapter2<T> {
    private List<? extends T> data;

    public BaseTabAdapter2(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "data");
        this.data = list;
    }

    public static float measureText$default(BaseTabAdapter2 baseTabAdapter2, TextView textView, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureText");
        }
        if ((i & 2) != 0) {
            str = String.valueOf(textView == null ? null : textView.getText());
        }
        return baseTabAdapter2.measureText(textView, str);
    }

    public void bindTextView(TextView textView, boolean isSelect, LibSimpleTabLayout2<T> stl) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(stl, "stl");
        textView.setTextColor(stl.getTextColor(isSelect));
        textView.setTextSize(0, stl.getTextSize(isSelect));
    }

    public abstract void convert(View view, T item, int position, boolean isSelect, LibSimpleTabLayout2<T> stl);

    public final View createAndBindView(T item, int position, LibSimpleTabLayout2<T> stl) {
        Intrinsics.checkNotNullParameter(stl, "stl");
        View viewInflate = View.inflate(stl.getContext(), getLayoutId(item), null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        convert(viewInflate, item, position, stl.isSelect(position), stl);
        return viewInflate;
    }

    public final List<T> getData() {
        return this.data;
    }

    public float getIndicatorWidth(int position, View view) {
        return 0.0f;
    }

    public T getItem(int position) {
        return this.data.get(position);
    }

    public int getItemCount() {
        return this.data.size();
    }

    public abstract int getLayoutId(T item);

    public float measureText(TextView textView, String text) {
        TextPaint paint;
        Intrinsics.checkNotNullParameter(text, "text");
        if (textView == null || (paint = textView.getPaint()) == null) {
            return 0.0f;
        }
        return paint.measureText(text);
    }

    public final void setData(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }
}
