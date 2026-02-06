package com.xuehai.launcher.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.log.LogFile;
import com.zaze.utils.FileUtil;
import com.zaze.utils.NetUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u001c\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/network/NetworkFile;", "", "()V", "FILE_PREFIX", "", "FILE_SUFFIX1", "FILE_SUFFIX2", "MAX_SAVE_DAYS", "", "NETWORK_INFO_PATH", "getNETWORK_INFO_PATH", "()Ljava/lang/String;", "callback", "Lkotlin/Function1;", "", "getCallback", "()Lkotlin/jvm/functions/Function1;", "setCallback", "(Lkotlin/jvm/functions/Function1;)V", "cursorySdf", "Ljava/text/SimpleDateFormat;", "detailSdf", "deleteOverdueFiles", "getTodayNetworkFilePath", "suffix", "writeCurrentNetworkInfo", "networkStatus", "network", "Landroid/net/Network;", "writeNetworkInfo", "networkInfo", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkFile {
    private static final String FILE_PREFIX = "yyyyMMdd";
    private static final String FILE_SUFFIX1 = "T1.txt";
    private static final String FILE_SUFFIX2 = "T2.txt";
    private static final int MAX_SAVE_DAYS = 3;
    private static Function1<? super String, Unit> callback;
    public static final NetworkFile INSTANCE = new NetworkFile();
    private static final String NETWORK_INFO_PATH = LogFile.NETWROK_INFO_PATH;
    private static SimpleDateFormat cursorySdf = new SimpleDateFormat("yyyyMMdd");
    private static final SimpleDateFormat detailSdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

    private NetworkFile() {
    }

    private final void deleteOverdueFiles() {
        File[] fileArrListFiles;
        File file = new File(NETWORK_INFO_PATH);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2.getName());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() == 14) {
                    arrayList2.add(obj);
                }
            }
            ArrayList<String> arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (String str : arrayList3) {
                Intrinsics.checkNotNullExpressionValue(str, "it");
                String strSubstring = str.substring(0, 8);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList4.add(strSubstring);
            }
            List listReversed = CollectionsKt.reversed(CollectionsKt.sortedWith(CollectionsKt.distinct(arrayList4), new Comparator() {
                @Override
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues((String) t, (String) t2);
                }
            }));
            List listSubList = listReversed.subList(0, Math.min(3, listReversed.size()));
            for (File file3 : fileArrListFiles) {
                if (file3.getName().length() >= 8) {
                    String name = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.name");
                    String strSubstring2 = name.substring(0, 8);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    if (!listSubList.contains(strSubstring2)) {
                        MyLog.d("[Lc]::Wifi", "删除过期网络信息文件: " + file3.getName());
                        file3.delete();
                    }
                }
            }
        }
    }

    private final String getTodayNetworkFilePath(String suffix) {
        return NETWORK_INFO_PATH + '/' + cursorySdf.format(new Date(System.currentTimeMillis())) + suffix;
    }

    public static void writeCurrentNetworkInfo$default(NetworkFile networkFile, String str, Network network, int i, Object obj) {
        if ((i & 2) != 0) {
            network = null;
        }
        networkFile.writeCurrentNetworkInfo(str, network);
    }

    private static final void m1143writeNetworkInfo$lambda0(String str) throws Throwable {
        Intrinsics.checkNotNullParameter(str, "$networkInfo");
        String todayNetworkFilePath = INSTANCE.getTodayNetworkFilePath("T1.txt");
        File file = new File(todayNetworkFilePath);
        if (!file.exists()) {
            FileUtil.createFileNotExists(todayNetworkFilePath);
            INSTANCE.deleteOverdueFiles();
        }
        String str2 = detailSdf.format(new Date()) + "   " + str + '\n';
        Function1<? super String, Unit> function1 = callback;
        if (function1 != null) {
            function1.invoke(str2);
        }
        XHFileUtil.writeFileFromString(file, str2, true);
        if (file.length() > 5242880) {
            File file2 = new File(INSTANCE.getTodayNetworkFilePath("T2.txt"));
            if (file2.exists()) {
                file2.delete();
            }
            MyLog.d("[Lc]::Wifi", "移动网络信息到备份文件中");
            file.renameTo(file2);
        }
    }

    public final Function1<String, Unit> getCallback() {
        return callback;
    }

    public final String getNETWORK_INFO_PATH() {
        return NETWORK_INFO_PATH;
    }

    public final void setCallback(Function1<? super String, Unit> function1) {
        callback = function1;
    }

    public final void writeCurrentNetworkInfo(String networkStatus, Network network) {
        String string;
        LinkProperties linkProperties;
        String string2;
        Intrinsics.checkNotNullParameter(networkStatus, "networkStatus");
        try {
            Context context = XhBaseApplication.mContext;
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            NetworkUtil networkUtil = NetworkUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            WifiInfo connectionInfo = networkUtil.getConnectionInfo(context);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ssid", connectionInfo != null ? connectionInfo.getSSID() : null);
            jSONObject.put("bssid", connectionInfo != null ? connectionInfo.getBSSID() : null);
            jSONObject.put("rssi", connectionInfo != null ? Integer.valueOf(connectionInfo.getRssi()) : null);
            jSONObject.put("ip", NetUtil.getIpAddress(context));
            jSONObject.put("dns", NetUtil.getDNS(context));
            jSONObject.put("gateWay", NetUtil.getGateway(context));
            jSONObject.put("networkType", NetUtil.getNetwork(context));
            jSONObject.put("wlanMacAddress", XhApplication.getInstance().getMacAddress());
            StringBuilder sb = new StringBuilder();
            sb.append(connectionInfo != null ? Integer.valueOf(connectionInfo.getLinkSpeed()) : null);
            sb.append("Mbps");
            jSONObject.put("linkSpeed", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(connectionInfo != null ? Integer.valueOf(connectionInfo.getFrequency()) : null);
            sb2.append("MHz");
            jSONObject.put("frequency", sb2.toString());
            String str = "";
            if (connectivityManager != null) {
                try {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities == null || (string = networkCapabilities.toString()) == null) {
                        string = "";
                    }
                    jSONObject.put("networkCapabilities", string);
                    if (connectivityManager != null && (linkProperties = connectivityManager.getLinkProperties(network)) != null && (string2 = linkProperties.toString()) != null) {
                        str = string2;
                    }
                    jSONObject.put("linkProperties", str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            String string3 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "jsonObject.toString()");
            writeNetworkInfo("当前网络状态 = " + networkStatus + " , 当前网络信息 = " + string3);
        } catch (Throwable th) {
            MyLog.w("[Lc]::Wifi", "写网络信息错误", th);
        }
    }

    public final void writeNetworkInfo(final String networkInfo) {
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        ThreadPlugins.runInFileThread(new Runnable() {
            @Override
            public final void run() throws Throwable {
                NetworkFile.m1143writeNetworkInfo$lambda0(networkInfo);
            }
        });
    }
}
