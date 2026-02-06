package com.xuehai.launcher.component.receiver;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/component/receiver/ScreenState;", "", "()V", "ScreenOff", "ScreenOn", "UserPresent", "Lcom/xuehai/launcher/component/receiver/ScreenState$ScreenOff;", "Lcom/xuehai/launcher/component/receiver/ScreenState$ScreenOn;", "Lcom/xuehai/launcher/component/receiver/ScreenState$UserPresent;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/component/receiver/ScreenState$ScreenOff;", "Lcom/xuehai/launcher/component/receiver/ScreenState;", "()V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ScreenOff extends ScreenState {
        public static final ScreenOff INSTANCE = new ScreenOff();

        private ScreenOff() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/component/receiver/ScreenState$ScreenOn;", "Lcom/xuehai/launcher/component/receiver/ScreenState;", "()V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ScreenOn extends ScreenState {
        public static final ScreenOn INSTANCE = new ScreenOn();

        private ScreenOn() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/component/receiver/ScreenState$UserPresent;", "Lcom/xuehai/launcher/component/receiver/ScreenState;", "()V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UserPresent extends ScreenState {
        public static final UserPresent INSTANCE = new UserPresent();

        private UserPresent() {
            super(null);
        }
    }

    private ScreenState() {
    }

    public ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
