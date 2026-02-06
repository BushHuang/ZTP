package com.xuehai.launcher.router;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.xuehai.launcher.router.interceptor.IInterceptor;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\nJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0005\u001a\u00020\u0006J-\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ(\u0010\u001d\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%H\u0002J*\u0010&\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/xuehai/launcher/router/_ZRouter;", "", "()V", "application", "Landroid/app/Application;", "debuggable", "", "mHandler", "Landroid/os/Handler;", "rootPackageName", "", "_navigate", "context", "Landroid/content/Context;", "postcard", "Lcom/xuehai/launcher/router/Postcard;", "callback", "Lcom/xuehai/launcher/router/NavigationCallback;", "build", "path", "createIntent", "Landroid/content/Intent;", "getModel", "T", "cls", "Ljava/lang/Class;", "key", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "init", "navigate", "openDebug", "", "registerInterceptor", "interceptor", "Lcom/xuehai/launcher/router/interceptor/IInterceptor;", "runInMainThread", "runnable", "Ljava/lang/Runnable;", "startActivity", "intent", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class _ZRouter {
    public static final _ZRouter INSTANCE = new _ZRouter();
    private static Application application;
    private static boolean debuggable;
    private static Handler mHandler;
    private static String rootPackageName;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RouteType.values().length];
            iArr[RouteType.ACTIVITY.ordinal()] = 1;
            iArr[RouteType.FRAGMENT_V4.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private _ZRouter() {
    }

    private final Object _navigate(final Context context, final Postcard postcard, final NavigationCallback callback) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (context == null) {
            Application application2 = application;
            if (application2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
                application2 = null;
            }
            context = application2.getApplicationContext();
        }
        RouteType routeType = postcard.type;
        int i = routeType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[routeType.ordinal()];
        if (i == 1) {
            final Intent intent = new Intent(context, postcard.getTarget());
            Bundle extras = postcard.getExtras();
            if (extras != null) {
                intent.putExtras(extras);
            }
            if (postcard.getFlags() != -1) {
                intent.setFlags(postcard.getFlags());
            }
            if (!(context instanceof Activity)) {
                intent.setFlags(intent.getFlags() | 268435456);
            }
            if (!TextUtils.isEmpty(postcard.getAction())) {
                intent.setAction(postcard.getAction());
            }
            runInMainThread(new Runnable() {
                @Override
                public final void run() {
                    _ZRouter.m1177_navigate$lambda8(context, intent, postcard, callback);
                }
            });
        } else if (i != 2) {
            runInMainThread(new Runnable() {
                @Override
                public final void run() {
                    _ZRouter.m1176_navigate$lambda10(context, postcard);
                }
            });
        } else {
            Class<?> target = postcard.getTarget();
            if (target != null) {
                try {
                    Object objNewInstance = target.getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (objNewInstance instanceof Fragment) {
                        ((Fragment) objNewInstance).setArguments(postcard.getExtras());
                    }
                    return objNewInstance;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    static Object _navigate$default(_ZRouter _zrouter, Context context, Postcard postcard, NavigationCallback navigationCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        if ((i & 4) != 0) {
            navigationCallback = null;
        }
        return _zrouter._navigate(context, postcard, navigationCallback);
    }

    private static final void m1176_navigate$lambda10(Context context, Postcard postcard) {
        Intrinsics.checkNotNullParameter(postcard, "$postcard");
        Toast.makeText(context, "找不到指定path: " + postcard.getPath(), 1).show();
    }

    private static final void m1177_navigate$lambda8(Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        Intrinsics.checkNotNullParameter(intent, "$intent");
        Intrinsics.checkNotNullParameter(postcard, "$postcard");
        _ZRouter _zrouter = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(context, "curContext");
        _zrouter.startActivity(context, intent, postcard, navigationCallback);
    }

    public static Object getModel$default(_ZRouter _zrouter, Class cls, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return _zrouter.getModel(cls, str);
    }

    public static Object navigate$default(_ZRouter _zrouter, Context context, Postcard postcard, NavigationCallback navigationCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        if ((i & 4) != 0) {
            navigationCallback = null;
        }
        return _zrouter.navigate(context, postcard, navigationCallback);
    }

    private final void runInMainThread(Runnable runnable) {
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            runnable.run();
            return;
        }
        Handler handler = mHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
            handler = null;
        }
        handler.post(runnable);
    }

    private final void startActivity(Context context, Intent intent, Postcard postcard, NavigationCallback callback) {
        int requestCode = postcard.getRequestCode();
        if (requestCode < 0) {
            ActivityCompat.startActivity(context, intent, postcard.getOptions());
        } else if (context instanceof Activity) {
            ActivityCompat.startActivityForResult((Activity) context, intent, requestCode, postcard.getOptions());
        } else {
            Log.e("", "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (postcard.getFinish() && (context instanceof Activity)) {
            ((Activity) context).finish();
        }
    }

    public final Postcard build(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new Postcard(path);
    }

    public final Intent createIntent(Context context, Postcard postcard) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(postcard, "postcard");
        Iterator<T> it = RouteCenter.interceptors.iterator();
        while (it.hasNext() && !((IInterceptor) it.next()).interceptor(postcard)) {
        }
        RouteMeta routeMeta = RouteCenter.routes.get(postcard.getPath());
        if (routeMeta != null) {
            postcard.setTarget(routeMeta.getTarget());
            postcard.type = routeMeta.type;
        }
        Intent intent = new Intent(context, postcard.getTarget());
        RouteType routeType = postcard.type;
        if ((routeType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[routeType.ordinal()]) == 1) {
            Bundle extras = postcard.getExtras();
            if (extras != null) {
                intent.putExtras(extras);
            }
            if (postcard.getFlags() != -1) {
                intent.setFlags(postcard.getFlags());
            }
            if (!(context instanceof Activity)) {
                intent.setFlags(intent.getFlags() | 268435456);
            }
            if (!TextUtils.isEmpty(postcard.getAction())) {
                intent.setAction(postcard.getAction());
            }
        }
        return intent;
    }

    public final boolean debuggable() {
        return debuggable;
    }

    public final <T> T getModel(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) getModel$default(this, cls, null, 2, null);
    }

    public final <T> T getModel(Class<T> cls, String key) throws Exception {
        Intrinsics.checkNotNullParameter(cls, "cls");
        ModelMeta modelMeta = RouteCenter.models.get(cls.getName());
        if (modelMeta == null) {
            throw new Exception("找不到 modelMeta: " + cls.getName());
        }
        String interfaceImpl = modelMeta.getInterfaceImpl(key);
        if (interfaceImpl == null) {
            throw new Exception("找不到 modelImpl: " + cls.getName());
        }
        try {
            T t = (T) Class.forName(interfaceImpl).newInstance();
            if (t != null) {
                return t;
            }
            throw new Exception("ModelImpl实例化失败 instance is null, key =  " + cls.getName() + " ,value = " + interfaceImpl);
        } catch (Throwable th) {
            throw new Exception("ModelImpl实例化失败,key =  " + cls.getName() + " ,value = " + interfaceImpl + ": " + th.getMessage(), th);
        }
    }

    public final synchronized boolean init(Application application2, String rootPackageName2) {
        Intrinsics.checkNotNullParameter(application2, "application");
        Intrinsics.checkNotNullParameter(rootPackageName2, "rootPackageName");
        mHandler = new Handler(Looper.getMainLooper());
        application = application2;
        rootPackageName = rootPackageName2;
        try {
            RouteCenter.INSTANCE.init();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    public final Object navigate(Context context, Postcard postcard, NavigationCallback callback) {
        Intrinsics.checkNotNullParameter(postcard, "postcard");
        Iterator<T> it = RouteCenter.interceptors.iterator();
        while (it.hasNext() && !((IInterceptor) it.next()).interceptor(postcard)) {
        }
        RouteMeta routeMeta = RouteCenter.routes.get(postcard.getPath());
        if (routeMeta != null) {
            postcard.setTarget(routeMeta.getTarget());
            postcard.type = routeMeta.type;
        }
        return _navigate(context, postcard, callback);
    }

    public final void openDebug() {
        debuggable = true;
    }

    public final void registerInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        RouteCenter.INSTANCE.registerInterceptor(interceptor);
    }
}
