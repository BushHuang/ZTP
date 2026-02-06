package com.xuehai.launcher.router;

import android.util.Log;
import com.xuehai.launcher.router.ModelMeta;
import java.lang.reflect.InvocationTargetException;

public class ServiceLoader {
    public static final String TAG = "ServiceLoader";

    public static void init() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Class.forName("com.xuehai.launcher.generated.ServiceLoaderInit").getMethod("init", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("ServiceLoader", "初始化失败");
        }
    }

    private static RouteType mapping(int i) {
        if (i == 1) {
            return RouteType.ACTIVITY;
        }
        if (i == 2) {
            return RouteType.FRAGMENT;
        }
        if (i == 3) {
            return RouteType.FRAGMENT_V4;
        }
        if (i != 4) {
            return null;
        }
        return RouteType.FRAGMENT_X;
    }

    public static void putModel(String str, String str2, String str3, boolean z) {
        ModelMeta modelMeta = RouteCenter.models.get(str);
        if (modelMeta == null) {
            modelMeta = new ModelMeta(str);
            RouteCenter.models.put(str, modelMeta);
        }
        modelMeta.put(new ModelMeta.ModelImpl(str2, str3, z));
        Log.i("ServiceLoader", "注册model:interfaces = " + str + " , impl = " + str2 + ", key = " + str3 + " , isDefault = " + z);
    }

    public static void putPage(String str, Class<?> cls, int i) {
        RouteMeta routeMeta = new RouteMeta();
        routeMeta.setPath(str);
        routeMeta.setTarget(cls);
        routeMeta.setType(mapping(i));
        RouteCenter.routes.put(str, routeMeta);
        Log.i("ServiceLoader", "注册页面:path = " + str + " , class = " + cls.getName() + " , type = " + i);
    }
}
