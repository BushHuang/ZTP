package com.xh.module.taskrewardstu.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/event/PrizeExchangeChangeRefreshEvent;", "", "type", "", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PrizeExchangeChangeRefreshEvent {
    private final String type;

    public PrizeExchangeChangeRefreshEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PrizeExchangeChangeRefreshEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.type = str;
    }

    public PrizeExchangeChangeRefreshEvent(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "prize_exchange_change_refresh" : str);
    }

    public static PrizeExchangeChangeRefreshEvent copy$default(PrizeExchangeChangeRefreshEvent prizeExchangeChangeRefreshEvent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = prizeExchangeChangeRefreshEvent.type;
        }
        return prizeExchangeChangeRefreshEvent.copy(str);
    }

    public final String getType() {
        return this.type;
    }

    public final PrizeExchangeChangeRefreshEvent copy(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PrizeExchangeChangeRefreshEvent(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PrizeExchangeChangeRefreshEvent) && Intrinsics.areEqual(this.type, ((PrizeExchangeChangeRefreshEvent) other).type);
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    public String toString() {
        return "PrizeExchangeChangeRefreshEvent(type=" + this.type + ')';
    }
}
