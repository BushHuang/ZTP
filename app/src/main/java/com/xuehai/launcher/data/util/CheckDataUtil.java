package com.xuehai.launcher.data.util;

import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.platform.file.FileManager;
import com.zaze.utils.FileUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007J\b\u0010\n\u001a\u00020\u0004H\u0007J\b\u0010\u000b\u001a\u00020\u0004H\u0007¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/data/util/CheckDataUtil;", "", "()V", "checkAppStatus", "", "checkSdcardIsFull", "", "minSpaceBlock", "Lkotlin/Function0;", "", "checkSettingStatus", "clearDeprecatedData", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CheckDataUtil {
    public static final CheckDataUtil INSTANCE = new CheckDataUtil();

    private CheckDataUtil() {
    }

    @JvmStatic
    public static final void checkAppStatus() {
        ArrayList arrayList = new ArrayList();
        List<AppShortcut> ordinaryAppPkg = ApplicationManager.getOrdinaryAppPkg();
        Intrinsics.checkNotNullExpressionValue(ordinaryAppPkg, "getOrdinaryAppPkg()");
        for (AppShortcut appShortcut : ordinaryAppPkg) {
            AppInstalledStatus appInstalledStatus = ModelFactory.getAppModel().getAppInstalledStatus(appShortcut.getPackageName());
            if (appShortcut.getVersionCode() != appInstalledStatus.getVersionCode()) {
                appInstalledStatus.setOldVersionCode(appInstalledStatus.getVersionCode());
                appInstalledStatus.setVersionCode(appShortcut.getVersionCode());
                if (appInstalledStatus.getType() == 0 || appInstalledStatus.getType() == 3) {
                    appInstalledStatus.setType(1);
                }
                arrayList.add(appInstalledStatus);
            }
        }
        if (!arrayList.isEmpty()) {
            ModelFactory.getAppModel().updateAppInstalledStatus(arrayList, 1);
        }
    }

    @JvmStatic
    public static final boolean checkSdcardIsFull() {
        return FileManager.checkSdcardIsFull(XhApplication.getInstance());
    }

    @JvmStatic
    public static final boolean checkSdcardIsFull(Function0<Long> minSpaceBlock) {
        Intrinsics.checkNotNullParameter(minSpaceBlock, "minSpaceBlock");
        return FileManager.checkSdcardIsFull(minSpaceBlock.invoke().longValue());
    }

    @JvmStatic
    public static final void checkSettingStatus() {
    }

    @JvmStatic
    public static final void clearDeprecatedData() {
        FileUtil.deleteFile(FilePath.CONFIG_DIR + "/provider.ini");
        FileUtil.deleteFileByCmd(FilePath.CONFIG_DIR + "/launcher*.ini");
    }
}
