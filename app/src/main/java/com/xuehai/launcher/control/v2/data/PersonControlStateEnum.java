package com.xuehai.launcher.control.v2.data;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "", "code", "", "dec", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getDec", "()Ljava/lang/String;", "PERSON_OBEY", "PERSON_OPEN", "PERSON_CLOSE", "PERSON_CLOSE_TEMPORARY", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum PersonControlStateEnum {
    PERSON_OBEY(0, "服从班级管理"),
    PERSON_OPEN(1, "单独启用"),
    PERSON_CLOSE(2, "单独解除"),
    PERSON_CLOSE_TEMPORARY(3, "临时解除");


    public static final Companion INSTANCE = new Companion(null);
    private final int code;
    private final String dec;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000bJ\u0015\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum$Companion;", "", "()V", "getCloseTemporaryTime", "", "forceAll", "", "personDisableUntil", "classDisableUntil", "isCompareNowTime", "", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Z)J", "getEnumByCode", "Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "code", "(Ljava/lang/Integer;)Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static long getCloseTemporaryTime$default(Companion companion, Integer num, Long l, Long l2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.getCloseTemporaryTime(num, l, l2, z);
        }

        @JvmStatic
        public final long getCloseTemporaryTime(Integer forceAll, Long personDisableUntil, Long classDisableUntil, boolean isCompareNowTime) {
            long jLongValue = personDisableUntil != null ? personDisableUntil.longValue() : 0L;
            long jLongValue2 = classDisableUntil != null ? classDisableUntil.longValue() : 0L;
            if (jLongValue <= 0 && jLongValue2 <= 0) {
                return 0L;
            }
            if ((forceAll != null ? forceAll.intValue() : 0) != PersonControlStateEnum.PERSON_OBEY.getCode()) {
                return 0L;
            }
            if (isCompareNowTime) {
                if (jLongValue > System.currentTimeMillis()) {
                    return jLongValue;
                }
                if (jLongValue2 > System.currentTimeMillis()) {
                    return jLongValue2;
                }
                return 0L;
            }
            if (jLongValue <= 0) {
                jLongValue = jLongValue2 > 0 ? jLongValue2 : 0L;
            }
            if (jLongValue <= 0) {
                return 0L;
            }
            return jLongValue;
        }

        public final PersonControlStateEnum getEnumByCode(Integer code) {
            for (PersonControlStateEnum personControlStateEnum : PersonControlStateEnum.values()) {
                int code2 = personControlStateEnum.getCode();
                if (code != null && code2 == code.intValue()) {
                    return personControlStateEnum;
                }
            }
            return PersonControlStateEnum.PERSON_OBEY;
        }
    }

    PersonControlStateEnum(int i, String str) {
        this.code = i;
        this.dec = str;
    }

    @JvmStatic
    public static final long getCloseTemporaryTime(Integer num, Long l, Long l2, boolean z) {
        return INSTANCE.getCloseTemporaryTime(num, l, l2, z);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDec() {
        return this.dec;
    }
}
