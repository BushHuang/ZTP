package com.xuehai.launcher.theme.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.xuehai.launcher.theme.AppCompatBackgroundHelper;
import com.xuehai.launcher.theme.AppCompatImageHelper;
import com.xuehai.launcher.theme.ext.BackgroundExtensible;
import com.xuehai.launcher.theme.ext.ImageExtensible;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\fH\u0016R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/theme/widgets/TintImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lcom/xuehai/launcher/theme/widgets/Tintable;", "Lcom/xuehai/launcher/theme/ext/ImageExtensible;", "Lcom/xuehai/launcher/theme/ext/BackgroundExtensible;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "appCompatBackgroundHelper", "Lcom/xuehai/launcher/theme/AppCompatBackgroundHelper;", "appCompatImageHelper", "Lcom/xuehai/launcher/theme/AppCompatImageHelper;", "resetBackground", "", "resetImage", "setBackgroundTintList", "resId", "setImageTintList", "tint", "themeResId", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TintImageView extends AppCompatImageView implements Tintable, ImageExtensible, BackgroundExtensible {
    public Map<Integer, View> _$_findViewCache;
    private AppCompatBackgroundHelper appCompatBackgroundHelper;
    private AppCompatImageHelper appCompatImageHelper;

    public TintImageView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public TintImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public TintImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        if (isInEditMode()) {
            return;
        }
        AppCompatImageHelper appCompatImageHelper = new AppCompatImageHelper(this);
        appCompatImageHelper.loadFromAttribute(attributeSet, i);
        this.appCompatImageHelper = appCompatImageHelper;
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        appCompatBackgroundHelper.loadFromAttribute(attributeSet, i);
        this.appCompatBackgroundHelper = appCompatBackgroundHelper;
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

    public final void resetBackground() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.appCompatBackgroundHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.reset();
        }
    }

    public final void resetImage() {
        AppCompatImageHelper appCompatImageHelper = this.appCompatImageHelper;
        if (appCompatImageHelper != null) {
            appCompatImageHelper.reset();
        }
    }

    @Override
    public void setBackgroundTintList(int resId) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.appCompatBackgroundHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.setBackgroundTintList(resId);
        }
    }

    @Override
    public void setImageTintList(int resId) {
        AppCompatImageHelper appCompatImageHelper = this.appCompatImageHelper;
        if (appCompatImageHelper != null) {
            appCompatImageHelper.setImageTintList(resId);
        }
    }

    @Override
    public void tint(int themeResId) {
        AppCompatImageHelper appCompatImageHelper = this.appCompatImageHelper;
        if (appCompatImageHelper != null) {
            appCompatImageHelper.tint(themeResId);
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.appCompatBackgroundHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.tint(themeResId);
        }
    }
}
