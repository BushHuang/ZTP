package com.xuehai.launcher.component.data.source;

import com.xuehai.launcher.common.data.entity.CheckDeviceRequest;
import com.xuehai.launcher.common.http.LResponse;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/component/data/source/SystemDataSource;", "", "Local", "Remote", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface SystemDataSource {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/xuehai/launcher/component/data/source/SystemDataSource$Local;", "", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0010\u001a\u00020\bH&J\u0018\u0010\u0011\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0018\u001a\u00020\u0005H&J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H&J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u001a\u001a\u00020\u0005H&J\u0016\u0010\u001c\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/component/data/source/SystemDataSource$Remote;", "", "activeLicense", "", "allocationId", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "checkDevice", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/http/LResponse;", "request", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceRequest;", "deviceIdentify", "Lio/reactivex/Observable;", "authCode", "registerDevice", "reqFontConfig", "reqPilotSwitch", "function", "", "reqScanAbility", "reqShareConfig", "userId", "reqUserCenterConfig", "schoolId", "reqUserNotice", "requestCheckSurvey", "requestServerTimestamp", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        void activeLicense(long allocationId, ZCallback<String> callback);

        Flow<LResponse> checkDevice(CheckDeviceRequest request);

        Observable<LResponse> deviceIdentify(String authCode);

        void registerDevice(ZCallback<String> callback);

        Observable<LResponse> reqFontConfig();

        Flow<LResponse> reqPilotSwitch(int function);

        Observable<LResponse> reqScanAbility();

        Observable<LResponse> reqShareConfig(long userId);

        Observable<LResponse> reqUserCenterConfig(long userId, long schoolId);

        Observable<LResponse> reqUserNotice(long schoolId);

        void requestCheckSurvey(ZCallback<String> callback);

        Observable<LResponse> requestServerTimestamp();
    }
}
