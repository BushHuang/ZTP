package com.xuehai.launcher.message.data;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.message.data.MessageDataSource;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u0012\u001a\u00020\bH\u0016J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/message/data/MessageRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/message/data/MessageDataSource$Remote;", "()V", "getRemoteMessageList", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "version", "", "registerClient", "", "clientId", "", "reqDayWords", "Lkotlinx/coroutines/flow/Flow;", "reqDayWordsCollection", "historyId", "reqDayWordsDeleteCollection", "collectionId", "reqDayWordsFavorites", "sort", "page", "", "size", "reqDayWordsHistory", "year", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageRemoteDataSource extends BaseRemoteDataSource implements MessageDataSource.Remote {
    @Override
    public Observable<LResponse> getRemoteMessageList(long version) {
        MyLog.i("[Lc]::Http", "增量获取远程消息");
        String str = "/api/v1/pub/notice/" + SessionData.getUserId();
        HashMap map = new HashMap();
        map.put("time", String.valueOf(version));
        return getSync(str, map);
    }

    @Override
    public void registerClient(final String clientId) throws JSONException {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        String str = ZStringUtil.format("%s: %s", "注册消息推送客户端 clientId", clientId);
        Intrinsics.checkNotNullExpressionValue(str, "format(\"%s: %s\", \"注册消息推送客户端 clientId\", clientId)");
        MyLog.i("[Lc]::Http", str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", BaseApplication.INSTANCE.getInstance().getAppClientArgs().getMatePushAppId());
            jSONObject.put("clientId", clientId);
            jSONObject.put("deviceId", XhApplication.getInstance().getDeviceId());
            jSONObject.put("providerId", "TT");
        } catch (Exception e) {
            e.printStackTrace();
        }
        requestPostFul("/api/v1/users/" + SessionData.getUserId() + "/clients/", jSONObject.toString(), new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                MyLog.w("[Lc]::Http", "注册消息推送客户端失败");
            }

            @Override
            public void onNext(String result) {
                MyLog.i("[Lc]::Http", "注册消息推送客户端成功!!");
                LauncherSPUtil.updateClientId(clientId);
            }
        });
    }

    @Override
    public Flow<LResponse> reqDayWords() {
        MyLog.i("[Lc]::Http", "请求每日一言...");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(SessionData.getUserId()));
        return requestByFlow(new LRequest.Builder().url(url() + "/api/v2/pub/platform/quotations/today", map).build());
    }

    @Override
    public Flow<LResponse> reqDayWordsCollection(long historyId) throws JSONException {
        MyLog.i("[Lc]::Http", "请求收藏每日一言 historyId = " + historyId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("historyId", historyId);
        jSONObject.put("userId", SessionData.getUserId());
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/quotations/collection", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(body)");
        return requestByFlow(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public Flow<LResponse> reqDayWordsDeleteCollection(long collectionId) {
        MyLog.i("[Lc]::Http", "请求取消收藏每日一言 collectionId = " + collectionId);
        HashMap map = new HashMap(1);
        map.put("userId", String.valueOf(SessionData.getUserId()));
        return requestByFlow(LRequest.Builder.delete$default(new LRequest.Builder().url(url() + "/api/v1/pub/platform/quotations/collection/" + collectionId, map), null, 1, null).build());
    }

    @Override
    public Flow<LResponse> reqDayWordsFavorites(String sort, int page, int size) {
        Intrinsics.checkNotNullParameter(sort, "sort");
        MyLog.i("[Lc]::Http", "请求每日一言收藏列表...");
        HashMap map = new HashMap(5);
        map.put("sort", sort);
        map.put("page", String.valueOf(page));
        map.put("size", String.valueOf(size));
        map.put("userId", String.valueOf(SessionData.getUserId()));
        return requestByFlow(new LRequest.Builder().url(url() + "/api/v1/pub/platform/quotations/collection", map).build());
    }

    @Override
    public Flow<LResponse> reqDayWordsHistory(int year, String sort, int page, int size) {
        Intrinsics.checkNotNullParameter(sort, "sort");
        MyLog.i("[Lc]::Http", "请求每日一言历史列表...");
        HashMap map = new HashMap(5);
        map.put("year", String.valueOf(year));
        map.put("sort", sort);
        map.put("page", String.valueOf(page));
        map.put("size", String.valueOf(size));
        map.put("userId", String.valueOf(SessionData.getUserId()));
        return requestByFlow(new LRequest.Builder().url(url() + "/api/v1/pub/platform/quotations/history", map).build());
    }
}
