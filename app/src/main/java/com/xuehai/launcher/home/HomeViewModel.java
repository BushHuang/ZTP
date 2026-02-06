package com.xuehai.launcher.home;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.application.storage.AutoLogReportManager;
import com.xuehai.launcher.application.util.AppProgressHandler;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.constants.AppLayoutType;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.common.data.entity.HomePage;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.data.entity.PageTheme;
import com.xuehai.launcher.common.data.entity.PwdChangeSwitch;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.event.ForceCheckSceneControlEvent;
import com.xuehai.launcher.common.event.LicenseEvent;
import com.xuehai.launcher.common.http.RequestHelper;
import com.xuehai.launcher.common.model.AppModel;
import com.xuehai.launcher.common.model.AppUpdateModel;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.ViewPageModel;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.process.RootSysProcess;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.CameraUtils;
import com.xuehai.launcher.common.util.GalleryUtils;
import com.xuehai.launcher.common.util.StartSpecialPackageNameUtils;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.box.BoxManager;
import com.xuehai.launcher.component.location.LocationHelper;
import com.xuehai.launcher.control.ControlAppManager;
import com.xuehai.launcher.control.ControlsHelper;
import com.xuehai.launcher.control.manager.ForbiddenLoadStatusManager;
import com.xuehai.launcher.control.manager.OnLoadCompleteListener;
import com.xuehai.launcher.data.CheckDataEntity;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.CountDownConfig;
import com.xuehai.launcher.data.DeviceLicense;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.font.FontManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyMaybeObserver;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.ext.FlowRequestBuilder;
import com.xuehai.launcher.ext.HttpRequestExtKt;
import com.xuehai.launcher.home.HomeItem;
import com.xuehai.launcher.home.HomeViewModel;
import com.xuehai.launcher.message.notification.NotificationUtil;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.provider.core.font.FontEntity;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceStatus;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZCommand;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000\u0093\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u00013\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010Z\u001a\u00020[2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00110]2\u0006\u0010^\u001a\u00020_H\u0002J\b\u0010`\u001a\u00020[H\u0002J,\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b0\u000b2\u000e\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b2\u0006\u0010c\u001a\u00020\u0010H\u0002J\u0012\u0010d\u001a\u00020[2\b\b\u0002\u0010e\u001a\u00020#H\u0002J\b\u0010f\u001a\u00020[H\u0002J\b\u0010g\u001a\u00020[H\u0002J\b\u0010h\u001a\u00020[H\u0002J\u0006\u0010i\u001a\u00020[J&\u0010j\u001a\u00020[2\u001c\u0010k\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060mj\b\u0012\u0004\u0012\u00020\u0006`n0lH\u0002J&\u0010o\u001a\u00020[2\u001c\u0010k\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060mj\b\u0012\u0004\u0012\u00020\u0006`n0lH\u0002J\u0018\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020\u00142\u0006\u0010^\u001a\u00020_H\u0002J\b\u0010s\u001a\u00020[H\u0002J\u001e\u0010t\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b2\u0006\u0010u\u001a\u00020\u00102\u0006\u0010v\u001a\u00020\u0010J\u0010\u0010w\u001a\u0004\u0018\u00010\f2\u0006\u0010x\u001a\u00020\u0010J\"\u0010y\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b0\u000b\u0018\u00010\u000fH\u0002J\u001e\u0010y\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b\u0018\u00010\u000b2\b\u0010z\u001a\u0004\u0018\u00010\fJ\u0006\u0010{\u001a\u00020[J\u0006\u0010|\u001a\u00020[J\u0006\u0010}\u001a\u00020[J\u0006\u0010~\u001a\u00020[J\u0006\u0010\u007f\u001a\u00020[J&\u0010\u0080\u0001\u001a\u00020[2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0083\u0001\u001a\u00020q2\b\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0002J\u0012\u0010\u0086\u0001\u001a\u00020[2\u0007\u0010\u0087\u0001\u001a\u00020qH\u0002J\u0007\u0010\u0088\u0001\u001a\u00020[J\t\u0010\u0089\u0001\u001a\u00020[H\u0014J\u0011\u0010\u008a\u0001\u001a\u00020[2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001J\u0007\u0010\u008d\u0001\u001a\u00020[J\u0007\u0010\u008e\u0001\u001a\u00020[J\u0012\u0010\u008f\u0001\u001a\u00020W2\u0007\u0010\u0090\u0001\u001a\u00020#H\u0002J\u0007\u0010\u0091\u0001\u001a\u00020[J\t\u0010\u0092\u0001\u001a\u00020[H\u0002J\u0013\u0010\u0093\u0001\u001a\u00020W2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J\t\u0010\u0096\u0001\u001a\u00020[H\u0002J\u0007\u0010\u0097\u0001\u001a\u00020[J&\u0010\u0098\u0001\u001a\u00020#2\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u0087\u0001\u001a\u00020qH\u0082@ø\u0001\u0000¢\u0006\u0003\u0010\u009b\u0001J\t\u0010\u009c\u0001\u001a\u00020[H\u0002J\t\u0010\u009d\u0001\u001a\u00020[H\u0002J\u0007\u0010\u009e\u0001\u001a\u00020[J\t\u0010\u009f\u0001\u001a\u00020[H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b0\u000b0\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000b0\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060%0\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001f\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010\u000b0)¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R#\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001d\u001a\u0004\b/\u00100R\u0010\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u000e\u00105\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R'\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u001d\u001a\u0004\b7\u00100R/\u00109\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b0\u000b0\u000f0.¢\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u001a\u0010;\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010<\"\u0004\b@\u0010>R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010D\u001a\b\u0012\u0004\u0012\u00020F0E8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u001d\u001a\u0004\bG\u0010HR\u000e\u0010J\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020Q0P¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00100)¢\u0006\b\n\u0000\u001a\u0004\bU\u0010,R\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020W0P¢\u0006\b\n\u0000\u001a\u0004\bX\u0010SR\u0010\u0010Y\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 \u0001"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewModel;", "Lcom/xuehai/launcher/home/BaseHomeViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "TAG", "", "_dayWords", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/xuehai/launcher/common/data/entity/DayWords;", "_homePageData", "", "Lcom/xuehai/launcher/common/data/entity/HomePage;", "_homePageItemsData", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "", "Lcom/xuehai/launcher/home/HomeItem;", "appListData", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "Lkotlin/collections/ArrayList;", "appUpdateModel", "Lcom/xuehai/launcher/common/model/AppUpdateModel;", "apps", "Lkotlinx/coroutines/flow/StateFlow;", "getApps", "()Lkotlinx/coroutines/flow/StateFlow;", "apps$delegate", "Lkotlin/Lazy;", "checkControlApp", "Ljava/lang/Runnable;", "checkDataEntity", "Lcom/xuehai/launcher/data/CheckDataEntity;", "checkUpdateRequestDone", "", "controlApps", "", "getControlApps", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "countDown", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/data/CountDown;", "getCountDown", "()Landroidx/lifecycle/MutableLiveData;", "dayWords", "Lkotlinx/coroutines/flow/Flow;", "getDayWords", "()Lkotlinx/coroutines/flow/Flow;", "dayWords$delegate", "forbiddenLoadStatusListenerImpl", "com/xuehai/launcher/home/HomeViewModel$forbiddenLoadStatusListenerImpl$1", "Lcom/xuehai/launcher/home/HomeViewModel$forbiddenLoadStatusListenerImpl$1;", "forbiddenRequestDone", "homePageData", "getHomePageData", "homePageData$delegate", "homePageItemsData", "getHomePageItemsData", "isAppClickable", "()Z", "setAppClickable", "(Z)V", "isLogoutClickable", "setLogoutClickable", "loadAppPagesJob", "Lkotlinx/coroutines/Job;", "loadThemeJob", "messageShow", "Landroidx/lifecycle/LiveData;", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "getMessageShow", "()Landroidx/lifecycle/LiveData;", "messageShow$delegate", "needRestoreAppUpdate", "Ljava/util/concurrent/atomic/AtomicBoolean;", "requestDayWordsJob", "restoreAppUpdateJob", "resumeInstallJob", "showAppOperateWindowAction", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "getShowAppOperateWindowAction", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "themeData", "getThemeData", "tipModifyPasswordDialog", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "getTipModifyPasswordDialog", "tipPasswordJob", "addSpecialItems", "", "list", "", "appLayoutType", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "afterCheckData", "buildPages", "homeItemList", "pageSpanSize", "checkAppUpdate", "showLoading", "checkFontConfig", "checkMicroServer", "checkUpdate", "clearBlackApp", "clearBlackAppByRoot", "observable", "Lio/reactivex/Observable;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "clearBlackAppBySdk", "createAppCard", "Lcom/xuehai/launcher/home/HomeItem$AppCard;", "app", "doRules", "getContentItems", "type", "page", "getHomePage", "pageIndex", "getHomePageItems", "homePage", "loadAppPages", "loadAppPagesAndUpdateAll", "loadControlApps", "loadData", "loadTheme", "onAppClick", "view", "Landroid/view/View;", "appInfo", "updateDetail", "Lcom/xuehai/launcher/application/util/AppProgressHandler$UpdateDetail;", "onAppLongClick", "appCard", "onAppUpdateByWifiConnected", "onCleared", "onLicenseEvent", "event", "Lcom/xuehai/launcher/common/event/LicenseEvent;", "onPause", "onResume", "replenishMessageDialog", "needModifyPassword", "requestCountDown", "requestDayWords", "resetPasswordDialog", "account", "Lcom/xuehai/launcher/common/data/entity/Account;", "resumeInstall", "returnTop", "startAppSuccess", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lcom/xuehai/launcher/home/HomeItem$AppCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startRestoreUpdateSelfMonitor", "stopRestoreUpdateSelfMonitor", "switchCountdownStatus", "tipPassword", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeViewModel extends BaseHomeViewModel {
    private final String TAG;
    private final MutableStateFlow<DayWords> _dayWords;
    private final MutableStateFlow<List<HomePage>> _homePageData;
    private final MutableSharedFlow<Map<Integer, List<List<HomeItem>>>> _homePageItemsData;
    private final ArrayList<AppInfo> appListData;
    private final AppUpdateModel appUpdateModel;

    private final Lazy apps;
    private final Runnable checkControlApp;
    private CheckDataEntity checkDataEntity;
    private boolean checkUpdateRequestDone;
    private final MutableStateFlow<Set<String>> controlApps;
    private final MutableLiveData<List<CountDown>> countDown;

    private final Lazy dayWords;
    private final HomeViewModel$forbiddenLoadStatusListenerImpl$1 forbiddenLoadStatusListenerImpl;
    private boolean forbiddenRequestDone;

    private final Lazy homePageData;
    private final Flow<Map<Integer, List<List<HomeItem>>>> homePageItemsData;
    private boolean isAppClickable;
    private boolean isLogoutClickable;
    private Job loadAppPagesJob;
    private Job loadThemeJob;

    private final Lazy messageShow;
    private AtomicBoolean needRestoreAppUpdate;
    private Job requestDayWordsJob;
    private Job restoreAppUpdateJob;
    private Job resumeInstallJob;
    private final SingleLiveEvent<AppShortcut> showAppOperateWindowAction;
    private final MutableLiveData<Integer> themeData;
    private final SingleLiveEvent<DialogProvider.Builder> tipModifyPasswordDialog;
    private Job tipPasswordJob;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$checkAppUpdate$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        private static final void m1021invokeSuspend$lambda0(HomeViewModel homeViewModel, ServiceStatus serviceStatus) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(homeViewModel), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new HomeViewModel$checkAppUpdate$1$1$1(homeViewModel, serviceStatus, null), 2, null);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(continuation);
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
            final HomeViewModel homeViewModel = HomeViewModel.this;
            BoxManager.checkBox(new ServiceCallback.ServerCheck() {
                @Override
                public final void onFinish(ServiceStatus serviceStatus) {
                    HomeViewModel.AnonymousClass1.m1021invokeSuspend$lambda0(homeViewModel, serviceStatus);
                }
            }, true);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$checkUpdate$1", f = "HomeViewModel.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/data/CheckDataEntity;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$checkUpdate$1$2", f = "HomeViewModel.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super CheckDataEntity>, Throwable, Continuation<? super Unit>, Object> {
            private Object L$0;
            Object L$1;
            int label;
            final HomeViewModel this$0;

            AnonymousClass2(HomeViewModel homeViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = homeViewModel;
            }

            @Override
            public final Object invoke(FlowCollector<? super CheckDataEntity> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowCollector flowCollector = (FlowCollector) this.L$0;
                    Throwable th = (Throwable) this.L$1;
                    this.this$0.toastMessage("检查数据更新失败 : " + th.getMessage());
                    this.L$0 = null;
                    this.label = 1;
                    if (flowCollector.emit(null, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xuehai/launcher/data/CheckDataEntity;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$checkUpdate$1$3", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super CheckDataEntity>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final HomeViewModel this$0;

            AnonymousClass3(HomeViewModel homeViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
                this.this$0 = homeViewModel;
            }

            @Override
            public final Object invoke(FlowCollector<? super CheckDataEntity> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AbsViewModel.hideProgress$default(this.this$0, 0L, 1, null);
                this.this$0.getCountDown().postValue(CountDownConfig.getInstance().getCountDowns());
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(continuation);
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
                HomeViewModel.this.showProgress("正在检查数据更新...");
                TraceHelper.beginSection("checkUpdate");
                ModelFactory.getControlModel().startControlMode();
                final Flow<CheckDataEntity> flowRequestAfterLogin = ModelFactory.getAccountModel().requestAfterLogin(ModelFactory.getVersionModel().getAppSecurityVersion());
                Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.m2971catch(new Flow<CheckDataEntity>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$checkUpdate$1$invokeSuspend$$inlined$map$1$2", f = "HomeViewModel.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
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
                                AutoLogReportManager.INSTANCE.checkLocalTaskWithAutoLogReportAsync();
                                anonymousClass1.label = 1;
                                if (this.$this_unsafeFlow.emit((CheckDataEntity) obj, anonymousClass1) == coroutine_suspended) {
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
                        Object objCollect = flowRequestAfterLogin.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, new AnonymousClass2(HomeViewModel.this, null)), new AnonymousClass3(HomeViewModel.this, null));
                final HomeViewModel homeViewModel = HomeViewModel.this;
                this.label = 1;
                if (flowOnCompletion.collect(new FlowCollector() {
                    public final Object emit(CheckDataEntity checkDataEntity, Continuation<? super Unit> continuation) {
                        homeViewModel.checkDataEntity = checkDataEntity;
                        TraceHelper.endSection("checkUpdate");
                        homeViewModel.afterCheckData();
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((CheckDataEntity) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    class AnonymousClass1 extends FunctionReferenceImpl implements Function3<View, HomeItem.AppCard, AppProgressHandler.UpdateDetail, Unit> {
        AnonymousClass1(Object obj) {
            super(3, obj, HomeViewModel.class, "onAppClick", "onAppClick(Landroid/view/View;Lcom/xuehai/launcher/home/HomeItem$AppCard;Lcom/xuehai/launcher/application/util/AppProgressHandler$UpdateDetail;)V", 0);
        }

        @Override
        public Unit invoke(View view, HomeItem.AppCard appCard, AppProgressHandler.UpdateDetail updateDetail) {
            invoke2(view, appCard, updateDetail);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view, HomeItem.AppCard appCard, AppProgressHandler.UpdateDetail updateDetail) {
            Intrinsics.checkNotNullParameter(view, "p0");
            Intrinsics.checkNotNullParameter(appCard, "p1");
            Intrinsics.checkNotNullParameter(updateDetail, "p2");
            ((HomeViewModel) this.receiver).onAppClick(view, appCard, updateDetail);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    class AnonymousClass2 extends FunctionReferenceImpl implements Function1<HomeItem.AppCard, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, HomeViewModel.class, "onAppLongClick", "onAppLongClick(Lcom/xuehai/launcher/home/HomeItem$AppCard;)V", 0);
        }

        @Override
        public Unit invoke(HomeItem.AppCard appCard) {
            invoke2(appCard);
            return Unit.INSTANCE;
        }

        public final void invoke2(HomeItem.AppCard appCard) {
            Intrinsics.checkNotNullParameter(appCard, "p0");
            ((HomeViewModel) this.receiver).onAppLongClick(appCard);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$loadAppPages$1", f = "HomeViewModel.kt", i = {0}, l = {543, 602}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HomeViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objWithContext;
            List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                TraceHelper.beginSection("loadAppPages");
                this.L$0 = coroutineScope;
                this.label = 1;
                objWithContext = BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new HomeViewModel$loadAppPages$1$appList$1(null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    TraceHelper.endSection("loadAppPages");
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) objWithContext) {
                AppInfo appInfo = (AppInfo) obj2;
                MyLog.i("[Lc]::Debug", "应用列表中包含相机或相册");
                if ((Intrinsics.areEqual(appInfo.getPackageName(), CameraUtils.INSTANCE.getXhCamera()) || Intrinsics.areEqual(appInfo.getPackageName(), GalleryUtils.INSTANCE.getXhGallery())) ? false : true) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            MyLog.i("[Lc]::Debug", "loadAppPages appList: " + arrayList2.size());
            HomeViewModel.this.appListData.clear();
            HomeViewModel.this.appListData.addAll(arrayList2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj3 : arrayList2) {
                Integer numBoxInt = Boxing.boxInt(((AppInfo) obj3).getLayoutAppType());
                Object obj4 = linkedHashMap.get(numBoxInt);
                if (obj4 == null) {
                    obj4 = (List) new ArrayList();
                    linkedHashMap.put(numBoxInt, obj4);
                }
                ((List) obj4).add(obj3);
            }
            Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
            mutableMap.put(Boxing.boxInt(AppLayoutType.Default.INSTANCE.getType()), arrayList2);
            HashMap map = new HashMap();
            Iterable<HomePage> iterable = (Iterable) HomeViewModel.this._homePageData.getValue();
            HomeViewModel homeViewModel = HomeViewModel.this;
            for (HomePage homePage : iterable) {
                int type = homePage.getAppLayoutType().getType();
                ArrayList arrayList3 = new ArrayList();
                List list2 = (List) mutableMap.get(Boxing.boxInt(type));
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(homeViewModel.createAppCard((AppInfo) it.next(), homePage.getAppLayoutType()));
                    }
                }
                homeViewModel.addSpecialItems(arrayList3, homePage.getAppLayoutType());
                map.put(Boxing.boxInt(type), arrayList3);
            }
            int i2 = ApplicationManager.invariantDeviceProfile.numRows * ApplicationManager.invariantDeviceProfile.numColumns;
            HashMap map2 = new HashMap();
            Set<Integer> setKeySet = map.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "appItemsMap.keys");
            HomeViewModel homeViewModel2 = HomeViewModel.this;
            for (Integer num : setKeySet) {
                HashMap map3 = map2;
                Intrinsics.checkNotNullExpressionValue(num, "it");
                List list3 = (List) map.get(num);
                if (list3 != null) {
                    Intrinsics.checkNotNullExpressionValue(list3, "appItemsMap[it]");
                    list = CollectionsKt.toList(list3);
                } else {
                    list = null;
                }
                map3.put(num, homeViewModel2.buildPages(list, i2));
            }
            Map homePageItems = HomeViewModel.this.getHomePageItems();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            if (homePageItems != null && homePageItems.size() == map2.size()) {
                Iterator it2 = homePageItems.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    booleanRef.element = Intrinsics.areEqual(map2.get(entry.getKey()), entry.getValue());
                    if (!booleanRef.element) {
                        MyLog.i("[Lc]::Debug", "loadAppPages appList content not matched(" + ((Number) entry.getKey()).intValue() + ")!!!");
                        break;
                    }
                }
            } else {
                booleanRef.element = false;
                MyLog.i("[Lc]::Debug", "loadAppPages appList size not matched!!!");
            }
            if (booleanRef.element) {
                MyLog.i("[Lc]::Debug", "loadAppPages appList 内容没有发生变化，不必刷新");
            } else {
                this.L$0 = null;
                this.label = 2;
                if (HomeViewModel.this._homePageItemsData.emit(map2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            TraceHelper.endSection("loadAppPages");
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$loadData$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(continuation);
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
            HomeViewModel.this._homePageData.setValue(ViewPageModel.DefaultImpls.getHomePage$default(ModelFactory.getViewPageModel(), null, 1, null));
            HomeViewModel.this.requestDayWords();
            TraceHelper.beginSection("loadData");
            ModelFactory.getMdmModel().initMdmRules();
            ControlAppManager.INSTANCE.enableApps();
            LauncherUtil.INSTANCE.initInputMethod();
            HomeViewModel.this.checkMicroServer();
            SpecialApp.wakeUpResponse(HomeViewModel.this.getApplication());
            TraceHelper.endSection("loadData");
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$loadTheme$1", f = "HomeViewModel.kt", i = {}, l = {901, 922}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(continuation);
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
                PageTheme pageTheme = ModelFactory.getViewPageModel().getPageTheme();
                this.label = 1;
                obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new HomeViewModel$loadTheme$1$theme$1(pageTheme, null), this);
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
                ResultKt.throwOnFailure(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            Integer value = HomeViewModel.this.getThemeData().getValue();
            if (value == null || value.intValue() != iIntValue) {
                StringBuilder sb = new StringBuilder();
                sb.append("主题发生变化:");
                sb.append(iIntValue == R.style.CustomTheme_Dark ? "加载夜禁模式" : "显示默认主题");
                MyLog.i("[Lc]::", sb.toString());
                LiveDataExtKt.set(HomeViewModel.this.getThemeData(), Boxing.boxInt(iIntValue));
            }
            this.label = 2;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$onAppClick$1", f = "HomeViewModel.kt", i = {}, l = {711}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HomeItem.AppCard $appInfo;
        final AppProgressHandler.UpdateDetail $updateDetail;
        final View $view;
        Object L$0;
        int label;
        final HomeViewModel this$0;

        AnonymousClass1(AppProgressHandler.UpdateDetail updateDetail, HomeItem.AppCard appCard, HomeViewModel homeViewModel, View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$updateDetail = updateDetail;
            this.$appInfo = appCard;
            this.this$0 = homeViewModel;
            this.$view = view;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$updateDetail, this.$appInfo, this.this$0, this.$view, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            HomeViewModel homeViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$updateDetail.canStartApp()) {
                    if (!ApplicationUtil.isAppInstalled(this.$appInfo.getPackageName())) {
                        String downloadUrl = this.$appInfo.getDownloadUrl();
                        if (downloadUrl == null || downloadUrl.length() == 0) {
                            String packageName = this.$appInfo.getPackageName();
                            Intrinsics.checkNotNullExpressionValue(packageName, "appInfo.packageName");
                            if (!StartSpecialPackageNameUtils.isXhSpecialPackageName(packageName)) {
                                CustomToast.showToast("未获取到" + this.$appInfo.getAppName() + "下载信息!");
                            }
                        }
                    }
                    HomeViewModel homeViewModel2 = this.this$0;
                    Context context = this.$view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "view.context");
                    this.L$0 = homeViewModel2;
                    this.label = 1;
                    Object objStartAppSuccess = homeViewModel2.startAppSuccess(context, this.$appInfo, this);
                    if (objStartAppSuccess == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    homeViewModel = homeViewModel2;
                    obj = objStartAppSuccess;
                } else if (this.$updateDetail.canPause()) {
                    this.this$0.appUpdateModel.stopDownloadApp(new AppUpdateTask(this.$appInfo.getAppInfo()));
                } else if (this.$updateDetail.needReUpdate()) {
                    this.this$0.appUpdateModel.downloadApp(new AppUpdateTask(this.$appInfo.getAppInfo()), true);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            homeViewModel = (HomeViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            homeViewModel.setLogoutClickable(!((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$requestCountDown$1", f = "HomeViewModel.kt", i = {}, l = {973, 973}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(continuation);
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
                this.label = 1;
                obj = ModelFactory.getUserModel().getCountdownStatus(this);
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
                ResultKt.throwOnFailure(obj);
            }
            final HomeViewModel homeViewModel = HomeViewModel.this;
            this.label = 2;
            if (HttpRequestExtKt.doRequest((Flow) obj, new Function1<FlowRequestBuilder<List<? extends CountDown>>, Unit>() {

                @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "", "Lcom/xuehai/launcher/data/CountDown;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$requestCountDown$1$1$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C01411 extends SuspendLambda implements Function2<List<? extends CountDown>, Continuation<? super Unit>, Object> {
                    Object L$0;
                    int label;
                    final HomeViewModel this$0;

                    C01411(HomeViewModel homeViewModel, Continuation<? super C01411> continuation) {
                        super(2, continuation);
                        this.this$0 = homeViewModel;
                    }

                    @Override
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C01411 c01411 = new C01411(this.this$0, continuation);
                        c01411.L$0 = obj;
                        return c01411;
                    }

                    @Override
                    public final Object invoke(List<? extends CountDown> list, Continuation<? super Unit> continuation) {
                        return ((C01411) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getCountDown().postValue((List) this.L$0);
                        return Unit.INSTANCE;
                    }
                }

                @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/xuehai/launcher/data/CountDown;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$requestCountDown$1$1$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CountDown>>, Throwable, Continuation<? super Unit>, Object> {
                    int label;
                    final HomeViewModel this$0;

                    AnonymousClass2(HomeViewModel homeViewModel, Continuation<? super AnonymousClass2> continuation) {
                        super(3, continuation);
                        this.this$0 = homeViewModel;
                    }

                    @Override
                    public final Object invoke(FlowCollector<? super List<? extends CountDown>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                        return new AnonymousClass2(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getCountDown().postValue(CountDownConfig.getInstance().getCountDowns());
                        return Unit.INSTANCE;
                    }
                }

                {
                    super(1);
                }

                @Override
                public Unit invoke(FlowRequestBuilder<List<? extends CountDown>> flowRequestBuilder) {
                    invoke2((FlowRequestBuilder<List<CountDown>>) flowRequestBuilder);
                    return Unit.INSTANCE;
                }

                public final void invoke2(FlowRequestBuilder<List<CountDown>> flowRequestBuilder) {
                    Intrinsics.checkNotNullParameter(flowRequestBuilder, "$this$doRequest");
                    flowRequestBuilder.onSuccess(new C01411(homeViewModel, null));
                    flowRequestBuilder.onError(new AnonymousClass2(homeViewModel, null));
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$requestDayWords$1", f = "HomeViewModel.kt", i = {}, l = {874, 876}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(continuation);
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
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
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
                ResultKt.throwOnFailure(obj);
            }
            Flow<DayWords> flowReqDayWords = ModelFactory.getMessageModel().reqDayWords();
            final HomeViewModel homeViewModel = HomeViewModel.this;
            this.label = 2;
            if (flowReqDayWords.collect(new FlowCollector() {
                public final Object emit(DayWords dayWords, Continuation<? super Unit> continuation) {
                    homeViewModel._dayWords.setValue(dayWords);
                    return Unit.INSTANCE;
                }

                @Override
                public Object emit(Object obj2, Continuation continuation) {
                    return emit((DayWords) obj2, (Continuation<? super Unit>) continuation);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$resumeInstall$1", f = "HomeViewModel.kt", i = {}, l = {885, 886}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$resumeInstall$1$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AppUpdateTask>>, Object> {
            int label;

            C01431(Continuation<? super C01431> continuation) {
                super(2, continuation);
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01431(continuation);
            }

            @Override
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AppUpdateTask>> continuation) {
                return ((C01431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return ModelFactory.getAppUpdateModel().getInstallPauseAppUpdateTask();
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        ModelFactory.getAppUpdateModel().downloadApp((AppUpdateTask) it.next(), true);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.label = 2;
            obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new C01431(null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel", f = "HomeViewModel.kt", i = {0, 0, 1}, l = {730, 742}, m = "startAppSuccess", n = {"context", "appCard", "isSuccess"}, s = {"L$0", "L$1", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeViewModel.this.startAppSuccess(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$startRestoreUpdateSelfMonitor$1", f = "HomeViewModel.kt", i = {}, l = {811}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/common/network/NetworkType;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$startRestoreUpdateSelfMonitor$1$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01441 extends SuspendLambda implements Function2<NetworkType, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;
            final HomeViewModel this$0;

            C01441(HomeViewModel homeViewModel, Continuation<? super C01441> continuation) {
                super(2, continuation);
                this.this$0 = homeViewModel;
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01441 c01441 = new C01441(this.this$0, continuation);
                c01441.L$0 = obj;
                return c01441;
            }

            @Override
            public final Object invoke(NetworkType networkType, Continuation<? super Unit> continuation) {
                return ((C01441) create(networkType, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (((NetworkType) this.L$0).getIsAvailable() && this.this$0.needRestoreAppUpdate.compareAndSet(true, false)) {
                    MyLog.i("[Lc]::App", "已重新联网，自动检查更新平台");
                    Job job = this.this$0.restoreAppUpdateJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.this$0.restoreAppUpdateJob = null;
                    HomeViewModel.checkAppUpdate$default(this.this$0, false, 1, null);
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass1(continuation);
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
                this.label = 1;
                if (FlowKt.collectLatest(NetworkUtil.INSTANCE.getNetworkType(), new C01441(HomeViewModel.this, null), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$tipPassword$1", f = "HomeViewModel.kt", i = {0, 1}, l = {938, 939}, m = "invokeSuspend", n = {"switchAsync", "account"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HomeViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            Account account;
            PwdChangeSwitch pwdChangeSwitch;
            DialogProvider.Builder builderReplenishMessageDialog;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (!SessionData.INSTANCE.firstTipModifyPassword()) {
                    return Unit.INSTANCE;
                }
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, ThreadPlugins.INSTANCE.getRequestDispatcher(), null, new HomeViewModel$tipPassword$1$switchAsync$1(null), 2, null);
                this.L$0 = deferredAsync$default;
                this.label = 1;
                obj = BuildersKt__Builders_commonKt.async$default(coroutineScope, ThreadPlugins.INSTANCE.getIoDispatcher(), null, new HomeViewModel$tipPassword$1$accountAsync$1(null), 2, null).await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    account = (Account) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pwdChangeSwitch = (PwdChangeSwitch) obj;
                    if (account == null && !account.isOauthUserCenter()) {
                        boolean zNeedModifyPassword = pwdChangeSwitch.needModifyPassword();
                        builderReplenishMessageDialog = account.checkCompleted() ? HomeViewModel.this.replenishMessageDialog(zNeedModifyPassword) : zNeedModifyPassword ? HomeViewModel.this.resetPasswordDialog(account) : (DialogProvider.Builder) null;
                        if (builderReplenishMessageDialog != null) {
                            HomeViewModel homeViewModel = HomeViewModel.this;
                            if (!pwdChangeSwitch.forceChangePassword()) {
                                DialogProvider.Builder.negative$default(builderReplenishMessageDialog, "下次再说", null, 2, null);
                                SessionData.INSTANCE.updateModifyPasswordTipTime();
                            }
                            LiveDataExtKt.set(homeViewModel.getTipModifyPasswordDialog(), builderReplenishMessageDialog);
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
                deferredAsync$default = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Account account2 = (Account) obj;
            this.L$0 = account2;
            this.label = 2;
            Object objAwait = deferredAsync$default.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            account = account2;
            obj = objAwait;
            pwdChangeSwitch = (PwdChangeSwitch) obj;
            if (account == null) {
                return Unit.INSTANCE;
            }
            boolean zNeedModifyPassword2 = pwdChangeSwitch.needModifyPassword();
            if (account.checkCompleted()) {
            }
            if (builderReplenishMessageDialog != null) {
            }
            return Unit.INSTANCE;
        }
    }

    public HomeViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.TAG = "HomeViewModel";
        this.messageShow = LazyKt.lazy(new Function0<LiveData<MessageEntity>>() {
            @Override
            public final LiveData<MessageEntity> invoke() {
                return ModelFactory.getMessageModel().getShowMessage();
            }
        });
        this.tipModifyPasswordDialog = new SingleLiveEvent<>();
        this.themeData = new MutableLiveData<>();
        this.appUpdateModel = ModelFactory.getAppUpdateModel();
        this.showAppOperateWindowAction = new SingleLiveEvent<>();
        this.controlApps = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.isAppClickable = true;
        this.isLogoutClickable = true;
        this.countDown = new MutableLiveData<>();
        this.apps = LazyKt.lazy(new Function0<StateFlow<? extends List<? extends AppInfo>>>() {
            @Override
            public final StateFlow<? extends List<? extends AppInfo>> invoke() {
                return ModelFactory.getAppModel().getApps();
            }
        });
        this._dayWords = StateFlowKt.MutableStateFlow(null);
        this.dayWords = LazyKt.lazy(new Function0<Flow<? extends DayWords>>() {
            {
                super(0);
            }

            @Override
            public final Flow<? extends DayWords> invoke() {
                return FlowKt.distinctUntilChanged(this.this$0._dayWords, new Function2<DayWords, DayWords, Boolean>() {
                    @Override
                    public final Boolean invoke(DayWords dayWords, DayWords dayWords2) {
                        return Boolean.valueOf(dayWords2 != null && dayWords2.sameContent(dayWords));
                    }
                });
            }
        });
        this._homePageItemsData = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this._homePageData = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.homePageItemsData = this._homePageItemsData;
        this.homePageData = LazyKt.lazy(new Function0<MutableStateFlow<List<? extends HomePage>>>() {
            {
                super(0);
            }

            @Override
            public final MutableStateFlow<List<? extends HomePage>> invoke() {
                return this.this$0._homePageData;
            }
        });
        this.appListData = new ArrayList<>();
        this.checkControlApp = new Runnable() {
            @Override
            public final void run() {
                HomeViewModel.m1008checkControlApp$lambda1(this.f$0);
            }
        };
        this.forbiddenLoadStatusListenerImpl = new OnLoadCompleteListener() {
            @Override
            public void onLoadComplete() {
                this.this$0.forbiddenRequestDone = true;
                if (this.this$0.checkUpdateRequestDone) {
                    AbsViewModel.hideProgress$default(this.this$0, 0L, 1, null);
                }
            }
        };
        this.needRestoreAppUpdate = new AtomicBoolean(false);
    }

    private final void addSpecialItems(List<HomeItem> list, AppLayoutType appLayoutType) {
        DayWords latelyDayWord;
        if (((appLayoutType instanceof AppLayoutType.Default) || (appLayoutType instanceof AppLayoutType.General)) && (latelyDayWord = ModelFactory.getMessageModel().getLatelyDayWord()) != null) {
            list.add(0, new HomeItem.DayWord(latelyDayWord));
        }
        if (Intrinsics.areEqual(appLayoutType, AppLayoutType.Default.INSTANCE)) {
            if (SpecialApp.isUseXhSettings()) {
                list.add(HomeItemCreator.INSTANCE.settingsAppCard(new Function3<View, HomeItem.AppCard, AppProgressHandler.UpdateDetail, Unit>() {
                    {
                        super(3);
                    }

                    @Override
                    public Unit invoke(View view, HomeItem.AppCard appCard, AppProgressHandler.UpdateDetail updateDetail) {
                        invoke2(view, appCard, updateDetail);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view, HomeItem.AppCard appCard, AppProgressHandler.UpdateDetail updateDetail) {
                        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                        Intrinsics.checkNotNullParameter(appCard, "<anonymous parameter 1>");
                        Intrinsics.checkNotNullParameter(updateDetail, "<anonymous parameter 2>");
                        MyLog.i(HomeViewModel.this.TAG, "AppCardHolder， isClickable=false");
                        BuryDetail.onClick("10063");
                        Application application = HomeViewModel.this.getApplication();
                        final HomeViewModel homeViewModel = HomeViewModel.this;
                        Function1<String, Unit> function1 = new Function1<String, Unit>() {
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
                                homeViewModel.showProgress(str);
                            }
                        };
                        final HomeViewModel homeViewModel2 = HomeViewModel.this;
                        SpecialApp.startXhSettingsOrInstall(application, function1, new Function0<Unit>() {
                            {
                                super(0);
                            }

                            @Override
                            public Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            public final void invoke2() {
                                AbsViewModel.hideProgress$default(homeViewModel2, 0L, 1, null);
                            }
                        });
                    }
                }));
            }
            list.add(HomeItemCreator.INSTANCE.logoutAppCard(new Function3<View, HomeItem.AppCard, AppProgressHandler.UpdateDetail, Unit>() {
                {
                    super(3);
                }

                @Override
                public Unit invoke(View view, HomeItem.AppCard appCard, AppProgressHandler.UpdateDetail updateDetail) {
                    invoke2(view, appCard, updateDetail);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view, HomeItem.AppCard appCard, AppProgressHandler.UpdateDetail updateDetail) {
                    Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(appCard, "<anonymous parameter 1>");
                    Intrinsics.checkNotNullParameter(updateDetail, "<anonymous parameter 2>");
                    MyLog.i(HomeViewModel.this.TAG, "AppCardHolder， isClickable=false");
                    if (HomeViewModel.this.getIsLogoutClickable()) {
                        HomeViewModel.this.setAppClickable(false);
                        BuryDetail.onClick("10016");
                        final HomeViewModel homeViewModel = HomeViewModel.this;
                        AbsViewModel.logout$default(homeViewModel, false, false, false, new Function0<Unit>() {
                            {
                                super(0);
                            }

                            @Override
                            public Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            public final void invoke2() {
                                homeViewModel.setLogoutClickable(true);
                            }
                        }, 7, null);
                    }
                }
            }));
        } else {
            if (Intrinsics.areEqual(appLayoutType, AppLayoutType.General.INSTANCE)) {
                List<HomeItem> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    list.add(HomeItemCreator.INSTANCE.emptyView(1));
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(appLayoutType, AppLayoutType.Personal.INSTANCE)) {
                List<HomeItem> list3 = list;
                if (list3 == null || list3.isEmpty()) {
                    list.add(HomeItemCreator.INSTANCE.emptyView(1));
                }
            }
        }
    }

    private final void afterCheckData() {
        TraceHelper.beginSection("afterCheckData");
        checkAppUpdate$default(this, false, 1, null);
        doRules();
        CheckDataEntity checkDataEntity = this.checkDataEntity;
        if (checkDataEntity != null) {
            ModelFactory.getAssistModel().sendAssistMessage(JsonUtil.objToJson(checkDataEntity.getAssist()));
        }
        checkFontConfig();
        LocationHelper.start();
        ModelFactory.getMessageModel().initializePushMessage(true);
        ModelFactory.getControlModel().reqSceneControlDetail(SessionData.getUserId()).subscribe(new MyObserver(getCompositeDisposable()));
        ModelFactory.getMdmModel().reqSecretKeyLocalSpecial().subscribe(new MyObserver(getCompositeDisposable()));
        AppModel appModel = ModelFactory.getAppModel();
        appModel.unShelveAppList().subscribe(new MyObserver(getCompositeDisposable()));
        AppModel.DefaultImpls.reqPatchInfos$default(appModel, null, 1, null).subscribe(new MyObserver(getCompositeDisposable()));
        if (!NotificationUtil.areNotificationsEnabled(getApplication())) {
            BuryDetail.onClick("10199");
        }
        TraceHelper.endSection("afterCheckData");
    }

    private final List<List<HomeItem>> buildPages(List<? extends HomeItem> homeItemList, int pageSpanSize) {
        List<? extends HomeItem> list = homeItemList;
        int i = 0;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        MyLog.i("[Lc]::Debug", "loadAppPages pageSpanSize: " + pageSpanSize + "; homeItemList: " + homeItemList.size());
        int i2 = 0;
        for (Object obj : homeItemList) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HomeItem homeItem = (HomeItem) obj;
            int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtMost(homeItem.getSpanSize(), ApplicationManager.invariantDeviceProfile.numColumns), pageSpanSize);
            i2 += iCoerceAtMost;
            if (i2 > pageSpanSize) {
                MyLog.i("[Lc]::Debug", "loadAppPages curItems: " + arrayList2.size() + "; curSpanSize = " + (i2 - iCoerceAtMost) + ", 超出单页限制，放入下一页");
                arrayList.add(new ArrayList(arrayList2));
                arrayList2.clear();
                i2 = iCoerceAtMost;
            }
            arrayList2.add(homeItem);
            if (i == homeItemList.size() - 1) {
                arrayList.add(new ArrayList(arrayList2));
            }
            i = i3;
        }
        MyLog.i("[Lc]::Debug", "loadAppPages pages: " + arrayList.size());
        return arrayList;
    }

    private final void checkAppUpdate(boolean showLoading) {
        MyLog.i("[Lc]::", "正在检查下载资源...");
        if (showLoading) {
            showProgress("正在检查下载资源...");
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getRequestDispatcher(), null, new AnonymousClass1(null), 2, null);
    }

    static void checkAppUpdate$default(HomeViewModel homeViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        homeViewModel.checkAppUpdate(z);
    }

    private static final void m1008checkControlApp$lambda1(HomeViewModel homeViewModel) {
        Intrinsics.checkNotNullParameter(homeViewModel, "this$0");
        HashSet hashSet = new HashSet();
        for (AppInfo appInfo : new ArrayList(homeViewModel.appListData)) {
            ControlModel controlModel = ModelFactory.getControlModel();
            String packageName = appInfo.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName");
            if (controlModel.checkInControl(packageName)) {
                hashSet.add(appInfo.getPackageName());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(homeViewModel), null, null, new HomeViewModel$checkControlApp$1$2(homeViewModel, hashSet, null), 3, null);
    }

    private final void checkFontConfig() {
        ModelFactory.getSystemModel().reqFontConfig().subscribe(new MyObserver<List<? extends FontEntity>>(getCompositeDisposable()) {
            @Override
            public void onNext(List<? extends FontEntity> result) throws IOException {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                FontManager.refreshFontConfig(result);
            }
        });
    }

    private final void checkMicroServer() {
        showProgress("正在请求微服务...");
        RequestHelper.reqMicroService(new ZCallback<String>() {
            @Override
            public void onCompleted() {
                HomeViewModel.this.checkUpdate();
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(HomeViewModel.this.getShowMessage(), "获取微服务失败: " + errorMsg + '(' + errorCode + ')');
            }

            @Override
            public void onNext(String result) {
            }
        });
    }

    private final void checkUpdate() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(null), 2, null);
    }

    private final void clearBlackAppByRoot(Observable<HashSet<String>> observable) {
        showProgress("正在清理系统, 请稍后...");
        observable.subscribeOn(ThreadPlugins.ioScheduler()).flatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeViewModel.m1009clearBlackAppByRoot$lambda15((HashSet) obj);
            }
        }).observeOn(Schedulers.newThread()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeViewModel.m1010clearBlackAppByRoot$lambda16((String) obj);
            }
        }).reduce(new BiFunction() {
            @Override
            public final Object apply(Object obj, Object obj2) {
                return HomeViewModel.m1011clearBlackAppByRoot$lambda17((Boolean) obj, (Boolean) obj2);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                HomeViewModel.m1012clearBlackAppByRoot$lambda18(this.f$0);
            }
        }).subscribe(new MyMaybeObserver<Boolean>() {
            @Override
            public void onSuccess(Object obj) {
                onSuccess(((Boolean) obj).booleanValue());
            }

            public void onSuccess(boolean result) {
                super.onSuccess((AnonymousClass5) Boolean.valueOf(result));
                if (result) {
                    ZCommand.reboot();
                }
            }
        });
    }

    private static final ObservableSource m1009clearBlackAppByRoot$lambda15(HashSet hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "blackLists");
        return Observable.fromIterable(hashSet);
    }

    private static final Boolean m1010clearBlackAppByRoot$lambda16(String str) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(str);
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
        boolean zDeleteSysFile = false;
        if (appShortcut.isInstalled()) {
            MyLog.i("[Lc]::App", "删除不保留应用 ：" + str);
            if (appShortcut.isSystemApp()) {
                zDeleteSysFile = RootSysProcess.deleteSysFile(appShortcut.getSourceDir());
            } else {
                PolicyManager.getApplicationPolicyProxy().uninstallApplication(str);
            }
            if (zDeleteSysFile) {
                MyLog.i("[Lc]::App", "已删除 ：" + appShortcut.getAppName() + '(' + appShortcut.getPackageName() + ')');
            }
        }
        return Boolean.valueOf(zDeleteSysFile);
    }

    private static final Boolean m1011clearBlackAppByRoot$lambda17(Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(bool, "aBoolean");
        Intrinsics.checkNotNullParameter(bool2, "aBoolean2");
        return Boolean.valueOf(bool.booleanValue() | bool2.booleanValue());
    }

    private static final void m1012clearBlackAppByRoot$lambda18(HomeViewModel homeViewModel) {
        Intrinsics.checkNotNullParameter(homeViewModel, "this$0");
        ModelFactory.getMdmModel().runUserMdmRules();
        AbsViewModel.hideProgress$default(homeViewModel, 0L, 1, null);
    }

    private final void clearBlackAppBySdk(Observable<HashSet<String>> observable) {
        observable.observeOn(ThreadPlugins.installScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeViewModel.m1013clearBlackAppBySdk$lambda13((HashSet) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeViewModel.m1014clearBlackAppBySdk$lambda14((Unit) obj);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }

    private static final Unit m1013clearBlackAppBySdk$lambda13(HashSet hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "blackList");
        HashSet<String> fixAppWhiteList = ModelFactory.getMdmModel().getFixAppWhiteList();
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

    private static final Unit m1014clearBlackAppBySdk$lambda14(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        EventBus.getDefault().post(new ForceCheckSceneControlEvent());
        ModelFactory.getMdmModel().runUserMdmRules();
        return Unit.INSTANCE;
    }

    private final HomeItem.AppCard createAppCard(AppInfo app, AppLayoutType appLayoutType) {
        return HomeItemCreator.INSTANCE.createAppCard(app, appLayoutType, new AnonymousClass1(this), new AnonymousClass2(this));
    }

    private final void doRules() {
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return HomeViewModel.m1017doRules$lambda7();
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeViewModel.m1018doRules$lambda8((Long) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeViewModel.m1019doRules$lambda9((Unit) obj);
            }
        }).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeViewModel.m1015doRules$lambda10((Long) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                HomeViewModel.m1016doRules$lambda11(this.f$0);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
        clearBlackApp();
    }

    private static final ObservableSource m1015doRules$lambda10(Long l) {
        Intrinsics.checkNotNullParameter(l, "it");
        return ModelFactory.getFirewallModel().reqFirewallConfigs(l.longValue());
    }

    private static final void m1016doRules$lambda11(HomeViewModel homeViewModel) {
        Intrinsics.checkNotNullParameter(homeViewModel, "this$0");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(homeViewModel), ThreadPlugins.INSTANCE.getFirewallExecutorStub().getCoroutineDispatcher(), null, new HomeViewModel$doRules$5$1(null), 2, null);
    }

    private static final Long m1017doRules$lambda7() {
        return Long.valueOf(ModelFactory.getVersionModel().getFirewallRulesVersion());
    }

    private static final ObservableSource m1018doRules$lambda8(Long l) {
        Intrinsics.checkNotNullParameter(l, "it");
        return ModelFactory.getFirewallModel().reqFirewallRules(l.longValue());
    }

    private static final Long m1019doRules$lambda9(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        return Long.valueOf(ModelFactory.getVersionModel().getFirewallConfigVersion());
    }

    private final Map<Integer, List<List<HomeItem>>> getHomePageItems() {
        List<Map<Integer, List<List<HomeItem>>>> replayCache = this._homePageItemsData.getReplayCache();
        List<Map<Integer, List<List<HomeItem>>>> list = replayCache;
        return list == null || list.isEmpty() ? (Map) null : replayCache.get(0);
    }

    private final void onAppClick(View view, HomeItem.AppCard appInfo, AppProgressHandler.UpdateDetail updateDetail) {
        if (!this.isAppClickable) {
            MyLog.i(this.TAG, "AppCardHolder， isClickable = return");
        } else {
            MyLog.i(this.TAG, "AppCardHolder， isClickable = true , skip app");
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(updateDetail, appInfo, this, view, null), 2, null);
        }
    }

    private final void onAppLongClick(HomeItem.AppCard appCard) {
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(appCard.getPackageName());
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(appCard.packageName)");
        if (!appShortcut.isInstalled()) {
            appShortcut.setAppName(appCard.getAppName());
            appShortcut.setVersionName(appCard.getVersionName());
        }
        appShortcut.setAppIcon(appCard.getAppIcon());
        appShortcut.setIconUrl(appCard.getIconUrl());
        this.showAppOperateWindowAction.postValue(appShortcut);
    }

    private final DialogProvider.Builder replenishMessageDialog(final boolean needModifyPassword) {
        ModelFactory.getAccountModel().increaseTipReplenishCount();
        return DialogProvider.Builder.message$default(new DialogProvider.Builder(), "为保障你的账号安全,请完善用户信息并重置密码!", 0, 2, null).positive("立即操作", new Function1<View, Unit>() {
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
                SingleLiveEvent postcard = HomeViewModel.this.getPostcard();
                Postcard postcard2 = new Postcard("/library/user/info/replenish");
                boolean z = needModifyPassword;
                Bundle bundle = new Bundle();
                bundle.putBoolean("modifyPassword", z);
                bundle.putBoolean("statusIsLogin", true);
                postcard2.setExtras(bundle);
                LiveDataExtKt.set(postcard, postcard2);
                HomeViewModel.this.hideProgress(1000L);
            }
        });
    }

    private final void requestDayWords() {
        Job job = this.requestDayWordsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.requestDayWordsJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(null), 2, null);
    }

    private final DialogProvider.Builder resetPasswordDialog(Account account) {
        return DialogProvider.Builder.message$default(new DialogProvider.Builder(), "为保障你的账号安全,请完善用户信息并重置密码!", 0, 2, null).positive("立即操作", new Function1<View, Unit>() {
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
                SingleLiveEvent postcard = HomeViewModel.this.getPostcard();
                Postcard postcardBuild = ZRouter.build("/user/password/modifyByQuestion");
                Bundle bundle = new Bundle();
                bundle.putString("account", SessionData.getAccountName());
                postcardBuild.setExtras(bundle);
                LiveDataExtKt.set(postcard, postcardBuild);
                HomeViewModel.this.hideProgress(1000L);
            }
        });
    }

    private final void resumeInstall() {
        Job job = this.resumeInstallJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.resumeInstallJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(null), 2, null);
    }

    private final Object startAppSuccess(Context context, HomeItem.AppCard appCard, Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        boolean zStartXueHaiApp;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object objWithContext = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            HomeViewModel$startAppSuccess$needControl$1 homeViewModel$startAppSuccess$needControl$1 = new HomeViewModel$startAppSuccess$needControl$1(context, appCard, null);
            anonymousClass12.L$0 = context;
            anonymousClass12.L$1 = appCard;
            anonymousClass12.label = 1;
            objWithContext = BuildersKt.withContext(main, homeViewModel$startAppSuccess$needControl$1, anonymousClass12);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zStartXueHaiApp = anonymousClass12.Z$0;
                ResultKt.throwOnFailure(objWithContext);
                return Boxing.boxBoolean(zStartXueHaiApp);
            }
            appCard = (HomeItem.AppCard) anonymousClass12.L$1;
            context = (Context) anonymousClass12.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        if (((Boolean) objWithContext).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        LauncherSPUtil.updateNewAppStatus(appCard.getPackageName(), false);
        String packageName = appCard.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "appCard.packageName");
        ProviderUtil.readAllMessage(context, packageName);
        zStartXueHaiApp = ApplicationManager.startXueHaiApp(context, appCard.getAppInfo());
        if (zStartXueHaiApp) {
            ControlsHelper controlsHelper = ControlsHelper.INSTANCE;
            AppInfo appInfo = appCard.getAppInfo();
            anonymousClass12.L$0 = null;
            anonymousClass12.L$1 = null;
            anonymousClass12.Z$0 = zStartXueHaiApp;
            anonymousClass12.label = 2;
            if (controlsHelper.report((14 & 1) != 0 ? null : appInfo, (14 & 2) != 0, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? null : null, anonymousClass12) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(zStartXueHaiApp);
    }

    private final void startRestoreUpdateSelfMonitor() {
        if (this.needRestoreAppUpdate.compareAndSet(false, true)) {
            MyLog.i("[Lc]::App", "下次联网时，自动检查更新平台");
            Job job = this.restoreAppUpdateJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.restoreAppUpdateJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(null), 2, null);
        }
    }

    private final void stopRestoreUpdateSelfMonitor() {
        this.needRestoreAppUpdate.compareAndSet(true, false);
        Job job = this.restoreAppUpdateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.restoreAppUpdateJob = null;
    }

    private final void tipPassword() {
        Job job = this.tipPasswordJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.tipPasswordJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(null), 2, null);
    }

    public final void clearBlackApp() {
        Observable<HashSet<String>> appBlackList = ModelFactory.getMdmModel().getAppBlackList();
        if (DeviceSupportCompat.INSTANCE.isSDKSupport()) {
            clearBlackAppBySdk(appBlackList);
        } else {
            clearBlackAppByRoot(appBlackList);
        }
    }

    public final StateFlow<List<AppInfo>> getApps() {
        return (StateFlow) this.apps.getValue();
    }

    public final List<HomeItem> getContentItems(int type, int page) {
        List<List<HomeItem>> list;
        Map<Integer, List<List<HomeItem>>> homePageItems = getHomePageItems();
        if (homePageItems == null || (list = homePageItems.get(Integer.valueOf(type))) == null) {
            return null;
        }
        List<HomeItem> list2 = (page < 0 || page >= list.size()) ? (List) null : list.get(page);
        if (list2 == null) {
            return null;
        }
        MyLog.i("[Lc]::", "getContentItems type:" + type + "; page:" + page + "; " + list2.size());
        return list2;
    }

    public final MutableStateFlow<Set<String>> getControlApps() {
        return this.controlApps;
    }

    public final MutableLiveData<List<CountDown>> getCountDown() {
        return this.countDown;
    }

    public final Flow<DayWords> getDayWords() {
        return (Flow) this.dayWords.getValue();
    }

    public final HomePage getHomePage(int pageIndex) {
        List<HomePage> value = this._homePageData.getValue();
        List<HomePage> list = value;
        return list == null || list.isEmpty() ? (HomePage) null : (pageIndex < 0 || pageIndex >= value.size()) ? (HomePage) null : value.get(pageIndex);
    }

    public final Flow<List<HomePage>> getHomePageData() {
        return (Flow) this.homePageData.getValue();
    }

    public final List<List<HomeItem>> getHomePageItems(HomePage homePage) {
        Map<Integer, List<List<HomeItem>>> homePageItems;
        List<List<HomeItem>> list;
        if (homePage == null || (homePageItems = getHomePageItems()) == null || (list = homePageItems.get(Integer.valueOf(homePage.getAppLayoutType().getType()))) == null) {
            return null;
        }
        MyLog.i("[Lc]::", "getHomePageItems type:" + homePage.getAppLayoutType().getType() + "; " + list.size());
        return list;
    }

    public final Flow<Map<Integer, List<List<HomeItem>>>> getHomePageItemsData() {
        return this.homePageItemsData;
    }

    public final LiveData<MessageEntity> getMessageShow() {
        return (LiveData) this.messageShow.getValue();
    }

    public final SingleLiveEvent<AppShortcut> getShowAppOperateWindowAction() {
        return this.showAppOperateWindowAction;
    }

    public final MutableLiveData<Integer> getThemeData() {
        return this.themeData;
    }

    public final SingleLiveEvent<DialogProvider.Builder> getTipModifyPasswordDialog() {
        return this.tipModifyPasswordDialog;
    }

    public final boolean getIsAppClickable() {
        return this.isAppClickable;
    }

    public final boolean getIsLogoutClickable() {
        return this.isLogoutClickable;
    }

    public final void loadAppPages() {
        Job job = this.loadAppPagesJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loadAppPagesJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(null), 2, null);
    }

    public final void loadAppPagesAndUpdateAll() {
        MyLog.i("[Lc]::", "正在加载应用列表, 请稍后!");
        checkAppUpdate$default(this, false, 1, null);
        loadAppPages();
    }

    public final void loadControlApps() {
        ThreadPlugins.runInWorkThread$default(this.checkControlApp, 0L, 2, null);
    }

    public final void loadData() {
        DownloadManager.start();
        this.isAppClickable = true;
        this.isLogoutClickable = true;
        ForbiddenLoadStatusManager.INSTANCE.getInstance().registerLoadComplete(this.forbiddenLoadStatusListenerImpl);
        showProgress("加载中...");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(null), 2, null);
    }

    public final void loadTheme() {
        Job job = this.loadThemeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loadThemeJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new AnonymousClass1(null), 2, null);
    }

    public final void onAppUpdateByWifiConnected() {
        MyLog.i("[Lc]::", "网络连接上后检查下载资源...");
        checkAppUpdate(false);
    }

    @Override
    protected void onCleared() {
        ThreadPlugins.removeWorkCallbacks(this.checkControlApp);
        ForbiddenLoadStatusManager.INSTANCE.getInstance().unregisterLoadComplete(this.forbiddenLoadStatusListenerImpl);
        super.onCleared();
    }

    public final void onLicenseEvent(LicenseEvent event) {
        List<DeviceLicense> sdkLicenses;
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            getApplication();
            CheckDataEntity checkDataEntity = this.checkDataEntity;
            if (checkDataEntity != null && (sdkLicenses = checkDataEntity.getSdkLicenses()) != null) {
                Iterator<T> it = sdkLicenses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((DeviceLicense) next).getType() == 0) {
                            break;
                        }
                    }
                }
                DeviceLicense deviceLicense = (DeviceLicense) next;
                if (deviceLicense != null && deviceLicense.getStatus() == 0) {
                    ModelFactory.getSystemModel().activeLicense(deviceLicense.getId(), null);
                }
            }
            LauncherUtil.INSTANCE.initInputMethod();
        }
    }

    public final void onPause() {
        this.isAppClickable = false;
        this.isLogoutClickable = false;
        tipPassword();
        loadTheme();
    }

    public final void onResume() {
        DownloadManager.start();
        this.isAppClickable = true;
        this.isLogoutClickable = true;
        tipPassword();
        loadTheme();
    }

    public final void requestCountDown() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void returnTop() {
        requestDayWords();
        resumeInstall();
    }

    public final void setAppClickable(boolean z) {
        this.isAppClickable = z;
    }

    public final void setLogoutClickable(boolean z) {
        this.isLogoutClickable = z;
    }

    public final void switchCountdownStatus() {
        this.countDown.postValue(CountDownConfig.getInstance().getCountDowns());
    }
}
