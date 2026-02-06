package com.xuehai.launcher.common.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB+\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0014H\u0002J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0014J\u000e\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000eR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/common/widget/ShadowLayerView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "bitmap", "Landroid/graphics/Bitmap;", "bmpHeight", "bmpWidth", "normalBlurMaskFilter", "Landroid/graphics/BlurMaskFilter;", "padding", "", "paint", "Landroid/graphics/Paint;", "getShadowBmp", "source", "radius", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setImageBitmap", "bmp", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ShadowLayerView extends View {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Bitmap bitmap;
    private int bmpHeight;
    private int bmpWidth;
    private final BlurMaskFilter normalBlurMaskFilter;
    private final float padding;
    private final Paint paint;

    public ShadowLayerView(Context context) {
        super(context);
        this.paint = new Paint();
        this.padding = 30.0f;
        setLayerType(1, null);
        this.paint.setAntiAlias(true);
        this.paint.setColor(Color.parseColor("#0F486E"));
        this.paint.setAlpha(33);
        this.normalBlurMaskFilter = new BlurMaskFilter(15.0f, BlurMaskFilter.Blur.NORMAL);
    }

    public ShadowLayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
        this.padding = 30.0f;
        setLayerType(1, null);
        this.paint.setAntiAlias(true);
        this.paint.setColor(Color.parseColor("#0F486E"));
        this.paint.setAlpha(33);
        this.normalBlurMaskFilter = new BlurMaskFilter(15.0f, BlurMaskFilter.Blur.NORMAL);
    }

    public ShadowLayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.paint = new Paint();
        this.padding = 30.0f;
        setLayerType(1, null);
        this.paint.setAntiAlias(true);
        this.paint.setColor(Color.parseColor("#0F486E"));
        this.paint.setAlpha(33);
        this.normalBlurMaskFilter = new BlurMaskFilter(15.0f, BlurMaskFilter.Blur.NORMAL);
    }

    public ShadowLayerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.paint = new Paint();
        this.padding = 30.0f;
        setLayerType(1, null);
        this.paint.setAntiAlias(true);
        this.paint.setColor(Color.parseColor("#0F486E"));
        this.paint.setAlpha(33);
        this.normalBlurMaskFilter = new BlurMaskFilter(15.0f, BlurMaskFilter.Blur.NORMAL);
    }

    private final Bitmap getShadowBmp(Bitmap source, float radius) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, source.getWidth(), source.getHeight());
        RectF rectF = new RectF(rect);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, radius, radius, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(source, rect, rect, paint);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "paintingBoard");
        return bitmapCreateBitmap;
    }

    private static final void m550setImageBitmap$lambda0(ShadowLayerView shadowLayerView, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(shadowLayerView, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bmp");
        shadowLayerView.bitmap = Bitmap.createScaledBitmap(bitmap, Math.max(shadowLayerView.bmpWidth, 82), Math.max(shadowLayerView.bmpHeight, 82), true);
        shadowLayerView.invalidate();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            this.paint.setMaskFilter(this.normalBlurMaskFilter);
            if (canvas != null) {
                canvas.drawBitmap(bitmap.extractAlpha(), this.padding * 0.5f, 12.0f, this.paint);
            }
            if (canvas != null) {
                canvas.drawBitmap(bitmap, this.padding * 0.5f, 5.0f, (Paint) null);
            }
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.bmpWidth = View.MeasureSpec.getSize(widthMeasureSpec) - ((int) Math.ceil(this.padding));
        this.bmpHeight = View.MeasureSpec.getSize(heightMeasureSpec) - ((int) Math.ceil(this.padding));
    }

    public final void setImageBitmap(final Bitmap bmp) {
        Intrinsics.checkNotNullParameter(bmp, "bmp");
        post(new Runnable() {
            @Override
            public final void run() {
                ShadowLayerView.m550setImageBitmap$lambda0(this.f$0, bmp);
            }
        });
    }
}
