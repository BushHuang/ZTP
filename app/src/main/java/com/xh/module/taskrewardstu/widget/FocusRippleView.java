package com.xh.module.taskrewardstu.widget;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.xh.module.taskrewardstu.R;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0017\u0018\u00002\u00020\u0001:\u00014B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020,H\u0002J\u0006\u0010-\u001a\u00020%J\u0010\u0010.\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0014J\u0016\u0010/\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u00100\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u00101\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u00102\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u00103\u001a\u00020%R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/FocusRippleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "centerX", "centerY", "defaultCircleWidth", "", "defaultStrokeWidth", "max", "maxTime", "", "min", "paint", "Landroid/graphics/Paint;", "task", "com/xh/module/taskrewardstu/widget/FocusRippleView$task$1", "Lcom/xh/module/taskrewardstu/widget/FocusRippleView$task$1;", "timeEnd", "Lcom/xh/module/taskrewardstu/widget/FocusRippleView$IMaxTimeEndBack;", "getTimeEnd", "()Lcom/xh/module/taskrewardstu/widget/FocusRippleView$IMaxTimeEndBack;", "setTimeEnd", "(Lcom/xh/module/taskrewardstu/widget/FocusRippleView$IMaxTimeEndBack;)V", "timer", "Ljava/util/Timer;", "getTimer", "()Ljava/util/Timer;", "total", "drawCenter", "", "canvas", "Landroid/graphics/Canvas;", "drawPicture", "drawProcess", "drawTextPaint", "isAppOnForeground", "", "onDestroy", "onDraw", "setAlpha", "setDefaultCircleWidth", "setDefaultStrokeWidth", "setMaxTime", "start", "IMaxTimeEndBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FocusRippleView extends View {
    public Map<Integer, View> _$_findViewCache;
    private int centerX;
    private int centerY;
    private float defaultCircleWidth;
    private float defaultStrokeWidth;
    private int max;
    private long maxTime;
    private int min;
    private Paint paint;
    private FocusRippleView$task$1 task;
    private IMaxTimeEndBack timeEnd;
    private final Timer timer;
    private long total;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/FocusRippleView$IMaxTimeEndBack;", "", "timeEnd", "", "max", "", "showDialog", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface IMaxTimeEndBack {
        void timeEnd(long max, boolean showDialog);
    }

    public FocusRippleView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FocusRippleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FocusRippleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.max = 51;
        this.min = 26;
        this.defaultCircleWidth = getResources().getDimension(R.dimen.dp_156);
        this.defaultStrokeWidth = getResources().getDimension(R.dimen.dp_12);
        this.maxTime = 7200L;
        this.timer = new Timer();
        this.task = new FocusRippleView$task$1(this);
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setAntiAlias(true);
        this.paint.setColor(-1);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FocusRippleView);
        this.defaultCircleWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.FocusRippleView_default_circle_width, this.defaultCircleWidth);
        this.defaultStrokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.FocusRippleView_default_stroke_width, this.defaultStrokeWidth);
        this.maxTime = typedArrayObtainStyledAttributes.getInt(R.styleable.FocusRippleView_max_time, (int) this.maxTime);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void drawCenter(Canvas canvas) {
        this.paint.setStrokeWidth(this.defaultStrokeWidth);
        this.paint.setAlpha(this.max);
        canvas.drawCircle(this.centerX, this.centerY, this.defaultCircleWidth, this.paint);
    }

    private final void drawPicture(Canvas canvas) {
        if (this.centerX == 0) {
            this.centerX = getWidth() / 2;
            this.centerY = getHeight() / 2;
        }
        drawCenter(canvas);
    }

    private final void drawProcess(Canvas canvas) {
        this.paint.setStrokeWidth(this.defaultStrokeWidth);
        this.paint.setAlpha(255);
        long j = (360 * this.total) / this.maxTime;
        if (j < 0) {
            j = 0;
        }
        canvas.drawArc(new RectF((getWidth() / 2) - this.defaultCircleWidth, (getWidth() / 2) - this.defaultCircleWidth, (getWidth() / 2) + this.defaultCircleWidth, (getWidth() / 2) + this.defaultCircleWidth), 270, j, false, this.paint);
    }

    private final void drawTextPaint(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(1.0f);
        paint.setTextSize(getResources().getDimension(R.dimen.sp_40));
        paint.setTypeface(FontProvider.getTypeface(FontType.SANS_MEDIUM));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = this.centerY + (((fontMetrics.bottom - fontMetrics.top) / 2.0f) - fontMetrics.bottom);
        paint.setTextAlign(Paint.Align.CENTER);
        long j = this.total;
        long j2 = this.maxTime;
        if (j > j2) {
            j = j2;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        long j3 = 60;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j3), Long.valueOf(j % j3)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        canvas.drawText(str, this.centerX, f, paint);
    }

    private final boolean isAppOnForeground() {
        Object systemService = XhBaseApplication.getXhBaseApplication().getSystemService("activity");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        String packageName = XhBaseApplication.getXhBaseApplication().getPackageName();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            Intrinsics.checkNotNullExpressionValue(runningAppProcessInfo, "runningAppProcesses");
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = runningAppProcessInfo;
            if (TextUtils.equals(runningAppProcessInfo2.processName, packageName) && runningAppProcessInfo2.importance == 100) {
                return true;
            }
        }
        return false;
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

    public final IMaxTimeEndBack getTimeEnd() {
        return this.timeEnd;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public final void onDestroy() {
        try {
            this.timer.cancel();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        drawPicture(canvas);
        drawProcess(canvas);
        drawTextPaint(canvas);
    }

    public final void setAlpha(int max, int min) {
        this.max = max;
        this.min = min;
    }

    public final void setDefaultCircleWidth(float defaultCircleWidth) {
        this.defaultCircleWidth = defaultCircleWidth;
    }

    public final void setDefaultStrokeWidth(float defaultStrokeWidth) {
        this.defaultStrokeWidth = defaultStrokeWidth;
    }

    public final void setMaxTime(long maxTime) {
        this.maxTime = maxTime;
    }

    public final void setTimeEnd(IMaxTimeEndBack iMaxTimeEndBack) {
        this.timeEnd = iMaxTimeEndBack;
    }

    public final void start() {
        this.timer.scheduleAtFixedRate(this.task, 0L, 1000L);
    }
}
