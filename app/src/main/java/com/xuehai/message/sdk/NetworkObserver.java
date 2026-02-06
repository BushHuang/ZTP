package com.xuehai.message.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Process;
import com.xuehai.message.sdk.receiver.PushWifiReceiver;
import com.xuehai.message.utils.PnLog;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/message/sdk/NetworkObserver;", "", "()V", "isObserving", "Ljava/util/concurrent/atomic/AtomicBoolean;", "observe", "", "context", "Landroid/content/Context;", "PushNetworkCallback", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class NetworkObserver {
    public static final NetworkObserver INSTANCE = new NetworkObserver();
    private static AtomicBoolean isObserving = new AtomicBoolean(false);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/message/sdk/NetworkObserver$PushNetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "()V", "latelyNetwork", "Landroid/net/Network;", "onAvailable", "", "network", "onLost", "onUnavailable", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    private static final class PushNetworkCallback extends ConnectivityManager.NetworkCallback {
        private Network latelyNetwork;

        @Override
        public void onAvailable(Network network) {
            super.onAvailable(network);
            this.latelyNetwork = network;
            PushCore.INSTANCE.onNetworkChange(true);
        }

        @Override
        public void onLost(Network network) {
            super.onLost(network);
            this.latelyNetwork = (Network) null;
            PushCore.INSTANCE.onNetworkChange(false);
        }

        @Override
        public void onUnavailable() {
            super.onUnavailable();
            PushCore.INSTANCE.onNetworkChange(false);
        }
    }

    private NetworkObserver() {
    }

    public final boolean observe(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (isObserving.compareAndSet(false, true)) {
            if (Build.VERSION.SDK_INT < 21) {
                new PushWifiReceiver().register(context);
                return true;
            }
            if (context.checkPermission("android.permission.CHANGE_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
                Object systemService = context.getSystemService("connectivity");
                if (!(systemService instanceof ConnectivityManager)) {
                    systemService = null;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                if (connectivityManager != null) {
                    connectivityManager.requestNetwork(new NetworkRequest.Builder().build(), new PushNetworkCallback());
                }
                return true;
            }
            PnLog.w("PnMessage[]", "not granted  either of these permissions: android.permission.CHANGE_NETWORK_STATE");
            isObserving.set(true);
        }
        return isObserving.get();
    }
}
