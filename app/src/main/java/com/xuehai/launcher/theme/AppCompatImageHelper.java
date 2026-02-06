package com.xuehai.launcher.theme;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.theme.ext.ImageExtensible;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/theme/AppCompatImageHelper;", "Lcom/xuehai/launcher/theme/AppCompatBaseHelper;", "Landroid/widget/ImageView;", "Lcom/xuehai/launcher/theme/ext/ImageExtensible;", "view", "(Landroid/widget/ImageView;)V", "defaultTintInfo", "Lcom/xuehai/launcher/theme/TintInfo;", "mTintInfo", "applySupportImageTint", "", "loadFromAttribute", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "reset", "setImageTintList", "resId", "tint", "themeResId", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppCompatImageHelper extends AppCompatBaseHelper<ImageView> implements ImageExtensible {
    private final TintInfo defaultTintInfo;
    private final TintInfo mTintInfo;

    public AppCompatImageHelper(ImageView imageView) {
        super(imageView);
        Intrinsics.checkNotNullParameter(imageView, "view");
        this.mTintInfo = new TintInfo();
        this.defaultTintInfo = new TintInfo();
    }

    private final void applySupportImageTint() {
        ColorStateList mTintList = this.mTintInfo.getMTintList();
        if (mTintList != null) {
            ImageViewCompat.setImageTintList(getMView(), mTintList);
        }
    }

    @Override
    public void loadFromAttribute(AttributeSet attrs, int defStyleAttr) {
        ColorStateList colorStateList;
        if (attrs == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getMView().getContext().obtainStyledAttributes(attrs, R.styleable.TintImageView, defStyleAttr, 0);
        if ((typedArrayObtainStyledAttributes.hasValue(R.styleable.TintImageView_imageTintEnable) ? typedArrayObtainStyledAttributes.getBoolean(R.styleable.TintImageView_imageTintEnable, true) : true) && typedArrayObtainStyledAttributes.hasValue(R.styleable.TintImageView_imageTint) && (colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.TintImageView_imageTint)) != null) {
            this.mTintInfo.setMTintList(colorStateList);
            this.mTintInfo.setXmlDefault(true);
            this.defaultTintInfo.copyFrom(this.mTintInfo);
            applySupportImageTint();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void reset() {
        this.mTintInfo.copyFrom(this.defaultTintInfo);
        applySupportImageTint();
    }

    @Override
    public void setImageTintList(int resId) {
        if (resId <= 0) {
            return;
        }
        this.mTintInfo.setXmlDefault(false);
        this.mTintInfo.setMTintList(ContextCompat.getColorStateList(getMView().getContext(), resId));
        applySupportImageTint();
    }

    @Override
    public void tint(int themeResId) {
        if (this.mTintInfo.getIsXmlDefault()) {
            TintManager tintManager = TintManager.INSTANCE;
            Context context = getMView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "mView.context");
            ColorStateList colorStateList = tintManager.getColorStateList(context, R.attr.imageTint);
            if (colorStateList != null) {
                this.mTintInfo.setMTintList(colorStateList);
            }
        }
        applySupportImageTint();
    }
}
