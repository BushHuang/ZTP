package com.oneday.text.core;

import android.text.Layout;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import com.oneday.text.listener.OnSpanTouchListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J0\u0010\u0012\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0014J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J \u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J \u0010\u001e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/oneday/text/core/PowerTextMovementMethod;", "Landroid/text/method/ScrollingMovementMethod;", "()V", "CLICK", "", "DOWN", "FROM_BELOW", "Landroid/text/NoCopySpan$Concrete;", "UP", "action", "", "what", "widget", "Landroid/widget/TextView;", "buffer", "Landroid/text/Spannable;", "canSelectArbitrarily", "down", "handleMovementKey", "keyCode", "movementMetaState", "event", "Landroid/view/KeyEvent;", "initialize", "", "text", "left", "onTakeFocus", "view", "dir", "onTouchEvent", "Landroid/view/MotionEvent;", "right", "up", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class PowerTextMovementMethod extends ScrollingMovementMethod {
    private static final int CLICK = 1;
    private static final int DOWN = 3;
    private static final int UP = 2;
    public static final PowerTextMovementMethod INSTANCE = new PowerTextMovementMethod();
    private static final NoCopySpan.Concrete FROM_BELOW = new NoCopySpan.Concrete();

    private PowerTextMovementMethod() {
    }

    private final boolean action(int what, TextView widget, Spannable buffer) {
        Layout layout = widget.getLayout();
        int totalPaddingTop = widget.getTotalPaddingTop() + widget.getTotalPaddingBottom();
        int scrollY = widget.getScrollY();
        int height = (widget.getHeight() + scrollY) - totalPaddingTop;
        int lineForVertical = layout.getLineForVertical(scrollY);
        int lineForVertical2 = layout.getLineForVertical(height);
        int lineStart = layout.getLineStart(lineForVertical);
        int lineEnd = layout.getLineEnd(lineForVertical2);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) buffer.getSpans(lineStart, lineEnd, ClickableSpan.class);
        Spannable spannable = buffer;
        int selectionStart = Selection.getSelectionStart(spannable);
        int selectionEnd = Selection.getSelectionEnd(spannable);
        int iMin = Math.min(selectionStart, selectionEnd);
        int iMax = Math.max(selectionStart, selectionEnd);
        if (iMin < 0 && buffer.getSpanStart(FROM_BELOW) >= 0) {
            iMin = buffer.length();
            iMax = iMin;
        }
        if (iMin > lineEnd) {
            iMax = Integer.MAX_VALUE;
            iMin = Integer.MAX_VALUE;
        }
        int spanStart = -1;
        if (iMax < lineStart) {
            iMax = -1;
            iMin = -1;
        }
        if (what != 1) {
            if (what == 2) {
                int i = -1;
                for (ClickableSpan clickableSpan : clickableSpanArr) {
                    int spanEnd = buffer.getSpanEnd(clickableSpan);
                    if ((spanEnd < iMax || iMin == iMax) && spanEnd > i) {
                        spanStart = buffer.getSpanStart(clickableSpan);
                        i = spanEnd;
                    }
                }
                if (spanStart >= 0) {
                    Selection.setSelection(buffer, i, spanStart);
                    return true;
                }
            } else if (what == 3) {
                int spanEnd2 = Integer.MAX_VALUE;
                int i2 = Integer.MAX_VALUE;
                for (ClickableSpan clickableSpan2 : clickableSpanArr) {
                    int spanStart2 = buffer.getSpanStart(clickableSpan2);
                    if ((spanStart2 > iMin || iMin == iMax) && spanStart2 < i2) {
                        spanEnd2 = buffer.getSpanEnd(clickableSpan2);
                        i2 = spanStart2;
                    }
                }
                if (spanEnd2 < Integer.MAX_VALUE) {
                    Selection.setSelection(buffer, i2, spanEnd2);
                    return true;
                }
            }
        } else if (iMin != iMax && ((ClickableSpan[]) buffer.getSpans(iMin, iMax, ClickableSpan.class)).length == 1) {
        }
        return false;
    }

    @Override
    public boolean canSelectArbitrarily() {
        return true;
    }

    @Override
    protected boolean down(TextView widget, Spannable buffer) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        if (action(3, widget, buffer)) {
            return true;
        }
        return super.down(widget, buffer);
    }

    @Override
    protected boolean handleMovementKey(TextView widget, Spannable buffer, int keyCode, int movementMetaState, KeyEvent event) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        Intrinsics.checkParameterIsNotNull(event, "event");
        if ((keyCode == 23 || keyCode == 66) && KeyEvent.metaStateHasNoModifiers(movementMetaState) && event.getAction() == 0 && event.getRepeatCount() == 0 && action(1, widget, buffer)) {
            return true;
        }
        return super.handleMovementKey(widget, buffer, keyCode, movementMetaState, event);
    }

    @Override
    public void initialize(TextView widget, Spannable text) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Selection.removeSelection(text);
        text.removeSpan(FROM_BELOW);
    }

    @Override
    protected boolean left(TextView widget, Spannable buffer) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        if (action(2, widget, buffer)) {
            return true;
        }
        return super.left(widget, buffer);
    }

    @Override
    public void onTakeFocus(TextView view, Spannable text, int dir) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Selection.removeSelection(text);
        if ((dir & 1) != 0) {
            text.setSpan(FROM_BELOW, 0, 0, 34);
        } else {
            text.removeSpan(FROM_BELOW);
        }
    }

    @Override
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        Intrinsics.checkParameterIsNotNull(event, "event");
        int action = event.getAction();
        if (action == 1 || action == 0 || action == 2) {
            float x = event.getX();
            float totalPaddingLeft = (x - widget.getTotalPaddingLeft()) + widget.getScrollX();
            float y = (event.getY() - widget.getTotalPaddingTop()) + widget.getScrollY();
            Layout layout = widget.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) y), totalPaddingLeft);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) null;
            OnSpanTouchListener[] onSpanTouchListenerArr = (OnSpanTouchListener[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, OnSpanTouchListener.class);
            if (onSpanTouchListenerArr == null) {
                clickableSpanArr = (ClickableSpan[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (onSpanTouchListenerArr != null) {
                    if (!(onSpanTouchListenerArr.length == 0)) {
                        OnSpanTouchListener onSpanTouchListener = onSpanTouchListenerArr[0];
                        if (onSpanTouchListener.onTouchEvent(widget, buffer, event)) {
                            widget.invalidate();
                        } else if (action == 1) {
                            if (!onSpanTouchListener.isCanClick() || !onSpanTouchListener.containIn(totalPaddingLeft, y)) {
                                return false;
                            }
                            onSpanTouchListener.onClick(widget, totalPaddingLeft, y);
                            widget.invalidate();
                        }
                        return true;
                    }
                }
                if (clickableSpanArr != null) {
                    if (!(clickableSpanArr.length == 0)) {
                        if (action == 1) {
                            clickableSpanArr[0].onClick(widget);
                        }
                        return true;
                    }
                }
            } else {
                if (onSpanTouchListenerArr.length == 0) {
                }
                if (onSpanTouchListenerArr != null) {
                }
                if (clickableSpanArr != null) {
                }
            }
        }
        return super.onTouchEvent(widget, buffer, event);
    }

    @Override
    protected boolean right(TextView widget, Spannable buffer) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        if (action(3, widget, buffer)) {
            return true;
        }
        return super.right(widget, buffer);
    }

    @Override
    protected boolean up(TextView widget, Spannable buffer) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        if (action(2, widget, buffer)) {
            return true;
        }
        return super.up(widget, buffer);
    }
}
