package com.necer.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarType;
import com.necer.helper.CalendarHelper;
import com.necer.painter.CalendarBackground;
import com.necer.painter.CalendarPainter;
import com.necer.utils.CalendarUtil;
import com.necer.utils.DrawableUtil;
import java.util.List;
import org.joda.time.LocalDate;

public class CalendarView extends View implements ICalendarView {
    private CalendarHelper mCalendarHelper;
    private int mCurrentDistance;
    protected List<LocalDate> mDateList;

    public CalendarView(Context context, BaseCalendar baseCalendar, LocalDate localDate, CalendarType calendarType) {
        super(context);
        this.mCurrentDistance = -1;
        CalendarHelper calendarHelper = new CalendarHelper(baseCalendar, localDate, calendarType);
        this.mCalendarHelper = calendarHelper;
        this.mDateList = calendarHelper.getDateList();
    }

    private void drawBackground(Canvas canvas, CalendarBackground calendarBackground) {
        int initialDistance = this.mCurrentDistance;
        if (initialDistance == -1) {
            initialDistance = this.mCalendarHelper.getInitialDistance();
        }
        Drawable backgroundDrawable = calendarBackground.getBackgroundDrawable(this.mCalendarHelper.getMiddleLocalDate(), initialDistance, this.mCalendarHelper.getCalendarHeight());
        Rect backgroundRectF = this.mCalendarHelper.getBackgroundRectF();
        backgroundDrawable.setBounds(DrawableUtil.getDrawableBounds(backgroundRectF.centerX(), backgroundRectF.centerY(), backgroundDrawable));
        backgroundDrawable.draw(canvas);
    }

    private void drawDates(Canvas canvas, CalendarPainter calendarPainter) {
        for (int i = 0; i < this.mCalendarHelper.getLineNum(); i++) {
            for (int i2 = 0; i2 < 7; i2++) {
                RectF realRectF = this.mCalendarHelper.getRealRectF(i, i2);
                LocalDate localDate = this.mDateList.get((i * 7) + i2);
                if (this.mCalendarHelper.isAvailableDate(localDate)) {
                    if (this.mCalendarHelper.isCurrentMonthOrWeek(localDate)) {
                        if (CalendarUtil.isToday(localDate)) {
                            calendarPainter.onDrawToday(canvas, realRectF, localDate, this.mCalendarHelper.getAllSelectListDate());
                        } else {
                            calendarPainter.onDrawCurrentMonthOrWeek(canvas, realRectF, localDate, this.mCalendarHelper.getAllSelectListDate());
                        }
                    } else if (this.mCalendarHelper.isLastNextMonthShow()) {
                        calendarPainter.onDrawLastOrNextMonth(canvas, realRectF, localDate, this.mCalendarHelper.getAllSelectListDate());
                    }
                } else if (this.mCalendarHelper.isCurrentMonthOrWeek(localDate)) {
                    calendarPainter.onDrawDisableDate(canvas, realRectF, localDate);
                } else if (this.mCalendarHelper.isLastNextMonthShow()) {
                    calendarPainter.onDrawDisableLastOrNextMonthDate(canvas, realRectF, localDate);
                }
            }
        }
    }

    @Override
    public CalendarType getCalendarType() {
        return this.mCalendarHelper.getCalendarType();
    }

    @Override
    public List<LocalDate> getCurrPagerCheckDateList() {
        return this.mCalendarHelper.getCurrentSelectDateList();
    }

    @Override
    public List<LocalDate> getCurrPagerDateList() {
        return this.mCalendarHelper.getCurrentDateList();
    }

    @Override
    public LocalDate getCurrPagerFirstDate() {
        return this.mCalendarHelper.getCurrPagerFirstDate();
    }

    @Override
    public int getDistanceFromTop(LocalDate localDate) {
        return this.mCalendarHelper.getDistanceFromTop(localDate);
    }

    @Override
    public LocalDate getMiddleLocalDate() {
        return this.mCalendarHelper.getMiddleLocalDate();
    }

    @Override
    public LocalDate getPagerInitialDate() {
        return this.mCalendarHelper.getPagerInitialDate();
    }

    @Override
    public LocalDate getPivotDate() {
        return this.mCalendarHelper.getPivotDate();
    }

    @Override
    public int getPivotDistanceFromTop() {
        return this.mCalendarHelper.getPivotDistanceFromTop();
    }

    @Override
    public void notifyCalendarView() {
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        drawBackground(canvas, this.mCalendarHelper.getCalendarBackground());
        drawDates(canvas, this.mCalendarHelper.getCalendarPainter());
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mCalendarHelper.onTouchEvent(motionEvent);
    }

    @Override
    public void updateSlideDistance(int i) {
        this.mCurrentDistance = i;
        invalidate();
    }
}
