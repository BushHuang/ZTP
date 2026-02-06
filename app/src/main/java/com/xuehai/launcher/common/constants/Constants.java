package com.xuehai.launcher.common.constants;

import com.xuehai.service.ServerConfig;

public interface Constants {
    public static final String APP_GOOGLE_WEBVIEW = "com.google.android.webview";
    public static final String LAUNCHER_MDM_STU = "com.xuehai.launcher";
    public static final String LAUNCHER_MDM_TCH = "com.xuehai.response_launcher_teacher";
    public static final String LAUNCHER_SHELL_STU = "com.xuehai.xuehailauncher";
    public static final String LAUNCHER_SHELL_TEA = "com.xuehai.xuehailauncher_tea";
    public static final String LAUNCHER_STUDENT = "com.xh.zhitongyunstu";
    public static final String LAUNCHER_TEACHER = "com.xh.zhitongyuntch";
    public static final String LAUNCHER_TV = "com.xh.zhitongyuntv";
    public static final String XH_SETTINGS = "com.xuehai.settings";

    public interface Default {
        public static final String DATABASE_NAME = "xh_launcher.db";
        public static final String HTTP_BIG_DATA_URL = "https://trackdata.yunzuoye.net";
        public static final String LAUNCHER_INI_NAME = "launcher.ini";
        public static final String MICRO_URL = "https://ms.yunzuoye.net";
        public static final String[] URL_ARRAY = {"https://ztp.yunzuoye.net"};
    }

    public interface ServerType {
        public static final String BIG_DATA = "DA010001";
        public static final String LAUNCHER = "SA106003";
        public static final String LOG_SERVER_KIBANA = "DA301005";
        public static final String MICRO_SERVER = "SB101001";
        public static final String PUSH_MESSAGE = "SB107001";
        public static final String FILE_BOX = ServerConfig.getConfig().boxFileServiceConfig().getServiceType();
        public static final String CONTROL = ServerConfig.getConfig().controlServiceConfig().getServiceType();
        public static final String PLATFORM_SERVICE_TYPE = ServerConfig.getConfig().platformServiceConfig().getServiceType();
    }
}
