package com.xh.module.taskrewardstu.widget.clock;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.xh.module.taskrewardstu.R;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00162\b\b\u0002\u0010#\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020\u0007H\u0002J\u0012\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J4\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u00132\b\u0010*\u001a\u0004\u0018\u00010\u0013H\u0002J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0016H\u0002J\u0018\u0010,\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0016H\u0002J\u0010\u0010-\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010.\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0016H\u0002J\u0010\u0010/\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0002J\b\u00100\u001a\u00020\u000bH\u0002J\u0014\u00100\u001a\u0004\u0018\u00010\u00132\b\u00101\u001a\u0004\u0018\u00010\u0013H\u0002J\u0012\u00102\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0007H\u0014J(\u00106\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0014J\u0010\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u0007H\u0016R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/clock/WatchBoardView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "callback", "Lkotlin/Function0;", "", "getCallback", "()Lkotlin/jvm/functions/Function0;", "setCallback", "(Lkotlin/jvm/functions/Function0;)V", "handleFull", "", "hourPointer", "Landroid/graphics/drawable/Drawable;", "hourPointerFlip", "hourPointerOffsetRate", "", "invalidateTime", "", "minutePointer", "minutePointerFlip", "minutePointerOffsetRate", "secondPointer", "secondPointerFlip", "secondPointerOffsetRate", "watchBoard", "calculationPointerBound", "pointer", "offsetY", "w", "h", "draw", "canvas", "Landroid/graphics/Canvas;", "drawFillPointer", "degrees", "pointerFill", "drawHourPointer", "drawMinutePointer", "drawPointer", "drawSecondPointer", "drawWatchBoard", "fill", "drawable", "initAttrs", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", "oldw", "oldh", "setVisibility", "visibility", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WatchBoardView extends View {
    public Map<Integer, View> _$_findViewCache;
    private Function0<Unit> callback;
    private boolean handleFull;
    private Drawable hourPointer;
    private Drawable hourPointerFlip;
    private float hourPointerOffsetRate;
    private long invalidateTime;
    private Drawable minutePointer;
    private Drawable minutePointerFlip;
    private float minutePointerOffsetRate;
    private Drawable secondPointer;
    private Drawable secondPointerFlip;
    private float secondPointerOffsetRate;
    private Drawable watchBoard;

    public WatchBoardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public WatchBoardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public WatchBoardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.minutePointerOffsetRate = 0.10619469f;
        this.secondPointerOffsetRate = 0.13636364f;
        this.invalidateTime = 500L;
        initAttrs(attributeSet);
        fill();
    }

    public WatchBoardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void calculationPointerBound(Drawable pointer, float offsetY, int w, int h) {
        int height = ((int) (offsetY * h)) - (getHeight() / 2);
        pointer.setBounds((-w) / 2, height, w / 2, h + height);
    }

    static void calculationPointerBound$default(WatchBoardView watchBoardView, Drawable drawable, float f, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = drawable.getIntrinsicWidth();
        }
        if ((i3 & 8) != 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        watchBoardView.calculationPointerBound(drawable, f, i, i2);
    }

    private final void drawFillPointer(Canvas canvas, float degrees, float offsetY, Drawable pointer, Drawable pointerFill) {
        double d = degrees;
        boolean z = false;
        if (0.0d <= d && d <= 180.0d) {
            z = true;
        }
        if (!z && pointerFill != null) {
            pointer = pointerFill;
        }
        if (pointer == null) {
            return;
        }
        canvas.save();
        calculationPointerBound$default(this, pointer, offsetY, 0, 0, 12, null);
        canvas.rotate(degrees);
        pointer.draw(canvas);
        canvas.restore();
    }

    private final void drawHourPointer(Canvas canvas, float degrees) {
        drawFillPointer(canvas, degrees, this.hourPointerOffsetRate, this.hourPointer, this.hourPointerFlip);
    }

    private final void drawMinutePointer(Canvas canvas, float degrees) {
        drawFillPointer(canvas, degrees, this.minutePointerOffsetRate, this.minutePointer, this.minutePointerFlip);
    }

    private final void drawPointer(Canvas canvas) {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance()");
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        int i3 = calendar.get(13);
        float f = 60;
        float f2 = (i2 * 360.0f) / f;
        float f3 = 12;
        drawHourPointer(canvas, (((i % 12) * 360.0f) / f3) + (f2 / f3));
        drawMinutePointer(canvas, f2);
        drawSecondPointer(canvas, (i3 * 360.0f) / f);
    }

    private final void drawSecondPointer(Canvas canvas, float degrees) {
        drawFillPointer(canvas, degrees, this.secondPointerOffsetRate, this.secondPointer, this.secondPointerFlip);
    }

    private final void drawWatchBoard(Canvas canvas) {
        Drawable drawable = this.watchBoard;
        if (drawable == null) {
            return;
        }
        drawable.draw(canvas);
    }

    private final Drawable fill(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f = 2;
        canvas.scale(-1.0f, 1.0f, bitmapCreateBitmap.getWidth() / f, bitmapCreateBitmap.getHeight() / f);
        drawable.setBounds(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        drawable.draw(canvas);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapCreateBitmap);
        bitmapDrawable.setTargetDensity(canvas.getDensity());
        return bitmapDrawable;
    }

    private final void fill() {
        if (this.handleFull) {
            this.hourPointerFlip = fill(this.hourPointer);
            this.minutePointerFlip = fill(this.minutePointer);
            this.secondPointerFlip = fill(this.secondPointer);
        }
    }

    private final void initAttrs(AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.WatchBoardView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…styleable.WatchBoardView)");
        this.watchBoard = typedArrayObtainStyledAttributes.getDrawable(R.styleable.WatchBoardView_watchBoard);
        this.hourPointer = typedArrayObtainStyledAttributes.getDrawable(R.styleable.WatchBoardView_hourPointer);
        this.hourPointerOffsetRate = typedArrayObtainStyledAttributes.getFloat(R.styleable.WatchBoardView_hourPointerOffsetRate, 0.0f);
        this.minutePointer = typedArrayObtainStyledAttributes.getDrawable(R.styleable.WatchBoardView_minutePointer);
        this.minutePointerOffsetRate = typedArrayObtainStyledAttributes.getFloat(R.styleable.WatchBoardView_minutePointerOffsetRate, 0.0f);
        this.secondPointer = typedArrayObtainStyledAttributes.getDrawable(R.styleable.WatchBoardView_secondPointer);
        this.secondPointerOffsetRate = typedArrayObtainStyledAttributes.getFloat(R.styleable.WatchBoardView_secondPointerOffsetRate, 0.0f);
        this.invalidateTime = typedArrayObtainStyledAttributes.getInteger(R.styleable.WatchBoardView_invalidateTime, 500);
        this.handleFull = typedArrayObtainStyledAttributes.getBoolean(R.styleable.WatchBoardView_handleFull, false);
        typedArrayObtainStyledAttributes.recycle();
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
    public void draw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        super.draw(canvas);
        drawWatchBoard(canvas);
        canvas.save();
        float f = 2;
        canvas.translate(getWidth() / f, getHeight() / f);
        drawPointer(canvas);
        canvas.restore();
        if (isInEditMode()) {
            return;
        }
        postInvalidateDelayed(this.invalidateTime);
        Function0<Unit> function0 = this.callback;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public final Function0<Unit> getCallback() {
        return this.callback;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 0 || heightMeasureSpec == Integer.MIN_VALUE || heightMeasureSpec == 0) {
            throw new RuntimeException("必须要给一个明确值");
        }
        if (mode != 1073741824) {
            size = 0;
        }
        if (mode2 == 1073741824) {
            if (size != 0) {
                size2 = RangesKt.coerceAtLeast(size, size2);
            }
            size = size2;
        }
        setMeasuredDimension(size, size);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        Drawable drawable = this.watchBoard;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, w, h);
    }

    public final void setCallback(Function0<Unit> function0) {
        this.callback = function0;
    }

    @Override
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        invalidate();
    }
}
