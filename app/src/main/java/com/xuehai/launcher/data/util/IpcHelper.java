package com.xuehai.launcher.data.util;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.ZStringUtil;

public class IpcHelper {
    public static final int BC_ASSIST = 2000001;
    public static final int BC_GETSTATUS = 2000002;
    public static final int BR_LOOP = 1000001;
    public static final String MESSAGE_KEY = "message_key";

    public static void sendAssistMessage(Messenger messenger, String str) throws RemoteException {
        if (messenger == null || str == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putString("message_key", str);
        messageObtain.setData(bundle);
        messageObtain.what = 2000001;
        sendIPC(messenger, messageObtain);
    }

    public static void sendGetSTatusMessage(Messenger messenger) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2000002;
        sendIPC(messenger, messageObtain);
    }

    public static void sendIPC(Messenger messenger, Message message) throws RemoteException {
        if (messenger != null) {
            try {
                MyLog.v("[Lc]::Debug", ZStringUtil.format("%s 发送IPC消息", Thread.currentThread().getName()));
                messenger.send(message);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public static void sendLoopMessage(Messenger messenger) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1000001;
        sendIPC(messenger, messageObtain);
    }

    public void replay(Messenger messenger, Messenger messenger2, Message message) throws RemoteException {
        message.replyTo = messenger;
        sendIPC(messenger2, message);
    }
}
