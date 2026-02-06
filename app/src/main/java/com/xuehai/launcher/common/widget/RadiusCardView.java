package com.xuehai.launcher.common.widget;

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
import com.xuehai.launcher.component.R;

public class RadiusCardView extends CardView {
    private final Path path;
    private final float[] radiusArr;
    private final Rect rect;
    private final RectF rectF;

    public RadiusCardView(Context context) {
        this(context, null);
    }

    public RadiusCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialCardViewStyle);
    }

    public RadiusCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.path = new Path();
        this.rect = new Rect();
        this.rectF = new RectF();
        setRadius(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RadiusCardView);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.RadiusCardView_rcv_topLeftRadius, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.RadiusCardView_rcv_topRightRadius, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R.styleable.RadiusCardView_rcv_bottomRightRadius, 0.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(R.styleable.RadiusCardView_rcv_bottomLeftRadius, 0.0f);
        this.radiusArr = new float[]{dimension, dimension, dimension2, dimension2, dimension3, dimension3, dimension4, dimension4};
        typedArrayObtainStyledAttributes.recycle();
        setBackground(new ColorDrawable());
    }

    private RectF getRectF() {
        getDrawingRect(this.rect);
        this.rectF.set(this.rect);
        return this.rectF;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        this.path.reset();
        this.path.addRoundRect(getRectF(), this.radiusArr, Path.Direction.CW);
        canvas.clipPath(this.path, Region.Op.INTERSECT);
        super.onDraw(canvas);
    }
}
