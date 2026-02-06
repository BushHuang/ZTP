package com.necer.painter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.necer.R;
import com.necer.calendar.ICalendar;
import com.necer.entity.CalendarDate;
import com.necer.utils.Attrs;
import com.necer.utils.CalendarUtil;
import com.necer.utils.DrawableUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joda.time.LocalDate;

public class InnerPainter implements CalendarPainter {
    protected Attrs mAttrs;
    protected ICalendar mCalendar;
    protected Context mContext;
    protected Drawable mDefaultCheckedBackground;
    protected Drawable mDefaultCheckedPoint;
    protected Drawable mDefaultUnCheckedPoint;
    protected List<LocalDate> mHolidayList;
    protected List<LocalDate> mPointList;
    protected Map<LocalDate, Integer> mReplaceLunarColorMap;
    protected Map<LocalDate, String> mReplaceLunarStrMap;
    protected Map<LocalDate, String> mStretchStrMap;
    protected Paint mTextPaint;
    protected Drawable mTodayCheckedBackground;
    protected Drawable mTodayCheckedPoint;
    protected Drawable mTodayUnCheckedPoint;
    protected List<LocalDate> mWorkdayList;
    protected int noAlphaColor = 255;

    public InnerPainter(Context context, ICalendar iCalendar) {
        this.mAttrs = iCalendar.getAttrs();
        this.mContext = context;
        this.mCalendar = iCalendar;
        Paint paint = new Paint();
        this.mTextPaint = paint;
        paint.setAntiAlias(true);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
        this.mPointList = new ArrayList();
        this.mHolidayList = new ArrayList();
        this.mWorkdayList = new ArrayList();
        this.mReplaceLunarStrMap = new HashMap();
        this.mReplaceLunarColorMap = new HashMap();
        this.mStretchStrMap = new HashMap();
        this.mDefaultCheckedBackground = ContextCompat.getDrawable(context, this.mAttrs.defaultCheckedBackground);
        this.mTodayCheckedBackground = ContextCompat.getDrawable(context, this.mAttrs.todayCheckedBackground);
        this.mDefaultCheckedPoint = ContextCompat.getDrawable(context, this.mAttrs.defaultCheckedPoint);
        this.mDefaultUnCheckedPoint = ContextCompat.getDrawable(context, this.mAttrs.defaultUnCheckedPoint);
        this.mTodayCheckedPoint = ContextCompat.getDrawable(context, this.mAttrs.todayCheckedPoint);
        this.mTodayUnCheckedPoint = ContextCompat.getDrawable(context, this.mAttrs.todayUnCheckedPoint);
        List<String> holidayList = CalendarUtil.getHolidayList();
        for (int i = 0; i < holidayList.size(); i++) {
            this.mHolidayList.add(new LocalDate(holidayList.get(i)));
        }
        List<String> workdayList = CalendarUtil.getWorkdayList();
        for (int i2 = 0; i2 < workdayList.size(); i2++) {
            this.mWorkdayList.add(new LocalDate(workdayList.get(i2)));
        }
    }

    public void addPointList(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            try {
                LocalDate localDate = new LocalDate(list.get(i));
                if (!this.mPointList.contains(localDate)) {
                    this.mPointList.add(localDate);
                }
            } catch (Exception unused) {
                throw new RuntimeException("setPointList的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.mCalendar.notifyCalendar();
    }

    protected void drawCheckedBackground(Canvas canvas, Drawable drawable, RectF rectF, int i) {
        drawable.setBounds(DrawableUtil.getDrawableBounds((int) rectF.centerX(), (int) rectF.centerY(), drawable));
        drawable.setAlpha(i);
        drawable.draw(canvas);
    }

    protected void drawHolidayWorkday(Canvas canvas, RectF rectF, LocalDate localDate, Drawable drawable, Drawable drawable2, int i, int i2, int i3) {
        if (this.mAttrs.showHolidayWorkday) {
            int[] holidayWorkdayLocation = getHolidayWorkdayLocation(rectF.centerX(), rectF.centerY());
            if (this.mHolidayList.contains(localDate)) {
                if (drawable == null) {
                    this.mTextPaint.setTextSize(this.mAttrs.holidayWorkdayTextSize);
                    this.mTextPaint.setColor(i);
                    canvas.drawText(TextUtils.isEmpty(this.mAttrs.holidayText) ? this.mContext.getString(R.string.N_holidayText) : this.mAttrs.holidayText, holidayWorkdayLocation[0], getTextBaseLineY(holidayWorkdayLocation[1]), this.mTextPaint);
                    return;
                } else {
                    drawable.setBounds(DrawableUtil.getDrawableBounds(holidayWorkdayLocation[0], holidayWorkdayLocation[1], drawable));
                    drawable.setAlpha(i3);
                    drawable.draw(canvas);
                    return;
                }
            }
            if (this.mWorkdayList.contains(localDate)) {
                if (drawable2 != null) {
                    drawable2.setBounds(DrawableUtil.getDrawableBounds(holidayWorkdayLocation[0], holidayWorkdayLocation[1], drawable2));
                    drawable2.setAlpha(i3);
                    drawable2.draw(canvas);
                } else {
                    this.mTextPaint.setTextSize(this.mAttrs.holidayWorkdayTextSize);
                    this.mTextPaint.setColor(i2);
                    this.mTextPaint.setFakeBoldText(this.mAttrs.holidayWorkdayTextBold);
                    canvas.drawText(TextUtils.isEmpty(this.mAttrs.workdayText) ? this.mContext.getString(R.string.N_workdayText) : this.mAttrs.workdayText, holidayWorkdayLocation[0], getTextBaseLineY(holidayWorkdayLocation[1]), this.mTextPaint);
                }
            }
        }
    }

    protected void drawLunar(Canvas canvas, RectF rectF, LocalDate localDate, int i, int i2) {
        if (this.mAttrs.showLunar) {
            CalendarDate calendarDate = CalendarUtil.getCalendarDate(localDate);
            String lunarString = this.mReplaceLunarStrMap.get(calendarDate.localDate);
            if (TextUtils.isEmpty(lunarString)) {
                lunarString = getLunarString(calendarDate);
                if (TextUtils.isEmpty(lunarString)) {
                    lunarString = calendarDate.lunar.lunarOnDrawStr;
                }
            }
            Integer num = this.mReplaceLunarColorMap.get(calendarDate.localDate);
            Paint paint = this.mTextPaint;
            if (num != null) {
                i = num.intValue();
            }
            paint.setColor(i);
            this.mTextPaint.setTextSize(this.mAttrs.lunarTextSize);
            this.mTextPaint.setAlpha(i2);
            this.mTextPaint.setFakeBoldText(this.mAttrs.lunarTextBold);
            canvas.drawText(lunarString, rectF.centerX(), rectF.centerY() + this.mAttrs.lunarDistance, this.mTextPaint);
        }
    }

    protected void drawPoint(Canvas canvas, RectF rectF, LocalDate localDate, Drawable drawable, int i) {
        if (this.mPointList.contains(localDate)) {
            drawable.setBounds(DrawableUtil.getDrawableBounds((int) rectF.centerX(), (int) (this.mAttrs.pointLocation == 201 ? rectF.centerY() + this.mAttrs.pointDistance : rectF.centerY() - this.mAttrs.pointDistance), drawable));
            drawable.setAlpha(i);
            drawable.draw(canvas);
        }
    }

    protected void drawSolar(Canvas canvas, RectF rectF, LocalDate localDate, int i, int i2) {
        this.mTextPaint.setColor(i);
        this.mTextPaint.setAlpha(i2);
        this.mTextPaint.setTextSize(this.mAttrs.solarTextSize);
        this.mTextPaint.setFakeBoldText(this.mAttrs.solarTextBold);
        if (CalendarUtil.isToday(localDate) && !TextUtils.isEmpty(this.mAttrs.todayText)) {
            String str = this.mAttrs.todayText;
            float fCenterX = rectF.centerX();
            boolean z = this.mAttrs.showLunar;
            float fCenterY = rectF.centerY();
            if (!z) {
                fCenterY = getTextBaseLineY(fCenterY);
            }
            canvas.drawText(str, fCenterX, fCenterY, this.mTextPaint);
            return;
        }
        String str2 = localDate.getDayOfMonth() + "";
        float fCenterX2 = rectF.centerX();
        boolean z2 = this.mAttrs.showLunar;
        float fCenterY2 = rectF.centerY();
        if (!z2) {
            fCenterY2 = getTextBaseLineY(fCenterY2);
        }
        canvas.drawText(str2, fCenterX2, fCenterY2, this.mTextPaint);
    }

    protected void drawStretchText(Canvas canvas, RectF rectF, int i, LocalDate localDate) {
        if (rectF.centerY() + this.mAttrs.stretchTextDistance <= rectF.bottom) {
            String str = this.mStretchStrMap.get(localDate);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mTextPaint.setTextSize(this.mAttrs.stretchTextSize);
            this.mTextPaint.setColor(this.mAttrs.stretchTextColor);
            this.mTextPaint.setAlpha(i);
            this.mTextPaint.setFakeBoldText(this.mAttrs.stretchTextBold);
            canvas.drawText(str, rectF.centerX(), rectF.centerY() + this.mAttrs.stretchTextDistance, this.mTextPaint);
        }
    }

    protected int[] getHolidayWorkdayLocation(float f, float f2) {
        int[] iArr = new int[2];
        switch (this.mAttrs.holidayWorkdayLocation) {
            case 401:
                iArr[0] = (int) (f - this.mAttrs.holidayWorkdayDistance);
                iArr[1] = (int) (f2 - (this.mAttrs.holidayWorkdayDistance / 2.0f));
                return iArr;
            case 402:
                iArr[0] = (int) (f + this.mAttrs.holidayWorkdayDistance);
                iArr[1] = (int) (f2 + (this.mAttrs.holidayWorkdayDistance / 2.0f));
                return iArr;
            case 403:
                iArr[0] = (int) (f - this.mAttrs.holidayWorkdayDistance);
                iArr[1] = (int) (f2 + (this.mAttrs.holidayWorkdayDistance / 2.0f));
                return iArr;
            default:
                iArr[0] = (int) (f + this.mAttrs.holidayWorkdayDistance);
                iArr[1] = (int) (f2 - (this.mAttrs.holidayWorkdayDistance / 2.0f));
                return iArr;
        }
    }

    protected String getLunarString(CalendarDate calendarDate) {
        if (!this.mAttrs.showLunarHoliday) {
            return null;
        }
        if (!TextUtils.isEmpty(calendarDate.lunarHoliday)) {
            return calendarDate.lunarHoliday;
        }
        if (!TextUtils.isEmpty(calendarDate.solarTerm)) {
            return calendarDate.solarTerm;
        }
        if (TextUtils.isEmpty(calendarDate.solarHoliday)) {
            return null;
        }
        return calendarDate.solarHoliday;
    }

    protected float getTextBaseLineY(float f) {
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        return (f - ((fontMetrics.bottom - fontMetrics.top) / 2.0f)) - fontMetrics.top;
    }

    @Override
    public void onDrawCurrentMonthOrWeek(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> list) {
        if (list.contains(localDate)) {
            drawCheckedBackground(canvas, this.mDefaultCheckedBackground, rectF, this.noAlphaColor);
            drawSolar(canvas, rectF, localDate, this.mAttrs.defaultCheckedSolarTextColor, this.noAlphaColor);
            drawLunar(canvas, rectF, localDate, this.mAttrs.defaultCheckedLunarTextColor, this.noAlphaColor);
            drawPoint(canvas, rectF, localDate, this.mDefaultCheckedPoint, this.noAlphaColor);
            drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.defaultCheckedHoliday, this.mAttrs.defaultCheckedWorkday, this.mAttrs.defaultCheckedHolidayTextColor, this.mAttrs.defaultCheckedWorkdayTextColor, this.noAlphaColor);
        } else {
            drawSolar(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedSolarTextColor, this.noAlphaColor);
            drawLunar(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedLunarTextColor, this.noAlphaColor);
            drawPoint(canvas, rectF, localDate, this.mDefaultUnCheckedPoint, this.noAlphaColor);
            drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedHoliday, this.mAttrs.defaultUnCheckedWorkday, this.mAttrs.defaultUnCheckedHolidayTextColor, this.mAttrs.defaultUnCheckedWorkdayTextColor, this.noAlphaColor);
        }
        drawStretchText(canvas, rectF, this.noAlphaColor, localDate);
    }

    @Override
    public void onDrawDisableDate(Canvas canvas, RectF rectF, LocalDate localDate) {
        drawSolar(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedSolarTextColor, this.mAttrs.disabledAlphaColor);
        drawLunar(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedLunarTextColor, this.mAttrs.disabledAlphaColor);
        drawPoint(canvas, rectF, localDate, this.mDefaultUnCheckedPoint, this.mAttrs.disabledAlphaColor);
        drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedHoliday, this.mAttrs.defaultUnCheckedWorkday, this.mAttrs.defaultUnCheckedHolidayTextColor, this.mAttrs.defaultUnCheckedWorkdayTextColor, this.mAttrs.disabledAlphaColor);
        drawStretchText(canvas, rectF, this.mAttrs.disabledAlphaColor, localDate);
    }

    @Override
    public void onDrawDisableLastOrNextMonthDate(Canvas canvas, RectF rectF, LocalDate localDate) {
        onDrawDisableDate(canvas, rectF, localDate);
    }

    @Override
    public void onDrawLastOrNextMonth(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> list) {
        if (list.contains(localDate)) {
            drawCheckedBackground(canvas, this.mDefaultCheckedBackground, rectF, this.mAttrs.lastNextMothAlphaColor);
            drawSolar(canvas, rectF, localDate, this.mAttrs.defaultCheckedSolarTextColor, this.mAttrs.lastNextMothAlphaColor);
            drawLunar(canvas, rectF, localDate, this.mAttrs.defaultCheckedLunarTextColor, this.mAttrs.lastNextMothAlphaColor);
            drawPoint(canvas, rectF, localDate, this.mDefaultCheckedPoint, this.mAttrs.lastNextMothAlphaColor);
            drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.defaultCheckedHoliday, this.mAttrs.defaultCheckedWorkday, this.mAttrs.defaultCheckedHolidayTextColor, this.mAttrs.defaultCheckedWorkdayTextColor, this.mAttrs.lastNextMothAlphaColor);
        } else {
            drawSolar(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedSolarTextColor, this.mAttrs.lastNextMothAlphaColor);
            drawLunar(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedLunarTextColor, this.mAttrs.lastNextMothAlphaColor);
            drawPoint(canvas, rectF, localDate, this.mDefaultUnCheckedPoint, this.mAttrs.lastNextMothAlphaColor);
            drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.defaultUnCheckedHoliday, this.mAttrs.defaultUnCheckedWorkday, this.mAttrs.defaultUnCheckedHolidayTextColor, this.mAttrs.defaultUnCheckedWorkdayTextColor, this.mAttrs.lastNextMothAlphaColor);
        }
        drawStretchText(canvas, rectF, this.mAttrs.lastNextMothAlphaColor, localDate);
    }

    @Override
    public void onDrawToday(Canvas canvas, RectF rectF, LocalDate localDate, List<LocalDate> list) {
        if (list.contains(localDate)) {
            drawCheckedBackground(canvas, this.mTodayCheckedBackground, rectF, this.noAlphaColor);
            drawSolar(canvas, rectF, localDate, this.mAttrs.todayCheckedSolarTextColor, this.noAlphaColor);
            drawLunar(canvas, rectF, localDate, this.mAttrs.todayCheckedLunarTextColor, this.noAlphaColor);
            drawPoint(canvas, rectF, localDate, this.mTodayCheckedPoint, this.noAlphaColor);
            drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.todayCheckedHoliday, this.mAttrs.todayCheckedWorkday, this.mAttrs.todayCheckedHolidayTextColor, this.mAttrs.todayCheckedWorkdayTextColor, this.noAlphaColor);
        } else {
            drawSolar(canvas, rectF, localDate, this.mAttrs.todayUnCheckedSolarTextColor, this.noAlphaColor);
            drawLunar(canvas, rectF, localDate, this.mAttrs.todayUnCheckedLunarTextColor, this.noAlphaColor);
            drawPoint(canvas, rectF, localDate, this.mTodayUnCheckedPoint, this.noAlphaColor);
            drawHolidayWorkday(canvas, rectF, localDate, this.mAttrs.todayUnCheckedHoliday, this.mAttrs.todayUnCheckedWorkday, this.mAttrs.todayUnCheckedHolidayTextColor, this.mAttrs.todayUnCheckedWorkdayTextColor, this.noAlphaColor);
        }
        drawStretchText(canvas, rectF, this.noAlphaColor, localDate);
    }

    public void setLegalHolidayList(List<String> list, List<String> list2) {
        this.mHolidayList.clear();
        this.mWorkdayList.clear();
        for (int i = 0; i < list.size(); i++) {
            try {
                this.mHolidayList.add(new LocalDate(list.get(i)));
            } catch (Exception unused) {
                throw new RuntimeException("setLegalHolidayList集合中的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            try {
                this.mWorkdayList.add(new LocalDate(list2.get(i2)));
            } catch (Exception unused2) {
                throw new RuntimeException("setLegalHolidayList集合中的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.mCalendar.notifyCalendar();
    }

    public void setPointList(List<String> list) {
        this.mPointList.clear();
        for (int i = 0; i < list.size(); i++) {
            try {
                this.mPointList.add(new LocalDate(list.get(i)));
            } catch (Exception unused) {
                throw new RuntimeException("setPointList的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.mCalendar.notifyCalendar();
    }

    public void setReplaceLunarColorMap(Map<String, Integer> map) {
        this.mReplaceLunarColorMap.clear();
        for (String str : map.keySet()) {
            try {
                this.mReplaceLunarColorMap.put(new LocalDate(str), map.get(str));
            } catch (Exception unused) {
                throw new RuntimeException("setReplaceLunarColorMap的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.mCalendar.notifyCalendar();
    }

    public void setReplaceLunarStrMap(Map<String, String> map) {
        this.mReplaceLunarStrMap.clear();
        for (String str : map.keySet()) {
            try {
                this.mReplaceLunarStrMap.put(new LocalDate(str), map.get(str));
            } catch (Exception unused) {
                throw new RuntimeException("setReplaceLunarStrMap的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.mCalendar.notifyCalendar();
    }

    public void setStretchStrMap(Map<String, String> map) {
        this.mStretchStrMap.clear();
        for (String str : map.keySet()) {
            try {
                this.mStretchStrMap.put(new LocalDate(str), map.get(str));
            } catch (Exception unused) {
                throw new RuntimeException("setStretchStrMap的参数需要 yyyy-MM-dd 格式的日期");
            }
        }
        this.mCalendar.notifyCalendar();
    }
}
