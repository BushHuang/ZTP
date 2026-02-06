package com.xuehai.launcher.common.constants;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/constants/Desktop;", "", "config", "", "(I)V", "getConfig", "()I", "DefaultDesktop", "StudyDesktop", "Lcom/xuehai/launcher/common/constants/Desktop$DefaultDesktop;", "Lcom/xuehai/launcher/common/constants/Desktop$StudyDesktop;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class Desktop {
    private final int config;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/Desktop$DefaultDesktop;", "Lcom/xuehai/launcher/common/constants/Desktop;", "()V", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultDesktop extends Desktop {
        public DefaultDesktop() {
            super(-1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/Desktop$StudyDesktop;", "Lcom/xuehai/launcher/common/constants/Desktop;", "()V", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class StudyDesktop extends Desktop {
        public StudyDesktop() {
            super(11, null);
        }
    }

    private Desktop(int i) {
        this.config = i;
    }

    public Desktop(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public final int getConfig() {
        return this.config;
    }
}
