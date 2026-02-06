package com.xuehai.launcher.data.entity;

import android.os.Build;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/data/entity/DeviceStatus;", "", "()V", "Companion", "Item", "Report", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeviceStatus {
    public static final String CONTROL_EXTERNAL_SDCARD_ENABLED = "CONTROL_EXTERNAL_SDCARD_ENABLED";
    public static final String CONTROL_FIRMWARE_UPDATE = "CONTROL_FIRMWARE_UPDATE";
    public static final String CONTROL_KEYGUARD_SECURE = "CONTROL_KEYGUARD_SECURE";
    public static final String CONTROL_MULTI_USER_ALLOWED = "CONTROL_MULTI_USER_ALLOWED";
    public static final String CONTROL_MULTI_USER_EXIST = "CONTROL_MULTI_USER_EXIST";
    public static final String CONTROL_RESTORE_FACTORY = "CONTROL_RESTORE_FACTORY";
    public static final String CONTROL_SAFE_DIR = "CONTROL_SAFE_DIR";
    public static final String CONTROL_USB_DEBUG = "CONTROL_USB_DEBUG";
    public static final String CONTROL_USB_MTP = "CONTROL_USB_MTP";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0007HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/data/entity/DeviceStatus$Item;", "", "key", "", "status", "", "(Ljava/lang/String;Z)V", "", "(Ljava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Item {
        private final String key;
        private final int status;

        public Item(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "key");
            this.key = str;
            this.status = i;
        }

        public Item(String str, boolean z) {
            this(str, z ? 1 : 0);
            Intrinsics.checkNotNullParameter(str, "key");
        }

        public static Item copy$default(Item item, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = item.key;
            }
            if ((i2 & 2) != 0) {
                i = item.status;
            }
            return item.copy(str, i);
        }

        public final String getKey() {
            return this.key;
        }

        public final int getStatus() {
            return this.status;
        }

        public final Item copy(String key, int status) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new Item(key, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.key, item.key) && this.status == item.status;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.status;
        }

        public String toString() {
            return "Item(key=" + this.key + ", status=" + this.status + ')';
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u0019\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00040\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R!\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\n \r*\u0004\u0018\u00010\u00040\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/data/entity/DeviceStatus$Report;", "", "()V", "deviceId", "", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "mdmVersion", "getMdmVersion", "setMdmVersion", "model", "kotlin.jvm.PlatformType", "getModel", "monitorItems", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Item;", "Lkotlin/collections/ArrayList;", "getMonitorItems", "()Ljava/util/ArrayList;", "osDisplay", "getOsDisplay", "platformVersion", "getPlatformVersion", "setPlatformVersion", "userId", "", "getUserId", "()J", "setUserId", "(J)V", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Report {
        private String deviceId;
        private String mdmVersion;
        private String platformVersion;
        private long userId;
        private final String model = Build.MODEL;
        private final String osDisplay = Build.DISPLAY;
        private final ArrayList<Item> monitorItems = new ArrayList<>();

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final String getMdmVersion() {
            return this.mdmVersion;
        }

        public final String getModel() {
            return this.model;
        }

        public final ArrayList<Item> getMonitorItems() {
            return this.monitorItems;
        }

        public final String getOsDisplay() {
            return this.osDisplay;
        }

        public final String getPlatformVersion() {
            return this.platformVersion;
        }

        public final long getUserId() {
            return this.userId;
        }

        public final void setDeviceId(String str) {
            this.deviceId = str;
        }

        public final void setMdmVersion(String str) {
            this.mdmVersion = str;
        }

        public final void setPlatformVersion(String str) {
            this.platformVersion = str;
        }

        public final void setUserId(long j) {
            this.userId = j;
        }
    }
}
