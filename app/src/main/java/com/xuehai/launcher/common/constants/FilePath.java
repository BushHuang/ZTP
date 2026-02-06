package com.xuehai.launcher.common.constants;

import com.zaze.utils.FileUtil;

public interface FilePath {
    public static final String ASSET_DIR = "file:///android_asset";
    public static final String BASE_PATH = FileUtil.getSDCardRoot() + "/xuehai";
    public static final String DOWNLOAD_DIR = BASE_PATH + "/download";
    public static final String DOWNLOAD_APP_DIR = DOWNLOAD_DIR + "/app";
    public static final String DOWNLOAD_CACHE_DIR = DOWNLOAD_DIR + "/cache";
    public static final String DOWNLOAD_MEDIA_DIR = DOWNLOAD_DIR + "/media";
    public static final String DOWNLOAD_IMG_DIR = DOWNLOAD_DIR + "/image";
    public static final String ZIP_DIR = BASE_PATH + "/zip";
    public static final String LOG_DIR = BASE_PATH + "/log";
    public static final String LOG_DIR_CACHE = LOG_DIR + "/cache";
    public static final String LOG_DIR_ERROR = LOG_DIR + "/error";
    public static final String CONFIG_DIR = BASE_PATH + "/config";
    public static final String KEEP_DIR = BASE_PATH + "/keep";
    public static final String THIRD_PARTY_DIR = BASE_PATH + "/thirdParty";
    public static final String BAK_LAUNCHER_PATH = BASE_PATH + "/bak/xh_launcher.apk";
    public static final String BAK_APP_DIR = BASE_PATH + "/app";
    public static final String APP_STATS_DIR = KEEP_DIR + "/appStats";
}
