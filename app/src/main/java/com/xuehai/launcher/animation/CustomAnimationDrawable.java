package com.xuehai.launcher.animation;

import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0005H\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/animation/CustomAnimationDrawable;", "Landroid/graphics/drawable/AnimationDrawable;", "animDrawable", "animStartListener", "Lkotlin/Function0;", "", "animFinishListener", "(Landroid/graphics/drawable/AnimationDrawable;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "mAnimationHandler", "Landroid/os/Handler;", "getMAnimationHandler", "()Landroid/os/Handler;", "mAnimationHandler$delegate", "Lkotlin/Lazy;", "totalDuration", "", "getTotalDuration", "()I", "start", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomAnimationDrawable extends AnimationDrawable {
    private final Function0<Unit> animFinishListener;
    private final Function0<Unit> animStartListener;

    private final Lazy mAnimationHandler;

    public CustomAnimationDrawable(AnimationDrawable animationDrawable, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(animationDrawable, "animDrawable");
        this.animStartListener = function0;
        this.animFinishListener = function02;
        this.mAnimationHandler = LazyKt.lazy(new Function0<Handler>() {
            @Override
            public final Handler invoke() {
                return new Handler();
            }
        });
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        for (int i = 0; i < numberOfFrames; i++) {
            addFrame(animationDrawable.getFrame(i), animationDrawable.getDuration(i));
        }
        setOneShot(animationDrawable.isOneShot());
    }

    public CustomAnimationDrawable(AnimationDrawable animationDrawable, Function0 function0, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(animationDrawable, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? null : function02);
    }

    private final Handler getMAnimationHandler() {
        return (Handler) this.mAnimationHandler.getValue();
    }

    private static final void m320start$lambda0(CustomAnimationDrawable customAnimationDrawable) {
        Intrinsics.checkNotNullParameter(customAnimationDrawable, "this$0");
        Function0<Unit> function0 = customAnimationDrawable.animStartListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private static final void m321start$lambda1(CustomAnimationDrawable customAnimationDrawable) {
        Intrinsics.checkNotNullParameter(customAnimationDrawable, "this$0");
        Function0<Unit> function0 = customAnimationDrawable.animFinishListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final int getTotalDuration() {
        int numberOfFrames = getNumberOfFrames();
        int duration = 0;
        for (int i = 0; i < numberOfFrames; i++) {
            duration += getDuration(i);
        }
        return duration;
    }

    @Override
    public void start() {
        super.start();
        getMAnimationHandler().post(new Runnable() {
            @Override
            public final void run() {
                CustomAnimationDrawable.m320start$lambda0(this.f$0);
            }
        });
        getMAnimationHandler().postDelayed(new Runnable() {
            @Override
            public final void run() {
                CustomAnimationDrawable.m321start$lambda1(this.f$0);
            }
        }, getTotalDuration());
    }
}
