package com.xuehai.launcher.application.data;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xh.xhcore.common.hotfix.PatchUpdateBroadcastUtil;
import com.xuehai.launcher.application.storage.AppStorageService;
import com.xuehai.launcher.application.util.AppStorageCache;
import com.xuehai.launcher.application.util.ClearConfigLoader;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.AppPermission;
import com.xuehai.launcher.common.constants.LauncherLayoutType;
import com.xuehai.launcher.common.constants.Network;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import com.xuehai.launcher.common.data.entity.AppCheckSignatureEntity;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.data.entity.HotfixLocalInfos;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import com.xuehai.launcher.common.data.entity.SignatureCheckResEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.AppSignatureInfo;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.event.ThemeAppChangedEvent;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.source.local.VersionLocalDataSource;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.ThemeApp;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.xuehai.launcher.manager.ApplicationComponentNameListManager;
import com.xuehai.platform.hotfix.HotfixPatchInfoManager;
import com.xuehai.platform.hotfix.PatchInfo;
import com.xuehai.platform.hotfix.RemotePatchInfos;
import com.xuehai.provider.core.db.CPVDResourceData;
import com.zaze.utils.FileUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 j2\u00020\u0001:\u0001jB\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0!J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010#\u001a\u00020$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010%\u001a\u00020$J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0018\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010)\u001a\u00020*2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0018\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020$J\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0005J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005J\f\u00105\u001a\b\u0012\u0004\u0012\u00020,0\u0005J\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0012\u00107\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u001a\u0010:\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020$H\u0002J\u001a\u0010>\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020$H\u0002J\u000e\u0010?\u001a\u00020\u00122\u0006\u0010;\u001a\u00020<J\u001a\u0010?\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020$H\u0002J\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010;\u001a\u00020<J\u0012\u0010A\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u001a\u0010B\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020$H\u0002J\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020(0\u00052\u0006\u0010;\u001a\u00020<J\u0012\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00050EJ \u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00050E2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\u0005J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00120E2\b\u0010J\u001a\u0004\u0018\u00010KJ&\u0010L\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020.2\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010OJ\u001a\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050Q2\u0006\u0010=\u001a\u00020$J\u000e\u0010R\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u001bJ\u000e\u0010T\u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u0019J\u001e\u0010V\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u000e\u0010X\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020,J\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00120EJ\u001e\u0010[\u001a\u00020\u00122\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00052\u0006\u0010=\u001a\u00020$J!\u0010\\\u001a\u00020\u00122\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010_J\u001c\u0010`\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00190\u00052\u0006\u0010a\u001a\u00020.J\u001c\u0010b\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020,0\u00052\u0006\u0010a\u001a\u00020.J*\u0010c\u001a\u00020\u00122\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u001d0!2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u001d0!2\u0006\u0010=\u001a\u00020$J$\u0010f\u001a\u00020\u00122\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00190\u00052\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010OJ$\u0010h\u001a\u00020\u00122\f\u0010i\u001a\b\u0012\u0004\u0012\u00020,0\u00052\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010OR'\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006k"}, d2 = {"Lcom/xuehai/launcher/application/data/AppRepository;", "", "()V", "apps", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "getApps", "()Lkotlinx/coroutines/flow/StateFlow;", "apps$delegate", "Lkotlin/Lazy;", "localDataSource", "Lcom/xuehai/launcher/application/data/AppLocalDataSource;", "remoteDataSource", "Lcom/xuehai/launcher/application/data/AppRemoteDataSource;", "versionLocalDataSource", "Lcom/xuehai/launcher/data/source/local/VersionLocalDataSource;", "deleteApps", "", "deleteList", "", "withTransaction", "", "fillAppInstallStatus", "app", "Lcom/xuehai/launcher/common/data/entity/AppInstalledStatus;", "getAppConfig", "Lcom/xuehai/launcher/common/data/entity/AppConfig;", "packageName", "", "getAppInfo", "getAppInfoList", "packageNames", "", "getAppInstalledStatus", "getAppLatelyVersionCode", "", "getAppLatestVersion", "getAppList", "getAppModulePermissions", "Lcom/xuehai/launcher/common/data/entity/ModulePermission;", "getAppStorage", "Lcom/xuehai/launcher/common/data/entity/AppStorage;", "getAppUpdateStatus", "Lcom/xuehai/launcher/common/data/entity/AppUpdateStatus;", "versionCode", "", "getBlackRosterLatestVersion", "getBlackRosterList", "Lcom/xuehai/launcher/common/data/entity/AppBlackRoster;", "getNeedShowAppList", "getNeedUpdateList", "getNeedUploadInstalledStatus", "getNeedUploadUpdateStatus", "getThirdPartyAppList", "getUseAppInfo", "getUseAppList", "getUserNeedInstallAppList", "parseAppBlackFirewall", "jsonObject", "Lorg/json/JSONObject;", "version", "parseAppBlackList", "parseAppConfig", "parseAppList", "parseAppNewFirewall", "parseAppWhiteFirewall", "parseModulePermissions", "reqAppModulePermission", "Lio/reactivex/Observable;", "reqCheckAppSignAndUninstallAppList", "infoList", "Lcom/xuehai/launcher/common/util/AppSignatureInfo;", "reqPatchInfos", "localInfos", "Lcom/xuehai/launcher/common/data/entity/HotfixLocalInfos;", "reqUpdateInfo", "appId", "callback", "Lcom/zaze/utils/ZCallback;", "requestUserAppList", "Lkotlinx/coroutines/flow/Flow;", "saveAppConfig", "appConfig", "saveAppInstalledStatus", "appInstalledStatus", "saveAppList", "list", "saveAppUpdateStatus", "appUpdateStatus", "unShelveAppList", "updateAppConfigList", "updateAppInfoByThemeApp", "themeApps", "Lcom/xuehai/launcher/db/room/entities/ThemeApp;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppInstalledStatus", "uploadStatus", "updateAppUpdateStatus", "updateBlackRosterList", "newBlackSet", "removeSet", "uploadAppInstallResult", "installedStatusList", "uploadAppUpdateResult", "updateStatusList", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppRepository {
    private static final String TAG = "AppRepository";
    private static final Comparator<AppInfo> appComparator;
    private static int updateAppListSize;
    private static final ConcurrentHashMap<String, List<ModulePermission>> appModulePermissionMap = new ConcurrentHashMap<>();
    private static final MutableStateFlow<List<AppInfo>> _apps = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private final AppLocalDataSource localDataSource = new AppLocalDataSource();
    private final AppRemoteDataSource remoteDataSource = new AppRemoteDataSource();
    private final VersionLocalDataSource versionLocalDataSource = new VersionLocalDataSource();

    private final Lazy apps = LazyKt.lazy(new Function0<MutableStateFlow<List<? extends AppInfo>>>() {
        @Override
        public final MutableStateFlow<List<? extends AppInfo>> invoke() {
            return AppRepository._apps;
        }
    });

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/common/http/LResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.application.data.AppRepository$requestUserAppList$1", f = "AppRepository.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LResponse>, Continuation<? super Unit>, Object> {
        final long $version;
        private Object L$0;
        int label;

        AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$version = j;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AppRepository.this.new AnonymousClass1(this.$version, continuation);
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
                List<ClassEntity> adminClasses = ModelFactory.getClassModel().getAdminClasses();
                LResponse lResponseRequestUserAppList = AppRepository.this.remoteDataSource.requestUserAppList(UserInfo.INSTANCE.obtain(SessionData.getAccount()), adminClasses.isEmpty() ^ true ? adminClasses.get(0).getClassId() : 0L, this.$version);
                Intrinsics.checkNotNullExpressionValue(lResponseRequestUserAppList, "remoteDataSource.request…version\n                )");
                this.label = 1;
                if (flowCollector.emit(lResponseRequestUserAppList, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.application.data.AppRepository$requestUserAppList$3", f = "AppRepository.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends AppInfo>>, Throwable, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override
        public final Object invoke(FlowCollector<? super List<? extends AppInfo>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = flowCollector;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
        appComparator = (ClientConfig.INSTANCE.isStudentClient() && LauncherLayoutType.INSTANCE.trans(SessionData.getAccount().getLayoutTypes()).contains(LauncherLayoutType.ZhiZi.INSTANCE)) ? new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return AppRepository.m365appComparator$lambda49((AppInfo) obj, (AppInfo) obj2);
            }
        } : new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return AppRepository.m366appComparator$lambda50((AppInfo) obj, (AppInfo) obj2);
            }
        };
    }

    private static final int m365appComparator$lambda49(AppInfo appInfo, AppInfo appInfo2) {
        return appInfo2.getLayoutAppDisplaySize() == appInfo.getLayoutAppDisplaySize() ? Intrinsics.compare(appInfo2.getLayoutAppWeight(), appInfo.getLayoutAppWeight()) : appInfo2.getLayoutAppDisplaySize() - appInfo.getLayoutAppDisplaySize();
    }

    private static final int m366appComparator$lambda50(AppInfo appInfo, AppInfo appInfo2) {
        return appInfo2.getShowDisplaySize() == appInfo.getShowDisplaySize() ? Intrinsics.compare(appInfo2.getOrderV2(), appInfo.getOrderV2()) : appInfo2.getShowDisplaySize() - appInfo.getShowDisplaySize();
    }

    public static void deleteApps$default(AppRepository appRepository, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        appRepository.deleteApps(list, z);
    }

    private final void fillAppInstallStatus(AppInstalledStatus app) {
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(app.getPackageName());
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(app.packageName)");
        String appName = appShortcut.getAppName();
        if (!(appName == null || appName.length() == 0)) {
            app.setAppName(appShortcut.getAppName());
        }
        if (appShortcut.getFirstInstallTime() > 0) {
            app.setInstallTime(appShortcut.getFirstInstallTime());
        }
        if (app.getInstallTime() <= 0) {
            app.setInstallTime(System.currentTimeMillis());
        }
        if (appShortcut.getLastUpdateTime() > 0) {
            app.setChangeAt(appShortcut.getLastUpdateTime());
        }
        if (app.getChangeAt() <= 0) {
            app.setChangeAt(System.currentTimeMillis());
        }
    }

    private final void parseAppBlackFirewall(JSONObject jsonObject, long version) {
        if (jsonObject != null) {
            List<FirewallRoster> jsonToList = UtilExtKt.parseJsonToList(jsonObject.optString("firewallBlacklist"), FirewallRoster.class);
            List list = jsonToList;
            if (list == null || list.isEmpty()) {
                return;
            }
            for (FirewallRoster firewallRoster : jsonToList) {
                if (firewallRoster.getStatus() == 0) {
                    firewallRoster.setNetwork(Network.WIFI_AND_MOBILE.ordinal());
                } else {
                    firewallRoster.setNetwork(Network.FORBIDDEN.ordinal());
                }
            }
            ModelFactory.getFirewallModel().saveFirewallRoster(new ArrayList<>(list), version);
        }
    }

    private final void parseAppBlackList(JSONObject jsonObject, long version) {
        if (jsonObject != null) {
            MyLog.i("[Lc]::Debug", "开始解析应用黑名单: " + version);
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            String strOptString = jsonObject.optString("blacklist");
            MyLog.d("[Lc]::", "应用黑名单blackList: " + strOptString);
            String str = strOptString;
            if (!TextUtils.isEmpty(str)) {
                HashSet hashSet3 = hashSet;
                Intrinsics.checkNotNullExpressionValue(strOptString, "blackList");
                List<String> listSplit = new Regex(",").split(str, 0);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                CollectionsKt.addAll(hashSet3, array);
            }
            String strOptString2 = jsonObject.optString("removedList");
            MyLog.d("[Lc]::", "应用黑名单removedList: " + strOptString2);
            HashSet hashSet4 = new HashSet();
            String str2 = strOptString2;
            if (!TextUtils.isEmpty(str2)) {
                HashSet hashSet5 = hashSet4;
                Intrinsics.checkNotNullExpressionValue(strOptString2, "removedList");
                List<String> listSplit2 = new Regex(",").split(str2, 0);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listSplit2) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                Object[] array2 = arrayList2.toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                CollectionsKt.addAll(hashSet5, array2);
            }
            updateBlackRosterList(hashSet, hashSet2, version);
        }
    }

    private final void parseAppConfig(JSONObject jsonObject, long version) {
        if (jsonObject != null) {
            updateAppConfigList(JsonUtil.parseJsonToList(jsonObject.optString("configurations", ""), new TypeToken<List<? extends AppConfig>>() {
            }.getType()), version);
        }
    }

    private static final void m374parseAppList$lambda6(List list, AppRepository appRepository, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, HashSet hashSet, ArrayList arrayList4) {
        Intrinsics.checkNotNullParameter(list, "$historyAppList");
        Intrinsics.checkNotNullParameter(appRepository, "this$0");
        Intrinsics.checkNotNullParameter(arrayList, "$updateAppList");
        Intrinsics.checkNotNullParameter(arrayList2, "$removedAppList");
        Intrinsics.checkNotNullParameter(arrayList3, "$diffAppList");
        Intrinsics.checkNotNullParameter(hashSet, "$newPkgSet");
        Intrinsics.checkNotNullParameter(arrayList4, "$newAppList");
        HashMap map = new HashMap();
        list.addAll(appRepository.getAppList());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            if (hashSet.contains(appInfo.getPackageName())) {
                String packageName = appInfo.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName");
                map.put(packageName, appInfo);
            } else {
                arrayList2.add(appInfo);
            }
        }
        ArrayList arrayList5 = arrayList;
        Iterator it2 = arrayList5.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AppInfo appInfo2 = (AppInfo) it2.next();
            AppInfo appInfo3 = (AppInfo) map.get(appInfo2.getPackageName());
            boolean z = true;
            if (appInfo3 == null) {
                arrayList4.add(appInfo2);
            } else {
                boolean z2 = appInfo2.getUpdatedAt() > appInfo3.getUpdatedAt();
                appInfo2.setId(appInfo3.getId());
                z = z2;
            }
            if (z) {
                arrayList3.add(appInfo2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            String appName = ((AppInfo) it3.next()).getAppName();
            Intrinsics.checkNotNullExpressionValue(appName, "it.appName");
            arrayList6.add(appName);
            CollectionsKt.joinToString$default(arrayList6, ",", null, null, 0, null, null, 62, null);
        }
        MyLog.i("APP_REPOSITORY", "updateAppListSize=" + arrayList.size() + ",removedAppListSize=" + arrayList2.size() + ",diffAppListSize=" + arrayList3.size() + ",updateAppList=" + new Gson().toJson(arrayList6));
        appRepository.deleteApps(arrayList2, false);
        appRepository.saveAppList(arrayList, false);
    }

    private final void parseAppNewFirewall(JSONObject jsonObject) {
        if (jsonObject != null) {
            List<? extends FirewallRoster> jsonToList = UtilExtKt.parseJsonToList(jsonObject.optString("applications", ""), FirewallRoster.class);
            List<? extends FirewallRoster> list = jsonToList;
            if (list == null || list.isEmpty()) {
                return;
            }
            ModelFactory.getFirewallModel().saveFirewallRoster(new ArrayList<>(list));
            ApplicationComponentNameListManager.INSTANCE.saveComponentNameToKeepData(jsonToList);
        }
    }

    private final void parseAppWhiteFirewall(JSONObject jsonObject, long version) {
        if (jsonObject != null) {
            List jsonToList = UtilExtKt.parseJsonToList(jsonObject.optString("applications", ""), FirewallRoster.class);
            if (jsonToList == null || jsonToList.isEmpty()) {
                return;
            }
            ModelFactory.getFirewallModel().saveFirewallRoster(new ArrayList<>(jsonToList), version);
        }
    }

    private static final List m375reqAppModulePermission$lambda43(AppRepository appRepository, LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(appRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isError()) {
            throw new ResponseException(lResponse);
        }
        return lResponse.getResponseBody().length() == 0 ? CollectionsKt.emptyList() : appRepository.parseModulePermissions(new JSONObject(lResponse.getResponseBody()));
    }

    private static final List m376reqCheckAppSignAndUninstallAppList$lambda44(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isError()) {
            throw new ResponseException(lResponse);
        }
        String responseBody = lResponse.getResponseBody();
        if (responseBody.length() == 0) {
            return CollectionsKt.emptyList();
        }
        SignatureCheckResEntity signatureCheckResEntity = (SignatureCheckResEntity) JsonUtil.parseJson(responseBody, SignatureCheckResEntity.class);
        if (signatureCheckResEntity != null) {
            return signatureCheckResEntity.getSignatureCheckList();
        }
        return null;
    }

    private static final ObservableSource m377reqCheckAppSignAndUninstallAppList$lambda45(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return Observable.fromIterable(list);
    }

    private static final boolean m378reqCheckAppSignAndUninstallAppList$lambda46(AppCheckSignatureEntity appCheckSignatureEntity) {
        Intrinsics.checkNotNullParameter(appCheckSignatureEntity, "it");
        return appCheckSignatureEntity.isSignError();
    }

    private static final AppCheckSignatureEntity m379reqCheckAppSignAndUninstallAppList$lambda47(AppCheckSignatureEntity appCheckSignatureEntity) {
        Intrinsics.checkNotNullParameter(appCheckSignatureEntity, "it");
        String packageName = appCheckSignatureEntity.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        if (packageName.length() > 0) {
            MyLog.i("AppRepository", "签名校验 卸载APP:" + packageName);
            PolicyManager.getApplicationPolicyProxy().uninstallApplication(packageName);
        }
        return appCheckSignatureEntity;
    }

    private static final String m380reqCheckAppSignAndUninstallAppList$lambda48(AppCheckSignatureEntity appCheckSignatureEntity) {
        Intrinsics.checkNotNullParameter(appCheckSignatureEntity, "it");
        String packageName = appCheckSignatureEntity.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        if (packageName.length() > 0) {
            MyLog.i("AppRepository", "签名校验 删除APP文件:" + packageName);
            ApplicationManager.clearAppData(packageName, ClearConfigLoader.loadEnableClearPath(AppStorageService.INSTANCE.getSchoolIdSet(), packageName));
            String appSaveDir = AppUpdateTask.getAppSaveDir(packageName);
            MyLog.i("AppRepository", "签名校验 删除APK文件:" + appSaveDir);
            Intrinsics.checkNotNullExpressionValue(appSaveDir, "apkDir");
            FileUtil.deleteFile(appSaveDir);
        }
        return packageName;
    }

    private static final HotfixLocalInfos m381reqPatchInfos$lambda35(HotfixLocalInfos hotfixLocalInfos, AppRepository appRepository) {
        Intrinsics.checkNotNullParameter(appRepository, "this$0");
        if (hotfixLocalInfos == null) {
            hotfixLocalInfos = new HotfixLocalInfos();
            int userType = SessionData.getUserType();
            int i = 4;
            if (userType == 1) {
                i = 1;
            } else if (userType == 4) {
                i = 2;
            }
            hotfixLocalInfos.setUserType(i);
            RemotePatchInfos allPatchInfos = HotfixPatchInfoManager.readAllPatchInfos();
            hotfixLocalInfos.setVersion(allPatchInfos != null ? allPatchInfos.getChangeVersion() : 0L);
            hotfixLocalInfos.setSchoolId((int) SessionData.getSchoolId());
            hotfixLocalInfos.setClassIds(ArraysKt.toList(SessionData.getClassIds()));
            hotfixLocalInfos.setUserId(SessionData.getUserId());
            List<AppInfo> appList = appRepository.getAppList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : appList) {
                if (((AppInfo) obj).getType() != 1) {
                    arrayList.add(obj);
                }
            }
            ArrayList<AppInfo> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (AppInfo appInfo : arrayList2) {
                HotfixLocalInfos.ApplicationsBean applicationsBean = new HotfixLocalInfos.ApplicationsBean();
                applicationsBean.setPackageName(appInfo.getPackageName());
                applicationsBean.setVersion(appInfo.getVersionCode());
                arrayList3.add(applicationsBean);
            }
            hotfixLocalInfos.setApplications(arrayList3);
        }
        return hotfixLocalInfos;
    }

    private static final boolean m382reqPatchInfos$lambda36(HotfixLocalInfos hotfixLocalInfos) {
        Intrinsics.checkNotNullParameter(hotfixLocalInfos, "it");
        Intrinsics.checkNotNullExpressionValue(hotfixLocalInfos.getApplications(), "it.applications");
        return !r1.isEmpty();
    }

    private static final ObservableSource m383reqPatchInfos$lambda37(AppRepository appRepository, HotfixLocalInfos hotfixLocalInfos) {
        Intrinsics.checkNotNullParameter(appRepository, "this$0");
        Intrinsics.checkNotNullParameter(hotfixLocalInfos, "it");
        return appRepository.remoteDataSource.reqPatchInfos(hotfixLocalInfos);
    }

    private static final Unit m384reqPatchInfos$lambda42(LResponse lResponse) throws RuntimeException, ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "response");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        RemotePatchInfos remotePatchInfos = (RemotePatchInfos) JsonUtil.parseJson(lResponse.getResponseBody(), RemotePatchInfos.class);
        if (remotePatchInfos == null) {
            throw new ResponseException(lResponse.setError(ErrorCode.ERROR_PARSER_JSON));
        }
        CPVDResourceData.setApiDefault("CA106004SB1010070003");
        RemotePatchInfos allPatchInfos = HotfixPatchInfoManager.readAllPatchInfos();
        if (allPatchInfos != null) {
            HashMap map = new HashMap();
            List<PatchInfo> content = allPatchInfos.getContent();
            if (content != null) {
                for (PatchInfo patchInfo : content) {
                    String packageName = patchInfo.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName");
                    Intrinsics.checkNotNullExpressionValue(patchInfo, "it");
                    map.put(packageName, patchInfo);
                }
            }
            List<PatchInfo> content2 = remotePatchInfos.getContent();
            if (content2 != null) {
                for (PatchInfo patchInfo2 : content2) {
                    String packageName2 = patchInfo2.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName2, "it.packageName");
                    Intrinsics.checkNotNullExpressionValue(patchInfo2, "it");
                    map.put(packageName2, patchInfo2);
                }
            }
            Collection collectionValues = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "map.values");
            remotePatchInfos.setContent(CollectionsKt.toList(collectionValues));
        }
        MyLog.i("[Lc]::Debug", "保存patch信息," + remotePatchInfos);
        HotfixPatchInfoManager.writePatchInfos(remotePatchInfos);
        MyLog.i("[Lc]::Debug", "发送热修复变更广播");
        List<PatchInfo> content3 = remotePatchInfos.getContent();
        if (content3 != null) {
            Iterator<T> it = content3.iterator();
            while (it.hasNext()) {
                String packageName3 = ((PatchInfo) it.next()).getPackageName();
                if (packageName3 != null) {
                    Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                    Context context = XhApplication.mContext;
                    Intrinsics.checkNotNullExpressionValue(context, "mContext");
                    PatchUpdateBroadcastUtil.send(context, packageName3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static void saveAppList$default(AppRepository appRepository, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        appRepository.saveAppList(list, z);
    }

    private static final ArrayList m385unShelveAppList$lambda25(LResponse lResponse) throws Exception {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(lResponse.getResponseBody());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getJSONObject(i).getString("packageName"));
            }
            return arrayList;
        } catch (Exception unused) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "%s(%d)", Arrays.copyOf(new Object[]{ErrorCode.ERROR_PARSER_JSON.getMsg(), Integer.valueOf(ErrorCode.ERROR_PARSER_JSON.getCode())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            throw new Exception(str);
        }
    }

    private static final ObservableSource m386unShelveAppList$lambda26(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "it");
        return Observable.fromIterable(arrayList);
    }

    private static final boolean m387unShelveAppList$lambda27(AppRepository appRepository, String str) {
        Intrinsics.checkNotNullParameter(appRepository, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        AppInfo appInfo = appRepository.getAppInfo(str);
        if (appInfo != null) {
            return appInfo.needDelete();
        }
        return true;
    }

    private static final String m388unShelveAppList$lambda28(String str) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        PolicyManager.getApplicationPolicyProxy().uninstallApplication(str);
        return str;
    }

    private static final Unit m389unShelveAppList$lambda30(String str) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        HashSet<String> hashSetLoadEnableClearPath = ClearConfigLoader.loadEnableClearPath(AppStorageService.INSTANCE.getSchoolIdSet(), str);
        Intrinsics.checkNotNullExpressionValue(hashSetLoadEnableClearPath, "loadEnableClearPath(\n   …ageName\n                )");
        for (String str2 : hashSetLoadEnableClearPath) {
            if (FileUtil.exists(str2)) {
                Intrinsics.checkNotNullExpressionValue(str2, "path");
                FileUtil.deleteFileByCmd(str2);
            }
        }
        return Unit.INSTANCE;
    }

    public final void deleteApps(List<AppInfo> deleteList, boolean withTransaction) {
        Intrinsics.checkNotNullParameter(deleteList, "deleteList");
        this.localDataSource.deleteApps(deleteList, withTransaction);
    }

    public final AppConfig getAppConfig(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!ClientConfig.is2C()) {
            return this.localDataSource.getAppConfig(packageName);
        }
        AppConfig appConfig = this.localDataSource.getAppConfig(packageName);
        if (appConfig != null) {
            return appConfig;
        }
        AppConfig appConfig2 = new AppConfig();
        appConfig2.setPackageName(packageName);
        appConfig2.setPermission(AppPermission.CLEAR_AND_DELETE.getCode());
        return appConfig2;
    }

    public final AppInfo getAppInfo(String packageName) {
        return this.localDataSource.getAppInfo(packageName);
    }

    public final List<AppInfo> getAppInfoList(Set<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        List<AppInfo> appInfoList = this.localDataSource.getAppInfoList(packageNames);
        Intrinsics.checkNotNullExpressionValue(appInfoList, "localDataSource.getAppInfoList(packageNames)");
        return appInfoList;
    }

    public final AppInstalledStatus getAppInstalledStatus(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        AppInstalledStatus appInstalledStatus = this.localDataSource.getAppInstalledStatus(packageName);
        if (appInstalledStatus != null) {
            return appInstalledStatus;
        }
        AppInstalledStatus appInstalledStatus2 = new AppInstalledStatus();
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
        appInstalledStatus2.setType(0);
        appInstalledStatus2.setPackageName(packageName);
        appInstalledStatus2.setAppName(appShortcut.getAppName());
        appInstalledStatus2.setIsSystem(appShortcut.isSystemApp());
        appInstalledStatus2.setOldVersionCode(0L);
        appInstalledStatus2.setVersionCode(appShortcut.getVersionCode());
        appInstalledStatus2.setInstallTime(appShortcut.getFirstInstallTime());
        appInstalledStatus2.setChangeAt(appShortcut.getLastUpdateTime());
        return appInstalledStatus2;
    }

    public final long getAppLatelyVersionCode(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return 1L;
        }
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
        long versionCode = appShortcut.getVersionCode();
        if (versionCode > 0) {
            return versionCode;
        }
        AppInstalledStatus appInstalledStatus = this.localDataSource.getAppInstalledStatus(packageName);
        return appInstalledStatus != null ? appInstalledStatus.getVersionCode() : 1L;
    }

    public final long getAppLatestVersion() {
        return this.localDataSource.getAppListLatestVersion();
    }

    public final List<AppInfo> getAppList() {
        List<AppInfo> appList = this.localDataSource.getAppList();
        Intrinsics.checkNotNullExpressionValue(appList, "localDataSource.appList");
        return CollectionsKt.sortedWith(appList, appComparator);
    }

    public final List<ModulePermission> getAppModulePermissions(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (appModulePermissionMap.containsKey(packageName)) {
            return appModulePermissionMap.get(packageName);
        }
        List<ModulePermission> appModulePermissions = this.localDataSource.getAppModulePermissions(packageName);
        if (appModulePermissions == null) {
            return null;
        }
        appModulePermissionMap.put(packageName, appModulePermissions);
        return appModulePermissions;
    }

    public final AppStorage getAppStorage(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return AppStorageCache.INSTANCE.getAppStorage(packageName);
    }

    public final AppUpdateStatus getAppUpdateStatus(String packageName, int versionCode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.localDataSource.getAppUpdateStatus(packageName, versionCode);
    }

    public final StateFlow<List<AppInfo>> getApps() {
        return (StateFlow) this.apps.getValue();
    }

    public final long getBlackRosterLatestVersion() {
        return this.localDataSource.getBlackRosterLatestVersion();
    }

    public final List<AppBlackRoster> getBlackRosterList() {
        List<AppBlackRoster> blackRosterList = this.localDataSource.getBlackRosterList();
        Intrinsics.checkNotNullExpressionValue(blackRosterList, "localDataSource.blackRosterList");
        return blackRosterList;
    }

    public final List<AppInfo> getNeedShowAppList() {
        List<AppInfo> needShowAppList = this.localDataSource.getNeedShowAppList();
        Intrinsics.checkNotNullExpressionValue(needShowAppList, "localDataSource.needShowAppList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : needShowAppList) {
            AppInfo appInfo = (AppInfo) obj;
            if ((ClientConfig.INSTANCE.getPlatformLevelApps().contains(appInfo.getPackageName()) || ClientConfig.INSTANCE.getSpecialLevelApps().contains(appInfo.getPackageName())) ? false : true) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, appComparator);
    }

    public final List<AppInfo> getNeedUpdateList() {
        HashSet hashSet = CollectionsKt.toHashSet(ClientConfig.INSTANCE.getPlatformLevelApps());
        hashSet.remove(ClientConfig.INSTANCE.getPackageName());
        hashSet.remove(ClientConfig.INSTANCE.getMdmPackageName());
        List<AppInfo> appList = getAppList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : appList) {
            if (!hashSet.contains(((AppInfo) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<AppInfo> getNeedUpdateList(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        HashSet hashSet = CollectionsKt.toHashSet(ClientConfig.INSTANCE.getPlatformLevelApps());
        hashSet.remove(ClientConfig.INSTANCE.getPackageName());
        hashSet.remove(ClientConfig.INSTANCE.getMdmPackageName());
        List<AppInfo> appInfoList = getAppInfoList(CollectionsKt.toMutableSet(packageNames));
        ArrayList arrayList = new ArrayList();
        for (Object obj : appInfoList) {
            if (!hashSet.contains(((AppInfo) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<AppInstalledStatus> getNeedUploadInstalledStatus() {
        List<AppInstalledStatus> needUploadInstalledStatus = this.localDataSource.getNeedUploadInstalledStatus();
        Intrinsics.checkNotNullExpressionValue(needUploadInstalledStatus, "localDataSource.needUploadInstalledStatus");
        return needUploadInstalledStatus;
    }

    public final List<AppUpdateStatus> getNeedUploadUpdateStatus() {
        List<AppUpdateStatus> needUploadUpdateStatus = this.localDataSource.getNeedUploadUpdateStatus();
        Intrinsics.checkNotNullExpressionValue(needUploadUpdateStatus, "localDataSource.needUploadUpdateStatus");
        return needUploadUpdateStatus;
    }

    public final List<AppInfo> getThirdPartyAppList() {
        List<AppInfo> thirdPartyAppList = this.localDataSource.getThirdPartyAppList();
        Intrinsics.checkNotNullExpressionValue(thirdPartyAppList, "localDataSource.thirdPartyAppList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : thirdPartyAppList) {
            if (!ClientConfig.INSTANCE.getPlatformLevelApps().contains(((AppInfo) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final AppInfo getUseAppInfo(String packageName) {
        return this.localDataSource.getUseAppInfo(packageName);
    }

    public final List<AppInfo> getUseAppList() {
        List<AppInfo> useAppList = this.localDataSource.getUseAppList();
        Intrinsics.checkNotNullExpressionValue(useAppList, "localDataSource.useAppList");
        return CollectionsKt.sortedWith(useAppList, appComparator);
    }

    public final List<AppInfo> getUserNeedInstallAppList() {
        List<AppInfo> userNeedInstallAppList = this.localDataSource.getUserNeedInstallAppList();
        Intrinsics.checkNotNullExpressionValue(userNeedInstallAppList, "localDataSource.userNeedInstallAppList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : userNeedInstallAppList) {
            if (!ClientConfig.INSTANCE.getPlatformLevelApps().contains(((AppInfo) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void parseAppConfig(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            long jOptLong = jsonObject.optLong("version");
            parseAppConfig(jsonObject.optJSONObject("userAppConfigurationsDTO"), jOptLong);
            if (SessionData.isStudent()) {
                parseAppBlackList(jsonObject.optJSONObject("blackListDTO"), jOptLong);
                parseAppNewFirewall(jsonObject.optJSONObject("appNewFirewall"));
                parseAppWhiteFirewall(jsonObject.optJSONObject("userFirewallAppsDTO"), jOptLong);
            } else {
                parseAppBlackFirewall(jsonObject.optJSONObject("userSchoolFirewallBlacklistDTO"), jOptLong);
            }
            this.versionLocalDataSource.updateAppSecurityVersion(jOptLong);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final List<AppInfo> parseAppList(JSONObject jsonObject) {
        RemotePatchInfos allPatchInfos;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        TraceHelper.beginSection("parseAppList");
        List jsonToList = UtilExtKt.parseJsonToList(jsonObject.optString("applications"), AppInfo.class);
        List list = jsonToList;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        final ArrayList arrayList = new ArrayList();
        final HashSet hashSet = new HashSet();
        ArrayList<AppInfo> arrayList2 = new ArrayList();
        for (Object obj : jsonToList) {
            if (!hashSet.contains(((AppInfo) obj).getPackageName())) {
                arrayList2.add(obj);
            }
        }
        for (AppInfo appInfo : arrayList2) {
            hashSet.add(appInfo.getPackageName());
            arrayList.add(appInfo);
        }
        final ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList();
        final ArrayList arrayList5 = new ArrayList();
        final ArrayList arrayList6 = new ArrayList();
        this.localDataSource.runAppInfoOpsInTx(new Runnable() {
            @Override
            public final void run() {
                AppRepository.m374parseAppList$lambda6(arrayList6, this, arrayList, arrayList3, arrayList4, hashSet, arrayList5);
            }
        });
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            ProviderUtil.updateApp((AppInfo) it.next());
        }
        ApplicationManager.onAppListChanged(arrayList6, arrayList);
        ArrayList arrayList7 = arrayList4;
        if ((!arrayList7.isEmpty()) && (allPatchInfos = HotfixPatchInfoManager.readAllPatchInfos()) != null) {
            allPatchInfos.setChangeVersion(0L);
            HotfixPatchInfoManager.writePatchInfos(allPatchInfos);
        }
        if ((!arrayList3.isEmpty()) || (!arrayList7.isEmpty()) || updateAppListSize != arrayList.size()) {
            _apps.setValue(getAppList());
            MyLog.i("APP_REPOSITORY", "getAppList.postValue");
        }
        updateAppListSize = arrayList.size();
        TraceHelper.endSection("parseAppList");
        return arrayList4;
    }

    public final List<ModulePermission> parseModulePermissions(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("userApps");
            long jOptLong = jsonObject.optLong("version");
            int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.getJSONObject(i) : null;
                JSONArray jSONArrayOptJSONArray2 = jSONObject != null ? jSONObject.optJSONArray("modules") : null;
                if (jSONArrayOptJSONArray2 != null) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                        ModulePermission modulePermission = new ModulePermission();
                        modulePermission.setPackageName(jSONObject.optString("packageName"));
                        modulePermission.setModuleKey(jSONObject2.optString("moduleKey"));
                        modulePermission.setModuleName(jSONObject2.optString("moduleName"));
                        arrayList.add(modulePermission);
                    }
                }
            }
            appModulePermissionMap.clear();
            this.localDataSource.updateModulePermissions(arrayList, jOptLong);
        } catch (Exception e) {
            MyLog.w("[Lc]::", "parseAppModulePermissions error", e);
        }
        return arrayList;
    }

    public final Observable<List<ModulePermission>> reqAppModulePermission() {
        Observable map = this.remoteDataSource.reqAppModulePermission(SessionData.getUserId()).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m375reqAppModulePermission$lambda43(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqAppM…          }\n            }");
        return map;
    }

    public final Observable<List<String>> reqCheckAppSignAndUninstallAppList(List<AppSignatureInfo> infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        Observable<List<String>> observable = this.remoteDataSource.reqCheckAppSign(SessionData.getUserId(), infoList).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m376reqCheckAppSignAndUninstallAppList$lambda44((LResponse) obj);
            }
        }).flatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m377reqCheckAppSignAndUninstallAppList$lambda45((List) obj);
            }
        }).filter(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return AppRepository.m378reqCheckAppSignAndUninstallAppList$lambda46((AppCheckSignatureEntity) obj);
            }
        }).observeOn(ThreadPlugins.installScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m379reqCheckAppSignAndUninstallAppList$lambda47((AppCheckSignatureEntity) obj);
            }
        }).subscribeOn(ThreadPlugins.multiScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m380reqCheckAppSignAndUninstallAppList$lambda48((AppCheckSignatureEntity) obj);
            }
        }).toList().observeOn(ThreadPlugins.ioScheduler()).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "remoteDataSource.reqChec…          .toObservable()");
        return observable;
    }

    public final Observable<Unit> reqPatchInfos(final HotfixLocalInfos localInfos) {
        Observable<Unit> map = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AppRepository.m381reqPatchInfos$lambda35(localInfos, this);
            }
        }).filter(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return AppRepository.m382reqPatchInfos$lambda36((HotfixLocalInfos) obj);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(ThreadPlugins.requestScheduler()).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m383reqPatchInfos$lambda37(this.f$0, (HotfixLocalInfos) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m384reqPatchInfos$lambda42((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "fromCallable {\n         …          }\n            }");
        return map;
    }

    public final void reqUpdateInfo(String appId, int versionCode, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.remoteDataSource.reqUpdateInfo(appId, versionCode, callback);
    }

    public final Flow<List<AppInfo>> requestUserAppList(long version) {
        final Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(version, null)), ThreadPlugins.INSTANCE.getRequestDispatcher());
        return FlowKt.m2971catch(FlowKt.flowOn(new Flow<List<? extends AppInfo>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final AppRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.application.data.AppRepository$requestUserAppList$$inlined$map$1$2", f = "AppRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, AppRepository appRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = appRepository;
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
                        List<AppInfo> appList = lResponse.isSuccessful() ? this.this$0.parseAppList(new JSONObject(lResponse.getResponseBody())) : CollectionsKt.emptyList();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(appList, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<? extends AppInfo>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getIoDispatcher()), new AnonymousClass3(null));
    }

    public final void saveAppConfig(AppConfig appConfig) {
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        this.localDataSource.saveAppConfig(appConfig);
    }

    public final void saveAppInstalledStatus(AppInstalledStatus appInstalledStatus) {
        Intrinsics.checkNotNullParameter(appInstalledStatus, "appInstalledStatus");
        String packageName = appInstalledStatus.getPackageName();
        if ((packageName == null || packageName.length() == 0) || appInstalledStatus.getVersionCode() <= 0) {
            return;
        }
        fillAppInstallStatus(appInstalledStatus);
        this.localDataSource.saveAppInstalledStatus(appInstalledStatus);
    }

    public final void saveAppList(List<? extends AppInfo> list, boolean withTransaction) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.localDataSource.saveAppList(list, withTransaction);
    }

    public final void saveAppUpdateStatus(AppUpdateStatus appUpdateStatus) {
        Intrinsics.checkNotNullParameter(appUpdateStatus, "appUpdateStatus");
        this.localDataSource.saveAppUpdateStatus(appUpdateStatus);
    }

    public final Observable<Unit> unShelveAppList() {
        Observable<Unit> map = this.remoteDataSource.reqUnshelveAppList().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m385unShelveAppList$lambda25((LResponse) obj);
            }
        }).observeOn(ThreadPlugins.ioScheduler()).flatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m386unShelveAppList$lambda26((ArrayList) obj);
            }
        }).filter(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return AppRepository.m387unShelveAppList$lambda27(this.f$0, (String) obj);
            }
        }).observeOn(ThreadPlugins.installScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m388unShelveAppList$lambda28((String) obj);
            }
        }).observeOn(ThreadPlugins.multiScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppRepository.m389unShelveAppList$lambda30((String) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqUnsh…          }\n            }");
        return map;
    }

    public final void updateAppConfigList(List<? extends AppConfig> list, long version) {
        List<? extends AppConfig> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        List<AppConfig> appConfigList = this.localDataSource.getAppConfigList();
        Intrinsics.checkNotNullExpressionValue(appConfigList, "localDataSource.appConfigList");
        List<AppConfig> list3 = appConfigList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (Object obj : list3) {
            linkedHashMap.put(((AppConfig) obj).getPackageName(), obj);
        }
        ArrayList arrayList = new ArrayList();
        for (AppConfig appConfig : list) {
            AppConfig appConfig2 = (AppConfig) linkedHashMap.get(appConfig.getPackageName());
            if (appConfig2 != null) {
                appConfig.setId(appConfig2.getId());
            }
            appConfig.setVersion(version);
            arrayList.add(appConfig);
        }
        this.localDataSource.updateAppConfigList(arrayList);
    }

    public final Object updateAppInfoByThemeApp(List<ThemeApp> list, Continuation<? super Unit> continuation) {
        List<ThemeApp> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return Unit.INSTANCE;
        }
        List<AppInfo> appList = getAppList();
        List<ThemeApp> list3 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (Object obj : list3) {
            linkedHashMap.put(((ThemeApp) obj).getPackageName(), obj);
        }
        ArrayList arrayList = new ArrayList();
        List<AppInfo> list4 = appList;
        for (AppInfo appInfo : list4) {
            ThemeApp themeApp = (ThemeApp) linkedHashMap.get(appInfo.getPackageName());
            if (themeApp != null) {
                appInfo.setDisplaySize(themeApp.getDisplaySize());
                appInfo.setBeautifyIcon(themeApp.getBeautifyIcon());
                appInfo.setFontColor(themeApp.getFontColor());
                appInfo.setBackgroundColor(themeApp.getBackgroundColor());
                arrayList.add(appInfo);
            }
        }
        saveAppList$default(this, arrayList, false, 2, null);
        EventBus.getDefault().post(new ThemeAppChangedEvent(CollectionsKt.sortedWith(list4, appComparator)));
        return Unit.INSTANCE;
    }

    public final void updateAppInstalledStatus(List<? extends AppInstalledStatus> list, int uploadStatus) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (AppInstalledStatus appInstalledStatus : list) {
            fillAppInstallStatus(appInstalledStatus);
            appInstalledStatus.setUploadStatus(uploadStatus);
        }
        this.localDataSource.updateAppInstalledStatus(list, uploadStatus);
    }

    public final void updateAppUpdateStatus(List<? extends AppUpdateStatus> list, int uploadStatus) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.localDataSource.updateAppUpdateStatus(list, uploadStatus);
    }

    public final void updateBlackRosterList(Set<String> newBlackSet, Set<String> removeSet, long version) {
        Intrinsics.checkNotNullParameter(newBlackSet, "newBlackSet");
        Intrinsics.checkNotNullParameter(removeSet, "removeSet");
        AppLocalDataSource appLocalDataSource = this.localDataSource;
        appLocalDataSource.deleteBlackRosters(appLocalDataSource.getBlackRosterList(removeSet));
        HashSet hashSet = new HashSet(newBlackSet);
        hashSet.removeAll(removeSet);
        List<AppBlackRoster> blackRosterList = this.localDataSource.getBlackRosterList(hashSet);
        Intrinsics.checkNotNullExpressionValue(blackRosterList, "localDataSource.getBlackRosterList(updateBlackSet)");
        List<AppBlackRoster> list = blackRosterList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((AppBlackRoster) obj).getPackageName(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AppBlackRoster appBlackRoster = (AppBlackRoster) linkedHashMap.get(str);
            if (appBlackRoster == null) {
                appBlackRoster = new AppBlackRoster();
            }
            appBlackRoster.setPackageName(str);
            appBlackRoster.setVersion(version);
            arrayList.add(appBlackRoster);
        }
        this.localDataSource.saveBlackRosterList(arrayList);
    }

    public final void uploadAppInstallResult(final List<? extends AppInstalledStatus> installedStatusList, final ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(installedStatusList, "installedStatusList");
        if (installedStatusList.isEmpty()) {
            MyLog.i("[Lc]::Http", "不需要上报, 没有未上传的应用安装信息！");
            return;
        }
        MyLog.i("[Lc]::Http", "开始上传的应用安装信息！");
        updateAppInstalledStatus(installedStatusList, 2);
        this.remoteDataSource.uploadAppInstallResult(installedStatusList, new ZCallback<String>() {
            @Override
            public void onCompleted() {
                ZCallback<String> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onCompleted();
                }
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                AppRepository.this.updateAppInstalledStatus(installedStatusList, 1);
                ZCallback<String> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onError(errorCode, errorMsg);
                }
            }

            @Override
            public void onNext(String result) {
                AppRepository.this.updateAppInstalledStatus(installedStatusList, 3);
                ZCallback<String> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onNext(result);
                }
            }
        });
    }

    public final void uploadAppUpdateResult(final List<? extends AppUpdateStatus> updateStatusList, final ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(updateStatusList, "updateStatusList");
        if (updateStatusList.isEmpty()) {
            MyLog.i("[Lc]::Http", "不需要上报, 没有未上传的应用更新结果！");
            return;
        }
        MyLog.i("[Lc]::Http", "开始上传的应用更新结果！");
        updateAppUpdateStatus(updateStatusList, 2);
        this.remoteDataSource.uploadAppUpdateResult(updateStatusList, new ZCallback<String>() {
            @Override
            public void onCompleted() {
                ZCallback<String> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onCompleted();
                }
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                AppRepository.this.updateAppUpdateStatus(updateStatusList, 1);
                ZCallback<String> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onError(errorCode, errorMsg);
                }
            }

            @Override
            public void onNext(String result) {
                AppRepository.this.updateAppUpdateStatus(updateStatusList, 3);
                ZCallback<String> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onNext(result);
                }
            }
        });
    }
}
