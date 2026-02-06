package com.xuehai.launcher.home;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xuehai.launcher.common.widget.ProgressLoadingView;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.cache.IconCache;
import com.xuehai.launcher.home.HomeItem;
import com.xuehai.launcher.platform.databinding.HomeAppCardItem1x1Binding;
import com.xuehai.launcher.theme.widgets.TintTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/home/AppCardX11Holder;", "Lcom/xuehai/launcher/home/AppCardHolder;", "binding", "Lcom/xuehai/launcher/platform/databinding/HomeAppCardItem1x1Binding;", "(Lcom/xuehai/launcher/platform/databinding/HomeAppCardItem1x1Binding;)V", "getAppUpdateHost", "Lcom/xuehai/launcher/home/AppUpdateHost;", "hideMessageCountTip", "", "lockApp", "setup", "homeItem", "Lcom/xuehai/launcher/home/HomeItem;", "showMessageCountTip", "messageTip", "", "unlockApp", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppCardX11Holder extends AppCardHolder {
    private final HomeAppCardItem1x1Binding binding;

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<Integer> downloadProgressColor$delegate = LazyKt.lazy(new Function0<Integer>() {
        @Override
        public final Integer invoke() {
            return Integer.valueOf(Color.parseColor("#FFFFFF"));
        }
    });
    private static final Lazy<Integer> downloadBgColor$delegate = LazyKt.lazy(new Function0<Integer>() {
        @Override
        public final Integer invoke() {
            return Integer.valueOf(Color.parseColor("#aa666666"));
        }
    });
    private static final Lazy<Bitmap> progressBitmap$delegate = LazyKt.lazy(new Function0<Bitmap>() {
        @Override
        public final Bitmap invoke() {
            return IconCache.INSTANCE.makeIconBitmap(new ColorDrawable(0), 40);
        }
    });

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/home/AppCardX11Holder$Companion;", "", "()V", "downloadBgColor", "", "getDownloadBgColor", "()I", "downloadBgColor$delegate", "Lkotlin/Lazy;", "downloadProgressColor", "getDownloadProgressColor", "downloadProgressColor$delegate", "progressBitmap", "Landroid/graphics/Bitmap;", "getProgressBitmap", "()Landroid/graphics/Bitmap;", "progressBitmap$delegate", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int getDownloadBgColor() {
            return ((Number) AppCardX11Holder.downloadBgColor$delegate.getValue()).intValue();
        }

        private final int getDownloadProgressColor() {
            return ((Number) AppCardX11Holder.downloadProgressColor$delegate.getValue()).intValue();
        }

        private final Bitmap getProgressBitmap() {
            return (Bitmap) AppCardX11Holder.progressBitmap$delegate.getValue();
        }
    }

    public AppCardX11Holder(HomeAppCardItem1x1Binding homeAppCardItem1x1Binding) {
        Intrinsics.checkNotNullParameter(homeAppCardItem1x1Binding, "binding");
        View root = homeAppCardItem1x1Binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        super(root);
        this.binding = homeAppCardItem1x1Binding;
    }

    @Override
    public AppUpdateHost getAppUpdateHost() {
        AppUpdateHost appUpdateHost = this.binding.appCardUpdateHost;
        Intrinsics.checkNotNullExpressionValue(appUpdateHost, "binding.appCardUpdateHost");
        return appUpdateHost;
    }

    @Override
    public void hideMessageCountTip() {
        TextView textView = this.binding.appCardMessageTv;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.appCardMessageTv");
        ViewExtKt.gone(textView);
    }

    @Override
    public void lockApp() {
        ImageView imageView = this.binding.appCardLockIv;
        Intrinsics.checkNotNullExpressionValue(imageView, "binding.appCardLockIv");
        ViewExtKt.visible(imageView);
    }

    @Override
    public void setup(HomeItem homeItem) {
        Intrinsics.checkNotNullParameter(homeItem, "homeItem");
        ProgressLoadingView appCardProgressView = this.binding.appCardUpdateHost.getAppCardProgressView();
        appCardProgressView.setProgressColor(INSTANCE.getDownloadProgressColor());
        appCardProgressView.setDefaultColor(INSTANCE.getDownloadBgColor());
        appCardProgressView.setImageBitmap(INSTANCE.getProgressBitmap());
        AppUpdateHost appUpdateHost = this.binding.appCardUpdateHost;
        Intrinsics.checkNotNullExpressionValue(appUpdateHost, "binding.appCardUpdateHost");
        ViewExtKt.gone(appUpdateHost);
        if (homeItem instanceof HomeItem.AppCard) {
            HomeItem.AppCard appCard = (HomeItem.AppCard) homeItem;
            this.binding.appCardNameTv.setText(appCard.getAppName());
            if (appCard.getAppInfo().getProgramType() == 2) {
                this.binding.appCardTypeTv.setText("三方应用");
                TintTextView tintTextView = this.binding.appCardTypeTv;
                Intrinsics.checkNotNullExpressionValue(tintTextView, "binding.appCardTypeTv");
                ViewExtKt.visible(tintTextView);
            } else if (appCard.getAppInfo().getProgramType() == 4) {
                this.binding.appCardTypeTv.setText("个人应用");
                TintTextView tintTextView2 = this.binding.appCardTypeTv;
                Intrinsics.checkNotNullExpressionValue(tintTextView2, "binding.appCardTypeTv");
                ViewExtKt.visible(tintTextView2);
            } else {
                this.binding.appCardTypeTv.setText("");
                TintTextView tintTextView3 = this.binding.appCardTypeTv;
                Intrinsics.checkNotNullExpressionValue(tintTextView3, "binding.appCardTypeTv");
                ViewExtKt.gone(tintTextView3);
            }
            ImageView imageView = this.binding.appCardLogoIv;
            Intrinsics.checkNotNullExpressionValue(imageView, "binding.appCardLogoIv");
            AppCardHolder.setIcon$default(this, imageView, appCard, null, 4, null);
        }
    }

    @Override
    public void showMessageCountTip(String messageTip) {
        Intrinsics.checkNotNullParameter(messageTip, "messageTip");
        this.binding.appCardMessageTv.setText(messageTip);
        TextView textView = this.binding.appCardMessageTv;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.appCardMessageTv");
        ViewExtKt.visible(textView);
    }

    @Override
    public void unlockApp() {
        ImageView imageView = this.binding.appCardLockIv;
        Intrinsics.checkNotNullExpressionValue(imageView, "binding.appCardLockIv");
        ViewExtKt.gone(imageView);
    }
}
