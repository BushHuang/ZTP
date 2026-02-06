package com.xuehai.launcher.router.loader;

import android.util.Log;
import com.xuehai.launcher.router.anno.Interceptor;
import com.xuehai.launcher.router.interceptor.IInterceptor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/router/loader/InterceptorLoader;", "", "()V", "loadInto", "", "cls", "Ljava/lang/Class;", "interceptors", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/router/interceptor/IInterceptor;", "Lkotlin/collections/ArrayList;", "Companion", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InterceptorLoader {
    public static final String SUFFIX = "Interceptor";

    public final boolean loadInto(Class<?> cls, ArrayList<IInterceptor> interceptors) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        try {
            if (IInterceptor.class.isAssignableFrom(cls) && ((Interceptor) cls.getAnnotation(Interceptor.class)) != null) {
                Object objNewInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.router.interceptor.IInterceptor");
                }
                interceptors.add((IInterceptor) objNewInstance);
                return true;
            }
        } catch (Exception e) {
            Log.w("InterceptorLoader", cls.getName() + " loadInto interceptors failed >>  " + e.getMessage());
        }
        return false;
    }
}
