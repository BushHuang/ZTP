package com.xh.module.taskrewardstu.camera.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.camera.helper.SensorLightHelper;
import com.xh.xhcore.common.util.DensityUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u00019B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0007J\u000e\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u00020(H\u0002J\u000e\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020,J\u001e\u00100\u001a\u00020(2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0007J\b\u00102\u001a\u00020(H\u0014J\u0018\u00103\u001a\u00020(2\u0006\u00101\u001a\u00020\u00072\b\b\u0002\u00104\u001a\u00020\nJ\u0018\u00105\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00072\b\b\u0002\u00104\u001a\u00020\nJ\u0006\u00106\u001a\u00020(J\u000e\u00107\u001a\u00020(2\u0006\u00108\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b$\u0010%¨\u0006:"}, d2 = {"Lcom/xh/module/taskrewardstu/camera/dialog/ExposureView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "autoLight", "", "hideRun", "Ljava/lang/Runnable;", "isInit", "lastVal", "getLastVal", "()I", "setLastVal", "(I)V", "mCallBack", "Lcom/xh/module/taskrewardstu/camera/dialog/ExposureView$CallBack;", "getMCallBack", "()Lcom/xh/module/taskrewardstu/camera/dialog/ExposureView$CallBack;", "setMCallBack", "(Lcom/xh/module/taskrewardstu/camera/dialog/ExposureView$CallBack;)V", "margin", "max", "min", "seekBar", "Landroid/widget/SeekBar;", "getSeekBar", "()Landroid/widget/SeekBar;", "seekBar$delegate", "Lkotlin/Lazy;", "sensorLightHelper", "Lcom/xh/module/taskrewardstu/camera/helper/SensorLightHelper;", "getSensorLightHelper", "()Lcom/xh/module/taskrewardstu/camera/helper/SensorLightHelper;", "sensorLightHelper$delegate", "addMove", "", "progress", "changeRotate", "rotate", "", "closeSensor", "getValBy", "fraction", "init", "current", "onDetachedFromWindow", "setCur", "callBack", "setProgress", "timerHide", "updateShow", "show", "CallBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ExposureView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;
    private boolean autoLight;
    private final Runnable hideRun;
    private boolean isInit;
    private int lastVal;
    private CallBack mCallBack;
    private final int margin;
    private int max;
    private int min;

    private final Lazy seekBar;

    private final Lazy sensorLightHelper;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/xh/module/taskrewardstu/camera/dialog/ExposureView$CallBack;", "", "onChange", "", "value", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack {
        void onChange(int value);
    }

    public ExposureView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ExposureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ExposureView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        setClipChildren(false);
        setOrientation(1);
        View.inflate(context, R.layout.taskrewardstu_camera_dialog_exposure, this);
        this.sensorLightHelper = LazyKt.lazy(new Function0<SensorLightHelper>() {
            {
                super(0);
            }

            @Override
            public final SensorLightHelper invoke() {
                return new SensorLightHelper(context);
            }
        });
        this.autoLight = true;
        this.max = 2;
        this.min = -2;
        this.margin = DensityUtil.dp2px(26.0f);
        this.seekBar = LazyKt.lazy(new Function0<SeekBar>() {
            {
                super(0);
            }

            @Override
            public final SeekBar invoke() {
                return (SeekBar) this.this$0.findViewById(R.id.seekbar);
            }
        });
        this.lastVal = -100;
        this.hideRun = new Runnable() {
            @Override
            public final void run() {
                ExposureView.m77hideRun$lambda0(this.f$0);
            }
        };
    }

    public ExposureView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void closeSensor() {
        this.autoLight = false;
        getSensorLightHelper().release();
    }

    private final SeekBar getSeekBar() {
        Object value = this.seekBar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-seekBar>(...)");
        return (SeekBar) value;
    }

    private final SensorLightHelper getSensorLightHelper() {
        return (SensorLightHelper) this.sensorLightHelper.getValue();
    }

    private static final void m77hideRun$lambda0(ExposureView exposureView) {
        Intrinsics.checkNotNullParameter(exposureView, "this$0");
        exposureView.updateShow(false);
    }

    public static void setCur$default(ExposureView exposureView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        exposureView.setCur(i, z);
    }

    public static void setProgress$default(ExposureView exposureView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        exposureView.setProgress(i, z);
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

    public final void addMove(int progress) {
        if (this.isInit) {
            closeSensor();
            updateShow(true);
            int progress2 = getSeekBar().getProgress();
            int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(progress + progress2, 100), 0);
            if (iCoerceAtLeast != progress2) {
                setProgress$default(this, iCoerceAtLeast, false, 2, null);
            }
        }
    }

    public final void changeRotate(float rotate) {
        if (getRotation() == rotate) {
            return;
        }
        setRotation(rotate);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (rotate == 0.0f) {
            layoutParams2.gravity = 21;
            layoutParams2.setMargins(0, 0, this.margin, 0);
        } else {
            if (rotate == 90.0f) {
                layoutParams2.gravity = 81;
                layoutParams2.setMargins(0, 0, 0, (-this.margin) * 2);
            } else {
                if (rotate == 180.0f) {
                    layoutParams2.gravity = 19;
                    layoutParams2.setMargins(this.margin, 0, 0, 0);
                } else {
                    layoutParams2.gravity = 49;
                    layoutParams2.setMargins(0, (-this.margin) * 2, 0, 0);
                }
            }
        }
        setLayoutParams(layoutParams2);
    }

    public final int getLastVal() {
        return this.lastVal;
    }

    public final CallBack getMCallBack() {
        return this.mCallBack;
    }

    public final int getValBy(float fraction) {
        return (int) (this.min + (fraction * (this.max - r0)));
    }

    public final void init(int min, int max, int current) {
        this.min = min;
        this.max = max;
        setCur$default(this, current, false, 2, null);
        this.isInit = true;
        getSensorLightHelper().bindSensor(new SensorLightHelper.SensorLightWarpListener(min, max, this) {
            final int $max;
            final int $min;
            final ExposureView this$0;

            {
                super(min, max);
                this.$min = min;
                this.$max = max;
                this.this$0 = this;
            }

            @Override
            public void onSensorWarpChanged(float value, int cur) {
                if (this.this$0.autoLight) {
                    this.this$0.setCur(cur, true);
                }
            }
        });
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        closeSensor();
    }

    public final void setCur(int current, boolean callBack) {
        try {
            Result.Companion companion = Result.INSTANCE;
            int i = (int) (((current - this.min) / (this.max - this.min)) * 100);
            if (!callBack) {
                setLastVal(i);
            }
            setProgress(i, callBack);
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void setLastVal(int i) {
        this.lastVal = i;
    }

    public final void setMCallBack(CallBack callBack) {
        this.mCallBack = callBack;
    }

    public final void setProgress(int progress, boolean callBack) {
        int valBy;
        getSeekBar().setProgress(progress);
        if (!callBack || this.lastVal == (valBy = getValBy(progress / 100))) {
            return;
        }
        this.lastVal = valBy;
        CallBack callBack2 = this.mCallBack;
        if (callBack2 == null) {
            return;
        }
        callBack2.onChange(valBy);
    }

    public final void timerHide() {
        removeCallbacks(this.hideRun);
        postDelayed(this.hideRun, 1500L);
    }

    public final void updateShow(boolean show) {
        int i = show ? 0 : 8;
        if (getVisibility() == i) {
            return;
        }
        setVisibility(i);
    }
}
