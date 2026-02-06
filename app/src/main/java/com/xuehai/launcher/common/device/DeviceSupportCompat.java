package com.xuehai.launcher.common.device;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.IDeviceSupportCompat;
import com.xuehai.mdm.config.DeviceConfiguration;
import com.xuehai.mdm.config.DeviceSupport;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/common/device/DeviceSupportCompat;", "Lcom/xuehai/launcher/common/base/IDeviceSupportCompat;", "()V", "deviceSupport", "Lcom/xuehai/mdm/config/DeviceSupport;", "getDeviceSupport", "()Lcom/xuehai/mdm/config/DeviceSupport;", "deviceSupport$delegate", "Lkotlin/Lazy;", "getDeviceConfiguration", "Lcom/xuehai/mdm/config/DeviceConfiguration;", "isDeviceSupport", "", "isHuaWeiHEMSupportDevice", "isHuaWeiSupportDevice", "isLenovoSupportDevice", "isSDKSupport", "isSamSungSupportDevice", "isSamSungV3SupportDevice", "isSettingCustom", "isSupportDomainsFirewall", "isUseXhNotificationDevice", "isUseXhSettingsDevice", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeviceSupportCompat implements IDeviceSupportCompat {
    public static final DeviceSupportCompat INSTANCE = new DeviceSupportCompat();

    private static final Lazy deviceSupport = LazyKt.lazy(new Function0<DeviceSupport>() {
        @Override
        public final DeviceSupport invoke() {
            return new DeviceSupport(BaseApplication.INSTANCE.getInstance());
        }
    });

    private DeviceSupportCompat() {
    }

    private final DeviceSupport getDeviceSupport() {
        return (DeviceSupport) deviceSupport.getValue();
    }

    public final DeviceConfiguration getDeviceConfiguration() {
        return getDeviceSupport().getDeviceConfiguration();
    }

    @Override
    public boolean isDeviceSupport() {
        return isSamSungSupportDevice() || isSamSungV3SupportDevice() || isLenovoSupportDevice() || isHuaWeiSupportDevice() || isHuaWeiHEMSupportDevice();
    }

    @Override
    public boolean isHuaWeiHEMSupportDevice() {
        return getDeviceSupport().isHuaWeiHEMSupport();
    }

    @Override
    public boolean isHuaWeiSupportDevice() {
        return getDeviceSupport().isHuaWeiSupport();
    }

    @Override
    public boolean isLenovoSupportDevice() {
        return getDeviceSupport().isLenovoSupport();
    }

    @Override
    public boolean isSDKSupport() {
        return getDeviceSupport().isSDKSupport();
    }

    @Override
    public boolean isSamSungSupportDevice() {
        return getDeviceSupport().isSamsungSupport();
    }

    @Override
    public boolean isSamSungV3SupportDevice() {
        return getDeviceSupport().isSamsungV3Support();
    }

    @Override
    public boolean isSettingCustom() {
        return getDeviceSupport().isCustomSettingDevice();
    }

    @Override
    public boolean isSupportDomainsFirewall() {
        return isSamSungSupportDevice() || isSamSungV3SupportDevice() || isLenovoSupportDevice() || isHuaWeiHEMSupportDevice();
    }

    @Override
    public boolean isUseXhNotificationDevice() {
        return getDeviceSupport().isUseXhNotificationDevice();
    }

    @Override
    public boolean isUseXhSettingsDevice() {
        return getDeviceSupport().isUseXhSettingsDevice();
    }
}
