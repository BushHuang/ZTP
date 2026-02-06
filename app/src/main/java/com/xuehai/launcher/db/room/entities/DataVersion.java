package com.xuehai.launcher.db.room.entities;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/DataVersion;", "", "key", "", "version", "", "(Ljava/lang/String;J)V", "getKey", "()Ljava/lang/String;", "getVersion", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DataVersion {
    private final String key;
    private final long version;

    public DataVersion(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.key = str;
        this.version = j;
    }

    public static DataVersion copy$default(DataVersion dataVersion, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dataVersion.key;
        }
        if ((i & 2) != 0) {
            j = dataVersion.version;
        }
        return dataVersion.copy(str, j);
    }

    public final String getKey() {
        return this.key;
    }

    public final long getVersion() {
        return this.version;
    }

    public final DataVersion copy(String key, long version) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new DataVersion(key, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataVersion)) {
            return false;
        }
        DataVersion dataVersion = (DataVersion) other;
        return Intrinsics.areEqual(this.key, dataVersion.key) && this.version == dataVersion.version;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.version);
    }

    public String toString() {
        return "DataVersion(key=" + this.key + ", version=" + this.version + ')';
    }
}
