package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.graphics.ColorMatrixColorFilter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;

public class PressEffectImageView extends AppCompatImageView {
    public final float[] BT_NOT_SELECTED;
    public final float[] BT_SELECTED;
    private final ColorMatrixColorFilter normalColorFilter;
    private final ColorMatrixColorFilter pressColorFilter;

    public PressEffectImageView(Context context) {
        super(context);
        this.BT_SELECTED = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -50.0f, 0.0f, 1.0f, 0.0f, 0.0f, -50.0f, 0.0f, 0.0f, 1.0f, 0.0f, -50.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.BT_NOT_SELECTED = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.pressColorFilter = new ColorMatrixColorFilter(this.BT_SELECTED);
        this.normalColorFilter = new ColorMatrixColorFilter(this.BT_NOT_SELECTED);
    }

    public PressEffectImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.BT_SELECTED = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -50.0f, 0.0f, 1.0f, 0.0f, 0.0f, -50.0f, 0.0f, 0.0f, 1.0f, 0.0f, -50.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.BT_NOT_SELECTED = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.pressColorFilter = new ColorMatrixColorFilter(this.BT_SELECTED);
        this.normalColorFilter = new ColorMatrixColorFilter(this.BT_NOT_SELECTED);
    }

    public PressEffectImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.BT_SELECTED = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -50.0f, 0.0f, 1.0f, 0.0f, 0.0f, -50.0f, 0.0f, 0.0f, 1.0f, 0.0f, -50.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.BT_NOT_SELECTED = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.pressColorFilter = new ColorMatrixColorFilter(this.BT_SELECTED);
        this.normalColorFilter = new ColorMatrixColorFilter(this.BT_NOT_SELECTED);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            setDrawingCacheEnabled(true);
            setColorFilter(this.pressColorFilter);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            setColorFilter(this.normalColorFilter);
        }
        return super.onTouchEvent(motionEvent);
    }
}
