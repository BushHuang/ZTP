package com.xuehai.launcher.common.widget;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/widget/TextSpan;", "Landroid/text/style/CharacterStyle;", "textSize", "", "color", "", "(FI)V", "getColor", "()I", "setColor", "(I)V", "getTextSize", "()F", "setTextSize", "(F)V", "updateDrawState", "", "tp", "Landroid/text/TextPaint;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class TextSpan extends CharacterStyle {
    private int color;
    private float textSize;

    public TextSpan(float f, int i) {
        this.textSize = f;
        this.color = i;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setTextSize(float f) {
        this.textSize = f;
    }

    @Override
    public void updateDrawState(TextPaint tp) {
        Intrinsics.checkNotNullParameter(tp, "tp");
        tp.setTextSize(this.textSize);
        tp.setColor(this.color);
    }
}
