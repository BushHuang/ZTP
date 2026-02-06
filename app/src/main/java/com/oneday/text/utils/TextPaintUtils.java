package com.oneday.text.utils;

import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oneday/text/utils/TextPaintUtils;", "", "()V", "ADAPTATION_FONT_FEATURE_SETTINGS", "", "sPaint", "Landroid/text/TextPaint;", "getPaint", "textSize", "", "typeface", "Landroid/graphics/Typeface;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class TextPaintUtils {
    private static final String ADAPTATION_FONT_FEATURE_SETTINGS = "kern=0";
    public static final TextPaintUtils INSTANCE = new TextPaintUtils();
    private static final TextPaint sPaint;

    static {
        TextPaint textPaint = new TextPaint(193);
        sPaint = textPaint;
        textPaint.setHinting(0);
        if (Build.VERSION.SDK_INT >= 21) {
            sPaint.setFontFeatureSettings("kern=0");
        }
    }

    private TextPaintUtils() {
    }

    public final TextPaint getPaint(float textSize, Typeface typeface) {
        Intrinsics.checkParameterIsNotNull(typeface, "typeface");
        if (sPaint.getTextSize() != textSize) {
            sPaint.setTextSize(textSize);
        }
        if (sPaint.getTypeface() != typeface) {
            sPaint.setTypeface(typeface);
        }
        return sPaint;
    }
}
