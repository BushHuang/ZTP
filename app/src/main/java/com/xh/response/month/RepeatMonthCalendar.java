package com.xh.response.month;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.necer.calendar.MonthCalendar;
import com.necer.enumeration.CheckModel;
import com.necer.painter.CalendarPainter;
import com.necer.utils.CalendarUtil;
import com.xh.response.helper.CalendarRepeatHelper;
import com.xh.response.helper.CalendarRepeatModel;
import com.xh.response.painter.CalendarRepeatPainter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\bJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\bJ\u0014\u0010\u0017\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014J\u0010\u0010\u0019\u001a\u00020\n2\b\b\u0001\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\nH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xh/response/month/RepeatMonthCalendar;", "Lcom/necer/calendar/MonthCalendar;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "modelData", "Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;", "changeRepeatModel", "", "model", "Lcom/xh/response/helper/CalendarRepeatModel;", "changeSelectDate", "date", "Lorg/joda/time/LocalDate;", "getCalendarPainter", "Lcom/necer/painter/CalendarPainter;", "getCurrentModelData", "getRepeatList", "", "initModelData", "repeatModelData", "setNewRepeatList", "list", "setRepeatBackground", "id", "", "updateRepeatModelDataView", "RepeatModelData", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RepeatMonthCalendar extends MonthCalendar {
    public Map<Integer, View> _$_findViewCache;
    private RepeatModelData modelData;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eJ\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006#"}, d2 = {"Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;", "", "curDate", "Lorg/joda/time/LocalDate;", "startDate", "endTime", "model", "Lcom/xh/response/helper/CalendarRepeatModel;", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lcom/xh/response/helper/CalendarRepeatModel;)V", "getCurDate", "()Lorg/joda/time/LocalDate;", "setCurDate", "(Lorg/joda/time/LocalDate;)V", "getEndTime", "setEndTime", "getModel", "()Lcom/xh/response/helper/CalendarRepeatModel;", "setModel", "(Lcom/xh/response/helper/CalendarRepeatModel;)V", "getStartDate", "setStartDate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getTime", "", "hashCode", "", "toString", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RepeatModelData {
        private LocalDate curDate;
        private LocalDate endTime;
        private CalendarRepeatModel model;
        private LocalDate startDate;

        public RepeatModelData(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, CalendarRepeatModel calendarRepeatModel) {
            Intrinsics.checkNotNullParameter(localDate, "curDate");
            Intrinsics.checkNotNullParameter(localDate2, "startDate");
            Intrinsics.checkNotNullParameter(localDate3, "endTime");
            Intrinsics.checkNotNullParameter(calendarRepeatModel, "model");
            this.curDate = localDate;
            this.startDate = localDate2;
            this.endTime = localDate3;
            this.model = calendarRepeatModel;
        }

        public RepeatModelData(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, CalendarRepeatModel.Null r4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(localDate, localDate2, localDate3, (i & 8) != 0 ? CalendarRepeatModel.Null.INSTANCE : r4);
        }

        public static RepeatModelData copy$default(RepeatModelData repeatModelData, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, CalendarRepeatModel calendarRepeatModel, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = repeatModelData.curDate;
            }
            if ((i & 2) != 0) {
                localDate2 = repeatModelData.startDate;
            }
            if ((i & 4) != 0) {
                localDate3 = repeatModelData.endTime;
            }
            if ((i & 8) != 0) {
                calendarRepeatModel = repeatModelData.model;
            }
            return repeatModelData.copy(localDate, localDate2, localDate3, calendarRepeatModel);
        }

        public final LocalDate getCurDate() {
            return this.curDate;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final LocalDate getEndTime() {
            return this.endTime;
        }

        public final CalendarRepeatModel getModel() {
            return this.model;
        }

        public final RepeatModelData copy(LocalDate curDate, LocalDate startDate, LocalDate endTime, CalendarRepeatModel model) {
            Intrinsics.checkNotNullParameter(curDate, "curDate");
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            Intrinsics.checkNotNullParameter(model, "model");
            return new RepeatModelData(curDate, startDate, endTime, model);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RepeatModelData)) {
                return false;
            }
            RepeatModelData repeatModelData = (RepeatModelData) other;
            return Intrinsics.areEqual(this.curDate, repeatModelData.curDate) && Intrinsics.areEqual(this.startDate, repeatModelData.startDate) && Intrinsics.areEqual(this.endTime, repeatModelData.endTime) && Intrinsics.areEqual(this.model, repeatModelData.model);
        }

        public final LocalDate getCurDate() {
            return this.curDate;
        }

        public final LocalDate getEndTime() {
            return this.endTime;
        }

        public final CalendarRepeatModel getModel() {
            return this.model;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final List<LocalDate> getTime() {
            CalendarRepeatModel calendarRepeatModel = this.model;
            LocalDate localDate = this.curDate;
            return calendarRepeatModel.getTime(localDate, localDate, this.endTime);
        }

        public int hashCode() {
            return (((((this.curDate.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.model.hashCode();
        }

        public final void setCurDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.curDate = localDate;
        }

        public final void setEndTime(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.endTime = localDate;
        }

        public final void setModel(CalendarRepeatModel calendarRepeatModel) {
            Intrinsics.checkNotNullParameter(calendarRepeatModel, "<set-?>");
            this.model = calendarRepeatModel;
        }

        public final void setStartDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.startDate = localDate;
        }

        public String toString() {
            return "RepeatModelData(curDate=" + this.curDate + ", startDate=" + this.startDate + ", endTime=" + this.endTime + ", model=" + this.model + ')';
        }
    }

    public RepeatMonthCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
    }

    public RepeatMonthCalendar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void updateRepeatModelDataView() {
        RepeatModelData repeatModelData = this.modelData;
        if (repeatModelData == null) {
            return;
        }
        setNewRepeatList(repeatModelData.getTime());
        if (Intrinsics.areEqual(repeatModelData.getModel(), CalendarRepeatModel.TodayModel.INSTANCE)) {
            toToday();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void changeRepeatModel(CalendarRepeatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        RepeatModelData repeatModelData = this.modelData;
        if (Intrinsics.areEqual(repeatModelData == null ? null : repeatModelData.getModel(), model)) {
            return;
        }
        RepeatModelData repeatModelData2 = this.modelData;
        if (repeatModelData2 != null) {
            repeatModelData2.setModel(model);
        }
        updateRepeatModelDataView();
    }

    public final void changeSelectDate(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        RepeatModelData repeatModelData = this.modelData;
        if (Intrinsics.areEqual(repeatModelData == null ? null : repeatModelData.getCurDate(), date)) {
            return;
        }
        RepeatModelData repeatModelData2 = this.modelData;
        if (repeatModelData2 != null) {
            repeatModelData2.setCurDate(date);
        }
        updateRepeatModelDataView();
    }

    @Override
    public CalendarPainter getCalendarPainter() {
        if (this.mCalendarPainter == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.mCalendarPainter = new CalendarRepeatPainter(context, this);
        }
        CalendarPainter calendarPainter = this.mCalendarPainter;
        Intrinsics.checkNotNullExpressionValue(calendarPainter, "mCalendarPainter");
        return calendarPainter;
    }

    public final RepeatModelData getCurrentModelData() {
        RepeatModelData repeatModelData = this.modelData;
        return repeatModelData == null ? CalendarRepeatHelper.INSTANCE.createRepeatModelData() : repeatModelData;
    }

    public final List<LocalDate> getRepeatList() {
        CalendarPainter calendarPainter = getCalendarPainter();
        CalendarRepeatPainter calendarRepeatPainter = calendarPainter instanceof CalendarRepeatPainter ? (CalendarRepeatPainter) calendarPainter : null;
        List<LocalDate> repeatList = calendarRepeatPainter != null ? calendarRepeatPainter.getRepeatList() : null;
        return repeatList == null ? new ArrayList() : repeatList;
    }

    public final void initModelData(RepeatModelData repeatModelData) {
        Intrinsics.checkNotNullParameter(repeatModelData, "repeatModelData");
        setCheckMode(CheckModel.SINGLE_DEFAULT_UNCHECKED_INITIALIZE);
        this.modelData = repeatModelData;
        setDateInterval(CalendarUtil.toFormat(repeatModelData.getStartDate()), CalendarUtil.toFormat(repeatModelData.getEndTime()), CalendarUtil.toFormat(repeatModelData.getCurDate()));
        updateRepeatModelDataView();
    }

    public final void setNewRepeatList(List<LocalDate> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        CalendarPainter calendarPainter = getCalendarPainter();
        CalendarRepeatPainter calendarRepeatPainter = calendarPainter instanceof CalendarRepeatPainter ? (CalendarRepeatPainter) calendarPainter : null;
        if (calendarRepeatPainter == null) {
            return;
        }
        calendarRepeatPainter.setNewRepeatList(list);
    }

    public final void setRepeatBackground(int id) {
        CalendarPainter calendarPainter = getCalendarPainter();
        CalendarRepeatPainter calendarRepeatPainter = calendarPainter instanceof CalendarRepeatPainter ? (CalendarRepeatPainter) calendarPainter : null;
        if (calendarRepeatPainter == null) {
            return;
        }
        calendarRepeatPainter.setRepeatBackground(id);
    }
}
