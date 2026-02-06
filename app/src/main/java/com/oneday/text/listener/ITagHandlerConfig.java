package com.oneday.text.listener;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J)\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0010\b\u0000\u0010\t*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH&¢\u0006\u0002\u0010\rJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u0000H&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0005H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J\b\u0010\u0019\u001a\u00020\u0005H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u001cH&¨\u0006\u001d"}, d2 = {"Lcom/oneday/text/listener/ITagHandlerConfig;", "", "density", "", "formulaColor", "", "getAsyncImgCallback", "Lcom/oneday/text/listener/AsyncImgCallback;", "getHandler", "T", "Lcom/oneday/text/listener/ITagHandler;", "tag", "", "(Ljava/lang/String;)Lcom/oneday/text/listener/ITagHandler;", "getParentConfig", "getSpanClickListener", "Lcom/oneday/text/listener/ISpanClickListener;", "getSpannableBuilder", "Landroid/text/SpannableStringBuilder;", "imgAlpha", "imgScale", "maxShownHeight", "maxShownWidth", "targetView", "Landroid/widget/TextView;", "textColor", "textSize", "typeFace", "Landroid/graphics/Typeface;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public interface ITagHandlerConfig {
    float density();

    int formulaColor();

    AsyncImgCallback getAsyncImgCallback();

    <T extends ITagHandler<ITagHandlerConfig>> T getHandler(String tag);

    ITagHandlerConfig getParentConfig();

    ISpanClickListener getSpanClickListener();

    SpannableStringBuilder getSpannableBuilder();

    int imgAlpha();

    float imgScale();

    float maxShownHeight();

    float maxShownWidth();

    TextView targetView();

    int textColor();

    float textSize();

    Typeface typeFace();
}
