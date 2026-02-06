package com.xuehai.launcher.network;

import android.app.Application;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.App;
import com.xuehai.launcher.component.MyLog;

public class WifiCompat {
    private static void listenerByBroadcast(Application application) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        application.registerReceiver(new WifiReceiver(), intentFilter);
    }

    public static void listenerByConn() {
        App app = App.getInstance();
        ConnectivityManager connectivityManager = (ConnectivityManager) app.getSystemService("connectivity");
        if (connectivityManager == null || ContextCompat.checkSelfPermission(app, "android.permission.CHANGE_NETWORK_STATE") != 0) {
            MyLog.e("Debug[ZZ]", "checkSelfPermission denied!!");
        } else {
            connectivityManager.requestNetwork(new NetworkRequest.Builder().build(), App.getInstance().getNetworkCallback());
        }
    }
}
