package com.xh.response.libcommon.manager;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0006\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/manager/LibEnvironmentManager;", "", "()V", "ENVIRONMENT_DEVELOP", "", "ENVIRONMENT_PRODUCTION", "ENVIRONMENT_STAGING", "ENVIRONMENT_TEST", "<set-?>", "environment", "getEnvironment", "()Ljava/lang/String;", "getEnv", "initEnv", "", "isEnv", "", "env", "isProduction", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LibEnvironmentManager {
    public static final String ENVIRONMENT_DEVELOP = "DEV";
    public static final String ENVIRONMENT_PRODUCTION = "PRODUCTION";
    public static final String ENVIRONMENT_STAGING = "STAGING";
    public static final String ENVIRONMENT_TEST = "TEST";
    public static final LibEnvironmentManager INSTANCE = new LibEnvironmentManager();
    private static String environment = "PRODUCTION";

    private LibEnvironmentManager() {
    }

    private final boolean isEnv(String env) {
        return Intrinsics.areEqual(environment, env);
    }

    public final String getEnv() {
        return environment;
    }

    public final String getEnvironment() {
        return environment;
    }

    public final void initEnv(String environment2) {
        Intrinsics.checkNotNullParameter(environment2, "environment");
        environment = environment2;
    }

    public final boolean isProduction() {
        return isEnv("PRODUCTION");
    }
}
