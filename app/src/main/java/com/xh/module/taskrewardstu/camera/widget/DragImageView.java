package com.xh.module.taskrewardstu.camera.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.camera.util.VirtualKeyUtil;
import com.xh.xhcore.common.util.XHScreenUtil;

public class DragImageView extends AppCompatImageView {
    private final int DEFAULT;
    private int color;
    private int defaultColor;
    private boolean isVer;
    private int lastX;
    private int lastY;
    private PathEffect mDashPathEffect;
    private Paint paint;
    private int screenHeight;
    private int screenWidth;
    private int selectColor;
    private int stock;

    public DragImageView(Context context) {
        super(context);
        this.DEFAULT = 0;
        this.defaultColor = Color.parseColor("#ffffff");
        this.selectColor = Color.parseColor("#14C49B");
        this.isVer = false;
        init(context);
    }

    public DragImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.DEFAULT = 0;
        this.defaultColor = Color.parseColor("#ffffff");
        this.selectColor = Color.parseColor("#14C49B");
        this.isVer = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DragImageView, 0, 0);
            this.isVer = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DragImageView_drag_ver, this.isVer);
            this.defaultColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DragImageView_drag_default, this.defaultColor);
            this.selectColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DragImageView_drag_select, this.selectColor);
            typedArrayObtainStyledAttributes.recycle();
        }
        init(context);
    }

    public DragImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.DEFAULT = 0;
        this.defaultColor = Color.parseColor("#ffffff");
        this.selectColor = Color.parseColor("#14C49B");
        this.isVer = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DragImageView, i, 0);
            this.isVer = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DragImageView_drag_ver, this.isVer);
            this.defaultColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DragImageView_drag_default, this.defaultColor);
            this.selectColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DragImageView_drag_select, this.selectColor);
            typedArrayObtainStyledAttributes.recycle();
        }
        init(context);
    }

    private void init(Context context) {
        this.screenWidth = XHScreenUtil.getScreenWidth();
        this.screenHeight = XHScreenUtil.getScreenHeight() + VirtualKeyUtil.getNavigationBarHeight(context);
        float fApplyDimension = (int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        float fApplyDimension2 = (int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        this.mDashPathEffect = new DashPathEffect(new float[]{fApplyDimension, fApplyDimension2, fApplyDimension, fApplyDimension2}, 0.0f);
        setLayerType(1, null);
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics());
        this.stock = iApplyDimension;
        this.paint.setStrokeWidth(iApplyDimension);
        this.color = this.defaultColor;
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setPathEffect(this.mDashPathEffect);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.lastX = (int) motionEvent.getRawX();
            this.lastY = (int) motionEvent.getRawY();
            return true;
        }
        if (action != 2) {
            return true;
        }
        int rawX = ((int) motionEvent.getRawX()) - this.lastX;
        int rawY = ((int) motionEvent.getRawY()) - this.lastY;
        int left = getLeft() + rawX;
        int top = getTop() + rawY;
        int right = getRight() + rawX;
        int bottom = getBottom() + rawY;
        if (left < 0) {
            right = getWidth() + 0;
            left = 0;
        }
        int i = this.screenWidth;
        if (right > i) {
            left = i - getWidth();
            right = i;
        }
        if (top < 0) {
            bottom = getHeight() + 0;
            top = 0;
        }
        int i2 = this.screenHeight;
        if (bottom > i2 + 0) {
            bottom = i2 + 0;
            top = bottom - getHeight();
        }
        layout(left, top, right, bottom);
        this.lastX = (int) motionEvent.getRawX();
        this.lastY = (int) motionEvent.getRawY();
        return true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        this.paint.setColor(this.color);
        if (this.isVer) {
            float f = height;
            canvas.drawLine(1.0f, 0.0f, 1.0f, f, this.paint);
            int i = this.stock;
            canvas.drawLine(width - i, 0.0f, width - i, f, this.paint);
            return;
        }
        float f2 = width;
        canvas.drawLine(0.0f, 1.0f, f2, 1.0f, this.paint);
        int i2 = this.stock;
        canvas.drawLine(0.0f, height - i2, f2, height - i2, this.paint);
    }

    @Override
    public void setSelected(boolean z) {
        super.setSelected(z);
        this.color = z ? this.selectColor : this.defaultColor;
        invalidate();
    }
}
