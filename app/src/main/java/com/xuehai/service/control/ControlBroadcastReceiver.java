package com.xuehai.service.control;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xuehai.service.control.core.SceneInfoControler;
import com.xuehai.service.control.permission.AppModulePermission;
import com.xuehai.service.log.ServiceLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/service/control/ControlBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ControlBroadcastReceiver extends BroadcastReceiver {
    public static final String ACTION_APP_PERMISSION_CHANGED = "com.xuehai.control.action_app_permission_changed";
    public static final String ACTION_CLEAR_SCENE_CACHE = "com.xuehai.control.action_clear_scene_cache";
    public static final String ACTION_CONTROL_CHANGED = "com.xuehai.control.action_control_changed";
    public static final String CONTROL_TYPE = "control_type";
    private static final String TAG = "ControlBroadcastReceiver";

    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayList<ControlDataObserver> controlDataObservers = new ArrayList<>();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ'\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0014J\u001d\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0016J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/service/control/ControlBroadcastReceiver$Companion;", "", "()V", "ACTION_APP_PERMISSION_CHANGED", "", "ACTION_CLEAR_SCENE_CACHE", "ACTION_CONTROL_CHANGED", "CONTROL_TYPE", "TAG", "controlDataObservers", "Ljava/util/ArrayList;", "Lcom/xuehai/service/control/ControlDataObserver;", "addObserve", "", "observer", "notifyControlDataChanged", "context", "Landroid/content/Context;", "controlType", "packageName", "notifyControlDataChanged$business_release", "notifyPermissionDataChanged", "notifyPermissionDataChanged$business_release", "removeObserver", "business_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void addObserve(ControlDataObserver observer) {
            Intrinsics.checkParameterIsNotNull(observer, "observer");
            synchronized (ControlBroadcastReceiver.controlDataObservers) {
                ControlBroadcastReceiver.controlDataObservers.add(observer);
            }
        }

        public final void notifyControlDataChanged$business_release(Context context, String controlType, String packageName) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(controlType, "controlType");
            Intent intent = new Intent("com.xuehai.control.action_control_changed");
            String str = packageName;
            if (!(str == null || str.length() == 0)) {
                intent.setPackage(packageName);
                intent.putExtra("control_type", controlType);
            }
            context.sendBroadcast(intent);
        }

        public final void notifyPermissionDataChanged$business_release(Context context, String packageName) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(packageName, "packageName");
            Intent intent = new Intent("com.xuehai.control.action_app_permission_changed");
            intent.setPackage(packageName);
            context.sendBroadcast(intent);
        }

        public final void removeObserver(ControlDataObserver observer) {
            Intrinsics.checkParameterIsNotNull(observer, "observer");
            synchronized (ControlBroadcastReceiver.controlDataObservers) {
                ControlBroadcastReceiver.controlDataObservers.remove(observer);
            }
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context != null) {
            if ((intent != null ? intent.getAction() : null) == null) {
                return;
            }
            String action = intent.getAction();
            synchronized (controlDataObservers) {
                if (action == null) {
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                int iHashCode = action.hashCode();
                if (iHashCode != -1758856973) {
                    if (iHashCode != -1651536386) {
                        if (iHashCode == 345731297 && action.equals("com.xuehai.control.action_app_permission_changed")) {
                            for (ControlDataObserver controlDataObserver : controlDataObservers) {
                                String packageName = context.getPackageName();
                                Intrinsics.checkExpressionValueIsNotNull(packageName, "context.packageName");
                                controlDataObserver.onPermissionChanged(AppModulePermission.getAppPermissions(context, packageName));
                            }
                        }
                    } else if (action.equals("com.xuehai.control.action_clear_scene_cache")) {
                        ServiceLog.d("ControlBroadcastReceiver", "收到刷新情景管控广播");
                        SceneInfoControler.refreshSceneInfosCache();
                    }
                } else if (action.equals("com.xuehai.control.action_control_changed")) {
                    String stringExtra = intent.getStringExtra("control_type");
                    String str = stringExtra;
                    if (str == null || str.length() == 0) {
                        return;
                    }
                    Iterator<T> it = controlDataObservers.iterator();
                    while (it.hasNext()) {
                        ((ControlDataObserver) it.next()).onControlChanged(stringExtra);
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                return;
            }
        }
    }
}
