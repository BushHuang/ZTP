package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import com.xh.module.taskrewardstu.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0010\u0018\u00002\u00020\u0001:\u0001+B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\tJ\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0002J\u0018\u0010'\u001a\u00020\"2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0014H\u0002J\u0010\u0010)\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010*\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0014R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/BottomView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "corner", "from", "kPaint", "Landroid/graphics/Paint;", "listener", "com/xh/module/taskrewardstu/widget/BottomView$listener$1", "Lcom/xh/module/taskrewardstu/widget/BottomView$listener$1;", "paint", "param", "", "getParam", "()Ljava/lang/Float;", "setParam", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "selectColor", "getSelectColor", "()I", "setSelectColor", "(I)V", "shadowStroke", "to", "animToDismiss", "", "toHeight", "drawCircle", "canvas", "Landroid/graphics/Canvas;", "drawDialog", "interpolatedTime", "drawShadow", "onDraw", "Anim", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BottomView extends View {
    public Map<Integer, View> _$_findViewCache;
    private final int corner;
    private final int from;
    private final Paint kPaint;
    private final BottomView$listener$1 listener;
    private final Paint paint;
    private Float param;
    private int selectColor;
    private final int shadowStroke;
    private final int to;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/BottomView$Anim;", "Landroid/view/animation/TranslateAnimation;", "fromXDelta", "", "toXDelta", "fromYDelta", "toYDelta", "callBack", "Lcom/xh/module/taskrewardstu/widget/IApplyTransformation;", "(Lcom/xh/module/taskrewardstu/widget/BottomView;FFFFLcom/xh/module/taskrewardstu/widget/IApplyTransformation;)V", "getCallBack", "()Lcom/xh/module/taskrewardstu/widget/IApplyTransformation;", "setCallBack", "(Lcom/xh/module/taskrewardstu/widget/IApplyTransformation;)V", "applyTransformation", "", "interpolatedTime", "t", "Landroid/view/animation/Transformation;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class Anim extends TranslateAnimation {
        private IApplyTransformation callBack;
        final BottomView this$0;

        public Anim(BottomView bottomView, float f, float f2, float f3, float f4, IApplyTransformation iApplyTransformation) {
            super(f, f2, f3, f4);
            Intrinsics.checkNotNullParameter(bottomView, "this$0");
            this.this$0 = bottomView;
            this.callBack = iApplyTransformation;
        }

        @Override
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            IApplyTransformation iApplyTransformation = this.callBack;
            if (iApplyTransformation != null) {
                iApplyTransformation.current(interpolatedTime);
            }
            if ((interpolatedTime == 1.0f) && this.callBack == null) {
                this.this$0.setVisibility(8);
            }
        }

        public final IApplyTransformation getCallBack() {
            return this.callBack;
        }

        public final void setCallBack(IApplyTransformation iApplyTransformation) {
            this.callBack = iApplyTransformation;
        }
    }

    public BottomView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public BottomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public BottomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.shadowStroke = getResources().getDimensionPixelOffset(R.dimen.dp_40);
        this.corner = getResources().getDimensionPixelOffset(R.dimen.dp_16);
        this.paint = new Paint(1);
        this.kPaint = new Paint(1);
        this.from = Color.parseColor("#80000000");
        this.selectColor = Color.parseColor("#EAF4FD");
        this.listener = new IApplyTransformation() {
            @Override
            public void current(float interpolatedTime) {
                if (interpolatedTime == 1.0f) {
                    this.this$0.setVisibility(8);
                    this.this$0.setParam(null);
                } else {
                    this.this$0.setParam(Float.valueOf(interpolatedTime));
                    this.this$0.invalidate();
                }
            }
        };
        this.paint.setColor(-1);
    }

    private final void drawCircle(Canvas canvas) {
        if (isSelected()) {
            this.paint.setColor(this.selectColor);
        } else {
            this.paint.setColor(-1);
        }
        int i = this.shadowStroke;
        canvas.drawArc(new RectF(i / 2.0f, i / 2.0f, getWidth() - (this.shadowStroke / 2.0f), getWidth() - (this.shadowStroke / 2.0f)), 180.0f, 180.0f, true, this.paint);
    }

    private final void drawDialog(Canvas canvas, float interpolatedTime) {
        float f = 1 - interpolatedTime;
        int i = this.shadowStroke;
        canvas.drawArc(new RectF((i * f) / 2.0f, (i * f) / 2.0f, ((getWidth() * f) + ((this.corner * 2) * interpolatedTime)) - ((this.shadowStroke * f) / 2.0f), ((getWidth() * f) + ((this.corner * 2) * interpolatedTime)) - ((this.shadowStroke * f) / 2.0f)), 180.0f, 90.0f, true, this.paint);
        int i2 = this.shadowStroke;
        canvas.drawArc(new RectF(((getWidth() * interpolatedTime) - ((this.corner * 2) * interpolatedTime)) + ((i2 * f) / 2.0f), (i2 * f) / 2.0f, getWidth() - ((this.shadowStroke * f) / 2.0f), ((getWidth() * f) + ((this.corner * 2) * interpolatedTime)) - ((this.shadowStroke * f) / 2.0f)), 270.0f, 90.0f, true, this.paint);
        float f2 = 2;
        canvas.drawRect(new RectF((((getWidth() * f) / f2) + (this.corner * interpolatedTime)) - f2, (this.shadowStroke * f) / 2.0f, (getWidth() - (((getWidth() * f) / f2) + (this.corner * interpolatedTime))) + f2, ((getWidth() * f) / f2) + (this.corner * interpolatedTime)), this.paint);
        canvas.drawRect(new RectF((this.shadowStroke * f) / 2.0f, (((getWidth() * f) / f2) + (this.corner * interpolatedTime)) - f2, getWidth() - ((f * this.shadowStroke) / 2.0f), getHeight()), this.paint);
    }

    private final void drawShadow(Canvas canvas) {
        this.kPaint.setShader(new RadialGradient(getWidth() / 2.0f, getWidth() / 2.0f, getWidth() / 2.0f, this.from, this.to, Shader.TileMode.CLAMP));
        canvas.drawArc(new RectF(0.0f, 0.0f, getWidth(), getWidth()), 180.0f, 180.0f, false, this.kPaint);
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

    public final void animToDismiss(int toHeight) {
        setSelected(false);
        Anim anim = new Anim(this, 0.0f, 0.0f, 0.0f, -toHeight, toHeight < 0 ? null : this.listener);
        anim.setDuration(toHeight < 0 ? 300L : 400L);
        this.paint.setColor(-1);
        startAnimation(anim);
    }

    public final Float getParam() {
        return this.param;
    }

    public final int getSelectColor() {
        return this.selectColor;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        drawShadow(canvas);
        Float f = this.param;
        if (f == null) {
            drawCircle(canvas);
        } else {
            Intrinsics.checkNotNull(f);
            drawDialog(canvas, f.floatValue());
        }
    }

    public final void setParam(Float f) {
        this.param = f;
    }

    public final void setSelectColor(int i) {
        this.selectColor = i;
    }
}
