package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.xh.module.taskrewardstu.R;
import com.xh.xhcore.common.adaptation.TextViewAdaptationUtil;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;

public class FontTextView extends AppCompatTextView {
    private int bottom;
    private int color;
    private int defaultColor;
    private int defaultSize;
    private int gravity;
    private int height;
    private int iconH;
    private int left;
    private Paint mPaint;
    private int right;
    private int selectColor;
    private int selectSize;
    private int top;

    public FontTextView(Context context) {
        super(context);
        this.color = -1;
        this.height = 1;
        this.defaultColor = 0;
        this.selectColor = 0;
        this.gravity = -1;
    }

    public FontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.color = -1;
        this.height = 1;
        this.defaultColor = 0;
        this.selectColor = 0;
        this.gravity = -1;
        init(context, attributeSet);
    }

    public FontTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.color = -1;
        this.height = 1;
        this.defaultColor = 0;
        this.selectColor = 0;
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
            FontType fontType = null;
            switch (i) {
                case 1:
                    fontType = FontType.SANS_REGULAR;
                    break;
                case 2:
                    fontType = FontType.SANS_BOLD;
                    break;
                case 3:
                    fontType = FontType.SANS_MEDIUM;
                    break;
                case 4:
                    fontType = FontType.SERIF_REGULAR;
                    break;
                case 5:
                    fontType = FontType.SERIF_BOLD;
                    break;
                case 6:
                    fontType = FontType.DIN_REGULAR;
                    break;
                case 7:
                    fontType = FontType.DIN_BOLD;
                    break;
                case 8:
                    fontType = FontType.DIN_MEDIUM;
                    break;
                case 9:
                    fontType = FontType.BRUSH_SCRIPT_MT_ITALIC;
                    break;
            }
            Typeface typeface = FontProvider.getTypeface(fontType);
            if (typeface == Typeface.DEFAULT) {
                this.gravity = getGravity() & 112;
                this.left = getPaddingLeft();
                this.top = getExtendedPaddingTop();
                this.right = getPaddingRight();
                this.bottom = getExtendedPaddingBottom();
                modifyBottom();
            } else {
                setTypeface(typeface);
            }
        }
        this.color = typedArrayObtainStyledAttributes.getColor(R.styleable.FontTextView_underLineColor, -1);
        this.height = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.FontTextView_underLineHeight, 1);
        this.defaultSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FontTextView_defaultSize, 0);
        this.selectSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FontTextView_selectSize, 0);
    }

    private void modifyBottom() {
        int i;
        float textSize = getTextSize();
        int i2 = this.iconH;
        if (i2 >= textSize) {
            textSize = i2;
            i = (int) (textSize / 1.8d);
        } else {
            i = (int) (textSize / 4.0f);
        }
        int i3 = this.gravity;
        if (i3 == 17 || i3 == 16) {
            setPadding(this.left, this.top + ((int) ((textSize * 13.0f) / 60.0f)), this.right, this.bottom + ((int) ((textSize / 13.0f) / 60.0f)));
        } else if (i3 == 80) {
            setPadding(this.left, this.top + ((int) ((7.0f * textSize) / 30.0f)) + ((int) (textSize / 5.0f)), this.right, this.bottom);
        } else {
            setPadding(this.left, this.top + ((int) ((textSize * 7.0f) / 30.0f)), this.right, this.bottom + i);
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

    public void setDefaultColor(int i) {
        this.defaultColor = i;
    }

    public void setDefaultSize(int i) {
        this.defaultSize = i;
    }

    public void setFontType(FontType fontType) {
        Typeface typeface = FontProvider.getTypeface(fontType);
        if (typeface != Typeface.DEFAULT) {
            setTypeface(typeface);
            return;
        }
        if (-1 == this.gravity) {
            this.gravity = getGravity() & 112;
            this.left = getPaddingLeft();
            this.top = getExtendedPaddingTop();
            this.right = getPaddingRight();
            this.bottom = getExtendedPaddingBottom();
        }
        modifyBottom();
    }

    public void setIconH(int i) {
        this.iconH = i;
        modifyBottom();
    }

    public void setSelectColor(int i) {
        this.selectColor = i;
    }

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
    public void setTextSize(float f) {
        super.setTextSize(f);
        if (-1 == this.gravity) {
            this.gravity = getGravity() & 112;
            this.left = getPaddingLeft();
            this.top = getExtendedPaddingTop();
            this.right = getPaddingRight();
            this.bottom = getExtendedPaddingBottom();
        }
        modifyBottom();
    }
}
