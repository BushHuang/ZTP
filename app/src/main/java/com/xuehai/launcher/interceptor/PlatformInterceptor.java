package com.xuehai.launcher.interceptor;

import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.interceptor.IInterceptor;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/interceptor/PlatformInterceptor;", "Lcom/xuehai/launcher/router/interceptor/IInterceptor;", "()V", "interceptor", "", "postcard", "Lcom/xuehai/launcher/router/Postcard;", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PlatformInterceptor implements IInterceptor {
    private static final HashMap<String, String> stuPathMapping;

    static {
        HashMap<String, String> map = new HashMap<>();
        map.put("/library/user/info/replenish", "/user/info/security");
        stuPathMapping = map;
    }

    @Override
    public boolean interceptor(Postcard postcard) {
        Intrinsics.checkNotNullParameter(postcard, "postcard");
        String path = postcard.getPath();
        if (stuPathMapping.containsKey(path) && SessionData.isStudent()) {
            postcard.setPath(stuPathMapping.get(path));
        }
        return true;
    }
}
