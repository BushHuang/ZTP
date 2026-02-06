package com.xuehai.launcher.control.v2.data;

import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.common.data.entity.CurfewTime;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.data.util.DayUtils;
import com.zaze.utils.date.DateUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 *2\u00020\u0001:\u0003*+,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010)\u001a\u00020$H\u0016R\u001c\u0010\u0003\u001a\u00020\u00048FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "", "()V", "controlStatus", "Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "getControlStatus", "()Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "setControlStatus", "(Lcom/xuehai/launcher/control/v2/data/ControlStatus;)V", "dayRanges", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$DayRange;", "Lkotlin/collections/ArrayList;", "getDayRanges", "()Ljava/util/ArrayList;", "setDayRanges", "(Ljava/util/ArrayList;)V", "disableUntil", "", "getDisableUntil", "()J", "setDisableUntil", "(J)V", "hideDetail", "", "getHideDetail", "()Z", "setHideDetail", "(Z)V", "holidayAutoCancel", "getHolidayAutoCancel", "setHolidayAutoCancel", "personDisableUntil", "getPersonDisableUntil", "setPersonDisableUntil", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "toString", "Companion", "DayRange", "TimeRange", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlTimeEntity {

    public static final Companion INSTANCE = new Companion(null);
    private ControlStatus controlStatus = ControlStatus.CLOSE_CONTROL;
    private ArrayList<DayRange> dayRanges = new ArrayList<>();
    private long disableUntil;
    private boolean hideDetail;
    private boolean holidayAutoCancel;
    private long personDisableUntil;
    private String title;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$Companion;", "", "()V", "formatStatus", "Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "status", "", "disableUntil", "", "personDisableUntil", "obtain", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "detailDTO", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$DetailDTO;", "classCurfew", "Lcom/xuehai/launcher/common/data/entity/CurfewTime$ClassCurfew;", "curfew", "Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final ControlStatus formatStatus(int status, long disableUntil, long personDisableUntil) {
            return PersonControlStateEnum.Companion.getCloseTemporaryTime$default(PersonControlStateEnum.INSTANCE, 0, Long.valueOf(personDisableUntil), Long.valueOf(disableUntil), false, 8, null) > 0 ? ControlStatus.PAUSE_CONTROL : ControlStatus.INSTANCE.obtain(status);
        }

        public final ControlTimeEntity obtain(AppDetailBean.DetailDTO detailDTO) {
            long jLongValue;
            Intrinsics.checkNotNullParameter(detailDTO, "detailDTO");
            ControlTimeEntity controlTimeEntity = new ControlTimeEntity();
            controlTimeEntity.setTitle(detailDTO.getClassName());
            Long disableUntil = detailDTO.getDisableUntil();
            if (disableUntil == null) {
                jLongValue = 0;
            } else {
                Intrinsics.checkNotNullExpressionValue(disableUntil, "detailDTO.disableUntil ?: 0");
                jLongValue = disableUntil.longValue();
            }
            controlTimeEntity.setDisableUntil(jLongValue);
            controlTimeEntity.setPersonDisableUntil(detailDTO.getPersonDisableUntil());
            controlTimeEntity.setControlStatus(ControlTimeEntity.INSTANCE.formatStatus(detailDTO.getStatus(), controlTimeEntity.getDisableUntil(), controlTimeEntity.getPersonDisableUntil()));
            List<AppDetailBean.Configs> configs = detailDTO.getConfigs();
            if (configs != null) {
                Intrinsics.checkNotNullExpressionValue(configs, "configs");
                ArrayList<DayRange> dayRanges = controlTimeEntity.getDayRanges();
                for (AppDetailBean.Configs configs2 : configs) {
                    DayRange.Companion companion = DayRange.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(configs2, "configs");
                    dayRanges.add(companion.obtain(configs2));
                }
            }
            controlTimeEntity.setHolidayAutoCancel(detailDTO.isHolidayAutoCancel());
            return controlTimeEntity;
        }

        public final ControlTimeEntity obtain(CurfewTime.ClassCurfew classCurfew) {
            Intrinsics.checkNotNullParameter(classCurfew, "classCurfew");
            ControlTimeEntity controlTimeEntityObtain = obtain(classCurfew.getCurfew());
            controlTimeEntityObtain.setTitle(classCurfew.getClassName());
            return controlTimeEntityObtain;
        }

        public final ControlTimeEntity obtain(CurfewTime.Curfew curfew) {
            Intrinsics.checkNotNullParameter(curfew, "curfew");
            ControlTimeEntity controlTimeEntity = new ControlTimeEntity();
            controlTimeEntity.setDisableUntil(curfew.getDisableUntil());
            controlTimeEntity.setPersonDisableUntil(curfew.getPersonDisableUntil());
            controlTimeEntity.setControlStatus(ControlTimeEntity.INSTANCE.formatStatus(curfew.getStatus(), controlTimeEntity.getDisableUntil(), controlTimeEntity.getPersonDisableUntil()));
            ArrayList<DayRange> dayRanges = controlTimeEntity.getDayRanges();
            DayRange dayRange = new DayRange();
            dayRange.getTimeRanges().add(new TimeRange(curfew.getBeginTime(), curfew.getEndTime()));
            dayRanges.add(dayRange);
            return controlTimeEntity;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$DayRange;", "", "()V", "daysOfWeek", "", "", "getDaysOfWeek", "()Ljava/util/List;", "setDaysOfWeek", "(Ljava/util/List;)V", "timeRanges", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$TimeRange;", "Lkotlin/collections/ArrayList;", "getTimeRanges", "()Ljava/util/ArrayList;", "setTimeRanges", "(Ljava/util/ArrayList;)V", "buildDayStr", "", "days", "dayFormat", "getDayOfWeek", "weekInt", "toString", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DayRange {

        public static final Companion INSTANCE = new Companion(null);
        private static String[] weekTextArray = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        private List<Integer> daysOfWeek;
        private ArrayList<TimeRange> timeRanges = new ArrayList<>();

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$DayRange$Companion;", "", "()V", "weekTextArray", "", "", "[Ljava/lang/String;", "obtain", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$DayRange;", "configs", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Configs;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final DayRange obtain(AppDetailBean.Configs configs) {
                Intrinsics.checkNotNullParameter(configs, "configs");
                DayRange dayRange = new DayRange();
                dayRange.setDaysOfWeek(configs.getDays());
                long jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis());
                List<AppDetailBean.Periods> periods = configs.getPeriods();
                if (periods != null) {
                    ArrayList<TimeRange> timeRanges = dayRange.getTimeRanges();
                    for (AppDetailBean.Periods periods2 : periods) {
                        TimeRange.Companion companion = TimeRange.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(periods2, "it");
                        timeRanges.add(companion.obtain(jFloorToDayStart, periods2));
                    }
                }
                return dayRange;
            }
        }

        private final String buildDayStr(List<Integer> days) {
            List<Integer> list = days;
            if (list == null || list.isEmpty()) {
                return "";
            }
            int size = days.size();
            if (size == 1) {
                return getDayOfWeek(days.get(0).intValue());
            }
            if (size != 2) {
                return getDayOfWeek(days.get(0).intValue()) + (char) 33267 + getDayOfWeek(days.get(days.size() - 1).intValue());
            }
            return getDayOfWeek(days.get(0).intValue()) + (char) 12289 + getDayOfWeek(days.get(days.size() - 1).intValue());
        }

        private final String getDayOfWeek(int weekInt) {
            return weekTextArray[weekInt - 1];
        }

        public final String dayFormat() {
            List<Integer> list = this.daysOfWeek;
            List listSorted = list != null ? CollectionsKt.sorted(list) : null;
            List list2 = listSorted;
            if (list2 == null || list2.isEmpty()) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            int i2 = 1;
            for (Object obj : listSorted) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue - i > 1) {
                    i2++;
                }
                Integer numValueOf = Integer.valueOf(i2);
                Object obj2 = linkedHashMap.get(numValueOf);
                if (obj2 == null) {
                    obj2 = (List) new ArrayList();
                    linkedHashMap.put(numValueOf, obj2);
                }
                ((List) obj2).add(obj);
                i = iIntValue;
            }
            Collection collectionValues = linkedHashMap.values();
            ArrayList<List<Integer>> arrayList = new ArrayList();
            for (Object obj3 : collectionValues) {
                if (!((List) obj3).isEmpty()) {
                    arrayList.add(obj3);
                }
            }
            String string = "";
            for (List<Integer> list3 : arrayList) {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(string.length() > 0 ? (char) 12289 + buildDayStr(list3) : buildDayStr(list3));
                string = sb.toString();
            }
            return string;
        }

        public final List<Integer> getDaysOfWeek() {
            return this.daysOfWeek;
        }

        public final ArrayList<TimeRange> getTimeRanges() {
            return this.timeRanges;
        }

        public final void setDaysOfWeek(List<Integer> list) {
            this.daysOfWeek = list;
        }

        public final void setTimeRanges(ArrayList<TimeRange> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.timeRanges = arrayList;
        }

        public String toString() {
            return "DayRange(daysOfWeek=" + this.daysOfWeek + ", timeRanges=" + this.timeRanges + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$TimeRange;", "", "startTime", "", "endTime", "(JJ)V", "getEndTime", "()J", "getStartTime", "timeFormat", "", "toString", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TimeRange {

        public static final Companion INSTANCE = new Companion(null);
        private final long endTime;
        private final long startTime;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$TimeRange$Companion;", "", "()V", "obtain", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$TimeRange;", "dayTimeMillis", "", "periods", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Periods;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final TimeRange obtain(long dayTimeMillis, AppDetailBean.Periods periods) {
                Intrinsics.checkNotNullParameter(periods, "periods");
                return new TimeRange((periods.getStart() * 60000) + dayTimeMillis, dayTimeMillis + (periods.getEnd() * 60000));
            }
        }

        public TimeRange(long j, long j2) {
            this.startTime = j;
            this.endTime = j2;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final String timeFormat() {
            return DateUtil.timeMillisToString$default(this.startTime, "HH:mm", null, 4, null) + '-' + DateUtil.timeMillisToString$default(this.endTime, "HH:mm", null, 4, null);
        }

        public String toString() {
            return "TimeRange(startTime=" + this.startTime + ", endTime=" + this.endTime + ')';
        }
    }

    public final ControlStatus getControlStatus() {
        return PersonControlStateEnum.Companion.getCloseTemporaryTime$default(PersonControlStateEnum.INSTANCE, 0, Long.valueOf(this.personDisableUntil), Long.valueOf(this.disableUntil), false, 8, null) > 0 ? ControlStatus.PAUSE_CONTROL : this.controlStatus;
    }

    public final ArrayList<DayRange> getDayRanges() {
        return this.dayRanges;
    }

    public final long getDisableUntil() {
        return this.disableUntil;
    }

    public final boolean getHideDetail() {
        return this.hideDetail;
    }

    public final boolean getHolidayAutoCancel() {
        return this.holidayAutoCancel;
    }

    public final long getPersonDisableUntil() {
        return this.personDisableUntil;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setControlStatus(ControlStatus controlStatus) {
        Intrinsics.checkNotNullParameter(controlStatus, "<set-?>");
        this.controlStatus = controlStatus;
    }

    public final void setDayRanges(ArrayList<DayRange> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.dayRanges = arrayList;
    }

    public final void setDisableUntil(long j) {
        this.disableUntil = j;
    }

    public final void setHideDetail(boolean z) {
        this.hideDetail = z;
    }

    public final void setHolidayAutoCancel(boolean z) {
        this.holidayAutoCancel = z;
    }

    public final void setPersonDisableUntil(long j) {
        this.personDisableUntil = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "ControlTimeEntity(title=" + this.title + ", controlStatus=" + getControlStatus() + ", dayRanges=" + this.dayRanges + ", disableUntil=" + this.disableUntil + ')';
    }
}
