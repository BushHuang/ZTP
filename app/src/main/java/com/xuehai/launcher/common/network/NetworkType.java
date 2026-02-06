package com.xuehai.launcher.common.network;

import android.net.NetworkInfo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00152\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B\u001f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000f\u001a\u00020\u0000J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0000J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0003\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/common/network/NetworkType;", "", "typeName", "", "isAvailable", "", "isConnected", "(Ljava/lang/String;ZZ)V", "authState", "getAuthState", "()Z", "setAuthState", "(Z)V", "getTypeName", "()Ljava/lang/String;", "copy", "isDisable", "isEnable", "isSameNetworkType", "networkType", "toString", "Companion", "Mobile", "Null", "Wifi", "Lcom/xuehai/launcher/common/network/NetworkType$Mobile;", "Lcom/xuehai/launcher/common/network/NetworkType$Wifi;", "Lcom/xuehai/launcher/common/network/NetworkType$Null;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class NetworkType {

    public static final Companion INSTANCE = new Companion(null);
    private boolean authState;
    private final boolean isAvailable;
    private final boolean isConnected;
    private final String typeName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/network/NetworkType$Companion;", "", "()V", "obtain", "Lcom/xuehai/launcher/common/network/NetworkType;", "networkInfo", "Landroid/net/NetworkInfo;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static NetworkType obtain$default(Companion companion, NetworkInfo networkInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                networkInfo = null;
            }
            return companion.obtain(networkInfo);
        }

        public final NetworkType obtain(NetworkInfo networkInfo) {
            boolean zIsAvailable = networkInfo != null ? networkInfo.isAvailable() : false;
            boolean zIsConnected = networkInfo != null ? networkInfo.isConnected() : false;
            if (networkInfo == null) {
                return Null.INSTANCE;
            }
            int type = networkInfo.getType();
            if (type != 0) {
                if (type != 1) {
                    if (type != 2 && type != 3 && type != 4 && type != 5) {
                        if (type != 9) {
                            return Null.INSTANCE;
                        }
                    }
                }
                return new Wifi(zIsAvailable, zIsConnected);
            }
            return new Mobile(zIsAvailable, zIsConnected);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/common/network/NetworkType$Mobile;", "Lcom/xuehai/launcher/common/network/NetworkType;", "isAvailable", "", "isConnected", "(ZZ)V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Mobile extends NetworkType {
        public Mobile(boolean z, boolean z2) {
            super(z ? "4g" : "", z, z2, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/network/NetworkType$Null;", "Lcom/xuehai/launcher/common/network/NetworkType;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Null extends NetworkType {
        public static final Null INSTANCE = new Null();

        private Null() {
            boolean z = false;
            super("", z, z, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/common/network/NetworkType$Wifi;", "Lcom/xuehai/launcher/common/network/NetworkType;", "isAvailable", "", "isConnected", "(ZZ)V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Wifi extends NetworkType {
        public Wifi(boolean z, boolean z2) {
            super(z ? "wifi" : "", z, z2, null);
        }
    }

    private NetworkType(String str, boolean z, boolean z2) {
        this.typeName = str;
        this.isAvailable = z;
        this.isConnected = z2;
    }

    public NetworkType(String str, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, z2);
    }

    public final NetworkType copy() {
        if (this instanceof Mobile) {
            return new Mobile(this.isAvailable, this.isConnected);
        }
        if (this instanceof Wifi) {
            return new Wifi(this.isAvailable, this.isConnected);
        }
        if (this instanceof Null) {
            return Null.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean getAuthState() {
        return this.authState;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final boolean isDisable() {
        return !getIsAvailable();
    }

    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final boolean isSameNetworkType(NetworkType networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        return Intrinsics.areEqual(this.typeName, networkType.typeName) && this.isAvailable == networkType.isAvailable && this.isConnected == networkType.isConnected;
    }

    public final void setAuthState(boolean z) {
        this.authState = z;
    }

    public String toString() {
        return "NetworkType(typeName='" + this.typeName + "', isAvailable=" + this.isAvailable + ", isConnected=" + this.isConnected + ", authState=" + this.authState + ')';
    }
}
