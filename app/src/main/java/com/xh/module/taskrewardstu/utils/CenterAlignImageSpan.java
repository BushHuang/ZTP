package com.xh.module.taskrewardstu.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;

public class CenterAlignImageSpan extends DynamicDrawableSpan {
    private Init init;
    private Context mContext;
    private Drawable mDrawable;
    private WeakReference<Drawable> mDrawableRef;
    private int mResourceId;
    private View.OnClickListener onClickListener;
    private int paddingLeft;
    private int paddingRight;

    public interface Init {
        Drawable handel(Drawable drawable, int i);
    }

    public CenterAlignImageSpan(Context context, int i) {
        super(1);
        this.mContext = context;
        this.mResourceId = i;
    }

    public CenterAlignImageSpan(Context context, Drawable drawable) {
        super(1);
        this.mContext = context;
        this.mResourceId = -1;
        this.mDrawable = drawable;
    }

    private Drawable getCachedDrawable() throws Resources.NotFoundException {
        WeakReference<Drawable> weakReference = this.mDrawableRef;
        Drawable drawable = weakReference != null ? weakReference.get() : null;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = getDrawable();
        this.mDrawableRef = new WeakReference<>(drawable2);
        return drawable2;
    }

    public void changeResId(int i) {
        if (this.mResourceId != i) {
            this.mDrawable = null;
            this.mDrawableRef = null;
            this.mResourceId = i;
        }
    }

    @Override
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) throws Resources.NotFoundException {
        Drawable cachedDrawable = getCachedDrawable();
        Rect bounds = cachedDrawable.getBounds();
        int i6 = bounds.bottom - bounds.top;
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.translate(f + this.paddingLeft, ((i4 + fontMetricsInt.descent) - ((fontMetricsInt.descent - fontMetricsInt.ascent) / 2)) - (i6 / 2));
        cachedDrawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public Drawable getDrawable() throws Resources.NotFoundException {
        Drawable drawable = this.mDrawable;
        if (drawable == null) {
            drawable = null;
            try {
                drawable = this.mContext.getResources().getDrawable(this.mResourceId);
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                if (this.init != null) {
                    this.init.handel(drawable, this.mResourceId);
                }
            } catch (Exception unused) {
                Log.e("ImageSpan", "Unable to find resource: " + this.mResourceId);
            }
        }
        return drawable;
    }

    public int getResourceId() {
        return this.mResourceId;
    }

    @Override
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return getDrawable().getBounds().right + this.paddingLeft + this.paddingRight;
    }

    public void setInit(Init init) {
        this.init = init;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setPadding(int i, int i2) {
        this.paddingLeft = i;
        this.paddingRight = i2;
    }

    public void setPaddingLeft(int i) {
        this.paddingLeft = i;
    }

    public void setPaddingRight(int i) {
        this.paddingRight = i;
    }
}
