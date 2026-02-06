package com.oneday.text.span;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Spannable;
import android.text.style.DynamicDrawableSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.TextView;
import com.oneday.text.listener.ISpanClickListener;
import com.oneday.text.listener.OnSpanTouchListener;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001HB\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rB\u0019\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012B\u0011\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0013B\u000f\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0014B+\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\u0019B!\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u001aB\u0019\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u001bJ\u0018\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0016JP\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\u0006\u00104\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u000207H\u0016J\n\u00108\u001a\u0004\u0018\u00010\u000fH\u0016J2\u00109\u001a\u00020\f2\u0006\u00106\u001a\u0002072\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010=\u001a\u00020-2\u0006\u0010>\u001a\u00020?2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0016J \u0010@\u001a\u00020\u00162\u0006\u0010>\u001a\u00020?2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020-2\b\u0010F\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010G\u001a\u00020-2\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0018X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/oneday/text/span/AlignCenterImageSpan;", "Landroid/text/style/DynamicDrawableSpan;", "Lcom/oneday/text/listener/OnSpanTouchListener;", "context", "Landroid/content/Context;", "b", "Landroid/graphics/Bitmap;", "(Landroid/content/Context;Landroid/graphics/Bitmap;)V", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;)V", "resourceId", "", "(Landroid/content/Context;I)V", "d", "Landroid/graphics/drawable/Drawable;", "source", "", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "(Landroid/graphics/drawable/Drawable;)V", "(Ljava/lang/String;)V", "isCanClick", "", "clickListener", "Lcom/oneday/text/listener/ISpanClickListener;", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;ZLcom/oneday/text/listener/ISpanClickListener;)V", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Z)V", "(Landroid/graphics/drawable/Drawable;Z)V", "mClickListener", "getMClickListener", "()Lcom/oneday/text/listener/ISpanClickListener;", "setMClickListener", "(Lcom/oneday/text/listener/ISpanClickListener;)V", "mContentUri", "mContext", "mDrawable", "mIsCanClick", "mResourceId", "Ljava/lang/Integer;", "mSrc", "containIn", "x", "", "y", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "top", "bottom", "paint", "Landroid/graphics/Paint;", "getDrawable", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "getSource", "onClick", "widget", "Landroid/widget/TextView;", "onTouchEvent", "buffer", "Landroid/text/Spannable;", "event", "Landroid/view/MotionEvent;", "setDrawable", "drawable", "setSource", "Companion", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class AlignCenterImageSpan extends DynamicDrawableSpan implements OnSpanTouchListener {
    public static final int ALIGN_CENTER = 2;
    private static final String TAG = AlignCenterImageSpan.class.getSimpleName();
    private ISpanClickListener mClickListener;
    private final Uri mContentUri;
    private final Context mContext;
    private Drawable mDrawable;
    private boolean mIsCanClick;
    private final Integer mResourceId;
    private String mSrc;

    public AlignCenterImageSpan(Context context, int i) {
        super(2);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.mContentUri = (Uri) null;
        this.mContext = context;
        this.mResourceId = Integer.valueOf(i);
    }

    public AlignCenterImageSpan(Context context, Bitmap bitmap) {
        super(2);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(bitmap, "b");
        this.mContentUri = (Uri) null;
        this.mResourceId = (Integer) null;
        this.mContext = context;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        this.mDrawable = bitmapDrawable;
        int intrinsicWidth = bitmapDrawable != null ? bitmapDrawable.getIntrinsicWidth() : 0;
        Drawable drawable = this.mDrawable;
        int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
        Drawable drawable2 = this.mDrawable;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
    }

    public AlignCenterImageSpan(Context context, Uri uri) {
        super(2);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        this.mResourceId = (Integer) null;
        this.mContext = context;
        this.mContentUri = uri;
        this.mSrc = uri.toString();
    }

    public AlignCenterImageSpan(Drawable drawable) {
        this(drawable, "");
    }

    public AlignCenterImageSpan(Drawable drawable, String str) {
        super(2);
        Intrinsics.checkParameterIsNotNull(str, "source");
        this.mContentUri = (Uri) null;
        this.mResourceId = (Integer) null;
        this.mContext = (Context) null;
        this.mDrawable = drawable;
        this.mSrc = str;
    }

    public AlignCenterImageSpan(Drawable drawable, String str, boolean z) {
        this(drawable, str, z, null);
        Intrinsics.checkParameterIsNotNull(str, "source");
    }

    public AlignCenterImageSpan(Drawable drawable, String str, boolean z, ISpanClickListener iSpanClickListener) {
        this(drawable, str);
        Intrinsics.checkParameterIsNotNull(str, "source");
        this.mIsCanClick = z;
        this.mClickListener = iSpanClickListener;
    }

    public AlignCenterImageSpan(Drawable drawable, boolean z) {
        this(drawable, "", z);
    }

    public AlignCenterImageSpan(String str) {
        this((Drawable) null, str);
        Intrinsics.checkParameterIsNotNull(str, "source");
    }

    @Override
    public boolean containIn(float x, float y) {
        return true;
    }

    @Override
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) throws Resources.NotFoundException, IOException {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        Drawable drawable = getDrawable();
        if (drawable != null) {
            canvas.save();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int i = bottom - drawable.getBounds().bottom;
            if (this.mVerticalAlignment == 1) {
                i -= fontMetricsInt.descent;
            } else if (this.mVerticalAlignment == 2) {
                i = (((fontMetricsInt.descent + y) + (y + fontMetricsInt.ascent)) / 2) - (drawable.getBounds().bottom / 2);
            }
            canvas.translate(x, i);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public Drawable getDrawable() throws Resources.NotFoundException, IOException {
        Context context;
        Context context2;
        BitmapDrawable bitmapDrawable;
        Exception e;
        Drawable drawable = (Drawable) null;
        Drawable drawable2 = this.mDrawable;
        if (drawable2 != null) {
            return drawable2;
        }
        if (this.mContentUri == null || (context2 = this.mContext) == null) {
            if (this.mResourceId == null || (context = this.mContext) == null) {
                return drawable;
            }
            try {
                drawable = context.getResources().getDrawable(this.mResourceId.intValue());
                if (drawable == null) {
                    Intrinsics.throwNpe();
                }
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                return drawable;
            } catch (Exception unused) {
                Log.e("sms", "Unable to find resource: " + this.mResourceId);
                return drawable;
            }
        }
        InputStream inputStreamOpenInputStream = (InputStream) null;
        try {
            try {
                inputStreamOpenInputStream = context2.getContentResolver().openInputStream(this.mContentUri);
                bitmapDrawable = new BitmapDrawable(this.mContext.getResources(), BitmapFactory.decodeStream(inputStreamOpenInputStream));
                try {
                    bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            return bitmapDrawable;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    Log.e("sms", "Failed to loaded content " + this.mContentUri, e);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e4) {
                            e = e4;
                            e.printStackTrace();
                            return bitmapDrawable;
                        }
                    }
                    return bitmapDrawable;
                }
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            bitmapDrawable = drawable;
            e = e6;
        }
        return bitmapDrawable;
    }

    protected final ISpanClickListener getMClickListener() {
        return this.mClickListener;
    }

    @Override
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) throws Resources.NotFoundException, IOException {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Drawable drawable = getDrawable();
        if (drawable == null) {
            Log.e(TAG, "getDrawable() == null!");
            return 0;
        }
        Rect bounds = drawable.getBounds();
        if (fm != null) {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int i = (fontMetricsInt.bottom - fontMetricsInt.top) / 2;
            int i2 = (bounds.bottom - bounds.top) / 2;
            int i3 = -(i2 + i);
            int i4 = i2 - i;
            fm.ascent = i3;
            fm.top = i3;
            fm.bottom = i4;
            fm.descent = i4;
        }
        return bounds.right;
    }

    public final String getMSrc() {
        return this.mSrc;
    }

    @Override
    public boolean getMIsCanClick() {
        return this.mIsCanClick;
    }

    @Override
    public void onClick(TextView widget, float x, float y) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
    }

    @Override
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        Intrinsics.checkParameterIsNotNull(event, "event");
        return false;
    }

    public final void setDrawable(Drawable drawable) {
        this.mDrawable = drawable;
    }

    protected final void setMClickListener(ISpanClickListener iSpanClickListener) {
        this.mClickListener = iSpanClickListener;
    }

    public final void setSource(String source) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        this.mSrc = source;
    }
}
