package com.xuehai.launcher.home;

import android.graphics.Bitmap;
import android.view.View;
import com.xuehai.launcher.application.util.AppProgressHandler;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import defpackage.C$r8$backportedMethods$utility$Boolean$1$hashCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/home/HomeItem;", "", "itemType", "", "spanSize", "(II)V", "getItemType", "()I", "getSpanSize", "equals", "", "other", "hashCode", "AppCard", "BannerItem", "DayWord", "EmptyView", "Type", "Lcom/xuehai/launcher/home/HomeItem$AppCard;", "Lcom/xuehai/launcher/home/HomeItem$DayWord;", "Lcom/xuehai/launcher/home/HomeItem$BannerItem;", "Lcom/xuehai/launcher/home/HomeItem$EmptyView;", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class HomeItem {
    private final int itemType;
    private final int spanSize;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 52\u00020\u0001:\u00015B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012K\u0010\f\u001aG\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r\u0012#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\u0002\u0010\u0017J\u0013\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000103H\u0096\u0002J\b\u00104\u001a\u00020\u0005H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001e\u001a\n \u001f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0019\u0010&\u001a\n \u001f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!RV\u0010\f\u001aG\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R,\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0019\u0010-\u001a\n \u001f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0019\u0010/\u001a\n \u001f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!¨\u00066"}, d2 = {"Lcom/xuehai/launcher/home/HomeItem$AppCard;", "Lcom/xuehai/launcher/home/HomeItem;", "appInfo", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "spanSize", "", "canDoMore", "", "appIcon", "Landroid/graphics/Bitmap;", "iconUrl", "", "onClick", "Lkotlin/Function3;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "Lcom/xuehai/launcher/application/util/AppProgressHandler$UpdateDetail;", "updateStatus", "", "onLongClick", "Lkotlin/Function1;", "(Lcom/xuehai/launcher/common/data/entity/AppInfo;IZLandroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "getAppIcon", "()Landroid/graphics/Bitmap;", "setAppIcon", "(Landroid/graphics/Bitmap;)V", "getAppInfo", "()Lcom/xuehai/launcher/common/data/entity/AppInfo;", "appName", "kotlin.jvm.PlatformType", "getAppName", "()Ljava/lang/String;", "getCanDoMore", "()Z", "setCanDoMore", "(Z)V", "downloadUrl", "getDownloadUrl", "getIconUrl", "getOnClick", "()Lkotlin/jvm/functions/Function3;", "getOnLongClick", "()Lkotlin/jvm/functions/Function1;", "packageName", "getPackageName", "versionName", "getVersionName", "equals", "other", "", "hashCode", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AppCard extends HomeItem {
        public static final long CAMERA = -100995;
        public static final long CONTROL = -100998;
        public static final long GALLERY = -100994;
        public static final long LOGOUT = -100999;
        public static final long SETTING = -100996;
        public static final long SYSTEM_TOOLS = -100997;
        private Bitmap appIcon;
        private final AppInfo appInfo;
        private final String appName;
        private boolean canDoMore;
        private final String downloadUrl;
        private final String iconUrl;
        private final Function3<View, AppCard, AppProgressHandler.UpdateDetail, Unit> onClick;
        private final Function1<AppCard, Unit> onLongClick;
        private final String packageName;
        private final String versionName;

        public AppCard(AppInfo appInfo, int i, boolean z, Bitmap bitmap, String str, Function3<? super View, ? super AppCard, ? super AppProgressHandler.UpdateDetail, Unit> function3, Function1<? super AppCard, Unit> function1) {
            super(i > 1 ? 2 : 1, RangesKt.coerceAtLeast(i, 1), null);
            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
            Intrinsics.checkNotNullParameter(function3, "onClick");
            Intrinsics.checkNotNullParameter(function1, "onLongClick");
            boolean z2 = true;
            this.appInfo = appInfo;
            this.canDoMore = z;
            this.appIcon = bitmap;
            this.iconUrl = str;
            this.onClick = function3;
            this.onLongClick = function1;
            String realPackageName = appInfo.getRealPackageName();
            this.packageName = realPackageName == null ? this.appInfo.getPackageName() : realPackageName;
            this.versionName = this.appInfo.getVersionName();
            String showAppName = this.appInfo.getShowAppName();
            if (showAppName != null && showAppName.length() != 0) {
                z2 = false;
            }
            this.appName = z2 ? ApplicationManager.getAppNameHasDefault(this.packageName, "") : this.appInfo.getShowAppName();
            this.downloadUrl = this.appInfo.getDownloadUrl();
        }

        public AppCard(AppInfo appInfo, int i, boolean z, Bitmap bitmap, String str, Function3 function3, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(appInfo, (i2 & 2) != 0 ? appInfo.getShowDisplaySize() : i, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? null : bitmap, (i2 & 16) != 0 ? null : str, function3, (i2 & 64) != 0 ? new Function1<AppCard, Unit>() {
                @Override
                public Unit invoke(AppCard appCard) {
                    invoke2(appCard);
                    return Unit.INSTANCE;
                }

                public final void invoke2(AppCard appCard) {
                    Intrinsics.checkNotNullParameter(appCard, "it");
                }
            } : function1);
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null) || !super.equals(other)) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.home.HomeItem.AppCard");
            }
            AppCard appCard = (AppCard) other;
            return this.canDoMore == appCard.canDoMore && Intrinsics.areEqual(this.iconUrl, appCard.iconUrl) && Intrinsics.areEqual(this.packageName, appCard.packageName) && Intrinsics.areEqual(this.versionName, appCard.versionName) && Intrinsics.areEqual(this.appName, appCard.appName) && Intrinsics.areEqual(this.downloadUrl, appCard.downloadUrl);
        }

        public final Bitmap getAppIcon() {
            return this.appIcon;
        }

        public final AppInfo getAppInfo() {
            return this.appInfo;
        }

        public final String getAppName() {
            return this.appName;
        }

        public final boolean getCanDoMore() {
            return this.canDoMore;
        }

        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final Function3<View, AppCard, AppProgressHandler.UpdateDetail, Unit> getOnClick() {
            return this.onClick;
        }

        public final Function1<AppCard, Unit> getOnLongClick() {
            return this.onLongClick;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        @Override
        public int hashCode() {
            int iHashCode = ((super.hashCode() * 31) + C$r8$backportedMethods$utility$Boolean$1$hashCode.hashCode(this.canDoMore)) * 31;
            String str = this.iconUrl;
            int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.packageName;
            int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.versionName;
            int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.appName;
            int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.downloadUrl;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public final void setAppIcon(Bitmap bitmap) {
            this.appIcon = bitmap;
        }

        public final void setCanDoMore(boolean z) {
            this.canDoMore = z;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/home/HomeItem$BannerItem;", "Lcom/xuehai/launcher/home/HomeItem;", "banners", "", "Lcom/xuehai/launcher/common/data/entity/Banner;", "(Ljava/util/List;)V", "getBanners", "()Ljava/util/List;", "equals", "", "other", "", "hashCode", "", "toString", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Banner extends HomeItem {
        private final List<com.xuehai.launcher.common.data.entity.Banner> banners;

        public Banner(List<com.xuehai.launcher.common.data.entity.Banner> list) {
            super(5, 4, null);
            Intrinsics.checkNotNullParameter(list, "banners");
            this.banners = list;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null) || !super.equals(other)) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.home.HomeItem.BannerItem");
            }
            Banner banner = (Banner) other;
            return (this.banners.size() == banner.banners.size() && Intrinsics.areEqual(CollectionsKt.toSet(this.banners), CollectionsKt.toSet(banner.banners))) || Intrinsics.areEqual(this.banners, banner.banners);
        }

        public final List<com.xuehai.launcher.common.data.entity.Banner> getBanners() {
            return this.banners;
        }

        @Override
        public int hashCode() {
            return (super.hashCode() * 31) + this.banners.hashCode();
        }

        public String toString() {
            return "Banner(banners=" + this.banners + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/home/HomeItem$DayWord;", "Lcom/xuehai/launcher/home/HomeItem;", "dayWords", "Lcom/xuehai/launcher/common/data/entity/DayWords;", "(Lcom/xuehai/launcher/common/data/entity/DayWords;)V", "getDayWords", "()Lcom/xuehai/launcher/common/data/entity/DayWords;", "equals", "", "other", "", "hashCode", "", "toString", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DayWord extends HomeItem {
        private final DayWords dayWords;

        public DayWord(DayWords dayWords) {
            super(3, 4, null);
            Intrinsics.checkNotNullParameter(dayWords, "dayWords");
            this.dayWords = dayWords;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null) || !super.equals(other)) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.home.HomeItem.DayWord");
            }
            DayWord dayWord = (DayWord) other;
            return this.dayWords.sameContent(dayWord.dayWords) || Intrinsics.areEqual(this.dayWords, dayWord.dayWords);
        }

        public final DayWords getDayWords() {
            return this.dayWords;
        }

        @Override
        public int hashCode() {
            return (super.hashCode() * 31) + this.dayWords.hashCode();
        }

        public String toString() {
            return "DayWord(dayWords=" + this.dayWords + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/home/HomeItem$EmptyView;", "Lcom/xuehai/launcher/home/HomeItem;", "spanSize", "", "(I)V", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class EmptyView extends HomeItem {
        public EmptyView(int i) {
            super(4, i, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/home/HomeItem$Type;", "", "()V", "APP_X11", "", "APP_X12", "BANNER", "DAY_WORD", "EMPTY", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Type {
        public static final int APP_X11 = 1;
        public static final int APP_X12 = 2;
        public static final int BANNER = 5;
        public static final int DAY_WORD = 3;
        public static final int EMPTY = 4;
        public static final Type INSTANCE = new Type();

        private Type() {
        }
    }

    private HomeItem(int i, int i2) {
        this.itemType = i;
        this.spanSize = i2;
    }

    public HomeItem(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.home.HomeItem");
        }
        HomeItem homeItem = (HomeItem) other;
        return this.itemType == homeItem.itemType && this.spanSize == homeItem.spanSize;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final int getSpanSize() {
        return this.spanSize;
    }

    public int hashCode() {
        return (this.itemType * 31) + this.spanSize;
    }
}
