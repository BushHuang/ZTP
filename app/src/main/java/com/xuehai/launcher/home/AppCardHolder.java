package com.xuehai.launcher.home;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.bumptech.glide.BitmapRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestListener;
import com.xuehai.launcher.application.util.AppProgressHandler;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.common.util.StartSpecialPackageNameUtils;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.home.HomeItem;
import com.zaze.utils.BmpUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0013H&J.\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\fH&J\b\u0010\u001c\u001a\u00020\u0013H&J\u001e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0006¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/home/AppCardHolder;", "Lcom/xuehai/launcher/home/HomeViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "enableResponseApp", "", "appCard", "Lcom/xuehai/launcher/home/HomeItem$AppCard;", "updateDetail", "Lcom/xuehai/launcher/application/util/AppProgressHandler$UpdateDetail;", "getAppMessageCountTip", "", "packageName", "updateStatus", "", "getAppUpdateHost", "Lcom/xuehai/launcher/home/AppUpdateHost;", "hideMessageCountTip", "", "lockApp", "setIcon", "Landroid/widget/ImageView;", "listener", "Lcom/bumptech/glide/request/RequestListener;", "Landroid/graphics/Bitmap;", "showMessageCountTip", "messageTip", "unlockApp", "updateAppStatus", "isControlLoadComplete", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AppCardHolder extends HomeViewHolder {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<AnimationSet> scaleAnimation$delegate = LazyKt.lazy(new Function0<AnimationSet>() {
        @Override
        public final AnimationSet invoke() {
            AnimationSet animationSet = new AnimationSet(false);
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.9f, 1.0f, 0.9f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setInterpolator(new LinearInterpolator());
            scaleAnimation.setDuration(100L);
            animationSet.addAnimation(scaleAnimation);
            return animationSet;
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/home/AppCardHolder$Companion;", "", "()V", "scaleAnimation", "Landroid/view/animation/AnimationSet;", "getScaleAnimation", "()Landroid/view/animation/AnimationSet;", "scaleAnimation$delegate", "Lkotlin/Lazy;", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AnimationSet getScaleAnimation() {
            return (AnimationSet) AppCardHolder.scaleAnimation$delegate.getValue();
        }
    }

    public AppCardHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    private final boolean enableResponseApp(HomeItem.AppCard appCard, AppProgressHandler.UpdateDetail updateDetail) {
        ApplicationInfo applicationInfo;
        String packageName = appCard.getPackageName();
        if (!DeviceSupportCompat.INSTANCE.isDeviceSupport() || !DeviceModelUtil.isSMP620() || !TextUtils.equals(packageName, "com.xh.arespunc") || (applicationInfo = ApplicationUtil.getApplicationInfo(packageName)) == null || applicationInfo.enabled) {
            return false;
        }
        MyLog.d("ApplicationPolicyProxy", "卸载响应APP，设置为禁用响应APP后，设置为启用响应APP的状态");
        ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        applicationPolicyProxy.setEnableApplication(packageName);
        AppUpdateTask appUpdateTask = ModelFactory.getAppUpdateModel().getAppUpdateTask(packageName);
        if (appUpdateTask != null) {
            appUpdateTask.setStatus(101);
        }
        ModelFactory.getAppUpdateModel().saveAppUpdateTask(appUpdateTask);
        AppProgressHandler.INSTANCE.getInstance().post(packageName, 101, 0);
        return true;
    }

    private final String getAppMessageCountTip(String packageName, int updateStatus) {
        if (updateStatus != 0 && updateStatus != 101) {
            return (String) null;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        int messageUnReadCount = ProviderUtil.getMessageUnReadCount(context, packageName);
        if (messageUnReadCount <= 0) {
            return (String) null;
        }
        boolean z = false;
        if (1 <= messageUnReadCount && messageUnReadCount < 100) {
            z = true;
        }
        return z ? String.valueOf(messageUnReadCount) : "99+";
    }

    public static void setIcon$default(AppCardHolder appCardHolder, ImageView imageView, HomeItem.AppCard appCard, RequestListener requestListener, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setIcon");
        }
        if ((i & 4) != 0) {
            requestListener = null;
        }
        appCardHolder.setIcon(imageView, appCard, requestListener);
    }

    private static final boolean m978updateAppStatus$lambda1(HomeItem.AppCard appCard, View view) {
        Intrinsics.checkNotNullParameter(appCard, "$appCard");
        appCard.getOnLongClick().invoke(appCard);
        LauncherSPUtil.updateNewAppStatus(appCard.getPackageName(), false);
        return true;
    }

    public abstract AppUpdateHost getAppUpdateHost();

    public abstract void hideMessageCountTip();

    public abstract void lockApp();

    public final void setIcon(ImageView view, HomeItem.AppCard appCard, RequestListener<String, Bitmap> listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(appCard, "appCard");
        String iconUrl = appCard.getIconUrl();
        Bitmap appIcon = appCard.getAppIcon();
        if (appIcon == null) {
            appIcon = ApplicationManager.getAppIconHasDefault(appCard.getPackageName());
        }
        String str = iconUrl;
        if (str == null || str.length() == 0) {
            view.setImageBitmap(appIcon);
            return;
        }
        BitmapRequestBuilder<String, Bitmap> bitmapRequestBuilderDiskCacheStrategy = Glide.with(view.getContext()).load(iconUrl).asBitmap().centerCrop().listener((RequestListener<? super String, Bitmap>) listener).diskCacheStrategy(DiskCacheStrategy.SOURCE);
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "view.resources");
        bitmapRequestBuilderDiskCacheStrategy.error(BmpUtil.bitmap2Drawable(resources, appIcon)).into(view);
    }

    public abstract void showMessageCountTip(String messageTip);

    public abstract void unlockApp();

    public final void updateAppStatus(final HomeItem.AppCard appCard, final AppProgressHandler.UpdateDetail updateDetail, final boolean isControlLoadComplete) {
        Intrinsics.checkNotNullParameter(appCard, "appCard");
        Intrinsics.checkNotNullParameter(updateDetail, "updateDetail");
        if (appCard.getAppInfo().getProgramType() != 3) {
            String packageName = appCard.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "appCard.packageName");
            if (StartSpecialPackageNameUtils.isXhSpecialPackageName(packageName)) {
                appCard.setCanDoMore(false);
            }
        }
        if (!appCard.getCanDoMore()) {
            updateDetail.setUpdateStatus(101);
        }
        final int updateStatus = updateDetail.getUpdateStatus();
        View view = this.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ViewExtKt.onClick(view, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(final View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                if (isControlLoadComplete || !ClientConfig.INSTANCE.isStudentClient()) {
                    int i = updateStatus;
                    if (i != 101 && i != 0) {
                        if (this.enableResponseApp(appCard, updateDetail)) {
                            return;
                        }
                        appCard.getOnClick().invoke(view2, appCard, updateDetail);
                    } else {
                        AnimationSet scaleAnimation = AppCardHolder.INSTANCE.getScaleAnimation();
                        final AppCardHolder appCardHolder = this;
                        final HomeItem.AppCard appCard2 = appCard;
                        final AppProgressHandler.UpdateDetail updateDetail2 = updateDetail;
                        scaleAnimation.setAnimationListener(new Animation.AnimationListener() {
                            @Override
                            public void onAnimationEnd(Animation animation) {
                                AppCardHolder.INSTANCE.getScaleAnimation().setAnimationListener(null);
                                if (!appCardHolder.enableResponseApp(appCard2, updateDetail2)) {
                                    appCard2.getOnClick().invoke(view2, appCard2, updateDetail2);
                                }
                                view2.setClickable(true);
                            }

                            @Override
                            public void onAnimationRepeat(Animation animation) {
                            }

                            @Override
                            public void onAnimationStart(Animation animation) {
                                view2.setClickable(false);
                            }
                        });
                        view2.startAnimation(AppCardHolder.INSTANCE.getScaleAnimation());
                    }
                }
            }
        });
        Unit unit = null;
        if (!appCard.getCanDoMore()) {
            getAppUpdateHost().setProgressEnable(false);
            this.itemView.setOnLongClickListener(null);
            return;
        }
        String packageName2 = appCard.getPackageName();
        getAppUpdateHost().setProgressEnable(true);
        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
        String appMessageCountTip = getAppMessageCountTip(packageName2, updateStatus);
        if (appMessageCountTip != null) {
            showMessageCountTip(appMessageCountTip);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            hideMessageCountTip();
        }
        getAppUpdateHost().onProgress(appCard.getDownloadUrl(), updateStatus, updateDetail.getProgress());
        if (updateDetail.canLongClickApps()) {
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view2) {
                    return AppCardHolder.m978updateAppStatus$lambda1(appCard, view2);
                }
            });
        }
    }
}
