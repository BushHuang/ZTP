package com.xuehai.launcher.user.login;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.tencent.mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.mm.opensdk.diffdev.OAuthListener;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.PwdChangeSwitch;
import com.xuehai.launcher.common.data.entity.WxSignatureInfoEntity;
import com.xuehai.launcher.common.device.DeviceManager;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.SystemModel;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.dialog.DialogFactory;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.utils.PasswordCheckUtil;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.data.entity.WeChatLoginException;
import com.xuehai.launcher.data.entity.WeChatResultStatus;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.SecretUtil;
import com.xuehai.launcher.data.util.SharePreferencesUtil;
import com.xuehai.launcher.data.util.WxHandlerUtils;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.manager.CheckSpecialPermissionViewModel;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.LoginUtil;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.SignatureRepository;
import com.xuehai.launcher.user.data.UserRepository;
import com.xuehai.launcher.user.protocol.ProtocolActivity;
import com.xuehai.system.mdm.ZTYLoginStatus;
import com.zaze.utils.JsonUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0095\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010I\u001a\u000204J\u0010\u0010J\u001a\u0002042\u0006\u0010K\u001a\u00020LH\u0002J\u0006\u0010M\u001a\u000204J\u001e\u0010N\u001a\u0002042\u0006\u0010O\u001a\u00020\u00172\f\u0010P\u001a\b\u0012\u0004\u0012\u0002040QH\u0002J\u0006\u0010R\u001a\u00020\u0013J\u001c\u0010S\u001a\u0002042\b\u0010O\u001a\u0004\u0018\u00010\u00172\b\u0010T\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010U\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0017H\u0002J\b\u0010V\u001a\u00020\u0013H\u0002J\u0010\u0010W\u001a\u00020\u00132\u0006\u0010K\u001a\u00020LH\u0002J(\u0010X\u001a\u0002042\u0006\u0010O\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010\r2\f\u0010P\u001a\b\u0012\u0004\u0012\u0002040QH\u0002J\u0006\u0010Y\u001a\u000204J&\u0010Z\u001a\u0002042\u001c\u0010[\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0]j\b\u0012\u0004\u0012\u00020\r`^0\\H\u0002J\b\u0010_\u001a\u000204H\u0002J\u0010\u0010`\u001a\u0002042\u0006\u0010a\u001a\u00020\rH\u0002J\b\u0010b\u001a\u000204H\u0002J\u0006\u0010c\u001a\u000204J\u0017\u0010d\u001a\u0002042\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010fJ\u000e\u0010g\u001a\u0002042\u0006\u0010K\u001a\u00020LJ\u0006\u0010h\u001a\u000204J\u0010\u0010i\u001a\u0002042\u0006\u0010j\u001a\u00020kH\u0002J\u0018\u0010l\u001a\u0002042\u0006\u0010m\u001a\u00020\r2\u0006\u0010T\u001a\u00020\rH\u0002J\u000e\u0010n\u001a\u0002042\u0006\u0010O\u001a\u00020\u0017J \u0010o\u001a\u0002042\u0006\u0010p\u001a\u00020\"2\u0006\u0010q\u001a\u00020\"2\b\u0010r\u001a\u0004\u0018\u00010sJ\b\u0010t\u001a\u000204H\u0002J\u000e\u0010u\u001a\u0002042\u0006\u0010v\u001a\u00020\rJ\u0018\u0010w\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\r2\u0006\u0010T\u001a\u00020\rH\u0002J\u0010\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020\u0013H\u0002J\u0010\u0010{\u001a\u0002042\u0006\u0010O\u001a\u00020\u0017H\u0002J\u0010\u0010|\u001a\u00020y2\u0006\u0010O\u001a\u00020\u0017H\u0002J\u0010\u0010}\u001a\u0002042\u0006\u0010~\u001a\u00020\"H\u0002J\u0011\u0010\u007f\u001a\u0002042\u0007\u0010\u0080\u0001\u001a\u00020-H\u0002J\u0007\u0010\u0081\u0001\u001a\u000204J\u0012\u0010\u0082\u0001\u001a\u0002042\u0007\u0010\u0083\u0001\u001a\u00020\rH\u0002J\u0007\u0010\u0084\u0001\u001a\u000204J\u0010\u0010\u0085\u0001\u001a\u0002042\u0007\u0010\u0086\u0001\u001a\u00020\"J\u0007\u0010\u0087\u0001\u001a\u000204J\u0007\u0010\u0088\u0001\u001a\u000204J\u0015\u0010\u0089\u0001\u001a\u0002042\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0002J\t\u0010\u008c\u0001\u001a\u000204H\u0002J\u0011\u0010\u008d\u0001\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0017H\u0002J\u0018\u0010\u008e\u0001\u001a\u0002042\u0007\u0010\u008f\u0001\u001a\u00020\u00102\u0006\u0010~\u001a\u00020\"J\u0016\u0010\u0090\u0001\u001a\u0002042\u000b\b\u0002\u0010\u0091\u0001\u001a\u0004\u0018\u00010\rH\u0002J\t\u0010\u0092\u0001\u001a\u000204H\u0002J\u0011\u0010\u0093\u0001\u001a\u0002042\u0006\u0010O\u001a\u00020\u0017H\u0002J\u0011\u0010\u0094\u0001\u001a\u0002042\u0006\u0010a\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001f0\u001a¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u000bR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u000bR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u000bR\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000bR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u000bR\u0017\u00108\u001a\b\u0012\u0004\u0012\u0002040\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u000bR\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u000bR\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u000bR\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u001a¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u001c¨\u0006\u0096\u0001"}, d2 = {"Lcom/xuehai/launcher/user/login/LoginViewModel;", "Lcom/xuehai/launcher/user/login/StuLoginViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "activeAdmin", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "Ljava/lang/Void;", "getActiveAdmin", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "curSecretKey", "", "currentLoginModes", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/user/login/LoginMode;", "Lkotlin/collections/ArrayList;", "hasHistorySecretKey", "", "inputMode", "Lcom/xuehai/launcher/user/login/InputMode;", "latelyAccount", "Lcom/xuehai/launcher/common/data/entity/Account;", "latelyAccountName", "latelyLoginModelData", "Landroidx/lifecycle/MutableLiveData;", "getLatelyLoginModelData", "()Landroidx/lifecycle/MutableLiveData;", "latelyPassword", "loginModesData", "", "getLoginModesData", "mdmClientTime", "", "getMdmClientTime", "()I", "setMdmClientTime", "(I)V", "networkType", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/network/NetworkType;", "getNetworkType", "()Lkotlinx/coroutines/flow/Flow;", "retryQrCodeData", "Lcom/xuehai/launcher/data/entity/WeChatResultStatus;", "getRetryQrCodeData", "showLocalKey", "getShowLocalKey", "showRedPoint", "getShowRedPoint", "showSpecialPermission", "", "getShowSpecialPermission", "showSwitchPlatformMode", "getShowSwitchPlatformMode", "showVerifyDeviceDialog", "getShowVerifyDeviceDialog", "signatureInfo", "Lcom/xuehai/launcher/data/entity/SignatureInfo;", "signatureRepository", "Lcom/xuehai/launcher/user/data/SignatureRepository;", "skipToMdmVerify", "getSkipToMdmVerify", "updateCheckModeTask", "Ljava/lang/Runnable;", "userAgreementVisible", "getUserAgreementVisible", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "weChatLoginQrCodeData", "Landroid/graphics/Bitmap;", "getWeChatLoginQrCodeData", "a", "actualOnlineLogin", "loginRequest", "Lcom/xuehai/launcher/data/entity/LoginRequest;", "b", "checkAccountTransition", "account", "doNext", "Lkotlin/Function0;", "checkAndActiveAdmin", "checkLoginAccount", "password", "checkLoginReturn", "checkMDM", "checkNetStatus", "checkPasswordSecurity", "clearBlackApp", "clearBlackAppBySdk", "observable", "Lio/reactivex/Observable;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "clearInputMode", "deviceIdentify", "authCode", "doOnlineConfig", "loadLocalCache", "loadLoginModes", "isShowTianYi", "(Ljava/lang/Boolean;)V", "login", "loginByAppWeChatQrCode", "loginError", "e", "", "loginOffline", "accountName", "loginSuccess", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "openWifi", "processUserAgreement", "inputAccountName", "realLoginOffline", "replenishMessageDialog", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "needModifyPassword", "reqSignatureStatus", "resetPasswordDialog", "resortLoginModeIcons", "position", "retryQrCode", "message", "selectWifi", "showReminder", "content", "showUserAgreement", "skipToSignature", "partsStatus", "startNetCheck", "startSettings", "startShowWeChatCode", "result", "Lcom/xuehai/launcher/common/data/entity/WxSignatureInfoEntity;", "studentGraduated", "studentTipDialog", "switchLoginMode", "loginMode", "toDeveloper", "token", "toHome", "verifyLoginSuccess", "wechatQrLogin", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginViewModel extends StuLoginViewModel {
    public static final int MAX_MDM_CLIENT_TIME = 3;
    public static final int REQUEST_CODE_REMINDER_TO_PAY = 10012;
    public static final int REQUEST_CODE_SIGNATURE = 10010;
    public static final int REQUEST_CODE_USER_AGREEMENT = 10013;
    public static final int REQUEST_CODE_USER_GRADUATED = 10014;
    public static final int REQUEST_CODE_WECHAT_BIND = 10015;
    private final AccountRepository accountRepository;
    private final SingleLiveEvent<Void> activeAdmin;
    private String curSecretKey;
    private final ArrayList<LoginMode> currentLoginModes;
    private boolean hasHistorySecretKey;
    private final InputMode inputMode;
    private Account latelyAccount;
    private String latelyAccountName;
    private final MutableLiveData<LoginMode> latelyLoginModelData;
    private String latelyPassword;
    private final MutableLiveData<List<LoginMode>> loginModesData;
    private int mdmClientTime;
    private final Flow<NetworkType> networkType;
    private final SingleLiveEvent<WeChatResultStatus> retryQrCodeData;
    private final SingleLiveEvent<String> showLocalKey;
    private final SingleLiveEvent<Boolean> showRedPoint;
    private final SingleLiveEvent<Unit> showSpecialPermission;
    private final SingleLiveEvent<Boolean> showSwitchPlatformMode;
    private final SingleLiveEvent<Unit> showVerifyDeviceDialog;
    private SignatureInfo signatureInfo;
    private final SignatureRepository signatureRepository;
    private final SingleLiveEvent<Void> skipToMdmVerify;
    private final Runnable updateCheckModeTask;
    private final SingleLiveEvent<Boolean> userAgreementVisible;
    private final UserRepository userRepository;
    private final MutableLiveData<Bitmap> weChatLoginQrCodeData;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$loadLocalCache$1", f = "LoginViewModel.kt", i = {}, l = {215, 229}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$loadLocalCache$1$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final LoginViewModel this$0;

            C01551(LoginViewModel loginViewModel, Continuation<? super C01551> continuation) {
                super(2, continuation);
                this.this$0 = loginViewModel;
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01551(this.this$0, continuation);
            }

            @Override
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProviderUtil.markLoginOut();
                LoginViewModel loginViewModel = this.this$0;
                loginViewModel.latelyAccount = loginViewModel.accountRepository.getLatelyAccount();
                LoginViewModel loginViewModel2 = this.this$0;
                loginViewModel2.latelyAccountName = loginViewModel2.accountRepository.getLatelyAccountName(1);
                LoginViewModel loginViewModel3 = this.this$0;
                loginViewModel3.latelyPassword = loginViewModel3.accountRepository.getLatelyPassword(1);
                this.this$0.curSecretKey = ModelFactory.getMdmModel().getSecretKeyLocalSpecial();
                LoginViewModel loginViewModel4 = this.this$0;
                String str = loginViewModel4.curSecretKey;
                loginViewModel4.hasHistorySecretKey = !(str == null || str.length() == 0);
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginViewModel.this.new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new C01551(LoginViewModel.this, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    LiveDataExtKt.set(LoginViewModel.this.get_showQRScanner(), Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                    NetworkUtil.INSTANCE.refreshNetwork(LoginViewModel.this.getApplication(), true);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            LoginViewModel.this.getShowSwitchPlatformMode().setValue(Boxing.boxBoolean(LoginViewModel.this.userRepository.getTenants().size() > 1));
            this.label = 2;
            obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new LoginViewModel$loadLocalCache$1$qrEnable$1(LoginViewModel.this, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            LiveDataExtKt.set(LoginViewModel.this.get_showQRScanner(), Boxing.boxBoolean(((Boolean) obj).booleanValue()));
            NetworkUtil.INSTANCE.refreshNetwork(LoginViewModel.this.getApplication(), true);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$loadLoginModes$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Boolean $isShowTianYi;
        int label;

        AnonymousClass1(Boolean bool, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isShowTianYi = bool;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginViewModel.this.new AnonymousClass1(this.$isShowTianYi, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LoginViewModel.this.currentLoginModes.clear();
            ArrayList arrayList = LoginViewModel.this.currentLoginModes;
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = this.$isShowTianYi;
            arrayList2.add(new LoginMode(5, R.mipmap.ic_login_user, new LoginByAccountFragment()));
            if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
                arrayList2.add(new LoginMode(15, R.mipmap.logo_tianyi, new LoginByAccountFragment()));
            }
            arrayList.addAll(arrayList2);
            int loginMode = LoginViewModel.this.accountRepository.getLoginMode();
            ArrayList arrayList3 = LoginViewModel.this.currentLoginModes;
            LoginViewModel loginViewModel = LoginViewModel.this;
            int i = 0;
            for (Object obj2 : arrayList3) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LoginMode loginMode2 = (LoginMode) obj2;
                if (loginMode2.getLoginType() == loginMode) {
                    loginViewModel.switchLoginMode(loginMode2, i);
                    return Unit.INSTANCE;
                }
                i = i2;
            }
            LoginViewModel loginViewModel2 = LoginViewModel.this;
            Object obj3 = loginViewModel2.currentLoginModes.get(0);
            Intrinsics.checkNotNullExpressionValue(obj3, "currentLoginModes[0]");
            loginViewModel2.switchLoginMode((LoginMode) obj3, 0);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$login$1", f = "LoginViewModel.kt", i = {0}, l = {265, 288}, m = "invokeSuspend", n = {"accountName"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final LoginRequest $loginRequest;
        Object L$0;
        int label;

        AnonymousClass1(LoginRequest loginRequest, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loginRequest = loginRequest;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginViewModel.this.new AnonymousClass1(this.$loginRequest, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            String accountName;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = LoginViewModel.this.inputMode.isDefault() || (LoginViewModel.this.inputMode.isDev() && !LoginViewModel.this.hasHistorySecretKey);
                LoginViewModel.this.clearInputMode();
                if (!LoginViewModel.this.checkMDM()) {
                    AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                    return Unit.INSTANCE;
                }
                if (this.$loginRequest.isPasswordLogin()) {
                    accountName = this.$loginRequest.getAccountName();
                    if (PolicyManager.getDeviceManagerPolicyProxy().verifyDevelopToken(accountName, 1)) {
                        AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                        LoginViewModel.this.reqScanAbility();
                        return Unit.INSTANCE;
                    }
                    LoginViewModel.this.showProgress("加载中...");
                    this.L$0 = accountName;
                    this.label = 1;
                    obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getRequestDispatcher(), new LoginViewModel$login$1$isBrushCode$1(LoginViewModel.this, accountName, z, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                LauncherUtil.INSTANCE.initInputMethod();
                if (LoginViewModel.this.checkAndActiveAdmin()) {
                    AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                    return Unit.INSTANCE;
                }
                if (!LoginViewModel.this.checkNetStatus(this.$loginRequest)) {
                    AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                    return Unit.INSTANCE;
                }
                this.L$0 = null;
                this.label = 2;
                obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new LoginViewModel$login$1$checkSdcardIsFull$1(null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        if (LoginUtil.checkLoginFormat(this.$loginRequest)) {
                            LoginViewModel.this.actualOnlineLogin(this.$loginRequest);
                            return Unit.INSTANCE;
                        }
                        AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                        return Unit.INSTANCE;
                    }
                    SingleLiveEvent tipDialog = LoginViewModel.this.getTipDialog();
                    DialogProvider.Builder builderCreateStorageFullDialog = DialogFactory.INSTANCE.createStorageFullDialog();
                    final LoginViewModel loginViewModel = LoginViewModel.this;
                    DialogProvider.Builder builderPositive$default = DialogProvider.Builder.positive$default(builderCreateStorageFullDialog, null, new Function1<View, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(View view) {
                            invoke2(view);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(View view) {
                            Intrinsics.checkNotNullParameter(view, "it");
                            LiveDataExtKt.set(loginViewModel.getPostcard(), ZRouter.build("/application/storage"));
                        }
                    }, 1, null);
                    final LoginViewModel loginViewModel2 = LoginViewModel.this;
                    final LoginRequest loginRequest = this.$loginRequest;
                    LiveDataExtKt.set(tipDialog, DialogProvider.Builder.negative$default(builderPositive$default, null, new Function1<View, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(View view) {
                            invoke2(view);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(View view) {
                            Intrinsics.checkNotNullParameter(view, "it");
                            loginViewModel2.actualOnlineLogin(loginRequest);
                        }
                    }, 1, null));
                    AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                    return Unit.INSTANCE;
                }
                accountName = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                LoginViewModel.this.toDeveloper(accountName);
                AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                return Unit.INSTANCE;
            }
            LauncherUtil.INSTANCE.initInputMethod();
            if (LoginViewModel.this.checkAndActiveAdmin()) {
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$loginSuccess$1", f = "LoginViewModel.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Account $account;
        int label;

        AnonymousClass1(Account account, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$account = account;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginViewModel.this.new AnonymousClass1(this.$account, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadManager.start();
                SessionData.INSTANCE.setLoginQr(null);
                SystemModel.DefaultImpls.registerDevice$default(ModelFactory.getSystemModel(), null, 1, null);
                this.label = 1;
                obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new LoginViewModel$loginSuccess$1$needToSign$1(LoginViewModel.this, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                LoginViewModel.this.reqSignatureStatus(this.$account);
            } else {
                LoginViewModel.this.verifyLoginSuccess(this.$account);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$switchLoginMode$2", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final LoginMode $loginMode;
        final int $position;
        int label;

        AnonymousClass2(LoginMode loginMode, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$loginMode = loginMode;
            this.$position = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginViewModel.this.new AnonymousClass2(this.$loginMode, this.$position, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (LoginViewModel.this.accountRepository.getLoginMode() != this.$loginMode.getLoginType()) {
                LoginViewModel.this.accountRepository.switchLoginMode(this.$loginMode.getLoginType());
            }
            LiveDataExtKt.set(LoginViewModel.this.getLatelyLoginModelData(), this.$loginMode);
            LoginViewModel.this.resortLoginModeIcons(this.$position);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginViewModel$toHome$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginViewModel.this.new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Account account = LoginViewModel.this.latelyAccount;
            if (!(account != null && account.isAgreementSigned())) {
                SessionData.INSTANCE.markAutoLogin(false);
                SingleLiveEvent tipDialog = LoginViewModel.this.getTipDialog();
                DialogProvider.Builder builderMessage$default = DialogProvider.Builder.message$default(new DialogProvider.Builder().title("温馨提示"), "如您是未满18周岁用户，请您的法定监护人同意后继续使用智通云。", 0, 2, null);
                final LoginViewModel loginViewModel = LoginViewModel.this;
                tipDialog.postValue(builderMessage$default.positive("我知道了", new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        SingleLiveEvent postcard = loginViewModel.getPostcard();
                        Postcard postcardBuild$default = ZRouter.build$default(ProtocolActivity.class, null, 2, null);
                        postcardBuild$default.setFinish(true);
                        LiveDataExtKt.set(postcard, postcardBuild$default);
                    }
                }));
            } else {
                SessionData.INSTANCE.markAutoLogin(true);
                SingleLiveEvent postcard = LoginViewModel.this.getPostcard();
                Postcard postcard2 = new Postcard("/app/home");
                postcard2.setFinish(true);
                LiveDataExtKt.set(postcard, postcard2);
            }
            return Unit.INSTANCE;
        }
    }

    public LoginViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.signatureRepository = new SignatureRepository();
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
        this.weChatLoginQrCodeData = new MutableLiveData<>();
        this.retryQrCodeData = new SingleLiveEvent<>();
        this.showVerifyDeviceDialog = new SingleLiveEvent<>();
        this.showSpecialPermission = new SingleLiveEvent<>();
        this.activeAdmin = new SingleLiveEvent<>();
        this.userAgreementVisible = new SingleLiveEvent<>();
        this.showSwitchPlatformMode = new SingleLiveEvent<>();
        this.latelyLoginModelData = new MutableLiveData<>();
        this.loginModesData = new MutableLiveData<>();
        this.currentLoginModes = new ArrayList<>();
        this.skipToMdmVerify = new SingleLiveEvent<>();
        this.inputMode = new InputMode();
        this.showLocalKey = new SingleLiveEvent<>();
        this.showRedPoint = new SingleLiveEvent<>();
        this.updateCheckModeTask = new Runnable() {
            @Override
            public final void run() {
                LoginViewModel.m1368updateCheckModeTask$lambda0(this.f$0);
            }
        };
        this.networkType = NetworkUtil.INSTANCE.getNetworkType();
    }

    private final void actualOnlineLogin(final LoginRequest loginRequest) {
        showProgress(R.string.user_login_waiting);
        this.accountRepository.userLogin(loginRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<Account>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                LoginViewModel.this.loginError(e);
            }

            @Override
            public void onNext(Account result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (!LoginViewModel.this.checkLoginReturn(result)) {
                    AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                } else {
                    SharePreferencesUtil.put("isCheckSystemUpdate", true);
                    LoginViewModel.this.checkLoginAccount(result, loginRequest.getPassword());
                }
            }
        });
    }

    private final void checkAccountTransition(Account account, final Function0<Unit> doNext) {
        if (account.isAccountTransition()) {
            String upgradeUsernameMessage = account.getUpgradeUsernameMessage();
            if (!(upgradeUsernameMessage == null || upgradeUsernameMessage.length() == 0)) {
                LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.message$default(new DialogProvider.Builder(), account.getUpgradeUsernameMessage(), 0, 2, null).cancelable(false).positive(getString(R.string.sure), new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        doNext.invoke();
                    }
                }));
                return;
            }
        }
        doNext.invoke();
    }

    private final void checkLoginAccount(final Account account, String password) {
        if (account == null) {
            loginError(new NullPointerException("未获取到账号信息"));
            return;
        }
        LoginMode loginMode = (LoginMode) LiveDataExtKt.get(this.latelyLoginModelData);
        Integer numValueOf = loginMode != null ? Integer.valueOf(loginMode.getLoginType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 5) {
            checkPasswordSecurity(account, password, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    final LoginViewModel loginViewModel = LoginViewModel.this;
                    final Account account2 = account;
                    loginViewModel.checkAccountTransition(account2, new Function0<Unit>() {
                        {
                            super(0);
                        }

                        @Override
                        public Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        public final void invoke2() {
                            loginViewModel.loginSuccess(account2);
                        }
                    });
                }
            });
        } else {
            loginSuccess(account);
        }
    }

    private final boolean checkLoginReturn(Account account) {
        if (account.isStudentGraduated()) {
            studentGraduated();
            return false;
        }
        this.latelyAccount = account;
        String accountExpireRemindContent = account.getAccountExpireRemindContent();
        if (!(accountExpireRemindContent == null || accountExpireRemindContent.length() == 0)) {
            String accountExpireRemindContent2 = account.getAccountExpireRemindContent();
            Intrinsics.checkNotNullExpressionValue(accountExpireRemindContent2, "account.accountExpireRemindContent");
            showReminder(accountExpireRemindContent2);
            return false;
        }
        if (!account.isActivated()) {
            SessionData.INSTANCE.markAutoLogin(false);
            LiveDataExtKt.action(this.showVerifyDeviceDialog);
            return false;
        }
        if (CheckSpecialPermissionViewModel.INSTANCE.checkFloatWindowPermission(getApplication())) {
            return true;
        }
        LiveDataExtKt.action(this.showSpecialPermission);
        return false;
    }

    private final boolean checkMDM() {
        if (!PolicyManager.INSTANCE.checkEnvironment()) {
            LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder().title("设备安全提示"), "智通云运行异常，请联系学海老师", 0, 2, null), "确定", null, 2, null));
            return false;
        }
        if (PolicyManager.INSTANCE.isMdmServiceAlive()) {
            return true;
        }
        if (this.mdmClientTime >= 3) {
            LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.message$default(new DialogProvider.Builder().title("设备安全提示"), "智通云运行异常，请重启应用或前往安全页并联系学海老师", 0, 2, null).positive("前往安全页", new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    LiveDataExtKt.action(LoginViewModel.this.getSkipToMdmVerify());
                }
            }).negative("重启应用", new Function1<View, Unit>() {
                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    System.exit(0);
                }
            }));
        } else {
            LiveDataExtKt.set(getShowMessage(), "MDM未连接，正在尝试重连");
            this.mdmClientTime++;
        }
        PolicyManager.INSTANCE.registerMdm();
        return false;
    }

    private final boolean checkNetStatus(final LoginRequest loginRequest) {
        NetworkType enableNetwork = SessionData.INSTANCE.getEnableNetwork();
        if (enableNetwork instanceof NetworkType.Null) {
            BuryDetail.onClick("10006");
            DialogProvider.Builder builderNegative = DialogProvider.Builder.message$default(new DialogProvider.Builder(), getString(R.string.wifi_offline_warn), 0, 2, null).negative("连接网络", new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    this.this$0.openWifi();
                }
            });
            if (loginRequest.isPasswordLogin()) {
                builderNegative.positive("离线登录", new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) throws Throwable {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) throws Throwable {
                        Intrinsics.checkNotNullParameter(view, "it");
                        LoginViewModel.this.loginOffline(loginRequest.getAccountName(), loginRequest.getPassword());
                    }
                });
            }
            LiveDataExtKt.set(getTipDialog(), builderNegative);
            return false;
        }
        if (enableNetwork instanceof NetworkType.Wifi) {
            return true;
        }
        if (!(enableNetwork instanceof NetworkType.Mobile)) {
            throw new NoWhenBranchMatchedException();
        }
        LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), getString(R.string.mobile_in_use_warn), 0, 2, null).positive("使用流量", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                LoginViewModel.this.actualOnlineLogin(loginRequest);
            }
        }), "暂不继续", null, 2, null));
        return false;
    }

    private final void checkPasswordSecurity(Account account, String password, final Function0<Unit> doNext) {
        String str = password;
        if (!(str == null || str.length() == 0) && !PasswordCheckUtil.validateSimple(password)) {
            DialogProvider.Builder builderCancelable = DialogProvider.Builder.message$default(new DialogProvider.Builder().title("账号安全提示"), "你的密码安全强度较弱，为保障账号安全，请修改密码。", 0, 2, null).cancelable(false);
            if (account.needForceModifyPassword()) {
                builderCancelable.positive("立即修改", new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                        LiveDataExtKt.set(LoginViewModel.this.getPostcard(), ZRouter.build("/user/password/modify"));
                    }
                });
                LiveDataExtKt.set(getTipDialog(), builderCancelable);
                return;
            } else if (account.needHintModifyPassword()) {
                builderCancelable.positive("我知道了", new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        doNext.invoke();
                    }
                });
                LiveDataExtKt.set(getTipDialog(), builderCancelable);
                return;
            }
        }
        doNext.invoke();
    }

    private final void clearBlackAppBySdk(Observable<HashSet<String>> observable) {
        observable.observeOn(ThreadPlugins.installScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return LoginViewModel.m1365clearBlackAppBySdk$lambda17((HashSet) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return LoginViewModel.m1366clearBlackAppBySdk$lambda18((Unit) obj);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }

    private static final Unit m1365clearBlackAppBySdk$lambda17(HashSet hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "blackList");
        HashSet<String> fixAppWhiteList = ModelFactory.getMdmModel().getFixAppWhiteList();
        List<AppInfo> userNeedInstallAppList = ModelFactory.getAppModel().getUserNeedInstallAppList();
        if (userNeedInstallAppList == null || userNeedInstallAppList.isEmpty()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.all_xh_app_package_name);
                Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta….all_xh_app_package_name)");
                Set set = ArraysKt.toSet(stringArray);
                fixAppWhiteList.addAll(set);
                Result.m1512constructorimpl(Boolean.valueOf(hashSet.removeAll(set)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
        }
        for (AppShortcut appShortcut : ApplicationManager.getInstalledApps().values()) {
            String packageName = appShortcut.getPackageName();
            if (hashSet.contains(packageName)) {
                if (appShortcut.isSystemApp()) {
                    PolicyManager.getApplicationPolicyProxy().setDisableApplication(packageName);
                } else {
                    PolicyManager.getApplicationPolicyProxy().uninstallApplication(packageName);
                }
            } else if (!fixAppWhiteList.contains(packageName)) {
                PolicyManager.getApplicationPolicyProxy().setEnableApplication(packageName);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit m1366clearBlackAppBySdk$lambda18(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        ModelFactory.getMdmModel().runUserMdmRules();
        return Unit.INSTANCE;
    }

    private final void clearInputMode() {
        this.inputMode.clear();
        LiveDataExtKt.set(this.showLocalKey, null);
        LiveDataExtKt.set(this.showRedPoint, false);
    }

    private final void deviceIdentify(String authCode) {
        showProgress("正在认证设备...");
        ModelFactory.getSystemModel().deviceIdentify(authCode).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
            @Override
            public void onComplete() {
                super.onComplete();
                AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(LoginViewModel.this.getShowMessage(), "认证设备失败 : " + e.getMessage());
            }

            @Override
            public void onNext(LResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (result.isSuccessful()) {
                    LiveDataExtKt.set(LoginViewModel.this.getShowMessage(), "认证设备成功");
                    return;
                }
                LiveDataExtKt.set(LoginViewModel.this.getShowMessage(), "认证设备失败 : " + result.getResponseBody() + '(' + result.getCode() + ')');
            }
        });
    }

    private final void doOnlineConfig() {
        if (DeviceSupportCompat.INSTANCE.isSDKSupport()) {
            PolicyManager.getRestrictionPolicyProxy().allowOTAUpgrade(SessionData.isConfigEnabled("IS_OTA_ENABLED"));
        }
    }

    public static void loadLoginModes$default(LoginViewModel loginViewModel, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = false;
        }
        loginViewModel.loadLoginModes(bool);
    }

    private final void loginError(Throwable e) {
        if (!(e instanceof ResponseException)) {
            if (e instanceof DeadObjectException) {
                LiveDataExtKt.set(getShowMessage(), "登录失败:\n请结束平台进程后重试");
                return;
            }
            LiveDataExtKt.set(getShowMessage(), "登录失败:" + e.getMessage());
            return;
        }
        SingleLiveEvent<DialogProvider.Builder> tipDialog = getTipDialog();
        DialogProvider.Builder builder = new DialogProvider.Builder();
        StringBuilder sb = new StringBuilder();
        ResponseException responseException = (ResponseException) e;
        sb.append(responseException.getResponse().getResponseBody());
        sb.append("\n(");
        sb.append(responseException.getResponse().getCode());
        sb.append(')');
        LiveDataExtKt.set(tipDialog, DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(builder, sb.toString(), 0, 2, null), null, null, 3, null));
    }

    private final void loginOffline(String accountName, String password) throws Throwable {
        BuryDetail.loginOffline(this.userRepository.isRememberPassword(), realLoginOffline(accountName, password));
    }

    private final void openWifi() {
        SpecialApp.INSTANCE.startConnectWifi(getApplication(), new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                LoginViewModel.this.showProgress(str);
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
            }
        });
    }

    private final boolean realLoginOffline(String accountName, String password) throws Throwable {
        CacheManager.clearUserCache$default(false, 1, null);
        Account account = this.latelyAccount;
        if (account == null || !account.isOfflineEnabled() || !account.isActivated()) {
            BuryDetail.onClick("10009");
            LiveDataExtKt.set(getShowMessage(), getString(R.string.user_offline_login_refused));
            MyLog.d("[Lc]::Error", account == null ? "最近无账号登录" : "账号不允许离线登录");
            return false;
        }
        if (!Intrinsics.areEqual(password, this.latelyPassword) || !Intrinsics.areEqual(accountName, this.latelyAccountName)) {
            BuryDetail.onClick("10010");
            LiveDataExtKt.set(getShowMessage(), getString(R.string.user_password_error));
            return false;
        }
        if (!this.signatureRepository.getSignatureStatus().isOfflineLoginEnable()) {
            LiveDataExtKt.set(getShowMessage(), "当前账号未签收，不允许离线登录!");
            MyLog.d("[Lc]::Error", "当前账号未签收，不允许离线登录");
            return false;
        }
        this.accountRepository.saveLatelyAccountName(1, accountName);
        this.accountRepository.saveLatelyPassword(1, password);
        LoginUtil.afterLogin$default(account, false, 2, null);
        MyLog.d("[Lc]::Error", "当前为离线登录！！");
        verifyLoginSuccess(account);
        return true;
    }

    private final DialogProvider.Builder replenishMessageDialog(final boolean needModifyPassword) {
        this.accountRepository.increaseTipReplenishCount();
        return DialogProvider.Builder.message$default(new DialogProvider.Builder(), getString(R.string.user_replenish_message_warn), 0, 2, null).positive("立即操作", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                SingleLiveEvent postcard = LoginViewModel.this.getPostcard();
                Postcard postcard2 = new Postcard("/library/user/info/replenish");
                boolean z = needModifyPassword;
                Bundle bundle = new Bundle();
                bundle.putBoolean("modifyPassword", z);
                bundle.putBoolean("statusIsLogin", true);
                postcard2.setExtras(bundle);
                LiveDataExtKt.set(postcard, postcard2);
                LoginViewModel.this.hideProgress(1000L);
            }
        });
    }

    private final void reqSignatureStatus(final Account account) {
        this.signatureInfo = null;
        this.signatureRepository.reqSignatureInfo().subscribe(new MyObserver<SignatureInfo>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                LiveDataExtKt.set(LoginViewModel.this.getTipDialog(), DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "签收信息获取失败" + e.getMessage(), 0, 2, null), null, null, 3, null));
            }

            @Override
            public void onNext(SignatureInfo result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (result.isDeviceReceipt() || result.allowLoginUnReceipt()) {
                    LoginViewModel.this.verifyLoginSuccess(account);
                } else if (!result.needDealProtocol()) {
                    LoginViewModel.this.skipToSignature(result.getPartsStatus());
                } else {
                    LoginViewModel.this.signatureInfo = result;
                    LoginViewModel.this.showUserAgreement();
                }
            }
        });
    }

    private final DialogProvider.Builder resetPasswordDialog(Account account) {
        return account.isStudent() ? DialogProvider.Builder.message$default(new DialogProvider.Builder(), getString(R.string.user_replenish_message_warn), 0, 2, null).positive("立即操作", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                SingleLiveEvent postcard = LoginViewModel.this.getPostcard();
                Postcard postcardBuild = ZRouter.build("/user/password/modifyByQuestion");
                LoginViewModel loginViewModel = LoginViewModel.this;
                Bundle bundle = new Bundle();
                bundle.putString("account", loginViewModel.latelyAccountName);
                postcardBuild.setExtras(bundle);
                LiveDataExtKt.set(postcard, postcardBuild);
                LoginViewModel.this.hideProgress(1000L);
            }
        }) : DialogProvider.Builder.message$default(new DialogProvider.Builder(), "为保障你的账号安全，请重置初始密码！", 0, 2, null).positive("立即操作", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                LiveDataExtKt.set(LoginViewModel.this.getPostcard(), ZRouter.build("/user/password/modify"));
                LoginViewModel.this.hideProgress(1000L);
            }
        });
    }

    private final void resortLoginModeIcons(int position) {
        if (position < 0 || this.currentLoginModes.isEmpty() || position > this.currentLoginModes.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<LoginMode> arrayList2 = this.currentLoginModes;
        arrayList.addAll(arrayList2.subList(position, arrayList2.size()));
        arrayList.addAll(this.currentLoginModes.subList(0, position));
        this.currentLoginModes.clear();
        this.currentLoginModes.addAll(arrayList);
        LiveDataExtKt.set(this.loginModesData, arrayList);
    }

    private final void retryQrCode(WeChatResultStatus message) {
        LiveDataExtKt.set(this.retryQrCodeData, message);
    }

    private final void showReminder(String content) {
        AbsViewModel.hideProgress$default(this, 0L, 1, null);
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/reminder");
        Bundle bundle = new Bundle();
        bundle.putString("message", content);
        bundle.putString("imageUrl", "https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/HTML/CODE/cli_500px.png");
        postcardBuild.setExtras(bundle);
        postcardBuild.setRequestCode(10012);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final void startShowWeChatCode(WxSignatureInfoEntity result) {
        WxHandlerUtils.INSTANCE.auth(result, new OAuthListener() {
            @Override
            public void onAuthFinish(OAuthErrCode errCode, String authCode) {
                Intrinsics.checkNotNullParameter(errCode, "errCode");
                if (errCode == OAuthErrCode.WechatAuth_Err_OK) {
                    if (authCode != null) {
                        LoginViewModel.this.wechatQrLogin(authCode);
                    }
                } else if (errCode == OAuthErrCode.WechatAuth_Err_Timeout) {
                    LoginViewModel.this.retryQrCode(WeChatResultStatus.TIME_OUT);
                } else if (errCode == OAuthErrCode.WechatAuth_Err_Cancel) {
                    LoginViewModel.this.retryQrCode(WeChatResultStatus.CANCEL);
                } else {
                    LoginViewModel.this.retryQrCode(WeChatResultStatus.CODE_ERROR);
                }
            }

            @Override
            public void onAuthGotQrcode(String qrcodeImgPath, byte[] imgBuf) {
                LiveDataExtKt.set(LoginViewModel.this.getWeChatLoginQrCodeData(), imgBuf != null ? BitmapFactory.decodeByteArray(imgBuf, 0, imgBuf.length) : null);
            }

            @Override
            public void onQrcodeScanned() {
                LoginViewModel.this.retryQrCode(WeChatResultStatus.SCANNED);
            }
        });
    }

    private final void studentGraduated() {
        MyLog.i("[Lc]::Http", "学生已毕业");
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/graduate");
        postcardBuild.setRequestCode(10014);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final boolean studentTipDialog(Account account) {
        PwdChangeSwitch pwdChangeSwitch = new PwdChangeSwitch(account.getForcePwdChangeSwitch());
        boolean zNeedModifyPassword = pwdChangeSwitch.needModifyPassword();
        DialogProvider.Builder builderReplenishMessageDialog = !account.checkCompleted() ? replenishMessageDialog(zNeedModifyPassword) : zNeedModifyPassword ? resetPasswordDialog(account) : (DialogProvider.Builder) null;
        if (builderReplenishMessageDialog == null) {
            return false;
        }
        if (!pwdChangeSwitch.forceChangePassword()) {
            builderReplenishMessageDialog.negative("下次再说", new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    this.this$0.toHome();
                }
            });
            SessionData.INSTANCE.updateModifyPasswordTipTime();
        }
        LiveDataExtKt.set(getTipDialog(), builderReplenishMessageDialog);
        return true;
    }

    private final void toDeveloper(String token) {
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcard2 = new Postcard("/app/developer");
        Bundle bundle = new Bundle();
        if (token != null) {
            bundle.putString("token", token);
        }
        postcard2.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcard2);
        LiveDataExtKt.action(getFinish());
    }

    static void toDeveloper$default(LoginViewModel loginViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        loginViewModel.toDeveloper(str);
    }

    private final void toHome() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(null), 2, null);
    }

    private static final void m1368updateCheckModeTask$lambda0(LoginViewModel loginViewModel) {
        Intrinsics.checkNotNullParameter(loginViewModel, "this$0");
        if (loginViewModel.inputMode.isScan()) {
            LiveDataExtKt.set(loginViewModel.get_showQRScanner(), true);
            LiveDataExtKt.set(loginViewModel.showRedPoint, true);
            loginViewModel.inputMode.clear();
            LauncherUtil.setSystemDefaultInputMethod();
            return;
        }
        if (loginViewModel.inputMode.isDefault()) {
            LiveDataExtKt.set(loginViewModel.showRedPoint, true);
            LiveDataExtKt.set(loginViewModel.showLocalKey, null);
            return;
        }
        if (!loginViewModel.inputMode.isDev() || loginViewModel.hasHistorySecretKey) {
            LiveDataExtKt.set(loginViewModel.showRedPoint, false);
            LiveDataExtKt.set(loginViewModel.showLocalKey, null);
            return;
        }
        LiveDataExtKt.set(loginViewModel.showRedPoint, false);
        String strCreateRandomText = SecretUtil.createRandomText(6);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = strCreateRandomText.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
        loginViewModel.curSecretKey = upperCase;
        LiveDataExtKt.set(loginViewModel.showLocalKey, upperCase);
    }

    private final void verifyLoginSuccess(Account account) {
        showProgress("登录成功");
        doOnlineConfig();
        if (!studentTipDialog(account)) {
            toHome();
        }
        ZTYLoginStatus.INSTANCE.updateZTYLoginStatus(true);
    }

    private final void wechatQrLogin(final String authCode) {
        this.accountRepository.weChatQrLogin(authCode).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<ZOptional<Account>>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
                if (!(e instanceof WeChatLoginException)) {
                    LoginViewModel.this.retryQrCode(WeChatResultStatus.LOGIN_ERROR);
                    LoginViewModel.this.loginError(e);
                    return;
                }
                Account account = (Account) JsonUtil.parseJson(((WeChatLoginException) e).getResponse().getResponseBody(), Account.class);
                if (account != null) {
                    LoginViewModel loginViewModel = LoginViewModel.this;
                    String str = authCode;
                    SingleLiveEvent postcard = loginViewModel.getPostcard();
                    Postcard postcardBuild = ZRouter.build("/user/login/wechat/bind");
                    Bundle bundle = new Bundle();
                    bundle.putString("authCode", str);
                    bundle.putString("headImgUrl", account.getWeChatHeadImgUrl());
                    bundle.putString("nickName", account.getWeChatNickname());
                    postcardBuild.setExtras(bundle);
                    postcardBuild.setRequestCode(10015);
                    LiveDataExtKt.set(postcard, postcardBuild);
                }
            }

            @Override
            public void onNext(ZOptional<Account> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (result.isPresent()) {
                    Account account = result.get();
                    Intrinsics.checkNotNullExpressionValue(account, "result.get()");
                    Account account2 = account;
                    if (LoginViewModel.this.checkLoginReturn(account2)) {
                        LoginViewModel.this.loginSuccess(account2);
                    }
                }
            }
        });
    }

    public final void a() {
        if (SessionData.INSTANCE.getNetworkType().getIsAvailable()) {
            this.inputMode.clear();
        } else {
            this.inputMode.a();
            ThreadPlugins.runInWorkThread(this.updateCheckModeTask, 1000L);
        }
    }

    public final void b() {
        if (SessionData.INSTANCE.getNetworkType().getIsAvailable()) {
            this.inputMode.clear();
        } else {
            this.inputMode.b();
            ThreadPlugins.runInWorkThread(this.updateCheckModeTask, 1000L);
        }
    }

    public final boolean checkAndActiveAdmin() {
        if (!DeviceManager.isAdminActive()) {
            LiveDataExtKt.action(this.activeAdmin);
            return false;
        }
        if (PolicyManager.getLicensePolicyProxy().isFreeLicenseActived()) {
            ModelFactory.getMdmModel().initMdmRules();
            return true;
        }
        LiveDataExtKt.action(this.activeAdmin);
        return false;
    }

    public final void clearBlackApp() {
        if (DeviceSupportCompat.INSTANCE.isSDKSupport()) {
            clearBlackAppBySdk(ModelFactory.getMdmModel().getAppBlackList());
        }
    }

    public final SingleLiveEvent<Void> getActiveAdmin() {
        return this.activeAdmin;
    }

    public final MutableLiveData<LoginMode> getLatelyLoginModelData() {
        return this.latelyLoginModelData;
    }

    public final MutableLiveData<List<LoginMode>> getLoginModesData() {
        return this.loginModesData;
    }

    public final int getMdmClientTime() {
        return this.mdmClientTime;
    }

    public final Flow<NetworkType> getNetworkType() {
        return this.networkType;
    }

    public final SingleLiveEvent<WeChatResultStatus> getRetryQrCodeData() {
        return this.retryQrCodeData;
    }

    public final SingleLiveEvent<String> getShowLocalKey() {
        return this.showLocalKey;
    }

    public final SingleLiveEvent<Boolean> getShowRedPoint() {
        return this.showRedPoint;
    }

    public final SingleLiveEvent<Unit> getShowSpecialPermission() {
        return this.showSpecialPermission;
    }

    public final SingleLiveEvent<Boolean> getShowSwitchPlatformMode() {
        return this.showSwitchPlatformMode;
    }

    public final SingleLiveEvent<Unit> getShowVerifyDeviceDialog() {
        return this.showVerifyDeviceDialog;
    }

    public final SingleLiveEvent<Void> getSkipToMdmVerify() {
        return this.skipToMdmVerify;
    }

    public final SingleLiveEvent<Boolean> getUserAgreementVisible() {
        return this.userAgreementVisible;
    }

    public final MutableLiveData<Bitmap> getWeChatLoginQrCodeData() {
        return this.weChatLoginQrCodeData;
    }

    public final void loadLocalCache() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void loadLoginModes(Boolean isShowTianYi) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(isShowTianYi, null), 2, null);
    }

    public final void login(LoginRequest loginRequest) {
        Intrinsics.checkNotNullParameter(loginRequest, "loginRequest");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(loginRequest, null), 3, null);
    }

    public final void loginByAppWeChatQrCode() {
        if (!checkMDM()) {
            retryQrCode(WeChatResultStatus.CODE_ERROR);
        } else if (checkAndActiveAdmin()) {
            this.userRepository.reqWeChatAppSignature().subscribe(new MyObserver<WxSignatureInfoEntity>(getCompositeDisposable()) {
                @Override
                public void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    LoginViewModel.this.toastMessage("获取二维码失败: " + e.getMessage());
                    LoginViewModel.this.retryQrCode(WeChatResultStatus.CODE_ERROR);
                }

                @Override
                public void onNext(WxSignatureInfoEntity result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    super.onNext((AnonymousClass1) result);
                    LoginViewModel.this.startShowWeChatCode(result);
                }
            });
        } else {
            retryQrCode(WeChatResultStatus.CODE_ERROR);
        }
    }

    public final void loginSuccess(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(account, null), 3, null);
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        SignatureInfo signatureInfo;
        AbsViewModel.hideProgress$default(this, 0L, 1, null);
        Account account = this.latelyAccount;
        if (requestCode == 10010) {
            if (!this.signatureRepository.getSignatureStatus().isSignatureFinished() || account == null) {
                return;
            }
            verifyLoginSuccess(account);
            return;
        }
        if (requestCode == 10015) {
            loginByAppWeChatQrCode();
            return;
        }
        if (requestCode != 10012) {
            if (requestCode == 10013 && (signatureInfo = this.signatureInfo) != null) {
                skipToSignature(signatureInfo.getPartsStatus());
                return;
            }
            return;
        }
        if (resultCode == -1) {
            if (account != null ? Intrinsics.areEqual((Object) account.getAccountLogin(), (Object) false) : false) {
                return;
            }
            checkLoginAccount(account, this.accountRepository.getLatelyPassword(1));
        }
    }

    public final void processUserAgreement(String inputAccountName) {
        Unit unit;
        Intrinsics.checkNotNullParameter(inputAccountName, "inputAccountName");
        boolean z = false;
        if (inputAccountName.length() == 0) {
            this.userAgreementVisible.setValue(true);
            return;
        }
        String str = this.latelyAccountName;
        if (str != null) {
            SingleLiveEvent<Boolean> singleLiveEvent = this.userAgreementVisible;
            if (Intrinsics.areEqual(str, inputAccountName)) {
                Account account = this.latelyAccount;
                if (!(account != null && account.isAgreementSigned())) {
                }
                singleLiveEvent.setValue(Boolean.valueOf(z));
                unit = Unit.INSTANCE;
            } else {
                z = true;
                singleLiveEvent.setValue(Boolean.valueOf(z));
                unit = Unit.INSTANCE;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            this.userAgreementVisible.setValue(true);
        }
    }

    public final void selectWifi() {
        NetworkType networkType = SessionData.INSTANCE.getNetworkType();
        if (networkType.isDisable()) {
            openWifi();
        } else if (networkType.getIsAvailable() && networkType.getAuthState()) {
            openWifi();
        } else {
            SpecialApp.authenticationNetwork(getApplication());
        }
    }

    public final void setMdmClientTime(int i) {
        this.mdmClientTime = i;
    }

    public final void showUserAgreement() {
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/agreement");
        Bundle bundle = new Bundle();
        bundle.putString("title", "用户服务协议");
        bundle.putString("url", this.userRepository.getUserAgreementUrls().getUserAgreementUrl());
        postcardBuild.setExtras(bundle);
        postcardBuild.setRequestCode(10013);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    public final void skipToSignature(int partsStatus) {
        this.signatureInfo = null;
        showProgress("跳转签收");
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcard2 = new Postcard("/user/signature");
        postcard2.setRequestCode(10010);
        Bundle bundle = new Bundle();
        bundle.putInt("partsStatus", partsStatus);
        postcard2.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcard2);
    }

    public final void startNetCheck() {
        BuryDetail.onClick("10002");
        SpecialApp.startNetCheck(getApplication());
    }

    public final void startSettings() {
        BuryDetail.onClick("10063");
        SpecialApp.startXhSettingsOrInstall(getApplication(), new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                LoginViewModel.this.showProgress(str);
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                AbsViewModel.hideProgress$default(LoginViewModel.this, 0L, 1, null);
            }
        });
    }

    public final void switchLoginMode(LoginMode loginMode, int position) {
        Intrinsics.checkNotNullParameter(loginMode, "loginMode");
        LoginMode loginMode2 = (LoginMode) LiveDataExtKt.get(this.latelyLoginModelData);
        if (loginMode2 == null || loginMode2.getLoginType() != loginMode.getLoginType()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass2(loginMode, position, null), 2, null);
        }
    }
}
