package com.xh.module.taskrewardstu.utils;

import android.os.Handler;
import android.os.Message;

public class ViewHandler extends Handler {
    private static final String TAG = "ViewHandler";
    private static ViewHandler viewHandler;

    static class ViewHandlerMsg {
        Runnable runnable;
        volatile Object tag;

        ViewHandlerMsg() {
        }
    }

    public static void initViewHandler() {
        viewHandler = new ViewHandler();
    }

    public static void runOnMain(Runnable runnable) {
        viewHandler.post(runnable);
    }

    public static void runOnMain(Runnable runnable, Object obj) {
        ViewHandlerMsg viewHandlerMsg = new ViewHandlerMsg();
        viewHandlerMsg.runnable = runnable;
        viewHandlerMsg.tag = obj;
        Message messageObtain = Message.obtain();
        messageObtain.what = -100;
        messageObtain.obj = viewHandlerMsg;
        viewHandler.sendMessage(messageObtain);
    }

    public static void runOnMainDelayed(Runnable runnable, long j) {
        viewHandler.postDelayed(runnable, j);
    }

    @Override
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (message.obj != null && (message.obj instanceof ViewHandlerMsg)) {
            ViewHandlerMsg viewHandlerMsg = (ViewHandlerMsg) message.obj;
            if (viewHandlerMsg.tag == null || viewHandlerMsg.runnable == null) {
                return;
            }
            viewHandlerMsg.runnable.run();
        }
    }
}
