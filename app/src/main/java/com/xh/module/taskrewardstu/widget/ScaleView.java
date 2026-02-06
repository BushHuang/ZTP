package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001#B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fJ\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J&\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fJ\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\tH\u0016R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/ScaleView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "distance", "getDistance", "()F", "setDistance", "(F)V", "from", "kPaint", "Landroid/graphics/Paint;", "to", "move", "", "space", "onDraw", "canvas", "Landroid/graphics/Canvas;", "reduction", "fromXDelta", "toXDelta", "fromYDelta", "toYDelta", "setVisibility", "visibility", "Anim", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ScaleView extends AppCompatImageView {
    public Map<Integer, View> _$_findViewCache;
    private float distance;
    private final int from;
    private final Paint kPaint;
    private final int to;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/ScaleView$Anim;", "Landroid/view/animation/TranslateAnimation;", "fromXDelta", "", "toXDelta", "fromYDelta", "toYDelta", "callBack", "Lcom/xh/module/taskrewardstu/widget/IApplyTransformation;", "(Lcom/xh/module/taskrewardstu/widget/ScaleView;FFFFLcom/xh/module/taskrewardstu/widget/IApplyTransformation;)V", "getCallBack", "()Lcom/xh/module/taskrewardstu/widget/IApplyTransformation;", "setCallBack", "(Lcom/xh/module/taskrewardstu/widget/IApplyTransformation;)V", "applyTransformation", "", "interpolatedTime", "t", "Landroid/view/animation/Transformation;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class Anim extends TranslateAnimation {
        private IApplyTransformation callBack;
        final ScaleView this$0;

        public Anim(ScaleView scaleView, float f, float f2, float f3, float f4, IApplyTransformation iApplyTransformation) {
            super(f, f2, f3, f4);
            Intrinsics.checkNotNullParameter(scaleView, "this$0");
            this.this$0 = scaleView;
            this.callBack = iApplyTransformation;
        }

        @Override
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            IApplyTransformation iApplyTransformation = this.callBack;
            if (iApplyTransformation == null) {
                return;
            }
            iApplyTransformation.current(interpolatedTime);
        }

        public final IApplyTransformation getCallBack() {
            return this.callBack;
        }

        public final void setCallBack(IApplyTransformation iApplyTransformation) {
            this.callBack = iApplyTransformation;
        }
    }

    public ScaleView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ScaleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ScaleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.from = Color.parseColor("#07000000");
        this.kPaint = new Paint(1);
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

    public final float getDistance() {
        return this.distance;
    }

    public final void move(float space) {
        float f = this.distance;
        if (0.0f >= f || space < 0.0f) {
            return;
        }
        float f2 = space <= f ? ((space * 0.2f) / f) + 0.8f : 1.2f - ((space * 0.2f) / f);
        float f3 = f2 >= 0.8f ? f2 : 0.8f;
        setScaleX(f3);
        setScaleY(f3);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float height = getHeight() - getPaddingBottom();
        this.kPaint.setShader(new LinearGradient(0.0f, height, 0.0f, getHeight(), this.from, this.to, Shader.TileMode.CLAMP));
        canvas.drawRect(new RectF(0.0f, height, getWidth(), getHeight()), this.kPaint);
        this.kPaint.setShader(new LinearGradient(0.0f, getPaddingTop(), 0.0f, 0.0f, this.from, this.to, Shader.TileMode.CLAMP));
        canvas.drawRect(new RectF(0.0f, getTop() + getPaddingTop(), getRight(), getTop()), this.kPaint);
        if (getScaleX() < 0.95f) {
            this.kPaint.setShader(new LinearGradient(getWidth() - getPaddingRight(), 0.0f, getWidth(), 0.0f, this.from, this.to, Shader.TileMode.CLAMP));
            canvas.drawRect(new RectF(getWidth() - getPaddingRight(), getPaddingTop(), getWidth(), getHeight() - getPaddingBottom()), this.kPaint);
            this.kPaint.setShader(new LinearGradient(getPaddingLeft(), 0.0f, 0.0f, 0.0f, this.from, this.to, Shader.TileMode.CLAMP));
            canvas.drawRect(new RectF(getPaddingLeft(), getPaddingTop(), 0.0f, getHeight() - getPaddingBottom()), this.kPaint);
        }
        super.onDraw(canvas);
    }

    public final void reduction(float fromXDelta, float toXDelta, float fromYDelta, float toYDelta) {
        final float scaleX = getScaleX();
        Anim anim = new Anim(this, fromXDelta, toXDelta, fromYDelta, toYDelta, new IApplyTransformation() {
            @Override
            public void current(float interpolatedTime) {
                if (interpolatedTime == 1.0f) {
                    this.this$0.setVisibility(8);
                }
                float f = scaleX;
                float f2 = ((1 - f) * interpolatedTime) + f;
                this.this$0.setScaleX(f2);
                this.this$0.setScaleY(f2);
            }
        });
        anim.setDuration(500L);
        startAnimation(anim);
    }

    public final void setDistance(float f) {
        this.distance = f;
        if (f < 0.0f) {
            ?? r3 = new Animation() {
                @Override
                protected void applyTransformation(float interpolatedTime, Transformation t) {
                    float f2 = ((1 - interpolatedTime) * 0.2f) + 0.8f;
                    this.this$0.setScaleX(f2);
                    this.this$0.setScaleY(f2);
                }
            };
            r3.setDuration(300L);
            startAnimation((Animation) r3);
        }
    }

    @Override
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 8) {
            setDistance(0.0f);
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
    }
}
