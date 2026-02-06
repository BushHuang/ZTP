package com.oneday.text.span;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.oneday.text.listener.AsyncImgReloadCallback;
import com.oneday.text.listener.ISpanClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\nJ \u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0006\u0010\u0014\u001a\u00020\fR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/oneday/text/span/ImageSpan;", "Lcom/oneday/text/span/AlignCenterImageSpan;", "drawable", "Landroid/graphics/drawable/Drawable;", "src", "", "clickListener", "Lcom/oneday/text/listener/ISpanClickListener;", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lcom/oneday/text/listener/ISpanClickListener;)V", "mAsyncImgReloadCallback", "Lcom/oneday/text/listener/AsyncImgReloadCallback;", "addReloadListener", "", "asyncImgReloadCallback", "onClick", "widget", "Landroid/widget/TextView;", "x", "", "y", "removeReloadListener", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class ImageSpan extends AlignCenterImageSpan {
    private AsyncImgReloadCallback mAsyncImgReloadCallback;

    public ImageSpan(Drawable drawable, String str, ISpanClickListener iSpanClickListener) {
        super(drawable, str, true, iSpanClickListener);
        Intrinsics.checkParameterIsNotNull(str, "src");
    }

    public final void addReloadListener(AsyncImgReloadCallback asyncImgReloadCallback) {
        this.mAsyncImgReloadCallback = asyncImgReloadCallback;
    }

    @Override
    public void onClick(TextView widget, float x, float y) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        super.onClick(widget, x, y);
        AsyncImgReloadCallback asyncImgReloadCallback = this.mAsyncImgReloadCallback;
        if (asyncImgReloadCallback != null) {
            asyncImgReloadCallback.onReload();
        }
        ISpanClickListener mClickListener = getMClickListener();
        if (mClickListener != null) {
            mClickListener.onImageSpanClick(this);
        }
    }

    public final void removeReloadListener() {
        this.mAsyncImgReloadCallback = (AsyncImgReloadCallback) null;
    }
}
