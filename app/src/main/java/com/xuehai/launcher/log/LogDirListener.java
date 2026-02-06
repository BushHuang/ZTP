package com.xuehai.launcher.log;

import android.os.FileObserver;
import com.xh.xhcore.common.statistic.ConstStatistics;
import java.io.File;

public class LogDirListener extends FileObserver {
    private final String observerDir;
    private UploadFace uploadFace;

    public interface UploadFace {
        void uploadToKibana(File file);
    }

    public LogDirListener(String str) {
        this(str, null);
    }

    public LogDirListener(String str, UploadFace uploadFace) {
        super(str);
        this.observerDir = str;
        setUploadFace(uploadFace);
    }

    @Override
    public void onEvent(int i, String str) {
        if ((i & 4095) != 8) {
            return;
        }
        File file = new File(this.observerDir + File.separator + str);
        if (!file.exists() || this.uploadFace == null || ConstStatistics.isFile(file.getAbsolutePath())) {
            return;
        }
        this.uploadFace.uploadToKibana(file);
    }

    public void setUploadFace(UploadFace uploadFace) {
        this.uploadFace = uploadFace;
    }
}
