package com.xuehai.launcher.db.room.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001b\u001a\u00020\tJ\u0006\u0010\u001c\u001a\u00020\tJ\b\u0010\u001d\u001a\u00020\u0003H\u0016J\u0006\u0010\u001e\u001a\u00020\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/AppEdition;", "", "id", "", "editionName", "order", "", "status", "selected", "", "(Ljava/lang/String;Ljava/lang/String;IIZ)V", "getEditionName", "()Ljava/lang/String;", "iconRes", "getIconRes", "()I", "setIconRes", "(I)V", "getId", "getOrder", "getSelected", "()Z", "setSelected", "(Z)V", "getStatus", "setStatus", "explain", "isActivated", "isPrimaryVersion", "toString", "waitingActive", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppEdition {
    private final String editionName;
    private int iconRes;
    private final String id;
    private final int order;
    private boolean selected;
    private int status;

    public AppEdition(String str, String str2, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "editionName");
        this.id = str;
        this.editionName = str2;
        this.order = i;
        this.status = i2;
        this.selected = z;
    }

    public AppEdition(String str, String str2, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z);
    }

    public final String explain() {
        return isPrimaryVersion() ? "适合学龄前和小学生" : "适合初中生和高中生";
    }

    public final String getEditionName() {
        return this.editionName;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getId() {
        return this.id;
    }

    public final int getOrder() {
        return this.order;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean isActivated() {
        return this.status == 2;
    }

    public final boolean isPrimaryVersion() {
        return Intrinsics.areEqual(this.id, "primary_version");
    }

    public final void setIconRes(int i) {
        this.iconRes = i;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public String toString() {
        return "AppEdition(id='" + this.id + "', editionName='" + this.editionName + "', order=" + this.order + ", status=" + this.status + ", selected=" + this.selected + ", iconRes=" + this.iconRes + ')';
    }

    public final boolean waitingActive() {
        return this.status == 1;
    }
}
