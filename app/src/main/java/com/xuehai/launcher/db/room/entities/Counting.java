package com.xuehai.launcher.db.room.entities;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/db/room/entities/Counting;", "", "key", "", "count", "", "(Ljava/lang/String;J)V", "getCount", "()J", "getKey", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Counting {
    private final long count;
    private final String key;

    public Counting(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.key = str;
        this.count = j;
    }

    public static Counting copy$default(Counting counting, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = counting.key;
        }
        if ((i & 2) != 0) {
            j = counting.count;
        }
        return counting.copy(str, j);
    }

    public final String getKey() {
        return this.key;
    }

    public final long getCount() {
        return this.count;
    }

    public final Counting copy(String key, long count) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new Counting(key, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Counting)) {
            return false;
        }
        Counting counting = (Counting) other;
        return Intrinsics.areEqual(this.key, counting.key) && this.count == counting.count;
    }

    public final long getCount() {
        return this.count;
    }

    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.count);
    }

    public String toString() {
        return "Counting(key=" + this.key + ", count=" + this.count + ')';
    }
}
