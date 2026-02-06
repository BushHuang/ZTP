package com.xuehai.launcher.component.box.interceptor;

import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.file.FileService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\t\u001a\u00020\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000bH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/component/box/interceptor/RealCheckBoxInterceptor;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/service/file/FileService;", "Lcom/xuehai/service/ServiceStatus;", "classId", "", "(I)V", "getClassId", "()I", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RealCheckBoxInterceptor implements Interceptor<FileService, ServiceStatus> {
    private final int classId;

    public RealCheckBoxInterceptor(int i) {
        this.classId = i;
    }

    public final int getClassId() {
        return this.classId;
    }

    @Override
    public ServiceStatus intercept(Interceptor.Chain<FileService, ServiceStatus> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        ServiceStatus serviceStatusSyncCheckStatus = chain.input().syncCheckStatus(this.classId);
        Intrinsics.checkNotNullExpressionValue(serviceStatusSyncCheckStatus, "chain.input().syncCheckStatus(classId)");
        return serviceStatusSyncCheckStatus;
    }
}
