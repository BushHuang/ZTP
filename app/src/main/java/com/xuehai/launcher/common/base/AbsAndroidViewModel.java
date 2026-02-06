package com.xuehai.launcher.common.base;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0015\u0010\t\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\bJ\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\bJ)\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\b2\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0015\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "mApplication", "Landroid/app/Application;", "(Landroid/app/Application;)V", "decodeResource", "Landroid/graphics/Bitmap;", "resId", "", "getApplication", "T", "()Landroid/app/Application;", "getColor", "colorRes", "getDimen", "dimen", "getResource", "Landroid/content/res/Resources;", "getScreenWidth", "getString", "", "stringRes", "args", "", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "showProgress", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AbsAndroidViewModel extends AbsViewModel {
    private final Application mApplication;

    public AbsAndroidViewModel(Application application) {
        Intrinsics.checkNotNullParameter(application, "mApplication");
        this.mApplication = application;
    }

    public final Bitmap decodeResource(int resId) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResource(), resId);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(getResource(), resId)");
        return bitmapDecodeResource;
    }

    public final <T extends Application> T getApplication() {
        return (T) this.mApplication;
    }

    public final int getColor(int colorRes) {
        return ContextCompat.getColor(getApplication(), colorRes);
    }

    public final int getDimen(int dimen) {
        return getResource().getDimensionPixelOffset(dimen);
    }

    public final Resources getResource() {
        Resources resources = this.mApplication.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "mApplication.resources");
        return resources;
    }

    public final int getScreenWidth() {
        return getResource().getDisplayMetrics().widthPixels;
    }

    public final String getString(int stringRes) {
        String string = getApplication().getString(stringRes);
        Intrinsics.checkNotNullExpressionValue(string, "getApplication<Application>().getString(stringRes)");
        return string;
    }

    public final String getString(int stringRes, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String string = BaseApplication.INSTANCE.getInstance().getString(stringRes, Arrays.copyOf(args, args.length));
        Intrinsics.checkNotNullExpressionValue(string, "BaseApplication.getInsta…tString(stringRes, *args)");
        return string;
    }

    public final void showProgress(int stringRes) {
        showProgress(getString(stringRes));
    }
}
