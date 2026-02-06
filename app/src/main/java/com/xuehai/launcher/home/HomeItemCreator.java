package com.xuehai.launcher.home;

import android.view.View;
import com.xuehai.launcher.application.util.AppProgressHandler;
import com.xuehai.launcher.common.constants.AppLayoutType;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.home.HomeItem;
import com.xuehai.launcher.platform.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JS\u0010\u0003\u001a\u00020\u00042K\u0010\u0005\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0006J\u0086\u0001\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132K\u0010\u0005\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u00062!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u000e0\u0015J\u008e\u0001\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172K\u0010\u0005\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u00062!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u000e0\u0015J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJS\u0010\u001c\u001a\u00020\u00042K\u0010\u0005\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0006JS\u0010\u001d\u001a\u00020\u00042K\u0010\u0005\u001aG\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0006¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/home/HomeItemCreator;", "", "()V", "appControlAppCard", "Lcom/xuehai/launcher/home/HomeItem$AppCard;", "onClick", "Lkotlin/Function3;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "appInfo", "Lcom/xuehai/launcher/application/util/AppProgressHandler$UpdateDetail;", "updateDetail", "", "createAppCard", "app", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "appLayoutType", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "onLongClick", "Lkotlin/Function1;", "isSchoolMode", "", "emptyView", "Lcom/xuehai/launcher/home/HomeItem$EmptyView;", "spanSize", "", "logoutAppCard", "settingsAppCard", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeItemCreator {
    public static final HomeItemCreator INSTANCE = new HomeItemCreator();

    private HomeItemCreator() {
    }

    public final HomeItem.AppCard appControlAppCard(Function3<? super View, ? super HomeItem.AppCard, ? super AppProgressHandler.UpdateDetail, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        AppInfo appInfo = new AppInfo();
        appInfo.setId(-100998L);
        appInfo.setAppName("学生应用管控");
        return new HomeItem.AppCard(appInfo, 0, false, ApplicationManager.makeLogoBitmap(R.mipmap.logo_guankong), null, onClick, null, 82, null);
    }

    public final HomeItem.AppCard createAppCard(AppInfo app, AppLayoutType appLayoutType, Function3<? super View, ? super HomeItem.AppCard, ? super AppProgressHandler.UpdateDetail, Unit> onClick, Function1<? super HomeItem.AppCard, Unit> onLongClick) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(appLayoutType, "appLayoutType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLongClick, "onLongClick");
        int showDisplaySize = (Intrinsics.areEqual(appLayoutType, AppLayoutType.Default.INSTANCE) || Intrinsics.areEqual(appLayoutType, AppLayoutType.NegativeScreen.INSTANCE)) ? app.getShowDisplaySize() : (!Intrinsics.areEqual(appLayoutType, AppLayoutType.General.INSTANCE) && Intrinsics.areEqual(appLayoutType, AppLayoutType.Personal.INSTANCE)) ? app.getLayoutAppDisplaySize() : app.getLayoutAppDisplaySize();
        return new HomeItem.AppCard(app, showDisplaySize, false, ApplicationManager.getAppIcon(app.getPackageName()), app.getShowBeautifyIcon(), onClick, onLongClick, 4, null);
    }

    public final HomeItem.AppCard createAppCard(AppInfo app, AppLayoutType appLayoutType, boolean isSchoolMode, Function3<? super View, ? super HomeItem.AppCard, ? super AppProgressHandler.UpdateDetail, Unit> onClick, Function1<? super HomeItem.AppCard, Unit> onLongClick) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(appLayoutType, "appLayoutType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLongClick, "onLongClick");
        int showDisplaySize = (Intrinsics.areEqual(appLayoutType, AppLayoutType.Default.INSTANCE) || Intrinsics.areEqual(appLayoutType, AppLayoutType.NegativeScreen.INSTANCE)) ? app.getShowDisplaySize() : (!Intrinsics.areEqual(appLayoutType, AppLayoutType.General.INSTANCE) && Intrinsics.areEqual(appLayoutType, AppLayoutType.Personal.INSTANCE)) ? app.getLayoutAppDisplaySize() : app.getLayoutAppDisplaySize();
        return new HomeItem.AppCard(app, showDisplaySize, false, ApplicationManager.getAppIcon(app.getPackageName()), isSchoolMode ? app.getCampusIcon() : app.getShowBeautifyIcon(), onClick, onLongClick, 4, null);
    }

    public final HomeItem.EmptyView emptyView(int spanSize) {
        return new HomeItem.EmptyView(spanSize);
    }

    public final HomeItem.AppCard logoutAppCard(Function3<? super View, ? super HomeItem.AppCard, ? super AppProgressHandler.UpdateDetail, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        AppInfo appInfo = new AppInfo();
        appInfo.setId(-100999L);
        appInfo.setAppName("注销");
        return new HomeItem.AppCard(appInfo, 0, false, ApplicationManager.makeLogoBitmap(R.drawable.logo_zhuxiao), null, onClick, null, 82, null);
    }

    public final HomeItem.AppCard settingsAppCard(Function3<? super View, ? super HomeItem.AppCard, ? super AppProgressHandler.UpdateDetail, Unit> onClick) {
        AppInfo appInfo;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        AppInfo useAppInfo = ModelFactory.getAppModel().getUseAppInfo("com.xuehai.settings");
        if (useAppInfo == null) {
            AppInfo appInfo2 = new AppInfo();
            appInfo2.setId(-100996L);
            appInfo2.setAppName("设置");
            appInfo = appInfo2;
        } else {
            appInfo = useAppInfo;
        }
        return new HomeItem.AppCard(appInfo, 0, useAppInfo != null, ApplicationManager.makeLogoBitmap(R.mipmap.logo_settings), null, onClick, null, 82, null);
    }
}
