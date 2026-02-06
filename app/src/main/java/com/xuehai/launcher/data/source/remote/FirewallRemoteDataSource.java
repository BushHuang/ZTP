package com.xuehai.launcher.data.source.remote;

import android.os.Build;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.source.FirewallDataSource;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/data/source/remote/FirewallRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/data/source/FirewallDataSource$Remote;", "()V", "reqFirewallConfigs", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "version", "", "reqFirewallRules", "reqFirewallUserAppConfigs", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FirewallRemoteDataSource extends BaseRemoteDataSource implements FirewallDataSource.Remote {
    @Override
    public Observable<LResponse> reqFirewallConfigs(long version) throws JSONException {
        long[] longArray;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("changeVersion", version);
        jSONObject.put("schoolId", SessionData.getSchoolId());
        int i = 1;
        if (SessionData.isStudent()) {
            longArray = SessionData.getLongClassIds();
        } else {
            longArray = ArraysKt.toLongArray(new Long[]{0L});
            i = 2;
        }
        jSONObject.put("classIds", UtilExtKt.toJsonArray(longArray));
        jSONObject.put("userType", i);
        jSONObject.put("userId", SessionData.getUserId());
        Unit unit = Unit.INSTANCE;
        return postSync("/api/v1/pub/firewall/config", jSONObject);
    }

    @Override
    public Observable<LResponse> reqFirewallRules(long version) {
        HashMap map = new HashMap();
        map.put("version", "0");
        map.put("userId", String.valueOf(SessionData.getUserId()));
        map.put("userType", String.valueOf(SessionData.isStudent() ? 1 : 2));
        return getSync("/api/v1/pub/network/whitelist", map);
    }

    @Override
    public Observable<LResponse> reqFirewallUserAppConfigs() {
        long userId = SessionData.getUserId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "MODEL");
        linkedHashMap.put("model", str);
        return getSync("/api/v2/pub/distribution/firewall/config/users/" + userId, linkedHashMap);
    }
}
