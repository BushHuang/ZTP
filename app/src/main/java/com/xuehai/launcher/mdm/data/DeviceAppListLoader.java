package com.xuehai.launcher.mdm.data;

import android.content.res.Resources;
import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.mdm.R;
import com.xuehai.mdm.config.DeviceConfiguration;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

public class DeviceAppListLoader {
    private final DeviceConfiguration configuration = DeviceSupportCompat.INSTANCE.getDeviceConfiguration();

    protected DeviceAppListLoader() {
    }

    static HashSet lambda$getAppBlackListByRx$1(HashSet hashSet) throws Exception {
        if (SessionData.getUserId() > 0) {
            Iterator<AppBlackRoster> it = ModelFactory.getAppModel().getBlackRosterList().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getPackageName());
            }
        }
        return hashSet;
    }

    static HashSet lambda$getAppBlackListByRx$3(HashSet hashSet) throws Exception {
        for (AppInfo appInfo : ModelFactory.getAppModel().getUserNeedInstallAppList()) {
            if (SpecialApp.mapSystemPackageName(appInfo.getPackageName()) == null) {
                hashSet.remove(appInfo.getPackageName());
            } else {
                hashSet.remove(SpecialApp.mapSystemPackageName(appInfo.getPackageName()));
            }
        }
        return hashSet;
    }

    public Observable<HashSet<String>> getAppBlackListByRx() {
        return Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return new HashSet();
            }
        }).filter(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return Permission.checkPermission(128L);
            }
        }).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return DeviceAppListLoader.lambda$getAppBlackListByRx$1((HashSet) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return this.f$0.lambda$getAppBlackListByRx$2$DeviceAppListLoader((HashSet) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return DeviceAppListLoader.lambda$getAppBlackListByRx$3((HashSet) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return this.f$0.lambda$getAppBlackListByRx$4$DeviceAppListLoader((HashSet) obj);
            }
        });
    }

    public HashSet<String> getFixAppWhiteList() {
        Resources resources = BaseApplication.INSTANCE.getInstance().getResources();
        HashSet<String> hashSet = new HashSet<>();
        hashSet.addAll(this.configuration.getAppWhiteList());
        hashSet.addAll(Arrays.asList(resources.getStringArray(R.array.xuehai_keep_app)));
        hashSet.addAll(Arrays.asList(resources.getStringArray(R.array.android_keep_app)));
        hashSet.add(BaseApplication.INSTANCE.getInstance().getPackageName());
        hashSet.addAll(ClientConfig.INSTANCE.getPlatformLevelApps());
        hashSet.remove("com.google.android.as");
        return hashSet;
    }

    public HashSet lambda$getAppBlackListByRx$2$DeviceAppListLoader(HashSet hashSet) throws Exception {
        hashSet.addAll(this.configuration.getAppBlackList());
        return hashSet;
    }

    public HashSet lambda$getAppBlackListByRx$4$DeviceAppListLoader(HashSet hashSet) throws Exception {
        Resources resources = BaseApplication.INSTANCE.getInstance().getResources();
        hashSet.addAll(Arrays.asList(resources.getStringArray(R.array.un_keep_app)));
        hashSet.addAll(Arrays.asList(resources.getStringArray(R.array.android_un_keep_app)));
        if (!DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            hashSet.add("com.samsung.android.MtpApplication");
        }
        hashSet.add("com.google.android.as");
        if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            hashSet.addAll(Arrays.asList(resources.getStringArray(R.array.huawei_hem_un_keep_app_zty)));
            DeviceModelUtil.isHuaweiBZF5W00();
        }
        hashSet.removeAll(removeSpecialAppBlackList(resources));
        hashSet.removeAll(getFixAppWhiteList());
        hashSet.remove("com.android.settings");
        return hashSet;
    }

    Set<String> removeSpecialAppBlackList(Resources resources) {
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 23) {
            hashSet.add("com.android.packageinstaller");
            hashSet.add("com.samsung.android.packageinstaller");
        }
        return hashSet;
    }
}
