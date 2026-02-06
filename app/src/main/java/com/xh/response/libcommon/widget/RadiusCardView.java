package com.xh.response.libcommon.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.xh.response.libcommon.R;

public class RadiusCardView extends CardView {
    private float blRadiu;
    private float brRadiu;
    private float tlRadiu;
    private float trRadiu;

    public RadiusCardView(Context context) {
        this(context, null);
    }

    public RadiusCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadiusCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setRadius(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.libcommon_RadiusCardView);
        this.tlRadiu = typedArrayObtainStyledAttributes.getDimension(R.styleable.libcommon_RadiusCardView_rcv_topLeftRadiu, 0.0f);
        this.trRadiu = typedArrayObtainStyledAttributes.getDimension(R.styleable.libcommon_RadiusCardView_rcv_topRightRadiu, 0.0f);
        this.brRadiu = typedArrayObtainStyledAttributes.getDimension(R.styleable.libcommon_RadiusCardView_rcv_bottomRightRadiu, 0.0f);
        this.blRadiu = typedArrayObtainStyledAttributes.getDimension(R.styleable.libcommon_RadiusCardView_rcv_bottomLeftRadiu, 0.0f);
        setBackground(new ColorDrawable());
    }

    private RectF getRectF() {
        Rect rect = new Rect();
        getDrawingRect(rect);
        return new RectF(rect);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Path path = new Path();
        RectF rectF = getRectF();
        float f = this.tlRadiu;
        float f2 = this.trRadiu;
        float f3 = this.brRadiu;
        float f4 = this.blRadiu;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        canvas.clipPath(path, Region.Op.INTERSECT);
        super.onDraw(canvas);
    }
}
