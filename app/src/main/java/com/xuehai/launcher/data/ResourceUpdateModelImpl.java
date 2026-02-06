package com.xuehai.launcher.data;

import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.data.entity.ResourceUpdateBean;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.ResourceUpdateModel;
import com.xuehai.launcher.data.source.ResourceUpdateLocalDataSource;
import com.xuehai.launcher.data.source.ResourceUpdateRemoteDataSource;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.util.ResourceUpdateManager;
import com.zaze.utils.JsonUtil;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016J.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/data/ResourceUpdateModelImpl;", "Lcom/xuehai/launcher/common/model/ResourceUpdateModel;", "()V", "localDataSource", "Lcom/xuehai/launcher/data/source/ResourceUpdateLocalDataSource;", "remoteDataSource", "Lcom/xuehai/launcher/data/source/ResourceUpdateRemoteDataSource;", "getLocalInterval", "", "getVersion", "reqConfig", "Lio/reactivex/Observable;", "Lorg/json/JSONObject;", "schoolId", "reqResourceUpdate", "Lcom/xuehai/launcher/common/data/entity/ResourceUpdateBean;", "userId", "classIds", "", "version", "resourceUpdate", "", "saveLocalInterval", "interval", "saveVersion", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResourceUpdateModelImpl implements ResourceUpdateModel {
    private final ResourceUpdateLocalDataSource localDataSource = new ResourceUpdateLocalDataSource();
    private final ResourceUpdateRemoteDataSource remoteDataSource = new ResourceUpdateRemoteDataSource();

    private static final JSONObject m899reqConfig$lambda3(LResponse lResponse) throws JSONException, ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        try {
            JSONObject jSONObject = new JSONObject(lResponse.getResponseBody());
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "data.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.getJSONObject(next).toString());
            }
            ProviderUtil.updateRemoteConfig(jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            throw new ResponseException(lResponse.setError(ErrorCode.ERROR_PARSER_JSON));
        }
    }

    private static final ResourceUpdateBean m900reqResourceUpdate$lambda0(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        ResourceUpdateBean resourceUpdateBean = (ResourceUpdateBean) JsonUtil.parseJson(lResponse.getResponseBody(), ResourceUpdateBean.class);
        if (resourceUpdateBean != null) {
            return resourceUpdateBean;
        }
        throw new ResponseException(lResponse);
    }

    @Override
    public long getLocalInterval() {
        return this.localDataSource.getLocalInterval();
    }

    @Override
    public long getVersion() {
        return this.localDataSource.getVersion();
    }

    @Override
    public Observable<JSONObject> reqConfig(long schoolId) {
        Observable map = this.remoteDataSource.reqConfig(schoolId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ResourceUpdateModelImpl.m899reqConfig$lambda3((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqConf…)\n            }\n        }");
        return map;
    }

    @Override
    public Observable<ResourceUpdateBean> reqResourceUpdate(long userId, long[] classIds, long schoolId, long version) {
        Intrinsics.checkNotNullParameter(classIds, "classIds");
        Observable map = this.remoteDataSource.reqResourceUpdate(userId, classIds, schoolId, version).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ResourceUpdateModelImpl.m900reqResourceUpdate$lambda0((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqReso…)\n            }\n        }");
        return map;
    }

    @Override
    public void resourceUpdate(long version) {
        ResourceUpdateManager.onReceiverMessage(version);
    }

    @Override
    public void saveLocalInterval(long interval) {
        this.localDataSource.saveLocalInterval(interval);
    }

    @Override
    public void saveVersion(long version) {
        this.localDataSource.saveVersion(version);
    }
}
