package com.xuehai.launcher.component.utils;

import android.os.Build;
import android.os.SystemClock;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.DatabaseFactory;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.dao.AppHistoryDao;
import com.xuehai.launcher.db.room.dao.AppUsageSamplingDao;
import com.xuehai.launcher.db.room.dao.AppUsagesDao;
import com.xuehai.launcher.db.room.entities.AppHistory;
import com.xuehai.launcher.db.room.entities.AppUsageSampling;
import com.xuehai.launcher.db.room.entities.AppUsages;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.system.mdm.AppUsage2;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001PB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020,H\u0002JF\u0010-\u001a\u00020\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001002 \b\u0002\u00101\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000402J\u001b\u00103\u001a\u0004\u0018\u00010\n2\u0006\u00104\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u00105J\u0018\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0002J\u0012\u00109\u001a\u00020\u00152\b\b\u0002\u0010:\u001a\u00020;H\u0002J\u0006\u0010<\u001a\u00020\u0015J\u0006\u0010=\u001a\u00020;J\u0012\u0010>\u001a\u00020\u00152\b\u0010?\u001a\u0004\u0018\u00010\u0019H\u0002J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00130A2\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0004H\u0002J\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010E\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0004J\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010E\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0004JT\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010H\u001a\u00020;2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00062\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001002\u001e\u00101\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000402H\u0002J1\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020L2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u000100H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010MJ\u000e\u0010N\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\tj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR*\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\tj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Q"}, d2 = {"Lcom/xuehai/launcher/component/utils/AppUsagesManager;", "", "()V", "ABNORMAL_USED_TIME_ALARM_LEVEL", "", "DUMMY_PKG", "", "TAG", "appHistoryCache", "Ljava/util/HashMap;", "Lcom/xuehai/launcher/db/room/entities/AppHistory;", "Lkotlin/collections/HashMap;", "appHistoryChannel", "Lkotlinx/coroutines/channels/Channel;", "appUsageSamplingChannel", "appUsageSamplingsCache", "Lcom/xuehai/launcher/db/room/entities/AppUsageSampling;", "appUsagesChannel", "", "Lcom/xuehai/launcher/db/room/entities/AppUsages;", "appUsagesSyncChannel", "", "getAppUsagesSyncChannel", "()Lkotlinx/coroutines/channels/Channel;", "controlMode", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "controlModeChangeAtTime", "controlModeFlow", "Lkotlinx/coroutines/flow/Flow;", "getControlModeFlow", "()Lkotlinx/coroutines/flow/Flow;", "controlModeFlow$delegate", "Lkotlin/Lazy;", "historyAppUsages", "lastSamplingModeId", "getLastSamplingModeId", "()J", "preUserId", "previousModeIdMaybeNotNone", "appHistoryDao", "Lcom/xuehai/launcher/db/room/dao/AppHistoryDao;", "appUsageSamplingDao", "Lcom/xuehai/launcher/db/room/dao/AppUsageSamplingDao;", "appUsagesDao", "Lcom/xuehai/launcher/db/room/dao/AppUsagesDao;", "bakData", "onTopPackage", "callback", "Ljava/util/concurrent/Callable;", "samplingAppOnTopUsedTime", "Lkotlin/Function3;", "getAppHistory", "packageName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomeNegativeScreenUsedTimeMillis", "start", "end", "initSamplingsCache", "force", "", "monitor", "needAccumulationUsedTime", "onControlModeChanged", "selectMode", "queryActualAppUsages", "", "startTimeMillis", "endTimeMillis", "queryDailyAppUsages", "tag", "queryUserDailyAppUsages", "samplingDailyAppUsages", "immediately", "syncModeAppUsage", "validTime", "modeDuration", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$ModeDuration;", "(JLcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$ModeDuration;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppHistory", "appHistory", "SyncModelAppDurations", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppUsagesManager {
    private static final long ABNORMAL_USED_TIME_ALARM_LEVEL = 600000;
    private static final String DUMMY_PKG = "com.xh.virtual.0";
    private static final String TAG = "AppUsagesManager";
    private static long controlModeChangeAtTime;
    public static final AppUsagesManager INSTANCE = new AppUsagesManager();
    private static final Channel<Unit> appUsagesSyncChannel = ChannelKt.Channel$default(-1, null, null, 6, null);
    private static final Channel<List<AppUsages>> appUsagesChannel = ChannelKt.Channel$default(-1, null, null, 6, null);
    private static final HashMap<String, AppUsages> historyAppUsages = new HashMap<>();
    private static final Channel<Object> appUsageSamplingChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
    private static final HashMap<String, AppUsageSampling> appUsageSamplingsCache = new HashMap<>();
    private static final Channel<AppHistory> appHistoryChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
    private static final HashMap<String, AppHistory> appHistoryCache = new HashMap<>();
    private static long previousModeIdMaybeNotNone = ControlMode.INSTANCE.getNONE().getModeId();
    private static ControlMode controlMode = ControlMode.INSTANCE.getNONE();
    private static long preUserId = -1;

    private static final Lazy controlModeFlow = LazyKt.lazy(new Function0<Flow<? extends ControlMode>>() {
        @Override
        public final Flow<? extends ControlMode> invoke() {
            return ModelFactory.getControlModel().studentControlModeFlow();
        }
    });

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/component/utils/AppUsagesManager$SyncModelAppDurations;", "", "committedDuration", "", "appDurations", "", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$AppDurations;", "modeId", "", "dayStart", "callback", "Ljava/util/concurrent/Callable;", "", "(ILjava/util/List;JJLjava/util/concurrent/Callable;)V", "getAppDurations", "()Ljava/util/List;", "getCallback", "()Ljava/util/concurrent/Callable;", "getCommittedDuration", "()I", "getDayStart", "()J", "getModeId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SyncModelAppDurations {
        private final List<LongTimeAndNightForbid.AppDurations> appDurations;
        private final Callable<Unit> callback;
        private final int committedDuration;
        private final long dayStart;
        private final long modeId;

        public SyncModelAppDurations(int i, List<? extends LongTimeAndNightForbid.AppDurations> list, long j, long j2, Callable<Unit> callable) {
            Intrinsics.checkNotNullParameter(list, "appDurations");
            this.committedDuration = i;
            this.appDurations = list;
            this.modeId = j;
            this.dayStart = j2;
            this.callback = callable;
        }

        public SyncModelAppDurations(int i, List list, long j, long j2, Callable callable, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, list, j, (i2 & 8) != 0 ? DayUtils.floorToDayStart(System.currentTimeMillis()) : j2, (i2 & 16) != 0 ? null : callable);
        }

        public static SyncModelAppDurations copy$default(SyncModelAppDurations syncModelAppDurations, int i, List list, long j, long j2, Callable callable, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = syncModelAppDurations.committedDuration;
            }
            if ((i2 & 2) != 0) {
                list = syncModelAppDurations.appDurations;
            }
            List list2 = list;
            if ((i2 & 4) != 0) {
                j = syncModelAppDurations.modeId;
            }
            long j3 = j;
            if ((i2 & 8) != 0) {
                j2 = syncModelAppDurations.dayStart;
            }
            long j4 = j2;
            if ((i2 & 16) != 0) {
                callable = syncModelAppDurations.callback;
            }
            return syncModelAppDurations.copy(i, list2, j3, j4, callable);
        }

        public final int getCommittedDuration() {
            return this.committedDuration;
        }

        public final List<LongTimeAndNightForbid.AppDurations> component2() {
            return this.appDurations;
        }

        public final long getModeId() {
            return this.modeId;
        }

        public final long getDayStart() {
            return this.dayStart;
        }

        public final Callable<Unit> component5() {
            return this.callback;
        }

        public final SyncModelAppDurations copy(int committedDuration, List<? extends LongTimeAndNightForbid.AppDurations> appDurations, long modeId, long dayStart, Callable<Unit> callback) {
            Intrinsics.checkNotNullParameter(appDurations, "appDurations");
            return new SyncModelAppDurations(committedDuration, appDurations, modeId, dayStart, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SyncModelAppDurations)) {
                return false;
            }
            SyncModelAppDurations syncModelAppDurations = (SyncModelAppDurations) other;
            return this.committedDuration == syncModelAppDurations.committedDuration && Intrinsics.areEqual(this.appDurations, syncModelAppDurations.appDurations) && this.modeId == syncModelAppDurations.modeId && this.dayStart == syncModelAppDurations.dayStart && Intrinsics.areEqual(this.callback, syncModelAppDurations.callback);
        }

        public final List<LongTimeAndNightForbid.AppDurations> getAppDurations() {
            return this.appDurations;
        }

        public final Callable<Unit> getCallback() {
            return this.callback;
        }

        public final int getCommittedDuration() {
            return this.committedDuration;
        }

        public final long getDayStart() {
            return this.dayStart;
        }

        public final long getModeId() {
            return this.modeId;
        }

        public int hashCode() {
            int iHashCode = ((((((this.committedDuration * 31) + this.appDurations.hashCode()) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.modeId)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.dayStart)) * 31;
            Callable<Unit> callable = this.callback;
            return iHashCode + (callable == null ? 0 : callable.hashCode());
        }

        public String toString() {
            return "SyncModelAppDurations(committedDuration=" + this.committedDuration + ", appDurations=" + this.appDurations + ", modeId=" + this.modeId + ", dayStart=" + this.dayStart + ", callback=" + this.callback + ')';
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/db/room/entities/AppHistory;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$getAppHistory$2", f = "AppUsagesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AppHistory>, Object> {
        final String $packageName;
        int label;

        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$packageName = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$packageName, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AppHistory> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return AppUsagesManager.INSTANCE.appHistoryDao().queryAppHistory(this.$packageName);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$monitor$1", f = "AppUsagesManager.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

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
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppUsagesManager.INSTANCE.onControlModeChanged(ControlModel.DefaultImpls.getStudentSelectedControlMode$default(ModelFactory.getControlModel(), false, 1, null));
                this.label = 1;
                if (AppUsagesManager.INSTANCE.getControlModeFlow().collect(new FlowCollector() {
                    public final Object emit(ControlMode controlMode, Continuation<? super Unit> continuation) {
                        AppUsagesManager.INSTANCE.onControlModeChanged(controlMode);
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((ControlMode) obj2, (Continuation<? super Unit>) continuation);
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$monitor$2", f = "AppUsagesManager.kt", i = {}, l = {150, 153}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            ChannelIterator it;
            AnonymousClass2 anonymousClass2;
            Object objHasNext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppUsagesManager.INSTANCE.appUsagesDao().deleteBefore(System.currentTimeMillis() - 2592000000L);
                it = AppUsagesManager.appUsagesChannel.iterator();
            } else if (i == 1) {
                ChannelIterator channelIterator = (ChannelIterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                AnonymousClass2 anonymousClass22 = this;
                if (!((Boolean) obj).booleanValue()) {
                    AppUsagesManager.INSTANCE.appUsagesDao().insertOrUpdate((List) channelIterator.next());
                    anonymousClass22.L$0 = channelIterator;
                    anonymousClass22.label = 2;
                    if (DelayKt.delay(5000L, anonymousClass22) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = channelIterator;
                    anonymousClass2 = anonymousClass22;
                    anonymousClass2.L$0 = it;
                    anonymousClass2.label = 1;
                    objHasNext = it.hasNext(anonymousClass2);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AnonymousClass2 anonymousClass23 = anonymousClass2;
                    channelIterator = it;
                    obj = objHasNext;
                    anonymousClass22 = anonymousClass23;
                    if (!((Boolean) obj).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ChannelIterator channelIterator2 = (ChannelIterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                it = channelIterator2;
            }
            anonymousClass2 = this;
            anonymousClass2.L$0 = it;
            anonymousClass2.label = 1;
            objHasNext = it.hasNext(anonymousClass2);
            if (objHasNext != coroutine_suspended) {
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$monitor$3", f = "AppUsagesManager.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            ChannelIterator it;
            AnonymousClass3 anonymousClass3;
            Object objHasNext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                it = AppUsagesManager.appHistoryChannel.iterator();
                anonymousClass3 = this;
                anonymousClass3.L$0 = it;
                anonymousClass3.label = 1;
                objHasNext = it.hasNext(anonymousClass3);
                if (objHasNext != coroutine_suspended) {
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ChannelIterator channelIterator = (ChannelIterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                ChannelIterator channelIterator2 = channelIterator;
                Object obj2 = coroutine_suspended;
                AnonymousClass3 anonymousClass32 = this;
                if (!((Boolean) obj).booleanValue()) {
                    AppUsagesManager.INSTANCE.appHistoryDao().insertOrUpdate((AppHistory) channelIterator2.next());
                    anonymousClass3 = anonymousClass32;
                    coroutine_suspended = obj2;
                    it = channelIterator2;
                    anonymousClass3.L$0 = it;
                    anonymousClass3.label = 1;
                    objHasNext = it.hasNext(anonymousClass3);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object obj3 = coroutine_suspended;
                    anonymousClass32 = anonymousClass3;
                    obj = objHasNext;
                    channelIterator2 = it;
                    obj2 = obj3;
                    if (!((Boolean) obj).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$monitor$4", f = "AppUsagesManager.kt", i = {0, 1, 1, 2, 2, 3}, l = {166, 294, 303, 335}, m = "invokeSuspend", n = {"saveToDbTime", "callback", "saveToDbTime", "usagesSampling", "saveToDbTime", "saveToDbTime"}, s = {"J$0", "L$1", "J$0", "L$1", "J$0", "J$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        Object L$0;
        Object L$1;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$monitor$4$2", f = "AppUsagesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(continuation);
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
                AppUsagesManager.initSamplingsCache$default(AppUsagesManager.INSTANCE, false, 1, null);
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$monitor$4$4", f = "AppUsagesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01224 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final AppUsagesManager this$0;

            C01224(AppUsagesManager appUsagesManager, Continuation<? super C01224> continuation) {
                super(2, continuation);
                this.this$0 = appUsagesManager;
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01224(this.this$0, continuation);
            }

            @Override
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01224) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MyLog.i("AppUsagesManager", "app usage samplings save to db ");
                synchronized (this.this$0) {
                    AppUsageSamplingDao appUsageSamplingDao = AppUsagesManager.INSTANCE.appUsageSamplingDao();
                    Collection collectionValues = AppUsagesManager.appUsageSamplingsCache.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "appUsageSamplingsCache.values");
                    appUsageSamplingDao.insertOrUpdate(CollectionsKt.toList(collectionValues));
                    Unit unit = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppUsagesManager.this.new AnonymousClass4(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Exception {
            long jUptimeMillis;
            ChannelIterator it;
            AnonymousClass4 anonymousClass4;
            ChannelIterator channelIterator;
            List list;
            Object obj2;
            AnonymousClass4 anonymousClass42;
            Object obj3;
            AnonymousClass4 anonymousClass43;
            Iterator it2;
            ChannelIterator channelIterator2;
            Ref.ObjectRef objectRef;
            Callable callable;
            Object objHasNext;
            Object obj4;
            Object obj5;
            long j;
            Object obj6;
            Object obj7;
            AnonymousClass4 anonymousClass44 = this;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = anonymousClass44.label;
            int i2 = 1;
            Object obj8 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                jUptimeMillis = SystemClock.uptimeMillis();
                AppUsagesManager.initSamplingsCache$default(AppUsagesManager.INSTANCE, false, 1, null);
                it = AppUsagesManager.appUsageSamplingChannel.iterator();
                anonymousClass4 = anonymousClass44;
                anonymousClass4.L$0 = it;
                anonymousClass4.L$1 = obj8;
                anonymousClass4.J$0 = jUptimeMillis;
                anonymousClass4.label = i2;
                objHasNext = it.hasNext(anonymousClass4);
                if (objHasNext == coroutine_suspended) {
                }
                if (((Boolean) objHasNext).booleanValue()) {
                }
            } else if (i == 1) {
                jUptimeMillis = anonymousClass44.J$0;
                it = (ChannelIterator) anonymousClass44.L$0;
                ResultKt.throwOnFailure(obj);
                objHasNext = obj;
                anonymousClass4 = anonymousClass44;
                if (((Boolean) objHasNext).booleanValue()) {
                }
            } else if (i == 2) {
                jUptimeMillis = anonymousClass44.J$0;
                objectRef = (Ref.ObjectRef) anonymousClass44.L$1;
                channelIterator2 = (ChannelIterator) anonymousClass44.L$0;
                ResultKt.throwOnFailure(obj);
                callable = (Callable) objectRef.element;
                if (callable != null) {
                }
                it = channelIterator2;
                i2 = 1;
                obj8 = null;
                anonymousClass4 = anonymousClass44;
                anonymousClass4.L$0 = it;
                anonymousClass4.L$1 = obj8;
                anonymousClass4.J$0 = jUptimeMillis;
                anonymousClass4.label = i2;
                objHasNext = it.hasNext(anonymousClass4);
                if (objHasNext == coroutine_suspended) {
                }
                if (((Boolean) objHasNext).booleanValue()) {
                }
            } else if (i == 3) {
                jUptimeMillis = anonymousClass44.J$0;
                list = (List) anonymousClass44.L$1;
                channelIterator = (ChannelIterator) anonymousClass44.L$0;
                ResultKt.throwOnFailure(obj);
                synchronized (AppUsagesManager.this) {
                }
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jUptimeMillis = anonymousClass44.J$0;
                it = (ChannelIterator) anonymousClass44.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass4 = anonymousClass44;
                Object obj9 = null;
                obj8 = obj9;
                i2 = 1;
                anonymousClass4.L$0 = it;
                anonymousClass4.L$1 = obj8;
                anonymousClass4.J$0 = jUptimeMillis;
                anonymousClass4.label = i2;
                objHasNext = it.hasNext(anonymousClass4);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objHasNext).booleanValue()) {
                    Object next = it.next();
                    if (SessionData.getUserId() <= 0) {
                        MyLog.i("AppUsagesManager", "app usage samplings update: 当前未获取到userId, 过滤");
                    } else if (next instanceof Callable) {
                        ((Callable) next).call();
                    } else if (next instanceof SyncModelAppDurations) {
                        MyLog.i("[Lc]::", "应用使用时长与服务端同步_准备");
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        synchronized (AppUsagesManager.this) {
                            SyncModelAppDurations syncModelAppDurations = (SyncModelAppDurations) next;
                            int i3 = 0;
                            for (LongTimeAndNightForbid.AppDurations appDurations : syncModelAppDurations.getAppDurations()) {
                                String str = appDurations.packageName;
                                Intrinsics.checkNotNullExpressionValue(str, "it.packageName");
                                String strMapSystemPackageName = SpecialApp.mapSystemPackageName(str);
                                if (strMapSystemPackageName == null) {
                                    strMapSystemPackageName = appDurations.packageName;
                                }
                                appDurations.packageName = strMapSystemPackageName;
                                StringBuilder sb = new StringBuilder();
                                sb.append(appDurations.packageName);
                                sb.append('_');
                                long j2 = jUptimeMillis;
                                sb.append(syncModelAppDurations.getDayStart());
                                sb.append('_');
                                sb.append(syncModelAppDurations.getModeId());
                                String string = sb.toString();
                                AppUsageSampling appUsageSampling = (AppUsageSampling) AppUsagesManager.appUsageSamplingsCache.get(string);
                                long j3 = appDurations.committedDuration * 1000;
                                long userUsedTime = appUsageSampling != null ? appUsageSampling.getUserUsedTime() : 0L;
                                i3 += appDurations.committedDuration;
                                if (j3 > userUsedTime) {
                                    HashMap map = AppUsagesManager.appUsageSamplingsCache;
                                    String str2 = appDurations.packageName;
                                    Intrinsics.checkNotNullExpressionValue(str2, "it.packageName");
                                    map.put(string, new AppUsageSampling(string, str2, null, String.valueOf(syncModelAppDurations.getModeId()), appUsageSampling != null ? appUsageSampling.getUsedTime() : 0L, j3, j3, syncModelAppDurations.getDayStart(), System.currentTimeMillis()));
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("应用使用时长与服务端同步: ");
                                    sb2.append(string);
                                    sb2.append(" byUser: ");
                                    sb2.append(j3);
                                    sb2.append(" old:");
                                    long j4 = 1000;
                                    obj7 = coroutine_suspended;
                                    sb2.append(userUsedTime / j4);
                                    sb2.append("-->new:");
                                    sb2.append(j3 / j4);
                                    MyLog.i("[Lc]::", sb2.toString());
                                } else {
                                    obj7 = coroutine_suspended;
                                }
                                coroutine_suspended = obj7;
                                jUptimeMillis = j2;
                            }
                            Object obj10 = coroutine_suspended;
                            j = jUptimeMillis;
                            if (i3 < syncModelAppDurations.getCommittedDuration()) {
                                String str3 = "com.xh.virtual.0_" + syncModelAppDurations.getDayStart() + '_' + syncModelAppDurations.getModeId();
                                List<LongTimeAndNightForbid.AppDurations> appDurations2 = syncModelAppDurations.getAppDurations();
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(appDurations2, 10));
                                Iterator<T> it3 = appDurations2.iterator();
                                while (it3.hasNext()) {
                                    arrayList.add(((LongTimeAndNightForbid.AppDurations) it3.next()).packageName);
                                }
                                Set set = CollectionsKt.toSet(arrayList);
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append('_');
                                sb3.append(syncModelAppDurations.getDayStart());
                                sb3.append('_');
                                sb3.append(syncModelAppDurations.getModeId());
                                String string2 = sb3.toString();
                                Collection collectionValues = AppUsagesManager.appUsageSamplingsCache.values();
                                Intrinsics.checkNotNullExpressionValue(collectionValues, "appUsageSamplingsCache.values");
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it4 = collectionValues.iterator();
                                while (it4.hasNext()) {
                                    Object next2 = it4.next();
                                    AppUsageSampling appUsageSampling2 = (AppUsageSampling) next2;
                                    Iterator it5 = it4;
                                    Object obj11 = obj10;
                                    if (StringsKt.endsWith$default(appUsageSampling2.getId(), string2, false, 2, (Object) null) && !set.contains(appUsageSampling2.getPackageName())) {
                                        arrayList2.add(next2);
                                    }
                                    it4 = it5;
                                    obj10 = obj11;
                                }
                                obj6 = obj10;
                                ArrayList arrayList3 = arrayList2;
                                Iterator it6 = arrayList3.iterator();
                                long usedTime = 0;
                                while (it6.hasNext()) {
                                    usedTime += ((AppUsageSampling) it6.next()).getUsedTime();
                                }
                                long committedDuration = ((syncModelAppDurations.getCommittedDuration() - i3) * 1000) - usedTime;
                                if (committedDuration > 1000) {
                                    AppUsagesManager.appUsageSamplingsCache.put(str3, new AppUsageSampling(str3, "com.xh.virtual.0", null, String.valueOf(syncModelAppDurations.getModeId()), 0L, committedDuration, committedDuration, syncModelAppDurations.getDayStart(), System.currentTimeMillis()));
                                    MyLog.i("[Lc]::", "应用使用时长与服务端同步: " + str3 + " 补偿未下发其它应用: com.xh.virtual.0 使用时长: " + committedDuration + " modeCommitted: " + syncModelAppDurations.getCommittedDuration() + " appCommitted: " + i3 + " recordedDuration: " + usedTime + " detail: " + arrayList3);
                                }
                            } else {
                                obj6 = obj10;
                            }
                            objectRef2.element = syncModelAppDurations.getCallback();
                            Unit unit = Unit.INSTANCE;
                        }
                        MyLog.i("[Lc]::", "应用使用时长与服务端同步_完成 通知其它模式更新");
                        anonymousClass4.L$0 = it;
                        anonymousClass4.L$1 = objectRef2;
                        jUptimeMillis = j;
                        anonymousClass4.J$0 = jUptimeMillis;
                        anonymousClass4.label = 2;
                        Object obj12 = obj6;
                        if (AppUsagesManager.INSTANCE.getAppUsagesSyncChannel().send(Unit.INSTANCE, anonymousClass4) == obj12) {
                            return obj12;
                        }
                        coroutine_suspended = obj12;
                        anonymousClass44 = anonymousClass4;
                        channelIterator2 = it;
                        objectRef = objectRef2;
                        callable = (Callable) objectRef.element;
                        if (callable != null) {
                        }
                        it = channelIterator2;
                        i2 = 1;
                        obj8 = null;
                        anonymousClass4 = anonymousClass44;
                        anonymousClass4.L$0 = it;
                        anonymousClass4.L$1 = obj8;
                        anonymousClass4.J$0 = jUptimeMillis;
                        anonymousClass4.label = i2;
                        objHasNext = it.hasNext(anonymousClass4);
                        if (objHasNext == coroutine_suspended) {
                        }
                        if (((Boolean) objHasNext).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                    } else {
                        obj4 = coroutine_suspended;
                        if (next instanceof List) {
                            List list2 = (List) next;
                            anonymousClass4.L$0 = it;
                            anonymousClass4.L$1 = list2;
                            anonymousClass4.J$0 = jUptimeMillis;
                            anonymousClass4.label = 3;
                            if (BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new AnonymousClass2(null), anonymousClass4) == obj4) {
                                return obj4;
                            }
                            ChannelIterator channelIterator3 = it;
                            list = list2;
                            coroutine_suspended = obj4;
                            anonymousClass44 = anonymousClass4;
                            channelIterator = channelIterator3;
                            synchronized (AppUsagesManager.this) {
                                Iterator it7 = list.iterator();
                                while (it7.hasNext()) {
                                    AppUsageSampling appUsageSampling3 = (AppUsageSampling) it7.next();
                                    AppUsageSampling appUsageSampling4 = (AppUsageSampling) AppUsagesManager.appUsageSamplingsCache.get(appUsageSampling3.getId());
                                    if (appUsageSampling4 == null || appUsageSampling4.getDayStart() != appUsageSampling3.getDayStart()) {
                                        obj3 = coroutine_suspended;
                                        anonymousClass43 = anonymousClass44;
                                        it2 = it7;
                                        AppUsagesManager.appUsageSamplingsCache.put(appUsageSampling3.getId(), appUsageSampling3);
                                    } else {
                                        if (!Intrinsics.areEqual(appUsageSampling4.getVersionName(), appUsageSampling3.getVersionName())) {
                                            appUsageSampling4.setVersionName(appUsageSampling3.getVersionName());
                                        }
                                        long usedTime2 = appUsageSampling4.getUsedTime();
                                        it2 = it7;
                                        appUsageSampling4.setUsedTime(appUsageSampling4.getUsedTime() + appUsageSampling3.getUsedTime());
                                        appUsageSampling4.setUserUsedTime(appUsageSampling4.getUserUsedTime() + appUsageSampling3.getUsedTime());
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append("前台应用使用时长累计: ");
                                        sb4.append(appUsageSampling3.getId());
                                        sb4.append(" byUser: ");
                                        long j5 = 1000;
                                        obj3 = coroutine_suspended;
                                        anonymousClass43 = anonymousClass44;
                                        sb4.append(appUsageSampling4.getUserUsedTime() / j5);
                                        sb4.append(" old:");
                                        sb4.append(usedTime2 / j5);
                                        sb4.append("--(used:");
                                        sb4.append(appUsageSampling3.getUsedTime());
                                        sb4.append("/about[");
                                        sb4.append(appUsageSampling3.getUsedTime() / j5);
                                        sb4.append("]s)-->new:");
                                        sb4.append(appUsageSampling4.getUsedTime() / j5);
                                        MyLog.i("[Lc]::", sb4.toString());
                                    }
                                    it7 = it2;
                                    coroutine_suspended = obj3;
                                    anonymousClass44 = anonymousClass43;
                                }
                                obj2 = coroutine_suspended;
                                anonymousClass42 = anonymousClass44;
                                Unit unit2 = Unit.INSTANCE;
                            }
                            if ((list.isEmpty() || SystemClock.elapsedRealtime() - jUptimeMillis > 5000) && (!AppUsagesManager.appUsageSamplingsCache.isEmpty())) {
                                jUptimeMillis = SystemClock.elapsedRealtime();
                                obj9 = null;
                                anonymousClass42.L$0 = channelIterator;
                                anonymousClass42.L$1 = null;
                                anonymousClass42.J$0 = jUptimeMillis;
                                anonymousClass42.label = 4;
                                if (BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new C01224(AppUsagesManager.this, null), anonymousClass42) == obj2) {
                                    return obj2;
                                }
                                coroutine_suspended = obj2;
                                ChannelIterator channelIterator4 = channelIterator;
                                anonymousClass4 = anonymousClass42;
                                it = channelIterator4;
                                obj8 = obj9;
                                i2 = 1;
                                anonymousClass4.L$0 = it;
                                anonymousClass4.L$1 = obj8;
                                anonymousClass4.J$0 = jUptimeMillis;
                                anonymousClass4.label = i2;
                                objHasNext = it.hasNext(anonymousClass4);
                                if (objHasNext == coroutine_suspended) {
                                }
                                if (((Boolean) objHasNext).booleanValue()) {
                                }
                            } else {
                                Object obj13 = obj2;
                                AnonymousClass4 anonymousClass45 = anonymousClass42;
                                coroutine_suspended = obj13;
                                obj8 = null;
                                i2 = 1;
                                ChannelIterator channelIterator5 = channelIterator;
                                anonymousClass4 = anonymousClass45;
                                it = channelIterator5;
                                anonymousClass4.L$0 = it;
                                anonymousClass4.L$1 = obj8;
                                anonymousClass4.J$0 = jUptimeMillis;
                                anonymousClass4.label = i2;
                                objHasNext = it.hasNext(anonymousClass4);
                                if (objHasNext == coroutine_suspended) {
                                }
                                if (((Boolean) objHasNext).booleanValue()) {
                                }
                            }
                        } else {
                            obj5 = null;
                            coroutine_suspended = obj4;
                            obj8 = obj5;
                            i2 = 1;
                            anonymousClass4.L$0 = it;
                            anonymousClass4.L$1 = obj8;
                            anonymousClass4.J$0 = jUptimeMillis;
                            anonymousClass4.label = i2;
                            objHasNext = it.hasNext(anonymousClass4);
                            if (objHasNext == coroutine_suspended) {
                            }
                            if (((Boolean) objHasNext).booleanValue()) {
                            }
                        }
                    }
                    obj4 = coroutine_suspended;
                    obj5 = obj8;
                    coroutine_suspended = obj4;
                    obj8 = obj5;
                    i2 = 1;
                    anonymousClass4.L$0 = it;
                    anonymousClass4.L$1 = obj8;
                    anonymousClass4.J$0 = jUptimeMillis;
                    anonymousClass4.label = i2;
                    objHasNext = it.hasNext(anonymousClass4);
                    if (objHasNext == coroutine_suspended) {
                    }
                    if (((Boolean) objHasNext).booleanValue()) {
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$samplingDailyAppUsages$7", f = "AppUsagesManager.kt", i = {}, l = {634, 637, 641, 645}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final ArrayList<AppUsageSampling> $appUsageSamplings;
        final Callable<Unit> $callback;
        final boolean $immediately;
        final List<AppUsages> $result;
        int label;

        AnonymousClass7(List<AppUsages> list, ArrayList<AppUsageSampling> arrayList, Callable<Unit> callable, boolean z, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$result = list;
            this.$appUsageSamplings = arrayList;
            this.$callback = callable;
            this.$immediately = z;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.$result, this.$appUsageSamplings, this.$callback, this.$immediately, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AppUsagesManager.appUsagesChannel.send(this.$result, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$callback != null) {
                            this.label = 3;
                            if (AppUsagesManager.appUsageSamplingChannel.send(this.$callback, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (this.$immediately) {
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.$immediately) {
                        this.label = 4;
                        if (AppUsagesManager.appUsageSamplingChannel.send(CollectionsKt.emptyList(), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!this.$appUsageSamplings.isEmpty()) {
                this.label = 2;
                if (AppUsagesManager.appUsageSamplingChannel.send(this.$appUsageSamplings, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (this.$callback != null) {
            }
            if (this.$immediately) {
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.AppUsagesManager$updateAppHistory$1", f = "AppUsagesManager.kt", i = {}, l = {781}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final AppHistory $appHistory;
        int label;

        AnonymousClass1(AppHistory appHistory, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$appHistory = appHistory;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$appHistory, continuation);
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
                if (AppUsagesManager.appHistoryChannel.send(this.$appHistory, this) == coroutine_suspended) {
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

    private AppUsagesManager() {
    }

    private final AppHistoryDao appHistoryDao() {
        return DatabaseFactory.INSTANCE.getKeepDatabase().appHistoryDao();
    }

    private final AppUsageSamplingDao appUsageSamplingDao() {
        return DatabaseFactory.INSTANCE.getKeepDatabase().appUsageSamplingDao();
    }

    private final AppUsagesDao appUsagesDao() {
        return DatabaseFactory.INSTANCE.getAppUsagesDatabase().appUsagesDao();
    }

    public static void bakData$default(AppUsagesManager appUsagesManager, String str, Callable callable, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            callable = null;
        }
        if ((i & 4) != 0) {
            function3 = new Function3<String, Long, Long, Long>() {
                public final Long invoke(String str2, long j, long j2) {
                    Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 0>");
                    return Long.valueOf(j);
                }

                @Override
                public Long invoke(String str2, Long l, Long l2) {
                    return invoke(str2, l.longValue(), l2.longValue());
                }
            };
        }
        appUsagesManager.bakData(str, callable, function3);
    }

    private final Flow<ControlMode> getControlModeFlow() {
        return (Flow) controlModeFlow.getValue();
    }

    private final long getHomeNegativeScreenUsedTimeMillis(long start, long end) {
        return TopFragmentTimer.INSTANCE.getTotalUsedTimeMillis("HomeNegativeScreenFragment", start, end);
    }

    private final void initSamplingsCache(boolean force) {
        if (!force) {
            long userId = SessionData.getUserId();
            if (userId <= 0 || preUserId == userId) {
                return;
            } else {
                preUserId = userId;
            }
        }
        synchronized (this) {
            appUsageSamplingsCache.clear();
            if (appUsageSamplingsCache.isEmpty()) {
                List<AppUsageSampling> listQueryDaily = INSTANCE.appUsageSamplingDao().queryDaily(DayUtils.floorToDayStart(System.currentTimeMillis()));
                ArrayList<AppUsageSampling> arrayList = new ArrayList();
                for (Object obj : listQueryDaily) {
                    if (SpecialApp.mapSystemPackageName(((AppUsageSampling) obj).getPackageName()) == null) {
                        arrayList.add(obj);
                    }
                }
                for (AppUsageSampling appUsageSampling : arrayList) {
                    appUsageSamplingsCache.put(appUsageSampling.getId(), appUsageSampling);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    static void initSamplingsCache$default(AppUsagesManager appUsagesManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        appUsagesManager.initSamplingsCache(z);
    }

    private final void onControlModeChanged(ControlMode selectMode) {
        StringBuilder sb = new StringBuilder();
        sb.append("controlMode cur: ");
        sb.append(controlMode.getName());
        sb.append("; new: ");
        sb.append(selectMode != null ? selectMode.getName() : null);
        MyLog.i("[Lc]::", sb.toString());
        if (selectMode != null) {
            synchronized (this) {
                if (controlMode.getModeId() != ControlMode.INSTANCE.getNONE().getModeId()) {
                    previousModeIdMaybeNotNone = controlMode.getModeId();
                }
                if (controlMode.isValidMode()) {
                    TopFragmentTimer.INSTANCE.reset(controlMode);
                }
                controlMode = selectMode;
                controlModeChangeAtTime = System.currentTimeMillis();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final List<AppUsages> queryActualAppUsages(long startTimeMillis, long endTimeMillis) {
        List<AppUsage2> appUsageV2 = PolicyManager.getApplicationPolicyProxy().getAppUsageV2(startTimeMillis, endTimeMillis);
        long jFloorToDayStart = DayUtils.floorToDayStart(startTimeMillis);
        List<AppUsage2> list = appUsageV2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AppUsage2 appUsage2 : list) {
            AppShortcut appShortcut = ApplicationManager.getAppShortcut(appUsage2.getPackageName());
            Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(it.packageName)");
            String str = appUsage2.getPackageName() + '_' + jFloorToDayStart;
            String packageName = appUsage2.getPackageName();
            String versionName = appShortcut.getVersionName();
            long firstInstallTime = appShortcut.getFirstInstallTime();
            long usedTime = appUsage2.getUsedTime();
            long lastTimeUsed = appUsage2.getLastTimeUsed();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new AppUsages(str, packageName, versionName, firstInstallTime, usedTime, 0L, 0L, jFloorToDayStart, jCurrentTimeMillis, lastTimeUsed));
            arrayList = arrayList2;
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    private final synchronized List<AppUsages> samplingDailyAppUsages(boolean immediately, String onTopPackage, Callable<Unit> callback, Function3<? super String, ? super Long, ? super Long, Long> samplingAppOnTopUsedTime) {
        boolean z;
        long j;
        long j2;
        String str;
        List<AppUsages> list;
        long j3;
        long j4;
        List<AppUsages> list2;
        long j5;
        long jCoerceAtLeast;
        long j6;
        long actualUsedTime;
        AppUsages appUsages;
        long j7;
        long j8;
        ArrayList arrayList;
        boolean z2;
        String strValueOf = String.valueOf(controlMode.getModeId());
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jFloorToDayStart = DayUtils.floorToDayStart(jCurrentTimeMillis);
        List<AppUsages> listQueryActualAppUsages = queryActualAppUsages(jFloorToDayStart, 86400000 + jFloorToDayStart);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listQueryActualAppUsages.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AppUsages appUsages2 = (AppUsages) next;
            if (appUsages2.getUsedTime() > 0 || Intrinsics.areEqual(onTopPackage, appUsages2.getPackageName())) {
                arrayList2.add(next);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : mutableList) {
            AppUsages appUsages3 = (AppUsages) obj;
            if (appUsages3.getUsedTime() < 1000 && !Intrinsics.areEqual(onTopPackage, appUsages3.getPackageName())) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        Iterator it2 = arrayList4.iterator();
        long usedTime = 0;
        while (it2.hasNext()) {
            usedTime += ((AppUsages) it2.next()).getUsedTime();
        }
        if (usedTime < 60000) {
            mutableList.removeAll(arrayList4);
        }
        if (historyAppUsages.isEmpty()) {
            for (AppUsages appUsages4 : appUsagesDao().queryDaily(jFloorToDayStart)) {
                historyAppUsages.put(appUsages4.getPackageName(), appUsages4);
            }
            MyLog.i("[Lc]::", "应用使用时长初始化  " + historyAppUsages);
            z = false;
        } else {
            z = true;
        }
        if (onTopPackage != null) {
            List list3 = mutableList;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                z2 = true;
                if (z2) {
                }
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            } else {
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(((AppUsages) it3.next()).getPackageName(), onTopPackage)) {
                        z2 = false;
                        break;
                    }
                }
                z2 = true;
                if (z2) {
                    j = jFloorToDayStart;
                    j2 = jCurrentTimeMillis;
                    str = strValueOf;
                    list = mutableList;
                } else {
                    AppShortcut appShortcut = ApplicationManager.getAppShortcut(onTopPackage);
                    Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(topPkgName)");
                    j = jFloorToDayStart;
                    j2 = jCurrentTimeMillis;
                    str = strValueOf;
                    AppUsages appUsages5 = new AppUsages(onTopPackage + '_' + jFloorToDayStart, onTopPackage, appShortcut.getVersionName(), appShortcut.getFirstInstallTime(), 0L, 0L, 0L, j, j2, j2);
                    list = mutableList;
                    list.add(appUsages5);
                }
                Unit unit3 = Unit.INSTANCE;
                Unit unit22 = Unit.INSTANCE;
            }
        }
        j = jFloorToDayStart;
        j2 = jCurrentTimeMillis;
        str = strValueOf;
        list = mutableList;
        AppUsages appUsages6 = null;
        AppUsages appUsages7 = null;
        for (AppUsages appUsages8 : list) {
            if (Intrinsics.areEqual(appUsages8.getPackageName(), "com.xh.zhitongyunstu")) {
                appUsages6 = appUsages8;
            } else if (Intrinsics.areEqual(appUsages8.getPackageName(), "com.xh.zhitongyunstu.negative.screen.taskrewardstu")) {
                appUsages7 = appUsages8;
            }
            appUsages8.getActualUsedTime();
            appUsages8.setUsedTime(samplingAppOnTopUsedTime.invoke(appUsages8.getPackageName(), Long.valueOf(appUsages8.getUsedTime()), Long.valueOf(appUsages8.getLastTimeUsed())).longValue());
            appUsages8.getUsedTime();
            Unit unit4 = Unit.INSTANCE;
        }
        char c = ' ';
        if (appUsages6 == null || appUsages7 != null) {
            j3 = j;
            j4 = j2;
            if (appUsages6 == null || appUsages7 == null) {
                MyLog.i("[Lc]::negative_screen", '[' + controlMode.getName() + "] 首次采样使用数据！>>> " + appUsages6 + ' ' + appUsages7);
            } else {
                long homeNegativeScreenUsedTimeMillis = getHomeNegativeScreenUsedTimeMillis(j3, j4);
                appUsages7.getUsedTime();
                appUsages6.setUsedTime(appUsages6.getUsedTime() - homeNegativeScreenUsedTimeMillis);
                appUsages7.setUsedTime(appUsages7.getUsedTime() + homeNegativeScreenUsedTimeMillis);
            }
        } else {
            j3 = j;
            j4 = j2;
            long homeNegativeScreenUsedTimeMillis2 = getHomeNegativeScreenUsedTimeMillis(j3, j4);
            appUsages6.setUsedTime(appUsages6.getUsedTime() - homeNegativeScreenUsedTimeMillis2);
            list.add(new AppUsages("com.xh.zhitongyunstu.negative.screen.taskrewardstu_" + j3, "com.xh.zhitongyunstu.negative.screen.taskrewardstu", "", appUsages6.getInstallTime(), homeNegativeScreenUsedTimeMillis2, 0L, 0L, j3, j4, appUsages6.getLastTimeUsed()));
            Unit unit5 = Unit.INSTANCE;
        }
        ArrayList arrayList5 = new ArrayList();
        for (AppUsages appUsages9 : list) {
            AppUsages appUsagesQueryAppUsages = historyAppUsages.get(appUsages9.getPackageName());
            if (z) {
                if (appUsagesQueryAppUsages == null) {
                    appUsagesQueryAppUsages = INSTANCE.appUsagesDao().queryAppUsages(appUsages9.getId());
                } else if (!(appUsagesQueryAppUsages.getDayStart() == j3)) {
                }
            }
            if ((appUsagesQueryAppUsages == null || appUsagesQueryAppUsages.getInstallTime() != appUsages9.getInstallTime()) && appUsages9.getActualUsedTime() > System.currentTimeMillis() - appUsages9.getInstallTime()) {
                MyLog.e("[Lc]::Error", "检测到异常的使用时长，系统读到了安装前的使用时长 now=" + System.currentTimeMillis() + c + str + ": new=" + appUsages9 + " old=" + appUsagesQueryAppUsages);
            }
            AppUsages appUsages10 = appUsagesQueryAppUsages;
            if (appUsages10 == null) {
                AppUsages appUsages11 = appUsagesQueryAppUsages;
                j5 = 0;
                jCoerceAtLeast = RangesKt.coerceAtLeast(appUsages9.getActualUsedTime() - (appUsages11 == null ? appUsages11.getActualUsedTime() : 0L), 0L);
                if (jCoerceAtLeast > 600000) {
                    MyLog.e("[Lc]::Error", "前台应用使用时长采样_异常: " + appUsages9.getId() + '_' + str + " new=" + appUsages9 + " old=" + appUsagesQueryAppUsages);
                    j5 = 0;
                }
                if (jCoerceAtLeast >= j5) {
                    MyLog.e("[Lc]::Error", "前台应用使用时长采样_异常: " + appUsages9.getId() + '_' + str + " new=" + appUsages9 + " old=" + appUsagesQueryAppUsages + " usedTime: " + jCoerceAtLeast);
                } else {
                    if (jCoerceAtLeast != j5) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("前台应用使用时长采样: ");
                        sb.append(appUsages9.getId());
                        sb.append('_');
                        sb.append(str);
                        sb.append(" old:");
                        AppUsages appUsages12 = appUsagesQueryAppUsages;
                        if (appUsages12 != null) {
                            j6 = j3;
                            actualUsedTime = appUsages12.getActualUsedTime();
                        } else {
                            j6 = j3;
                            actualUsedTime = 0;
                        }
                        sb.append(actualUsedTime);
                        sb.append("--(used:");
                        sb.append(jCoerceAtLeast);
                        sb.append("/about[");
                        sb.append(jCoerceAtLeast / 1000);
                        sb.append("]s)-->new:");
                        sb.append(appUsages9.getActualUsedTime());
                        MyLog.i("[Lc]::", sb.toString());
                        appUsages = appUsages9;
                        j7 = j6;
                        j8 = j4;
                        arrayList = arrayList5;
                        arrayList.add(new AppUsageSampling(appUsages9.getId() + '_' + str, appUsages9.getPackageName(), appUsages9.getVersionName(), str, jCoerceAtLeast, 0L, 0L, j7, j8));
                    }
                    Unit unit6 = Unit.INSTANCE;
                    historyAppUsages.put(appUsages.getPackageName(), appUsages);
                    arrayList5 = arrayList;
                    j3 = j7;
                    j4 = j8;
                }
                appUsages = appUsages9;
                j7 = j3;
                j8 = j4;
                arrayList = arrayList5;
                Unit unit62 = Unit.INSTANCE;
                historyAppUsages.put(appUsages.getPackageName(), appUsages);
                arrayList5 = arrayList;
                j3 = j7;
                j4 = j8;
            } else {
                if (INSTANCE.needAccumulationUsedTime()) {
                    if (appUsages10.getInstallTime() != appUsages9.getInstallTime()) {
                        appUsages9.setPreUsedTime(appUsages10.getUsedTime() + appUsages10.getPreUsedTime());
                        appUsages9.setPreInstallTime(appUsages10.getInstallTime());
                    } else {
                        appUsages9.setPreUsedTime(appUsages10.getPreUsedTime());
                        appUsages9.setPreInstallTime(appUsages10.getPreInstallTime());
                    }
                }
                if (appUsages10.getActualUsedTime() <= appUsages9.getActualUsedTime()) {
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                    AppUsages appUsages112 = appUsagesQueryAppUsages;
                    j5 = 0;
                    jCoerceAtLeast = RangesKt.coerceAtLeast(appUsages9.getActualUsedTime() - (appUsages112 == null ? appUsages112.getActualUsedTime() : 0L), 0L);
                    if (jCoerceAtLeast > 600000) {
                    }
                    if (jCoerceAtLeast >= j5) {
                    }
                    appUsages = appUsages9;
                    j7 = j3;
                    j8 = j4;
                    arrayList = arrayList5;
                    Unit unit622 = Unit.INSTANCE;
                    historyAppUsages.put(appUsages.getPackageName(), appUsages);
                    arrayList5 = arrayList;
                    j3 = j7;
                    j4 = j8;
                } else if (appUsages10.getActualUsedTime() - appUsages9.getActualUsedTime() > 1000) {
                    long actualUsedTime2 = appUsages9.getActualUsedTime() - appUsages10.getActualUsedTime();
                    MyLog.e("[Lc]::Error", "前台应用使用时长采样_异常: " + appUsages9.getId() + '_' + str + " old:" + appUsages10.getActualUsedTime() + "--(used:" + actualUsedTime2 + "/about[" + (actualUsedTime2 / 1000) + "]s)-->new:" + appUsages9.getActualUsedTime());
                }
            }
            c = ' ';
        }
        long j9 = j3;
        ArrayList arrayList6 = arrayList5;
        Collection<AppUsages> collectionValues = historyAppUsages.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "historyAppUsages.values");
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (((AppUsages) obj2).getDayStart() == j9) {
                arrayList7.add(obj2);
            }
        }
        list2 = CollectionsKt.toList(arrayList7);
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass7(list2, arrayList6, callback, immediately, null), 3, null);
        return list2;
    }

    static List samplingDailyAppUsages$default(AppUsagesManager appUsagesManager, boolean z, String str, Callable callable, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return appUsagesManager.samplingDailyAppUsages(z, str, callable, function3);
    }

    public final void bakData(String onTopPackage, Callable<Unit> callback, Function3<? super String, ? super Long, ? super Long, Long> samplingAppOnTopUsedTime) {
        Intrinsics.checkNotNullParameter(samplingAppOnTopUsedTime, "samplingAppOnTopUsedTime");
        if (ClientConfig.INSTANCE.isStudentClient()) {
            samplingDailyAppUsages(false, onTopPackage, callback, samplingAppOnTopUsedTime);
        }
    }

    public final Object getAppHistory(String str, Continuation<? super AppHistory> continuation) {
        AppHistory appHistory = appHistoryCache.get(str);
        return appHistory == null ? BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new AnonymousClass2(str, null), continuation) : appHistory;
    }

    public final Channel<Unit> getAppUsagesSyncChannel() {
        return appUsagesSyncChannel;
    }

    public final long getLastSamplingModeId() {
        return controlMode.isNoneMode() ? previousModeIdMaybeNotNone : controlMode.getModeId();
    }

    public final void monitor() {
        if (ClientConfig.INSTANCE.isStudentClient()) {
            if (ClientConfig.is2C()) {
                ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass1(null));
            } else {
                onControlModeChanged(ControlMode.INSTANCE.getSTU2B_MODE());
            }
            ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass2(null));
            ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass3(null));
            ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass4(null));
        }
    }

    public final boolean needAccumulationUsedTime() {
        return !Intrinsics.areEqual(Build.MODEL, "SM-P200");
    }

    public final List<AppUsages> queryDailyAppUsages(String tag, long startTimeMillis) {
        List<AppUsageSampling> listQueryDaily;
        Intrinsics.checkNotNullParameter(tag, "tag");
        long jFloorToDayStart = DayUtils.floorToDayStart(startTimeMillis);
        if (DayUtils.floorToDayStart(System.currentTimeMillis()) == jFloorToDayStart) {
            initSamplingsCache$default(this, false, 1, null);
            synchronized (this) {
                listQueryDaily = appUsageSamplingsCache.values();
            }
            Intrinsics.checkNotNullExpressionValue(listQueryDaily, "{\n            initSampli…s\n            }\n        }");
        } else {
            listQueryDaily = appUsageSamplingDao().queryDaily(jFloorToDayStart);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQueryDaily) {
            AppUsageSampling appUsageSampling = (AppUsageSampling) obj;
            if (Intrinsics.areEqual(appUsageSampling.getTag(), tag) && appUsageSampling.getUsedTime() > 0 && appUsageSampling.getDayStart() == jFloorToDayStart && !Intrinsics.areEqual(appUsageSampling.getPackageName(), "com.xh.virtual.0")) {
                arrayList.add(obj);
            }
        }
        ArrayList<AppUsageSampling> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (AppUsageSampling appUsageSampling2 : arrayList2) {
            arrayList3.add(new AppUsages(appUsageSampling2.getId(), appUsageSampling2.getPackageName(), appUsageSampling2.getVersionName(), 1L, appUsageSampling2.getUsedTime(), 0L, 0L, appUsageSampling2.getDayStart(), appUsageSampling2.getUpdateAt(), 0L));
        }
        ArrayList arrayList4 = arrayList3;
        MyLog.i("[Lc]::", "queryDailyAppUsages " + tag + ": " + CollectionsKt.joinToString$default(arrayList4, null, null, null, 0, null, null, 63, null));
        return arrayList4;
    }

    public final List<AppUsages> queryUserDailyAppUsages(String tag, long startTimeMillis) {
        List<AppUsageSampling> listQueryDaily;
        Intrinsics.checkNotNullParameter(tag, "tag");
        long jFloorToDayStart = DayUtils.floorToDayStart(startTimeMillis);
        if (DayUtils.floorToDayStart(System.currentTimeMillis()) == jFloorToDayStart) {
            initSamplingsCache$default(this, false, 1, null);
            synchronized (this) {
                listQueryDaily = appUsageSamplingsCache.values();
            }
            Intrinsics.checkNotNullExpressionValue(listQueryDaily, "{\n            initSampli…s\n            }\n        }");
        } else {
            listQueryDaily = appUsageSamplingDao().queryDaily(jFloorToDayStart);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQueryDaily) {
            AppUsageSampling appUsageSampling = (AppUsageSampling) obj;
            if (Intrinsics.areEqual(appUsageSampling.getTag(), tag) && (appUsageSampling.getUsedTime() > 0 || appUsageSampling.getUserUsedTime() > 0) && appUsageSampling.getDayStart() == jFloorToDayStart) {
                arrayList.add(obj);
            }
        }
        ArrayList<AppUsageSampling> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (AppUsageSampling appUsageSampling2 : arrayList2) {
            arrayList3.add(new AppUsages(appUsageSampling2.getId(), appUsageSampling2.getPackageName(), appUsageSampling2.getVersionName(), 1L, Math.max(appUsageSampling2.getUserUsedTime(), appUsageSampling2.getUsedTime()), 0L, 0L, appUsageSampling2.getDayStart(), appUsageSampling2.getUpdateAt(), 0L));
        }
        ArrayList arrayList4 = arrayList3;
        MyLog.i("[Lc]::", "queryUserDailyAppUsages " + tag + ": " + CollectionsKt.joinToString$default(arrayList4, null, null, null, 0, null, null, 63, null));
        return arrayList4;
    }

    public final Object syncModeAppUsage(long j, LongTimeAndNightForbid.ModeDuration modeDuration, Callable<Unit> callable, Continuation<? super Unit> continuation) {
        if (!(j > 0 && DayUtils.floorToDayStart(System.currentTimeMillis()) == DayUtils.floorToDayStart(j))) {
            Unit unitCall = callable == null ? null : callable.call();
            return unitCall == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unitCall : Unit.INSTANCE;
        }
        Channel<Object> channel = appUsageSamplingChannel;
        int committedDuration = modeDuration.getCommittedDuration();
        List<LongTimeAndNightForbid.AppDurations> apps = modeDuration.getApps();
        Intrinsics.checkNotNullExpressionValue(apps, "modeDuration.apps");
        Object objSend = channel.send(new SyncModelAppDurations(committedDuration, apps, modeDuration.getModeId(), 0L, callable, 8, null), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    public final void updateAppHistory(AppHistory appHistory) {
        Intrinsics.checkNotNullParameter(appHistory, "appHistory");
        appHistoryCache.put(appHistory.getPackageName(), appHistory);
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(appHistory, null), 3, null);
    }
}
