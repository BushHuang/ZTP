package com.xuehai.launcher.common.constants;

import com.xuehai.launcher.common.constants.AppLayoutType;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/common/constants/LauncherLayoutType;", "Ljava/io/Serializable;", "layoutType", "", "appLayoutType", "", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "(ILjava/util/List;)V", "getAppLayoutType", "()Ljava/util/List;", "getLayoutType", "()I", "Companion", "Default", "NegativeScreen", "YanXiu", "ZhiZi", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType$NegativeScreen;", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType$Default;", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType$YanXiu;", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType$ZhiZi;", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LauncherLayoutType implements Serializable {

    public static final Companion INSTANCE = new Companion(null);
    private final List<AppLayoutType> appLayoutType;
    private final int layoutType;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/common/constants/LauncherLayoutType$Companion;", "", "()V", "trans", "", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType;", "array", "", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<LauncherLayoutType> trans(int[] array) {
            if (array != null) {
                if (!(array.length == 0)) {
                    HashSet hashSet = new HashSet();
                    int length = array.length;
                    for (int i = 0; i < length; i++) {
                        int i2 = array[i];
                        ZhiZi zhiZi = i2 == Default.INSTANCE.getLayoutType() ? Default.INSTANCE : i2 == YanXiu.INSTANCE.getLayoutType() ? YanXiu.INSTANCE : i2 == ZhiZi.INSTANCE.getLayoutType() ? ZhiZi.INSTANCE : (LauncherLayoutType) null;
                        if (zhiZi != null) {
                            hashSet.add(zhiZi);
                        }
                    }
                    return hashSet;
                }
            }
            return SetsKt.setOf(Default.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/LauncherLayoutType$Default;", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Default extends LauncherLayoutType {
        public static final Default INSTANCE = new Default();

        private Default() {
            super(0, CollectionsKt.listOf(AppLayoutType.Default.INSTANCE), null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/LauncherLayoutType$NegativeScreen;", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class NegativeScreen extends LauncherLayoutType {
        public static final NegativeScreen INSTANCE = new NegativeScreen();

        private NegativeScreen() {
            super(-1, CollectionsKt.listOf((Object[]) new AppLayoutType[]{AppLayoutType.NegativeScreen.INSTANCE, AppLayoutType.Default.INSTANCE}), null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/LauncherLayoutType$YanXiu;", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class YanXiu extends LauncherLayoutType {
        public static final YanXiu INSTANCE = new YanXiu();

        private YanXiu() {
            super(1, CollectionsKt.listOf(AppLayoutType.Default.INSTANCE), null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/LauncherLayoutType$ZhiZi;", "Lcom/xuehai/launcher/common/constants/LauncherLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ZhiZi extends LauncherLayoutType {
        public static final ZhiZi INSTANCE = new ZhiZi();

        private ZhiZi() {
            super(2, CollectionsKt.listOf((Object[]) new AppLayoutType[]{AppLayoutType.General.INSTANCE, AppLayoutType.Personal.INSTANCE}), null);
        }
    }

    private LauncherLayoutType(int i, List<? extends AppLayoutType> list) {
        this.layoutType = i;
        this.appLayoutType = list;
    }

    public LauncherLayoutType(int i, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list);
    }

    public final List<AppLayoutType> getAppLayoutType() {
        return this.appLayoutType;
    }

    public final int getLayoutType() {
        return this.layoutType;
    }
}
