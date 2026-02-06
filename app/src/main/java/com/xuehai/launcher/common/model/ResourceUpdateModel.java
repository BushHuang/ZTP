package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.ResourceUpdateBean;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0003H&J.\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/model/ResourceUpdateModel;", "", "getLocalInterval", "", "getVersion", "reqConfig", "Lio/reactivex/Observable;", "Lorg/json/JSONObject;", "schoolId", "reqResourceUpdate", "Lcom/xuehai/launcher/common/data/entity/ResourceUpdateBean;", "userId", "classIds", "", "version", "resourceUpdate", "", "saveLocalInterval", "interval", "saveVersion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ResourceUpdateModel {
    long getLocalInterval();

    long getVersion();

    Observable<JSONObject> reqConfig(long schoolId);

    Observable<ResourceUpdateBean> reqResourceUpdate(long userId, long[] classIds, long schoolId, long version);

    void resourceUpdate(long version);

    void saveLocalInterval(long interval);

    void saveVersion(long version);
}
