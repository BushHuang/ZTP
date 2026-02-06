package com.xuehai.launcher.control.manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/control/manager/ForbiddenLoadStatusManager;", "", "()V", "loadCompleteListeners", "", "Lcom/xuehai/launcher/control/manager/OnLoadCompleteListener;", "notifyLoadComplete", "", "registerLoadComplete", "loadCompleteListener", "unregisterLoadComplete", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ForbiddenLoadStatusManager {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<ForbiddenLoadStatusManager> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ForbiddenLoadStatusManager>() {
        @Override
        public final ForbiddenLoadStatusManager invoke() {
            return new ForbiddenLoadStatusManager();
        }
    });
    private final List<OnLoadCompleteListener> loadCompleteListeners = new ArrayList();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/manager/ForbiddenLoadStatusManager$Companion;", "", "()V", "instance", "Lcom/xuehai/launcher/control/manager/ForbiddenLoadStatusManager;", "getInstance", "()Lcom/xuehai/launcher/control/manager/ForbiddenLoadStatusManager;", "instance$delegate", "Lkotlin/Lazy;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ForbiddenLoadStatusManager getInstance() {
            return (ForbiddenLoadStatusManager) ForbiddenLoadStatusManager.instance$delegate.getValue();
        }
    }

    public final void notifyLoadComplete() {
        Iterator<T> it = this.loadCompleteListeners.iterator();
        while (it.hasNext()) {
            ((OnLoadCompleteListener) it.next()).onLoadComplete();
        }
    }

    public final void registerLoadComplete(OnLoadCompleteListener loadCompleteListener) {
        Intrinsics.checkNotNullParameter(loadCompleteListener, "loadCompleteListener");
        if (this.loadCompleteListeners.contains(loadCompleteListener)) {
            return;
        }
        this.loadCompleteListeners.add(loadCompleteListener);
    }

    public final void unregisterLoadComplete(OnLoadCompleteListener loadCompleteListener) {
        Intrinsics.checkNotNullParameter(loadCompleteListener, "loadCompleteListener");
        if (this.loadCompleteListeners.contains(loadCompleteListener)) {
            this.loadCompleteListeners.remove(loadCompleteListener);
        }
    }
}
