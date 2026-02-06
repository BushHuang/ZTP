package com.oneday.text.listener;

import android.text.Spannable;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011"}, d2 = {"Lcom/oneday/text/listener/OnSpanTouchListener;", "", "containIn", "", "x", "", "y", "isCanClick", "onClick", "", "widget", "Landroid/widget/TextView;", "onTouchEvent", "buffer", "Landroid/text/Spannable;", "event", "Landroid/view/MotionEvent;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public interface OnSpanTouchListener {
    boolean containIn(float x, float y);

    boolean isCanClick();

    void onClick(TextView widget, float x, float y);

    boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event);
}
