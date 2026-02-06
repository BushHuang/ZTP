package com.xuehai.launcher.user.data.model;

import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.PwdChangeSwitch;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.AccountModel;
import com.xuehai.launcher.data.CheckDataEntity;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.entity.LoginResult;
import com.xuehai.launcher.user.data.AccountRepository;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u0018\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\rH\u0016J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0010H\u0016J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0010H\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010*\u001a\u00020+H\u0016J&\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00062\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/xuehai/launcher/user/data/model/AccountModelImpl;", "Lcom/xuehai/launcher/common/model/AccountModel;", "()V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "activeDevice", "Lio/reactivex/Observable;", "", "code", "", "checkActivationCodeStatus", "getEncryptActivationCode", "getLatelyAccount", "Lcom/xuehai/launcher/common/data/entity/Account;", "getLatelyAccountName", "loginType", "", "getLatelyPassword", "getLoginMode", "getPasswordTipSwitch", "Lcom/xuehai/launcher/common/data/entity/PwdChangeSwitch;", "getPhoneBindCode", "password", "increaseTipReplenishCount", "refreshToken", "requestAfterLogin", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/data/CheckDataEntity;", "configVersion", "", "saveLatelyAccount", "", "account", "switchLoginMode", "loginMode", "unBindAccountInfo", "bindType", "unifiedDealLoginResult", "loginResult", "Lcom/xuehai/launcher/data/entity/LoginResult;", "updateActivationCode", "userLogin", "loginRequest", "Lcom/xuehai/launcher/data/entity/LoginRequest;", "userLogout", "Lcom/xuehai/launcher/common/http/LResponse;", "keepAccount", "keepPassword", "toLoginView", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AccountModelImpl implements AccountModel {
    private final AccountRepository accountRepository = new AccountRepository();

    @Override
    public Observable<Boolean> activeDevice(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return this.accountRepository.activeDevice(code);
    }

    @Override
    public Observable<Boolean> checkActivationCodeStatus(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return this.accountRepository.checkActivationCodeStatus(code);
    }

    @Override
    public String getEncryptActivationCode() {
        return this.accountRepository.getEncryptActivationCode();
    }

    @Override
    public Account getLatelyAccount() {
        return this.accountRepository.getLatelyAccount();
    }

    @Override
    public String getLatelyAccountName(int loginType) {
        return this.accountRepository.getLatelyAccountName(loginType);
    }

    @Override
    public String getLatelyPassword(int loginType) {
        return this.accountRepository.getLatelyPassword(loginType);
    }

    @Override
    public int getLoginMode() {
        return this.accountRepository.getLoginMode();
    }

    @Override
    public PwdChangeSwitch getPasswordTipSwitch() {
        return this.accountRepository.getPasswordTipSwitch();
    }

    @Override
    public Observable<String> getPhoneBindCode(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        return this.accountRepository.getPhoneBindCode(password);
    }

    @Override
    public int increaseTipReplenishCount() {
        return this.accountRepository.increaseTipReplenishCount();
    }

    @Override
    public Observable<Account> refreshToken(String refreshToken) {
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        return this.accountRepository.refreshToken(refreshToken);
    }

    @Override
    public Flow<CheckDataEntity> requestAfterLogin(long configVersion) {
        return this.accountRepository.requestAfterLogin(configVersion);
    }

    @Override
    public void saveLatelyAccount(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        this.accountRepository.saveLatelyAccount(account);
        SessionData.INSTANCE.setAccountCache(account);
    }

    @Override
    public void switchLoginMode(int loginMode) {
        this.accountRepository.switchLoginMode(loginMode);
    }

    @Override
    public Observable<Boolean> unBindAccountInfo(String password, int bindType) {
        Intrinsics.checkNotNullParameter(password, "password");
        return this.accountRepository.unBindAccountInfo(password, bindType);
    }

    @Override
    public Account unifiedDealLoginResult(LoginResult loginResult) {
        Intrinsics.checkNotNullParameter(loginResult, "loginResult");
        return this.accountRepository.unifiedDealLoginResult(loginResult);
    }

    @Override
    public void updateActivationCode(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.accountRepository.updateActivationCode(code);
    }

    @Override
    public Observable<Account> userLogin(LoginRequest loginRequest) {
        Intrinsics.checkNotNullParameter(loginRequest, "loginRequest");
        return this.accountRepository.userLogin(loginRequest);
    }

    @Override
    public Observable<LResponse> userLogout(boolean keepAccount, boolean keepPassword, boolean toLoginView) {
        return this.accountRepository.userLogout(keepAccount, keepPassword, toLoginView);
    }
}
