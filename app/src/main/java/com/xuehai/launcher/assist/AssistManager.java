package com.xuehai.launcher.assist;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.IpcHelper;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0007J\u0018\u0010\u0010\u001a\u00020\n2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0007J\u0012\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0007J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/assist/AssistManager;", "", "()V", "assistServiceConnection", "Landroid/content/ServiceConnection;", "getAssistServiceConnection$annotations", "sendMessenger", "Landroid/os/Messenger;", "getSendMessenger$annotations", "bindAssist", "", "context", "Landroid/content/Context;", "runnable", "Ljava/lang/Runnable;", "getMessenger", "requestAssist", "zCallback", "Lcom/zaze/utils/ZCallback;", "", "sendAssistMessage", "assistNotify", "unBindAssist", "module-assist_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AssistManager {
    public static final AssistManager INSTANCE = new AssistManager();
    private static ServiceConnection assistServiceConnection;
    private static Messenger sendMessenger;

    private AssistManager() {
    }

    @JvmStatic
    public static final void bindAssist(Context context, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (assistServiceConnection != null) {
            MyLog.d("[Lc]::Assist", "当前binder已连接");
            return;
        }
        try {
            ServiceConnection serviceConnection = new ServiceConnection() {
                @Override
                public void onServiceConnected(ComponentName name, IBinder service) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(service, "service");
                    AssistManager.sendMessenger = new Messenger(service);
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }

                @Override
                public void onServiceDisconnected(ComponentName name) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    AssistManager.sendMessenger = null;
                }
            };
            MyLog.i("[Lc]::Assist", "开启协助进程");
            context.bindService(new Intent(context, (Class<?>) AssistService.class), serviceConnection, 1);
            assistServiceConnection = serviceConnection;
        } catch (Exception e) {
            MyLog.e("[Lc]::Assist", "连接远程协助失败,e = " + e);
        }
    }

    public static void bindAssist$default(Context context, Runnable runnable, int i, Object obj) {
        if ((i & 2) != 0) {
            runnable = null;
        }
        bindAssist(context, runnable);
    }

    @JvmStatic
    private static void getAssistServiceConnection$annotations() {
    }

    @JvmStatic
    public static final Messenger getMessenger() {
        return sendMessenger;
    }

    @JvmStatic
    private static void getSendMessenger$annotations() {
    }

    @JvmStatic
    public static final void requestAssist(final ZCallback<String> zCallback) {
        ModelFactory.getAssistModel().requestAssist(new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                ZCallback<String> zCallback2 = zCallback;
                if (zCallback2 != null) {
                    zCallback2.onError(errorCode, errorMsg);
                }
            }

            @Override
            public void onNext(String result) {
                String str = result;
                if (str == null || str.length() == 0) {
                    ZCallback<String> zCallback2 = zCallback;
                    if (zCallback2 != null) {
                        zCallback2.onError(-1, "后台尚未发起远程协助，请先联系学海老师");
                        return;
                    }
                    return;
                }
                try {
                    AssistManager.sendAssistMessage(JsonUtil.objToJson(AssistNotify.parseJsonObject(new JSONObject(result))));
                    ZCallback<String> zCallback3 = zCallback;
                    if (zCallback3 != null) {
                        zCallback3.onNext(result);
                    }
                } catch (Exception unused) {
                    ZCallback<String> zCallback4 = zCallback;
                    if (zCallback4 != null) {
                        zCallback4.onError(-1, "数据解析错误");
                    }
                }
            }
        });
    }

    @JvmStatic
    public static final void sendAssistMessage(final String assistNotify) throws RemoteException {
        Messenger messenger = getMessenger();
        if (messenger == null && SessionData.isLogin()) {
            ThreadPlugins.runInUIThread$default(new Runnable() {
                @Override
                public final void run() {
                    AssistManager.m491sendAssistMessage$lambda3(assistNotify);
                }
            }, 0L, 2, null);
        } else {
            IpcHelper.sendAssistMessage(messenger, assistNotify);
        }
    }

    private static final void m491sendAssistMessage$lambda3(final String str) {
        bindAssist(BaseApplication.INSTANCE.getInstance(), new Runnable() {
            @Override
            public final void run() throws RemoteException {
                AssistManager.m492sendAssistMessage$lambda3$lambda2(str);
            }
        });
    }

    private static final void m492sendAssistMessage$lambda3$lambda2(String str) throws RemoteException {
        IpcHelper.sendAssistMessage(getMessenger(), str);
    }

    @JvmStatic
    public static final void unBindAssist(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                ServiceConnection serviceConnection = assistServiceConnection;
                if (serviceConnection != null) {
                    MyLog.i("[Lc]::Assist", "关闭协助进程");
                    context.unbindService(serviceConnection);
                }
            } catch (Exception e) {
                MyLog.d("[Lc]::Debug", "解除绑定出错" + e);
            }
        } finally {
            assistServiceConnection = null;
            sendMessenger = null;
        }
    }
}
