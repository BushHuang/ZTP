package com.xuehai.launcher.control.data;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.reflect.TypeToken;
import com.xh.view.ToastUtil;
import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ClassModeConfigResponse;
import com.xuehai.launcher.common.data.entity.ControlDetailEntity;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.ControlModeEntity;
import com.xuehai.launcher.common.data.entity.ControlPolicy;
import com.xuehai.launcher.common.data.entity.ControlRecordFilterResp;
import com.xuehai.launcher.common.data.entity.ControlRecordListResp;
import com.xuehai.launcher.common.data.entity.ControlSwitchResponse;
import com.xuehai.launcher.common.data.entity.CurfewTime;
import com.xuehai.launcher.common.data.entity.HolidaySwitchState;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.data.entity.PeriodConfig;
import com.xuehai.launcher.common.data.entity.PersonAppDetailBean;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.common.data.entity.StudentControlListEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.util.CameraUtils;
import com.xuehai.launcher.common.util.GalleryUtils;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.CommonControlsManager;
import com.xuehai.launcher.control.ControlsRefreshManager;
import com.xuehai.launcher.control.LongTimeManager;
import com.xuehai.launcher.control.NightForbidManager;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.data.ControlDataSource;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.eyeshield.EyeShieldManager;
import com.xuehai.launcher.control.manager.ForbiddenLoadStatusManager;
import com.xuehai.launcher.control.scene.SceneControlManager;
import com.xuehai.launcher.control.scene.SceneControlStatus;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.control.widget.EyeShieldConfig;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.ControlSwitchRequest;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.db.room.entities.ControlModeApp;
import com.xuehai.provider.core.db.CPVDControlData;
import com.xuehai.provider.core.dto.CPVDControl;
import com.xuehai.provider.core.dto.CPVDControlApp;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.ControlManager;
import com.xuehai.service.control.ControlReq;
import com.xuehai.service.control.SceneInfo;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import okhttp3.Headers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000Þ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 º\u00012\u00020\u0001:\u0002º\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ \u0010\u0011\u001a\u00020\u00122\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0014j\b\u0012\u0004\u0012\u00020\r`\u0015H\u0002J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\rJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u0006\u0010\u001f\u001a\u00020\u0012J\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000bJ\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001dJ%\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010&J\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010)J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+J\u0018\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u0002002\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u000bJ\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020\r05H\u0002J\b\u00106\u001a\u0004\u0018\u000102J\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b\u0018\u000108J\u0006\u00109\u001a\u00020\u000bJ\u0006\u0010:\u001a\u00020\u000bJ\u0006\u0010;\u001a\u00020\u000bJ\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\r05J\u0010\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u000bJ\u000e\u0010B\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020\u001bJ\"\u0010D\u001a\u0004\u0018\u00010\u001e2\u0006\u0010E\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u001bH\u0002J\u0010\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010C\u001a\u00020\u001bJ\u0012\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0I0\u001dJ\u0012\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020I0\u001dJ\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020J0I2\b\u0010M\u001a\u0004\u0018\u000102J\u0012\u0010N\u001a\u0004\u0018\u0001022\b\b\u0002\u0010C\u001a\u00020\u001bJ\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020SJ\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XJ\u001c\u0010Y\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020XJ\u0010\u0010[\u001a\u00020\u00122\b\u0010\\\u001a\u0004\u0018\u00010]J\f\u0010^\u001a\b\u0012\u0004\u0012\u00020J0IJ!\u0010_\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010`J$\u0010a\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0cJ\u0014\u0010d\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0cJ\f\u0010e\u001a\b\u0012\u0004\u0012\u00020f0\bJ\u001c\u0010g\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0cJ$\u0010h\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020X2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0cJ\u0011\u0010j\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010kJ\u0011\u0010l\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010kJ\u001a\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0I0\b2\u0006\u0010E\u001a\u00020\u000bJ\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020o0\b2\u0006\u0010p\u001a\u00020\u000bJ,\u0010q\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002020I\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0I0r0\u001d2\u0006\u0010s\u001a\u00020\u001bJ\u001a\u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0I0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010v\u001a\b\u0012\u0004\u0012\u00020w0\b2\u0006\u0010\n\u001a\u00020\u000bJ(\u0010x\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010y\u001a\u00020\r2\u0012\u0010z\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000108J\u001c\u0010{\u001a\b\u0012\u0004\u0012\u00020|0\b2\u0006\u0010}\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u000bJ7\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010p\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u007f\u001a\u00020X2\u000b\b\u0002\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u000b¢\u0006\u0003\u0010\u0081\u0001J\u001e\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rJP\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\r2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\r2\u0007\u0010\u0088\u0001\u001a\u00020X2\u0007\u0010\u0089\u0001\u001a\u00020X¢\u0006\u0003\u0010\u008a\u0001J\u000e\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010\bJ)\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\b2\u0006\u0010p\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\t\b\u0002\u0010\u008f\u0001\u001a\u00020\u001bJ0\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u00012\u0010\u0010\u0092\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0093\u00012\u0006\u0010}\u001a\u00020\u001bH\u0086@ø\u0001\u0000¢\u0006\u0003\u0010\u0094\u0001JP\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0091\u00012\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010X2\u0010\u0010\u0092\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0093\u00012\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010IH\u0086@ø\u0001\u0000¢\u0006\u0003\u0010\u009a\u0001J\u0012\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009c\u00012\u0006\u0010E\u001a\u00020\u000bJ(\u0010\u009d\u0001\u001a\t\u0012\u0005\u0012\u00030\u009e\u00010\b2\u0006\u0010p\u001a\u00020\u000b2\u0007\u0010\u009f\u0001\u001a\u00020\r2\u0007\u0010 \u0001\u001a\u00020\rJ/\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\n\u001a\u00020\u000b2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010¢\u0001\u001a\u00020X¢\u0006\u0003\u0010£\u0001J%\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0015\u0010¥\u0001\u001a\u0005\u0018\u00010\u0091\u00012\u0007\u0010¦\u0001\u001a\u00020\tH\u0002J\u001b\u0010§\u0001\u001a\u00020\u00122\u0012\u0010z\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b08J\u001a\u0010¨\u0001\u001a\u00020\u001b2\u0006\u0010M\u001a\u0002022\t\b\u0002\u0010©\u0001\u001a\u00020\u001bJ\u0007\u0010ª\u0001\u001a\u00020\u0012J\u000f\u0010«\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u001dJ%\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010p\u001a\u00020\u000b2\u0006\u0010\u007f\u001a\u00020\u001bJ\u0012\u0010\u00ad\u0001\u001a\u00020\u00122\t\u0010®\u0001\u001a\u0004\u0018\u00010,J'\u0010¯\u0001\u001a\u00020\u00122\u0006\u0010P\u001a\u00020Q2\b\u0010°\u0001\u001a\u00030±\u00012\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0cJ-\u0010²\u0001\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u000b2\u0007\u0010³\u0001\u001a\u00020\r2\u0007\u0010´\u0001\u001a\u00020\u001eH\u0082@ø\u0001\u0000¢\u0006\u0003\u0010µ\u0001J>\u0010¶\u0001\u001a\u00020\u00122\u0007\u0010·\u0001\u001a\u00020X2\u0006\u0010E\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0007\u0010³\u0001\u001a\u00020\r2\u0007\u0010´\u0001\u001a\u00020\u001eH\u0082@ø\u0001\u0000¢\u0006\u0003\u0010¸\u0001J\u0007\u0010¹\u0001\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006»\u0001"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlRepository;", "", "()V", "localDataSource", "Lcom/xuehai/launcher/control/data/ControlLocalDataSource;", "remoteDataSource", "Lcom/xuehai/launcher/control/data/ControlDataSource$Remote;", "addAppPeriods", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "classId", "", "className", "", "packageName", "beginTime", "endTime", "addFixedEyeShieldWhite", "", "set", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "changeAppControlStatusByPageName", "Lcom/xuehai/launcher/common/data/entity/ControlSwitchResponse;", "request", "Lcom/xuehai/launcher/data/entity/ControlSwitchRequest;", "checkInControl", "", "controlModeDetail", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;", "deleteAllStudentControlModes", "deleteAppPeriods", "id", "version", "evaluateTipsControlMode", "getAppDetailsControlInfo", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean;", "(Ljava/lang/Long;Ljava/lang/String;)Lio/reactivex/Observable;", "getAppListControlInfo", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity;", "(Ljava/lang/Long;)Lio/reactivex/Observable;", "getControlAuth", "Landroidx/lifecycle/LiveData;", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$AuthBean;", "getControlDialog", "Lcom/xuehai/service/control/ControlDialog;", "context", "Landroid/content/Context;", "getControlModeById", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "modeId", "getControlWhiteList", "", "getDeletedControlMode", "getExamMode", "", "getEyeShieldFirstTime", "getEyeShieldKeepTime", "getEyeShieldSecondTime", "getEyeShieldWhite", "getLocalSceneControlDetail", "Lcom/xuehai/service/control/SceneInfo;", "getLongTime", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$LongTime;", "curTimeMillis", "getLongTimeAndNightForbid", "ignoreCache", "getLongTimeAndNightForbidV2", "userId", "getNightForbid", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$NightForbid;", "getStudentAllModelApps", "", "Lcom/xuehai/launcher/db/room/entities/ControlModeApp;", "getStudentControlModes", "getStudentModelApps", "mode", "getStudentSelectedControlMode", "modifyCurfewTime", "classEntity", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "curfewBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$CurfewBean;", "modifyPeriodsStatus", "periodsBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$PeriodsBean;", "needCheck", "", "modifyTeaControlMode", "planId", "parseSysShieldData", "jsonObject", "Lorg/json/JSONObject;", "queryAllModelApps", "refreshControlModeDetail", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reqAppPeriods", "callback", "Lcom/zaze/utils/ZCallback;", "reqControlApps", "reqControlPolicy", "Lcom/xuehai/launcher/common/data/entity/ControlPolicy;", "reqCurfews", "reqForbidSwitches", "switchType", "reqForbiddenDetail", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reqForbiddenDetailV2", "reqSceneControlDetail", "reqStuControlDetail", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity;", "studentId", "reqStudentControlModes", "Lkotlin/Pair;", "ignoreError", "reqTeaControlModeList", "Lcom/xuehai/launcher/common/data/entity/ControlModeEntity;", "reqTeaForbiddenDetail", "Lcom/xuehai/launcher/common/data/entity/ControlEntity;", "requestAppControlRule", "method", "map", "requestChangeHolidayState", "Lcom/xuehai/launcher/common/data/entity/HolidaySwitchState;", "autoCancel", "requestChangePersonControlState", "forceAll", "disableDuration", "(JLjava/lang/String;ILjava/lang/Long;)Lio/reactivex/Observable;", "requestCollapseUsageAppUsers", "Lcom/xuehai/launcher/common/data/entity/StudentControlListEntity;", "requestControlRecordData", "Lcom/xuehai/launcher/common/data/entity/ControlRecordListResp;", "strStudentId", "studentName", "page", "size", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lio/reactivex/Observable;", "requestControlRecordFilterData", "Lcom/xuehai/launcher/common/data/entity/ControlRecordFilterResp;", "requestPersonAppControlDetail", "Lcom/xuehai/launcher/common/data/entity/PersonAppDetailBean;", "useCache", "requestSchoolControlHolidayState", "Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "classIds", "", "([Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSchoolControlState", "switchMode", "disableUntil", "periods", "Lcom/xuehai/launcher/common/data/entity/PeriodConfig;", "(Ljava/lang/Integer;[Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestStudentCurfewDetail", "Lcom/xuehai/launcher/common/data/entity/CurfewTime;", "requestStudentUseTimeDetail", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "startDate", "endDate", "requestUpdateCurfewsStateByClassId", "status", "(JLjava/lang/Long;I)Lio/reactivex/Observable;", "requestUpdateCurfewsTimeByClassId", "responseSchoolControl", "response", "saveExamMode", "selectedStudentControlMode", "ignoreBeforeToLocalIfNone", "startControlMode", "studentControlModeFlow", "toggleStudentForceControlStatus", "updateControlAuth", "auth", "updateForbidSwitches", "switch", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$ForbiddenSwitch;", "updateToBControlData", "result", "forbid", "(JLjava/lang/String;Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateToCControlData", "preControlType", "(IJJLjava/lang/String;Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUserEyeShieldInfo", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlRepository {
    private static volatile ControlMode deleteControlMode;
    private static String forbidHistoryData;
    private static long latelyUpdate;
    private static PersonAppDetailBean personControlEntity;

    public static final Companion INSTANCE = new Companion(null);
    private static final Object LOCK = new Object();
    private static final MutableLiveData<ControlEntity.AuthBean> controlAuthData = new MutableLiveData<>();
    private static final HashSet<String> eyeShieldWhiteSet = new HashSet<>();
    private static final Lazy<MutableSharedFlow<LongTimeAndNightForbid>> controlModeDetail$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<LongTimeAndNightForbid>>() {
        @Override
        public final MutableSharedFlow<LongTimeAndNightForbid> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final MutableSharedFlow<ControlMode> selectedControlMode = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    private static final Lazy<MutableSharedFlow<Long>> evaluateTipsUntil$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<Long>>() {
        @Override
        public final MutableSharedFlow<Long> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private static final List<CPVDControlApp> controlAppList = new ArrayList();
    private final ControlDataSource.Remote remoteDataSource = new ControlRemoteDataSource();
    private final ControlLocalDataSource localDataSource = new ControlLocalDataSource();

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR*\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0019\u0010\u000eR\u001e\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/xuehai/launcher/control/data/ControlRepository$Companion;", "", "()V", "LOCK", "controlAppList", "", "Lcom/xuehai/provider/core/dto/CPVDControlApp;", "controlAuthData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$AuthBean;", "controlModeDetail", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;", "getControlModeDetail", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "controlModeDetail$delegate", "Lkotlin/Lazy;", "<set-?>", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "deleteControlMode", "getDeleteControlMode$annotations", "getDeleteControlMode", "()Lcom/xuehai/launcher/db/room/entities/ControlMode;", "evaluateTipsUntil", "", "getEvaluateTipsUntil", "evaluateTipsUntil$delegate", "eyeShieldWhiteSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "forbidHistoryData", "latelyUpdate", "personControlEntity", "Lcom/xuehai/launcher/common/data/entity/PersonAppDetailBean;", "getPersonControlEntity", "()Lcom/xuehai/launcher/common/data/entity/PersonAppDetailBean;", "setPersonControlEntity", "(Lcom/xuehai/launcher/common/data/entity/PersonAppDetailBean;)V", "selectedControlMode", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MutableSharedFlow<LongTimeAndNightForbid> getControlModeDetail() {
            return (MutableSharedFlow) ControlRepository.controlModeDetail$delegate.getValue();
        }

        @JvmStatic
        public static void getDeleteControlMode$annotations() {
        }

        private final MutableSharedFlow<Long> getEvaluateTipsUntil() {
            return (MutableSharedFlow) ControlRepository.evaluateTipsUntil$delegate.getValue();
        }

        public final ControlMode getDeleteControlMode() {
            return ControlRepository.deleteControlMode;
        }

        public final PersonAppDetailBean getPersonControlEntity() {
            return ControlRepository.personControlEntity;
        }

        public final void setPersonControlEntity(PersonAppDetailBean personAppDetailBean) {
            ControlRepository.personControlEntity = personAppDetailBean;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository", f = "ControlRepository.kt", i = {}, l = {1212, 1220, 1223, 1231}, m = "refreshControlModeDetail", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ControlRepository.this.refreshControlModeDetail(0L, 0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$refreshControlModeDetail$3", f = "ControlRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final long $modeId;
        final long $userId;
        int label;

        AnonymousClass3(long j, long j2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$userId = j;
            this.$modeId = j2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ControlRepository.this.new AnonymousClass3(this.$userId, this.$modeId, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ControlRepository.this.localDataSource.saveForbiddenDetailV2(this.$userId, this.$modeId, "");
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository", f = "ControlRepository.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3}, l = {133, 138, 155, 160, 173}, m = "reqForbiddenDetail", n = {"this", "this", "schoolId", "userId", "this", "result", "forbid", "schoolId", "userId", "day", "this", "day"}, s = {"L$0", "L$0", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "L$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ControlRepository.this.reqForbiddenDetail(this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository", f = "ControlRepository.kt", i = {0, 1, 1, 1}, l = {178, 186, 210, 214, 222}, m = "reqForbiddenDetailV2", n = {"this", "this", "modeId", "userId"}, s = {"L$0", "L$0", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ControlRepository.this.reqForbiddenDetailV2(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqStudentControlModes$1", f = "ControlRepository.kt", i = {}, l = {917}, m = "invokeSuspend", n = {}, s = {})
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

    @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0004j\b\u0012\u0004\u0012\u00020\u0007`\u00060\u00030\u00022\u0006\u0010\b\u001a\u00020\tH\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Pair;", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "Lkotlin/collections/ArrayList;", "Lcom/xuehai/launcher/db/room/entities/ControlModeApp;", "e", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqStudentControlModes$5", f = "ControlRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function3<FlowCollector<? super Pair<? extends ArrayList<ControlMode>, ? extends ArrayList<ControlModeApp>>>, Throwable, Continuation<? super Unit>, Object> {
        final boolean $ignoreError;
        Object L$0;
        int label;

        AnonymousClass5(boolean z, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$ignoreError = z;
        }

        @Override
        public final Object invoke(FlowCollector<? super Pair<? extends ArrayList<ControlMode>, ? extends ArrayList<ControlModeApp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$ignoreError, continuation);
            anonymousClass5.L$0 = th;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            MyLog.w("[Lc]::Control", "同步学生管控模式数据，失败: " + th.getLocalizedMessage());
            if (this.$ignoreError) {
                return Unit.INSTANCE;
            }
            throw th;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository", f = "ControlRepository.kt", i = {}, l = {1307}, m = "requestSchoolControlHolidayState", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ControlRepository.this.requestSchoolControlHolidayState(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository", f = "ControlRepository.kt", i = {}, l = {1328}, m = "requestSchoolControlState", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ControlRepository.this.requestSchoolControlState(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$selectedStudentControlMode$1", f = "ControlRepository.kt", i = {}, l = {1121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final ControlMode $mode;
        int label;

        AnonymousClass1(ControlMode controlMode, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mode = controlMode;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$mode, continuation);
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
                if (ControlRepository.selectedControlMode.emit(this.$mode, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$selectedStudentControlMode$3", f = "ControlRepository.kt", i = {}, l = {1161, 1163}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final ControlMode $mode;
        int label;
        final ControlRepository this$0;

        AnonymousClass3(ControlMode controlMode, ControlRepository controlRepository, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$mode = controlMode;
            this.this$0 = controlRepository;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$mode, this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$mode.isValidMode()) {
                    this.label = 1;
                    if (this.this$0.refreshControlModeDetail(SessionData.getUserId(), this.$mode.getModeId(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
            this.label = 2;
            if (ControlRepository.selectedControlMode.emit(this.$mode, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$startControlMode$1", f = "ControlRepository.kt", i = {}, l = {124, 127}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ControlRepository.this.new AnonymousClass1(continuation);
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
                if (ClientConfig.is2C()) {
                    this.label = 1;
                    if (ControlRepository.this.reqForbiddenDetailV2(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    MyLog.w("[Lc]::Control", "reqForbiddenDetail");
                    this.label = 2;
                    if (ControlRepository.this.reqForbiddenDetail(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository", f = "ControlRepository.kt", i = {0, 0, 0, 0, 0, 1}, l = {268, 275}, m = "updateToBControlData", n = {"this", "result", "forbid", "userId", "schoolId", "day"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ControlRepository.this.updateToBControlData(0L, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository", f = "ControlRepository.kt", i = {0, 0, 0, 0, 0, 0, 1, 1}, l = {238, 245}, m = "updateToCControlData", n = {"this", "result", "forbid", "preControlType", "userId", "modeId", "preControlType", "day"}, s = {"L$0", "L$1", "L$2", "I$0", "J$0", "J$1", "I$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ControlRepository.this.updateToCControlData(0, 0L, 0L, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$updateUserEyeShieldInfo$1", f = "ControlRepository.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ControlRepository.this.new AnonymousClass1(continuation);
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
                obj = ControlRepository.this.remoteDataSource.reqUserEyeShieldInfo(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LResponse lResponse = (LResponse) obj;
            if (lResponse.isSuccessful()) {
                ControlRepository.this.parseSysShieldData(new JSONObject(lResponse.getResponseBody()));
            } else {
                MyLog.e("[Lc]::Control", "获取学生护眼模式信息错误：" + lResponse.printError());
            }
            return Unit.INSTANCE;
        }
    }

    private final void addFixedEyeShieldWhite(HashSet<String> set) {
        set.add("com.zhitongyun.ztktteacher");
        set.add("com.zhitongyun.ztktstudent");
        set.add("com.xh.akletch");
        set.add("com.xh.aklestu");
        set.add("com.xh.smartclasstch");
        set.add("com.xh.smartclassstu");
        set.add("com.xh.smartclasstea");
        set.add("com.xh.aoscstu");
        set.add("com.xh.aosctch");
    }

    private static final ControlSwitchResponse m680changeAppControlStatusByPageName$lambda25(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (ControlSwitchResponse) JsonUtil.parseJson(lResponse.getResponseBody(), ControlSwitchResponse.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final AppDetailBean m681getAppDetailsControlInfo$lambda24(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (AppDetailBean) JsonUtil.parseJson(lResponse.getResponseBody(), AppDetailBean.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final PackageListInfoEntity m682getAppListControlInfo$lambda23(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (PackageListInfoEntity) JsonUtil.parseJson(lResponse.getResponseBody(), PackageListInfoEntity.class);
        }
        throw new ResponseException(lResponse);
    }

    private final Set<String> getControlWhiteList() throws Resources.NotFoundException {
        String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.app_control_white_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta…y.app_control_white_list)");
        return ArraysKt.toSet(stringArray);
    }

    public static final ControlMode getDeleteControlMode() {
        return INSTANCE.getDeleteControlMode();
    }

    private final LongTimeAndNightForbid getLongTimeAndNightForbidV2(long userId, long modeId, boolean ignoreCache) {
        LongTimeAndNightForbid longTimeAndNightForbid;
        if (!ignoreCache && (longTimeAndNightForbid = (LongTimeAndNightForbid) JsonUtil.parseJson(forbidHistoryData, LongTimeAndNightForbid.class)) != null) {
            return longTimeAndNightForbid;
        }
        return (LongTimeAndNightForbid) JsonUtil.parseJson(this.localDataSource.getForbiddenDetailV2(userId, modeId), LongTimeAndNightForbid.class);
    }

    public static ControlMode getStudentSelectedControlMode$default(ControlRepository controlRepository, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return controlRepository.getStudentSelectedControlMode(z);
    }

    private static final LResponse m692modifyTeaControlMode$lambda16(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return lResponse;
        }
        throw new ResponseException(lResponse);
    }

    private final Object refreshControlModeDetail(long j, long j2, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        MutableSharedFlow controlModeDetail;
        LongTimeAndNightForbid longTimeAndNightForbid;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LongTimeAndNightForbid longTimeAndNightForbidV2 = CommonControlsManager.isToCControlType() ? getLongTimeAndNightForbidV2(j, j2, false) : CommonControlsManager.isToBControlType() ? getLongTimeAndNightForbid(false) : CommonControlsManager.INSTANCE.updateControlType(SessionData.INSTANCE.getControlType()) ? CommonControlsManager.isToCControlType() ? getLongTimeAndNightForbidV2(j, j2, false) : CommonControlsManager.isToBControlType() ? getLongTimeAndNightForbid(false) : (LongTimeAndNightForbid) null : (LongTimeAndNightForbid) null;
            if (longTimeAndNightForbidV2 == null) {
                MyLog.i("[Lc]::Control", "本地的管控数据不存在，使用伪数据 modeId: " + j2);
                MutableSharedFlow controlModeDetail2 = INSTANCE.getControlModeDetail();
                LongTimeAndNightForbid longTimeAndNightForbid2 = new LongTimeAndNightForbid();
                longTimeAndNightForbid2.setModeDuration(new LongTimeAndNightForbid.ModeDuration());
                longTimeAndNightForbid2.setUserDuration(new LongTimeAndNightForbid.UserDuration());
                anonymousClass12.label = 1;
                if (controlModeDetail2.emit(longTimeAndNightForbid2, anonymousClass12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (!CommonControlsManager.isToCControlType() || DayUtils.floorToDayStart(System.currentTimeMillis()) <= longTimeAndNightForbidV2.getLocalNow()) {
                MyLog.i("[Lc]::Control", "本地的管控数据有效，直接使用 modeId: " + j2);
                MutableSharedFlow controlModeDetail3 = INSTANCE.getControlModeDetail();
                anonymousClass12.label = 4;
                if (controlModeDetail3.emit(longTimeAndNightForbidV2, anonymousClass12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            MyLog.i("[Lc]::Control", "本地的管控数据已过期，直接删除");
            ExecutorCoroutineDispatcher ioDispatcher = ThreadPlugins.INSTANCE.getIoDispatcher();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(j, j2, null);
            anonymousClass12.label = 2;
            if (BuildersKt.withContext(ioDispatcher, anonymousClass3, anonymousClass12) == coroutine_suspended) {
                return coroutine_suspended;
            }
            controlModeDetail = INSTANCE.getControlModeDetail();
            longTimeAndNightForbid = new LongTimeAndNightForbid();
            longTimeAndNightForbid.setModeDuration(new LongTimeAndNightForbid.ModeDuration());
            longTimeAndNightForbid.setUserDuration(new LongTimeAndNightForbid.UserDuration());
            anonymousClass12.label = 3;
            if (controlModeDetail.emit(longTimeAndNightForbid, anonymousClass12) == coroutine_suspended) {
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                controlModeDetail = INSTANCE.getControlModeDetail();
                longTimeAndNightForbid = new LongTimeAndNightForbid();
                longTimeAndNightForbid.setModeDuration(new LongTimeAndNightForbid.ModeDuration());
                longTimeAndNightForbid.setUserDuration(new LongTimeAndNightForbid.UserDuration());
                anonymousClass12.label = 3;
                if (controlModeDetail.emit(longTimeAndNightForbid, anonymousClass12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        return Unit.INSTANCE;
    }

    private static final ControlPolicy m693reqControlPolicy$lambda0(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        ControlPolicy controlPolicy = (ControlPolicy) JsonUtil.parseJson(lResponse.getResponseBody(), ControlPolicy.class);
        if (controlPolicy != null) {
            return controlPolicy;
        }
        throw new ResponseException(lResponse);
    }

    private final Object reqForbiddenDetail(Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ControlRepository controlRepository;
        long userId;
        long j;
        ControlRepository controlRepository2;
        LResponse lResponse;
        boolean z;
        String responseBody;
        LongTimeAndNightForbid longTimeAndNightForbid;
        long jFloorToDayStart;
        LongTimeAndNightForbid longTimeAndNightForbid2;
        ControlRepository controlRepository3;
        long j2;
        long j3;
        long j4;
        MutableSharedFlow controlModeDetail;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            ExecutorCoroutineDispatcher ioDispatcher = ThreadPlugins.INSTANCE.getIoDispatcher();
            ControlRepository$reqForbiddenDetail$account$1 controlRepository$reqForbiddenDetail$account$1 = new ControlRepository$reqForbiddenDetail$account$1(null);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(ioDispatcher, controlRepository$reqForbiddenDetail$account$1, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            controlRepository = this;
        } else if (i == 1) {
            controlRepository = (ControlRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        } else if (i == 2) {
            long j5 = anonymousClass1.J$1;
            long j6 = anonymousClass1.J$0;
            controlRepository2 = (ControlRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            j = j6;
            userId = j5;
            lResponse = (LResponse) objWithContext;
            CommonControlsManager.INSTANCE.updateControlType(0);
            if (lResponse.isSuccessful()) {
                responseBody = lResponse.getResponseBody();
                MyLog.i("[Lc]::Control", "接口返回长期管控和夜禁数据 : " + responseBody);
                longTimeAndNightForbid = (LongTimeAndNightForbid) XmJsonUtil.parseJson(responseBody, LongTimeAndNightForbid.class);
                if (longTimeAndNightForbid != null) {
                    jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis());
                    if (forbidHistoryData == null) {
                        forbidHistoryData = controlRepository2.localDataSource.loadControlData(j, userId);
                        MutableSharedFlow controlModeDetail2 = INSTANCE.getControlModeDetail();
                        anonymousClass1.L$0 = controlRepository2;
                        anonymousClass1.L$1 = responseBody;
                        anonymousClass1.L$2 = longTimeAndNightForbid;
                        anonymousClass1.J$0 = j;
                        anonymousClass1.J$1 = userId;
                        anonymousClass1.J$2 = jFloorToDayStart;
                        anonymousClass1.label = 3;
                        if (controlModeDetail2.emit(longTimeAndNightForbid, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        longTimeAndNightForbid2 = longTimeAndNightForbid;
                        longTimeAndNightForbid = longTimeAndNightForbid2;
                    }
                    controlRepository3 = controlRepository2;
                    j2 = jFloorToDayStart;
                    j3 = userId;
                    j4 = j;
                    if (Intrinsics.areEqual(forbidHistoryData, responseBody)) {
                        controlRepository3.localDataSource.saveControlData(j4, j3, responseBody);
                        Companion companion = INSTANCE;
                        forbidHistoryData = responseBody;
                        controlModeDetail = companion.getControlModeDetail();
                        Intrinsics.checkNotNullExpressionValue(longTimeAndNightForbid, "forbid");
                        anonymousClass1.L$0 = controlRepository3;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.J$0 = j2;
                        anonymousClass1.label = 4;
                        if (controlModeDetail.emit(longTimeAndNightForbid, anonymousClass1) == coroutine_suspended) {
                        }
                        latelyUpdate = j2;
                        controlRepository2 = controlRepository3;
                        z = true;
                        ForbiddenLoadStatusManager.INSTANCE.getInstance().notifyLoadComplete();
                        NightForbidManager.notifyControlChanged();
                        LongTimeManager.INSTANCE.notifyControlChanged();
                        if (z) {
                        }
                    }
                    return Unit.INSTANCE;
                }
                MyLog.e("[Lc]::Control", "长期管控和夜禁数据解析失败!");
            }
            z = false;
            ForbiddenLoadStatusManager.INSTANCE.getInstance().notifyLoadComplete();
            NightForbidManager.notifyControlChanged();
            LongTimeManager.INSTANCE.notifyControlChanged();
            if (z) {
            }
        } else {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWithContext);
                    return Unit.INSTANCE;
                }
                j2 = anonymousClass1.J$0;
                controlRepository3 = (ControlRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
                latelyUpdate = j2;
                controlRepository2 = controlRepository3;
                z = true;
                ForbiddenLoadStatusManager.INSTANCE.getInstance().notifyLoadComplete();
                NightForbidManager.notifyControlChanged();
                LongTimeManager.INSTANCE.notifyControlChanged();
                if (z) {
                    return Unit.INSTANCE;
                }
                MutableSharedFlow controlModeDetail3 = INSTANCE.getControlModeDetail();
                LongTimeAndNightForbid longTimeAndNightForbid3 = controlRepository2.getLongTimeAndNightForbid(false);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 5;
                if (controlModeDetail3.emit(longTimeAndNightForbid3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            long j7 = anonymousClass1.J$2;
            userId = anonymousClass1.J$1;
            j = anonymousClass1.J$0;
            longTimeAndNightForbid2 = (LongTimeAndNightForbid) anonymousClass1.L$2;
            responseBody = (String) anonymousClass1.L$1;
            controlRepository2 = (ControlRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            jFloorToDayStart = j7;
            longTimeAndNightForbid = longTimeAndNightForbid2;
            controlRepository3 = controlRepository2;
            j2 = jFloorToDayStart;
            j3 = userId;
            j4 = j;
            if (Intrinsics.areEqual(forbidHistoryData, responseBody) || latelyUpdate != j2) {
                controlRepository3.localDataSource.saveControlData(j4, j3, responseBody);
                Companion companion2 = INSTANCE;
                forbidHistoryData = responseBody;
                controlModeDetail = companion2.getControlModeDetail();
                Intrinsics.checkNotNullExpressionValue(longTimeAndNightForbid, "forbid");
                anonymousClass1.L$0 = controlRepository3;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.J$0 = j2;
                anonymousClass1.label = 4;
                if (controlModeDetail.emit(longTimeAndNightForbid, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            latelyUpdate = j2;
            controlRepository2 = controlRepository3;
            z = true;
            ForbiddenLoadStatusManager.INSTANCE.getInstance().notifyLoadComplete();
            NightForbidManager.notifyControlChanged();
            LongTimeManager.INSTANCE.notifyControlChanged();
            if (z) {
            }
        }
        Account account = (Account) objWithContext;
        long schoolId = account.getSchoolId();
        userId = account.getUserId();
        ExecutorCoroutineDispatcher requestDispatcher = ThreadPlugins.INSTANCE.getRequestDispatcher();
        ControlRepository$reqForbiddenDetail$response$1 controlRepository$reqForbiddenDetail$response$1 = new ControlRepository$reqForbiddenDetail$response$1(controlRepository, userId, null);
        anonymousClass1.L$0 = controlRepository;
        anonymousClass1.J$0 = schoolId;
        anonymousClass1.J$1 = userId;
        anonymousClass1.label = 2;
        objWithContext = BuildersKt.withContext(requestDispatcher, controlRepository$reqForbiddenDetail$response$1, anonymousClass1);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        j = schoolId;
        controlRepository2 = controlRepository;
        lResponse = (LResponse) objWithContext;
        CommonControlsManager.INSTANCE.updateControlType(0);
        if (lResponse.isSuccessful()) {
        }
        z = false;
        ForbiddenLoadStatusManager.INSTANCE.getInstance().notifyLoadComplete();
        NightForbidManager.notifyControlChanged();
        LongTimeManager.INSTANCE.notifyControlChanged();
        if (z) {
        }
    }

    private final Object reqForbiddenDetailV2(Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ControlRepository controlRepository;
        long jLongValue;
        long j;
        LResponse lResponse;
        String responseBody;
        LongTimeAndNightForbid longTimeAndNightForbid;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            ExecutorCoroutineDispatcher ioDispatcher = ThreadPlugins.INSTANCE.getIoDispatcher();
            ControlRepository$reqForbiddenDetailV2$modeId$1 controlRepository$reqForbiddenDetailV2$modeId$1 = new ControlRepository$reqForbiddenDetailV2$modeId$1(this, null);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(ioDispatcher, controlRepository$reqForbiddenDetailV2$modeId$1, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            controlRepository = this;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(objWithContext);
                        return Unit.INSTANCE;
                    }
                    if (i == 4) {
                        ResultKt.throwOnFailure(objWithContext);
                        return Unit.INSTANCE;
                    }
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWithContext);
                    return Unit.INSTANCE;
                }
                j = anonymousClass1.J$1;
                jLongValue = anonymousClass1.J$0;
                controlRepository = (ControlRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
                lResponse = (LResponse) objWithContext;
                if (lResponse.isSuccessful()) {
                    responseBody = "";
                    longTimeAndNightForbid = null;
                } else {
                    responseBody = lResponse.getResponseBody();
                    MyLog.d("[Lc]::Control", "接口返回模式管控数据 modeId: " + jLongValue + " result: " + responseBody);
                    longTimeAndNightForbid = (LongTimeAndNightForbid) XmJsonUtil.parseJson(responseBody, LongTimeAndNightForbid.class);
                }
                if (longTimeAndNightForbid != null) {
                    MyLog.e("[Lc]::Control", "接口返回的模式管控数据解析失败；刷新本地管控数据！");
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 5;
                    if (controlRepository.refreshControlModeDetail(j, jLongValue, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                int iControlType = CommonControlsManager.INSTANCE.controlType();
                if (CommonControlsManager.INSTANCE.updateControlType(longTimeAndNightForbid.getControlType())) {
                    CPVDControlData.update(BaseApplication.INSTANCE.getInstance(), new CPVDControl(longTimeAndNightForbid.getControlType()));
                    ControlsRefreshManager.INSTANCE.refreshControls(longTimeAndNightForbid.getStatusRefreshTime());
                    if (CommonControlsManager.INSTANCE.isToCControlType(longTimeAndNightForbid.getControlType())) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 3;
                        if (controlRepository.updateToCControlData(iControlType, j, jLongValue, responseBody, longTimeAndNightForbid, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    if (CommonControlsManager.INSTANCE.isToBControlType(longTimeAndNightForbid.getControlType())) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 4;
                        if (controlRepository.updateToBControlData(j, responseBody, longTimeAndNightForbid, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                } else {
                    MyLog.e("[Lc]::Control", "服务端返回了未知的管控类型！>>> " + longTimeAndNightForbid.getControlType());
                }
                return Unit.INSTANCE;
            }
            controlRepository = (ControlRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        jLongValue = ((Number) objWithContext).longValue();
        long userId = SessionData.getUserId();
        ExecutorCoroutineDispatcher requestDispatcher = ThreadPlugins.INSTANCE.getRequestDispatcher();
        ControlRepository$reqForbiddenDetailV2$response$1 controlRepository$reqForbiddenDetailV2$response$1 = new ControlRepository$reqForbiddenDetailV2$response$1(controlRepository, jLongValue, userId, null);
        anonymousClass1.L$0 = controlRepository;
        anonymousClass1.J$0 = jLongValue;
        anonymousClass1.J$1 = userId;
        anonymousClass1.label = 2;
        objWithContext = BuildersKt.withContext(requestDispatcher, controlRepository$reqForbiddenDetailV2$response$1, anonymousClass1);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        j = userId;
        lResponse = (LResponse) objWithContext;
        if (lResponse.isSuccessful()) {
        }
        if (longTimeAndNightForbid != null) {
        }
    }

    private static final List m694reqSceneControlDetail$lambda19(LResponse lResponse) {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            return CollectionsKt.emptyList();
        }
        List jsonToList = XmJsonUtil.parseJsonToList(lResponse.getResponseBody(), new TypeToken<List<? extends SceneInfo>>() {
        }.getType());
        if (jsonToList != null) {
            synchronized (LOCK) {
                SceneControlManager.updateSceneControlData(jsonToList);
                Unit unit = Unit.INSTANCE;
            }
        }
        return jsonToList;
    }

    private static final void m695reqSceneControlDetail$lambda20() {
        SceneControlStatus.INSTANCE.checkSceneControlStatus();
    }

    private static final ControlDetailEntity m696reqStuControlDetail$lambda14(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        ControlDetailEntity controlDetailEntity = (ControlDetailEntity) JsonUtil.parseJson(lResponse.getResponseBody(), ControlDetailEntity.class);
        if (controlDetailEntity != null) {
            return controlDetailEntity;
        }
        throw new ResponseException(lResponse);
    }

    private static final List m697reqTeaControlModeList$lambda15(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        List jsonToList = UtilExtKt.parseJsonToList(lResponse.getResponseBody(), ControlModeEntity.class);
        if (jsonToList != null) {
            return jsonToList;
        }
        throw new ResponseException(lResponse);
    }

    private static final ControlEntity m698reqTeaForbiddenDetail$lambda7(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        ControlEntity controlEntity = (ControlEntity) JsonUtil.parseJson(lResponse.getResponseBody(), ControlEntity.class);
        if (controlEntity != null) {
            return controlEntity;
        }
        throw new ResponseException(lResponse);
    }

    private static final Boolean m699requestAppControlRule$lambda26(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return true;
        }
        throw new ResponseException(lResponse);
    }

    private static final HolidaySwitchState m700requestChangeHolidayState$lambda29(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (HolidaySwitchState) JsonUtil.parseJson(lResponse.getResponseBody(), HolidaySwitchState.class);
        }
        throw new ResponseException(lResponse);
    }

    public static Observable requestChangePersonControlState$default(ControlRepository controlRepository, long j, String str, int i, Long l, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            l = 0L;
        }
        return controlRepository.requestChangePersonControlState(j, str, i, l);
    }

    private static final Boolean m701requestChangePersonControlState$lambda33(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return true;
        }
        throw new ResponseException(lResponse);
    }

    private static final StudentControlListEntity m702requestCollapseUsageAppUsers$lambda30(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (StudentControlListEntity) JsonUtil.parseJson(lResponse.getResponseBody(), StudentControlListEntity.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final ControlRecordListResp m703requestControlRecordData$lambda65(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (ControlRecordListResp) JsonUtil.parseJson(lResponse.getResponseBody(), ControlRecordListResp.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final ControlRecordFilterResp m704requestControlRecordFilterData$lambda64(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (ControlRecordFilterResp) JsonUtil.parseJson(lResponse.getResponseBody(), ControlRecordFilterResp.class);
        }
        throw new ResponseException(lResponse);
    }

    public static Observable requestPersonAppControlDetail$default(ControlRepository controlRepository, long j, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return controlRepository.requestPersonAppControlDetail(j, str, z);
    }

    private static final PersonAppDetailBean m705requestPersonAppControlDetail$lambda31(PersonAppDetailBean personAppDetailBean) {
        return personAppDetailBean;
    }

    private static final PersonAppDetailBean m706requestPersonAppControlDetail$lambda32(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        PersonAppDetailBean personAppDetailBean = (PersonAppDetailBean) JsonUtil.parseJson(lResponse.getResponseBody(), PersonAppDetailBean.class);
        personControlEntity = personAppDetailBean;
        return personAppDetailBean;
    }

    public static Object requestSchoolControlState$default(ControlRepository controlRepository, Integer num, Long[] lArr, Long l, List list, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return controlRepository.requestSchoolControlState(num, lArr, l, list, continuation);
    }

    private static final StudentControlInfoEntity m707requestStudentUseTimeDetail$lambda36(LResponse lResponse) throws ResponseException {
        Set<String> setNames;
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        StudentControlInfoEntity studentControlInfoEntity = (StudentControlInfoEntity) JsonUtil.parseJson(lResponse.getResponseBody(), StudentControlInfoEntity.class);
        Headers header = lResponse.getHeader();
        if (header != null && (setNames = header.names()) != null) {
            for (String str : setNames) {
                if (TextUtils.equals(str, "Online-Date")) {
                    Headers header2 = lResponse.getHeader();
                    String str2 = header2 != null ? header2.get(str) : null;
                    if (str2 != null && studentControlInfoEntity != null) {
                        studentControlInfoEntity.setOnLineTime(Long.valueOf(DateTimeUtils.INSTANCE.getTimeFromStr(str2)));
                    }
                }
            }
        }
        return studentControlInfoEntity == null ? new StudentControlInfoEntity() : studentControlInfoEntity;
    }

    private static final ControlSwitchResponse m708requestUpdateCurfewsStateByClassId$lambda28(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (ControlSwitchResponse) JsonUtil.parseJson(lResponse.getResponseBody(), ControlSwitchResponse.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final Boolean m709requestUpdateCurfewsTimeByClassId$lambda27(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return true;
        }
        throw new ResponseException(lResponse);
    }

    private final ClassModeConfigResponse responseSchoolControl(LResponse response) {
        boolean z = true;
        if (response.isSuccessful()) {
            List jsonToList = JsonUtil.parseJsonToList(response.getResponseBody(), ClassModeConfigResponse.class);
            List list = jsonToList;
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            if (!z) {
                return (ClassModeConfigResponse) jsonToList.get(0);
            }
            MyLog.w("[Lc]::Control", "校园管控开关数据返回有误！");
        } else {
            ToastUtil.showShort(XhApplication.mContext, (CharSequence) response.printError(), true);
        }
        return null;
    }

    public static boolean selectedStudentControlMode$default(ControlRepository controlRepository, ControlMode controlMode, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return controlRepository.selectedStudentControlMode(controlMode, z);
    }

    private static final Boolean m710toggleStudentForceControlStatus$lambda21(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return true;
        }
        throw new ResponseException(lResponse);
    }

    private final Object updateToBControlData(long j, String str, LongTimeAndNightForbid longTimeAndNightForbid, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        long schoolId;
        String str2;
        ControlRepository controlRepository;
        long jFloorToDayStart;
        long j2 = j;
        LongTimeAndNightForbid longTimeAndNightForbid2 = longTimeAndNightForbid;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            schoolId = SessionData.getAccount().getSchoolId();
            if (forbidHistoryData == null) {
                forbidHistoryData = this.localDataSource.loadControlData(schoolId, j2);
                MutableSharedFlow controlModeDetail = INSTANCE.getControlModeDetail();
                anonymousClass1.L$0 = this;
                str2 = str;
                anonymousClass1.L$1 = str2;
                anonymousClass1.L$2 = longTimeAndNightForbid2;
                anonymousClass1.J$0 = j2;
                anonymousClass1.J$1 = schoolId;
                anonymousClass1.label = 1;
                if (controlModeDetail.emit(longTimeAndNightForbid2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                str2 = str;
            }
            controlRepository = this;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jFloorToDayStart = anonymousClass1.J$0;
                ResultKt.throwOnFailure(obj);
                latelyUpdate = jFloorToDayStart;
                NightForbidManager.notifyControlChanged();
                LongTimeManager.INSTANCE.notifyControlChanged();
                return Unit.INSTANCE;
            }
            long j3 = anonymousClass1.J$1;
            long j4 = anonymousClass1.J$0;
            longTimeAndNightForbid2 = (LongTimeAndNightForbid) anonymousClass1.L$2;
            str2 = (String) anonymousClass1.L$1;
            ControlRepository controlRepository2 = (ControlRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            controlRepository = controlRepository2;
            j2 = j4;
            schoolId = j3;
        }
        long j5 = j2;
        long j6 = schoolId;
        jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis());
        if (!Intrinsics.areEqual(forbidHistoryData, str2) || latelyUpdate != jFloorToDayStart) {
            controlRepository.localDataSource.saveControlData(j6, j5, str2);
            Companion companion = INSTANCE;
            forbidHistoryData = str2;
            MutableSharedFlow controlModeDetail2 = companion.getControlModeDetail();
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.J$0 = jFloorToDayStart;
            anonymousClass1.label = 2;
            if (controlModeDetail2.emit(longTimeAndNightForbid2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        latelyUpdate = jFloorToDayStart;
        NightForbidManager.notifyControlChanged();
        LongTimeManager.INSTANCE.notifyControlChanged();
        return Unit.INSTANCE;
    }

    private final Object updateToCControlData(int i, long j, long j2, String str, LongTimeAndNightForbid longTimeAndNightForbid, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        int i2;
        String str2;
        ControlRepository controlRepository;
        long jFloorToDayStart;
        int i3;
        long j3;
        long j4 = j;
        long j5 = j2;
        LongTimeAndNightForbid longTimeAndNightForbid2 = longTimeAndNightForbid;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (forbidHistoryData == null) {
                forbidHistoryData = this.localDataSource.getForbiddenDetailV2(j4, j5);
                MutableSharedFlow controlModeDetail = INSTANCE.getControlModeDetail();
                anonymousClass1.L$0 = this;
                str2 = str;
                anonymousClass1.L$1 = str2;
                anonymousClass1.L$2 = longTimeAndNightForbid2;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.J$0 = j4;
                anonymousClass1.J$1 = j5;
                anonymousClass1.label = 1;
                if (controlModeDetail.emit(longTimeAndNightForbid2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                i2 = i;
                str2 = str;
            }
            controlRepository = this;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = anonymousClass1.J$0;
                i3 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(obj);
                jFloorToDayStart = j3;
                i2 = i3;
                latelyUpdate = jFloorToDayStart;
                if (CommonControlsManager.INSTANCE.isToBControlType(i2)) {
                    NightForbidManager.notifyControlChanged();
                    LongTimeManager.INSTANCE.notifyControlChanged();
                }
                return Unit.INSTANCE;
            }
            long j6 = anonymousClass1.J$1;
            long j7 = anonymousClass1.J$0;
            int i5 = anonymousClass1.I$0;
            LongTimeAndNightForbid longTimeAndNightForbid3 = (LongTimeAndNightForbid) anonymousClass1.L$2;
            String str3 = (String) anonymousClass1.L$1;
            ControlRepository controlRepository2 = (ControlRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            controlRepository = controlRepository2;
            i2 = i5;
            longTimeAndNightForbid2 = longTimeAndNightForbid3;
            str2 = str3;
            j4 = j7;
            j5 = j6;
        }
        jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis());
        if (!Intrinsics.areEqual(forbidHistoryData, str2) || latelyUpdate != jFloorToDayStart) {
            controlRepository.localDataSource.saveForbiddenDetailV2(j4, j5, str2);
            Companion companion = INSTANCE;
            forbidHistoryData = str2;
            MutableSharedFlow controlModeDetail2 = companion.getControlModeDetail();
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.I$0 = i2;
            anonymousClass1.J$0 = jFloorToDayStart;
            anonymousClass1.label = 2;
            if (controlModeDetail2.emit(longTimeAndNightForbid2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i3 = i2;
            j3 = jFloorToDayStart;
            jFloorToDayStart = j3;
            i2 = i3;
        }
        latelyUpdate = jFloorToDayStart;
        if (CommonControlsManager.INSTANCE.isToBControlType(i2)) {
        }
        return Unit.INSTANCE;
    }

    public final Observable<LResponse> addAppPeriods(long classId, String className, String packageName, long beginTime, long endTime) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.remoteDataSource.addAppPeriods(classId, className, packageName, beginTime, endTime);
    }

    public final Observable<ControlSwitchResponse> changeAppControlStatusByPageName(ControlSwitchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable map = this.remoteDataSource.changeAppControlStatusByPageName(request).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m680changeAppControlStatusByPageName$lambda25((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.changeA…)\n            }\n        }");
        return map;
    }

    public final boolean checkInControl(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean zCheckControlStatus = false;
        if (CommonControlsManager.isToBControlType() && CommonControlsManager.INSTANCE.hasPermission()) {
            if (getControlWhiteList().contains(packageName)) {
                MyLog.d("[Lc]::Control", "白名单应用 [" + packageName + "] 不受管控！");
            } else {
                ControlReq controlReq = new ControlReq(BaseApplication.INSTANCE.getInstance(), packageName);
                controlReq.setNeedSceneControl(true);
                controlReq.setNeedLongTimeControl(true);
                controlReq.setNeedNightControl(true);
                zCheckControlStatus = ControlManager.checkControlStatus(controlReq);
                if (zCheckControlStatus) {
                    MyLog.d("[Lc]::Control", packageName + " 处于管控中");
                }
            }
        }
        return zCheckControlStatus;
    }

    public final Flow<LongTimeAndNightForbid> controlModeDetail() {
        return INSTANCE.getControlModeDetail();
    }

    public final void deleteAllStudentControlModes() {
        this.localDataSource.deleteAllStudentControlModes();
        selectedStudentControlMode$default(this, ControlMode.INSTANCE.getNONE(), false, 2, null);
    }

    public final Observable<LResponse> deleteAppPeriods(long id, long version) {
        return this.remoteDataSource.deleteAppPeriods(id, version);
    }

    public final Flow<Long> evaluateTipsControlMode() {
        return INSTANCE.getEvaluateTipsUntil();
    }

    public final Observable<AppDetailBean> getAppDetailsControlInfo(Long classId, String packageName) {
        ControlDataSource.Remote remote = this.remoteDataSource;
        Long lValueOf = Long.valueOf(classId != null ? classId.longValue() : 0L);
        if (packageName == null) {
            packageName = "";
        }
        Observable map = remote.getAppDetailsControlInfo(lValueOf, packageName).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m681getAppDetailsControlInfo$lambda24((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.getAppD…)\n            }\n        }");
        return map;
    }

    public final Observable<PackageListInfoEntity> getAppListControlInfo(Long classId) {
        Observable map = this.remoteDataSource.getAppListControlInfo(classId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m682getAppListControlInfo$lambda23((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.getAppL…)\n            }\n        }");
        return map;
    }

    public final LiveData<ControlEntity.AuthBean> getControlAuth() {
        return controlAuthData;
    }

    public final ControlDialog getControlDialog(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Permission.checkPermission(4096L) && SessionData.isStudentLauncher() && SessionData.isStudent() && SessionData.getUserId() > 0 && !getControlWhiteList().contains(packageName)) {
            ControlReq controlReq = new ControlReq(context, packageName);
            controlReq.setNeedLongTimeControl(true);
            controlReq.setNeedNightControl(true);
            controlReq.setNeedSceneControl(true);
            ControlDialog controlDialogCreateControlDialog = ControlManager.createControlDialog(controlReq, 0, null);
            if (controlDialogCreateControlDialog != null) {
                MyLog.d("[Lc]::Control", packageName + " 处于管控中");
                controlDialogCreateControlDialog.show();
                return controlDialogCreateControlDialog;
            }
        }
        return null;
    }

    public final ControlMode getControlModeById(long modeId) {
        return this.localDataSource.getControlModeById(modeId);
    }

    public final ControlMode getDeletedControlMode() {
        return deleteControlMode;
    }

    public final Map<String, Long> getExamMode() {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject((String) LauncherSPUtil.get("examMode", ""));
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, "it");
                map.put(next, Long.valueOf(jSONObject.optLong(next)));
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public final long getEyeShieldFirstTime() {
        return EyeShieldConfig.getInstance().getEyeShieldFirstTime();
    }

    public final long getEyeShieldKeepTime() {
        return EyeShieldConfig.getInstance().getEyeShieldKeepTime();
    }

    public final long getEyeShieldSecondTime() {
        return EyeShieldConfig.getInstance().getEyeShieldSecondTime();
    }

    public final Set<String> getEyeShieldWhite() {
        HashSet<String> hashSet;
        TraceHelper.beginSection("getEyeShieldWhite");
        synchronized (eyeShieldWhiteSet) {
            HashSet<String> hashSet2 = eyeShieldWhiteSet;
            if (hashSet2.isEmpty()) {
                hashSet2 = eyeShieldWhiteSet;
                if (hashSet2.isEmpty()) {
                    String eyeShieldWhites = EyeShieldConfig.getInstance().getEyeShieldWhites();
                    if (!TextUtils.isEmpty(eyeShieldWhites)) {
                        try {
                            JSONArray jSONArray = new JSONArray(eyeShieldWhites);
                            int length = jSONArray.length();
                            if (length > 0) {
                                for (int i = 0; i < length; i++) {
                                    hashSet2.add(jSONArray.getJSONObject(i).getString("packageName"));
                                }
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
                addFixedEyeShieldWhite(hashSet2);
                TraceHelper.endSection("getEyeShieldWhite");
                hashSet = hashSet2;
            } else {
                hashSet = hashSet2;
            }
        }
        return hashSet;
    }

    public final SceneInfo getLocalSceneControlDetail(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        MyLog.d("yunzuoye-exam-control", "获取本地情景管控数据：packageName = " + packageName + ",hasPermission=" + CommonControlsManager.INSTANCE.hasPermission() + ",isToBControlType=" + CommonControlsManager.isToBControlType());
        if (!CommonControlsManager.INSTANCE.hasPermission() || !CommonControlsManager.isToBControlType()) {
            return null;
        }
        MyLog.d("yunzuoye-exam-control", "getSceneInfoControlInfo");
        return SceneControlManager.getSceneInfoControlInfo(packageName);
    }

    public final LongTimeAndNightForbid.LongTime getLongTime(String packageName, long curTimeMillis) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        MyLog.d("[Lc]::Control", "getLongTime hasPermission=" + CommonControlsManager.INSTANCE.hasPermission() + ",isToBControlType=" + CommonControlsManager.isToBControlType());
        if (CommonControlsManager.INSTANCE.hasPermission() && CommonControlsManager.isToBControlType()) {
            return LongTimeManager.INSTANCE.getLongTime(packageName, curTimeMillis);
        }
        return null;
    }

    public final LongTimeAndNightForbid getLongTimeAndNightForbid(boolean ignoreCache) {
        LongTimeAndNightForbid longTimeAndNightForbid;
        long schoolId = SessionData.getSchoolId();
        long userId = SessionData.getUserId();
        MyLog.w("[Lc]::Control", "获取长期管控数据getLongTimeAndNightForbid，ignoreCache=" + ignoreCache);
        return (ignoreCache || (longTimeAndNightForbid = (LongTimeAndNightForbid) JsonUtil.parseJson(forbidHistoryData, LongTimeAndNightForbid.class)) == null) ? this.localDataSource.getControlData(schoolId, userId) : longTimeAndNightForbid;
    }

    public final LongTimeAndNightForbid.NightForbid getNightForbid(boolean ignoreCache) {
        if (CommonControlsManager.INSTANCE.hasPermission() && CommonControlsManager.isToBControlType()) {
            return NightForbidManager.getNightForbid(ignoreCache);
        }
        return null;
    }

    public final Flow<List<ControlModeApp>> getStudentAllModelApps() {
        return this.localDataSource.getStudentAllModelApps();
    }

    public final Flow<List<ControlMode>> getStudentControlModes() {
        return this.localDataSource.getStudentControlModes();
    }

    public final List<ControlModeApp> getStudentModelApps(ControlMode mode) {
        return mode == null ? CollectionsKt.emptyList() : this.localDataSource.getStudentModelApps(mode);
    }

    public final ControlMode getStudentSelectedControlMode(boolean ignoreCache) {
        List<ControlMode> replayCache = selectedControlMode.getReplayCache();
        if (!ignoreCache) {
            List<ControlMode> list = replayCache;
            if (!(list == null || list.isEmpty())) {
                return replayCache.get(0);
            }
        }
        return this.localDataSource.getStudentSelectedControlMode();
    }

    public final Observable<LResponse> modifyCurfewTime(ClassEntity classEntity, ControlEntity.CurfewBean curfewBean) {
        Intrinsics.checkNotNullParameter(classEntity, "classEntity");
        Intrinsics.checkNotNullParameter(curfewBean, "curfewBean");
        return this.remoteDataSource.modifyCurfewTime(classEntity, curfewBean);
    }

    public final Observable<LResponse> modifyPeriodsStatus(ControlEntity.PeriodsBean periodsBean, int needCheck) {
        Intrinsics.checkNotNullParameter(periodsBean, "periodsBean");
        return this.remoteDataSource.modifyPeriodsStatus(periodsBean, needCheck);
    }

    public final Observable<LResponse> modifyTeaControlMode(long classId, int planId) {
        Observable map = this.remoteDataSource.modifyTeaControlModel(classId, planId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m692modifyTeaControlMode$lambda16((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.modifyT…)\n            }\n        }");
        return map;
    }

    public final void parseSysShieldData(JSONObject jsonObject) throws Throwable {
        if (jsonObject != null) {
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("whiteApps");
            if (jSONArrayOptJSONArray != null) {
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(\"whiteApps\")");
                EyeShieldConfig.getInstance().saveEyeShieldWhites(jSONArrayOptJSONArray.toString());
                synchronized (eyeShieldWhiteSet) {
                    try {
                        eyeShieldWhiteSet.clear();
                        addFixedEyeShieldWhite(eyeShieldWhiteSet);
                        int length = jSONArrayOptJSONArray.length();
                        if (length > 0) {
                            for (int i = 0; i < length; i++) {
                                eyeShieldWhiteSet.add(jSONArrayOptJSONArray.getJSONObject(i).getString("packageName"));
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jsonObject.optJSONArray("times");
            if (jSONArrayOptJSONArray2 != null) {
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray2, "optJSONArray(\"times\")");
                if (jSONArrayOptJSONArray2.length() > 0) {
                    JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(0);
                    EyeShieldManager.updateEyeShieldTime(jSONObject.getLong("firstNotify") * 60000, jSONObject.getLong("secondNotify") * 60000, jSONObject.getLong("screenSaver") * 60000);
                }
            }
        }
    }

    public final List<ControlModeApp> queryAllModelApps() {
        return this.localDataSource.queryAllModelApps();
    }

    public final void reqAppPeriods(long classId, String packageName, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqAppPeriods(classId, packageName, callback);
    }

    public final void reqControlApps(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqControlApps(callback);
    }

    public final Observable<ControlPolicy> reqControlPolicy() {
        Observable map = this.remoteDataSource.reqControlPolicy().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m693reqControlPolicy$lambda0((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqCont…)\n            }\n        }");
        return map;
    }

    public final void reqCurfews(long classId, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqCurfews(classId, callback);
    }

    public final void reqForbidSwitches(long classId, int switchType, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqForbidSwitches(classId, switchType, callback);
    }

    public final Observable<List<SceneInfo>> reqSceneControlDetail(long userId) {
        if (SessionData.isStudent() && SessionData.isStudentLauncher()) {
            Observable<List<SceneInfo>> observableDoFinally = this.remoteDataSource.reqSceneControlDetail(userId).map(new Function() {
                @Override
                public final Object apply(Object obj) {
                    return ControlRepository.m694reqSceneControlDetail$lambda19((LResponse) obj);
                }
            }).doFinally(new Action() {
                @Override
                public final void run() {
                    ControlRepository.m695reqSceneControlDetail$lambda20();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableDoFinally, "remoteDataSource.reqScen…rolStatus()\n            }");
            return observableDoFinally;
        }
        Observable<List<SceneInfo>> observableJust = Observable.just(CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(emptyList())");
        return observableJust;
    }

    public final Observable<ControlDetailEntity> reqStuControlDetail(long studentId) {
        Observable map = this.remoteDataSource.reqStuControlDetail(studentId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m696reqStuControlDetail$lambda14((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqStuC…          }\n            }");
        return map;
    }

    public final Flow<Pair<List<ControlMode>, List<ControlModeApp>>> reqStudentControlModes(boolean ignoreError) {
        controlAppList.clear();
        final Flow flow = FlowKt.flow(new AnonymousClass1(null));
        final Flow flowFlowOn = FlowKt.flowOn(new Flow<LResponse>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final ControlRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqStudentControlModes$$inlined$map$1$2", f = "ControlRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, ControlRepository controlRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = controlRepository;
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
                        LResponse lResponseReqStudentControlModes = this.this$0.remoteDataSource.reqStudentControlModes(((Number) obj).longValue());
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(lResponseReqStudentControlModes, anonymousClass1) == coroutine_suspended) {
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
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
        final Flow<Pair<? extends ArrayList<ControlMode>, ? extends ArrayList<ControlModeApp>>> flow2 = new Flow<Pair<? extends ArrayList<ControlMode>, ? extends ArrayList<ControlModeApp>>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqStudentControlModes$$inlined$map$2$2", f = "ControlRepository.kt", i = {}, l = {270}, m = "emit", n = {}, s = {})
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
                public final Object emit(Object obj, Continuation continuation) throws JSONException {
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
                            throw new IllegalStateException(lResponse.printError().toString());
                        }
                        JSONArray jSONArray = new JSONArray(lResponse.getResponseBody());
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int length = jSONArray.length();
                        int i2 = 0;
                        while (i2 < length) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            long jOptLong = jSONObject.optLong("modeId", 0L);
                            String strOptString = jSONObject.optString("modeName");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "mode.optString(\"modeName\")");
                            int i3 = i2;
                            JSONArray jSONArray2 = jSONArray;
                            FlowCollector flowCollector2 = flowCollector;
                            AnonymousClass1 anonymousClass12 = anonymousClass1;
                            int i4 = length;
                            Object obj3 = coroutine_suspended;
                            arrayList.add(new ControlMode(jOptLong, strOptString, jSONObject.optInt("modeType", 0), jSONObject.optBoolean("enabled", false), jSONObject.optLong("duration", -1L), jSONObject.optLong("committedDuration", -1L), false, jSONObject.optBoolean("locked", false), jSONObject.optLong("lockUntil", -1L), jSONObject.optLong("evaluateUntil", -1L), i3, 0, 2112, null));
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("apps");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                                int length2 = jSONArrayOptJSONArray.length();
                                int i5 = 0;
                                while (i5 < length2) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i5);
                                    String strOptString2 = jSONObject2.optString("packageName");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(strOptString2);
                                    sb.append('_');
                                    long j = jOptLong;
                                    sb.append(j);
                                    String string = sb.toString();
                                    String strOptString3 = jSONObject2.optString("appName");
                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "app.optString(\"appName\")");
                                    String strOptString4 = jSONObject2.optString("packageName");
                                    Intrinsics.checkNotNullExpressionValue(strOptString4, "app.optString(\"packageName\")");
                                    String strOptString5 = jSONObject2.optString("icon");
                                    Intrinsics.checkNotNullExpressionValue(strOptString5, "app.optString(\"icon\")");
                                    arrayList2.add(new ControlModeApp(string, j, strOptString3, strOptString4, strOptString5, jSONObject2.optBoolean("control"), jSONObject2.optBoolean("show"), jSONObject2.optLong("duration", -1L), jSONObject2.optBoolean("enabled", false)));
                                    i5++;
                                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                    length2 = length2;
                                    jOptLong = j;
                                }
                            }
                            i2 = i3 + 1;
                            coroutine_suspended = obj3;
                            jSONArray = jSONArray2;
                            anonymousClass1 = anonymousClass12;
                            flowCollector = flowCollector2;
                            length = i4;
                        }
                        Object obj4 = coroutine_suspended;
                        Pair pair = new Pair(arrayList, arrayList2);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(pair, anonymousClass1) == obj4) {
                            return obj4;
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
            public Object collect(FlowCollector<? super Pair<? extends ArrayList<ControlMode>, ? extends ArrayList<ControlModeApp>>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        return FlowKt.m2971catch(FlowKt.flowOn(new Flow<Pair<? extends ArrayList<ControlMode>, ? extends ArrayList<ControlModeApp>>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final ControlRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqStudentControlModes$$inlined$map$3$2", f = "ControlRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {250, 252, 401}, m = "emit", n = {"this", "it", "modes", "apps", "this", "it", "modes", "apps"}, s = {"L$0", "L$2", "L$3", "L$4", "L$0", "L$2", "L$3", "L$4"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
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

                public AnonymousClass2(FlowCollector flowCollector, ControlRepository controlRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = controlRepository;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    Ref.ObjectRef objectRef;
                    ArrayList arrayList;
                    T next;
                    ControlMode controlMode;
                    ArrayList arrayList2;
                    Ref.ObjectRef objectRef2;
                    T t;
                    FlowCollector flowCollector2;
                    AnonymousClass2<T> anonymousClass2;
                    AnonymousClass2<T> anonymousClass22;
                    MutableSharedFlow evaluateTipsUntil;
                    Long lBoxLong;
                    T t2;
                    ArrayList<ControlModeApp> arrayList3;
                    Ref.ObjectRef objectRef3;
                    T t3;
                    FlowCollector flowCollector3;
                    AnonymousClass2<T> anonymousClass23;
                    Iterator<T> it;
                    T next2;
                    ControlMode controlMode2;
                    T t4;
                    ControlMode studentSelectedControlMode$default;
                    Iterator<T> it2;
                    ControlMode stuTrusteeshipControlMode;
                    Iterator<T> it3;
                    T next3;
                    T next4;
                    T t5;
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
                        ?? r12 = (Pair) obj;
                        objectRef = new Ref.ObjectRef();
                        objectRef.element = (T) ((List) r12.getFirst());
                        arrayList = (ArrayList) r12.getSecond();
                        Iterable iterable = (Iterable) objectRef.element;
                        ArrayList arrayList4 = new ArrayList();
                        for (T t6 : iterable) {
                            ControlMode controlMode3 = (ControlMode) t6;
                            if (controlMode3.getEnabled() && controlMode3.isEvaluateMode()) {
                                arrayList4.add(t6);
                            }
                        }
                        Iterator<T> it4 = arrayList4.iterator();
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (it4.hasNext()) {
                                long evaluateUntil = ((ControlMode) next).getEvaluateUntil();
                                do {
                                    T next5 = it4.next();
                                    long evaluateUntil2 = ((ControlMode) next5).getEvaluateUntil();
                                    if (evaluateUntil > evaluateUntil2) {
                                        next = next5;
                                        evaluateUntil = evaluateUntil2;
                                    }
                                } while (it4.hasNext());
                            }
                        } else {
                            next = (T) null;
                        }
                        controlMode = next;
                        if (controlMode == null) {
                            arrayList2 = arrayList;
                            objectRef2 = objectRef;
                            t = r12;
                            flowCollector2 = flowCollector;
                            anonymousClass2 = this;
                            evaluateTipsUntil = ControlRepository.INSTANCE.getEvaluateTipsUntil();
                            lBoxLong = Boxing.boxLong(-1L);
                            anonymousClass1.L$0 = anonymousClass2;
                            anonymousClass1.L$1 = flowCollector2;
                            anonymousClass1.L$2 = t;
                            anonymousClass1.L$3 = objectRef2;
                            anonymousClass1.L$4 = arrayList2;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 2;
                            t5 = t;
                            if (evaluateTipsUntil.emit(lBoxLong, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit = Unit.INSTANCE;
                            arrayList3 = arrayList2;
                            objectRef3 = objectRef2;
                            t3 = t5;
                            flowCollector3 = flowCollector2;
                            anonymousClass23 = anonymousClass2;
                            Iterable iterable2 = (Iterable) objectRef3.element;
                            ArrayList arrayList5 = new ArrayList();
                            while (r12.hasNext()) {
                            }
                            it = arrayList5.iterator();
                            if (it.hasNext()) {
                            }
                            controlMode2 = next2;
                            if (controlMode2 == null) {
                            }
                            objectRef3.element = t4;
                            ControlRepository.Companion companion = ControlRepository.INSTANCE;
                            ControlRepository.deleteControlMode = null;
                            studentSelectedControlMode$default = ControlRepository.getStudentSelectedControlMode$default(anonymousClass23.this$0, false, 1, null);
                            if (studentSelectedControlMode$default != null) {
                            }
                            List<ControlModeApp> listQueryAllModelApps = anonymousClass23.this$0.localDataSource.queryAllModelApps();
                            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryAllModelApps, 10));
                            it2 = listQueryAllModelApps.iterator();
                            while (it2.hasNext()) {
                            }
                            ArrayList arrayList7 = arrayList6;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList7, 10)), 16));
                            while (r6.hasNext()) {
                            }
                            Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
                            while (r7.hasNext()) {
                            }
                            List<ControlModeApp> list = CollectionsKt.toList(mutableMap.values());
                            anonymousClass23.this$0.localDataSource.updateStudentModelApps(list);
                            ControlRepository.controlAppList.clear();
                            ArrayList arrayList8 = new ArrayList();
                            while (r6.hasNext()) {
                            }
                            ArrayList<ControlModeApp> arrayList9 = new ArrayList();
                            while (r6.hasNext()) {
                            }
                            while (r5.hasNext()) {
                            }
                            ProviderUtil.INSTANCE.updateControlApp(ControlRepository.controlAppList);
                            stuTrusteeshipControlMode = anonymousClass23.this$0.localDataSource.getStuTrusteeshipControlMode();
                            List<ControlMode> listQueryStudentAllModes = anonymousClass23.this$0.localDataSource.queryStudentAllModes();
                            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryStudentAllModes, 10));
                            it3 = listQueryStudentAllModes.iterator();
                            while (it3.hasNext()) {
                            }
                            ArrayList arrayList11 = arrayList10;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList11, 10)), 16));
                            while (r6.hasNext()) {
                            }
                            Map mutableMap2 = MapsKt.toMutableMap(linkedHashMap2);
                            while (r7.hasNext()) {
                            }
                            MyLog.i("[Lc]::Control", "同步学生管控模式数据，本地模式管控数据更新");
                            anonymousClass23.this$0.localDataSource.updateStudentModels(CollectionsKt.toList(mutableMap2.values()));
                            if (stuTrusteeshipControlMode != null) {
                            }
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 3;
                            if (flowCollector3.emit(t3, anonymousClass1) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (controlMode.getEvaluateUntil() - System.currentTimeMillis() > 0) {
                            MutableSharedFlow evaluateTipsUntil2 = ControlRepository.INSTANCE.getEvaluateTipsUntil();
                            Long lBoxLong2 = Boxing.boxLong(controlMode.getEvaluateUntil());
                            anonymousClass1.L$0 = this;
                            anonymousClass1.L$1 = flowCollector;
                            anonymousClass1.L$2 = r12;
                            anonymousClass1.L$3 = objectRef;
                            anonymousClass1.L$4 = arrayList;
                            anonymousClass1.L$5 = controlMode;
                            anonymousClass1.label = 1;
                            if (evaluateTipsUntil2.emit(lBoxLong2, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        anonymousClass22 = this;
                        t2 = r12;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                                return Unit.INSTANCE;
                            }
                            arrayList2 = (ArrayList) anonymousClass1.L$4;
                            objectRef2 = (Ref.ObjectRef) anonymousClass1.L$3;
                            ?? r11 = (Pair) anonymousClass1.L$2;
                            flowCollector2 = (FlowCollector) anonymousClass1.L$1;
                            anonymousClass2 = (AnonymousClass2) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj2);
                            t5 = r11;
                            Unit unit2 = Unit.INSTANCE;
                            arrayList3 = arrayList2;
                            objectRef3 = objectRef2;
                            t3 = t5;
                            flowCollector3 = flowCollector2;
                            anonymousClass23 = anonymousClass2;
                            Iterable iterable22 = (Iterable) objectRef3.element;
                            ArrayList arrayList52 = new ArrayList();
                            for (T t7 : iterable22) {
                                ControlMode controlMode4 = (ControlMode) t7;
                                if (controlMode4.getEnabled() && controlMode4.isTrusteeship()) {
                                    arrayList52.add(t7);
                                }
                            }
                            it = arrayList52.iterator();
                            if (it.hasNext()) {
                                next2 = (T) null;
                            } else {
                                next2 = it.next();
                                if (it.hasNext()) {
                                    long modeId = ((ControlMode) next2).getModeId();
                                    do {
                                        T next6 = it.next();
                                        long modeId2 = ((ControlMode) next6).getModeId();
                                        if (modeId < modeId2) {
                                            next2 = next6;
                                            modeId = modeId2;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            controlMode2 = next2;
                            if (controlMode2 == null) {
                                Iterable iterable3 = (Iterable) objectRef3.element;
                                ArrayList arrayList12 = new ArrayList();
                                for (T t8 : iterable3) {
                                    ControlMode controlMode5 = (ControlMode) t8;
                                    if (!controlMode5.isTrusteeship() || Intrinsics.areEqual(controlMode5, controlMode2)) {
                                        arrayList12.add(t8);
                                    }
                                }
                                t4 = (T) arrayList12;
                            } else {
                                t4 = (T) ((List) objectRef3.element);
                            }
                            objectRef3.element = t4;
                            ControlRepository.Companion companion2 = ControlRepository.INSTANCE;
                            ControlRepository.deleteControlMode = null;
                            studentSelectedControlMode$default = ControlRepository.getStudentSelectedControlMode$default(anonymousClass23.this$0, false, 1, null);
                            if (studentSelectedControlMode$default != null) {
                                Iterator<T> it5 = ((Iterable) objectRef3.element).iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        next4 = (T) null;
                                        break;
                                    }
                                    next4 = it5.next();
                                    if (((ControlMode) next4).getModeId() == studentSelectedControlMode$default.getModeId()) {
                                        break;
                                    }
                                }
                                ControlMode controlMode6 = next4;
                                if (controlMode6 == null) {
                                    ControlRepository.Companion companion3 = ControlRepository.INSTANCE;
                                    ControlRepository.deleteControlMode = studentSelectedControlMode$default;
                                    ControlRepository.selectedStudentControlMode$default(anonymousClass23.this$0, ControlMode.INSTANCE.getNONE_MODE_DELETE(), false, 2, null);
                                } else if (controlMode6.hasTime()) {
                                    controlMode6.setSelected(true);
                                    if (controlMode6.getEnabled()) {
                                        ControlMode studentSelectedControlMode = anonymousClass23.this$0.getStudentSelectedControlMode(false);
                                        if (studentSelectedControlMode != null && controlMode6.getModeId() == studentSelectedControlMode.getModeId()) {
                                            MyLog.w("[Lc]::Control_mode", "无需同步本地数据库中和内存中的选中模式！");
                                        } else {
                                            ControlRepository.selectedStudentControlMode$default(anonymousClass23.this$0, controlMode6, false, 2, null);
                                        }
                                    } else {
                                        ControlRepository.selectedStudentControlMode$default(anonymousClass23.this$0, ControlMode.INSTANCE.getNONE_MODE_DISABLE(), false, 2, null);
                                    }
                                } else {
                                    ControlRepository.selectedStudentControlMode$default(anonymousClass23.this$0, ControlMode.INSTANCE.getNONE_MODE_TIMEOUT(), false, 2, null);
                                }
                            }
                            List<ControlModeApp> listQueryAllModelApps2 = anonymousClass23.this$0.localDataSource.queryAllModelApps();
                            ArrayList arrayList62 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryAllModelApps2, 10));
                            it2 = listQueryAllModelApps2.iterator();
                            while (it2.hasNext()) {
                                arrayList62.add(((ControlModeApp) it2.next()).markDelete());
                            }
                            ArrayList arrayList72 = arrayList62;
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList72, 10)), 16));
                            for (T t9 : arrayList72) {
                                linkedHashMap3.put(((ControlModeApp) t9).getId(), t9);
                            }
                            Map mutableMap3 = MapsKt.toMutableMap(linkedHashMap3);
                            for (ControlModeApp controlModeApp : arrayList3) {
                                mutableMap3.put(controlModeApp.getId(), controlModeApp);
                            }
                            List<ControlModeApp> list2 = CollectionsKt.toList(mutableMap3.values());
                            anonymousClass23.this$0.localDataSource.updateStudentModelApps(list2);
                            ControlRepository.controlAppList.clear();
                            ArrayList arrayList82 = new ArrayList();
                            for (T t10 : list2) {
                                if (studentSelectedControlMode$default != null && ((ControlModeApp) t10).getModeId() == studentSelectedControlMode$default.getModeId()) {
                                    arrayList82.add(t10);
                                }
                            }
                            ArrayList<ControlModeApp> arrayList92 = new ArrayList();
                            for (T t11 : arrayList82) {
                                ControlModeApp controlModeApp2 = (ControlModeApp) t11;
                                if (Intrinsics.areEqual(controlModeApp2.getPackageName(), CameraUtils.INSTANCE.getXhCamera()) || Intrinsics.areEqual(controlModeApp2.getPackageName(), GalleryUtils.INSTANCE.getXhGallery())) {
                                    arrayList92.add(t11);
                                }
                            }
                            for (ControlModeApp controlModeApp3 : arrayList92) {
                                List list3 = ControlRepository.controlAppList;
                                CPVDControlApp cPVDControlApp = new CPVDControlApp();
                                cPVDControlApp.setPackageName(controlModeApp3.getPackageName());
                                cPVDControlApp.setShow(controlModeApp3.getShow());
                                Unit unit3 = Unit.INSTANCE;
                                list3.add(cPVDControlApp);
                            }
                            ProviderUtil.INSTANCE.updateControlApp(ControlRepository.controlAppList);
                            stuTrusteeshipControlMode = anonymousClass23.this$0.localDataSource.getStuTrusteeshipControlMode();
                            List<ControlMode> listQueryStudentAllModes2 = anonymousClass23.this$0.localDataSource.queryStudentAllModes();
                            ArrayList arrayList102 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryStudentAllModes2, 10));
                            it3 = listQueryStudentAllModes2.iterator();
                            while (it3.hasNext()) {
                                arrayList102.add(((ControlMode) it3.next()).markDelete());
                            }
                            ArrayList arrayList112 = arrayList102;
                            LinkedHashMap linkedHashMap22 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList112, 10)), 16));
                            for (T t12 : arrayList112) {
                                linkedHashMap22.put(Boxing.boxLong(((ControlMode) t12).getModeId()), t12);
                            }
                            Map mutableMap22 = MapsKt.toMutableMap(linkedHashMap22);
                            for (ControlMode controlMode7 : (Iterable) objectRef3.element) {
                                mutableMap22.put(Boxing.boxLong(controlMode7.getModeId()), controlMode7);
                            }
                            MyLog.i("[Lc]::Control", "同步学生管控模式数据，本地模式管控数据更新");
                            anonymousClass23.this$0.localDataSource.updateStudentModels(CollectionsKt.toList(mutableMap22.values()));
                            if (stuTrusteeshipControlMode != null) {
                                Iterator<T> it6 = ((Iterable) objectRef3.element).iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        next3 = (T) null;
                                        break;
                                    }
                                    next3 = it6.next();
                                    ControlMode controlMode8 = (ControlMode) next3;
                                    if (controlMode8.getEnabled() && controlMode8.isTrusteeship()) {
                                        break;
                                    }
                                }
                                ControlMode controlMode9 = next3;
                                if (controlMode9 != null) {
                                    if (stuTrusteeshipControlMode.getModeId() != controlMode9.getModeId()) {
                                        anonymousClass23.this$0.localDataSource.deleteStuControlModeByModeId(stuTrusteeshipControlMode.getModeId());
                                    }
                                    Unit unit4 = Unit.INSTANCE;
                                }
                            }
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 3;
                            if (flowCollector3.emit(t3, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        controlMode = (ControlMode) anonymousClass1.L$5;
                        arrayList = (ArrayList) anonymousClass1.L$4;
                        objectRef = (Ref.ObjectRef) anonymousClass1.L$3;
                        ?? r122 = (Pair) anonymousClass1.L$2;
                        flowCollector = (FlowCollector) anonymousClass1.L$1;
                        anonymousClass22 = (AnonymousClass2) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        t2 = r122;
                    }
                    if (controlMode != null) {
                        arrayList3 = arrayList;
                        objectRef3 = objectRef;
                        t3 = t2;
                        flowCollector3 = flowCollector;
                        anonymousClass23 = anonymousClass22;
                        Iterable iterable222 = (Iterable) objectRef3.element;
                        ArrayList arrayList522 = new ArrayList();
                        while (r12.hasNext()) {
                        }
                        it = arrayList522.iterator();
                        if (it.hasNext()) {
                        }
                        controlMode2 = next2;
                        if (controlMode2 == null) {
                        }
                        objectRef3.element = t4;
                        ControlRepository.Companion companion22 = ControlRepository.INSTANCE;
                        ControlRepository.deleteControlMode = null;
                        studentSelectedControlMode$default = ControlRepository.getStudentSelectedControlMode$default(anonymousClass23.this$0, false, 1, null);
                        if (studentSelectedControlMode$default != null) {
                        }
                        List<ControlModeApp> listQueryAllModelApps22 = anonymousClass23.this$0.localDataSource.queryAllModelApps();
                        ArrayList arrayList622 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryAllModelApps22, 10));
                        it2 = listQueryAllModelApps22.iterator();
                        while (it2.hasNext()) {
                        }
                        ArrayList arrayList722 = arrayList622;
                        LinkedHashMap linkedHashMap32 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList722, 10)), 16));
                        while (r6.hasNext()) {
                        }
                        Map mutableMap32 = MapsKt.toMutableMap(linkedHashMap32);
                        while (r7.hasNext()) {
                        }
                        List<ControlModeApp> list22 = CollectionsKt.toList(mutableMap32.values());
                        anonymousClass23.this$0.localDataSource.updateStudentModelApps(list22);
                        ControlRepository.controlAppList.clear();
                        ArrayList arrayList822 = new ArrayList();
                        while (r6.hasNext()) {
                        }
                        ArrayList<ControlModeApp> arrayList922 = new ArrayList();
                        while (r6.hasNext()) {
                        }
                        while (r5.hasNext()) {
                        }
                        ProviderUtil.INSTANCE.updateControlApp(ControlRepository.controlAppList);
                        stuTrusteeshipControlMode = anonymousClass23.this$0.localDataSource.getStuTrusteeshipControlMode();
                        List<ControlMode> listQueryStudentAllModes22 = anonymousClass23.this$0.localDataSource.queryStudentAllModes();
                        ArrayList arrayList1022 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryStudentAllModes22, 10));
                        it3 = listQueryStudentAllModes22.iterator();
                        while (it3.hasNext()) {
                        }
                        ArrayList arrayList1122 = arrayList1022;
                        LinkedHashMap linkedHashMap222 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList1122, 10)), 16));
                        while (r6.hasNext()) {
                        }
                        Map mutableMap222 = MapsKt.toMutableMap(linkedHashMap222);
                        while (r7.hasNext()) {
                        }
                        MyLog.i("[Lc]::Control", "同步学生管控模式数据，本地模式管控数据更新");
                        anonymousClass23.this$0.localDataSource.updateStudentModels(CollectionsKt.toList(mutableMap222.values()));
                        if (stuTrusteeshipControlMode != null) {
                        }
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 3;
                        if (flowCollector3.emit(t3, anonymousClass1) == coroutine_suspended) {
                        }
                        return Unit.INSTANCE;
                    }
                    arrayList2 = arrayList;
                    objectRef2 = objectRef;
                    t = t2;
                    flowCollector2 = flowCollector;
                    anonymousClass2 = anonymousClass22;
                    evaluateTipsUntil = ControlRepository.INSTANCE.getEvaluateTipsUntil();
                    lBoxLong = Boxing.boxLong(-1L);
                    anonymousClass1.L$0 = anonymousClass2;
                    anonymousClass1.L$1 = flowCollector2;
                    anonymousClass1.L$2 = t;
                    anonymousClass1.L$3 = objectRef2;
                    anonymousClass1.L$4 = arrayList2;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 2;
                    t5 = t;
                    if (evaluateTipsUntil.emit(lBoxLong, anonymousClass1) == coroutine_suspended) {
                    }
                    Unit unit22 = Unit.INSTANCE;
                    arrayList3 = arrayList2;
                    objectRef3 = objectRef2;
                    t3 = t5;
                    flowCollector3 = flowCollector2;
                    anonymousClass23 = anonymousClass2;
                    Iterable iterable2222 = (Iterable) objectRef3.element;
                    ArrayList arrayList5222 = new ArrayList();
                    while (r12.hasNext()) {
                    }
                    it = arrayList5222.iterator();
                    if (it.hasNext()) {
                    }
                    controlMode2 = next2;
                    if (controlMode2 == null) {
                    }
                    objectRef3.element = t4;
                    ControlRepository.Companion companion222 = ControlRepository.INSTANCE;
                    ControlRepository.deleteControlMode = null;
                    studentSelectedControlMode$default = ControlRepository.getStudentSelectedControlMode$default(anonymousClass23.this$0, false, 1, null);
                    if (studentSelectedControlMode$default != null) {
                    }
                    List<ControlModeApp> listQueryAllModelApps222 = anonymousClass23.this$0.localDataSource.queryAllModelApps();
                    ArrayList arrayList6222 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryAllModelApps222, 10));
                    it2 = listQueryAllModelApps222.iterator();
                    while (it2.hasNext()) {
                    }
                    ArrayList arrayList7222 = arrayList6222;
                    LinkedHashMap linkedHashMap322 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList7222, 10)), 16));
                    while (r6.hasNext()) {
                    }
                    Map mutableMap322 = MapsKt.toMutableMap(linkedHashMap322);
                    while (r7.hasNext()) {
                    }
                    List<ControlModeApp> list222 = CollectionsKt.toList(mutableMap322.values());
                    anonymousClass23.this$0.localDataSource.updateStudentModelApps(list222);
                    ControlRepository.controlAppList.clear();
                    ArrayList arrayList8222 = new ArrayList();
                    while (r6.hasNext()) {
                    }
                    ArrayList<ControlModeApp> arrayList9222 = new ArrayList();
                    while (r6.hasNext()) {
                    }
                    while (r5.hasNext()) {
                    }
                    ProviderUtil.INSTANCE.updateControlApp(ControlRepository.controlAppList);
                    stuTrusteeshipControlMode = anonymousClass23.this$0.localDataSource.getStuTrusteeshipControlMode();
                    List<ControlMode> listQueryStudentAllModes222 = anonymousClass23.this$0.localDataSource.queryStudentAllModes();
                    ArrayList arrayList10222 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryStudentAllModes222, 10));
                    it3 = listQueryStudentAllModes222.iterator();
                    while (it3.hasNext()) {
                    }
                    ArrayList arrayList11222 = arrayList10222;
                    LinkedHashMap linkedHashMap2222 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList11222, 10)), 16));
                    while (r6.hasNext()) {
                    }
                    Map mutableMap2222 = MapsKt.toMutableMap(linkedHashMap2222);
                    while (r7.hasNext()) {
                    }
                    MyLog.i("[Lc]::Control", "同步学生管控模式数据，本地模式管控数据更新");
                    anonymousClass23.this$0.localDataSource.updateStudentModels(CollectionsKt.toList(mutableMap2222.values()));
                    if (stuTrusteeshipControlMode != null) {
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 3;
                    if (flowCollector3.emit(t3, anonymousClass1) == coroutine_suspended) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super Pair<? extends ArrayList<ControlMode>, ? extends ArrayList<ControlModeApp>>> flowCollector, Continuation continuation) {
                Object objCollect = flow2.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getIoDispatcher()), new AnonymousClass5(ignoreError, null));
    }

    public final Observable<List<ControlModeEntity>> reqTeaControlModeList(long classId) {
        Observable map = this.remoteDataSource.reqTeaControlModelList(classId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m697reqTeaControlModeList$lambda15((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqTeaC…)\n            }\n        }");
        return map;
    }

    public final Observable<ControlEntity> reqTeaForbiddenDetail(long classId) {
        Observable map = this.remoteDataSource.reqTeaForbiddenDetail(classId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m698reqTeaForbiddenDetail$lambda7((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqTeaF…)\n            }\n        }");
        return map;
    }

    public final Observable<Boolean> requestAppControlRule(String method, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(map, "map");
        Observable map2 = this.remoteDataSource.requestAppControlRule(method, map).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m699requestAppControlRule$lambda26((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "remoteDataSource.request…)\n            }\n        }");
        return map2;
    }

    public final Observable<HolidaySwitchState> requestChangeHolidayState(boolean autoCancel, long classId) {
        Observable map = this.remoteDataSource.requestChangeHolidayState(autoCancel, classId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m700requestChangeHolidayState$lambda29((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final Observable<Boolean> requestChangePersonControlState(long studentId, String packageName, int forceAll, Long disableDuration) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Observable map = this.remoteDataSource.requestChangePersonControlState(studentId, packageName, forceAll, disableDuration).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m701requestChangePersonControlState$lambda33((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final Observable<StudentControlListEntity> requestCollapseUsageAppUsers(long classId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Observable map = this.remoteDataSource.requestCollapseUsageAppUsers(classId, packageName).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m702requestCollapseUsageAppUsers$lambda30((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final Observable<ControlRecordListResp> requestControlRecordData(Long classId, String packageName, String strStudentId, String studentName, int page, int size) {
        Observable map = this.remoteDataSource.requestControlRecordData(classId, packageName, strStudentId, studentName, page, size).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m703requestControlRecordData$lambda65((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final Observable<ControlRecordFilterResp> requestControlRecordFilterData() {
        Observable map = this.remoteDataSource.requestControlRecordFilterData().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m704requestControlRecordFilterData$lambda64((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final Observable<PersonAppDetailBean> requestPersonAppControlDetail(long studentId, String packageName, boolean useCache) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        final PersonAppDetailBean personAppDetailBean = personControlEntity;
        if (!useCache || personAppDetailBean == null) {
            Observable map = this.remoteDataSource.requestPersonAppControlDetail(studentId, packageName).map(new Function() {
                @Override
                public final Object apply(Object obj) {
                    return ControlRepository.m706requestPersonAppControlDetail$lambda32((LResponse) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
            return map;
        }
        Observable<PersonAppDetailBean> observableFromCallable = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return ControlRepository.m705requestPersonAppControlDetail$lambda31(personAppDetailBean);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable { cacheData }");
        return observableFromCallable;
    }

    public final Object requestSchoolControlHolidayState(Long[] lArr, boolean z, Continuation<? super ClassModeConfigResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        ControlRepository controlRepository;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objRequestSchoolControlHolidayState = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRequestSchoolControlHolidayState);
            ControlDataSource.Remote remote = this.remoteDataSource;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objRequestSchoolControlHolidayState = remote.requestSchoolControlHolidayState(lArr, z, anonymousClass1);
            if (objRequestSchoolControlHolidayState == coroutine_suspended) {
                return coroutine_suspended;
            }
            controlRepository = this;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            controlRepository = (ControlRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objRequestSchoolControlHolidayState);
        }
        return controlRepository.responseSchoolControl((LResponse) objRequestSchoolControlHolidayState);
    }

    public final Object requestSchoolControlState(Integer num, Long[] lArr, Long l, List<PeriodConfig> list, Continuation<? super ClassModeConfigResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        ControlRepository controlRepository;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object objRequestSchoolControlState = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRequestSchoolControlState);
            ControlDataSource.Remote remote = this.remoteDataSource;
            anonymousClass12.L$0 = this;
            anonymousClass12.label = 1;
            objRequestSchoolControlState = remote.requestSchoolControlState(num, lArr, l, list, anonymousClass12);
            if (objRequestSchoolControlState == coroutine_suspended) {
                return coroutine_suspended;
            }
            controlRepository = this;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            controlRepository = (ControlRepository) anonymousClass12.L$0;
            ResultKt.throwOnFailure(objRequestSchoolControlState);
        }
        return controlRepository.responseSchoolControl((LResponse) objRequestSchoolControlState);
    }

    public final CurfewTime requestStudentCurfewDetail(long userId) throws ResponseException {
        LResponse lResponseRequestCurfewTimeDetail = this.remoteDataSource.requestCurfewTimeDetail(userId);
        if (!lResponseRequestCurfewTimeDetail.isSuccessful()) {
            throw new ResponseException(lResponseRequestCurfewTimeDetail);
        }
        try {
            return CurfewTime.INSTANCE.obtain(new JSONObject(lResponseRequestCurfewTimeDetail.getResponseBody()));
        } catch (Exception unused) {
            return (CurfewTime) null;
        }
    }

    public final Observable<StudentControlInfoEntity> requestStudentUseTimeDetail(long studentId, String startDate, String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Observable map = this.remoteDataSource.requestStudentUseTimeDetail(studentId, startDate, endDate).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m707requestStudentUseTimeDetail$lambda36((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final Observable<ControlSwitchResponse> requestUpdateCurfewsStateByClassId(long classId, Long disableUntil, int status) {
        Observable map = this.remoteDataSource.requestUpdateCurfewsStateByClassId(classId, disableUntil, status).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m708requestUpdateCurfewsStateByClassId$lambda28((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…          }\n            }");
        return map;
    }

    public final Observable<Boolean> requestUpdateCurfewsTimeByClassId(long classId, long beginTime, long endTime) {
        Observable map = this.remoteDataSource.requestUpdateCurfewsTimeByClassId(classId, beginTime, endTime).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m709requestUpdateCurfewsTimeByClassId$lambda27((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final void saveExamMode(Map<String, Long> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue().longValue());
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        LauncherSPUtil.put("examMode", string);
    }

    public final boolean selectedStudentControlMode(ControlMode mode, boolean ignoreBeforeToLocalIfNone) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        boolean z = false;
        ControlMode studentSelectedControlMode = getStudentSelectedControlMode(false);
        ControlMode studentSelectedControlMode$default = getStudentSelectedControlMode$default(this, false, 1, null);
        StringBuilder sb = new StringBuilder();
        sb.append("beforeMemory = ");
        sb.append(studentSelectedControlMode != null ? studentSelectedControlMode.getName() : null);
        sb.append("，beforeLocal = ");
        ControlMode studentSelectedControlMode$default2 = getStudentSelectedControlMode$default(this, false, 1, null);
        sb.append(studentSelectedControlMode$default2 != null ? studentSelectedControlMode$default2.getName() : null);
        sb.append("，mode = ");
        sb.append(mode.getName());
        MyLog.i("[Lc]::Control_mode", sb.toString());
        if (studentSelectedControlMode != null && studentSelectedControlMode.getModeId() == mode.getModeId()) {
            return false;
        }
        if (studentSelectedControlMode$default != null && studentSelectedControlMode$default.getModeId() == mode.getModeId()) {
            MyLog.i("[Lc]::Control_mode", "同步内存中的选中模式为 " + mode.getName());
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(mode, null), 3, null);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (studentSelectedControlMode != null && !ignoreBeforeToLocalIfNone && studentSelectedControlMode.isValidMode()) {
            studentSelectedControlMode.setLocked(false);
            studentSelectedControlMode.setSelected(false);
            arrayList.add(studentSelectedControlMode);
        }
        if (studentSelectedControlMode$default != null) {
            if (!(studentSelectedControlMode != null && studentSelectedControlMode.getModeId() == studentSelectedControlMode$default.getModeId()) && !ignoreBeforeToLocalIfNone && studentSelectedControlMode$default.isValidMode()) {
                studentSelectedControlMode$default.setLocked(false);
                studentSelectedControlMode$default.setSelected(false);
                arrayList.add(studentSelectedControlMode$default);
            }
        }
        if (mode.isValidMode()) {
            mode.setSelected(true);
            arrayList.add(mode);
        }
        if (!arrayList.isEmpty()) {
            this.localDataSource.updateStudentModels(arrayList);
            z = true;
        }
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass3(mode, this, null), 3, null);
        return z;
    }

    public final void startControlMode() {
        if (CommonControlsManager.INSTANCE.hasPermission()) {
            ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(null));
        } else {
            MyLog.w("[Lc]::Control", "本地管控权限已关闭！！");
        }
    }

    public final Flow<ControlMode> studentControlModeFlow() {
        return selectedControlMode;
    }

    public final Observable<Boolean> toggleStudentForceControlStatus(String packageName, long studentId, boolean forceAll) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Observable map = this.remoteDataSource.toggleStudentForceControlStatus(packageName, SessionData.getUserId(), studentId, forceAll).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlRepository.m710toggleStudentForceControlStatus$lambda21((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.toggleS…)\n            }\n        }");
        return map;
    }

    public final void updateControlAuth(ControlEntity.AuthBean auth) {
        LiveDataExtKt.set(controlAuthData, auth);
    }

    public final void updateForbidSwitches(ClassEntity classEntity, ControlEntity.ForbiddenSwitch forbiddenSwitch, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(classEntity, "classEntity");
        Intrinsics.checkNotNullParameter(forbiddenSwitch, "switch");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.updateForbidSwitches(classEntity, forbiddenSwitch, callback);
    }

    public final void updateUserEyeShieldInfo() {
        ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(null));
    }
}
