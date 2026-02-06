package com.xuehai.launcher.common.config;

import android.content.Context;
import com.xuehai.launcher.common.constants.Constants;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.SharePreferencesUtil;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010+\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007J\u0012\u0010-\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007J\u0010\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u000200H\u0007J\b\u00101\u001a\u000202H\u0007J\b\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u000204H\u0007J\b\u00106\u001a\u000204H\u0002J\b\u00107\u001a\u000204H\u0002J\b\u00108\u001a\u000204H\u0002J\u0013\u00109\u001a\b\u0012\u0004\u0012\u00020\t0\u001aH\u0007¢\u0006\u0002\u0010\u001fJ\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\u001aH\u0007¢\u0006\u0002\u0010\u001fJ\b\u0010;\u001a\u00020\tH\u0007J\u0010\u0010<\u001a\u0002042\u0006\u0010=\u001a\u00020\tH\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R,\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR,\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR*\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00048F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019Rz\u0010\u001c\u001a(\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\t0\t \u001b*\u0014\u0012\u000e\b\u0001\u0012\n \u001b*\u0004\u0018\u00010\t0\t\u0018\u00010\u001a0\u001a2,\u0010\b\u001a(\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\t0\t \u001b*\u0014\u0012\u000e\b\u0001\u0012\n \u001b*\u0004\u0018\u00010\t0\t\u0018\u00010\u001a0\u001a8\u0006@FX\u0087\u000e¢\u0006\u0016\n\u0002\u0010\"\u0012\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R,\u0010#\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u000fR,\u0010'\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000f¨\u0006>"}, d2 = {"Lcom/xuehai/launcher/common/config/Configuration;", "", "()V", "ENVIRONMENT_DEVELOP", "", "ENVIRONMENT_PRE_RELEASE", "ENVIRONMENT_PRODUCTION", "ENVIRONMENT_TEST", "value", "", "bigDataUrl", "getBigDataUrl$annotations", "getBigDataUrl", "()Ljava/lang/String;", "setBigDataUrl", "(Ljava/lang/String;)V", "databaseName", "getDatabaseName$annotations", "getDatabaseName", "setDatabaseName", "environmentMode", "getEnvironmentMode$annotations", "getEnvironmentMode", "()I", "setEnvironmentMode", "(I)V", "", "kotlin.jvm.PlatformType", "httpUrlArray", "getHttpUrlArray$annotations", "getHttpUrlArray", "()[Ljava/lang/String;", "setHttpUrlArray", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "launcherIniName", "getLauncherIniName$annotations", "getLauncherIniName", "setLauncherIniName", "microUrl", "getMicroUrl$annotations", "getMicroUrl", "setMicroUrl", "getEnvironmentDesc", "environment", "getEnvironmentDirName", "getLauncherInPath", "context", "Landroid/content/Context;", "isProduction", "", "loadDevelopEnvironment", "", "loadEnvironment", "loadPreReleaseEnvironment", "loadProductionEnvironment", "loadTestEnvironment", "microServerArray", "microServerRestfulArray", "microService", "showTip", "message", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Configuration {
    public static final int ENVIRONMENT_DEVELOP = 3;
    public static final int ENVIRONMENT_PRE_RELEASE = 4;
    public static final int ENVIRONMENT_PRODUCTION = 1;
    public static final int ENVIRONMENT_TEST = 2;
    public static final Configuration INSTANCE = new Configuration();
    private static String databaseName = "xh_launcher.db";
    private static String bigDataUrl = "https://trackdata.yunzuoye.net";
    private static String launcherIniName = "launcher.ini";
    private static String microUrl = "https://ms.yunzuoye.net";
    private static String[] httpUrlArray = Constants.Default.URL_ARRAY;

    private Configuration() {
    }

    public static final String getBigDataUrl() {
        return bigDataUrl;
    }

    @JvmStatic
    public static void getBigDataUrl$annotations() {
    }

    public static final String getDatabaseName() {
        return databaseName;
    }

    @JvmStatic
    public static void getDatabaseName$annotations() {
    }

    @JvmStatic
    public static final String getEnvironmentDesc(int environment) {
        return environment == 1 ? "生产环境" : environment == 4 ? "预发环境" : environment == 2 ? "测试环境" : environment == 3 ? "开发环境" : "??";
    }

    public static String getEnvironmentDesc$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = getEnvironmentMode();
        }
        return getEnvironmentDesc(i);
    }

    @JvmStatic
    public static final String getEnvironmentDirName(int environment) {
        return environment == 4 ? "pre" : environment == 2 ? "test" : environment == 3 ? "dev" : "production";
    }

    public static String getEnvironmentDirName$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = getEnvironmentMode();
        }
        return getEnvironmentDirName(i);
    }

    public static final int getEnvironmentMode() {
        Object obj = SharePreferencesUtil.get("environmentMode", 1);
        Intrinsics.checkNotNullExpressionValue(obj, "get(\n            \"enviro…MENT_PRODUCTION\n        )");
        return ((Number) obj).intValue();
    }

    @JvmStatic
    public static void getEnvironmentMode$annotations() {
    }

    public static final String[] getHttpUrlArray() {
        return httpUrlArray;
    }

    @JvmStatic
    public static void getHttpUrlArray$annotations() {
    }

    @JvmStatic
    public static final String getLauncherInPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getFilesDir().getAbsolutePath() + '/' + launcherIniName;
    }

    public static final String getLauncherIniName() {
        return launcherIniName;
    }

    @JvmStatic
    public static void getLauncherIniName$annotations() {
    }

    public static final String getMicroUrl() {
        return microUrl;
    }

    @JvmStatic
    public static void getMicroUrl$annotations() {
    }

    @JvmStatic
    public static final boolean isProduction() {
        return getEnvironmentMode() == 1;
    }

    private final void loadDevelopEnvironment() {
        setHttpUrlArray(new String[]{"http://zty.xh.com"});
        setBigDataUrl("http://192.168.5.79:6803");
        setDatabaseName("xh_launcher_develop.db");
        setLauncherIniName("launcher_develop.ini");
        setMicroUrl("http://192.168.5.61:7101");
    }

    @JvmStatic
    public static final void loadEnvironment() {
        int environmentMode = getEnvironmentMode();
        if (environmentMode == 1) {
            showTip("加载正式环境");
            INSTANCE.loadProductionEnvironment();
            return;
        }
        if (environmentMode == 4) {
            showTip("加载预发环境");
            INSTANCE.loadPreReleaseEnvironment();
        } else if (environmentMode == 2) {
            showTip("加载测试环境");
            INSTANCE.loadTestEnvironment();
        } else if (environmentMode == 3) {
            showTip("加载开发环境");
            INSTANCE.loadDevelopEnvironment();
        }
    }

    private final void loadPreReleaseEnvironment() {
        setHttpUrlArray(new String[]{"http://ztp-staging.yunzuoye.net"});
        setMicroUrl("http://ms-staging.yunzuoye.net");
        setBigDataUrl("http://trackdata-staging.yunzuoye.net");
        setDatabaseName("xh_launcher_pre.db");
        setLauncherIniName("launcher_pre.ini");
    }

    private final void loadProductionEnvironment() {
        setHttpUrlArray(Constants.Default.URL_ARRAY);
        setBigDataUrl("https://trackdata.yunzuoye.net");
        setDatabaseName("xh_launcher.db");
        setLauncherIniName("launcher.ini");
        setMicroUrl("https://ms.yunzuoye.net");
    }

    private final void loadTestEnvironment() {
        setHttpUrlArray(new String[]{"http://ztp.xht.com"});
        setBigDataUrl("http://trackdata.xht.com");
        setDatabaseName("xh_launcher_test.db");
        setLauncherIniName("launcher_test.ini");
        setMicroUrl("http://ms.xht.com");
    }

    @JvmStatic
    public static final String[] microServerArray() {
        return new String[]{microService()};
    }

    @JvmStatic
    public static final String[] microServerRestfulArray() {
        return new String[]{microUrl + "/api/v1/pub/microServer/"};
    }

    @JvmStatic
    public static final String microService() {
        return microUrl + "/XhServerMg/GetXsList";
    }

    public static final void setBigDataUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        bigDataUrl = str;
        MyLog.d("[Lc]::Debug", "modify bigDataUrl : " + str);
    }

    public static final void setDatabaseName(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        databaseName = str;
        MyLog.d("[Lc]::Debug", "modify databaseName : " + str);
    }

    public static final void setEnvironmentMode(int i) {
        SharePreferencesUtil.put("environmentMode", Integer.valueOf(i));
    }

    public static final void setHttpUrlArray(String[] strArr) {
        httpUrlArray = strArr;
        StringBuilder sb = new StringBuilder();
        sb.append("modify httpUrlArray : ");
        Intrinsics.checkNotNullExpressionValue(strArr, "value");
        sb.append(ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        MyLog.d("[Lc]::Debug", sb.toString());
    }

    public static final void setLauncherIniName(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        launcherIniName = str;
        MyLog.d("[Lc]::Debug", "modify launcherIniName : " + str);
    }

    public static final void setMicroUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        microUrl = str;
        MyLog.d("[Lc]::Debug", "modify microServiceURL : " + str);
    }

    @JvmStatic
    private static final void showTip(String message) {
        MyLog.i("[Lc]::Debug", message);
    }
}
