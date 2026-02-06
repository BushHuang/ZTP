package com.xh.response.helper;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\nH&J2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0004J,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rH\u0004\u0082\u0001\b\u0019\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel;", "", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "withFilter", "block", "Lkotlin/Function1;", "", "withForEach", "", "EveryDay", "EveryMonth", "EveryWeek", "JustOne", "Null", "TodayModel", "Weekdays", "Weekend", "Lcom/xh/response/helper/CalendarRepeatModel$Null;", "Lcom/xh/response/helper/CalendarRepeatModel$JustOne;", "Lcom/xh/response/helper/CalendarRepeatModel$TodayModel;", "Lcom/xh/response/helper/CalendarRepeatModel$Weekend;", "Lcom/xh/response/helper/CalendarRepeatModel$Weekdays;", "Lcom/xh/response/helper/CalendarRepeatModel$EveryDay;", "Lcom/xh/response/helper/CalendarRepeatModel$EveryWeek;", "Lcom/xh/response/helper/CalendarRepeatModel$EveryMonth;", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class CalendarRepeatModel {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$EveryDay;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class EveryDay extends CalendarRepeatModel {
        public static final EveryDay INSTANCE = new EveryDay();

        private EveryDay() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return withFilter(startTime, endTime, new Function1<LocalDate, Boolean>() {
                @Override
                public final Boolean invoke(LocalDate localDate) {
                    Intrinsics.checkNotNullParameter(localDate, "it");
                    return true;
                }
            });
        }

        @Override
        public String simpleName() {
            return "每天";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$EveryMonth;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class EveryMonth extends CalendarRepeatModel {
        public static final EveryMonth INSTANCE = new EveryMonth();

        private EveryMonth() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(final LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return withFilter(startTime, endTime, new Function1<LocalDate, Boolean>() {
                {
                    super(1);
                }

                @Override
                public final Boolean invoke(LocalDate localDate) {
                    Intrinsics.checkNotNullParameter(localDate, "it");
                    return Boolean.valueOf(localDate.getDayOfMonth() == date.getDayOfMonth());
                }
            });
        }

        @Override
        public String simpleName() {
            return "每月";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$EveryWeek;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class EveryWeek extends CalendarRepeatModel {
        public static final EveryWeek INSTANCE = new EveryWeek();

        private EveryWeek() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(final LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return withFilter(startTime, endTime, new Function1<LocalDate, Boolean>() {
                {
                    super(1);
                }

                @Override
                public final Boolean invoke(LocalDate localDate) {
                    Intrinsics.checkNotNullParameter(localDate, "it");
                    return Boolean.valueOf(localDate.getDayOfWeek() == date.getDayOfWeek());
                }
            });
        }

        @Override
        public String simpleName() {
            return "每周";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$JustOne;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class JustOne extends CalendarRepeatModel {
        public static final JustOne INSTANCE = new JustOne();

        private JustOne() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return CollectionsKt.arrayListOf(date);
        }

        @Override
        public String simpleName() {
            return "不重复";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$Null;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Null extends CalendarRepeatModel {
        public static final Null INSTANCE = new Null();

        private Null() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return CollectionsKt.arrayListOf(date);
        }

        @Override
        public String simpleName() {
            return "";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$TodayModel;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TodayModel extends CalendarRepeatModel {
        public static final TodayModel INSTANCE = new TodayModel();

        private TodayModel() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return CollectionsKt.arrayListOf(LocalDate.now());
        }

        @Override
        public String simpleName() {
            return "今天";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$Weekdays;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Weekdays extends CalendarRepeatModel {
        public static final Weekdays INSTANCE = new Weekdays();

        private Weekdays() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return withFilter(startTime, endTime, new Function1<LocalDate, Boolean>() {
                @Override
                public final Boolean invoke(LocalDate localDate) {
                    Intrinsics.checkNotNullParameter(localDate, "it");
                    return Boolean.valueOf(!CalendarRepeatHelper.INSTANCE.isWeekEnd(localDate));
                }
            });
        }

        @Override
        public String simpleName() {
            return "工作日";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xh/response/helper/CalendarRepeatModel$Weekend;", "Lcom/xh/response/helper/CalendarRepeatModel;", "()V", "getTime", "", "Lorg/joda/time/LocalDate;", "date", "startTime", "endTime", "simpleName", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Weekend extends CalendarRepeatModel {
        public static final Weekend INSTANCE = new Weekend();

        private Weekend() {
            super(null);
        }

        @Override
        public List<LocalDate> getTime(LocalDate date, LocalDate startTime, LocalDate endTime) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return withFilter(startTime, endTime, new Function1<LocalDate, Boolean>() {
                @Override
                public final Boolean invoke(LocalDate localDate) {
                    Intrinsics.checkNotNullParameter(localDate, "it");
                    return Boolean.valueOf(CalendarRepeatHelper.INSTANCE.isWeekEnd(localDate));
                }
            });
        }

        @Override
        public String simpleName() {
            return "周末";
        }
    }

    private CalendarRepeatModel() {
    }

    public CalendarRepeatModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<LocalDate> getTime(LocalDate date, LocalDate startTime, LocalDate endTime);

    public abstract String simpleName();

    protected final List<LocalDate> withFilter(LocalDate startTime, LocalDate endTime, final Function1<? super LocalDate, Boolean> block) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(block, "block");
        final ArrayList arrayList = new ArrayList();
        withForEach(startTime, endTime, new Function1<LocalDate, LocalDate>() {
            {
                super(1);
            }

            @Override
            public final LocalDate invoke(LocalDate localDate) {
                Intrinsics.checkNotNullParameter(localDate, "it");
                if (block.invoke(localDate).booleanValue()) {
                    arrayList.add(localDate);
                }
                LocalDate localDatePlusDays = localDate.plusDays(1);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "it.plusDays(1)");
                return localDatePlusDays;
            }
        });
        return arrayList;
    }

    protected final void withForEach(LocalDate startTime, LocalDate endTime, Function1<? super LocalDate, LocalDate> block) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(block, "block");
        if (endTime.isBefore(startTime)) {
            return;
        }
        do {
            startTime = block.invoke(startTime);
        } while (!startTime.isAfter(endTime));
    }
}
