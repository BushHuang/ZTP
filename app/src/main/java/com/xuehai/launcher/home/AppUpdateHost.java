package com.xuehai.launcher.home;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.http.download.BoxDownload;
import com.xuehai.launcher.common.widget.ProgressLoadingView;
import com.xuehai.launcher.component.ext.ViewExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010'\u001a\u00020(H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\u00142\u0006\u0010*\u001a\u00020\tH\u0003J\b\u0010+\u001a\u00020(H\u0002J\u0012\u0010,\u001a\u00020(2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J \u0010/\u001a\u00020(2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010$\u001a\u00020\t2\u0006\u00100\u001a\u00020\tJ\u0010\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\tH\u0002J\b\u00103\u001a\u00020(H\u0003J\b\u00104\u001a\u00020(H\u0002J\u0010\u00105\u001a\u00020(2\b\u00106\u001a\u0004\u0018\u000107J\u0012\u00108\u001a\u00020(2\b\b\u0001\u00109\u001a\u00020\tH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/home/AppUpdateHost;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "appCardProgressBg", "Landroid/view/View;", "appCardProgressView", "Lcom/xuehai/launcher/common/widget/ProgressLoadingView;", "getAppCardProgressView", "()Lcom/xuehai/launcher/common/widget/ProgressLoadingView;", "appCardShadeIv", "Landroid/widget/ImageView;", "loadingAnim", "Landroid/graphics/drawable/AnimatedVectorDrawable;", "getLoadingAnim", "()Landroid/graphics/drawable/AnimatedVectorDrawable;", "setLoadingAnim", "(Landroid/graphics/drawable/AnimatedVectorDrawable;)V", "progressEnable", "", "getProgressEnable", "()Z", "setProgressEnable", "(Z)V", "setAnimationType", "getSetAnimationType", "()I", "setSetAnimationType", "(I)V", "updateStatus", "getUpdateStatus", "setUpdateStatus", "finished", "", "getAnimatedVectorDrawable", "drawableId", "installing", "loadProgressAnim", "url", "", "onProgress", "progress", "setPercent", "percent", "startLoadingAnim", "stopLoadingAnim", "updateBackground", "drawable", "Landroid/graphics/drawable/Drawable;", "updateShadeState", "shadeId", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppUpdateHost extends LinearLayout {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final View appCardProgressBg;
    private final ProgressLoadingView appCardProgressView;
    private final ImageView appCardShadeIv;
    private AnimatedVectorDrawable loadingAnim;
    private boolean progressEnable;
    private int setAnimationType;
    private int updateStatus;

    public AppUpdateHost(Context context) {
        super(context);
        this.progressEnable = true;
        this.setAnimationType = -1;
        View viewInflate = LinearLayout.inflate(getContext(), R.layout.app_update_layout, this);
        View viewFindViewById = viewInflate.findViewById(R.id.appCardProgressBg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.appCardProgressBg)");
        this.appCardProgressBg = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.appCardProgressView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.appCardProgressView)");
        this.appCardProgressView = (ProgressLoadingView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.appCardShadeIv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.appCardShadeIv)");
        this.appCardShadeIv = (ImageView) viewFindViewById3;
    }

    public AppUpdateHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.progressEnable = true;
        this.setAnimationType = -1;
        View viewInflate = LinearLayout.inflate(getContext(), R.layout.app_update_layout, this);
        View viewFindViewById = viewInflate.findViewById(R.id.appCardProgressBg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.appCardProgressBg)");
        this.appCardProgressBg = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.appCardProgressView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.appCardProgressView)");
        this.appCardProgressView = (ProgressLoadingView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.appCardShadeIv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.appCardShadeIv)");
        this.appCardShadeIv = (ImageView) viewFindViewById3;
    }

    public AppUpdateHost(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.progressEnable = true;
        this.setAnimationType = -1;
        View viewInflate = LinearLayout.inflate(getContext(), R.layout.app_update_layout, this);
        View viewFindViewById = viewInflate.findViewById(R.id.appCardProgressBg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.appCardProgressBg)");
        this.appCardProgressBg = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.appCardProgressView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.appCardProgressView)");
        this.appCardProgressView = (ProgressLoadingView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.appCardShadeIv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.appCardShadeIv)");
        this.appCardShadeIv = (ImageView) viewFindViewById3;
    }

    private final void finished() {
        setPercent(100);
        stopLoadingAnim();
        ViewExtKt.gone(this);
    }

    private final AnimatedVectorDrawable getAnimatedVectorDrawable(int drawableId) throws Resources.NotFoundException {
        Drawable drawable = ResourcesCompat.getDrawable(getContext().getResources(), drawableId, getContext().getTheme());
        if (drawable instanceof AnimatedVectorDrawable) {
            return (AnimatedVectorDrawable) drawable;
        }
        return null;
    }

    private final void installing() {
        setPercent(0);
        startLoadingAnim();
    }

    private final void loadProgressAnim(String url) {
        boolean zIsFromBox = BoxDownload.INSTANCE.isFromBox(url);
        this.setAnimationType = zIsFromBox ? 1 : 0;
        this.appCardProgressView.setAnimationType(zIsFromBox ? 1 : 0);
    }

    private final void setPercent(int percent) {
        this.appCardProgressView.setPercent(percent);
    }

    private final void startLoadingAnim() {
        if (this.loadingAnim == null) {
            this.loadingAnim = getAnimatedVectorDrawable(R.drawable.download_loading_img);
        }
        AnimatedVectorDrawable animatedVectorDrawable = this.loadingAnim;
        if (animatedVectorDrawable != null) {
            if (this.appCardShadeIv.getDrawable() != animatedVectorDrawable) {
                ViewExtKt.visible(this.appCardShadeIv);
                this.appCardShadeIv.setImageDrawable(animatedVectorDrawable);
            }
            if (animatedVectorDrawable.isRunning()) {
                return;
            }
            animatedVectorDrawable.start();
        }
    }

    private final void stopLoadingAnim() {
        AnimatedVectorDrawable animatedVectorDrawable = this.loadingAnim;
        if (animatedVectorDrawable != null) {
            animatedVectorDrawable.stop();
            this.loadingAnim = null;
            this.appCardShadeIv.setImageDrawable(null);
        }
    }

    private final void updateShadeState(int shadeId) {
        this.appCardShadeIv.setImageResource(shadeId);
        ViewExtKt.visible(this.appCardShadeIv);
        ViewExtKt.invisible(this.appCardProgressView);
        setPercent(0);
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

    public final ProgressLoadingView getAppCardProgressView() {
        return this.appCardProgressView;
    }

    public final AnimatedVectorDrawable getLoadingAnim() {
        return this.loadingAnim;
    }

    public final boolean getProgressEnable() {
        return this.progressEnable;
    }

    public final int getSetAnimationType() {
        return this.setAnimationType;
    }

    public final int getUpdateStatus() {
        return this.updateStatus;
    }

    public final void onProgress(String url, int updateStatus, int progress) {
        if (!this.progressEnable) {
            ViewExtKt.gone(this);
            return;
        }
        this.updateStatus = updateStatus;
        if (updateStatus == 0 || updateStatus == 101) {
            ViewExtKt.gone(this);
        } else {
            ViewExtKt.visible(this);
        }
        if (updateStatus != 0) {
            if (updateStatus == 1) {
                updateShadeState(R.drawable.ic_download_wait);
                return;
            }
            if (updateStatus == 21) {
                installing();
                return;
            }
            if (updateStatus != 101) {
                switch (updateStatus) {
                    case 11:
                        updateShadeState(R.drawable.ic_download_default);
                        return;
                    case 12:
                        loadProgressAnim(url);
                        ViewExtKt.gone(this.appCardShadeIv);
                        setPercent(0);
                        return;
                    case 13:
                        ViewExtKt.gone(this.appCardShadeIv);
                        if (this.setAnimationType < 0) {
                            loadProgressAnim(url);
                        }
                        ViewExtKt.visible(this.appCardProgressView);
                        setPercent(progress);
                        return;
                    case 14:
                        setPercent(0);
                        return;
                    case 15:
                        break;
                    case 16:
                        updateShadeState(R.drawable.ic_download_pause);
                        return;
                    default:
                        switch (updateStatus) {
                            case 23:
                                updateShadeState(R.drawable.ic_installation);
                                break;
                            case 24:
                            case 25:
                                break;
                            default:
                                finished();
                                break;
                        }
                        return;
                }
                updateShadeState(R.drawable.ic_download_fail);
                return;
            }
        }
        finished();
    }

    public final void setLoadingAnim(AnimatedVectorDrawable animatedVectorDrawable) {
        this.loadingAnim = animatedVectorDrawable;
    }

    public final void setProgressEnable(boolean z) {
        this.progressEnable = z;
    }

    public final void setSetAnimationType(int i) {
        this.setAnimationType = i;
    }

    public final void setUpdateStatus(int i) {
        this.updateStatus = i;
    }

    public final void updateBackground(Drawable drawable) {
        this.appCardProgressBg.setBackground(drawable);
    }
}
