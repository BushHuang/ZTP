package com.xh.module.taskrewardstu.ext;

import com.xh.response.libcommon.extension.DateExtendKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\u001a\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004\u001a\n\u0010\u000b\u001a\u00020\u0006*\u00020\u0002\u001a\u0010\u0010\u000b\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00040\u0001\u001a\n\u0010\u000b\u001a\u00020\u0006*\u00020\u0004¨\u0006\f"}, d2 = {"formatLocalDates", "", "", "", "Lorg/joda/time/LocalDate;", "formatMillisecondToMonthDay", "", "formatToLocalDates", "isEqualWeek", "", "localDate", "toStringDate", "module_task_reward_stu_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class TimeExtKt {
    public static final List<Long> formatLocalDates(Collection<LocalDate> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((LocalDate) it.next()).toDate().getTime()));
        }
        return arrayList;
    }

    public static final String formatMillisecondToMonthDay(long j) {
        StringBuilder sb = new StringBuilder();
        LocalDate localDate = new LocalDate(j);
        sb.append(localDate.getMonthOfYear());
        sb.append("月");
        sb.append(localDate.getDayOfMonth());
        sb.append("日");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.append(localDate.…h).append(\"日\").toString()");
        return string;
    }

    public static final List<LocalDate> formatToLocalDates(Collection<Long> collection) {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new LocalDate(((Number) it.next()).longValue()));
        }
        return arrayList;
    }

    public static final boolean isEqualWeek(LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(localDate2, "localDate");
        return localDate.getWeekyear() == localDate2.getWeekyear() && localDate.getWeekOfWeekyear() == localDate2.getWeekOfWeekyear();
    }

    public static final String toStringDate(long j) {
        return toStringDate(new LocalDate(j));
    }

    public static final String toStringDate(List<LocalDate> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : CollectionsKt.take(list, 10)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LocalDate localDate = (LocalDate) obj;
            if (i != 0) {
                sb.append("、");
            }
            sb.append(localDate.getMonthOfYear());
            sb.append("月");
            sb.append(localDate.getDayOfMonth());
            sb.append("日");
            if (DateExtendKt.isYesterday(localDate)) {
                sb.append("(昨天)");
            } else if (DateExtendKt.isToday(localDate)) {
                sb.append("(今天)");
            } else if (DateExtendKt.isTomorrow(localDate)) {
                sb.append("(明天)");
            } else if (DateExtendKt.isDayAfterTomorrow(localDate)) {
                sb.append("(后天)");
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    public static final String toStringDate(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        String string = DateExtendKt.isThisYear(localDate) ? localDate.toString("MM月dd日") : localDate.toString("yyyy年MM月dd日");
        if (DateExtendKt.isYesterday(localDate)) {
            string = Intrinsics.stringPlus(string, "（昨天）");
        } else if (DateExtendKt.isToday(localDate)) {
            string = Intrinsics.stringPlus(string, "（今天）");
        } else if (DateExtendKt.isTomorrow(localDate)) {
            string = Intrinsics.stringPlus(string, "（明天）");
        } else if (DateExtendKt.isDayAfterTomorrow(localDate)) {
            string = Intrinsics.stringPlus(string, "（后天）");
        }
        Intrinsics.checkNotNullExpressionValue(string, "dateString");
        return string;
    }
}
