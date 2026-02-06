package com.xuehai.launcher.common.constants;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/common/constants/AppLayoutType;", "", "type", "", "(I)V", "getType", "()I", "Default", "General", "NegativeScreen", "Personal", "SchoolNation", "Lcom/xuehai/launcher/common/constants/AppLayoutType$NegativeScreen;", "Lcom/xuehai/launcher/common/constants/AppLayoutType$Default;", "Lcom/xuehai/launcher/common/constants/AppLayoutType$General;", "Lcom/xuehai/launcher/common/constants/AppLayoutType$Personal;", "Lcom/xuehai/launcher/common/constants/AppLayoutType$SchoolNation;", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AppLayoutType {
    private final int type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AppLayoutType$Default;", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Default extends AppLayoutType {
        public static final Default INSTANCE = new Default();

        private Default() {
            super(-1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AppLayoutType$General;", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class General extends AppLayoutType {
        public static final General INSTANCE = new General();

        private General() {
            super(0, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AppLayoutType$NegativeScreen;", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class NegativeScreen extends AppLayoutType {
        public static final NegativeScreen INSTANCE = new NegativeScreen();

        private NegativeScreen() {
            super(-2, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AppLayoutType$Personal;", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Personal extends AppLayoutType {
        public static final Personal INSTANCE = new Personal();

        private Personal() {
            super(1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AppLayoutType$SchoolNation;", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "()V", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SchoolNation extends AppLayoutType {
        public static final SchoolNation INSTANCE = new SchoolNation();

        private SchoolNation() {
            super(2, null);
        }
    }

    private AppLayoutType(int i) {
        this.type = i;
    }

    public AppLayoutType(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public final int getType() {
        return this.type;
    }
}
