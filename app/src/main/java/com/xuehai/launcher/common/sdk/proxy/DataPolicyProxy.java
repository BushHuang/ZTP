package com.xuehai.launcher.common.sdk.proxy;

import android.os.ParcelFileDescriptor;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\nJ \u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/DataPolicyProxy;", "", "proxy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getProxy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "copyData", "", "filePath", "", "inputPathSuffix", "outputPathSuffix", "readFileFromData", "Landroid/os/ParcelFileDescriptor;", "readWithTimeout", "", "inputStream", "Ljava/io/InputStream;", "timeoutMillis", "", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DataPolicyProxy {
    public static final String TAG = "DataPolicyProxy";
    private final LocalMdmInterface proxy;

    public DataPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "proxy");
        this.proxy = localMdmInterface;
    }

    private final void readWithTimeout(String filePath, InputStream inputStream, long timeoutMillis) throws Throwable {
        FileOutputStream fileOutputStream;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis() + timeoutMillis;
        FileOutputStream fileOutputStream2 = null;
        try {
            FileUtil.createFileNotExists(filePath);
            fileOutputStream = new FileOutputStream(filePath);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[4096];
            while (System.currentTimeMillis() < jCurrentTimeMillis && (i = inputStream.read(bArr)) != -1) {
                fileOutputStream.write(bArr, 0, i);
            }
            fileOutputStream.flush();
            inputStream.close();
            fileOutputStream.close();
        } catch (Exception unused2) {
            fileOutputStream2 = fileOutputStream;
            inputStream.close();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            inputStream.close();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
    }

    public final boolean copyData(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return copyData(filePath, filePath);
    }

    public final boolean copyData(String inputPathSuffix, String outputPathSuffix) {
        Intrinsics.checkNotNullParameter(inputPathSuffix, "inputPathSuffix");
        Intrinsics.checkNotNullParameter(outputPathSuffix, "outputPathSuffix");
        try {
            String str = ActivityUtil.getPrivateDir(BaseApplication.INSTANCE.getInstance()) + '/' + outputPathSuffix;
            String str2 = str + "_temp";
            ParcelFileDescriptor fileFromData = PolicyManager.getDataPolicyProxy().readFileFromData(inputPathSuffix);
            if (fileFromData == null) {
                return false;
            }
            readWithTimeout(str2, new ParcelFileDescriptor.AutoCloseInputStream(fileFromData), 60000L);
            fileFromData.close();
            File file = new File(str2);
            if (!file.exists()) {
                MyLog.i("DataPolicyProxy", "数据拷贝结果失败 , 地址是" + inputPathSuffix);
                return false;
            }
            if (file.length() == 0) {
                MyLog.i("DataPolicyProxy", "无原数据 , 地址是" + inputPathSuffix);
                file.delete();
                return true;
            }
            boolean zRenameTo = file.renameTo(new File(str));
            MyLog.i("DataPolicyProxy", "移动拷贝信息,结果是" + zRenameTo + " , 地址是" + inputPathSuffix);
            return zRenameTo;
        } catch (Throwable th) {
            MyLog.e("DataPolicyProxy", "数据拷贝错误：" + th.getMessage());
            return false;
        }
    }

    public final LocalMdmInterface getProxy() {
        return this.proxy;
    }

    public final ParcelFileDescriptor readFileFromData(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            return this.proxy.readFileFromData(filePath);
        } catch (Throwable th) {
            MdmLog.e("DataPolicyProxy", "获取MDM数据 发生异常:", th);
            return (ParcelFileDescriptor) null;
        }
    }
}
