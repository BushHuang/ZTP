package com.xh.module.taskrewardstu.widget.ptc.span;

import android.text.Spannable;
import android.view.MotionEvent;
import android.widget.TextView;
import com.oneday.text.listener.OnSpanTouchListener;
import com.oneday.text.span.TextSpan;
import com.xh.module.taskrewardstu.widget.ptc.ICustomSubSpanClickListener;
import com.xh.module.taskrewardstu.widget.ptc.SectionClickHolder;
import com.xh.module.taskrewardstu.widget.ptc.tag.CustomTagHandler;

public class SubSectionSpan<T extends CustomTagHandler> extends TextSpan implements OnSpanTouchListener {
    private SectionClickHolder mSectionHolder;
    private T mT;

    public SubSectionSpan(float f, SectionClickHolder sectionClickHolder, T t) {
        super(f, sectionClickHolder.color);
        this.mSectionHolder = sectionClickHolder;
        this.mT = t;
    }

    @Override
    public boolean containIn(float f, float f2) {
        return true;
    }

    public SectionClickHolder getSectionHolder() {
        return this.mSectionHolder;
    }

    @Override
    public boolean isCanClick() {
        return this.mSectionHolder.isCanChange;
    }

    @Override
    public void onClick(TextView textView, float f, float f2) {
        T t = this.mT;
        ICustomSubSpanClickListener subSpanClickListener = t == null ? null : t.getSubSpanClickListener();
        if (subSpanClickListener != null) {
            subSpanClickListener.onSubSectionClick(this);
        }
    }

    @Override
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return false;
    }

    public void updateSectionColor() {
        setColor(this.mSectionHolder.color);
    }
}
