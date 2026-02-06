package com.xuehai.launcher.data.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001e\u001a\u00020\tJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020\"H\u0002J\n\u0010%\u001a\u0004\u0018\u00010&H\u0003J\b\u0010'\u001a\u00020\u0004H\u0007J\n\u0010(\u001a\u0004\u0018\u00010\u0004H\u0007J\b\u0010)\u001a\u00020\u0004H\u0003J\u0012\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010+H\u0003J\u0012\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010!\u001a\u00020\"H\u0007J\u0016\u0010.\u001a\u00020\u00042\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000400H\u0007J\u0012\u00101\u001a\u0004\u0018\u0001022\u0006\u0010!\u001a\u00020\"H\u0002J\u0012\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0004H\u0007J\u0016\u00106\u001a\u00020\t2\u0006\u0010!\u001a\u00020\"2\u0006\u00107\u001a\u000204J\u0016\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u00107\u001a\u000204R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001b\u0010\u001c¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/data/util/NetworkUtil;", "", "()V", "DEFAULT_MAC", "", "DEFAULT_MAC_ADDRESS", "DEFAULT_MAC_ADDRESS1", "_networkType", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/xuehai/launcher/common/network/NetworkType;", "get_networkType", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "_networkType$delegate", "Lkotlin/Lazy;", "authUrl", "defaultMacList", "", "getDefaultMacList", "()Ljava/util/List;", "defaultMacList$delegate", "mOkHttpClient", "Lokhttp3/OkHttpClient;", "getMOkHttpClient", "()Lokhttp3/OkHttpClient;", "mOkHttpClient$delegate", "networkType", "Lkotlinx/coroutines/flow/Flow;", "getNetworkType", "()Lkotlinx/coroutines/flow/Flow;", "networkType$delegate", "checkConnect", "getConnectionInfo", "Landroid/net/wifi/WifiInfo;", "context", "Landroid/content/Context;", "getConnectivityManager", "Landroid/net/ConnectivityManager;", "getLocalInetAddress", "Ljava/net/InetAddress;", "getLocalMacAddress", "getLocalMacAddressFromIp", "getMacAddress", "networkInterface", "Ljava/net/NetworkInterface;", "getNetworkInfo", "Landroid/net/NetworkInfo;", "getWLANMacAddress", "mdmPolicyBlocker", "Lkotlin/Function0;", "getWifiManager", "Landroid/net/wifi/WifiManager;", "isValidMac", "", "mac", "refreshNetwork", "force", "updateNetworkType", "new", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkUtil {
    private static final String DEFAULT_MAC = "02:00:00:00:00:02";
    private static final String DEFAULT_MAC_ADDRESS = "02:00:00:00:00:00";
    private static final String DEFAULT_MAC_ADDRESS1 = "00:00:00:00:00:00";
    public static final String authUrl = "http://www.zjxhedu.com/data/wifi.html";
    public static final NetworkUtil INSTANCE = new NetworkUtil();

    private static final Lazy defaultMacList = LazyKt.lazy(new Function0<ArrayList<String>>() {
        @Override
        public final ArrayList<String> invoke() {
            return CollectionsKt.arrayListOf("02:00:00:00:00:02", "02:00:00:00:00:00", "00:00:00:00:00:00");
        }
    });

    private static final Lazy mOkHttpClient = LazyKt.lazy(new Function0<OkHttpClient>() {
        @Override
        public final OkHttpClient invoke() {
            return new OkHttpClient();
        }
    });

    private static final Lazy _networkType = LazyKt.lazy(new Function0<MutableStateFlow<NetworkType>>() {
        @Override
        public final MutableStateFlow<NetworkType> invoke() {
            return StateFlowKt.MutableStateFlow(NetworkType.Null.INSTANCE);
        }
    });

    private static final Lazy networkType = LazyKt.lazy(new Function0<Flow<? extends NetworkType>>() {
        @Override
        public final Flow<? extends NetworkType> invoke() {
            return FlowKt.distinctUntilChanged(NetworkUtil.INSTANCE.get_networkType(), new Function2<NetworkType, NetworkType, Boolean>() {
                @Override
                public final Boolean invoke(NetworkType networkType2, NetworkType networkType3) {
                    Intrinsics.checkNotNullParameter(networkType2, "old");
                    Intrinsics.checkNotNullParameter(networkType3, "new");
                    return Boolean.valueOf(Intrinsics.areEqual(networkType2, networkType3));
                }
            });
        }
    });

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.data.util.NetworkUtil$updateNetworkType$1", f = "NetworkUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NetworkUtil.INSTANCE.checkConnect();
            return Unit.INSTANCE;
        }
    }

    private NetworkUtil() {
    }

    private final ConnectivityManager getConnectivityManager(Context context) {
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            return (ConnectivityManager) systemService;
        }
        return null;
    }

    private final List<String> getDefaultMacList() {
        return (List) defaultMacList.getValue();
    }

    @JvmStatic
    private static final InetAddress getLocalInetAddress() throws SocketException {
        InetAddress inetAddress;
        SocketException e;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            inetAddress = null;
            while (networkInterfaces.hasMoreElements()) {
                try {
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    if (networkInterfaceNextElement == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.NetworkInterface");
                    }
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (true) {
                        if (!inetAddresses.hasMoreElements()) {
                            break;
                        }
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        try {
                            if (!inetAddressNextElement.isLoopbackAddress()) {
                                String hostAddress = inetAddressNextElement.getHostAddress();
                                Intrinsics.checkNotNullExpressionValue(hostAddress, "ip.hostAddress");
                                if (!StringsKt.contains$default((CharSequence) hostAddress, (CharSequence) ":", false, 2, (Object) null)) {
                                    inetAddress = inetAddressNextElement;
                                    break;
                                }
                            }
                            inetAddress = (InetAddress) null;
                        } catch (SocketException e2) {
                            e = e2;
                            inetAddress = inetAddressNextElement;
                            e.printStackTrace();
                            return inetAddress;
                        }
                    }
                    if (inetAddress != null) {
                        break;
                    }
                } catch (SocketException e3) {
                    e = e3;
                }
            }
        } catch (SocketException e4) {
            inetAddress = null;
            e = e4;
        }
        return inetAddress;
    }

    @JvmStatic
    public static final String getLocalMacAddress() {
        try {
            return getMacAddress(NetworkInterface.getByName("eth0"));
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:02";
        }
    }

    @JvmStatic
    public static final String getLocalMacAddressFromIp() throws SocketException {
        try {
            byte[] hardwareAddress = NetworkInterface.getByInetAddress(getLocalInetAddress()).getHardwareAddress();
            StringBuffer stringBuffer = new StringBuffer();
            int length = hardwareAddress.length;
            for (int i = 0; i < length; i++) {
                if (i != 0) {
                    stringBuffer.append(':');
                }
                String hexString = Integer.toHexString((byte) (hardwareAddress[i] & (-1)));
                Intrinsics.checkNotNullExpressionValue(hexString, "toHexString((b[i] and 0xFF.toByte()).toInt())");
                if (hexString.length() == 1) {
                    hexString = '0' + hexString;
                }
                stringBuffer.append(hexString);
            }
            String string = stringBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            return upperCase;
        } catch (Exception unused) {
            return null;
        }
    }

    private final OkHttpClient getMOkHttpClient() {
        return (OkHttpClient) mOkHttpClient.getValue();
    }

    @JvmStatic
    private static final String getMacAddress() throws SocketException {
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            return getMacAddress(byName);
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:02";
        }
    }

    @JvmStatic
    private static final String getMacAddress(NetworkInterface networkInterface) {
        StringBuilder sb = new StringBuilder();
        if (networkInterface == null) {
            return "";
        }
        try {
            byte[] hardwareAddress = networkInterface.getHardwareAddress();
            Intrinsics.checkNotNullExpressionValue(hardwareAddress, "addr");
            for (byte b : hardwareAddress) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%02X:", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                sb.append(str);
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buf.toString()");
        return string;
    }

    @JvmStatic
    public static final NetworkType getNetworkType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConnectivityManager connectivityManager = INSTANCE.getConnectivityManager(context);
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        MyLog.i("[Lc]::Wifi", " 当前可用网络 activeInfo: " + activeNetworkInfo);
        return INSTANCE.updateNetworkType(NetworkType.INSTANCE.obtain(activeNetworkInfo), false);
    }

    @JvmStatic
    public static final String getWLANMacAddress(Function0<String> mdmPolicyBlocker) throws SocketException {
        Intrinsics.checkNotNullParameter(mdmPolicyBlocker, "mdmPolicyBlocker");
        String macAddress = getMacAddress();
        if (!isValidMac(macAddress)) {
            macAddress = getLocalMacAddressFromIp();
        }
        if (!isValidMac(macAddress)) {
            macAddress = mdmPolicyBlocker.invoke();
        }
        String str = macAddress;
        if (str == null || str.length() == 0) {
            macAddress = "";
        }
        return !isValidMac(macAddress) ? "" : macAddress;
    }

    private final WifiManager getWifiManager(Context context) {
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        if (systemService instanceof WifiManager) {
            return (WifiManager) systemService;
        }
        return null;
    }

    private final MutableStateFlow<NetworkType> get_networkType() {
        return (MutableStateFlow) _networkType.getValue();
    }

    @JvmStatic
    public static final boolean isValidMac(String mac) {
        String str = mac;
        return ((str == null || str.length() == 0) || INSTANCE.getDefaultMacList().contains(mac)) ? false : true;
    }

    public final NetworkType checkConnect() {
        TraceHelper.beginSection("checkConnect");
        NetworkType value = get_networkType().getValue();
        try {
            Request requestBuild = new Request.Builder().url("http://www.zjxhedu.com/data/wifi.html").build();
            Intrinsics.checkNotNullExpressionValue(requestBuild, "Builder()\n              …\n                .build()");
            Response responseExecute = getMOkHttpClient().newCall(requestBuild).execute();
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                String str = strString;
                if (!(str == null || str.length() == 0) && StringsKt.contains$default((CharSequence) strString, (CharSequence) "连接成功！", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strString, (CharSequence) "浙江学海教育科技有限公司", false, 2, (Object) null)) {
                    value = value.copy();
                    value.setAuthState(true);
                    get_networkType().setValue(value);
                }
            }
            MyLog.i("[Lc]::", "网络是否认证: " + value);
        } catch (Throwable th) {
            MyLog.w("[Lc]::", "checkConnect exception!!", th);
        }
        TraceHelper.endSection("checkConnect");
        return get_networkType().getValue();
    }

    public final WifiInfo getConnectionInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            WifiManager wifiManager = getWifiManager(context);
            if (wifiManager != null) {
                return wifiManager.getConnectionInfo();
            }
            return null;
        } catch (Throwable unused) {
            return (WifiInfo) null;
        }
    }

    @Deprecated(message = "")
    public final NetworkInfo getNetworkInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConnectivityManager connectivityManager = getConnectivityManager(context);
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    public final Flow<NetworkType> getNetworkType() {
        return (Flow) networkType.getValue();
    }

    public final NetworkType refreshNetwork(Context context, boolean force) {
        Intrinsics.checkNotNullParameter(context, "context");
        return updateNetworkType(getNetworkType(context), force);
    }

    public final NetworkType updateNetworkType(NetworkType networkType2, boolean force) {
        Intrinsics.checkNotNullParameter(networkType2, "new");
        NetworkType value = get_networkType().getValue();
        if (force || !value.isSameNetworkType(networkType2)) {
            get_networkType().setValue(networkType2);
        } else {
            networkType2 = value;
        }
        if (networkType2.getIsAvailable() && !networkType2.getAuthState()) {
            ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(null));
        }
        return networkType2;
    }
}
