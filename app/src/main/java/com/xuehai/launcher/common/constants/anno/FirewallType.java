package com.xuehai.launcher.common.constants.anno;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/constants/anno/FirewallType;", "", "type", "", "(I)V", "getType", "()I", "AppInterfaceLevel", "AppLevel", "Lcom/xuehai/launcher/common/constants/anno/FirewallType$AppLevel;", "Lcom/xuehai/launcher/common/constants/anno/FirewallType$AppInterfaceLevel;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class FirewallType {
    private final int type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/anno/FirewallType$AppInterfaceLevel;", "Lcom/xuehai/launcher/common/constants/anno/FirewallType;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AppInterfaceLevel extends FirewallType {
        public static final AppInterfaceLevel INSTANCE = new AppInterfaceLevel();

        private AppInterfaceLevel() {
            super(2, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/anno/FirewallType$AppLevel;", "Lcom/xuehai/launcher/common/constants/anno/FirewallType;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AppLevel extends FirewallType {
        public static final AppLevel INSTANCE = new AppLevel();

        private AppLevel() {
            super(1, null);
        }
    }

    private FirewallType(int i) {
        this.type = i;
    }

    public FirewallType(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public final int getType() {
        return this.type;
    }
}
