package com.xh.module.taskrewardstu.modules.quality;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskUnitEnum;", "", "value", "", "unitName", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getUnitName", "()Ljava/lang/String;", "getValue", "()I", "UNIT_ARTICLES", "UNIT_SECOND", "UNIT_WORD", "UNIT_MINUTE", "UNIT_PART", "UNIT_SHOU", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum QualityTaskUnitEnum {
    UNIT_ARTICLES(1, "篇"),
    UNIT_SECOND(2, "秒"),
    UNIT_WORD(3, "词"),
    UNIT_MINUTE(4, "分"),
    UNIT_PART(5, "局"),
    UNIT_SHOU(6, "首");


    public static final Companion INSTANCE = new Companion(null);
    private final String unitName;
    private final int value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskUnitEnum$Companion;", "", "()V", "valuesOf", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskUnitEnum;", "value", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final QualityTaskUnitEnum valuesOf(int value) {
            return value == QualityTaskUnitEnum.UNIT_ARTICLES.getValue() ? QualityTaskUnitEnum.UNIT_ARTICLES : value == QualityTaskUnitEnum.UNIT_SECOND.getValue() ? QualityTaskUnitEnum.UNIT_SECOND : value == QualityTaskUnitEnum.UNIT_WORD.getValue() ? QualityTaskUnitEnum.UNIT_WORD : value == QualityTaskUnitEnum.UNIT_MINUTE.getValue() ? QualityTaskUnitEnum.UNIT_MINUTE : value == QualityTaskUnitEnum.UNIT_PART.getValue() ? QualityTaskUnitEnum.UNIT_PART : value == QualityTaskUnitEnum.UNIT_SHOU.getValue() ? QualityTaskUnitEnum.UNIT_SHOU : QualityTaskUnitEnum.UNIT_ARTICLES;
        }
    }

    QualityTaskUnitEnum(int i, String str) {
        this.value = i;
        this.unitName = str;
    }

    public final String getUnitName() {
        return this.unitName;
    }

    public final int getValue() {
        return this.value;
    }
}
