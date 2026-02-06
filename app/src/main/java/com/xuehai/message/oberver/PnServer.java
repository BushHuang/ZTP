package com.xuehai.message.oberver;

import android.content.Context;
import android.os.FileObserver;
import android.util.Log;
import com.xuehai.message.oberver.utils.Consts;
import com.xuehai.message.oberver.utils.Utils;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

public class PnServer {
    private static FileObserver fileObserver;
    private static final String filePath = Consts.PN_MESSAGE_STATUS_FILE;
    private static PnObserver pnObserver;

    static class LockThread extends Thread {
        LockThread() {
        }

        private FileLock lock() throws IOException {
            try {
                FileLock fileLockLock = new FileOutputStream(Consts.PN_MESSAGE_STATUS_LOCK).getChannel().lock();
                if (!fileLockLock.isValid()) {
                    return null;
                }
                Log.i("PnStatus[]", "LockThread lock " + Consts.PN_MESSAGE_STATUS_LOCK + " SUC!");
                return fileLockLock;
            } catch (Exception e) {
                Log.w("PnStatus[]", "LockThread lock " + Consts.PN_MESSAGE_STATUS_LOCK + " FAIL!", e);
                return null;
            }
        }

        @Override
        public void run() throws IOException {
            super.run();
            Log.i("PnStatus[]", "LockThread start");
            FileLock fileLockLock = lock();
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            PnServer.pnObserver.onPnStatusChanged(new PnStatus(false));
            Log.i("PnStatus[]", "LockThread end");
        }
    }

    public static PnStatus getCurrPnStatus(Context context) {
        if (Utils.pnServiceExist(context)) {
            return getPnStatus();
        }
        Log.i("PnStatus[]", "当前版本推送不支持状态变化监听, 默认return true");
        return new PnStatus(true);
    }

    private static PnStatus getPnStatus() {
        return PnStatus.obtainByJsonStr(Utils.readFile(filePath));
    }

    public static void startWatching(PnObserver pnObserver2) {
        pnObserver = pnObserver2;
        if (fileObserver != null) {
            Log.i("PnStatus[]", "watching...");
            return;
        }
        if (!Utils.recreateFile(filePath)) {
            Log.i("PnStatus[]", "start watch failed 创建文件失败！！");
            return;
        }
        FileObserver fileObserver2 = new FileObserver(filePath) {
            @Override
            public void onEvent(int i, String str) {
                int i2 = i & 4095;
                if (i2 == 8) {
                    PnServer.pnObserver.onPnStatusChanged(PnServer.getPnStatus());
                } else {
                    if (i2 != 1024) {
                        return;
                    }
                    Log.i("PnStatus[]", "onEvent: DELETE_SELF, 文件被删除，重新建立监听!!");
                    PnServer.fileObserver.stopWatching();
                    FileObserver unused = PnServer.fileObserver = null;
                    PnServer.startWatching(PnServer.pnObserver);
                }
            }
        };
        fileObserver = fileObserver2;
        fileObserver2.startWatching();
        Log.i("PnStatus[]", "start watch success！");
    }
}
