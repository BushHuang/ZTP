package com.xuehai.launcher.user.data;

import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.db.room.entities.Counting;
import com.xuehai.launcher.db.room.entities.DataVersion;
import com.xuehai.launcher.user.data.SignatureDataSource;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.io.FileInputStream;

public class SignatureLocalDataSource extends BaseLocalDataSource implements SignatureDataSource.Local {
    private static final String SIGNATURE_PATH = BaseApplication.INSTANCE.getInstance().getFilesDir().getAbsolutePath() + "/signature.ini";

    @Override
    public Counting getSignIgnoreCount() {
        Counting countingLoadCounting = countingDao().loadCounting("updateSignIgnoreCount");
        return countingLoadCounting == null ? new Counting("updateSignIgnoreCount", 0L) : countingLoadCounting;
    }

    @Override
    public long getSignIgnoreTipDate() {
        DataVersion version = dataVersionDao().getVersion("signIgnoreTipDate");
        if (version == null) {
            return 0L;
        }
        return version.getVersion();
    }

    @Override
    public SignatureInfo.SignatureStatus getSignatureStatus() {
        File file = new File(SIGNATURE_PATH);
        if (!file.exists()) {
            return SignatureInfo.SignatureStatus.NO_STATUS;
        }
        try {
            String string = FileUtil.readByBytes(new FileInputStream(file)).toString();
            return TextUtils.isEmpty(string) ? SignatureInfo.SignatureStatus.NO_STATUS : SignatureInfo.SignatureStatus.valueOf(string);
        } catch (Exception unused) {
            return SignatureInfo.SignatureStatus.NO_STATUS;
        }
    }

    @Override
    public void saveSignatureInfo(SignatureInfo signatureInfo) {
        saveSignatureStatus(signatureInfo.isDeviceReceipt() ? SignatureInfo.SignatureStatus.FINISH_SIGNATURE : signatureInfo.allowLoginUnReceipt() ? SignatureInfo.SignatureStatus.NEEDLESS_SIGNATURE : SignatureInfo.SignatureStatus.NOT_SIGNATURE);
    }

    @Override
    public void saveSignatureStatus(SignatureInfo.SignatureStatus signatureStatus) {
        FileUtil.writeToFile(SIGNATURE_PATH, signatureStatus.name());
    }

    @Override
    public void updateSignIgnoreCount(long j) {
        countingDao().updateCounting(new Counting("updateSignIgnoreCount", j));
    }

    @Override
    public void updateSignIgnoreTipDate(long j) {
        dataVersionDao().updateVersion(new DataVersion("signIgnoreTipDate", j));
    }
}
