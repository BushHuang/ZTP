package com.xuehai.launcher.router;

import com.xuehai.launcher.router.interceptor.IInterceptor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005R \u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R,\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R,\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r`\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/router/RouteCenter;", "", "()V", "interceptors", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/router/interceptor/IInterceptor;", "Lkotlin/collections/ArrayList;", "models", "Ljava/util/HashMap;", "", "Lcom/xuehai/launcher/router/ModelMeta;", "Lkotlin/collections/HashMap;", "routes", "Lcom/xuehai/launcher/router/RouteMeta;", "init", "", "registerInterceptor", "interceptor", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RouteCenter {
    public static final RouteCenter INSTANCE = new RouteCenter();
    public static final HashMap<String, RouteMeta> routes = new HashMap<>();
    public static final HashMap<String, ModelMeta> models = new HashMap<>();
    public static final ArrayList<IInterceptor> interceptors = new ArrayList<>();

    private RouteCenter() {
    }

    public final void init() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ServiceLoader.init();
    }

    public final void registerInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        interceptors.add(interceptor);
    }
}
