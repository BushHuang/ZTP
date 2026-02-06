package com.xh.module.taskrewardstu.modules.quality;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "", "value", "", "typeName", "", "unitEnum", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskUnitEnum;", "(Ljava/lang/String;IILjava/lang/String;Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskUnitEnum;)V", "getTypeName", "()Ljava/lang/String;", "getUnitEnum", "()Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskUnitEnum;", "getValue", "()I", "TASK_GU_WEN_TONG", "TASK_HAN_ZI_TING_XIE", "TASK_GU_SHI_TONG", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum QualityTaskTypeEnum {
    TASK_GU_WEN_TONG(1, "古文通", QualityTaskUnitEnum.UNIT_ARTICLES),
    TASK_HAN_ZI_TING_XIE(2, "汉字听写", QualityTaskUnitEnum.UNIT_PART),
    TASK_GU_SHI_TONG(3, "古诗通", QualityTaskUnitEnum.UNIT_SHOU);


    public static final Companion INSTANCE = new Companion(null);
    private final String typeName;
    private final QualityTaskUnitEnum unitEnum;
    private final int value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum$Companion;", "", "()V", "valuesOf", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "value", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final QualityTaskTypeEnum valuesOf(int value) {
            return value == QualityTaskTypeEnum.TASK_GU_WEN_TONG.getValue() ? QualityTaskTypeEnum.TASK_GU_WEN_TONG : value == QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE.getValue() ? QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE : value == QualityTaskTypeEnum.TASK_GU_SHI_TONG.getValue() ? QualityTaskTypeEnum.TASK_GU_SHI_TONG : QualityTaskTypeEnum.TASK_GU_WEN_TONG;
        }
    }

    QualityTaskTypeEnum(int i, String str, QualityTaskUnitEnum qualityTaskUnitEnum) {
        this.value = i;
        this.typeName = str;
        this.unitEnum = qualityTaskUnitEnum;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final QualityTaskUnitEnum getUnitEnum() {
        return this.unitEnum;
    }

    public final int getValue() {
        return this.value;
    }
}
