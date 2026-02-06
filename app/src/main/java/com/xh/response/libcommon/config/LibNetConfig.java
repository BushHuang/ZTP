package com.xh.response.libcommon.config;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R6\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/config/LibNetConfig;", "", "()V", "baseUrlMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getBaseUrlMap", "()Ljava/util/HashMap;", "setBaseUrlMap", "(Ljava/util/HashMap;)V", "addBaseUrl", "", "key", "value", "appendBaseUrl", "url", "getBaseUrl", "removeBaseUrl", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LibNetConfig {
    public static final LibNetConfig INSTANCE = new LibNetConfig();
    private static HashMap<String, String> baseUrlMap = new HashMap<>();

    private LibNetConfig() {
    }

    public final void addBaseUrl(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        baseUrlMap.put(key, value);
    }

    public final String appendBaseUrl(String key, String url) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.startsWith$default(url, "/", false, 2, (Object) null)) {
            String baseUrl = getBaseUrl(key);
            String str = baseUrl;
            if (!(str == null || str.length() == 0)) {
                return Intrinsics.stringPlus(baseUrl, url);
            }
        }
        return url;
    }

    public final String getBaseUrl(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return baseUrlMap.get(key);
    }

    public final HashMap<String, String> getBaseUrlMap() {
        return baseUrlMap;
    }

    public final void removeBaseUrl(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        baseUrlMap.remove(key);
    }

    public final void setBaseUrlMap(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        baseUrlMap = map;
    }
}
