package com.xh.module.taskrewardstu.widget.ptc;

import android.widget.TextView;
import com.oneday.text.listener.OnSpanTouchListener;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\tH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0007H&J \u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u001a\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/ptc/CustomInputSpanListener;", "Lcom/oneday/text/listener/OnSpanTouchListener;", "commitText", "", "textView", "Landroid/widget/TextView;", "text", "", "delChar", "", "dpadLeft", "dpadRight", "finishComposingText", "forwardDelChar", "getLimitLength", "", "getText", "initFocus", "widget", "isFocus", "x", "", "setComposingText", "setFocus", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface CustomInputSpanListener extends OnSpanTouchListener {
    boolean commitText(TextView textView, String text);

    void delChar();

    void dpadLeft();

    void dpadRight();

    void finishComposingText();

    void forwardDelChar();

    int getLimitLength();

    String getText();

    void initFocus(TextView widget, boolean isFocus, float x);

    boolean setComposingText(TextView textView, String text);

    void setFocus(boolean isFocus, float x);
}
