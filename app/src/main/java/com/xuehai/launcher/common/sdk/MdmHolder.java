package com.xuehai.launcher.common.sdk;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.sdk.proxy.AidlConnectionStatus;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.system.mdm.MdmAidlInterface;
import com.xuehai.system.mdm.MdmServiceManager;
import com.zaze.utils.FileUtil;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0010H\u0007J\u0006\u0010\u0017\u001a\u00020\u0015J\b\u0010\u0018\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/common/sdk/MdmHolder;", "", "()V", "TAG", "", "mAidlConnectionStatus", "Lcom/xuehai/launcher/common/sdk/proxy/AidlConnectionStatus;", "getMAidlConnectionStatus", "()Lcom/xuehai/launcher/common/sdk/proxy/AidlConnectionStatus;", "mServiceToken", "Lcom/xuehai/system/mdm/MdmServiceManager$ServiceToken;", "serviceConnection", "Landroid/content/ServiceConnection;", "tryLock", "Ljava/nio/channels/FileLock;", "createFileLock", "", "lockPath", "getMdmService", "Lcom/xuehai/system/mdm/MdmAidlInterface;", "isMdmServiceAlive", "", "registerMdm", "testBinderLink", "unBindMdm", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MdmHolder {
    private static MdmServiceManager.ServiceToken mServiceToken;
    private static FileLock tryLock;
    public static final MdmHolder INSTANCE = new MdmHolder();
    private static final AidlConnectionStatus mAidlConnectionStatus = new AidlConnectionStatus(5000);
    private static final String TAG = "[Lc]::MDM::";
    private static final ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            MyLog.d(MdmHolder.TAG, "MDM连接成功：" + name);
            MdmHolder.INSTANCE.getMAidlConnectionStatus().connectionSuccess();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            MyLog.e(MdmHolder.TAG, "MDM断开：" + name);
            MdmHolder.registerMdm();
        }
    };

    private MdmHolder() {
    }

    private final void createFileLock(String lockPath) {
        try {
            FileUtil.createFileNotExists(lockPath);
            tryLock = new FileOutputStream(lockPath).getChannel().tryLock();
            MyLog.d(TAG, "尝试进行文件锁" + tryLock);
        } catch (Throwable th) {
            MyLog.w(TAG, "尝试进行文件锁失败", th);
        }
    }

    @JvmStatic
    public static final void registerMdm() {
        if (INSTANCE.testBinderLink()) {
            MyLog.d(TAG, "测试MDM正常，无需重新绑定");
            return;
        }
        if (mAidlConnectionStatus.isConnecting()) {
            return;
        }
        INSTANCE.unBindMdm();
        MyLog.i(TAG, "MDM绑定");
        Intent intent = new Intent();
        if (BaseApplication.INSTANCE.getInstance().isMainProcess()) {
            String str = FilePath.KEEP_DIR + "/launcherLock.txt";
            INSTANCE.createFileLock(str);
            intent.putExtra("lockPath", str);
            intent.putExtra("emptyActivityAction", "com.xh.zhitongyun.empty");
            intent.putExtra("package_name", BaseApplication.INSTANCE.getInstance().getPackageName());
        }
        MdmServiceManager.ServiceToken serviceTokenBindService = MdmServiceManager.bindService(BaseApplication.INSTANCE.getInstance(), intent, serviceConnection, 1);
        mServiceToken = serviceTokenBindService;
        if (serviceTokenBindService.isValid()) {
            MdmLog.i(TAG, "MDM AIDL 连接成功 " + mServiceToken);
            mAidlConnectionStatus.connectionStart();
            return;
        }
        mAidlConnectionStatus.setMCurrentStatus(3);
        MdmLog.w(TAG, "MDM AIDL 连接失败 " + mServiceToken);
    }

    private final void unBindMdm() {
        if (mServiceToken != null) {
            MyLog.i(TAG, "MDM解绑 : " + mServiceToken);
            MdmServiceManager.unbindService(mServiceToken);
            mServiceToken = null;
        }
        mAidlConnectionStatus.setMCurrentStatus(0);
    }

    public final AidlConnectionStatus getMAidlConnectionStatus() {
        return mAidlConnectionStatus;
    }

    public final MdmAidlInterface getMdmService() {
        MdmServiceManager.ServiceBinder serviceBinder;
        MdmServiceManager.ServiceToken serviceToken = mServiceToken;
        if (serviceToken == null || (serviceBinder = serviceToken.getServiceBinder()) == null) {
            return null;
        }
        return serviceBinder.getSdkServer();
    }

    public final boolean isMdmServiceAlive() {
        return getMdmService() != null;
    }

    public final boolean testBinderLink() {
        try {
            MdmAidlInterface mdmService = getMdmService();
            return (mdmService != null ? mdmService.getSerialNumber() : null) != null;
        } catch (Throwable unused) {
            return false;
        }
    }
}
