package com.xuehai.launcher.common.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\n\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject;", "", "()V", "AutoLogReportingEvent", "CountDownSwitchEvent", "CountDownUpdateEvent", "RefreshControlMode", "RefreshPageData", "RefreshSceneControl", "RefreshStudyDeskBg", "RefreshTheme", "RefreshTimeControl", "WifiConnectedEvent", "Lcom/xuehai/launcher/common/event/EventObject$RefreshPageData;", "Lcom/xuehai/launcher/common/event/EventObject$RefreshTimeControl;", "Lcom/xuehai/launcher/common/event/EventObject$RefreshControlMode;", "Lcom/xuehai/launcher/common/event/EventObject$RefreshSceneControl;", "Lcom/xuehai/launcher/common/event/EventObject$RefreshTheme;", "Lcom/xuehai/launcher/common/event/EventObject$RefreshStudyDeskBg;", "Lcom/xuehai/launcher/common/event/EventObject$CountDownUpdateEvent;", "Lcom/xuehai/launcher/common/event/EventObject$CountDownSwitchEvent;", "Lcom/xuehai/launcher/common/event/EventObject$AutoLogReportingEvent;", "Lcom/xuehai/launcher/common/event/EventObject$WifiConnectedEvent;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class EventObject {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$AutoLogReportingEvent;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AutoLogReportingEvent extends EventObject {
        public static final AutoLogReportingEvent INSTANCE = new AutoLogReportingEvent();

        private AutoLogReportingEvent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$CountDownSwitchEvent;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CountDownSwitchEvent extends EventObject {
        public static final CountDownSwitchEvent INSTANCE = new CountDownSwitchEvent();

        private CountDownSwitchEvent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$CountDownUpdateEvent;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CountDownUpdateEvent extends EventObject {
        public static final CountDownUpdateEvent INSTANCE = new CountDownUpdateEvent();

        private CountDownUpdateEvent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$RefreshControlMode;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RefreshControlMode extends EventObject {
        public static final RefreshControlMode INSTANCE = new RefreshControlMode();

        private RefreshControlMode() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$RefreshPageData;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RefreshPageData extends EventObject {
        public static final RefreshPageData INSTANCE = new RefreshPageData();

        private RefreshPageData() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$RefreshSceneControl;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RefreshSceneControl extends EventObject {
        public static final RefreshSceneControl INSTANCE = new RefreshSceneControl();

        private RefreshSceneControl() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$RefreshStudyDeskBg;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RefreshStudyDeskBg extends EventObject {
        public static final RefreshStudyDeskBg INSTANCE = new RefreshStudyDeskBg();

        private RefreshStudyDeskBg() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$RefreshTheme;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RefreshTheme extends EventObject {
        public static final RefreshTheme INSTANCE = new RefreshTheme();

        private RefreshTheme() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$RefreshTimeControl;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RefreshTimeControl extends EventObject {
        public static final RefreshTimeControl INSTANCE = new RefreshTimeControl();

        private RefreshTimeControl() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/event/EventObject$WifiConnectedEvent;", "Lcom/xuehai/launcher/common/event/EventObject;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class WifiConnectedEvent extends EventObject {
        public static final WifiConnectedEvent INSTANCE = new WifiConnectedEvent();

        private WifiConnectedEvent() {
            super(null);
        }
    }

    private EventObject() {
    }

    public EventObject(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
