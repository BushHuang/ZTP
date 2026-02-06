package com.xh.response.painter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.necer.calendar.ICalendar;
import com.necer.painter.XHPainter;
import com.necer.utils.DrawableUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J.\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001bJ.\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J.\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J.\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0014\u0010\u001f\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u001bJ\u0010\u0010!\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xh/response/painter/CalendarRepeatPainter;", "Lcom/necer/painter/XHPainter;", "context", "Landroid/content/Context;", "calendar", "Lcom/necer/calendar/ICalendar;", "(Landroid/content/Context;Lcom/necer/calendar/ICalendar;)V", "getCalendar", "()Lcom/necer/calendar/ICalendar;", "getContext", "()Landroid/content/Context;", "repeatBackground", "Landroid/graphics/drawable/Drawable;", "repeatList", "", "Lorg/joda/time/LocalDate;", "drawBackground", "", "canvas", "Landroid/graphics/Canvas;", "drawable", "rectF", "Landroid/graphics/RectF;", "drawRepeatDay", "localDate", "checkedDateList", "getRepeatList", "", "onDrawCurrentMonthOrWeek", "onDrawLastOrNextMonth", "onDrawToday", "setNewRepeatList", "list", "setRepeatBackground", "id", "", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CalendarRepeatPainter extends XHPainter {
    private final ICalendar calendar;
    private final Context context;
    private Drawable repeatBackground;
    private final List<LocalDate> repeatList;

    public CalendarRepeatPainter(Context context, ICalendar iCalendar) {
        super(context, iCalendar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iCalendar, "calendar");
        this.context = context;
        this.calendar = iCalendar;
        this.repeatList = new ArrayList();
    }

    private final void drawBackground(Canvas canvas, Drawable drawable, RectF rectF) {
        drawable.setBounds(DrawableUtil.getDrawableBounds((int) rectF.centerX(), (int) rectF.centerY(), drawable));
        drawable.draw(canvas);
    }

    private final void drawRepeatDay(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> checkedDateList) {
        Drawable drawable = this.repeatBackground;
        if (drawable == null || checkedDateList.contains(localDate) || !this.repeatList.contains(localDate)) {
            return;
        }
        drawBackground(canvas, drawable, rectF);
    }

    public final ICalendar getCalendar() {
        return this.calendar;
    }

    public final Context getContext() {
        return this.context;
    }

    public final List<LocalDate> getRepeatList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.repeatList);
        return arrayList;
    }

    @Override
    public void onDrawCurrentMonthOrWeek(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> checkedDateList) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(checkedDateList, "checkedDateList");
        drawRepeatDay(canvas, rectF, localDate, checkedDateList);
        super.onDrawCurrentMonthOrWeek(canvas, rectF, localDate, checkedDateList);
    }

    @Override
    public void onDrawLastOrNextMonth(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> checkedDateList) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(checkedDateList, "checkedDateList");
        drawRepeatDay(canvas, rectF, localDate, checkedDateList);
        super.onDrawLastOrNextMonth(canvas, rectF, localDate, checkedDateList);
    }

    @Override
    public void onDrawToday(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> checkedDateList) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(checkedDateList, "checkedDateList");
        drawRepeatDay(canvas, rectF, localDate, checkedDateList);
        super.onDrawToday(canvas, rectF, localDate, checkedDateList);
    }

    public final void setNewRepeatList(List<LocalDate> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.repeatList.clear();
        this.repeatList.addAll(list);
        this.calendar.notifyCalendar();
    }

    public final void setRepeatBackground(int id) {
        this.repeatBackground = ContextCompat.getDrawable(this.context, id);
    }
}
