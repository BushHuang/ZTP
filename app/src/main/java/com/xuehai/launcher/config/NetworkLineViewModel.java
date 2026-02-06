package com.xuehai.launcher.config;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.entity.NetworkLineConfig;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/config/NetworkLineViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "currentNetworkSchema", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/config/NetworkLineScheme;", "getCurrentNetworkSchema", "()Landroidx/lifecycle/MutableLiveData;", "isRemoteUrlEnable", "", "networkSchemaListData", "", "getNetworkSchemaListData", "clear", "", "load", "save", "selectScheme", "networkLineScheme", "setRemoteEnable", "enable", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkLineViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<NetworkLineScheme> currentNetworkSchema;
    private final MutableLiveData<Boolean> isRemoteUrlEnable;
    private final MutableLiveData<List<NetworkLineScheme>> networkSchemaListData;

    public NetworkLineViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.currentNetworkSchema = new MutableLiveData<>();
        this.networkSchemaListData = new MutableLiveData<>();
        this.isRemoteUrlEnable = new MutableLiveData<>();
    }

    public final void clear() {
        NetworkLineConfig.INSTANCE.updateCustomLauncherUrl("");
        NetworkLineConfig.INSTANCE.updateCustomMicroUrl("");
        NetworkLineConfig.INSTANCE.setRemoteUrlEnable(true);
    }

    public final MutableLiveData<NetworkLineScheme> getCurrentNetworkSchema() {
        return this.currentNetworkSchema;
    }

    public final MutableLiveData<List<NetworkLineScheme>> getNetworkSchemaListData() {
        return this.networkSchemaListData;
    }

    public final MutableLiveData<Boolean> isRemoteUrlEnable() {
        return this.isRemoteUrlEnable;
    }

    public final void load() {
        NetworkLineScheme networkLineScheme = new NetworkLineScheme("当前方案配置");
        networkLineScheme.setLauncherLine(new NetworkLine("平台:", Configuration.getHttpUrlArray()[0]));
        networkLineScheme.setMicroLine(new NetworkLine("微服务:", Configuration.getMicroUrl()));
        selectScheme(networkLineScheme);
        ArrayList arrayList = new ArrayList();
        int environmentMode = Configuration.getEnvironmentMode();
        if (environmentMode == 2) {
            NetworkLineScheme networkLineScheme2 = new NetworkLineScheme("测试环境-内网办公");
            networkLineScheme2.setLauncherLine(new NetworkLine("平台:", "http://ztp.xht.com"));
            networkLineScheme2.setMicroLine(new NetworkLine("微服务:", "http://ms.xht.com"));
            arrayList.add(networkLineScheme2);
            NetworkLineScheme networkLineScheme3 = new NetworkLineScheme("测试环境-外网办公");
            networkLineScheme3.setLauncherLine(new NetworkLine("平台:", "http://101.68.64.83:9001/ztp"));
            networkLineScheme3.setMicroLine(new NetworkLine("微服务:", "http://101.68.64.83:9001/ms"));
            arrayList.add(networkLineScheme3);
        } else if (environmentMode == 3) {
            NetworkLineScheme networkLineScheme4 = new NetworkLineScheme("开发环境-内网办公");
            networkLineScheme4.setLauncherLine(new NetworkLine("平台:", "http://zty.xh.com"));
            networkLineScheme4.setMicroLine(new NetworkLine("微服务:", "http://192.168.5.61:7101"));
            arrayList.add(networkLineScheme4);
            NetworkLineScheme networkLineScheme5 = new NetworkLineScheme("开发环境-外网办公");
            networkLineScheme5.setLauncherLine(new NetworkLine("平台:", "http://101.68.64.83:6008/zty"));
            networkLineScheme5.setMicroLine(new NetworkLine("微服务:", "http://101.68.64.83:6008/ms"));
            arrayList.add(networkLineScheme5);
        }
        LiveDataExtKt.set(this.networkSchemaListData, arrayList);
        LiveDataExtKt.set(this.isRemoteUrlEnable, Boolean.valueOf(NetworkLineConfig.INSTANCE.isRemoteUrlEnable()));
    }

    public final void save() {
        NetworkLineScheme networkLineScheme = (NetworkLineScheme) LiveDataExtKt.get(this.currentNetworkSchema);
        if (networkLineScheme != null) {
            NetworkLine launcherLine = networkLineScheme.getLauncherLine();
            if (launcherLine != null) {
                Configuration.setHttpUrlArray(new String[]{launcherLine.getAddress()});
                NetworkLineConfig networkLineConfig = NetworkLineConfig.INSTANCE;
                String address = launcherLine.getAddress();
                if (address == null) {
                    address = "";
                }
                networkLineConfig.updateCustomLauncherUrl(address);
            }
            NetworkLine microLine = networkLineScheme.getMicroLine();
            if (microLine != null) {
                String address2 = microLine.getAddress();
                if (address2 == null) {
                    address2 = "";
                }
                Configuration.setMicroUrl(address2);
                NetworkLineConfig networkLineConfig2 = NetworkLineConfig.INSTANCE;
                String address3 = microLine.getAddress();
                networkLineConfig2.updateCustomMicroUrl(address3 != null ? address3 : "");
            }
        }
        NetworkLineConfig networkLineConfig3 = NetworkLineConfig.INSTANCE;
        Boolean bool = (Boolean) LiveDataExtKt.get(this.isRemoteUrlEnable);
        networkLineConfig3.setRemoteUrlEnable(bool != null ? bool.booleanValue() : true);
        LiveDataExtKt.set(getShowMessage(), "保存成功");
        CacheManager.clearCache();
    }

    public final void selectScheme(NetworkLineScheme networkLineScheme) {
        Intrinsics.checkNotNullParameter(networkLineScheme, "networkLineScheme");
        LiveDataExtKt.set(this.currentNetworkSchema, networkLineScheme);
    }

    public final void setRemoteEnable(boolean enable) {
        if (Intrinsics.areEqual(Boolean.valueOf(enable), LiveDataExtKt.get(this.isRemoteUrlEnable))) {
            return;
        }
        LiveDataExtKt.set(this.isRemoteUrlEnable, Boolean.valueOf(enable));
    }
}
