package com.xuehai.launcher.user.data;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.KeepConfig;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.Address;
import com.xuehai.launcher.common.data.entity.AvatarEntity;
import com.xuehai.launcher.common.data.entity.MyQrCode;
import com.xuehai.launcher.common.data.entity.NationSchoolTodoItem;
import com.xuehai.launcher.common.data.entity.StudentGraduatedToken;
import com.xuehai.launcher.common.data.entity.UserAgreementUrls;
import com.xuehai.launcher.common.data.entity.UserEntity;
import com.xuehai.launcher.common.data.entity.WeChatQrCode;
import com.xuehai.launcher.common.data.entity.WxSignatureInfoEntity;
import com.xuehai.launcher.common.http.LCall;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.CountDownConfig;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.entity.MobileCodeRequest;
import com.xuehai.launcher.data.entity.UserJoinSchoolApplicationResponse;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.PasswordEncryptor;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.AppEdition;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.xuehai.launcher.db.room.entities.UserResourceBook;
import com.xuehai.launcher.db.room.entities.UserResourceGrade;
import com.xuehai.launcher.ext.HttpRequestExtKt;
import com.xuehai.launcher.ext.NetworkException;
import com.xuehai.launcher.user.data.UserDataSource;
import com.xuehai.launcher.user.data.entity.MobileCodeVerify;
import com.xuehai.launcher.user.data.entity.ResetAccount;
import com.xuehai.launcher.user.data.entity.ResetPassword;
import com.xuehai.launcher.user.data.entity.UserAssociation;
import com.xuehai.launcher.user.utils.UserConfiguration;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0087\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017J4\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001eJ(\u0010\u001f\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010 \u001a\u0004\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\"2\b\u0010#\u001a\u0004\u0018\u00010\u0010J\u0006\u0010$\u001a\u00020\u0019J\b\u0010%\u001a\u0004\u0018\u00010\u0017J\u0012\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u0014J\u001f\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020(\u0018\u00010\u000f0\u0014H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010)J\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000f0\u0014J\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000f0\u0014J\b\u0010-\u001a\u0004\u0018\u00010\u0017J\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u0014J\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u0014J.\u00108\u001a\"\u0012\u001e\u0012\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u000f09\u0018\u00010\u000f0\u00142\u0006\u0010;\u001a\u00020<J\u0014\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020>\u0018\u00010\u000f0\u0014J\u0006\u0010?\u001a\u00020\u0015J\u0006\u0010@\u001a\u00020\u0015J\u0006\u0010A\u001a\u00020\u0010J\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fJ8\u0010C\u001a\u00020\u00192\b\u0010D\u001a\u0004\u0018\u00010\u00102\b\u0010E\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\"J&\u0010H\u001a\u00020\u00192\u0006\u0010I\u001a\u0002012\b\u0010J\u001a\u0004\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\u000e\u0010K\u001a\u00020\u00152\u0006\u0010L\u001a\u00020\u0010J\u001a\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u00142\u0006\u0010N\u001a\u00020\u0015J\u0018\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u000f0P0\"J\u001e\u0010R\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\u001e\u0010S\u001a\u00020\u00192\b\u0010T\u001a\u0004\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\f\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\"J\f\u0010W\u001a\b\u0012\u0004\u0012\u00020X0\"J\u0012\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0P0\"J\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020X0\"2\u0006\u0010[\u001a\u000203J(\u0010\\\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010 \u001a\u0004\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\f\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\"J\f\u0010_\u001a\b\u0012\u0004\u0012\u00020`0\"J\u001a\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0\u000f0\u00142\u0006\u0010\u001a\u001a\u00020\u0010J\f\u0010c\u001a\b\u0012\u0004\u0012\u00020X0\"J\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014J\u000e\u0010e\u001a\u00020X2\u0006\u0010e\u001a\u00020fJ\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020X0\u00142\u0006\u0010g\u001a\u00020hJ\u000e\u0010i\u001a\u00020\u00192\u0006\u0010j\u001a\u00020\u0010J\u000e\u0010k\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010l\u001a\b\u0012\u0004\u0012\u00020X0\"2\u0006\u0010m\u001a\u00020nJ<\u0010o\u001a\u00020\u00192\b\u0010p\u001a\u0004\u0018\u00010\u00102\b\u0010E\u001a\u0004\u0018\u00010\u00102\b\u0010 \u001a\u0004\u0018\u00010\u00102\b\u0010q\u001a\u0004\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ,\u0010r\u001a\u00020\u00192\u0006\u00102\u001a\u0002032\u0006\u0010s\u001a\u00020\u00102\u0006\u0010t\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020X0\u00142\u0006\u0010v\u001a\u00020\u0010J)\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u00142\u0006\u0010x\u001a\u0002032\u0006\u0010y\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010zJ\u0014\u0010{\u001a\u00020\u00192\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fJ\u0015\u0010}\u001a\u00020\u00192\b\u0010~\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u007fJ\u0018\u0010\u0080\u0001\u001a\u00020\u00192\u000f\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJ\u0016\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020X0\u00142\u0007\u0010m\u001a\u00030\u0083\u0001J7\u0010\u0084\u0001\u001a\u00020\u00192\b\u0010T\u001a\u0004\u0018\u00010\u00102\r\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0007\u0010\u0086\u0001\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0088\u0001"}, d2 = {"Lcom/xuehai/launcher/user/data/UserRepository;", "", "()V", "localDataSource", "Lcom/xuehai/launcher/user/data/UserDataSource$Local;", "myQrcode", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/xuehai/launcher/common/data/entity/MyQrCode;", "getMyQrcode", "()Lkotlinx/coroutines/flow/SharedFlow;", "myQrcode$delegate", "Lkotlin/Lazy;", "remoteDataSource", "Lcom/xuehai/launcher/user/data/UserDataSource$Remote;", "tenants", "", "", "getTenants", "()Ljava/util/List;", "activeAppEdition", "Lkotlinx/coroutines/flow/Flow;", "", "appEdition", "Lcom/xuehai/launcher/db/room/entities/AppEdition;", "changeBindPhoneInfo", "", "account", "captcha", "authCode", "callback", "Lcom/zaze/utils/ZCallback;", "checkPhone", "mobile", "checkWeChatBindingStatus", "Lio/reactivex/Observable;", "sceneId", "deleteAppEditions", "getActivatedEdition", "getAllAppEditions", "getCountdownStatus", "Lcom/xuehai/launcher/data/CountDown;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNationSchoolCoursesList", "Lcom/xuehai/launcher/common/data/entity/NationSchoolTodoItem;", "getNationSchoolTodoList", "getSelectedEdition", "getUserAgreementUrls", "Lcom/xuehai/launcher/common/data/entity/UserAgreementUrls;", "getUserDetail", "Lcom/xuehai/launcher/common/data/entity/UserEntity;", "userId", "", "getUserJoinSchoolStatus", "Lcom/xuehai/launcher/data/entity/UserJoinSchoolApplicationResponse;", "getUserManager", "Lcom/xuehai/launcher/db/room/entities/UserInfo;", "getUserResourceBooksAsFlow", "Lkotlin/Pair;", "Lcom/xuehai/launcher/db/room/entities/UserResourceBook;", "gradeId", "", "getUserResourceGradesAsFlow", "Lcom/xuehai/launcher/db/room/entities/UserResourceGrade;", "isCodeLoginEnable", "isRememberPassword", "latelyUpdateExplainVersion", "loadAppEditions", "modifyPassword", "loginPassword", "newPassword", "reLoadUserInfoData", "Lcom/xuehai/launcher/common/data/entity/Account;", "replenishMessage", "userEntity", "verifyCode", "reportUseInfo", "json", "reqAppEditions", "needFamilyManager", "reqAvatarChoiceList", "Lcom/xuehai/launcher/data/util/ZOptional;", "Lcom/xuehai/launcher/common/data/entity/AvatarEntity;", "reqCompletedCode", "reqSecurityQuestions", "accountName", "reqStudentGraduatedInfo", "Lcom/xuehai/launcher/common/data/entity/StudentGraduatedToken;", "reqTenants", "Lcom/xuehai/launcher/common/http/LResponse;", "reqUserAgreementUrls", "reqUserDetail", "mUserId", "reqVerifyCode", "reqWeChatAppSignature", "Lcom/xuehai/launcher/common/data/entity/WxSignatureInfoEntity;", "reqWeChatQrCode", "Lcom/xuehai/launcher/common/data/entity/WeChatQrCode;", "requestUserAssociations", "Lcom/xuehai/launcher/user/data/entity/UserAssociation;", "requestUserInfo", "requestUserQrCode", "resetAccount", "Lcom/xuehai/launcher/user/data/entity/ResetAccount;", "resetPassword", "Lcom/xuehai/launcher/user/data/entity/ResetPassword;", "saveUpdateExplainVersion", "version", "selectedAppEdition", "sendMobileCode", "request", "Lcom/xuehai/launcher/data/entity/MobileCodeRequest;", "setNewPassword", "loginName", "token", "setUserAvatar", "avatarPath", "avatarMd5", "signProtocols", "bmpUrl", "switchCountdownStatus", "id", "enabled", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppEditions", "editions", "updateRememberPasswordStatus", "remember", "(Ljava/lang/Boolean;)V", "updateTenants", "list", "verifyMobileCode", "Lcom/xuehai/launcher/user/data/entity/MobileCodeVerify;", "verifySecurityQuestions", "answerList", "isLimit", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserRepository {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MutableSharedFlow<MyQrCode>> myQrcodeEmitFlow$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<MyQrCode>>() {
        @Override
        public final MutableSharedFlow<MyQrCode> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final Lazy<MutableSharedFlow<UserInfo>> userManager$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<UserInfo>>() {
        @Override
        public final MutableSharedFlow<UserInfo> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private final UserDataSource.Local localDataSource = new UserLocalDataSource();
    private final UserDataSource.Remote remoteDataSource = new UserRemoteDataSource();

    private final Lazy myQrcode = LazyKt.lazy(new Function0<MutableSharedFlow<MyQrCode>>() {
        @Override
        public final MutableSharedFlow<MyQrCode> invoke() {
            return UserRepository.INSTANCE.getMyQrcodeEmitFlow();
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\f\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/data/UserRepository$Companion;", "", "()V", "myQrcodeEmitFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/xuehai/launcher/common/data/entity/MyQrCode;", "getMyQrcodeEmitFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "myQrcodeEmitFlow$delegate", "Lkotlin/Lazy;", "userManager", "Lcom/xuehai/launcher/db/room/entities/UserInfo;", "getUserManager", "userManager$delegate", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MutableSharedFlow<MyQrCode> getMyQrcodeEmitFlow() {
            return (MutableSharedFlow) UserRepository.myQrcodeEmitFlow$delegate.getValue();
        }

        private final MutableSharedFlow<UserInfo> getUserManager() {
            return (MutableSharedFlow) UserRepository.userManager$delegate.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$activeAppEdition$1", f = "UserRepository.kt", i = {}, l = {588}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super Long> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(Boxing.boxLong(SessionData.getUserId()), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/xuehai/launcher/data/CountDown;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getCountdownStatus$2", f = "UserRepository.kt", i = {0, 0}, l = {806, 727}, m = "invokeSuspend", n = {"$this$flow", "request$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CountDown>>, Continuation<? super Unit>, Object> {
        private Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override
        public final Object invoke(FlowCollector<? super List<? extends CountDown>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                String strValueOf = String.valueOf(SessionData.getUserId());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("userId", strValueOf);
                String url = BaseRemoteDataSource.INSTANCE.formatUrl("/api/v2/pub/platform/exams/count-down/status", new Object[0]);
                LRequest.Builder builder = new LRequest.Builder();
                if (Intrinsics.areEqual("GET", "GET")) {
                    LRequest.Builder builder2 = builder.get();
                    if (!(linkedHashMap instanceof Map)) {
                        linkedHashMap = null;
                    }
                    builder2.url(url, linkedHashMap);
                } else if (Intrinsics.areEqual("GET", "POST")) {
                    LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson(linkedHashMap));
                    Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
                    LRequest.Builder.url$default(builder.post(lRequestBodyCreate), url, null, 2, null);
                }
                LRequest lRequestBuild = builder.build();
                this.L$0 = flowCollector;
                this.L$1 = lRequestBuild;
                this.label = 1;
                AnonymousClass2 anonymousClass2 = this;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass2), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                new LCall(lRequestBuild).execute(new ZCallback<String>() {
                    @Override
                    public void onCompleted() {
                    }

                    @Override
                    public void onError(int errorCode, String errorMsg) {
                        super.onError(errorCode, errorMsg);
                        NetworkException networkException = new NetworkException(errorCode, errorMsg);
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
                    }

                    @Override
                    public void onNext(String result) {
                        Object objM1512constructorimpl;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Type type = new TypeToken<List<? extends CountDown>>() {
                            }.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                            objM1512constructorimpl = Result.m1512constructorimpl(HttpRequestExtKt.stringOfType(type) ? (List) result : (List) HttpRequestExtKt.getGson().fromJson(result, type));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                        }
                        CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl2;
                        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                        if (thM1515exceptionOrNullimpl != null) {
                            MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
                        }
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List<CountDown> list = (List) obj;
            CountDownConfig.getInstance().saveCountDowns(list);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (flowCollector.emit(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/data/entity/UserJoinSchoolApplicationResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getUserJoinSchoolStatus$1", f = "UserRepository.kt", i = {0}, l = {806}, m = "invokeSuspend", n = {"request$iv"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super UserJoinSchoolApplicationResponse>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(Continuation<? super UserJoinSchoolApplicationResponse> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String url = BaseRemoteDataSource.INSTANCE.formatUrl("/api/v1/pub/platform/users/%s/joinSchool/%s/applications", String.valueOf(SessionData.getUserId()), String.valueOf(SessionData.getSchoolId()));
                LRequest.Builder builder = new LRequest.Builder();
                if (Intrinsics.areEqual("GET", "GET")) {
                    builder.get().url(url, null);
                } else if (Intrinsics.areEqual("GET", "POST")) {
                    LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson((Object) null));
                    Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
                    LRequest.Builder.url$default(builder.post(lRequestBodyCreate), url, null, 2, null);
                }
                LRequest lRequestBuild = builder.build();
                this.L$0 = lRequestBuild;
                this.label = 1;
                AnonymousClass1 anonymousClass1 = this;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                new LCall(lRequestBuild).execute(new ZCallback<String>() {
                    @Override
                    public void onCompleted() {
                    }

                    @Override
                    public void onError(int errorCode, String errorMsg) {
                        super.onError(errorCode, errorMsg);
                        NetworkException networkException = new NetworkException(errorCode, errorMsg);
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
                    }

                    @Override
                    public void onNext(String result) {
                        Object objM1512constructorimpl;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Type type = new TypeToken<UserJoinSchoolApplicationResponse>() {
                            }.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                            objM1512constructorimpl = Result.m1512constructorimpl(HttpRequestExtKt.stringOfType(type) ? (UserJoinSchoolApplicationResponse) result : (UserJoinSchoolApplicationResponse) HttpRequestExtKt.getGson().fromJson(result, type));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                        }
                        CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl2;
                        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                        if (thM1515exceptionOrNullimpl != null) {
                            MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
                        }
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/http/LResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getUserResourceBooksAsFlow$1", f = "UserRepository.kt", i = {}, l = {676}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LResponse>, Continuation<? super Unit>, Object> {
        final int $gradeId;
        private Object L$0;
        int label;

        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$gradeId = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = UserRepository.this.new AnonymousClass1(this.$gradeId, continuation);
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
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(UserRepository.this.remoteDataSource.reqUserResourceBooks(this.$gradeId), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*T\u0012P\u0012N\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0003j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004\u0018\u00010\u0003j&\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0003j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004\u0018\u0001`\u00070\u00022\u0006\u0010\b\u001a\u00020\tH\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "", "Lcom/xuehai/launcher/db/room/entities/UserResourceBook;", "Lkotlin/collections/ArrayList;", "e", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getUserResourceBooksAsFlow$3", f = "UserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super ArrayList<Pair<? extends String, ? extends ArrayList<UserResourceBook>>>>, Throwable, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override
        public Object invoke(FlowCollector<? super ArrayList<Pair<? extends String, ? extends ArrayList<UserResourceBook>>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super ArrayList<Pair<String, ArrayList<UserResourceBook>>>>) flowCollector, th, continuation);
        }

        public final Object invoke2(FlowCollector<? super ArrayList<Pair<String, ArrayList<UserResourceBook>>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            MyLog.w("[Lc]::", "获取用户资源书本信息错误：" + th.getLocalizedMessage());
            throw th;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/http/LResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getUserResourceGradesAsFlow$1", f = "UserRepository.kt", i = {}, l = {662}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LResponse>, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = UserRepository.this.new AnonymousClass1(continuation);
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
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(UserRepository.this.remoteDataSource.reqUserResourceGrades(), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*.\u0012*\u0012(\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u00030\u00022\u0006\u0010\u0007\u001a\u00020\bH\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/xuehai/launcher/db/room/entities/UserResourceGrade;", "kotlin.jvm.PlatformType", "", "e", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getUserResourceGradesAsFlow$3", f = "UserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super List<UserResourceGrade>>, Throwable, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override
        public final Object invoke(FlowCollector<? super List<UserResourceGrade>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyLog.w("[Lc]::", "获取用户资源年级信息错误：" + ((Throwable) this.L$0).getLocalizedMessage());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$reqAppEditions$1", f = "UserRepository.kt", i = {}, l = {541}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super Long> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(Boxing.boxLong(SessionData.getUserId()), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/data/entity/MyQrCode;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$requestUserQrCode$2", f = "UserRepository.kt", i = {}, l = {493}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super MyQrCode>, Throwable, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override
        public final Object invoke(FlowCollector<? super MyQrCode> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = flowCollector;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(new MyQrCode(false, null, 3, null), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/data/CountDown;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$switchCountdownStatus$2", f = "UserRepository.kt", i = {0, 0}, l = {806, 747}, m = "invokeSuspend", n = {"$this$flow", "request$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super CountDown>, Continuation<? super Unit>, Object> {
        final boolean $enabled;
        final long $id;
        private Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(long j, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = j;
            this.$enabled = z;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$id, this.$enabled, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override
        public final Object invoke(FlowCollector<? super CountDown> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                String strValueOf = String.valueOf(SessionData.getUserId());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                long j = this.$id;
                boolean z = this.$enabled;
                linkedHashMap.put("id", String.valueOf(j));
                linkedHashMap.put("userId", strValueOf);
                linkedHashMap.put("featureType", "3");
                linkedHashMap.put("enabled", String.valueOf(z));
                String url = BaseRemoteDataSource.INSTANCE.formatUrl("/api/v1/pub/platform/exams/count-down/switch", new Object[0]);
                LRequest.Builder builder = new LRequest.Builder();
                if (Intrinsics.areEqual("POST", "GET")) {
                    LRequest.Builder builder2 = builder.get();
                    if (!(linkedHashMap instanceof Map)) {
                        linkedHashMap = null;
                    }
                    builder2.url(url, linkedHashMap);
                } else if (Intrinsics.areEqual("POST", "POST")) {
                    LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson(linkedHashMap));
                    Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
                    LRequest.Builder.url$default(builder.post(lRequestBodyCreate), url, null, 2, null);
                }
                LRequest lRequestBuild = builder.build();
                this.L$0 = flowCollector;
                this.L$1 = lRequestBuild;
                this.label = 1;
                AnonymousClass2 anonymousClass2 = this;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass2), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                new LCall(lRequestBuild).execute(new ZCallback<String>() {
                    @Override
                    public void onCompleted() {
                    }

                    @Override
                    public void onError(int errorCode, String errorMsg) {
                        super.onError(errorCode, errorMsg);
                        NetworkException networkException = new NetworkException(errorCode, errorMsg);
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
                    }

                    @Override
                    public void onNext(String result) {
                        Object objM1512constructorimpl;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Type type = new TypeToken<CountDown>() {
                            }.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                            objM1512constructorimpl = Result.m1512constructorimpl(HttpRequestExtKt.stringOfType(type) ? (CountDown) result : (CountDown) HttpRequestExtKt.getGson().fromJson(result, type));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                        }
                        CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl2;
                        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                        if (thM1515exceptionOrNullimpl != null) {
                            MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
                        }
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CountDown countDown = (CountDown) obj;
            CountDownConfig.getInstance().saveCountDown(countDown);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (flowCollector.emit(countDown, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private static final Boolean m1293checkWeChatBindingStatus$lambda9(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isError()) {
            throw new ResponseException(lResponse);
        }
        return Boolean.valueOf(lResponse.getCode() == 200);
    }

    private static final Account m1301reLoadUserInfoData$lambda11(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isSuccessful()) {
            return (Account) JsonUtil.parseJson(lResponse.getResponseBody(), Account.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final ZOptional m1302reqAvatarChoiceList$lambda2(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isSuccessful()) {
            return ZOptional.ofNullable(JsonUtil.parseJsonToList(lResponse.getResponseBody(), AvatarEntity.class));
        }
        throw new ResponseException(lResponse);
    }

    private static final StudentGraduatedToken m1303reqStudentGraduatedInfo$lambda3(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isSuccessful()) {
            return (StudentGraduatedToken) JsonUtil.parseJson(lResponse.getResponseBody(), StudentGraduatedToken.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final LResponse m1304reqTenants$lambda5(UserRepository userRepository, LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(userRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isSuccessful()) {
            try {
                HashSet hashSet = new HashSet();
                JSONArray jSONArray = new JSONArray(new JSONObject(lResponse.getResponseBody()).optString("userDTOs"));
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArray.getJSONObject(i).optString("tenantCode");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "tenantCode");
                    hashSet.add(strOptString);
                }
                userRepository.updateTenants(new ArrayList(hashSet));
            } catch (Exception unused) {
                throw new ResponseException(lResponse.setError(ErrorCode.ERROR_PARSER_JSON));
            }
        }
        return lResponse;
    }

    private static final ZOptional m1305reqUserAgreementUrls$lambda4(UserRepository userRepository, LResponse lResponse) {
        UserAgreementUrls userAgreementUrls;
        Intrinsics.checkNotNullParameter(userRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "response");
        if (lResponse.isSuccessful()) {
            userAgreementUrls = (UserAgreementUrls) JsonUtil.parseJson(lResponse.getResponseBody(), UserAgreementUrls.class);
            userRepository.localDataSource.saveUserAgreementUrls(userAgreementUrls);
        } else {
            userAgreementUrls = null;
        }
        return ZOptional.ofNullable(userAgreementUrls);
    }

    private static final LResponse m1306reqUserDetail$lambda0(UserRepository userRepository, LResponse lResponse) throws JSONException, ResponseException {
        Intrinsics.checkNotNullParameter(userRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        JSONArray jSONArray = new JSONArray(lResponse.getResponseBody());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            long j = jSONObject.getInt("id");
            UserEntity userDetail = userRepository.localDataSource.getUserDetail(j);
            if (userDetail == null) {
                userDetail = new UserEntity();
            }
            userDetail.setUserId(j);
            userDetail.setFatherPhone(jSONObject.optString("fatherPhone"));
            userDetail.setMotherPhone(jSONObject.optString("motherPhone"));
            userDetail.setMobile(jSONObject.optString("mobile"));
            userDetail.setSex(jSONObject.optInt("sex"));
            userDetail.setSecurityQuestions(JsonUtil.parseJsonToList(jSONObject.optString("securityQuestions"), UserEntity.SecurityQuestionsBean.class));
            userDetail.setAddress((Address) JsonUtil.parseJson(jSONObject.optString("address"), Address.class));
            userRepository.localDataSource.saveUserDetail(userDetail);
        }
        return lResponse;
    }

    private static final WxSignatureInfoEntity m1307reqWeChatAppSignature$lambda10(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isError()) {
            throw new ResponseException(lResponse);
        }
        return (WxSignatureInfoEntity) JsonUtil.parseJson(lResponse.getResponseBody(), WxSignatureInfoEntity.class);
    }

    private static final WeChatQrCode m1308reqWeChatQrCode$lambda8(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isError()) {
            throw new ResponseException(lResponse);
        }
        return (WeChatQrCode) JsonUtil.parseJson(lResponse.getResponseBody(), WeChatQrCode.class);
    }

    private static final LResponse m1309requestUserInfo$lambda1(LResponse lResponse) throws JSONException, ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        JSONArray jSONArray = new JSONArray(lResponse.getResponseBody());
        if (jSONArray.length() > 0) {
            JSONObject jSONObject = jSONArray.getJSONObject(0);
            if (jSONObject.has("onlyCampusMode")) {
                boolean zOptBoolean = jSONObject.optBoolean("onlyCampusMode");
                Account account = SessionData.getAccount();
                account.setOnlyCampusMode(zOptBoolean);
                ModelFactory.getAccountModel().saveLatelyAccount(account);
            }
        }
        return lResponse;
    }

    private static final LResponse m1310sendMobileCode$lambda6(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "lResponse");
        if (lResponse.isError()) {
            throw new ResponseException(lResponse);
        }
        return lResponse;
    }

    public final Flow<Boolean> activeAppEdition(final AppEdition appEdition) {
        Intrinsics.checkNotNullParameter(appEdition, "appEdition");
        final Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(null)), ThreadPlugins.INSTANCE.getIoDispatcher());
        return FlowKt.flowOn(new Flow<Boolean>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final AppEdition $appEdition$inlined;
                final FlowCollector $this_unsafeFlow;
                final UserRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$activeAppEdition$$inlined$map$1$2", f = "UserRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, AppEdition appEdition, UserRepository userRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$appEdition$inlined = appEdition;
                    this.this$0 = userRepository;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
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
                        Boolean boolBoxBoolean = Boxing.boxBoolean(this.$appEdition$inlined.waitingActive() ? true : this.this$0.remoteDataSource.activeAppEdition(this.$appEdition$inlined, ((Number) obj).longValue()).isSuccessful());
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector, appEdition, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
    }

    public final void changeBindPhoneInfo(String account, String captcha, String authCode, ZCallback<String> callback) {
        this.remoteDataSource.changeBindPhoneInfo(account, captcha, authCode, callback);
    }

    public final void checkPhone(String account, String mobile, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.checkPhone(account, mobile, callback);
    }

    public final Observable<Boolean> checkWeChatBindingStatus(String sceneId) {
        Observable map = this.remoteDataSource.checkWeChatBindingStatus(sceneId, SessionData.getUserId()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1293checkWeChatBindingStatus$lambda9((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.checkWe…/ 仅200表示已绑定\n            }");
        return map;
    }

    public final void deleteAppEditions() {
        this.localDataSource.deleteAppEditions();
    }

    public final AppEdition getActivatedEdition() {
        return this.localDataSource.getActivatedEdition();
    }

    public final Flow<List<AppEdition>> getAllAppEditions() {
        return this.localDataSource.getAllAppEditions();
    }

    public final Object getCountdownStatus(Continuation<? super Flow<? extends List<? extends CountDown>>> continuation) {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(null)), Dispatchers.getIO());
    }

    public final SharedFlow<MyQrCode> getMyQrcode() {
        return (SharedFlow) this.myQrcode.getValue();
    }

    public final Flow<List<NationSchoolTodoItem>> getNationSchoolCoursesList() {
        final Flow<LResponse> flowReqNationSchoolCoursesList = this.remoteDataSource.reqNationSchoolCoursesList();
        return (Flow) new Flow<List<? extends NationSchoolTodoItem>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getNationSchoolCoursesList$$inlined$map$1$2", f = "UserRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                    List listEmptyList;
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
                        if (!lResponse.isSuccessful() || (listEmptyList = JsonUtil.parseJsonToList(lResponse.getResponseBody(), NationSchoolTodoItem.class)) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(listEmptyList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<? extends NationSchoolTodoItem>> flowCollector, Continuation continuation) {
                Object objCollect = flowReqNationSchoolCoursesList.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow<List<NationSchoolTodoItem>> getNationSchoolTodoList() {
        final Flow<LResponse> flowReqNationSchoolTodoList = this.remoteDataSource.reqNationSchoolTodoList();
        return (Flow) new Flow<List<? extends NationSchoolTodoItem>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getNationSchoolTodoList$$inlined$map$1$2", f = "UserRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                    List listEmptyList;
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
                        if (!lResponse.isSuccessful() || (listEmptyList = JsonUtil.parseJsonToList(lResponse.getResponseBody(), NationSchoolTodoItem.class)) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(listEmptyList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<? extends NationSchoolTodoItem>> flowCollector, Continuation continuation) {
                Object objCollect = flowReqNationSchoolTodoList.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final AppEdition getSelectedEdition() {
        return this.localDataSource.getSelectedEdition();
    }

    public final List<String> getTenants() {
        List<String> tenants = this.localDataSource.getTenants(SessionData.getUserId());
        List<String> list = tenants;
        if (!(list == null || list.isEmpty())) {
            return tenants;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("XHde0af8969baa0250");
        return arrayList;
    }

    public final UserAgreementUrls getUserAgreementUrls() {
        UserAgreementUrls userAgreementUrls = this.localDataSource.getUserAgreementUrls();
        if (userAgreementUrls == null) {
            userAgreementUrls = new UserAgreementUrls();
        }
        UserAgreementUrls userAgreementUrls2 = new UserAgreementUrls();
        if (Intrinsics.areEqual("BFae432eb5e30ee26c", ClientConfig.INSTANCE.getPlatformMode())) {
            userAgreementUrls2.setUserAgreementUrl("https://www.100fen.com/protocol/serviceAgree.html");
            userAgreementUrls2.setUserPrivacyAgreementUrl("https://www.100fen.com/protocol/userPrivacy.html");
            userAgreementUrls2.setChildPrivacyAgreementUrl("https://www.100fen.com/protocol/childProtect.html");
            userAgreementUrls = userAgreementUrls2;
        } else {
            userAgreementUrls2.setUserAgreementUrl("https://ztp.yunzuoye.net/data/useragreement.php");
            userAgreementUrls2.setUserPrivacyAgreementUrl("https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/HTML/CA106002/PlatformSecurityInspection/UserPrivacyAgreement.html");
            userAgreementUrls2.setChildPrivacyAgreementUrl("https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/HTML/CA106002/PlatformSecurityInspection/ChildrensPrivacyAgreement.html");
            userAgreementUrls2.setJointAgreementUrl("https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/HTML/CA106002/PlatformSecurityInspection/JointAgreement.html");
            userAgreementUrls2.setUserBizRequestUrl("https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/HTML/CA106002/PlatformSecurityInspection/index.html");
        }
        if (TextUtils.isEmpty(userAgreementUrls.getUserAgreementUrl())) {
            userAgreementUrls.setUserAgreementUrl(userAgreementUrls2.getUserAgreementUrl());
        }
        if (TextUtils.isEmpty(userAgreementUrls.getUserPrivacyAgreementUrl())) {
            userAgreementUrls.setUserPrivacyAgreementUrl(userAgreementUrls2.getUserPrivacyAgreementUrl());
        }
        if (TextUtils.isEmpty(userAgreementUrls.getChildPrivacyAgreementUrl())) {
            userAgreementUrls.setChildPrivacyAgreementUrl(userAgreementUrls2.getChildPrivacyAgreementUrl());
        }
        if (TextUtils.isEmpty(userAgreementUrls.getJointAgreementUrl())) {
            userAgreementUrls.setJointAgreementUrl(userAgreementUrls2.getJointAgreementUrl());
        }
        if (TextUtils.isEmpty(userAgreementUrls.getUserBizRequestUrl())) {
            userAgreementUrls.setUserBizRequestUrl(userAgreementUrls2.getUserBizRequestUrl());
        }
        return userAgreementUrls;
    }

    public final UserEntity getUserDetail(long userId) {
        return this.localDataSource.getUserDetail(userId);
    }

    public final Flow<UserJoinSchoolApplicationResponse> getUserJoinSchoolStatus() {
        return HttpRequestExtKt.loadAsFlow(new AnonymousClass1(null));
    }

    public final Flow<UserInfo> getUserManager() {
        return INSTANCE.getUserManager();
    }

    public final Flow<List<Pair<String, List<UserResourceBook>>>> getUserResourceBooksAsFlow(int gradeId) {
        final Flow flow = FlowKt.flow(new AnonymousClass1(gradeId, null));
        return FlowKt.m2971catch(FlowKt.flowOn(new Flow<ArrayList<Pair<? extends String, ? extends ArrayList<UserResourceBook>>>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getUserResourceBooksAsFlow$$inlined$map$1$2", f = "UserRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                    Pair pair;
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
                        ArrayList arrayList = null;
                        if (lResponse.isSuccessful()) {
                            List<UserResourceBook> jsonToList = JsonUtil.parseJsonToList(lResponse.getResponseBody(), UserResourceBook.class);
                            List list = jsonToList;
                            if (!(list == null || list.isEmpty())) {
                                ArrayList arrayList2 = new ArrayList();
                                Intrinsics.checkNotNullExpressionValue(jsonToList, "books");
                                for (UserResourceBook userResourceBook : jsonToList) {
                                    if (arrayList2.isEmpty()) {
                                        pair = TuplesKt.to(userResourceBook.getBookSubject(), new ArrayList());
                                        arrayList2.add(pair);
                                    } else {
                                        pair = (Pair) CollectionsKt.last((List) arrayList2);
                                        if (!Intrinsics.areEqual(pair.getFirst(), userResourceBook.getBookSubject())) {
                                            pair = TuplesKt.to(userResourceBook.getBookSubject(), new ArrayList());
                                            arrayList2.add(pair);
                                        }
                                    }
                                    ((ArrayList) pair.getSecond()).add(userResourceBook);
                                }
                                arrayList = arrayList2;
                            }
                        } else {
                            arrayList = (ArrayList) null;
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super ArrayList<Pair<? extends String, ? extends ArrayList<UserResourceBook>>>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher()), new AnonymousClass3(null));
    }

    public final Flow<List<UserResourceGrade>> getUserResourceGradesAsFlow() {
        final Flow flow = FlowKt.flow(new AnonymousClass1(null));
        return FlowKt.m2971catch(FlowKt.flowOn(new Flow<List<UserResourceGrade>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$getUserResourceGradesAsFlow$$inlined$map$1$2", f = "UserRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                        List jsonToList = lResponse.isSuccessful() ? JsonUtil.parseJsonToList(lResponse.getResponseBody(), UserResourceGrade.class) : (List) null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(jsonToList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<UserResourceGrade>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher()), new AnonymousClass3(null));
    }

    public final boolean isCodeLoginEnable() {
        return UserConfiguration.INSTANCE.isCodeLoginEnable();
    }

    public final boolean isRememberPassword() {
        if (!LauncherSPUtil.contains("remember_password_status")) {
            return !TextUtils.isEmpty(SessionData.getAccountName());
        }
        Object obj = LauncherSPUtil.get("remember_password_status", false);
        Intrinsics.checkNotNullExpressionValue(obj, "{\n            // 存在了key\n…status\", false)\n        }");
        return ((Boolean) obj).booleanValue();
    }

    public final String latelyUpdateExplainVersion() {
        String string = ZStringUtil.parseString(KeepConfig.getInstance().getProperty("launcher_update_explain"));
        Intrinsics.checkNotNullExpressionValue(string, "parseString(\n           …pdate_explain\")\n        )");
        return string;
    }

    public final List<AppEdition> loadAppEditions() {
        return this.localDataSource.loadAppEditions();
    }

    public final void modifyPassword(String loginPassword, String newPassword, List<String> tenants, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.modifyPassword(loginPassword, newPassword, tenants, callback);
    }

    public final Observable<Account> reLoadUserInfoData() {
        Observable map = this.remoteDataSource.reLoadUserInfoData().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1301reLoadUserInfoData$lambda11((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reLoadU…nt::class.java)\n        }");
        return map;
    }

    public final void replenishMessage(UserEntity userEntity, String verifyCode, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(userEntity, "userEntity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.replenishMessage(userEntity, verifyCode, callback);
    }

    public final boolean reportUseInfo(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return this.remoteDataSource.reportUseInfo(json).isSuccessful();
    }

    public final Flow<List<AppEdition>> reqAppEditions(final boolean needFamilyManager) {
        final Flow flow = FlowKt.flow(new AnonymousClass1(null));
        final Flow flowFlowOn = FlowKt.flowOn(new Flow<ArrayList<AppEdition>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final boolean $needFamilyManager$inlined;
                final FlowCollector $this_unsafeFlow;
                final UserRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$reqAppEditions$$inlined$map$1$2", f = "UserRepository.kt", i = {0}, l = {243, 253}, m = "emit", n = {"appEditions"}, s = {"L$1"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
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

                public AnonymousClass2(FlowCollector flowCollector, UserRepository userRepository, boolean z) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = userRepository;
                    this.$needFamilyManager$inlined = z;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) throws JSONException {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    ArrayList arrayList;
                    FlowCollector flowCollector2;
                    ArrayList arrayList2;
                    JSONObject jSONObjectOptJSONObject;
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
                        flowCollector = this.$this_unsafeFlow;
                        LResponse lResponseReqAppEditions = this.this$0.remoteDataSource.reqAppEditions(((Number) obj).longValue(), this.$needFamilyManager$inlined);
                        arrayList = new ArrayList();
                        if (lResponseReqAppEditions.isSuccessful()) {
                            try {
                                JSONObject jSONObject = new JSONObject(lResponseReqAppEditions.getResponseBody());
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pvs");
                                if (jSONArrayOptJSONArray != null) {
                                    int length = jSONArrayOptJSONArray.length();
                                    int i2 = 0;
                                    int i3 = 0;
                                    while (i3 < length) {
                                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                                        String strOptString = jSONObject2.optString("versionCode");
                                        Intrinsics.checkNotNullExpressionValue(strOptString, "editionJson.optString(\"versionCode\")");
                                        String strOptString2 = jSONObject2.optString("name");
                                        Intrinsics.checkNotNullExpressionValue(strOptString2, "editionJson.optString(\"name\")");
                                        arrayList.add(new AppEdition(strOptString, strOptString2, i3, jSONObject2.optInt("activationStatus", i2), false, 16, null));
                                        i3++;
                                        i2 = 0;
                                    }
                                }
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("managerResponse");
                            } catch (Exception unused) {
                            }
                            if (jSONObjectOptJSONObject != null) {
                                MutableSharedFlow userManager = UserRepository.INSTANCE.getUserManager();
                                long jOptLong = jSONObjectOptJSONObject.optLong("managerId");
                                String strOptString3 = jSONObjectOptJSONObject.optString("managerName");
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "um.optString(\"managerName\")");
                                UserInfo userInfo = new UserInfo(jOptLong, strOptString3, 0, 0, null, null, null, 124, null);
                                anonymousClass1.L$0 = flowCollector;
                                anonymousClass1.L$1 = arrayList;
                                anonymousClass1.label = 1;
                                if (userManager.emit(userInfo, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                flowCollector2 = flowCollector;
                                arrayList2 = arrayList;
                            }
                        }
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 2;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                        return Unit.INSTANCE;
                    }
                    arrayList2 = (ArrayList) anonymousClass1.L$1;
                    flowCollector2 = (FlowCollector) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                    } catch (Exception unused2) {
                    }
                    arrayList = arrayList2;
                    flowCollector = flowCollector2;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super ArrayList<AppEdition>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this, needFamilyManager), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
        return FlowKt.flowOn(new Flow<ArrayList<AppEdition>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final UserRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$reqAppEditions$$inlined$map$2$2", f = "UserRepository.kt", i = {}, l = {232}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, UserRepository userRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = userRepository;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                        ArrayList arrayList = (ArrayList) obj;
                        AppEdition selectedEdition = this.this$0.getSelectedEdition();
                        if (selectedEdition != null) {
                            Iterator<T> it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = (T) null;
                                    break;
                                }
                                next = it.next();
                                if (Intrinsics.areEqual(((AppEdition) next).getId(), selectedEdition.getId())) {
                                    break;
                                }
                            }
                            AppEdition appEdition = next;
                            if (appEdition != null) {
                                appEdition.setSelected(true);
                            }
                        }
                        this.this$0.localDataSource.updateAppEditions(arrayList);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super ArrayList<AppEdition>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getIoDispatcher());
    }

    public final Observable<ZOptional<List<AvatarEntity>>> reqAvatarChoiceList() {
        Observable map = this.remoteDataSource.reqAvatarChoiceList().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1302reqAvatarChoiceList$lambda2((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqAvat…)\n            }\n        }");
        return map;
    }

    public final void reqCompletedCode(String mobile, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqCompletedCode(mobile, callback);
    }

    public final void reqSecurityQuestions(String accountName, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqSecurityQuestions(accountName, callback);
    }

    public final Observable<StudentGraduatedToken> reqStudentGraduatedInfo() {
        Observable map = this.remoteDataSource.reqStudentGraduatedInfo(SessionData.reloadAccountInfo()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1303reqStudentGraduatedInfo$lambda3((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqStud…          }\n            }");
        return map;
    }

    public final Observable<LResponse> reqTenants() {
        Observable map = this.remoteDataSource.reqTenants().observeOn(ThreadPlugins.multiScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1304reqTenants$lambda5(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqTena…  lResponse\n            }");
        return map;
    }

    public final Observable<ZOptional<UserAgreementUrls>> reqUserAgreementUrls() {
        Observable map = this.remoteDataSource.reqUserAgreementUrls().observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1305reqUserAgreementUrls$lambda4(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqUser…lable(urls)\n            }");
        return map;
    }

    public final Observable<LResponse> reqUserDetail(long mUserId) {
        Observable map = this.remoteDataSource.reqUserDetail(mUserId).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1306reqUserDetail$lambda0(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqUser…(lResponse)\n            }");
        return map;
    }

    public final void reqVerifyCode(String account, String mobile, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqVerifyCode(account, mobile, callback);
    }

    public final Observable<WxSignatureInfoEntity> reqWeChatAppSignature() {
        Observable map = this.remoteDataSource.reqWeChatAppSignature().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1307reqWeChatAppSignature$lambda10((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqWeCh…          )\n            }");
        return map;
    }

    public final Observable<WeChatQrCode> reqWeChatQrCode() {
        Observable map = this.remoteDataSource.reqWeChatBindingQrCode().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1308reqWeChatQrCode$lambda8((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqWeCh…class.java)\n            }");
        return map;
    }

    public final Flow<List<UserAssociation>> requestUserAssociations(String account) {
        Intrinsics.checkNotNullParameter(account, "account");
        final Flow<LResponse> flowRequestUserAssociations = this.remoteDataSource.requestUserAssociations(account, SessionData.getPlatformMode());
        return (Flow) new Flow<List<? extends UserAssociation>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$requestUserAssociations$$inlined$map$1$2", f = "UserRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                    ArrayList arrayListEmptyList;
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
                        if (lResponse.isSuccessful()) {
                            ArrayList arrayList = new ArrayList();
                            try {
                                JSONArray jSONArray = new JSONArray(lResponse.getResponseBody());
                                if (jSONArray.length() > 0) {
                                    JSONObject jSONObject = jSONArray.getJSONObject(0);
                                    arrayList.add(new UserAssociation(jSONObject.optString("relationTitle"), PasswordEncryptor.decrypt(jSONObject.optString("mobile"))));
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                            arrayListEmptyList = arrayList;
                        } else {
                            arrayListEmptyList = CollectionsKt.emptyList();
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayListEmptyList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<? extends UserAssociation>> flowCollector, Continuation continuation) {
                Object objCollect = flowRequestUserAssociations.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Observable<LResponse> requestUserInfo() {
        Observable map = this.remoteDataSource.reqUserDetail(SessionData.getUserId()).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1309requestUserInfo$lambda1((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqUser…(lResponse)\n            }");
        return map;
    }

    public final Flow<MyQrCode> requestUserQrCode() {
        final Flow<LResponse> flowRequestUserQrCode = this.remoteDataSource.requestUserQrCode(SessionData.getUserId(), "users");
        return FlowKt.m2971catch(new Flow<MyQrCode>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$requestUserQrCode$$inlined$map$1$2", f = "UserRepository.kt", i = {0}, l = {238, 239}, m = "emit", n = {"qrCodes"}, s = {"L$1"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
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
                    FlowCollector flowCollector;
                    MyQrCode myQrCode;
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
                        flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        try {
                            if (lResponse.isSuccessful()) {
                                JSONObject jSONObject = new JSONObject(lResponse.getResponseBody());
                                myQrCode = new MyQrCode(jSONObject.optBoolean("showResponseParentQrCode"), jSONObject.optString("url"));
                            } else {
                                myQrCode = new MyQrCode(false, null, 3, null);
                            }
                        } catch (Exception e) {
                            MyLog.w("[Lc]::Error", "requestUserQrCode ", e);
                            myQrCode = new MyQrCode(false, null, 3, null);
                        }
                        MutableSharedFlow myQrcodeEmitFlow = UserRepository.INSTANCE.getMyQrcodeEmitFlow();
                        anonymousClass1.L$0 = flowCollector;
                        anonymousClass1.L$1 = myQrCode;
                        anonymousClass1.label = 1;
                        if (myQrcodeEmitFlow.emit(myQrCode, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                            return Unit.INSTANCE;
                        }
                        myQrCode = (MyQrCode) anonymousClass1.L$1;
                        flowCollector = (FlowCollector) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(myQrCode, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super MyQrCode> flowCollector, Continuation continuation) {
                Object objCollect = flowRequestUserQrCode.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null));
    }

    public final LResponse resetAccount(ResetAccount resetAccount) {
        Intrinsics.checkNotNullParameter(resetAccount, "resetAccount");
        return this.remoteDataSource.resetAccount(resetAccount);
    }

    public final Flow<LResponse> resetPassword(ResetPassword resetPassword) {
        Intrinsics.checkNotNullParameter(resetPassword, "resetPassword");
        return this.remoteDataSource.resetPassword(resetPassword);
    }

    public final void saveUpdateExplainVersion(String version) throws Throwable {
        Intrinsics.checkNotNullParameter(version, "version");
        KeepConfig.getInstance().setProperty("launcher_update_explain", version);
    }

    public final boolean selectedAppEdition(AppEdition appEdition) {
        Intrinsics.checkNotNullParameter(appEdition, "appEdition");
        AppEdition selectedEdition = getSelectedEdition();
        if (Intrinsics.areEqual(selectedEdition != null ? selectedEdition.getId() : null, appEdition.getId())) {
            return false;
        }
        appEdition.setSelected(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(appEdition);
        if (selectedEdition != null) {
            selectedEdition.setSelected(false);
            if (appEdition.isActivated()) {
                selectedEdition.setStatus(0);
            }
            arrayList.add(selectedEdition);
        }
        this.localDataSource.updateAppEditions(arrayList);
        return true;
    }

    public final Observable<LResponse> sendMobileCode(MobileCodeRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable map = this.remoteDataSource.requestMobileCode(request).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserRepository.m1310sendMobileCode$lambda6((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…  lResponse\n            }");
        return map;
    }

    public final void setNewPassword(String loginName, String newPassword, String mobile, String token, ZCallback<String> callback) {
        int i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (mobile == null) {
            i = 0;
        } else {
            if (!(mobile.length() == 0)) {
                i = 1;
            }
        }
        this.remoteDataSource.setNewPassword(loginName, newPassword, mobile, token, i, callback);
    }

    public final void setUserAvatar(long userId, String avatarPath, String avatarMd5, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(avatarPath, "avatarPath");
        Intrinsics.checkNotNullParameter(avatarMd5, "avatarMd5");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.setUserAvatar(userId, avatarPath, avatarMd5, callback);
    }

    public final Flow<LResponse> signProtocols(String bmpUrl) {
        Intrinsics.checkNotNullParameter(bmpUrl, "bmpUrl");
        return this.remoteDataSource.signProtocols(bmpUrl);
    }

    public final Object switchCountdownStatus(long j, boolean z, Continuation<? super Flow<? extends CountDown>> continuation) {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(j, z, null)), Dispatchers.getIO());
    }

    public final void updateAppEditions(List<AppEdition> editions) {
        Intrinsics.checkNotNullParameter(editions, "editions");
        this.localDataSource.updateAppEditions(editions);
    }

    public final void updateRememberPasswordStatus(Boolean remember) {
        LauncherSPUtil.put("remember_password_status", remember);
        if (remember == null || !remember.booleanValue()) {
            new AccountRepository().saveLatelyPassword(1, "");
        }
    }

    public final void updateTenants(List<String> list) {
        UserDataSource.Local local = this.localDataSource;
        long userId = SessionData.getUserId();
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = CollectionsKt.listOf(SessionData.getPlatformMode());
        }
        local.saveTenants(userId, list);
    }

    public final Flow<LResponse> verifyMobileCode(MobileCodeVerify request) {
        Intrinsics.checkNotNullParameter(request, "request");
        final Flow<LResponse> flowVerifyMobileCode = this.remoteDataSource.verifyMobileCode(request);
        return new Flow<LResponse>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.UserRepository$verifyMobileCode$$inlined$map$1$2", f = "UserRepository.kt", i = {}, l = {227}, m = "emit", n = {}, s = {})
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
                        if (lResponse.isError()) {
                            throw new ResponseException(lResponse);
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(lResponse, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super LResponse> flowCollector, Continuation continuation) {
                Object objCollect = flowVerifyMobileCode.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final void verifySecurityQuestions(String accountName, List<String> answerList, boolean isLimit, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(answerList, "answerList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.verifySecurityQuestions(accountName, answerList, isLimit, callback);
    }
}
