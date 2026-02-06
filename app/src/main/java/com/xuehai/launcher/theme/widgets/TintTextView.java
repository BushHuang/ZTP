package com.xuehai.launcher.theme.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.xuehai.launcher.theme.AppCompatBackgroundHelper;
import com.xuehai.launcher.theme.AppCompatTextHelper;
import com.xuehai.launcher.theme.ext.BackgroundExtensible;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000bH\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/theme/widgets/TintTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lcom/xuehai/launcher/theme/widgets/Tintable;", "Lcom/xuehai/launcher/theme/ext/BackgroundExtensible;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "appCompatBackgroundHelper", "Lcom/xuehai/launcher/theme/AppCompatBackgroundHelper;", "appCompatTextHelper", "Lcom/xuehai/launcher/theme/AppCompatTextHelper;", "setBackgroundTintList", "", "resId", "tint", "themeResId", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TintTextView extends AppCompatTextView implements Tintable, BackgroundExtensible {
    public Map<Integer, View> _$_findViewCache;
    private AppCompatBackgroundHelper appCompatBackgroundHelper;
    private AppCompatTextHelper appCompatTextHelper;

    public TintTextView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public TintTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public TintTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        if (isInEditMode()) {
            return;
        }
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        appCompatTextHelper.loadFromAttribute(attributeSet, i);
        this.appCompatTextHelper = appCompatTextHelper;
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

    @Override
    public void setBackgroundTintList(int resId) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.appCompatBackgroundHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.setBackgroundTintList(resId);
        }
    }

    @Override
    public void tint(int themeResId) {
        AppCompatTextHelper appCompatTextHelper = this.appCompatTextHelper;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.tint(themeResId);
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.appCompatBackgroundHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.tint(themeResId);
        }
    }
}
