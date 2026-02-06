package com.xuehai.launcher.data.spring;

import com.xuehai.launcher.data.cache.R;
import com.xuehai.launcher.data.util.DayUtils;
import com.zaze.utils.date.DateUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001#B7\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/data/spring/SpringLabel;", "", "year", "", "month", "day", "bg", "luna", "", "(Ljava/lang/String;IIIIILjava/lang/String;)V", "getBg", "()I", "getDay", "getLuna", "()Ljava/lang/String;", "getMonth", "getYear", "dayStart", "", "SPRING_2023_1_21", "SPRING_2023_1_22", "SPRING_2023_1_23", "SPRING_2023_1_24", "SPRING_2023_1_25", "SPRING_2023_1_26", "SPRING_2023_1_27", "SPRING_2023_1_28", "SPRING_2023_1_29", "SPRING_2023_1_30", "SPRING_2023_1_31", "SPRING_2023_2_1", "SPRING_2023_2_2", "SPRING_2023_2_3", "SPRING_2023_2_4", "SPRING_2023_2_5", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum SpringLabel {
    SPRING_2023_1_21(2023, 1, 21, R.drawable.bg_spring_label_0121, "除夕"),
    SPRING_2023_1_22(2023, 1, 22, R.drawable.bg_spring_label_0122, "春节"),
    SPRING_2023_1_23(2023, 1, 23, R.drawable.bg_spring_label_0123, "正月初二"),
    SPRING_2023_1_24(2023, 1, 24, R.drawable.bg_spring_label_0124, "正月初三"),
    SPRING_2023_1_25(2023, 1, 25, R.drawable.bg_spring_label_0125, "正月初四"),
    SPRING_2023_1_26(2023, 1, 26, R.drawable.bg_spring_label_0126, "正月初五"),
    SPRING_2023_1_27(2023, 1, 27, R.drawable.bg_spring_label_0127, "正月初六"),
    SPRING_2023_1_28(2023, 1, 28, R.drawable.bg_spring_label_0128, "正月初七"),
    SPRING_2023_1_29(2023, 1, 29, R.drawable.bg_spring_label_0129, "正月初八"),
    SPRING_2023_1_30(2023, 1, 30, R.drawable.bg_spring_label_0130, "正月初九"),
    SPRING_2023_1_31(2023, 1, 31, R.drawable.bg_spring_label_0131, "正月初十"),
    SPRING_2023_2_1(2023, 2, 1, R.drawable.bg_spring_label_0201, "正月十一"),
    SPRING_2023_2_2(2023, 2, 2, R.drawable.bg_spring_label_0202, "正月十二"),
    SPRING_2023_2_3(2023, 2, 3, R.drawable.bg_spring_label_0203, "正月十三"),
    SPRING_2023_2_4(2023, 2, 4, R.drawable.bg_spring_label_0204, "正月十四"),
    SPRING_2023_2_5(2023, 2, 5, R.drawable.bg_spring_label_0205, "元宵节");

    private final int bg;
    private final int day;
    private final String luna;
    private final int month;
    private final int year;

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<Map<Long, SpringLabel>> springMaps$delegate = LazyKt.lazy(new Function0<Map<Long, ? extends SpringLabel>>() {
        @Override
        public final Map<Long, ? extends SpringLabel> invoke() {
            SpringLabel[] springLabelArrValues = SpringLabel.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(springLabelArrValues.length), 16));
            for (SpringLabel springLabel : springLabelArrValues) {
                linkedHashMap.put(Long.valueOf(springLabel.dayStart()), springLabel);
            }
            return linkedHashMap;
        }
    });

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u0005R'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/data/spring/SpringLabel$Companion;", "", "()V", "springMaps", "", "", "Lcom/xuehai/launcher/data/spring/SpringLabel;", "getSpringMaps", "()Ljava/util/Map;", "springMaps$delegate", "Lkotlin/Lazy;", "getSpringLabel", "timeMillis", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static SpringLabel getSpringLabel$default(Companion companion, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = System.currentTimeMillis();
            }
            return companion.getSpringLabel(j);
        }

        private final Map<Long, SpringLabel> getSpringMaps() {
            return (Map) SpringLabel.springMaps$delegate.getValue();
        }

        public final SpringLabel getSpringLabel(long timeMillis) {
            long dayStart = DateUtil.getDayStart(timeMillis);
            if (dayStart < SpringLabel.SPRING_2023_1_21.dayStart() || dayStart > SpringLabel.SPRING_2023_2_5.dayStart()) {
                return null;
            }
            return getSpringMaps().get(Long.valueOf(dayStart));
        }
    }

    SpringLabel(int i, int i2, int i3, int i4, String str) {
        this.year = i;
        this.month = i2;
        this.day = i3;
        this.bg = i4;
        this.luna = str;
    }

    public final long dayStart() {
        return DayUtils.getDayStart$default(this.year, this.month, this.day, 0, null, 24, null);
    }

    public final int getBg() {
        return this.bg;
    }

    public final int getDay() {
        return this.day;
    }

    public final String getLuna() {
        return this.luna;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }
}
