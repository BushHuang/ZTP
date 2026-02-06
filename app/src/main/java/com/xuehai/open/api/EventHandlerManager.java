package com.xuehai.open.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0004R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/xuehai/open/api/EventHandlerManager;", "", "()V", "<set-?>", "Lcom/xuehai/open/api/IXHAPIEventHandler;", "eventHandler", "getEventHandler", "()Lcom/xuehai/open/api/IXHAPIEventHandler;", "addEventHandler", "", "handler", "removeEventHandler", "open_release"}, k = 1, mv = {1, 1, 15})
public final class EventHandlerManager {
    public static final EventHandlerManager INSTANCE = new EventHandlerManager();
    private static IXHAPIEventHandler eventHandler;

    private EventHandlerManager() {
    }

    public final void addEventHandler(IXHAPIEventHandler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        eventHandler = handler;
    }

    public final IXHAPIEventHandler getEventHandler() {
        return eventHandler;
    }

    public final void removeEventHandler(IXHAPIEventHandler handler) {
        if (Intrinsics.areEqual(eventHandler, handler)) {
            eventHandler = (IXHAPIEventHandler) null;
        }
    }
}
