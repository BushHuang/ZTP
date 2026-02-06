package com.xuehai.launcher.component.box.interceptor;

import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.file.FileService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/component/box/interceptor/BeforeCheckBoxInterceptor;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/service/file/FileService;", "Lcom/xuehai/service/ServiceStatus;", "()V", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BeforeCheckBoxInterceptor implements Interceptor<FileService, ServiceStatus> {
    @Override
    public ServiceStatus intercept(Interceptor.Chain<FileService, ServiceStatus> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        FileService fileServiceInput = chain.input();
        NetworkType networkType = SessionData.INSTANCE.getNetworkType();
        MyLog.i("[Lc]::Box", "---------- 开始检测盒子服务...");
        ServiceStatus message = networkType instanceof NetworkType.Null ? new ServiceStatus(fileServiceInput.getServiceType()).setEnable(false).setMessage("网络未连接!!!") : (!(networkType instanceof NetworkType.Wifi) || networkType.getIsAvailable()) ? chain.process(fileServiceInput) : new ServiceStatus(fileServiceInput.getServiceType()).setEnable(false).setMessage("当前Wifi不可用!!!");
        MyLog.i("[Lc]::Box", "---------- 检测盒子服务完成, 当前盒子状态: " + message.isEnable() + " >> " + message.getMessage());
        Intrinsics.checkNotNullExpressionValue(message, "when {\n            netwo…e >> $message\")\n        }");
        return message;
    }
}
