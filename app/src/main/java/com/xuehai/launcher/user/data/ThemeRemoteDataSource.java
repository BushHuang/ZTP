package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.user.data.ThemeDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/data/ThemeRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/user/data/ThemeDataSource$Remote;", "()V", "reqThemes", "Lcom/xuehai/launcher/common/http/LResponse;", "reqUpdateThemeId", "themeId", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeRemoteDataSource extends BaseRemoteDataSource implements ThemeDataSource.Remote {
    @Override
    public LResponse reqThemes() {
        return requestWithRestfulSync(LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/users/" + SessionData.getUserId() + "/themes", null, 2, null).build());
    }

    @Override
    public LResponse reqUpdateThemeId(int themeId) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("themeId", themeId);
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/users/" + SessionData.getUserId() + "/themes", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(body)");
        return requestWithRestfulSync(builderUrl$default.post(lRequestBodyCreate).build());
    }
}
