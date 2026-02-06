package com.xuehai.service.control.scene;

import android.content.Context;
import android.util.Log;
import com.xuehai.service.control.ControlBroadcastReceiver;
import com.xuehai.service.control.ControlDataKt;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.ControlDialogManager;
import com.xuehai.service.control.SceneControl;
import com.xuehai.service.control.loader.DataLoader;
import com.xuehai.service.lib.R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J$\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u001c\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xuehai/service/control/scene/SceneControlManager;", "", "()V", "TAG", "", "getSceneControlData", "Lcom/xuehai/service/control/SceneControl;", "context", "Landroid/content/Context;", "packageName", "getSceneControlDialog", "Lcom/xuehai/service/control/ControlDialog;", "sceneControl", "controlCallBack", "Lcom/xuehai/service/control/ControlDialog$ControlCallBack;", "notifyDataChanged", "", "business_release"}, k = 1, mv = {1, 1, 15})
public final class SceneControlManager {
    public static final SceneControlManager INSTANCE = new SceneControlManager();
    private static final String TAG = "SceneControlManager";

    private SceneControlManager() {
    }

    @JvmStatic
    public static final SceneControl getSceneControlData(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        SceneControl sceneControlLoadSceneControl = DataLoader.INSTANCE.getInstance().loadSceneControl(context, packageName);
        Log.i(TAG, "获取情景管控数据: " + sceneControlLoadSceneControl);
        return sceneControlLoadSceneControl;
    }

    @JvmStatic
    public static final ControlDialog getSceneControlDialog(Context context, SceneControl sceneControl, final ControlDialog.ControlCallBack controlCallBack) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!ControlDataKt.isEnable$default(sceneControl, 0L, 1, null)) {
            return null;
        }
        ControlDialog imageView = ControlDialogManager.INSTANCE.resetDialog(context, new ControlDialog.ControlCallBack() {
            @Override
            public void onExit() {
                ControlDialog.ControlCallBack controlCallBack2 = controlCallBack;
                if (controlCallBack2 != null) {
                    controlCallBack2.onExit();
                }
            }

            @Override
            public void onSure() {
            }
        }).setImageView(R.mipmap.pic_time);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "ControlDialogManager.res…geView(R.mipmap.pic_time)");
        imageView.setContent(sceneControl != null ? sceneControl.getMessage() : null).setIsBlur(true).setCancelBtn("我知道了");
        return imageView;
    }

    @JvmStatic
    public static final ControlDialog getSceneControlDialog(Context context, String packageName, ControlDialog.ControlCallBack controlCallBack) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        return getSceneControlDialog(context, getSceneControlData(context, packageName), controlCallBack);
    }

    @JvmStatic
    public static final void notifyDataChanged(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        ControlBroadcastReceiver.INSTANCE.notifyControlDataChanged$business_release(context, "SceneControl", packageName);
    }

    public static void notifyDataChanged$default(Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = (String) null;
        }
        notifyDataChanged(context, str);
    }
}
