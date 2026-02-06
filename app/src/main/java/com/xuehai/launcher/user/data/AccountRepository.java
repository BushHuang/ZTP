package com.xuehai.launcher.user.data;

import android.os.Build;
import com.xh.xhcore.common.http.BaseMicroServer;
import com.xh.xhcore.common.util.XhSecretKeyUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.constants.error.RestfulError;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.PwdChangeSwitch;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.event.LogoutEvent;
import com.xuehai.launcher.common.event.PrepareLogoutEvent;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.AppModel;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.ThemeModel;
import com.xuehai.launcher.common.poll.PollInterfaceManager;
import com.xuehai.launcher.common.sdk.proxy.LicensePolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.widget.verify.ActivationCodeUtil;
import com.xuehai.launcher.data.CheckDataEntity;
import com.xuehai.launcher.data.CountDownConfig;
import com.xuehai.launcher.data.DeviceLicense;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.entity.AccountBindRequest;
import com.xuehai.launcher.data.entity.ActivationCodeReq;
import com.xuehai.launcher.data.entity.ChangePasswordCode;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.entity.LoginResult;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.data.entity.WeChatBindRequest;
import com.xuehai.launcher.data.entity.WeChatLoginException;
import com.xuehai.launcher.data.util.EncryptUtils;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.SettingsHelper;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.LoginUtil;
import com.xuehai.launcher.user.data.AccountDataSource;
import com.xuehai.launcher.user.utils.UserConfiguration;
import com.xuehai.service.control.core.SceneInfoControler;
import com.xuehai.system.mdm.ZTYLoginStatus;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCommand;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 M2\u00020\u0001:\u0001MB\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0011\u001a\u00020\tJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\bJ\u0006\u0010\u001c\u001a\u00020\u000bJ\b\u0010\u001d\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010\"\u001a\u00020 J\u0006\u0010#\u001a\u00020$J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010&\u001a\u00020\u000bJ\u0006\u0010'\u001a\u00020 J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0002J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010.\u001a\u00020\u000bJ\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b002\u0006\u00101\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010\u000bJ\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105002\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u00020*2\u0006\u00109\u001a\u00020\rJ\u0018\u0010:\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020 2\b\u0010;\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010<\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020 J\u0006\u0010?\u001a\u00020\tJ\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020 J\u000e\u0010B\u001a\u00020\r2\u0006\u0010C\u001a\u00020DJ(\u0010B\u001a\u00020\r2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010E\u001a\u00020*2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0014\u001a\u00020\u0015J*\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\b\b\u0002\u0010+\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020\t2\b\b\u0002\u0010-\u001a\u00020\tJ\u001a\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0I0\b2\u0006\u0010J\u001a\u00020\u000bJ\u001a\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0I0\b2\u0006\u0010L\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/xuehai/launcher/user/data/AccountRepository;", "", "()V", "localDataSource", "Lcom/xuehai/launcher/user/data/AccountDataSource$Local;", "remoteDataSource", "Lcom/xuehai/launcher/user/data/AccountDataSource$Remote;", "activeDevice", "Lio/reactivex/Observable;", "", "code", "", "bindAccountInfo", "Lcom/xuehai/launcher/common/data/entity/Account;", "weChatBind", "Lcom/xuehai/launcher/data/entity/AccountBindRequest;", "changeAccountLockStatus", "lock", "checkActivationCodeStatus", "dealLoginResult", "loginRequest", "Lcom/xuehai/launcher/data/entity/LoginRequest;", "response", "Lcom/xuehai/launcher/common/http/LResponse;", "dealWeChatBindLoginResult", "weChatBindRequest", "Lcom/xuehai/launcher/data/entity/WeChatBindRequest;", "getAccountLockedDevice", "getEncryptActivationCode", "getLatelyAccount", "getLatelyAccountName", "loginType", "", "getLatelyPassword", "getLoginMode", "getPasswordTipSwitch", "Lcom/xuehai/launcher/common/data/entity/PwdChangeSwitch;", "getPhoneBindCode", "password", "increaseTipReplenishCount", "login", "onLogoutCompleteClear", "", "keepAccount", "keepPassword", "toLoginView", "refreshToken", "reqRegisterUrl", "Lkotlinx/coroutines/flow/Flow;", "deviceId", "imei", "reqWeChatAppBindLogin", "requestAfterLogin", "Lcom/xuehai/launcher/data/CheckDataEntity;", "configVersion", "", "saveLatelyAccount", "account", "saveLatelyAccountName", "accountName", "saveLatelyPassword", "switchLoginMode", "loginMode", "tipReplenishTipLimit", "unBindAccountInfo", "bindType", "unifiedDealLoginResult", "loginResult", "Lcom/xuehai/launcher/data/entity/LoginResult;", "updateActivationCode", "userLogin", "userLogout", "weChatLogin", "Lcom/xuehai/launcher/data/util/ZOptional;", "sceneId", "weChatQrLogin", "authCode", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AccountRepository {
    private static final String TAG = "AccountRepository";
    private final AccountDataSource.Local localDataSource = new AccountLocalDataSource();
    private final AccountDataSource.Remote remoteDataSource = new AccountRemoteDataSource();
    private static PwdChangeSwitch pwdChangeSwitch = new PwdChangeSwitch(0);

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/http/LResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.AccountRepository$requestAfterLogin$1", f = "AccountRepository.kt", i = {}, l = {319}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LResponse>, Continuation<? super Unit>, Object> {
        final long $configVersion;
        private Object L$0;
        int label;

        AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$configVersion = j;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AccountRepository.this.new AnonymousClass1(this.$configVersion, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super LResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                List<ClassEntity> adminClasses = new ClassRepository().getAdminClasses();
                long classId = adminClasses.isEmpty() ^ true ? adminClasses.get(0).getClassId() : 0L;
                UserInfo userInfoObtain = UserInfo.INSTANCE.obtain(SessionData.getAccount());
                this.label = 1;
                if (flowCollector.emit(AccountRepository.this.remoteDataSource.requestAfterLogin(userInfoObtain, classId, this.$configVersion), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private static final Boolean m1261activeDevice$lambda21(LResponse lResponse) {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        return !lResponse.isError();
    }

    private static final Account m1262bindAccountInfo$lambda25(AccountRepository accountRepository, AccountBindRequest accountBindRequest, LResponse lResponse) throws ResponseException {
        Integer bindType;
        Intrinsics.checkNotNullParameter(accountRepository, "this$0");
        Intrinsics.checkNotNullParameter(accountBindRequest, "$weChatBind");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        Account account = (Account) JsonUtil.parseJson(lResponse.getResponseBody(), Account.class);
        if (account == null) {
            throw new ResponseException(lResponse);
        }
        Account latelyAccount = accountRepository.getLatelyAccount();
        if (latelyAccount != null && (bindType = accountBindRequest.getBindType()) != null && bindType.intValue() == 1) {
            latelyAccount.setWeChatVerified(true);
            latelyAccount.setWeChatHeadImgUrl(account.getWeChatHeadImgUrl());
            latelyAccount.setWeChatNickname(account.getWeChatNickname());
            accountRepository.saveLatelyAccount(latelyAccount);
        }
        return account;
    }

    private static final Boolean m1263changeAccountLockStatus$lambda19(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return true;
        }
        throw new ResponseException(lResponse);
    }

    private static final Boolean m1264checkActivationCodeStatus$lambda20(LResponse lResponse) {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isError()) {
            return false;
        }
        return Boolean.valueOf(new JSONObject(lResponse.getResponseBody()).optBoolean("activated", false));
    }

    private final Account dealLoginResult(LoginRequest loginRequest, LResponse response) {
        return unifiedDealLoginResult(loginRequest.getAccountName(), loginRequest.getPassword(), loginRequest.getLoginType(), response);
    }

    private final Account dealWeChatBindLoginResult(WeChatBindRequest weChatBindRequest, LResponse response) {
        String account = weChatBindRequest.getAccount();
        if (account == null) {
            account = "";
        }
        String password = weChatBindRequest.getPassword();
        return unifiedDealLoginResult(account, password != null ? password : "", weChatBindRequest.getLoginType(), response);
    }

    private static final String m1265getAccountLockedDevice$lambda18(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        try {
            return new JSONObject(lResponse.getResponseBody()).optString("deviceId", "");
        } catch (Exception unused) {
            return "";
        }
    }

    private static final String m1266getPhoneBindCode$lambda23(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        ChangePasswordCode changePasswordCode = (ChangePasswordCode) JsonUtil.parseJson(lResponse.getResponseBody(), ChangePasswordCode.class);
        if (changePasswordCode != null) {
            return changePasswordCode.getCode();
        }
        lResponse.setError(ErrorCode.ERROR_DEAL_DATA);
        throw new ResponseException(lResponse);
    }

    private final Observable<LResponse> login(LoginRequest loginRequest) {
        loginRequest.setActivationCode(getEncryptActivationCode());
        Observable map = this.remoteDataSource.userLogin(loginRequest).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1274login$lambda3((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.userLog…       response\n        }");
        return map;
    }

    private static final LResponse m1274login$lambda3(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "response");
        if (lResponse.isSuccessful()) {
            return lResponse;
        }
        BuryDetail.loginOnlineFailReason(lResponse.getResponseBody());
        UrlCache.nextHttpUrl(lResponse.getCode());
        throw new ResponseException(lResponse);
    }

    private final void onLogoutCompleteClear(boolean keepAccount, boolean keepPassword, boolean toLoginView) {
        XhSecretKeyUtils.deleteSecretFile();
        ModelFactory.getAssistModel().quitAssist();
        ModelFactory.getMessageModel().clearShownMessage();
        ModelFactory.getControlModel().quitControl();
        if (SessionData.isStudentLauncher() && ClientConfig.is2B()) {
            ModelFactory.getMdmModel().wipeRecentTasks();
        }
        if (!keepAccount) {
            saveLatelyAccountName(1, "");
        }
        if (keepPassword && !new UserRepository().isRememberPassword()) {
            keepPassword = false;
        }
        if (!keepPassword) {
            saveLatelyPassword(1, "");
            new UserRepository().updateRememberPasswordStatus(false);
        }
        EventBus.getDefault().post(new LogoutEvent());
        BaseMicroServer.INSTANCE.getInstance().clearMicroServerMemoryCache();
        TaskPlugins.clearAllTask();
        ProviderUtil.exit();
        DownloadManager.stopAllAndClose();
        if (toLoginView) {
            Postcard postcardBuild = ZRouter.build("/user/login");
            postcardBuild.setFlags(32768);
            Postcard.navigate$default(postcardBuild, BaseApplication.INSTANCE.getInstance(), 0, null, 6, null);
        }
        ZTYLoginStatus.INSTANCE.updateZTYLoginStatus(false);
    }

    private static final Account m1275refreshToken$lambda9(AccountRepository accountRepository, LResponse lResponse) throws Exception {
        Intrinsics.checkNotNullParameter(accountRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        Account account = (Account) JsonUtil.parseJson(lResponse.getResponseBody(), Account.class);
        if (account.isStudentGraduated()) {
            throw new Exception("学生已毕业");
        }
        Account accountReloadAccountInfo = SessionData.reloadAccountInfo();
        boolean z = accountReloadAccountInfo.getSchoolId() != account.getSchoolId();
        accountReloadAccountInfo.refreshAccountInfo(account);
        long expiresIn = accountReloadAccountInfo.getExpiresIn() - 172800000;
        long refreshExpiresIn = accountReloadAccountInfo.getRefreshExpiresIn();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (expiresIn <= jCurrentTimeMillis && jCurrentTimeMillis < refreshExpiresIn) {
            accountReloadAccountInfo.setTokenRefreshCount(Account.MAX_TOKEN_REFRESH_COUNT);
        }
        if (accountReloadAccountInfo.getUv() != null && accountReloadAccountInfo.getRandomStr() != null) {
            XhSecretKeyUtils.writeSecretToFile(accountReloadAccountInfo.getUv(), accountReloadAccountInfo.getRandomStr());
        }
        accountRepository.saveLatelyAccount(accountReloadAccountInfo);
        LoginUtil.afterLogin$default(accountReloadAccountInfo, false, 2, null);
        UrlCache.checkLauncherUrlChange();
        PollInterfaceManager.INSTANCE.resetErrorInfos();
        PollInterfaceManager.setTokenValidStatus(true);
        Account.TimestampDTO timestampDTO = accountReloadAccountInfo.getTimestampDTO();
        if (timestampDTO != null) {
            SettingsHelper.INSTANCE.updateSystemTime(timestampDTO.getDateTime());
        }
        CacheManager.clearUserCache(z);
        return accountReloadAccountInfo;
    }

    private static final Account m1276reqWeChatAppBindLogin$lambda26(AccountRepository accountRepository, WeChatBindRequest weChatBindRequest, LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(accountRepository, "this$0");
        Intrinsics.checkNotNullParameter(weChatBindRequest, "$weChatBindRequest");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return accountRepository.dealWeChatBindLoginResult(weChatBindRequest, lResponse);
        }
        throw new ResponseException(lResponse);
    }

    private static final Boolean m1277unBindAccountInfo$lambda22(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return Boolean.valueOf(lResponse.isSuccessful());
        }
        throw new ResponseException(lResponse);
    }

    private final Account unifiedDealLoginResult(String accountName, String password, int loginType, LResponse response) {
        return unifiedDealLoginResult(new LoginResult(accountName, password, loginType, response));
    }

    private static final Account m1278userLogin$lambda0(AccountRepository accountRepository, LoginRequest loginRequest, LResponse lResponse) {
        Intrinsics.checkNotNullParameter(accountRepository, "this$0");
        Intrinsics.checkNotNullParameter(loginRequest, "$loginRequest");
        Intrinsics.checkNotNullParameter(lResponse, "response");
        return accountRepository.dealLoginResult(loginRequest, lResponse);
    }

    public static Observable userLogout$default(AccountRepository accountRepository, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        return accountRepository.userLogout(z, z2, z3);
    }

    private static final LResponse m1279userLogout$lambda4(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isError()) {
            RestfulError restfulError = lResponse.getRestfulError();
            if ((restfulError != null ? restfulError.getCode() : lResponse.getCode()) == 400020003) {
                MyLog.e("AccountRepository", "频繁注销，" + lResponse.printError());
                throw new ResponseException(lResponse);
            }
        }
        return lResponse;
    }

    private static final void m1280userLogout$lambda5(Disposable disposable) {
        EventBus.getDefault().post(new PrepareLogoutEvent());
    }

    private static final void m1281userLogout$lambda6(AccountRepository accountRepository, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(accountRepository, "this$0");
        accountRepository.onLogoutCompleteClear(z, z2, z3);
    }

    private static final ZOptional m1283weChatLogin$lambda1(LoginRequest loginRequest, AccountRepository accountRepository, LResponse lResponse) {
        Intrinsics.checkNotNullParameter(loginRequest, "$loginRequest");
        Intrinsics.checkNotNullParameter(accountRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "response");
        return (loginRequest.getLoginType() == 6 && lResponse.getCode() == 202) ? ZOptional.empty() : ZOptional.of(accountRepository.dealLoginResult(loginRequest, lResponse));
    }

    private static final ZOptional m1284weChatQrLogin$lambda2(LoginRequest loginRequest, AccountRepository accountRepository, LResponse lResponse) {
        Intrinsics.checkNotNullParameter(loginRequest, "$loginRequest");
        Intrinsics.checkNotNullParameter(accountRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "response");
        return (loginRequest.getLoginType() == 6 && lResponse.getCode() == 202) ? ZOptional.empty() : ZOptional.of(accountRepository.dealLoginResult(loginRequest, lResponse));
    }

    public final Observable<Boolean> activeDevice(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        Observable map = this.remoteDataSource.activeDevice(new ActivationCodeReq.Verify(code, deviceId)).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1261activeDevice$lambda21((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.activeD…           true\n        }");
        return map;
    }

    public final Observable<Account> bindAccountInfo(final AccountBindRequest weChatBind) {
        Intrinsics.checkNotNullParameter(weChatBind, "weChatBind");
        Observable map = this.remoteDataSource.bindAccount(weChatBind).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1262bindAccountInfo$lambda25(this.f$0, weChatBind, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.bindAcc…      parseJson\n        }");
        return map;
    }

    public final Observable<Boolean> changeAccountLockStatus(boolean lock) {
        Observable map = (lock ? this.remoteDataSource.lockAccount() : this.remoteDataSource.unlockAccount()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1263changeAccountLockStatus$lambda19((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "observable.map {\n       …)\n            }\n        }");
        return map;
    }

    public final Observable<Boolean> checkActivationCodeStatus(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        Observable map = this.remoteDataSource.checkActivationCodeStatus(new ActivationCodeReq.Status(code, deviceId)).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1264checkActivationCodeStatus$lambda20((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.checkAc…ed\", false)\n            }");
        return map;
    }

    public final Observable<String> getAccountLockedDevice() {
        Observable map = this.remoteDataSource.getAccountLockInfo().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1265getAccountLockedDevice$lambda18((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.getAcco…)\n            }\n        }");
        return map;
    }

    public final String getEncryptActivationCode() {
        String strEncrypt = EncryptUtils.encrypt(ActivationCodeUtil.INSTANCE.getActivationCode());
        return strEncrypt == null ? "" : strEncrypt;
    }

    public final Account getLatelyAccount() {
        return this.localDataSource.getLatelyAccount();
    }

    public final String getLatelyAccountName(int loginType) {
        return this.localDataSource.getLatelyAccountName(loginType);
    }

    public final String getLatelyPassword(int loginType) {
        return this.localDataSource.getLatelyPassword(loginType);
    }

    public final int getLoginMode() {
        return this.localDataSource.getLoginMode();
    }

    public final PwdChangeSwitch getPasswordTipSwitch() {
        PwdChangeSwitch pwdChangeSwitch2 = pwdChangeSwitch;
        if (pwdChangeSwitch2.ignore()) {
            return pwdChangeSwitch2;
        }
        if (!SessionData.INSTANCE.firstTipModifyPassword()) {
            return new PwdChangeSwitch();
        }
        LResponse lResponseReqPasswordTipSwitch = this.remoteDataSource.reqPasswordTipSwitch();
        if (lResponseReqPasswordTipSwitch.isSuccessful()) {
            pwdChangeSwitch2.setForcePwdChangeSwitch(new JSONObject(lResponseReqPasswordTipSwitch.getResponseBody()).optInt("forcePwdChangeSwitch"));
        }
        return pwdChangeSwitch2;
    }

    public final Observable<String> getPhoneBindCode(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        Observable map = this.remoteDataSource.getPhoneBindCode(password).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1266getPhoneBindCode$lambda23((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.getPhon… parseJson.code\n        }");
        return map;
    }

    public final int increaseTipReplenishCount() {
        String latelyAccountName = this.localDataSource.getLatelyAccountName(1);
        if (latelyAccountName == null) {
            return -1;
        }
        return this.localDataSource.increaseTipReplenishCount(latelyAccountName);
    }

    public final Observable<Account> refreshToken(String refreshToken) {
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Observable map = this.remoteDataSource.refreshToken(refreshToken).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1275refreshToken$lambda9(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.refresh…)\n            }\n        }");
        return map;
    }

    public final Flow<String> reqRegisterUrl(String deviceId, String imei) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        final Flow<LResponse> flowReqRegisterUrl = this.remoteDataSource.reqRegisterUrl(deviceId, imei);
        return new Flow<String>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.AccountRepository$reqRegisterUrl$$inlined$map$1$2", f = "AccountRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) throws ResponseException {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        if (!lResponse.isSuccessful()) {
                            throw new ResponseException(lResponse);
                        }
                        String strOptString = new JSONObject(lResponse.getResponseBody()).optString("url");
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(strOptString, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                Object objCollect = flowReqRegisterUrl.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Observable<Account> reqWeChatAppBindLogin(final WeChatBindRequest weChatBindRequest) {
        Intrinsics.checkNotNullParameter(weChatBindRequest, "weChatBindRequest");
        weChatBindRequest.setActivationCode(getEncryptActivationCode());
        Observable map = this.remoteDataSource.reqWeChatAppBindLogin(weChatBindRequest).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1276reqWeChatAppBindLogin$lambda26(this.f$0, weChatBindRequest, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqWeCh…indRequest, it)\n        }");
        return map;
    }

    public final Flow<CheckDataEntity> requestAfterLogin(long configVersion) {
        MyLog.i("[Lc]::Http", "登录成功后请求数据");
        final Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(configVersion, null)), ThreadPlugins.INSTANCE.getRequestDispatcher());
        final Flow<CheckDataEntity> flow = new Flow<CheckDataEntity>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.AccountRepository$requestAfterLogin$$inlined$map$1$2", f = "AccountRepository.kt", i = {}, l = {249}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) throws ResponseException {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        LauncherSPUtil.setCheckUpdateTime();
                        if (!lResponse.isSuccessful()) {
                            throw new ResponseException(lResponse);
                        }
                        CheckDataEntity rVar = CheckDataEntity.parser(lResponse.getResponseBody());
                        if (rVar != null) {
                            Intrinsics.checkNotNullExpressionValue(rVar, "parser(response.responseBody)");
                            AppModel appModel = ModelFactory.getAppModel();
                            JSONObject config = rVar.getConfig();
                            if (config != null) {
                                Intrinsics.checkNotNullExpressionValue(config, "config");
                                appModel.parseAppConfig(config);
                            }
                            JSONObject apps = rVar.getApps();
                            if (apps != null) {
                                Intrinsics.checkNotNullExpressionValue(apps, "apps");
                                appModel.parseAppList(apps);
                                ThemeModel themeModel = ModelFactory.getThemeModel();
                                String strOptString = apps.optString("userUsingTheme");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"userUsingTheme\")");
                                themeModel.parseUserUsingTheme(strOptString);
                            }
                            JSONObject appModules = rVar.getAppModules();
                            if (appModules != null) {
                                Intrinsics.checkNotNullExpressionValue(appModules, "appModules");
                                appModel.parseModulePermissions(appModules);
                            }
                            JSONObject eyeShield = rVar.getEyeShield();
                            if (eyeShield != null) {
                                Intrinsics.checkNotNullExpressionValue(eyeShield, "eyeShield");
                                ModelFactory.getControlModel().parseSysShieldData(rVar.getEyeShield());
                            }
                            CountDownConfig.getInstance().saveCountDowns(rVar.getCountDowns());
                        } else {
                            rVar = null;
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(rVar, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super CheckDataEntity> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        return FlowKt.flowOn(new Flow<CheckDataEntity>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.AccountRepository$requestAfterLogin$$inlined$map$2$2", f = "AccountRepository.kt", i = {}, l = {258}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    List<DeviceLicense> sdkLicenses;
                    T next;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        CheckDataEntity checkDataEntity = (CheckDataEntity) obj;
                        if (checkDataEntity != null && (sdkLicenses = checkDataEntity.getSdkLicenses()) != null) {
                            Intrinsics.checkNotNullExpressionValue(sdkLicenses, "sdkLicenses");
                            Iterator<T> it = sdkLicenses.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = (T) null;
                                    break;
                                }
                                next = it.next();
                                if (((DeviceLicense) next).getType() == 0) {
                                    break;
                                }
                            }
                            DeviceLicense deviceLicense = next;
                            if (deviceLicense != null) {
                                String key = deviceLicense.getKey();
                                String str = key;
                                if (str == null || str.length() == 0) {
                                    MyLog.i("[Lc]::Debug", "空license，不激活payLicense");
                                } else if (Build.VERSION.SDK_INT < 23) {
                                    MyLog.i("[Lc]::Debug", "小于6.0, 不激活payLicense");
                                } else if (!DeviceSupportCompat.INSTANCE.isSamSungSupportDevice()) {
                                    MyLog.i("[Lc]::Debug", " 不是旧版本knox版本支持的三星设备, 不激活payLicense");
                                } else if (ZCommand.isRoot()) {
                                    MyLog.i("[Lc]::Debug", "root设备, 不激活payLicense");
                                } else if (!PolicyManager.getLicensePolicyProxy().isPayLicenseActived()) {
                                    LicensePolicyProxy licensePolicyProxy = PolicyManager.getLicensePolicyProxy();
                                    String strDecrypt = EncryptUtils.decrypt(key);
                                    Intrinsics.checkNotNullExpressionValue(strDecrypt, "decrypt(key)");
                                    licensePolicyProxy.activatePayLicense(strDecrypt);
                                } else if (deviceLicense.getStatus() == 0) {
                                    ModelFactory.getSystemModel().activeLicense(deviceLicense.getId(), null);
                                }
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(checkDataEntity, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super CheckDataEntity> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getIoDispatcher());
    }

    public final void saveLatelyAccount(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        this.localDataSource.saveLatelyAccount(JsonUtil.objToJson(account));
    }

    public final void saveLatelyAccountName(int loginType, String accountName) {
        this.localDataSource.saveLatelyAccountName(loginType, accountName);
    }

    public final void saveLatelyPassword(int loginType, String password) {
        this.localDataSource.saveLatelyPassword(loginType, password);
    }

    public final void switchLoginMode(int loginMode) {
        this.localDataSource.switchLoginMode(loginMode);
    }

    public final boolean tipReplenishTipLimit() {
        String latelyAccountName;
        Account latelyAccount = this.localDataSource.getLatelyAccount();
        return (latelyAccount == null || (latelyAccountName = this.localDataSource.getLatelyAccountName(1)) == null || latelyAccount.checkCompleted() || this.localDataSource.getTipReplenishCount(latelyAccountName) >= 3) ? false : true;
    }

    public final Observable<Boolean> unBindAccountInfo(String password, int bindType) {
        Intrinsics.checkNotNullParameter(password, "password");
        Observable map = this.remoteDataSource.unBindAccountInfo(password, bindType).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1277unBindAccountInfo$lambda22((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.unBindA….isSuccessful()\n        }");
        return map;
    }

    public final Account unifiedDealLoginResult(LoginResult loginResult) throws Throwable {
        Intrinsics.checkNotNullParameter(loginResult, "loginResult");
        TraceHelper.beginSection("unifiedDealLoginResult");
        CacheManager.clearUserCache$default(false, 1, null);
        LResponse response = loginResult.getResponse();
        String responseBody = response.getResponseBody();
        Account account = (Account) JsonUtil.parseJson(responseBody, Account.class);
        if (account == null) {
            BuryDetail.loginOnlineFailReason(responseBody);
            response.setError(ErrorCode.ERROR_PARSER_JSON);
            throw new ResponseException(response);
        }
        if (account.isContinueToBind()) {
            throw new WeChatLoginException(response);
        }
        int loginType = loginResult.getLoginType();
        String accountName = loginResult.getAccountName();
        String password = loginResult.getPassword();
        if (account.getUv() != null && account.getRandomStr() != null) {
            MyLog.e("AccountRepository", "登录返回了密钥，uv=" + account.getUv() + ",randomStr=" + account.getRandomStr());
            XhSecretKeyUtils.writeSecretToFile(account.getUv(), account.getRandomStr());
        }
        pwdChangeSwitch = new PwdChangeSwitch(account.getForcePwdChangeSwitch());
        saveLatelyAccountName(loginType, accountName);
        saveLatelyPassword(loginType, password);
        saveLatelyAccount(account);
        LoginUtil.afterLogin$default(account, false, 2, null);
        UrlCache.checkLauncherUrlChange();
        PollInterfaceManager.INSTANCE.resetErrorInfos();
        PollInterfaceManager.setTokenValidStatus(true);
        UserConfiguration.INSTANCE.markCodeLogin(account.isCodeLoginEnabled());
        UserConfiguration.INSTANCE.markUsed();
        Account.TimestampDTO timestampDTO = account.getTimestampDTO();
        if (timestampDTO != null) {
            SettingsHelper.INSTANCE.updateSystemTime(timestampDTO.getDateTime());
        }
        SceneInfoControler.refreshSceneInfosCache();
        MessageModel messageModel = ModelFactory.getMessageModel();
        messageModel.registerClient(messageModel.getClientId());
        SignatureRepository signatureRepository = new SignatureRepository();
        if (account.isFirstAuthorized()) {
            signatureRepository.saveSignatureStatus(SignatureInfo.SignatureStatus.NO_STATUS);
        }
        signatureRepository.updateSignIgnoreCount(account.getSignIgnoreRemainingTimes());
        try {
            JSONObject jSONObject = new JSONObject(responseBody);
            if (jSONObject.has("joinedClass")) {
                ArrayList<ClassEntity> arrayList = new ArrayList<>();
                JSONArray jSONArray = new JSONArray(jSONObject.optString("joinedClass"));
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    ClassEntity classEntity = new ClassEntity();
                    classEntity.setClassId(jSONObject2.optLong("classId", 0L));
                    classEntity.setClassName(jSONObject2.optString("className"));
                    classEntity.setGradeName(jSONObject2.optString("grade"));
                    classEntity.setClassType(0);
                    classEntity.setSchoolId(account.getSchoolId());
                    arrayList.add(classEntity);
                }
                new ClassRepository().saveClassList(arrayList);
            }
            if (jSONObject.has("tenantCodes")) {
                new UserRepository().updateTenants(UtilExtKt.parseJsonToList(jSONObject.optString("tenantCodes"), String.class));
            }
        } catch (Exception e) {
            MyLog.w("[Lc]::", "accountJson parse error", e);
        }
        TraceHelper.endSection("unifiedDealLoginResult");
        return account;
    }

    public final void updateActivationCode(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        ActivationCodeUtil.INSTANCE.updateActivationCode(code);
    }

    public final Observable<Account> userLogin(final LoginRequest loginRequest) {
        Intrinsics.checkNotNullParameter(loginRequest, "loginRequest");
        Observable map = login(loginRequest).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1278userLogin$lambda0(this.f$0, loginRequest, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "login(loginRequest).obse…uest, response)\n        }");
        return map;
    }

    public final Observable<LResponse> userLogout(final boolean keepAccount, final boolean keepPassword, final boolean toLoginView) {
        TraceHelper.beginSection("userLogout");
        Observable<LResponse> observableDoFinally = this.remoteDataSource.userLogout(SessionData.getUserId()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1279userLogout$lambda4((LResponse) obj);
            }
        }).observeOn(ThreadPlugins.ioScheduler()).doOnSubscribe(new Consumer() {
            @Override
            public final void accept(Object obj) {
                AccountRepository.m1280userLogout$lambda5((Disposable) obj);
            }
        }).doOnComplete(new Action() {
            @Override
            public final void run() {
                AccountRepository.m1281userLogout$lambda6(this.f$0, keepAccount, keepPassword, toLoginView);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                TraceHelper.endSection("userLogout");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDoFinally, "remoteDataSource.userLog…serLogout\")\n            }");
        return observableDoFinally;
    }

    public final Observable<ZOptional<Account>> weChatLogin(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        LoginRequest.Companion companion = LoginRequest.INSTANCE;
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        final LoginRequest loginRequestWeChatLogin = companion.weChatLogin(sceneId, deviceId);
        Observable map = login(loginRequestWeChatLogin).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1283weChatLogin$lambda1(loginRequestWeChatLogin, this, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "login(loginRequest).obse…est, response))\n        }");
        return map;
    }

    public final Observable<ZOptional<Account>> weChatQrLogin(String authCode) {
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        LoginRequest.Companion companion = LoginRequest.INSTANCE;
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        final LoginRequest loginRequestWeChatLogin = companion.weChatLogin(authCode, deviceId);
        Observable map = login(loginRequestWeChatLogin).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AccountRepository.m1284weChatQrLogin$lambda2(loginRequestWeChatLogin, this, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "login(loginRequest).obse…est, response))\n        }");
        return map;
    }
}
