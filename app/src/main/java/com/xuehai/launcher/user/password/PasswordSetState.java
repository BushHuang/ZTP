package com.xuehai.launcher.user.password;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState;", "", "()V", "PasswordDiffError", "PasswordEmpty", "PasswordFormatError", "PasswordMatched", "PasswordNewEqualsOldError", "PasswordOldError", "PasswordShort", "Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordMatched;", "Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordDiffError;", "Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordFormatError;", "Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordOldError;", "Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordNewEqualsOldError;", "Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordEmpty;", "Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordShort;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class PasswordSetState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordDiffError;", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "()V", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PasswordDiffError extends PasswordSetState {
        public static final PasswordDiffError INSTANCE = new PasswordDiffError();

        private PasswordDiffError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordEmpty;", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "()V", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PasswordEmpty extends PasswordSetState {
        public static final PasswordEmpty INSTANCE = new PasswordEmpty();

        private PasswordEmpty() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordFormatError;", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "()V", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PasswordFormatError extends PasswordSetState {
        public static final PasswordFormatError INSTANCE = new PasswordFormatError();

        private PasswordFormatError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordMatched;", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "()V", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PasswordMatched extends PasswordSetState {
        public static final PasswordMatched INSTANCE = new PasswordMatched();

        private PasswordMatched() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordNewEqualsOldError;", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "()V", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PasswordNewEqualsOldError extends PasswordSetState {
        public static final PasswordNewEqualsOldError INSTANCE = new PasswordNewEqualsOldError();

        private PasswordNewEqualsOldError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordOldError;", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "()V", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PasswordOldError extends PasswordSetState {
        public static final PasswordOldError INSTANCE = new PasswordOldError();

        private PasswordOldError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetState$PasswordShort;", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "()V", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PasswordShort extends PasswordSetState {
        public static final PasswordShort INSTANCE = new PasswordShort();

        private PasswordShort() {
            super(null);
        }
    }

    private PasswordSetState() {
    }

    public PasswordSetState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
