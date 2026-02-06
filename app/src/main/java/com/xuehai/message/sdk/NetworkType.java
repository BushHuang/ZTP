package com.xuehai.message.sdk;

import android.net.NetworkInfo;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\u0006J\b\u0010\u0016\u001a\u00020\u0011H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/xuehai/message/sdk/NetworkType;", "", "networkInfo", "Landroid/net/NetworkInfo;", "(Landroid/net/NetworkInfo;)V", "isAvailable", "", "()Z", "setAvailable", "(Z)V", "isConnected", "setConnected", "type", "", "getType", "()I", "getTypeName", "", "isEnable", "isMobileAvailable", "isNull", "isWlanAvailable", "toString", "Companion", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class NetworkType {
    public static final int MOBILE = 20;
    public static final int NULL = 0;
    public static final int WIFI = 10;
    private boolean isAvailable;
    private boolean isConnected;
    private final int type;

    public NetworkType(NetworkInfo networkInfo) {
        int i;
        if (networkInfo != null) {
            int type = networkInfo.getType();
            if (type == 0) {
                i = 20;
            } else if (type == 1) {
                i = 10;
            } else if (type != 2 && type != 3 && type != 4 && type != 5) {
                i = 0;
            }
        }
        this.type = i;
        this.isAvailable = networkInfo != null ? networkInfo.isAvailable() : false;
        this.isConnected = networkInfo != null ? networkInfo.isConnected() : false;
    }

    public final int getType() {
        return this.type;
    }

    public final String getTypeName() {
        return isMobileAvailable() ? "4g" : isWlanAvailable() ? "wifi" : "";
    }

    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final boolean getIsConnected() {
        return this.isConnected;
    }

    public final boolean isEnable() {
        return this.isAvailable && this.isConnected;
    }

    public final boolean isMobileAvailable() {
        return this.type == 20 && this.isAvailable;
    }

    public final boolean isNull() {
        return this.type == 0;
    }

    public final boolean isWlanAvailable() {
        return this.type == 10 && this.isAvailable;
    }

    public final void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    public final void setConnected(boolean z) {
        this.isConnected = z;
    }

    public String toString() {
        return "NetworkType(type=" + this.type + ", isAvailable=" + this.isAvailable + ", isConnected=" + this.isConnected + ')';
    }
}
