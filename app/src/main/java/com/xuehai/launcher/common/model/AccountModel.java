package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.PwdChangeSwitch;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.data.CheckDataEntity;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.entity.LoginResult;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0006H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\rH&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\rH&J\b\u0010\u0010\u001a\u00020\u0011H&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0013\u001a\u00020\u0006H&J\b\u0010\u0014\u001a\u00020\rH&J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u0015\u001a\u00020\u0006H&J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\nH&J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\rH&J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\rH&J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$H&J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010'\u001a\u00020(H&J,\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00032\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0004H&¨\u0006."}, d2 = {"Lcom/xuehai/launcher/common/model/AccountModel;", "", "activeDevice", "Lio/reactivex/Observable;", "", "code", "", "checkActivationCodeStatus", "getEncryptActivationCode", "getLatelyAccount", "Lcom/xuehai/launcher/common/data/entity/Account;", "getLatelyAccountName", "loginType", "", "getLatelyPassword", "getLoginMode", "getPasswordTipSwitch", "Lcom/xuehai/launcher/common/data/entity/PwdChangeSwitch;", "getPhoneBindCode", "password", "increaseTipReplenishCount", "refreshToken", "requestAfterLogin", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/data/CheckDataEntity;", "configVersion", "", "saveLatelyAccount", "", "account", "switchLoginMode", "loginMode", "unBindAccountInfo", "bindType", "unifiedDealLoginResult", "loginResult", "Lcom/xuehai/launcher/data/entity/LoginResult;", "updateActivationCode", "userLogin", "loginRequest", "Lcom/xuehai/launcher/data/entity/LoginRequest;", "userLogout", "Lcom/xuehai/launcher/common/http/LResponse;", "keepAccount", "keepPassword", "toLoginView", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AccountModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Observable userLogout$default(AccountModel accountModel, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: userLogout");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            if ((i & 4) != 0) {
                z3 = true;
            }
            return accountModel.userLogout(z, z2, z3);
        }
    }

    Observable<Boolean> activeDevice(String code);

    Observable<Boolean> checkActivationCodeStatus(String code);

    String getEncryptActivationCode();

    Account getLatelyAccount();

    String getLatelyAccountName(int loginType);

    String getLatelyPassword(int loginType);

    int getLoginMode();

    PwdChangeSwitch getPasswordTipSwitch();

    Observable<String> getPhoneBindCode(String password);

    int increaseTipReplenishCount();

    Observable<Account> refreshToken(String refreshToken);

    Flow<CheckDataEntity> requestAfterLogin(long configVersion);

    void saveLatelyAccount(Account account);

    void switchLoginMode(int loginMode);

    Observable<Boolean> unBindAccountInfo(String password, int bindType);

    Account unifiedDealLoginResult(LoginResult loginResult) throws ResponseException;

    void updateActivationCode(String code);

    Observable<Account> userLogin(LoginRequest loginRequest);

    Observable<LResponse> userLogout(boolean keepAccount, boolean keepPassword, boolean toLoginView);
}
