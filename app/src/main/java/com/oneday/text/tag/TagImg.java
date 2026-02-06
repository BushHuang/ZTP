package com.oneday.text.tag;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.oneday.text.drawable.AsyncBitmapDrawable;
import com.oneday.text.listener.AsyncImgCallback;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.span.ImageSpan;
import com.oneday.text.utils.AttributesUtils;
import com.oneday.text.utils.GlideUtils;
import com.oneday.text.utils.ImgUtils;
import com.oneday.text.utils.SizeUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Node;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0004J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0004J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/oneday/text/tag/TagImg;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "()V", "mDimens", "", "getMDimens", "()[F", "mImgCounter", "", "adaptationDimens", "", "srcWidth", "", "srcHeight", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "getBase64Drawable", "Landroid/graphics/drawable/Drawable;", "source", "", "width", "height", "processSrc", "start", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagImg<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    private final float[] mDimens;
    private int mImgCounter;

    public TagImg() {
        super("img");
        this.mDimens = new float[2];
    }

    private final Drawable getBase64Drawable(String source, float width, float height) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) source, "base64,", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return null;
        }
        int i = iIndexOf$default + 7;
        if (source == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = source.substring(i);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        float imgScale = getImgScale();
        float f = 0;
        if (width > f && height > f) {
            int[] iArrAdaptationDimens = adaptationDimens(width, height);
            return ImgUtils.INSTANCE.convertBase64ToDrawable(strSubstring, iArrAdaptationDimens[0], iArrAdaptationDimens[1], imgScale, imgScale);
        }
        Bitmap bitmapConvertBase64ToBitmap = ImgUtils.INSTANCE.convertBase64ToBitmap(strSubstring);
        if (bitmapConvertBase64ToBitmap == null) {
            return null;
        }
        int[] iArrAdaptationDimens2 = adaptationDimens(bitmapConvertBase64ToBitmap.getWidth(), bitmapConvertBase64ToBitmap.getHeight());
        return ImgUtils.INSTANCE.convertBitmapToDrawable(bitmapConvertBase64ToBitmap, iArrAdaptationDimens2[0], iArrAdaptationDimens2[1], imgScale, imgScale);
    }

    protected final int[] adaptationDimens(float srcWidth, float srcHeight) {
        return SizeUtils.INSTANCE.adaptationDimens(srcWidth, srcHeight, getDensity() * getImgScale(), getMaxShownWidth(), getMaxShownHeight());
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        this.mImgCounter++;
    }

    protected final float[] getMDimens() {
        return this.mDimens;
    }

    protected final void processSrc(SpannableStringBuilder text, Node node) throws Resources.NotFoundException {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        float[] fArr = this.mDimens;
        float f = fArr[0];
        float f2 = fArr[1];
        String str = node.attributes().get("src");
        int imgAlpha = getImgAlpha();
        Intrinsics.checkExpressionValueIsNotNull(str, "src");
        if (StringsKt.startsWith$default(str, "data:img/", false, 2, (Object) null) || StringsKt.startsWith$default(str, "data:image/", false, 2, (Object) null)) {
            Drawable base64Drawable = getBase64Drawable(str, f, f2);
            if (base64Drawable == null) {
                base64Drawable = Resources.getSystem().getDrawable(Resources.getSystem().getIdentifier("unknown_image", "drawable", "android"));
                Intrinsics.checkExpressionValueIsNotNull(base64Drawable, "d");
                base64Drawable.setBounds(0, 0, base64Drawable.getIntrinsicWidth(), base64Drawable.getIntrinsicHeight());
            }
            base64Drawable.setAlpha(imgAlpha);
            handleAlignCenterImageSpan(text, new ImageSpan(base64Drawable, str, getMConfig().getSpanClickListener()));
            return;
        }
        int[] iArrAdaptationDimens = adaptationDimens(f, f2);
        AsyncBitmapDrawable asyncBitmapDrawable = new AsyncBitmapDrawable(str, iArrAdaptationDimens[0], iArrAdaptationDimens[1]);
        asyncBitmapDrawable.setAlpha(imgAlpha);
        asyncBitmapDrawable.setCallback(getTargetView());
        ImageSpan imageSpan = new ImageSpan(asyncBitmapDrawable, str, getMConfig().getSpanClickListener());
        AsyncImgCallback asyncImgCallback = getMConfig().getAsyncImgCallback();
        if (asyncImgCallback != null) {
            asyncImgCallback.onLoadStarted(asyncBitmapDrawable);
        }
        GlideUtils.INSTANCE.load(str, imageSpan, asyncBitmapDrawable, f, f2, getMaxShownWidth(), getMaxShownHeight(), getImgScale(), getDensity(), asyncImgCallback);
        handleAlignCenterImageSpan(text, imageSpan);
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) throws Resources.NotFoundException {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        AttributesUtils attributesUtils = AttributesUtils.INSTANCE;
        Attributes attributes = node.attributes();
        Intrinsics.checkExpressionValueIsNotNull(attributes, "node.attributes()");
        attributesUtils.analysisWidthHeight(attributes, this.mDimens);
        processSrc(text, node);
    }
}
