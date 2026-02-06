package com.xh.response.painter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.necer.calendar.ICalendar;
import com.necer.painter.InnerPainter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/xh/response/painter/CalendarDisableDateSelectPainter;", "Lcom/necer/painter/InnerPainter;", "context", "Landroid/content/Context;", "calendar", "Lcom/necer/calendar/ICalendar;", "id", "", "(Landroid/content/Context;Lcom/necer/calendar/ICalendar;I)V", "getCalendar", "()Lcom/necer/calendar/ICalendar;", "getContext", "()Landroid/content/Context;", "selectBackground", "Landroid/graphics/drawable/Drawable;", "getSelectBackground", "()Landroid/graphics/drawable/Drawable;", "selectBackground$delegate", "Lkotlin/Lazy;", "getCheckedDateList", "", "Lorg/joda/time/LocalDate;", "onDrawDisableDate", "", "canvas", "Landroid/graphics/Canvas;", "rectF", "Landroid/graphics/RectF;", "localDate", "libcalendar_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CalendarDisableDateSelectPainter extends InnerPainter {
    private final ICalendar calendar;
    private final Context context;

    private final Lazy selectBackground;

    public CalendarDisableDateSelectPainter(Context context, ICalendar iCalendar, final int i) {
        super(context, iCalendar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iCalendar, "calendar");
        this.context = context;
        this.calendar = iCalendar;
        this.selectBackground = LazyKt.lazy(new Function0<Drawable>() {
            {
                super(0);
            }

            @Override
            public final Drawable invoke() {
                return ContextCompat.getDrawable(this.this$0.getContext(), i);
            }
        });
    }

    private final List<LocalDate> getCheckedDateList() {
        List<LocalDate> totalCheckedDateList = this.calendar.getTotalCheckedDateList();
        return totalCheckedDateList == null ? new ArrayList() : totalCheckedDateList;
    }

    private final Drawable getSelectBackground() {
        return (Drawable) this.selectBackground.getValue();
    }

    public final ICalendar getCalendar() {
        return this.calendar;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override
    public void onDrawDisableDate(Canvas canvas, RectF rectF, LocalDate localDate) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Drawable selectBackground = getSelectBackground();
        if (selectBackground == null || !getCheckedDateList().contains(localDate)) {
            super.onDrawDisableDate(canvas, rectF, localDate);
            return;
        }
        drawCheckedBackground(canvas, selectBackground, rectF, this.noAlphaColor);
        drawSolar(canvas, rectF, localDate, this.mAttrs.defaultCheckedLunarTextColor, this.noAlphaColor);
        drawLunar(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedLunarTextColor, this.mAttrs.disabledAlphaColor);
        drawPoint(canvas, rectF, localDate, this.mDefaultUnCheckedPoint, this.mAttrs.disabledAlphaColor);
        drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedHoliday, this.mAttrs.defaultUnCheckedWorkday, this.mAttrs.defaultUnCheckedHolidayTextColor, this.mAttrs.defaultUnCheckedWorkdayTextColor, this.mAttrs.disabledAlphaColor);
        drawStretchText(canvas, rectF, this.mAttrs.disabledAlphaColor, localDate);
    }
}
