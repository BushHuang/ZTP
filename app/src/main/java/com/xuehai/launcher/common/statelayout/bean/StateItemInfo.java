package com.xuehai.launcher.common.statelayout.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/common/statelayout/bean/StateItemInfo;", "", "resId", "", "tip", "", "(ILjava/lang/String;)V", "getResId", "()I", "setResId", "(I)V", "getTip", "()Ljava/lang/String;", "setTip", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StateItemInfo {
    private int resId;
    private String tip;

    public StateItemInfo() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public StateItemInfo(int i, String str) {
        this.resId = i;
        this.tip = str;
    }

    public StateItemInfo(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? null : str);
    }

    public static StateItemInfo copy$default(StateItemInfo stateItemInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = stateItemInfo.resId;
        }
        if ((i2 & 2) != 0) {
            str = stateItemInfo.tip;
        }
        return stateItemInfo.copy(i, str);
    }

    public final int getResId() {
        return this.resId;
    }

    public final String getTip() {
        return this.tip;
    }

    public final StateItemInfo copy(int resId, String tip) {
        return new StateItemInfo(resId, tip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateItemInfo)) {
            return false;
        }
        StateItemInfo stateItemInfo = (StateItemInfo) other;
        return this.resId == stateItemInfo.resId && Intrinsics.areEqual(this.tip, stateItemInfo.tip);
    }

    public final int getResId() {
        return this.resId;
    }

    public final String getTip() {
        return this.tip;
    }

    public int hashCode() {
        int i = this.resId * 31;
        String str = this.tip;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final void setResId(int i) {
        this.resId = i;
    }

    public final void setTip(String str) {
        this.tip = str;
    }

    public String toString() {
        return "StateItemInfo(resId=" + this.resId + ", tip=" + this.tip + ')';
    }
}
