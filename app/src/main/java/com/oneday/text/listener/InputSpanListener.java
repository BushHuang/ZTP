package com.oneday.text.listener;

import android.widget.TextView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\tH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0007H&J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&¨\u0006\u0016"}, d2 = {"Lcom/oneday/text/listener/InputSpanListener;", "Lcom/oneday/text/listener/OnSpanTouchListener;", "commitText", "", "textView", "Landroid/widget/TextView;", "text", "", "delChar", "", "dpadLeft", "dpadRight", "finishComposingText", "forwardDelChar", "getLimitLength", "", "getText", "setComposingText", "setFocus", "isFocus", "x", "", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public interface InputSpanListener extends OnSpanTouchListener {
    boolean commitText(TextView textView, String text);

    void delChar();

    void dpadLeft();

    void dpadRight();

    void finishComposingText();

    void forwardDelChar();

    int getLimitLength();

    String getText();

    boolean setComposingText(TextView textView, String text);

    void setFocus(boolean isFocus, float x);
}
