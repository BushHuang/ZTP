package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.CheckDeviceRequest;
import com.xuehai.launcher.common.data.entity.CheckDeviceResponse;
import com.xuehai.launcher.common.data.entity.ShareConfig;
import com.xuehai.launcher.common.data.entity.SysAuthority;
import com.xuehai.launcher.common.data.entity.UserCenterConfig;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.provider.core.font.FontEntity;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\bH&J\b\u0010\u0012\u001a\u00020\u0013H&J\u001a\u0010\u0014\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\u0014\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u000fH&J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0006\u0010\u001a\u001a\u00020\u001bH&J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fH&J\u0014\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00160\u000fH&J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u000f2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H&J\"\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0$0\u000f2\u0006\u0010\"\u001a\u00020\u0005H'J\u0016\u0010%\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¨\u0006'"}, d2 = {"Lcom/xuehai/launcher/common/model/SystemModel;", "", "activeLicense", "", "allocationId", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "checkDevice", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;", "request", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceRequest;", "deviceIdentify", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "authCode", "getSysAuthority", "Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "registerDevice", "reqFontConfig", "", "Lcom/xuehai/provider/core/font/FontEntity;", "reqPilotSwitch", "", "function", "", "reqScanAbility", "reqShareConfig", "Lcom/xuehai/launcher/common/data/entity/ShareConfig;", "reqUserCenterConfig", "Lcom/xuehai/launcher/common/data/entity/UserCenterConfig;", "userId", "schoolId", "reqUserNotice", "", "requestCheckSurvey", "requestServerTimestamp", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface SystemModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void registerDevice$default(SystemModel systemModel, ZCallback zCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerDevice");
            }
            if ((i & 1) != 0) {
                zCallback = null;
            }
            systemModel.registerDevice(zCallback);
        }
    }

    void activeLicense(long allocationId, ZCallback<String> callback);

    Flow<CheckDeviceResponse> checkDevice(CheckDeviceRequest request);

    Observable<LResponse> deviceIdentify(String authCode);

    SysAuthority getSysAuthority();

    void registerDevice(ZCallback<String> callback);

    Observable<List<FontEntity>> reqFontConfig();

    Flow<Boolean> reqPilotSwitch(int function);

    Observable<Boolean> reqScanAbility();

    Observable<List<ShareConfig>> reqShareConfig();

    Observable<UserCenterConfig> reqUserCenterConfig(long userId, long schoolId);

    @Deprecated(message = "用户中条目配置改为请求 reqUserCenterConfig")
    Observable<Map.Entry<Long, String>> reqUserNotice(long schoolId);

    void requestCheckSurvey(ZCallback<String> callback);

    Observable<LResponse> requestServerTimestamp();
}
