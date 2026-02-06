package com.xuehai.launcher.common.config;

import com.xuehai.launcher.common.base.BaseApplication;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\nJ\u0006\u0010\u001b\u001a\u00020\nJ\u0006\u0010\u001c\u001a\u00020\nJ\u0006\u0010\u001d\u001a\u00020\nJ\u0010\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\nJ\u0006\u0010 \u001a\u00020\nJ\u0006\u0010!\u001a\u00020\nJ\u0006\u0010\"\u001a\u00020\u0017J\u0006\u0010#\u001a\u00020\nJ\u0006\u0010$\u001a\u00020\nJ\u0006\u0010%\u001a\u00020\nJ\b\u0010&\u001a\u00020'H\u0007J\b\u0010(\u001a\u00020'H\u0007J\u0006\u0010)\u001a\u00020'J\b\u0010*\u001a\u00020'H\u0007J\b\u0010+\u001a\u00020'H\u0007J\u0006\u0010,\u001a\u00020'J\u0006\u0010-\u001a\u00020'J\b\u0010.\u001a\u00020'H\u0007J\u0006\u0010/\u001a\u00020'J\u000e\u00100\u001a\u0002012\u0006\u0010\u001f\u001a\u00020\nR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0014\u0010\u0011¨\u00062"}, d2 = {"Lcom/xuehai/launcher/common/config/ClientConfig;", "", "()V", "appClientArgs", "Lcom/xuehai/launcher/common/config/AppClientArgs;", "getAppClientArgs", "()Lcom/xuehai/launcher/common/config/AppClientArgs;", "appClientArgs$delegate", "Lkotlin/Lazy;", "appCode", "", "getAppCode", "()Ljava/lang/String;", "appCode$delegate", "platformLevelApps", "", "getPlatformLevelApps", "()Ljava/util/Set;", "platformLevelApps$delegate", "specialLevelApps", "getSpecialLevelApps", "specialLevelApps$delegate", "autoLoginVersion", "", "getAppVersion", "getAppVersionCode", "getBuildEnvironmentName", "getClientName", "getClientType", "getLauncherShell", "getLauncherShowName", "mode", "getMdmPackageName", "getMdmShowName", "getMdmSupportCheckStatusVersion", "getPackageName", "getPlatformMode", "getPrefix", "is2B", "", "is2C", "isDebug", "isStu2B", "isStu2C", "isStudentClient", "isTV", "isTeacher2B", "isTeacherClient", "setPlatformMode", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClientConfig {
    public static final ClientConfig INSTANCE = new ClientConfig();

    private static final Lazy appClientArgs = LazyKt.lazy(new Function0<AppClientArgs>() {
        @Override
        public final AppClientArgs invoke() {
            return BaseApplication.INSTANCE.getInstance().getAppClientArgs();
        }
    });

    private static final Lazy appCode = LazyKt.lazy(new Function0<String>() {
        @Override
        public final String invoke() {
            return ClientConfig.INSTANCE.getAppClientArgs().getAppCode();
        }
    });

    private static final Lazy platformLevelApps = LazyKt.lazy(new Function0<Set<? extends String>>() {
        @Override
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{ClientConfig.INSTANCE.getPackageName(), "com.xh.zhitongyunstu", "com.xh.zhitongyuntch", "com.xuehai.xuehailauncher_tea", "com.xuehai.xuehailauncher", "com.xuehai.launcher", "com.xuehai.response_launcher_teacher", "com.xh.zhitongyuntv"});
        }
    });

    private static final Lazy specialLevelApps = LazyKt.lazy(new Function0<Set<? extends String>>() {
        @Override
        public final Set<? extends String> invoke() {
            return SetsKt.setOf("com.xuehai.settings");
        }
    });

    private ClientConfig() {
    }

    private final AppClientArgs getAppClientArgs() {
        return (AppClientArgs) appClientArgs.getValue();
    }

    public static String getLauncherShowName$default(ClientConfig clientConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return clientConfig.getLauncherShowName(str);
    }

    @JvmStatic
    public static final boolean is2B() {
        return INSTANCE.getAppClientArgs().is2B();
    }

    @JvmStatic
    public static final boolean is2C() {
        return INSTANCE.getAppClientArgs().is2C();
    }

    @JvmStatic
    public static final boolean isStu2B() {
        return INSTANCE.isStudentClient() && is2B();
    }

    @JvmStatic
    public static final boolean isStu2C() {
        return INSTANCE.isStudentClient() && is2C();
    }

    @JvmStatic
    public static final boolean isTeacher2B() {
        return INSTANCE.isTeacherClient() && is2B();
    }

    public final int autoLoginVersion() {
        return 1;
    }

    public final String getAppCode() {
        return (String) appCode.getValue();
    }

    public final String getAppVersion() {
        return getAppClientArgs().getVersionName();
    }

    public final int getAppVersionCode() {
        return (int) getAppClientArgs().getVersionCode();
    }

    public final String getBuildEnvironmentName() {
        return getAppClientArgs().getBuildEnvironment();
    }

    public final String getClientName() {
        return getAppClientArgs().getClientName();
    }

    public final String getClientType() {
        return getAppClientArgs().getFlavorClient();
    }

    public final String getLauncherShell() {
        return isStudentClient() ? "com.xuehai.xuehailauncher" : "com.xuehai.xuehailauncher_tea";
    }

    public final String getLauncherShowName(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return getAppClientArgs().getLauncherShowName();
    }

    public final String getMdmPackageName() {
        return getAppClientArgs().getMdmPackageName();
    }

    public final String getMdmShowName() {
        return getAppClientArgs().getMdmShowName();
    }

    public final int getMdmSupportCheckStatusVersion() {
        return 1010500;
    }

    public final String getPackageName() {
        return getAppClientArgs().getPackageName();
    }

    public final Set<String> getPlatformLevelApps() {
        return (Set) platformLevelApps.getValue();
    }

    public final String getPlatformMode() {
        return "XHde0af8969baa0250";
    }

    public final String getPrefix() {
        return "";
    }

    public final Set<String> getSpecialLevelApps() {
        return (Set) specialLevelApps.getValue();
    }

    public final boolean isDebug() {
        return getAppClientArgs().isDebug();
    }

    public final boolean isStudentClient() {
        return getAppClientArgs().isStudentClient();
    }

    public final boolean isTV() {
        return getAppClientArgs().isTV();
    }

    public final boolean isTeacherClient() {
        return getAppClientArgs().isTeacherClient();
    }

    public final void setPlatformMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
    }
}
