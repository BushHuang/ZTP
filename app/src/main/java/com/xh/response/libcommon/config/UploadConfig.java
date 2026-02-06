package com.xh.response.libcommon.config;

import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.xhcore.common.config.XHAppConfigProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/xh/response/libcommon/config/UploadConfig;", "", "()V", "getAliYunExtraPath", "", "", "getAppId", "getUploadUrl", "getUploadZipUrl", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadConfig {
    public static final UploadConfig INSTANCE = new UploadConfig();

    private UploadConfig() {
    }

    public final List<String> getAliYunExtraPath() {
        return CollectionsKt.arrayListOf("response-family", DateExtendKt.formatToNowDateStr("yyyyMMdd"));
    }

    public final String getAppId() {
        String appId = XHAppConfigProxy.getInstance().getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
        return appId;
    }

    public final String getUploadUrl() {
        return Intrinsics.stringPlus("http://filesoss.yunzuoye.net/XHFileServer/file/upload/", getAppId());
    }

    public final String getUploadZipUrl() {
        return Intrinsics.stringPlus("http://filesoss.yunzuoye.net/XHFileServer/file/zip/upload/", getAppId());
    }
}
