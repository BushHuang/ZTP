package com.xuehai.service.log;

public class ServiceLog {
    private static final String TAG = "ServiceLog:";
    private static ServiceLogClient logClient = new ServiceLogClient();

    private static String buildTag(String str) {
        return "ServiceLog:" + str;
    }

    public static void d(String str, String str2) {
        logClient.d(buildTag(str), str2);
    }

    public static void e(String str, String str2) {
        logClient.e(buildTag(str), str2);
    }

    public static void e(String str, String str2, Throwable th) {
        logClient.e(buildTag(str), str2, th);
    }

    public static ServiceLogClient getLogClient() {
        return logClient;
    }

    public static void i(String str, String str2) {
        logClient.i(buildTag(str), str2);
    }

    public static void setLogClient(ServiceLogClient serviceLogClient) {
        logClient = serviceLogClient;
    }

    public static void v(String str, String str2) {
        logClient.v(buildTag(str), str2);
    }

    public static void w(String str, String str2) {
        logClient.w(buildTag(str), str2);
    }

    public static void w(String str, String str2, Throwable th) {
        logClient.w(buildTag(str), str2, th);
    }
}
