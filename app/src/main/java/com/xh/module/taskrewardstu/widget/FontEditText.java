package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatEditText;
import com.xh.xhcore.common.adaptation.TextViewAdaptationUtil;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/FontEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "canVerticalScroll", "", "modifyBottom", "", "isDefault", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setFontType", "fontType", "Lcom/xuehai/provider/core/font/FontType;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class FontEditText extends AppCompatEditText {
    public Map<Integer, View> _$_findViewCache;

    public FontEditText(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FontEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FontEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        setIncludeFontPadding(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xh.module.taskrewardstu.R.styleable.FontTextView);
        int i2 = typedArrayObtainStyledAttributes.getInt(com.xh.module.taskrewardstu.R.styleable.FontTextView_typefaceMode, 0);
        if (10 == i2) {
            setTypeface(TextViewAdaptationUtil.getFullTypeface());
        } else if (i2 != 0) {
            FontType fontType = null;
            switch (i2) {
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
            setFontType(fontType);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final boolean canVerticalScroll() {
        int scrollY = getScrollY();
        int height = getLayout().getHeight() - ((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom());
        return height != 0 && (scrollY > 0 || scrollY < height - 1);
    }

    private final void modifyBottom(boolean isDefault) {
        float textSize = getTextSize();
        if (isDefault) {
            return;
        }
        if (getGravity() == 17 || getGravity() == 16) {
            setPadding(getLeft(), getTop(), getRight(), getBottom() + ((int) (textSize / 7.5d)));
        } else if (getGravity() == 80) {
            setPadding(getLeft(), getTop() + ((int) (textSize / 7.5d)), getRight(), getBottom());
        } else {
            setPadding(getLeft(), getTop(), getRight(), getBottom() + ((int) (textSize / 7.5d)));
        }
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

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (canVerticalScroll()) {
            getParent().requestDisallowInterceptTouchEvent(true);
            if (event != null && event.getAction() == 1) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onTouchEvent(event);
    }

    public void setFontType(FontType fontType) {
        Typeface typeface = FontProvider.getTypeface(fontType);
        setTypeface(typeface);
        if (-1 == getGravity()) {
            setGravity(getGravity() & 112);
            setLeft(getPaddingLeft());
            setTop(getExtendedPaddingTop());
            setRight(getPaddingRight());
            setBottom(getExtendedPaddingBottom());
        }
        modifyBottom(Typeface.DEFAULT == typeface);
    }
}
