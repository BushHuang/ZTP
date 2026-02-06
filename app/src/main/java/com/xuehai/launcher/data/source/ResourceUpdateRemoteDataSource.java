package com.xuehai.launcher.data.source;

import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.source.ResourceUpdateDataSource;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J.\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/data/source/ResourceUpdateRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/data/source/ResourceUpdateDataSource$Remote;", "()V", "reqConfig", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "schoolId", "", "reqResourceUpdate", "userId", "classIds", "", "version", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResourceUpdateRemoteDataSource extends BaseRemoteDataSource implements ResourceUpdateDataSource.Remote {
    @Override
    public Observable<LResponse> reqConfig(long schoolId) {
        MyLog.i("[Lc]::Http", "请求配置接口");
        HashMap map = new HashMap();
        map.put("schoolId", String.valueOf(schoolId));
        return getSync("/api/v1/pub/platform/configuration/items", map);
    }

    @Override
    public Observable<LResponse> reqResourceUpdate(long userId, long[] classIds, long schoolId, long version) {
        Intrinsics.checkNotNullParameter(classIds, "classIds");
        MyLog.i("[Lc]::Http", "请求资源更新服务");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(userId));
        if (!(classIds.length == 0)) {
            StringBuilder sb = new StringBuilder();
            int length = classIds.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                long j = classIds[i];
                int i3 = i2 + 1;
                if (i2 > 0) {
                    sb.append(",");
                }
                sb.append(String.valueOf(j));
                i++;
                i2 = i3;
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "classStr.toString()");
            map.put("classIds", string);
        }
        map.put("schoolId", String.valueOf(schoolId));
        map.put("version", String.valueOf(version));
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v2/pub/versionChange", map).saveError(false).build());
    }
}
