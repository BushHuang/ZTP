package com.xuehai.launcher.common.constants;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00072\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/common/constants/AutoLogActionStepState;", "", "value", "", "(I)V", "getValue", "()I", "Companion", "CopyLogFile", "DefaultState", "ReceiverUploadState", "UploadLogFile", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$ReceiverUploadState;", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$DefaultState;", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$CopyLogFile;", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$UploadLogFile;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AutoLogActionStepState {

    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$Companion;", "", "()V", "valueOf", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState;", "value", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AutoLogActionStepState valueOf(int value) {
            return value == ReceiverUploadState.INSTANCE.getValue() ? ReceiverUploadState.INSTANCE : value == CopyLogFile.INSTANCE.getValue() ? CopyLogFile.INSTANCE : value == UploadLogFile.INSTANCE.getValue() ? UploadLogFile.INSTANCE : DefaultState.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$CopyLogFile;", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CopyLogFile extends AutoLogActionStepState {
        public static final CopyLogFile INSTANCE = new CopyLogFile();

        private CopyLogFile() {
            super(1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$DefaultState;", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultState extends AutoLogActionStepState {
        public static final DefaultState INSTANCE = new DefaultState();

        private DefaultState() {
            super(0, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$ReceiverUploadState;", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ReceiverUploadState extends AutoLogActionStepState {
        public static final ReceiverUploadState INSTANCE = new ReceiverUploadState();

        private ReceiverUploadState() {
            super(-999, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/common/constants/AutoLogActionStepState$UploadLogFile;", "Lcom/xuehai/launcher/common/constants/AutoLogActionStepState;", "()V", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UploadLogFile extends AutoLogActionStepState {
        public static final UploadLogFile INSTANCE = new UploadLogFile();

        private UploadLogFile() {
            super(2, null);
        }
    }

    private AutoLogActionStepState(int i) {
        this.value = i;
    }

    public AutoLogActionStepState(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    @JvmStatic
    public static final AutoLogActionStepState valueOf(int i) {
        return INSTANCE.valueOf(i);
    }

    public final int getValue() {
        return this.value;
    }
}
