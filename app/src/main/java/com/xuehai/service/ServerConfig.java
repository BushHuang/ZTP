package com.xuehai.service;

public class ServerConfig {
    private static ServerConfig commonConfig = new ServerConfig();

    public static ServerConfig getConfig() {
        return commonConfig;
    }

    public static void setConfig(ServerConfig serverConfig) {
        commonConfig = serverConfig;
    }

    public ServiceConfig boxFileServiceConfig() {
        return new ServiceConfig("SB103013", getTimeout());
    }

    public ServiceConfig controlServiceConfig() {
        return new ServiceConfig("SB103015", getTimeout());
    }

    public long getTimeout() {
        return 3000L;
    }

    public ServiceConfig platformServiceConfig() {
        return new ServiceConfig("SA106003", getTimeout());
    }
}
