package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.entity.AccountBindRequest;
import com.xuehai.launcher.data.entity.ActivationCodeReq;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.entity.WeChatBindRequest;
import com.xuehai.launcher.db.room.entities.UserInfo;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/user/data/AccountDataSource;", "", "Local", "Remote", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AccountDataSource {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0007H&¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/user/data/AccountDataSource$Local;", "", "getLatelyAccount", "Lcom/xuehai/launcher/common/data/entity/Account;", "getLatelyAccountName", "", "loginType", "", "getLatelyPassword", "getLoginMode", "getTipReplenishCount", "accountName", "increaseTipReplenishCount", "saveLatelyAccount", "", "json", "saveLatelyAccountName", "saveLatelyPassword", "password", "switchLoginMode", "loginMode", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        Account getLatelyAccount();

        String getLatelyAccountName(int loginType);

        String getLatelyPassword(int loginType);

        int getLoginMode();

        int getTipReplenishCount(String accountName);

        int increaseTipReplenishCount(String accountName);

        void saveLatelyAccount(String json);

        void saveLatelyAccountName(int loginType, String accountName);

        void saveLatelyPassword(int loginType, String password);

        void switchLoginMode(int loginMode);
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u000bH&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u000fH&J\b\u0010\u0012\u001a\u00020\u0004H&J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J \u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH&J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010%\u001a\u00020&H&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010(\u001a\u00020\u001eH&¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/user/data/AccountDataSource$Remote;", "", "activeDevice", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "req", "Lcom/xuehai/launcher/data/entity/ActivationCodeReq$Verify;", "bindAccount", "bindRequest", "Lcom/xuehai/launcher/data/entity/AccountBindRequest;", "checkActivationCodeStatus", "Lcom/xuehai/launcher/data/entity/ActivationCodeReq$Status;", "getAccountLockInfo", "getPhoneBindCode", "password", "", "lockAccount", "refreshToken", "reqPasswordTipSwitch", "reqRegisterUrl", "Lkotlinx/coroutines/flow/Flow;", "deviceId", "imei", "reqWeChatAppBindLogin", "weChatBindRequest", "Lcom/xuehai/launcher/data/entity/WeChatBindRequest;", "requestAfterLogin", "userInfo", "Lcom/xuehai/launcher/db/room/entities/UserInfo;", "classId", "", "configVersion", "unBindAccountInfo", "bindType", "", "unlockAccount", "userLogin", "loginRequest", "Lcom/xuehai/launcher/data/entity/LoginRequest;", "userLogout", "userId", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        Observable<LResponse> activeDevice(ActivationCodeReq.Verify req);

        Observable<LResponse> bindAccount(AccountBindRequest bindRequest);

        Observable<LResponse> checkActivationCodeStatus(ActivationCodeReq.Status req);

        Observable<LResponse> getAccountLockInfo();

        Observable<LResponse> getPhoneBindCode(String password);

        Observable<LResponse> lockAccount();

        Observable<LResponse> refreshToken(String refreshToken);

        LResponse reqPasswordTipSwitch();

        Flow<LResponse> reqRegisterUrl(String deviceId, String imei);

        Observable<LResponse> reqWeChatAppBindLogin(WeChatBindRequest weChatBindRequest);

        LResponse requestAfterLogin(UserInfo userInfo, long classId, long configVersion);

        Observable<LResponse> unBindAccountInfo(String password, int bindType);

        Observable<LResponse> unlockAccount();

        Observable<LResponse> userLogin(LoginRequest loginRequest);

        Observable<LResponse> userLogout(long userId);
    }
}
