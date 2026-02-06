package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.xhcore.common.adaptation.TextViewAdaptationUtil;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;

public class FontAdjustTextView extends FontTextView {
    private int bottom;
    private int color;
    private int defaultColor;
    private int defaultSize;
    private FontType font;
    private int gravity;
    private int height;
    private boolean isDefault;
    private int left;
    private Paint mPaint;
    private int right;
    private int selectColor;
    private int selectSize;
    private int top;

    public FontAdjustTextView(Context context) {
        super(context);
        this.color = -1;
        this.height = 1;
        this.defaultColor = 0;
        this.selectColor = 0;
        this.isDefault = false;
        this.font = null;
        this.gravity = -1;
    }

    public FontAdjustTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.color = -1;
        this.height = 1;
        this.defaultColor = 0;
        this.selectColor = 0;
        this.isDefault = false;
        this.font = null;
        this.gravity = -1;
        init(context, attributeSet);
    }

    public FontAdjustTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.color = -1;
        this.height = 1;
        this.defaultColor = 0;
        this.selectColor = 0;
        this.isDefault = false;
        this.font = null;
        this.gravity = -1;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        setIncludeFontPadding(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FontTextView);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.FontTextView_typefaceMode, 0);
        if (10 == i) {
            setTypeface(TextViewAdaptationUtil.getFullTypeface());
        } else if (i != 0) {
            switch (i) {
                case 1:
                    this.font = FontType.SANS_REGULAR;
                    break;
                case 2:
                    this.font = FontType.SANS_BOLD;
                    break;
                case 3:
                    this.font = FontType.SANS_MEDIUM;
                    break;
                case 4:
                    this.font = FontType.SERIF_REGULAR;
                    break;
                case 5:
                    this.font = FontType.SERIF_BOLD;
                    break;
                case 6:
                    this.font = FontType.DIN_REGULAR;
                    break;
                case 7:
                    this.font = FontType.DIN_BOLD;
                    break;
                case 8:
                    this.font = FontType.DIN_MEDIUM;
                    break;
                case 9:
                    this.font = FontType.BRUSH_SCRIPT_MT_ITALIC;
                    break;
            }
            setFontType(this.font);
        }
        this.color = typedArrayObtainStyledAttributes.getColor(R.styleable.FontTextView_underLineColor, -1);
        this.height = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.FontTextView_underLineHeight, 1);
        this.defaultSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FontTextView_defaultSize, 0);
        this.selectSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FontTextView_selectSize, 0);
    }

    private void modifyBottom(boolean z) {
        float textSize = getTextSize();
        if (z) {
            return;
        }
        int i = this.gravity;
        if (i == 17 || i == 16) {
            setPadding(this.left, this.top, this.right, this.bottom + ((int) (textSize / 7.5d)));
        } else if (i == 80) {
            setPadding(this.left, this.top + ((int) (textSize / 7.5d)), this.right, this.bottom);
        } else {
            setPadding(this.left, this.top, this.right, this.bottom + ((int) (textSize / 7.5d)));
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (-1 != this.color) {
            if (this.mPaint == null) {
                Paint paint = new Paint();
                this.mPaint = paint;
                paint.setStrokeWidth(this.height);
                this.mPaint.setColor(this.color);
            }
            int scrollX = getScrollX();
            int measuredWidth = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight() - 1;
            canvas.drawLine(0.0f, measuredHeight, measuredWidth + scrollX, measuredHeight, this.mPaint);
        }
    }

    @Override
    public void setDefaultColor(int i) {
        this.defaultColor = i;
    }

    @Override
    public void setDefaultSize(int i) {
        this.defaultSize = i;
    }

    @Override
    public void setFontType(FontType fontType) {
        Typeface typeface = FontProvider.getTypeface(fontType);
        setTypeface(typeface);
        if (-1 == this.gravity) {
            this.gravity = getGravity() & 112;
            this.left = getPaddingLeft();
            this.top = getExtendedPaddingTop();
            this.right = getPaddingRight();
            this.bottom = getExtendedPaddingBottom();
        }
        modifyBottom(Typeface.DEFAULT == typeface);
    }

    @Override
    public void setSelectColor(int i) {
        this.selectColor = i;
    }

    @Override
    public void setSelectSize(int i) {
        this.selectSize = i;
    }

    @Override
    public void setSelected(boolean z) {
        int i;
        super.setSelected(z);
        int i2 = this.selectSize;
        if (i2 == 0 || (i = this.defaultSize) == 0) {
            return;
        }
        if (z) {
            setTextSize(i2);
            setTextColor(this.selectColor);
        } else {
            setTextSize(i);
            setTextColor(this.defaultColor);
        }
    }

    @Override
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    @Override
    public void setTextSize(float f) {
        super.setTextSize(f);
        modifyBottom(Typeface.DEFAULT == FontProvider.getTypeface(this.font));
    }
}
