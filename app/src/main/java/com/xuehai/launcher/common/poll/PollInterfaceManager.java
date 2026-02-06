package com.xuehai.launcher.common.poll;

import com.xuehai.launcher.common.http.RequestHelper;
import com.xuehai.launcher.component.MyLog;
import java.util.EnumMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0005H\u0007J\u0006\u0010\u0012\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0007R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/common/poll/PollInterfaceManager;", "", "()V", "interfaceInfos", "Ljava/util/EnumMap;", "Lcom/xuehai/launcher/common/poll/PollInterfaceManager$InterfaceName;", "Lcom/xuehai/launcher/common/poll/PollInterfaceErrorInfo;", "listener", "Lcom/xuehai/launcher/common/http/RequestHelper$ErrorResponseListener;", "tokenValidStatus", "", "globalIntercept", "isIntercept", "interfaceName", "queryInterfaceInfo", "requestFail", "", "requestSuccess", "resetErrorInfos", "setTokenValidStatus", "InterfaceName", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PollInterfaceManager {
    public static final PollInterfaceManager INSTANCE = new PollInterfaceManager();
    private static final EnumMap<InterfaceName, PollInterfaceErrorInfo> interfaceInfos;
    private static final RequestHelper.ErrorResponseListener listener;
    private static boolean tokenValidStatus;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/common/poll/PollInterfaceManager$InterfaceName;", "", "pollErrorStrategy", "Lcom/xuehai/launcher/common/poll/PollErrorStrategy;", "(Ljava/lang/String;ILcom/xuehai/launcher/common/poll/PollErrorStrategy;)V", "getPollErrorStrategy", "()Lcom/xuehai/launcher/common/poll/PollErrorStrategy;", "RESOURCE_UPDATE", "ERROR_UPLOAD", "BURY_UPLOAD", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum InterfaceName {
        RESOURCE_UPDATE(new DefaultPollErrorStrategy()),
        ERROR_UPLOAD(new ConcurrentPollErrorStrategy()),
        BURY_UPLOAD(new ConcurrentPollErrorStrategy());

        private final PollErrorStrategy pollErrorStrategy;

        InterfaceName(PollErrorStrategy pollErrorStrategy) {
            this.pollErrorStrategy = pollErrorStrategy;
        }

        public final PollErrorStrategy getPollErrorStrategy() {
            return this.pollErrorStrategy;
        }
    }

    static {
        $$Lambda$PollInterfaceManager$WkudQZkmbT0IThcFPyQXJ7l7tB4 __lambda_pollinterfacemanager_wkudqzkmbt0ithcfpyqxj7l7tb4 = new RequestHelper.ErrorResponseListener() {
            @Override
            public final void onTokenFailure() {
                PollInterfaceManager.tokenValidStatus = false;
            }
        };
        RequestHelper.addErrorResponseListener(__lambda_pollinterfacemanager_wkudqzkmbt0ithcfpyqxj7l7tb4);
        listener = __lambda_pollinterfacemanager_wkudqzkmbt0ithcfpyqxj7l7tb4;
        interfaceInfos = new EnumMap<>(InterfaceName.class);
        tokenValidStatus = true;
    }

    private PollInterfaceManager() {
    }

    private final boolean globalIntercept() {
        return !tokenValidStatus;
    }

    @JvmStatic
    public static final boolean isIntercept(InterfaceName interfaceName) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        if (INSTANCE.globalIntercept()) {
            MyLog.d("[Lc]::Http", "token失效，全局拦截");
            return true;
        }
        PollInterfaceErrorInfo pollInterfaceErrorInfo = interfaceInfos.get(interfaceName);
        if (pollInterfaceErrorInfo == null) {
            return false;
        }
        boolean zOnIntercept = interfaceName.getPollErrorStrategy().onIntercept(pollInterfaceErrorInfo);
        if (zOnIntercept) {
            MyLog.d("[Lc]::Http", "拦截该请求：请求名 = " + interfaceName.name() + ",接口错误信息 = " + pollInterfaceErrorInfo);
        }
        return zOnIntercept;
    }

    @JvmStatic
    public static final void requestFail(InterfaceName interfaceName) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        PollInterfaceErrorInfo pollInterfaceErrorInfo = interfaceInfos.get(interfaceName);
        if (pollInterfaceErrorInfo == null) {
            pollInterfaceErrorInfo = new PollInterfaceErrorInfo(0, 0L, 3, null);
        }
        interfaceName.getPollErrorStrategy().onError(pollInterfaceErrorInfo);
        interfaceInfos.put((EnumMap<InterfaceName, PollInterfaceErrorInfo>) interfaceName, (InterfaceName) pollInterfaceErrorInfo);
    }

    @JvmStatic
    public static final void requestSuccess(InterfaceName interfaceName) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        PollInterfaceErrorInfo pollInterfaceErrorInfo = interfaceInfos.get(interfaceName);
        if (pollInterfaceErrorInfo == null) {
            pollInterfaceErrorInfo = new PollInterfaceErrorInfo(0, 0L, 3, null);
        }
        interfaceName.getPollErrorStrategy().onSuccess(pollInterfaceErrorInfo);
        interfaceInfos.put((EnumMap<InterfaceName, PollInterfaceErrorInfo>) interfaceName, (InterfaceName) pollInterfaceErrorInfo);
    }

    @JvmStatic
    public static final void setTokenValidStatus(boolean tokenValidStatus2) {
        tokenValidStatus = tokenValidStatus2;
    }

    public final PollInterfaceErrorInfo queryInterfaceInfo(InterfaceName interfaceName) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        return interfaceInfos.get(interfaceName);
    }

    public final void resetErrorInfos() {
        interfaceInfos.clear();
    }
}
