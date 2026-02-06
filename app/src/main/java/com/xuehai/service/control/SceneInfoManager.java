package com.xuehai.service.control;

import android.content.Context;
import com.xuehai.service.control.core.SceneInfoControler;

@Deprecated
public class SceneInfoManager {
    public static void startSceneControl(Context context) {
        startSceneControl(context, null);
    }

    public static void startSceneControl(Context context, String str) {
        SceneInfoControler.startSceneControl(context, str);
    }

    public static void stopSceneControl(Context context) {
        stopSceneControl(context, null, false);
    }

    public static void stopSceneControl(Context context, String str) {
        stopSceneControl(context, str, false);
    }

    public static void stopSceneControl(Context context, String str, boolean z) {
        SceneInfoControler.stopSceneControl(context, str, z);
    }
}
