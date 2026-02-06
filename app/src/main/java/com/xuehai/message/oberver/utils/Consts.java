package com.xuehai.message.oberver.utils;

import android.os.Environment;

public class Consts {
    private static final String CONFIG_DIR = Environment.getExternalStorageDirectory() + "/xuehai/config/";
    public static final String PN_MESSAGE_STATUS_FILE = CONFIG_DIR + "/pn-message/status.txt";
    public static final String PN_MESSAGE_STATUS_LOCK = CONFIG_DIR + "/pn-message/status.lock";
    public static final String TAG = "PnStatus[]";
}
