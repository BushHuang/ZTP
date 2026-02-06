package com.xuehai.launcher.data.util.ext;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/data/util/ext/VMStore;", "Landroidx/lifecycle/ViewModelStoreOwner;", "()V", "bindTargets", "Ljava/util/ArrayList;", "Landroidx/lifecycle/LifecycleOwner;", "Lkotlin/collections/ArrayList;", "vmStore", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "register", "", "host", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VMStore implements ViewModelStoreOwner {
    private final ArrayList<LifecycleOwner> bindTargets = new ArrayList<>();
    private ViewModelStore vmStore;

    @Override
    public ViewModelStore getViewModelStore() {
        if (this.vmStore == null) {
            this.vmStore = new ViewModelStore();
        }
        ViewModelStore viewModelStore = this.vmStore;
        Intrinsics.checkNotNull(viewModelStore);
        return viewModelStore;
    }

    public final void register(final LifecycleOwner host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.bindTargets.contains(host)) {
            return;
        }
        this.bindTargets.add(host);
        host.getLifecycle().addObserver(new LifecycleEventObserver() {
            @Override
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Object next;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    host.getLifecycle().removeObserver(this);
                    this.bindTargets.remove(host);
                    if (this.bindTargets.isEmpty()) {
                        Set<Map.Entry<String, VMStore>> setEntrySet = AppCompatActivityExtKt.getVMStores().entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "vMStores.entries");
                        VMStore vMStore = this;
                        Iterator<T> it = setEntrySet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (Intrinsics.areEqual(((Map.Entry) next).getValue(), vMStore)) {
                                    break;
                                }
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            ViewModelStore viewModelStore = this.vmStore;
                            if (viewModelStore != null) {
                                viewModelStore.clear();
                            }
                            AppCompatActivityExtKt.getVMStores().remove(entry.getKey());
                        }
                    }
                }
            }
        });
    }
}
