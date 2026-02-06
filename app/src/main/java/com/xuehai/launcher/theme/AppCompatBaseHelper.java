package com.xuehai.launcher.theme;

import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.graphics.drawable.DrawableCompat;
import com.xuehai.launcher.theme.widgets.Tintable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0014J\b\u0010\u0018\u001a\u00020\u0007H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/theme/AppCompatBaseHelper;", "T", "Landroid/view/View;", "Lcom/xuehai/launcher/theme/widgets/Tintable;", "mView", "(Landroid/view/View;)V", "mSkipNextApply", "", "getMView", "()Landroid/view/View;", "Landroid/view/View;", "applySupportTint", "", "drawable", "Landroid/graphics/drawable/Drawable;", "tintInfo", "Lcom/xuehai/launcher/theme/TintInfo;", "loadFromAttribute", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "setSkipNextApply", "flag", "skipNextApply", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AppCompatBaseHelper<T extends View> implements Tintable {
    private boolean mSkipNextApply;
    private final T mView;

    public AppCompatBaseHelper(T t) {
        Intrinsics.checkNotNullParameter(t, "mView");
        this.mView = t;
    }

    public final void applySupportTint(Drawable drawable, TintInfo tintInfo) {
        if (drawable != null) {
            if ((tintInfo != null ? tintInfo.getMTintList() : null) == null) {
                return;
            }
            DrawableCompat.setTintList(drawable, tintInfo.getMTintList());
            drawable.invalidateSelf();
        }
    }

    public final T getMView() {
        return this.mView;
    }

    public abstract void loadFromAttribute(AttributeSet attrs, int defStyleAttr);

    protected void setSkipNextApply(boolean flag) {
        this.mSkipNextApply = flag;
    }

    protected boolean skipNextApply() {
        if (this.mSkipNextApply) {
            this.mSkipNextApply = false;
            return true;
        }
        this.mSkipNextApply = true;
        return false;
    }
}
