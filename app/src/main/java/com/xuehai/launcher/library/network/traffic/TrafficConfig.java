package com.xuehai.launcher.library.network.traffic;

import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.data.util.DayUtils;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.config.ConfigHelper;
import com.zaze.utils.date.DateUtil;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007J\u0012\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0007J\u0010\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0007J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\nH\u0003J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u000eH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u000eH\u0007J\"\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010 H\u0007J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0014H\u0007J\u0016\u0010#\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007J \u0010$\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010 H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/library/network/traffic/TrafficConfig;", "", "()V", "DAY_TRAFFIC", "", "KEY_BOOT_TIME", "KEY_TRAFFIC_LIST", "NET_TRAFFIC_DAY_DIR", "NET_TRAFFIC_DIR", "latelyTrafficStatsFile", "Lcom/zaze/utils/config/ConfigHelper;", "kotlin.jvm.PlatformType", "getDayConfigs", "", "Ljava/io/File;", "()[Ljava/io/File;", "getDayTrafficList", "", "Lcom/xuehai/launcher/library/network/traffic/NetTrafficStats;", "time", "", "getDayTrafficStatsFile", "getLatelyBootTime", "getLatelyTrafficList", "getTrafficList", "config", "file", "isNeedSaveBury", "", "saveDayTrafficList", "", "list", "", "saveLatelyBootTime", "bootTime", "saveLatelyTrafficList", "saveTrafficList", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TrafficConfig {
    private static final String DAY_TRAFFIC = "DayNetworkTraffic";
    private static final String KEY_BOOT_TIME = "boot_time";
    private static final String KEY_TRAFFIC_LIST = "traffic_list";
    public static final TrafficConfig INSTANCE = new TrafficConfig();
    private static final String NET_TRAFFIC_DIR = FilePath.LOG_DIR + "/netStats";
    private static final String NET_TRAFFIC_DAY_DIR = NET_TRAFFIC_DIR + "/day";
    private static final ConfigHelper latelyTrafficStatsFile = ConfigHelper.newInstance(NET_TRAFFIC_DIR + "/LatelyNetworkTraffic.stats");

    private TrafficConfig() {
    }

    @JvmStatic
    public static final File[] getDayConfigs() {
        return new File(NET_TRAFFIC_DAY_DIR).listFiles();
    }

    @JvmStatic
    public static final List<NetTrafficStats> getDayTrafficList(long time) {
        return getTrafficList(INSTANCE.getDayTrafficStatsFile(time));
    }

    public static List getDayTrafficList$default(long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return getDayTrafficList(j);
    }

    private final ConfigHelper getDayTrafficStatsFile(long time) {
        ConfigHelper configHelperNewInstance = ConfigHelper.newInstance(ZStringUtil.format("%s/%s_%s.stats", NET_TRAFFIC_DAY_DIR, "DayNetworkTraffic", Long.valueOf(DateUtil.getDayEnd(time))));
        Intrinsics.checkNotNullExpressionValue(configHelperNewInstance, "newInstance(ZStringUtil.…ateUtil.getDayEnd(time)))");
        return configHelperNewInstance;
    }

    static ConfigHelper getDayTrafficStatsFile$default(TrafficConfig trafficConfig, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return trafficConfig.getDayTrafficStatsFile(j);
    }

    @JvmStatic
    public static final long getLatelyBootTime() {
        String property = latelyTrafficStatsFile.getProperty("boot_time");
        if (property != null) {
            return Long.parseLong(property);
        }
        return 0L;
    }

    @JvmStatic
    public static final List<NetTrafficStats> getLatelyTrafficList() {
        ConfigHelper configHelper = latelyTrafficStatsFile;
        Intrinsics.checkNotNullExpressionValue(configHelper, "latelyTrafficStatsFile");
        return getTrafficList(configHelper);
    }

    @JvmStatic
    private static final List<NetTrafficStats> getTrafficList(ConfigHelper config) {
        return JsonUtil.parseJsonToList(config.getProperty("traffic_list"), new TypeToken<List<? extends NetTrafficStats>>() {
        }.getType());
    }

    @JvmStatic
    public static final List<NetTrafficStats> getTrafficList(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        ConfigHelper configHelperNewInstance = ConfigHelper.newInstance(file.getAbsolutePath());
        Intrinsics.checkNotNullExpressionValue(configHelperNewInstance, "newInstance(file.absolutePath)");
        return getTrafficList(configHelperNewInstance);
    }

    @JvmStatic
    public static final boolean isNeedSaveBury(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String property = ConfigHelper.newInstance(file.getAbsolutePath()).getProperty("create_time");
        if (DayUtils.floorToDayStart(System.currentTimeMillis()) > (property != null ? Long.parseLong(property) : 0L) && Math.abs(System.currentTimeMillis() - file.lastModified()) >= 1000) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "file.name");
            if (StringsKt.startsWith$default(name, "DayNetworkTraffic", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void saveDayTrafficList(long time, Collection<? extends NetTrafficStats> list) throws Throwable {
        saveTrafficList(INSTANCE.getDayTrafficStatsFile(time), list);
    }

    public static void saveDayTrafficList$default(long j, Collection collection, int i, Object obj) throws Throwable {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        saveDayTrafficList(j, collection);
    }

    @JvmStatic
    public static final void saveLatelyBootTime(long bootTime) throws Throwable {
        latelyTrafficStatsFile.setProperty("boot_time", String.valueOf(bootTime));
    }

    @JvmStatic
    public static final void saveLatelyTrafficList(List<? extends NetTrafficStats> list) throws Throwable {
        Intrinsics.checkNotNullParameter(list, "list");
        ConfigHelper configHelper = latelyTrafficStatsFile;
        Intrinsics.checkNotNullExpressionValue(configHelper, "latelyTrafficStatsFile");
        saveTrafficList(configHelper, list);
    }

    @JvmStatic
    private static final void saveTrafficList(ConfigHelper config, Collection<? extends NetTrafficStats> list) throws Throwable {
        config.setProperty("traffic_list", JsonUtil.objToJson(list));
    }
}
