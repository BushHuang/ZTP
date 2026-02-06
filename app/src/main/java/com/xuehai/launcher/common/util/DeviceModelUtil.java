package com.xuehai.launcher.common.util;

import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.IDeviceSupportCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000fJ\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007J\b\u0010\u0011\u001a\u00020\nH\u0007J\b\u0010\u0012\u001a\u00020\nH\u0007J\b\u0010\u0013\u001a\u00020\nH\u0007J\b\u0010\u0014\u001a\u00020\nH\u0007J\b\u0010\u0015\u001a\u00020\nH\u0007J\b\u0010\u0016\u001a\u00020\nH\u0007J\b\u0010\u0017\u001a\u00020\nH\u0007J\b\u0010\u0018\u001a\u00020\nH\u0007J\b\u0010\u0019\u001a\u00020\nH\u0007J\b\u0010\u001a\u001a\u00020\nH\u0007J\b\u0010\u001b\u001a\u00020\nH\u0007J\b\u0010\u001c\u001a\u00020\nH\u0007R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/common/util/DeviceModelUtil;", "", "()V", "deviceSupportCompat", "Lcom/xuehai/launcher/common/base/IDeviceSupportCompat;", "getDeviceSupportCompat", "()Lcom/xuehai/launcher/common/base/IDeviceSupportCompat;", "deviceSupportCompat$delegate", "Lkotlin/Lazy;", "compareDeviceModel", "", "deviceArr", "", "", "deviceMode", "([Ljava/lang/String;Ljava/lang/String;)Z", "device", "isHuaWeiHEMSupport", "isHuaweiBBG7W00", "isHuaweiBTKZW00", "isHuaweiBZF5W00", "isLenovoDevice", "isLenovoTB223FC", "isLenovoTB8604F", "isLenovoTBX6C6F", "isSMP200", "isSMP615C", "isSMP620", "isSamsungDevice", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeviceModelUtil {
    public static final DeviceModelUtil INSTANCE = new DeviceModelUtil();

    private static final Lazy deviceSupportCompat = LazyKt.lazy(new Function0<IDeviceSupportCompat>() {
        @Override
        public final IDeviceSupportCompat invoke() {
            return BaseApplication.INSTANCE.getInstance().getDeviceSupportCompat();
        }
    });

    private DeviceModelUtil() {
    }

    @JvmStatic
    public static final boolean compareDeviceModel(String device, String deviceMode) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(deviceMode, "deviceMode");
        return Intrinsics.areEqual(deviceMode, device);
    }

    @JvmStatic
    public static final boolean compareDeviceModel(String[] deviceArr, String deviceMode) {
        Intrinsics.checkNotNullParameter(deviceArr, "deviceArr");
        Intrinsics.checkNotNullParameter(deviceMode, "deviceMode");
        return ArraysKt.contains(deviceArr, deviceMode);
    }

    public static boolean compareDeviceModel$default(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
        }
        return compareDeviceModel(str, str2);
    }

    public static boolean compareDeviceModel$default(String[] strArr, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str, "MODEL");
        }
        return compareDeviceModel(strArr, str);
    }

    private final IDeviceSupportCompat getDeviceSupportCompat() {
        return (IDeviceSupportCompat) deviceSupportCompat.getValue();
    }

    @JvmStatic
    public static final boolean isHuaWeiHEMSupport() {
        return INSTANCE.getDeviceSupportCompat().isHuaWeiHEMSupportDevice();
    }

    @JvmStatic
    public static final boolean isHuaweiBBG7W00() {
        return compareDeviceModel$default("BBG7-W00", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isHuaweiBTKZW00() {
        return compareDeviceModel$default("BTKZ-W00", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isHuaweiBZF5W00() {
        return compareDeviceModel$default("BZF5-W00", (String) null, 2, (Object) null) || compareDeviceModel$default("AY6-W00", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isLenovoDevice() {
        return INSTANCE.getDeviceSupportCompat().isLenovoSupportDevice();
    }

    @JvmStatic
    public static final boolean isLenovoTB223FC() {
        return compareDeviceModel$default("Lenovo TB223FC", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isLenovoTB8604F() {
        return compareDeviceModel$default("Lenovo TB-8604F", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isLenovoTBX6C6F() {
        return compareDeviceModel$default("Lenovo TB-X6C6F", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isSMP200() {
        return compareDeviceModel$default("SM-P200", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isSMP615C() {
        return compareDeviceModel$default("SM-P615C", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isSMP620() {
        return compareDeviceModel$default("SM-P620", (String) null, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isSamsungDevice() {
        return INSTANCE.getDeviceSupportCompat().isSamSungV3SupportDevice();
    }
}
