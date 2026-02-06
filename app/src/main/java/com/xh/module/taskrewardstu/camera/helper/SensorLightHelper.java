package com.xh.module.taskrewardstu.camera.helper;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.xh.module.taskrewardstu.camera.helper.SensorLightHelper;
import com.xh.module.taskrewardstu.camera.helper.SensorLightHelper$listener$2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0010J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0006\u0010\u0019\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/xh/module/taskrewardstu/camera/helper/SensorLightHelper;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "isInit", "", "listener", "Landroid/hardware/SensorEventListener;", "getListener", "()Landroid/hardware/SensorEventListener;", "listener$delegate", "Lkotlin/Lazy;", "mListener", "Lcom/xh/module/taskrewardstu/camera/helper/SensorLightHelper$SensorLightListener;", "sensorManager", "Landroid/hardware/SensorManager;", "getSensorManager", "()Landroid/hardware/SensorManager;", "sensorManager$delegate", "bindSensor", "", "init", "release", "SensorLightListener", "SensorLightWarpListener", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SensorLightHelper {
    private final Context context;
    private boolean isInit;

    private final Lazy listener;
    private SensorLightListener mListener;

    private final Lazy sensorManager;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/xh/module/taskrewardstu/camera/helper/SensorLightHelper$SensorLightListener;", "", "onSensorChanged", "", "value", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface SensorLightListener {
        void onSensorChanged(float value);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0003H&R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/camera/helper/SensorLightHelper$SensorLightWarpListener;", "Lcom/xh/module/taskrewardstu/camera/helper/SensorLightHelper$SensorLightListener;", "min", "", "max", "(II)V", "getMax", "()I", "getMin", "getValBy", "fraction", "", "onSensorChanged", "", "value", "onSensorWarpChanged", "cur", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class SensorLightWarpListener implements SensorLightListener {
        private final int max;
        private final int min;

        public SensorLightWarpListener(int i, int i2) {
            this.min = i;
            this.max = i2;
        }

        public final int getMax() {
            return this.max;
        }

        public final int getMin() {
            return this.min;
        }

        public final int getValBy(float fraction) {
            return (int) (this.min + (fraction * (this.max - r0)));
        }

        @Override
        public void onSensorChanged(float value) {
            onSensorWarpChanged(value, getValBy(1 - (RangesKt.coerceAtMost(RangesKt.coerceAtLeast(value, 0.0f), 500.0f) / 500.0f)));
        }

        public abstract void onSensorWarpChanged(float value, int cur);
    }

    public SensorLightHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sensorManager = LazyKt.lazy(new Function0<SensorManager>() {
            {
                super(0);
            }

            @Override
            public final SensorManager invoke() {
                Object systemService = this.this$0.getContext().getSystemService("sensor");
                if (systemService != null) {
                    return (SensorManager) systemService;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.hardware.SensorManager");
            }
        });
        this.listener = LazyKt.lazy(new Function0<SensorLightHelper$listener$2.AnonymousClass1>() {
            {
                super(0);
            }

            @Override
            public final AnonymousClass1 invoke() {
                final SensorLightHelper sensorLightHelper = this.this$0;
                return new SensorEventListener() {
                    @Override
                    public void onAccuracyChanged(Sensor sensor, int accuracy) {
                    }

                    @Override
                    public void onSensorChanged(SensorEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        SensorLightHelper.SensorLightListener sensorLightListener = sensorLightHelper.mListener;
                        if (sensorLightListener == null) {
                            return;
                        }
                        sensorLightListener.onSensorChanged(event.values[0]);
                    }
                };
            }
        });
    }

    private final SensorEventListener getListener() {
        return (SensorEventListener) this.listener.getValue();
    }

    private final SensorManager getSensorManager() {
        return (SensorManager) this.sensorManager.getValue();
    }

    private final void init() {
        if (this.isInit) {
            return;
        }
        this.isInit = true;
        getSensorManager().registerListener(getListener(), getSensorManager().getDefaultSensor(5), 3);
    }

    public final void bindSensor(SensorLightListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        init();
        this.mListener = listener;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void release() {
        try {
            Result.Companion companion = Result.INSTANCE;
            getSensorManager().unregisterListener(getListener());
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }
}
