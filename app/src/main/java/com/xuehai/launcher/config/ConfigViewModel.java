package com.xuehai.launcher.config;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.zaze.utils.FileUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000eJ\u0016\u0010\u0014\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0017H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010\u0007\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR'\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\tj\b\u0012\u0004\u0012\u00020\u000e`\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/config/ConfigViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "currentEnvironment", "", "environmentData", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getEnvironmentData", "()Landroidx/lifecycle/MutableLiveData;", "propertyData", "Lcom/xuehai/launcher/config/ConfigProperty;", "getPropertyData", "initConfig", "", "saveEnvironment", "envId", "saveProperty", "property", "list", "", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConfigViewModel extends AbsAndroidViewModel {
    private int currentEnvironment;
    private final MutableLiveData<ArrayList<Integer>> environmentData;
    private final MutableLiveData<ArrayList<ConfigProperty>> propertyData;

    public ConfigViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.environmentData = new MutableLiveData<>();
        this.propertyData = new MutableLiveData<>();
    }

    private final void saveProperty(List<? extends ConfigProperty> list) {
        long permission = Permission.getPermission();
        for (ConfigProperty configProperty : list) {
            long propertyId = configProperty.getPropertyId();
            permission = configProperty.isEnable() ? Permission.addPermission(permission, propertyId) : Permission.removePermission(permission, propertyId);
        }
        Permission.setPermission(permission);
    }

    public final MutableLiveData<ArrayList<Integer>> getEnvironmentData() {
        return this.environmentData;
    }

    public final MutableLiveData<ArrayList<ConfigProperty>> getPropertyData() {
        return this.propertyData;
    }

    public final void initConfig() {
        this.currentEnvironment = Configuration.getEnvironmentMode();
        ArrayList arrayList = new ArrayList();
        arrayList.add(3);
        arrayList.add(2);
        arrayList.add(4);
        arrayList.add(1);
        LiveDataExtKt.set(this.environmentData, arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ConfigProperty(64L, "允许自动更新智通云"));
        arrayList2.add(new ConfigProperty(32L, "允许自动更新应用"));
        arrayList2.add(new ConfigProperty(8192L, "开启快速调试"));
        arrayList2.add(new ConfigProperty(512L, "启用上传日志"));
        arrayList2.add(new ConfigProperty(16384L, "启用通知栏消息"));
        if (ModelFactory.getSystemModel().getSysAuthority().isPushMessageEnable()) {
            arrayList2.add(new ConfigProperty(16L, "启用消息推送"));
        }
        arrayList2.add(new ConfigProperty(1024L, "允许使用http代理"));
        arrayList2.add(new ConfigProperty(128L, "禁用不保留应用"));
        arrayList2.add(new ConfigProperty(4096L, "允许应用管控(课时、夜禁等)"));
        arrayList2.add(new ConfigProperty(65536L, "关闭设备管控(系统级)"));
        arrayList2.add(new ConfigProperty(8L, "启用防火墙"));
        arrayList2.add(new ConfigProperty(32768L, "禁用复制粘贴"));
        arrayList2.add(new ConfigProperty(1L, "允许扫码"));
        arrayList2.add(new ConfigProperty(131072L, "APP签名校验"));
        LiveDataExtKt.set(this.propertyData, arrayList2);
    }

    public final void saveEnvironment(int envId) {
        if (this.currentEnvironment != envId) {
            this.currentEnvironment = envId;
            String str = FilePath.CONFIG_DIR;
            Intrinsics.checkNotNullExpressionValue(str, "CONFIG_DIR");
            FileUtil.deleteFileByCmd(str);
            Configuration.setEnvironmentMode(envId);
            Configuration.loadEnvironment();
            CacheManager.clearCache();
        }
    }

    public final void saveProperty(ConfigProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        ArrayList arrayList = new ArrayList();
        arrayList.add(property);
        saveProperty(arrayList);
    }
}
