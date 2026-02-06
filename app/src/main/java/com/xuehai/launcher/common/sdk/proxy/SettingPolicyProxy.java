package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.common.data.entity.RingerMode;
import com.xuehai.launcher.component.MdmLog;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017J)\u0010\u0018\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u0002H\u0019¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\bJ\u001e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0001J\u000e\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\bJ\u000e\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bJ\u0006\u0010#\u001a\u00020\bJ\u0006\u0010$\u001a\u00020\bJ\u000e\u0010%\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bJ*\u0010&\u001a\u00020\u000e2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0(j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b`)J\u001e\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u0018\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u00060"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/SettingPolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "adjustStreamVolume", "", "streamType", "", "direction", "flags", "allowSoftUpdate", "", "enable", "controlAirplaneMode", "isOn", "controlRingerMode", "mode", "Lcom/xuehai/launcher/common/data/entity/RingerMode;", "controlSettingsTopLevelMenu", "keyList", "", "getSettingsSystemValue", "T", "key", "defaultObject", "(ILjava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "openSoftUpdateView", "putSettingsSystemValue", "value", "setDevelopHiddenState", "state", "setDropMenuHiddenState", "setSettingDisabled", "setSettingEnabled", "setSettingsHiddenState", "setStatusBarButtonState", "buttonList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "setStreamVolume", "volume", "startSoftUpdate", "hour", "minute", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SettingPolicyProxy {
    public static final String TAG = "SettingPolicyProxy";
    private final LocalMdmInterface policy;

    public SettingPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    private final void startSoftUpdate(int hour, int minute) {
        try {
            this.policy.startSoftUpdate(hour, minute);
            MdmLog.log$default("SettingPolicyProxy", "定时启动三星自带系统更新程序: hour=" + hour + ",minute=" + minute, null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "定时启动三星自带系统更新程序 发生异常！", th);
        }
    }

    public final boolean adjustStreamVolume(int streamType, int direction, int flags) {
        String str = "强制增大/降低多媒体音量：streamType = " + streamType + "，direction = " + direction;
        try {
            boolean zAdjustStreamVolume = this.policy.adjustStreamVolume(streamType, direction, flags);
            MdmLog.log("SettingPolicyProxy", str, Boolean.valueOf(zAdjustStreamVolume));
            return zAdjustStreamVolume;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", str + " 发生异常！", th);
            return false;
        }
    }

    public final void allowSoftUpdate(boolean enable) {
        if (enable) {
            startSoftUpdate(24, 0);
        } else {
            startSoftUpdate(Integer.MAX_VALUE, 0);
        }
    }

    public final void controlAirplaneMode(boolean isOn) {
        try {
            this.policy.controlAirplaneMode(isOn);
            MdmLog.i("SettingPolicyProxy", "设置飞行模式: " + isOn);
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "设置飞行模式: " + isOn + " 发生异常!", th);
        }
    }

    public final void controlRingerMode(RingerMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        String str = Intrinsics.areEqual(mode, RingerMode.Mute.INSTANCE) ? "静音" : "常规";
        try {
            this.policy.controlRingerMode(mode.getCode());
            MdmLog.i("SettingPolicyProxy", "设置声音模式: " + str);
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "设置声音模式: " + str + " 发生异常!", th);
        }
    }

    public final boolean controlSettingsTopLevelMenu(String keyList) {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        try {
            this.policy.controlSettingsTopLevelMenu(keyList);
            MdmLog.log$default("SettingPolicyProxy", "设置一级目录显示: " + keyList, null, 4, null);
            return true;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "设置一级目录显示 发生异常！", th);
            return false;
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final <T> T getSettingsSystemValue(int mode, String key, T defaultObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = "获取系统属性：key = " + key + "，默认值 = " + defaultObject;
        try {
            Long stringSettingsSystemValue = defaultObject instanceof String ? this.policy.getStringSettingsSystemValue(mode, key) : defaultObject instanceof Integer ? Integer.valueOf(this.policy.getIntSettingsSystemValue(mode, key)) : defaultObject instanceof Float ? Float.valueOf(this.policy.gettFloatSettingsSystemValue(mode, key)) : defaultObject instanceof Long ? Long.valueOf(this.policy.getLongSettingsSystemValue(mode, key)) : defaultObject;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(' ');
            sb.append(stringSettingsSystemValue != null ? stringSettingsSystemValue.toString() : null);
            MdmLog.i("SettingPolicyProxy", sb.toString());
            return (T) stringSettingsSystemValue;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", str + " 发生异常！", th);
            return defaultObject;
        }
    }

    public final boolean openSoftUpdateView() {
        try {
            this.policy.openSoftUpdateView();
            MdmLog.log$default("SettingPolicyProxy", "打开软件更新界面", null, 4, null);
            return true;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "打开软件更新界面 发生异常！", th);
            return false;
        }
    }

    public final boolean putSettingsSystemValue(int mode, String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = "设置系统属性：key = " + key + "，value = " + value;
        try {
            boolean zPutStringSettingsSystemValue = value instanceof String ? this.policy.putStringSettingsSystemValue(mode, key, (String) value) : value instanceof Integer ? this.policy.putIntSettingsSystemValue(mode, key, ((Number) value).intValue()) : value instanceof Float ? this.policy.putFloatSettingsSystemValue(mode, key, ((Number) value).floatValue()) : value instanceof Long ? this.policy.putLongSettingsSystemValue(mode, key, ((Number) value).longValue()) : this.policy.putStringSettingsSystemValue(mode, key, value.toString());
            MdmLog.log("SettingPolicyProxy", str, Boolean.valueOf(zPutStringSettingsSystemValue));
            return zPutStringSettingsSystemValue;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", str + " 发生异常！", th);
            return false;
        }
    }

    public final boolean setDevelopHiddenState(boolean state) {
        String str = state ? "隐藏开发者模式" : "打开开发者模式";
        try {
            boolean developHiddenState = this.policy.setDevelopHiddenState(state);
            MdmLog.log("SettingPolicyProxy", str, Boolean.valueOf(developHiddenState));
            return developHiddenState;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final boolean setDropMenuHiddenState(boolean state) {
        try {
            boolean dropMenuHiddenState = this.policy.setDropMenuHiddenState(state);
            MdmLog.log("SettingPolicyProxy", "设置下拉菜单隐藏状态: " + state, Boolean.valueOf(dropMenuHiddenState));
            return dropMenuHiddenState;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "设置下拉菜单隐藏状态 发生异常！", th);
            return false;
        }
    }

    public final boolean setSettingDisabled() {
        try {
            boolean settingEnabled = this.policy.setSettingEnabled(false);
            MdmLog.log("SettingPolicyProxy", "setSettingDisabled", Boolean.valueOf(settingEnabled));
            return settingEnabled;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "setSettingDisabled 发生异常!", th);
            return false;
        }
    }

    public final boolean setSettingEnabled() {
        try {
            boolean settingEnabled = this.policy.setSettingEnabled(true);
            MdmLog.log("SettingPolicyProxy", "setSettingEnabled", Boolean.valueOf(settingEnabled));
            return settingEnabled;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "setSettingEnabled 发生异常!", th);
            return false;
        }
    }

    public final boolean setSettingsHiddenState(boolean state) {
        String str = state ? "隐藏设置部分选项" : "显示设置部分选项";
        try {
            boolean settingsHiddenState = this.policy.setSettingsHiddenState(state);
            MdmLog.log("SettingPolicyProxy", str, Boolean.valueOf(settingsHiddenState));
            return settingsHiddenState;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }

    public final void setStatusBarButtonState(HashMap<String, Boolean> buttonList) {
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        try {
            this.policy.setStatusBarButtonState(buttonList);
            MdmLog.log$default("SettingPolicyProxy", "隐藏/显示 下拉菜单的按键", null, 4, null);
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", "隐藏/显示 下拉菜单的按键 发生异常！", th);
        }
    }

    public final boolean setStreamVolume(int volume, int streamType, int flags) {
        String str = "设置声音音量：volume = " + volume + "，value = " + streamType;
        try {
            boolean streamVolume = this.policy.setStreamVolume(volume, streamType, flags);
            MdmLog.log("SettingPolicyProxy", str, Boolean.valueOf(streamVolume));
            return streamVolume;
        } catch (Throwable th) {
            MdmLog.e("SettingPolicyProxy", str + " 发生异常！", th);
            return false;
        }
    }
}
