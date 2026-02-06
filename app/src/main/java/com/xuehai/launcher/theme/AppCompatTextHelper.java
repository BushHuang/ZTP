package com.xuehai.launcher.theme;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xuehai.launcher.component.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\u001a\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/theme/AppCompatTextHelper;", "Lcom/xuehai/launcher/theme/AppCompatBaseHelper;", "Landroid/widget/TextView;", "view", "(Landroid/widget/TextView;)V", "mTintInfo", "Lcom/xuehai/launcher/theme/TintInfo;", "applySupportTextTint", "", "loadFromAttribute", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "tint", "themeResId", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppCompatTextHelper extends AppCompatBaseHelper<TextView> {
    private final TintInfo mTintInfo;

    public AppCompatTextHelper(TextView textView) {
        super(textView);
        Intrinsics.checkNotNullParameter(textView, "view");
        this.mTintInfo = new TintInfo();
    }

    private final void applySupportTextTint() {
        ColorStateList mTintList = this.mTintInfo.getMTintList();
        if (mTintList != null) {
            getMView().setTextColor(mTintList);
        }
    }

    @Override
    public void loadFromAttribute(AttributeSet attrs, int defStyleAttr) {
        ColorStateList colorStateList;
        if (attrs == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getMView().getContext().obtainStyledAttributes(attrs, R.styleable.TintViewTextHelper, defStyleAttr, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.TintViewTextHelper_textColorTint) && (colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.TintViewTextHelper_textColorTint)) != null) {
            this.mTintInfo.setMTintList(colorStateList);
            applySupportTextTint();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override
    public void tint(int themeResId) {
        TintManager tintManager = TintManager.INSTANCE;
        Context context = getMView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mView.context");
        ColorStateList colorStateList = tintManager.getColorStateList(context, R.attr.textColorTint);
        if (colorStateList != null) {
            getMView().setTextColor(colorStateList);
        }
    }
}
