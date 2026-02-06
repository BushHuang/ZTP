package com.xuehai.launcher.data.cache;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.UserType;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.SysAuthority;
import com.xuehai.launcher.common.http.request.RealRequest;
import com.xuehai.launcher.common.http.request.SessionState;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.qr.LoginQr;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.PurposeEnum;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.provider.core.dto.CPVDUser;
import com.zaze.utils.SharedPrefUtil;
import com.zaze.utils.date.DateUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u0014J\n\u0010\"\u001a\u0004\u0018\u00010\u000eH\u0007J\b\u0010#\u001a\u00020\u0007H\u0007J\b\u0010$\u001a\u00020\u000eH\u0007J\u0006\u0010%\u001a\u00020\u000eJ\u0006\u0010&\u001a\u00020\u000eJ\b\u0010'\u001a\u00020(H\u0007J\u0006\u0010)\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\u0014J\b\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u0004\u0018\u00010\u000eJ\b\u00100\u001a\u0004\u0018\u00010\u000eJ\b\u00101\u001a\u0004\u0018\u00010\u000eJ\r\u00102\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00103J\b\u00104\u001a\u000205H\u0007J\u0006\u00106\u001a\u00020+J\b\u00107\u001a\u00020\u000eH\u0007J\b\u00108\u001a\u00020\u000eH\u0007J\b\u00109\u001a\u00020:H\u0007J\b\u0010;\u001a\u00020\u000eH\u0007J\b\u0010<\u001a\u00020.H\u0002J\b\u0010=\u001a\u00020>H\u0007J\n\u0010?\u001a\u0004\u0018\u00010\u000eH\u0007J\b\u0010@\u001a\u00020:H\u0007J\u0006\u0010A\u001a\u00020\u0005J\b\u0010B\u001a\u00020\u0005H\u0007J\b\u0010C\u001a\u00020\u000eH\u0007J\b\u0010D\u001a\u00020\u000eH\u0007J\b\u0010E\u001a\u00020\u0014H\u0007J\u0006\u0010F\u001a\u00020\u0014J\u0012\u0010G\u001a\u00020\u00142\b\u0010H\u001a\u0004\u0018\u00010\u000eH\u0007J\u0006\u0010I\u001a\u00020\u0014J\b\u0010J\u001a\u00020\u0014H\u0007J\u0006\u0010K\u001a\u00020\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010L\u001a\u00020\u0014H\u0007J\b\u0010M\u001a\u00020\u0014H\u0007J\b\u0010N\u001a\u00020\u0014H\u0007J\u0006\u0010O\u001a\u00020\u0014J\u0006\u0010P\u001a\u00020\u0014J\b\u0010Q\u001a\u00020\u0014H\u0007J\b\u0010R\u001a\u00020\u0014H\u0007J\b\u0010S\u001a\u00020\u0014H\u0007J\b\u0010T\u001a\u00020\u0014H\u0007J\b\u0010U\u001a\u00020\u0014H\u0007J\u0006\u0010V\u001a\u00020\u0014J\b\u0010W\u001a\u00020\u0014H\u0007J\b\u0010X\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010Y\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010Z\u001a\u00020\u0014J\u0006\u0010[\u001a\u00020\u0014J\b\u0010\\\u001a\u00020\u0007H\u0007J\u000e\u0010]\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010^\u001a\u00020 J\u000e\u0010_\u001a\u00020 2\u0006\u0010`\u001a\u00020\u0005J\u000e\u0010a\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010b\u001a\u00020 2\b\u0010c\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010d\u001a\u00020\u0014J\u0018\u0010e\u001a\u00020 2\b\u0010f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010g\u001a\u00020\u000eJ\u000e\u0010h\u001a\u00020 2\u0006\u0010i\u001a\u00020\u0014J\u0006\u0010j\u001a\u00020 J\u0010\u0010k\u001a\u00020 2\b\b\u0002\u0010l\u001a\u00020\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006m"}, d2 = {"Lcom/xuehai/launcher/data/cache/SessionData;", "", "()V", "_controlType", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "accountCache", "Lcom/xuehai/launcher/common/data/entity/Account;", "getAccountCache", "()Lcom/xuehai/launcher/common/data/entity/Account;", "setAccountCache", "(Lcom/xuehai/launcher/common/data/entity/Account;)V", "configSet", "", "", "controlType", "Lkotlinx/coroutines/flow/StateFlow;", "getControlType", "()Lkotlinx/coroutines/flow/StateFlow;", "isHomeActivityTop", "", "loginQr", "Lcom/xuehai/launcher/common/qr/LoginQr;", "getLoginQr", "()Lcom/xuehai/launcher/common/qr/LoginQr;", "setLoginQr", "(Lcom/xuehai/launcher/common/qr/LoginQr;)V", "sessionState", "Lcom/xuehai/launcher/common/http/request/SessionState;", "getSessionState", "canAutoLogin", "clearCache", "", "firstTipModifyPassword", "getAccessToken", "getAccount", "getAccountName", "getAvatarMd5", "getAvatarPath", "getClassIds", "", "getClientName", "getEnableNetwork", "Lcom/xuehai/launcher/common/network/NetworkType;", "getEvaluateControlModeTipsFlag", "getEvaluateSpUtil", "Lcom/zaze/utils/SharedPrefUtil;", "getHotLine", "getJoinSchoolCampusCode", "getJoinSchoolName", "getJoinSchoolStatus", "()Ljava/lang/Integer;", "getLongClassIds", "", "getNetworkType", "getPassword", "getPlatformMode", "getSchoolId", "", "getSchoolName", "getSpUtil", "getSysAuthority", "Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "getUrl", "getUserId", "getUserResourceGrade", "getUserType", "getUserTypeName", "getUsername", "hasLogon", "isCampusCodeScanned", "isConfigEnabled", "configKey", "isCooperationZS", "isDynamicCodeLogin", "isForceJoinSchool", "isLogin", "isNationServiceVersion", "isOnline", "isQiWang", "isSessionEnable", "isStu2B", "isStu2C", "isStudent", "isStudentLauncher", "isTeacher", "isTrusteeship", "isUnderSchoolControl", "managerName", "markAutoLogin", "needShowNegativeScreenGuide", "onlyCampusMode", "reloadAccountInfo", "saveControlType", "saveEvaluateControlModeTipsFlag", "saveUserResourceGrade", "gradeId", "setIsHomeActivityTop", "setPlatformMode", "mode", "shouldTipEditionActivated", "updateAvatar", "avatarPath", "avatarMd5", "updateEditionActivatedTip", "tip", "updateModifyPasswordTipTime", "updateNegativeScreenGuide", "isShow", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SessionData {
    private static final MutableStateFlow<Integer> _controlType;
    private static Account accountCache;
    private static final StateFlow<Integer> controlType;
    private static boolean isHomeActivityTop;
    private static LoginQr loginQr;
    public static final SessionData INSTANCE = new SessionData();
    private static final Set<String> configSet = new HashSet();
    private static final StateFlow<SessionState> sessionState = RealRequest.INSTANCE.getSessionState();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.data.cache.SessionData$saveControlType$1", f = "SessionData.kt", i = {}, l = {419}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final int $controlType;
        int label;

        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$controlType = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$controlType, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SessionData.INSTANCE.getSpUtil().commit("mode_control_type", Boxing.boxInt(this.$controlType));
                this.label = 1;
                if (SessionData._controlType.emit(Boxing.boxInt(this.$controlType), this) == coroutine_suspended) {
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

    static {
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(INSTANCE.getControlType()));
        _controlType = MutableStateFlow;
        controlType = MutableStateFlow;
    }

    private SessionData() {
    }

    @JvmStatic
    public static final String getAccessToken() {
        return getAccount().getAccessToken();
    }

    @JvmStatic
    public static final Account getAccount() {
        Account account = accountCache;
        return account == null ? reloadAccountInfo() : account;
    }

    @JvmStatic
    public static final String getAccountName() {
        String latelyAccountName = ModelFactory.getAccountModel().getLatelyAccountName(1);
        return latelyAccountName == null ? "" : latelyAccountName;
    }

    @JvmStatic
    public static final int[] getClassIds() {
        long[] classIds = getAccount().getClassIds();
        if (classIds != null) {
            ArrayList arrayList = new ArrayList(classIds.length);
            for (long j : classIds) {
                arrayList.add(Integer.valueOf((int) j));
            }
            int[] intArray = CollectionsKt.toIntArray(arrayList);
            if (intArray != null) {
                return intArray;
            }
        }
        return new int[0];
    }

    private final SharedPrefUtil getEvaluateSpUtil() {
        return SharedPrefUtil.INSTANCE.newInstance(BaseApplication.INSTANCE.getInstance(), "evaluate_control");
    }

    @JvmStatic
    public static final long[] getLongClassIds() {
        long[] classIds = getAccount().getClassIds();
        return classIds == null ? new long[0] : classIds;
    }

    @JvmStatic
    public static final String getPassword() {
        String latelyPassword = ModelFactory.getAccountModel().getLatelyPassword(1);
        return latelyPassword == null ? "" : latelyPassword;
    }

    @JvmStatic
    public static final String getPlatformMode() {
        return ClientConfig.INSTANCE.getPlatformMode();
    }

    @JvmStatic
    public static final long getSchoolId() {
        return getAccount().getSchoolId();
    }

    @JvmStatic
    public static final String getSchoolName() {
        String uISchoolName = getAccount().getUISchoolName();
        return uISchoolName == null ? "" : uISchoolName;
    }

    private final SharedPrefUtil getSpUtil() {
        return SharedPrefUtil.INSTANCE.newInstance(BaseApplication.INSTANCE.getInstance(), "user_state");
    }

    @JvmStatic
    public static final SysAuthority getSysAuthority() {
        return ModelFactory.getSystemModel().getSysAuthority();
    }

    @JvmStatic
    public static final String getUrl() {
        return getAccount().getHost();
    }

    @JvmStatic
    public static final long getUserId() {
        return getAccount().getUserId();
    }

    @JvmStatic
    public static final int getUserType() {
        return getAccount().getUserType();
    }

    @JvmStatic
    public static final String getUserTypeName() {
        String userTypeName = UserType.getUserTypeName(getUserType());
        Intrinsics.checkNotNullExpressionValue(userTypeName, "getUserTypeName(getUserType())");
        return userTypeName;
    }

    @JvmStatic
    public static final String getUsername() {
        String userName = getAccount().getUserName();
        return userName == null ? "" : userName;
    }

    @JvmStatic
    public static final boolean hasLogon() {
        return getUserId() > 0;
    }

    @JvmStatic
    public static final boolean isConfigEnabled(String configKey) {
        boolean zContains;
        List<String> isEnabledPermissions;
        String str = configKey;
        if (str == null || str.length() == 0) {
            return false;
        }
        synchronized (configSet) {
            if (configSet.isEmpty() && (isEnabledPermissions = reloadAccountInfo().getIsEnabledPermissions()) != null) {
                Intrinsics.checkNotNullExpressionValue(isEnabledPermissions, "list");
                configSet.addAll(isEnabledPermissions);
            }
            zContains = configSet.contains(configKey);
        }
        return zContains;
    }

    @JvmStatic
    public static final boolean isDynamicCodeLogin() {
        return getAccount().isDynamicCodeLogin();
    }

    @JvmStatic
    public static final boolean isHomeActivityTop() {
        return isHomeActivityTop;
    }

    @JvmStatic
    public static final boolean isLogin() {
        CPVDUser cPVDUserLoadUser = ProviderUtil.loadUser(BaseApplication.INSTANCE.getInstance());
        return cPVDUserLoadUser != null && cPVDUserLoadUser.getLoginStatus() == 1;
    }

    @JvmStatic
    public static final boolean isNationServiceVersion() {
        return Intrinsics.areEqual(getAccount().getServiceVersionCode(), "national_version");
    }

    @JvmStatic
    public static final boolean isOnline() {
        return BaseApplication.INSTANCE.getInstance().isOnline();
    }

    @JvmStatic
    public static final boolean isStu2B() {
        return ClientConfig.INSTANCE.isStudentClient() && ClientConfig.is2B();
    }

    @JvmStatic
    public static final boolean isStu2C() {
        return ClientConfig.INSTANCE.isStudentClient() && ClientConfig.is2C();
    }

    @JvmStatic
    public static final boolean isStudent() {
        return 1 == getUserType();
    }

    @JvmStatic
    public static final boolean isStudentLauncher() {
        return ClientConfig.INSTANCE.isStudentClient();
    }

    @JvmStatic
    public static final boolean isTeacher() {
        return !isStudent();
    }

    @JvmStatic
    public static final boolean isUnderSchoolControl() {
        return ModelFactory.getControlModel().isUnderSchoolControl();
    }

    @JvmStatic
    public static final Account reloadAccountInfo() {
        Account latelyAccount = ModelFactory.getAccountModel().getLatelyAccount();
        accountCache = latelyAccount;
        return latelyAccount == null ? new Account() : latelyAccount;
    }

    public static void updateNegativeScreenGuide$default(SessionData sessionData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sessionData.updateNegativeScreenGuide(z);
    }

    public final boolean canAutoLogin() {
        return isLogin() && ClientConfig.INSTANCE.autoLoginVersion() <= ((Number) getSpUtil().get("autoLoginVersion", 0)).intValue();
    }

    public final void clearCache() {
        accountCache = null;
        synchronized (configSet) {
            configSet.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean firstTipModifyPassword() {
        return DayUtils.floorToDayStart(((Number) getSpUtil().get("tip_modify_password_time", 0L)).longValue()) != DayUtils.floorToDayStart(System.currentTimeMillis());
    }

    public final Account getAccountCache() {
        return accountCache;
    }

    public final String getAvatarMd5() {
        String avatarMd5 = getAccount().getAvatarMd5();
        return avatarMd5 == null ? "" : avatarMd5;
    }

    public final String getAvatarPath() {
        String avatarPath = getAccount().getAvatarPath();
        return avatarPath == null ? "" : avatarPath;
    }

    public final String getClientName() {
        return ClientConfig.INSTANCE.getClientName();
    }

    public final int getControlType() {
        return ((Number) getSpUtil().get("mode_control_type", -1)).intValue();
    }

    public final StateFlow<Integer> m908getControlType() {
        return controlType;
    }

    public final NetworkType getEnableNetwork() {
        NetworkType networkType = getNetworkType();
        return networkType.getIsAvailable() ? networkType : NetworkType.Null.INSTANCE;
    }

    public final boolean getEvaluateControlModeTipsFlag() {
        long dayStart = DateUtil.getDayStart(System.currentTimeMillis());
        return ((Boolean) getEvaluateSpUtil().get("evaluate_control_mode_" + dayStart, false)).booleanValue();
    }

    public final String getHotLine() {
        return getAccount().getHotLine();
    }

    public final String getJoinSchoolCampusCode() {
        return getAccount().getJoinSchoolCampusCode();
    }

    public final String getJoinSchoolName() {
        return getAccount().getJoinSchoolName();
    }

    public final Integer getJoinSchoolStatus() {
        return getAccount().getJoinSchoolApplicationStatus();
    }

    public final LoginQr getLoginQr() {
        return loginQr;
    }

    public final NetworkType getNetworkType() {
        return BaseApplication.INSTANCE.getInstance().getNetworkType();
    }

    public final StateFlow<SessionState> getSessionState() {
        return sessionState;
    }

    public final int getUserResourceGrade() {
        return ((Number) getSpUtil().get("user_resource_select_grade", -1)).intValue();
    }

    public final boolean isCampusCodeScanned() {
        return getAccount().isCampusCodeScanned();
    }

    public final boolean isCooperationZS() {
        return PurposeEnum.isCooperationZS(getAccount().getPurpose());
    }

    public final boolean isForceJoinSchool() {
        return getAccount().isForceJoinSchool();
    }

    public final boolean isQiWang() {
        return PurposeEnum.isQiWang(getAccount().getPurpose());
    }

    public final boolean isSessionEnable() {
        return Intrinsics.areEqual(sessionState.getValue(), SessionState.Enable.INSTANCE);
    }

    public final boolean isTrusteeship() {
        return PurposeEnum.isTrusteeship(getAccount().getPurpose());
    }

    public final String managerName() {
        return getAccount().getManagerName();
    }

    public final void markAutoLogin(boolean canAutoLogin) {
        getSpUtil().commit("autoLoginVersion", Integer.valueOf(canAutoLogin ? ClientConfig.INSTANCE.autoLoginVersion() : 0));
    }

    public final boolean needShowNegativeScreenGuide() {
        return ((Boolean) getSpUtil().get("negative_screen_guide", true)).booleanValue();
    }

    public final boolean onlyCampusMode() {
        return getAccount().isOnlyCampusMode();
    }

    public final void saveControlType(int controlType2) {
        ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass1(controlType2, null));
    }

    public final void saveEvaluateControlModeTipsFlag() {
        long dayStart = DateUtil.getDayStart(System.currentTimeMillis());
        getEvaluateSpUtil().getSharedPreferences().edit().clear().putBoolean("evaluate_control_mode_" + dayStart, true).apply();
    }

    public final void saveUserResourceGrade(int gradeId) {
        getSpUtil().commit("user_resource_select_grade", Integer.valueOf(gradeId));
    }

    public final void setAccountCache(Account account) {
        accountCache = account;
    }

    public final void setIsHomeActivityTop(boolean isHomeActivityTop2) {
        MyLog.d("[Lc]::", "isHomeActivityTop: " + isHomeActivityTop2);
        isHomeActivityTop = isHomeActivityTop2;
    }

    public final void setLoginQr(LoginQr loginQr2) {
        loginQr = loginQr2;
    }

    public final void setPlatformMode(String mode) {
        ClientConfig clientConfig = ClientConfig.INSTANCE;
        Intrinsics.checkNotNull(mode);
        clientConfig.setPlatformMode(mode);
        ProviderUtil.exit();
        clearCache();
    }

    public final boolean shouldTipEditionActivated() {
        return ((Boolean) getSpUtil().get("tip_edition_activated-" + getUserId(), true)).booleanValue();
    }

    public final void updateAvatar(String avatarPath, String avatarMd5) {
        Intrinsics.checkNotNullParameter(avatarMd5, "avatarMd5");
        Account account = getAccount();
        account.setAvatarPath(avatarPath);
        account.setAvatarMd5(avatarMd5);
    }

    public final void updateEditionActivatedTip(boolean tip) {
        getSpUtil().commit("tip_edition_activated-" + getUserId(), Boolean.valueOf(tip));
    }

    public final void updateModifyPasswordTipTime() {
        getSpUtil().commit("tip_modify_password_time", Long.valueOf(DayUtils.floorToDayStart(System.currentTimeMillis())));
    }

    public final void updateNegativeScreenGuide(boolean isShow) {
        getSpUtil().commit("negative_screen_guide", Boolean.valueOf(isShow));
    }
}
