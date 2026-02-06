package com.xuehai.launcher.data.cache;

import android.text.TextUtils;
import com.xh.xhcore.common.http.XHMicroServer;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.constants.Constants;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.NetworkLineConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010\u0019\u001a\u00020\bH\u0003J\b\u0010\u001a\u001a\u0004\u0018\u00010\bJ\b\u0010\u001b\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u001c\u001a\u00020\bJ\b\u0010\u001d\u001a\u0004\u0018\u00010\bJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001fH\u0007¢\u0006\u0002\u0010 J\b\u0010!\u001a\u0004\u0018\u00010\bJ\u0012\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\b\u0010#\u001a\u00020\bH\u0007J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0007J\b\u0010%\u001a\u00020\u0016H\u0007R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0002R,\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/data/cache/UrlCache;", "", "()V", "errorSet", "Ljava/util/HashSet;", "", "getErrorSet$annotations", "value", "", "httpUrl", "getHttpUrl$annotations", "getHttpUrl", "()Ljava/lang/String;", "setHttpUrl", "(Ljava/lang/String;)V", "position", "getPosition$annotations", "getPosition", "()I", "setPosition", "(I)V", "checkLauncherUrlChange", "", "getAddressList", "", "serverType", "getBigDataUrl", "getControlUrl", "getFullLinkUrl", "getKibanaServerUrl", "getMicroServerArray", "", "()[Ljava/lang/String;", "getPushUrl", "getServerUrl", "nextHttpUrl", "errorCode", "reset", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UrlCache {
    private static final HashSet<Integer> errorSet;
    private static String httpUrl;
    public static final UrlCache INSTANCE = new UrlCache();
    private static int position = -1;

    static {
        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(107000006);
        hashSet.add(107001012);
        hashSet.add(107004001);
        errorSet = hashSet;
        httpUrl = "";
    }

    private UrlCache() {
    }

    @JvmStatic
    public static final void checkLauncherUrlChange() {
        if (getAddressList("SA106003").size() >= 0) {
            reset();
        }
    }

    @JvmStatic
    private static final List<String> getAddressList(String serverType) {
        List<Account.MicroAddressDTO> microAddressDTOList;
        ArrayList arrayList = new ArrayList();
        if (NetworkLineConfig.INSTANCE.isRemoteUrlEnable() && (microAddressDTOList = SessionData.reloadAccountInfo().getMicroAddressDTOList()) != null && (!microAddressDTOList.isEmpty())) {
            Iterator<Account.MicroAddressDTO> it = microAddressDTOList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Account.MicroAddressDTO next = it.next();
                if (Intrinsics.areEqual(serverType, next.getServerType())) {
                    List<String> microAddresses = next.getMicroAddresses();
                    if (microAddresses != null && (!microAddresses.isEmpty())) {
                        for (String str : microAddresses) {
                            StringBuilder sb = new StringBuilder();
                            String protocol = next.getProtocol();
                            Intrinsics.checkNotNullExpressionValue(protocol, "microAddress.protocol");
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                            String lowerCase = protocol.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                            sb.append(lowerCase);
                            sb.append("://");
                            sb.append(str);
                            arrayList.add(sb.toString());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    private static void getErrorSet$annotations() {
    }

    public static final synchronized String getHttpUrl() {
        if (TextUtils.isEmpty(httpUrl)) {
            nextHttpUrl();
        }
        return httpUrl;
    }

    @JvmStatic
    public static void getHttpUrl$annotations() {
    }

    @JvmStatic
    public static final String[] getMicroServerArray() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = getAddressList("SB101001").iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()) + "/api/v1/pub/microServer/");
        }
        ArrayList arrayList2 = arrayList;
        CollectionsKt.addAll(arrayList2, Configuration.microServerRestfulArray());
        Object[] array = arrayList2.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final int getPosition() {
        return position;
    }

    @JvmStatic
    public static void getPosition$annotations() {
    }

    private final String getServerUrl(String serverType) {
        String actualIp = XHMicroServer.getInstance().getActualIp(serverType);
        return TextUtils.isEmpty(actualIp) ? BaseApplication.INSTANCE.getInstance().getServerTypeMap().get(serverType) : actualIp;
    }

    @JvmStatic
    public static final String nextHttpUrl() {
        position++;
        List<String> addressList = getAddressList("SA106003");
        String[] httpUrlArray = Configuration.getHttpUrlArray();
        Intrinsics.checkNotNullExpressionValue(httpUrlArray, "httpUrlArray");
        List listPlus = CollectionsKt.plus((Collection) addressList, (Object[]) httpUrlArray);
        if (position >= listPlus.size()) {
            position = 0;
        }
        Object obj = listPlus.get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "httpList[position]");
        setHttpUrl((String) obj);
        return getHttpUrl();
    }

    @JvmStatic
    public static final void nextHttpUrl(int errorCode) {
        if (errorSet.contains(Integer.valueOf(errorCode))) {
            nextHttpUrl();
        }
    }

    @JvmStatic
    public static final void reset() {
        setHttpUrl("");
    }

    public static final synchronized void setHttpUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        if (TextUtils.isEmpty(str)) {
            MyLog.i("[Lc]::Debug", "将URL初始化");
            position = -1;
        } else {
            MyLog.i("[Lc]::Debug", "切换到URL : " + str);
        }
        httpUrl = str;
    }

    public static final void setPosition(int i) {
        position = i;
    }

    public final String getBigDataUrl() {
        return getServerUrl("DA010001");
    }

    public final String getControlUrl() {
        String str = Constants.ServerType.CONTROL;
        Intrinsics.checkNotNullExpressionValue(str, "CONTROL");
        return getServerUrl(str);
    }

    public final String getFullLinkUrl() {
        return "https://xhdata.yunzuoye.net";
    }

    public final String getKibanaServerUrl() {
        return getServerUrl("DA301005");
    }

    public final String getPushUrl() {
        return getServerUrl("SB107001");
    }
}
