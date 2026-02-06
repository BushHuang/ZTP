package com.xuehai.launcher.data.source;

import com.xuehai.launcher.common.http.LResponse;
import io.reactivex.Observable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/data/source/ResourceUpdateDataSource;", "", "Local", "Remote", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ResourceUpdateDataSource {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/data/source/ResourceUpdateDataSource$Local;", "", "getLocalInterval", "", "getVersion", "saveLocalInterval", "", "interval", "saveVersion", "version", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        long getLocalInterval();

        long getVersion();

        void saveLocalInterval(long interval);

        void saveVersion(long version);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J.\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H&¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/data/source/ResourceUpdateDataSource$Remote;", "", "reqConfig", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "schoolId", "", "reqResourceUpdate", "userId", "classIds", "", "version", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        Observable<LResponse> reqConfig(long schoolId);

        Observable<LResponse> reqResourceUpdate(long userId, long[] classIds, long schoolId, long version);
    }
}
