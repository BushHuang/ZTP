package com.xuehai.launcher.common.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.common.R;

public class SegmentedGroup extends RadioGroup {
    private int mCheckColor;
    private Drawable mCheckedDrawable;
    private int mCheckedTextColor;
    private Float mCornerRadius;
    private final LayoutSelector mLayoutSelector;
    private int mMarginDp;
    private int mStrokeColor;
    private int mTintColor;
    private final int radio_button_corner_radius;
    private final int radio_button_selected_color;
    private final int radio_button_stroke_border;
    private Drawable unCheckedDrawable;

    private class LayoutSelector {
        private final int SELECTED_LAYOUT = R.drawable.radio_checked;
        private final int UNSELECTED_LAYOUT = R.drawable.radio_unchecked;
        private int child;
        private int children;
        private final float r;
        private final float r1;
        private final float[] rBot;
        private final float[] rDefault;
        private final float[] rLeft;
        private final float[] rMiddle;
        private final float[] rRight;
        private final float[] rTop;
        private float[] radii;

        public LayoutSelector(float f) {
            float fApplyDimension = TypedValue.applyDimension(1, 0.1f, SegmentedGroup.this.getResources().getDisplayMetrics());
            this.r1 = fApplyDimension;
            this.children = -1;
            this.child = -1;
            this.r = f;
            this.rLeft = new float[]{f, f, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, f, f};
            this.rRight = new float[]{fApplyDimension, fApplyDimension, f, f, f, f, fApplyDimension, fApplyDimension};
            this.rMiddle = new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension};
            this.rDefault = new float[]{f, f, f, f, f, f, f, f};
            this.rTop = new float[]{f, f, f, f, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension};
            this.rBot = new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, f, f, f, f};
        }

        private int getChildIndex(View view) {
            return SegmentedGroup.this.indexOfChild(view);
        }

        private int getChildren() {
            return SegmentedGroup.this.getChildCount();
        }

        private void setChildRadii(int i, int i2) {
            if (this.children == i && this.child == i2) {
                return;
            }
            this.children = i;
            this.child = i2;
            if (i == 1) {
                this.radii = this.rDefault;
                return;
            }
            if (i2 == 0) {
                this.radii = SegmentedGroup.this.getOrientation() == 0 ? this.rLeft : this.rTop;
            } else if (i2 == i - 1) {
                this.radii = SegmentedGroup.this.getOrientation() == 0 ? this.rRight : this.rBot;
            } else {
                this.radii = this.rMiddle;
            }
        }

        public float[] getChildRadii(View view) {
            setChildRadii(getChildren(), getChildIndex(view));
            return this.radii;
        }

        public int getSelected() {
            return this.SELECTED_LAYOUT;
        }

        public int getUnselected() {
            return this.UNSELECTED_LAYOUT;
        }
    }

    public SegmentedGroup(Context context) {
        super(context);
        this.mCheckedTextColor = -1;
        this.radio_button_stroke_border = R.dimen.dp_2;
        this.radio_button_corner_radius = R.dimen.dp_4;
        this.radio_button_selected_color = R.color.black;
        init();
        this.mLayoutSelector = new LayoutSelector(this.mCornerRadius.floatValue());
    }

    public SegmentedGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCheckedTextColor = -1;
        this.radio_button_stroke_border = R.dimen.dp_2;
        this.radio_button_corner_radius = R.dimen.dp_4;
        this.radio_button_selected_color = R.color.black;
        init();
        initAttrs(attributeSet);
        this.mLayoutSelector = new LayoutSelector(this.mCornerRadius.floatValue());
    }

    private void init() {
        int color = ContextCompat.getColor(getContext(), this.radio_button_selected_color);
        this.mTintColor = color;
        this.mStrokeColor = color;
        this.mCheckColor = color;
        this.mMarginDp = (int) getResources().getDimension(this.radio_button_stroke_border);
        this.mCornerRadius = Float.valueOf(getResources().getDimension(this.radio_button_corner_radius));
    }

    private void initAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.SegmentedGroup, 0, 0);
        try {
            this.mMarginDp = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.SegmentedGroup_sc_border_width, getResources().getDimension(this.radio_button_stroke_border));
            this.mCornerRadius = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(R.styleable.SegmentedGroup_sc_corner_radius, getResources().getDimension(this.radio_button_corner_radius)));
            this.mTintColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedGroup_sc_tint_color, ContextCompat.getColor(getContext(), this.radio_button_selected_color));
            this.mCheckedTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedGroup_sc_checked_text_color, ContextCompat.getColor(getContext(), 17170443));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initCheckedDrawable(Drawable drawable) {
        GradientDrawable gradientDrawable = (GradientDrawable) drawable;
        gradientDrawable.setColor(this.mCheckColor);
        gradientDrawable.setStroke(this.mMarginDp, this.mStrokeColor);
    }

    private void updateBackground(View view) {
        int selected = this.mLayoutSelector.getSelected();
        int unselected = this.mLayoutSelector.getUnselected();
        ((Button) view).setTextColor(new ColorStateList(new int[][]{new int[]{16842919}, new int[]{-16842919, -16842912}, new int[]{-16842919, 16842912}}, new int[]{-7829368, this.mTintColor, this.mCheckedTextColor}));
        Drawable drawableMutate = this.mCheckedDrawable;
        if (drawableMutate == null) {
            drawableMutate = ContextCompat.getDrawable(getContext(), selected).mutate();
            initCheckedDrawable(drawableMutate);
            ((GradientDrawable) drawableMutate).setCornerRadii(this.mLayoutSelector.getChildRadii(view));
        }
        Drawable drawableMutate2 = ContextCompat.getDrawable(getContext(), unselected).mutate();
        GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate2;
        gradientDrawable.setStroke(this.mMarginDp, this.mStrokeColor);
        gradientDrawable.setCornerRadii(this.mLayoutSelector.getChildRadii(view));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842912}, drawableMutate2);
        stateListDrawable.addState(new int[]{16842912}, drawableMutate);
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(stateListDrawable);
        } else {
            view.setBackgroundDrawable(stateListDrawable);
        }
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        updateBackground();
    }

    public void setCheckColor(int i) {
        this.mCheckColor = i;
        this.mCheckedDrawable = null;
    }

    public void setCheckedDrawable(Drawable drawable) {
        this.mCheckedDrawable = drawable;
    }

    public void setCheckedTextColor(int i) {
        this.mCheckedTextColor = i;
    }

    public void setStrokeColor(int i) {
        this.mStrokeColor = i;
    }

    public void setTintColor(int i) {
        this.mTintColor = i;
        updateBackground();
    }

    public void setTintColor(int i, int i2) {
        this.mTintColor = i;
        this.mCheckedTextColor = i2;
        updateBackground();
    }

    public void updateBackground() {
        int childCount = super.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            updateBackground(childAt);
            if (i == childCount - 1) {
                return;
            }
            RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) childAt.getLayoutParams();
            RadioGroup.LayoutParams layoutParams2 = new RadioGroup.LayoutParams(layoutParams.width, layoutParams.height, layoutParams.weight);
            if (getOrientation() == 0) {
                layoutParams2.setMargins(0, 0, -this.mMarginDp, 0);
            } else {
                layoutParams2.setMargins(0, 0, 0, -this.mMarginDp);
            }
            childAt.setLayoutParams(layoutParams2);
        }
    }
}
