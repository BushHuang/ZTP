package com.xuehai.launcher.router;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.xuehai.launcher.router.interceptor.IInterceptor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0012J\b\u0010\u0013\u001a\u00020\u0004H\u0007J-\u0010\u0014\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\fH\u0007J/\u0010\u001e\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u001aH\u0007J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/router/ZRouter;", "", "()V", "hasInit", "", "build", "Lcom/xuehai/launcher/router/Postcard;", "clazz", "Ljava/lang/Class;", "bundle", "Landroid/os/Bundle;", "path", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "postcard", "createIntent$router_release", "debuggable", "getModel", "T", "className", "key", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "init", "", "application", "Landroid/app/Application;", "rootPackageName", "navigate", "callback", "Lcom/xuehai/launcher/router/NavigationCallback;", "navigate$router_release", "openDebug", "registerInterceptor", "interceptor", "Lcom/xuehai/launcher/router/interceptor/IInterceptor;", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ZRouter {
    public static final ZRouter INSTANCE = new ZRouter();
    private static boolean hasInit;

    private ZRouter() {
    }

    @JvmStatic
    public static final Postcard build(Class<?> clazz, Bundle bundle) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Postcard postcardBuild = _ZRouter.INSTANCE.build("");
        postcardBuild.setTarget(clazz);
        postcardBuild.setExtras(bundle);
        postcardBuild.type = RouteType.ACTIVITY;
        return postcardBuild;
    }

    @JvmStatic
    public static final Postcard build(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return _ZRouter.INSTANCE.build(path);
    }

    public static Postcard build$default(Class cls, Bundle bundle, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        return build(cls, bundle);
    }

    @JvmStatic
    public static final boolean debuggable() {
        return _ZRouter.INSTANCE.debuggable();
    }

    public static Object getModel$default(ZRouter zRouter, Class cls, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return zRouter.getModel(cls, str);
    }

    @JvmStatic
    public static final void init(Application application, String rootPackageName) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(rootPackageName, "rootPackageName");
        if (hasInit) {
            return;
        }
        hasInit = _ZRouter.INSTANCE.init(application, rootPackageName);
    }

    public static Object navigate$router_release$default(ZRouter zRouter, Context context, Postcard postcard, NavigationCallback navigationCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        if ((i & 4) != 0) {
            navigationCallback = null;
        }
        return zRouter.navigate$router_release(context, postcard, navigationCallback);
    }

    @JvmStatic
    public static final void openDebug() {
        _ZRouter.INSTANCE.openDebug();
    }

    public final Intent createIntent$router_release(Context context, Postcard postcard) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(postcard, "postcard");
        return _ZRouter.INSTANCE.createIntent(context, postcard);
    }

    public final <T> T getModel(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "className");
        return (T) getModel$default(this, cls, null, 2, null);
    }

    public final <T> T getModel(Class<T> className, String key) {
        Intrinsics.checkNotNullParameter(className, "className");
        return (T) _ZRouter.INSTANCE.getModel(className, key);
    }

    public final Object navigate$router_release(Context context, Postcard postcard, NavigationCallback callback) {
        Intrinsics.checkNotNullParameter(postcard, "postcard");
        return _ZRouter.INSTANCE.navigate(context, postcard, callback);
    }

    public final ZRouter registerInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        _ZRouter.INSTANCE.registerInterceptor(interceptor);
        return this;
    }
}
