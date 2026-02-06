package com.xh.response.libcommon.flowbus;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.xh.xhcore.common.base.XhBaseApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/xh/response/libcommon/flowbus/ApplicationViewModelProvider;", "Landroidx/lifecycle/ViewModelStoreOwner;", "()V", "mAppViewModelStore", "Landroidx/lifecycle/ViewModelStore;", "getMAppViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "mAppViewModelStore$delegate", "Lkotlin/Lazy;", "mApplicationProvider", "Landroidx/lifecycle/ViewModelProvider;", "getMApplicationProvider", "()Landroidx/lifecycle/ViewModelProvider;", "mApplicationProvider$delegate", "getScopeViewModel", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "getViewModelStore", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationViewModelProvider implements ViewModelStoreOwner {
    public static final ApplicationViewModelProvider INSTANCE = new ApplicationViewModelProvider();

    private static final Lazy mAppViewModelStore = LazyKt.lazy(new Function0<ViewModelStore>() {
        @Override
        public final ViewModelStore invoke() {
            return new ViewModelStore();
        }
    });

    private static final Lazy mApplicationProvider = LazyKt.lazy(new Function0<ViewModelProvider>() {
        @Override
        public final ViewModelProvider invoke() {
            return new ViewModelProvider(ApplicationViewModelProvider.INSTANCE, ViewModelProvider.AndroidViewModelFactory.getInstance(XhBaseApplication.getXhBaseApplication()));
        }
    });

    private ApplicationViewModelProvider() {
    }

    private final ViewModelStore getMAppViewModelStore() {
        return (ViewModelStore) mAppViewModelStore.getValue();
    }

    private final ViewModelProvider getMApplicationProvider() {
        return (ViewModelProvider) mApplicationProvider.getValue();
    }

    public final <T extends ViewModel> T getScopeViewModel(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        T t = (T) getMApplicationProvider().get(modelClass);
        Intrinsics.checkNotNullExpressionValue(t, "mApplicationProvider[modelClass]");
        return t;
    }

    @Override
    public ViewModelStore getViewModelStore() {
        return getMAppViewModelStore();
    }
}
