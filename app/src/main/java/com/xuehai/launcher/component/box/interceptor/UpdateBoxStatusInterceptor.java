package com.xuehai.launcher.component.box.interceptor;

import android.content.Intent;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.box.BoxConnectStatus;
import com.xuehai.launcher.component.box.BoxManager;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.file.FileService;
import com.xuehai.service.file.dispatch.DispatchFileAddressLoader;
import com.xuehai.service.utils.ServiceUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/component/box/interceptor/UpdateBoxStatusInterceptor;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/service/file/FileService;", "Lcom/xuehai/service/ServiceStatus;", "()V", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UpdateBoxStatusInterceptor implements Interceptor<FileService, ServiceStatus> {
    @Override
    public ServiceStatus intercept(Interceptor.Chain<FileService, ServiceStatus> chain) throws Throwable {
        Intrinsics.checkNotNullParameter(chain, "chain");
        FileService fileServiceInput = chain.input();
        ServiceStatus serviceStatusProcess = chain.process(fileServiceInput);
        fileServiceInput.updateServiceStatus(serviceStatusProcess);
        String ssid = ServiceUtil.getSSID();
        Intrinsics.checkNotNullExpressionValue(ssid, "ssId");
        new BoxConnectStatus(ssid).updateStatus(serviceStatusProcess.isEnable());
        BoxManager.INSTANCE.calculateDelay(ssid);
        if (serviceStatusProcess.isEnable()) {
            MyLog.i("[Lc]::Box", "盒子可用，更新并共享检测后的URL和状态");
            ArrayList arrayList = new ArrayList();
            arrayList.add(serviceStatusProcess.getServiceAddress());
            new DispatchFileAddressLoader().updateServiceAddresses(0, serviceStatusProcess.getServerType(), arrayList);
            XhBaseApplication.mContext.sendBroadcast(new Intent("com.xuehai.service.box.refresh"));
        }
        return serviceStatusProcess;
    }
}
