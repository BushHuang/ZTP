package com.necer.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarBuild;
import com.necer.enumeration.CalendarType;
import com.necer.view.CalendarView;
import com.necer.view.CalendarView2;
import org.joda.time.LocalDate;

public abstract class BasePagerAdapter extends PagerAdapter {
    private BaseCalendar mCalendar;
    private Context mContext;
    private LocalDate mInitializeDate;
    private int mPageCurrIndex;
    private int mPageSize;

    BasePagerAdapter(Context context, BaseCalendar baseCalendar) {
        this.mContext = context;
        this.mCalendar = baseCalendar;
        this.mInitializeDate = baseCalendar.getInitializeDate();
        this.mPageSize = baseCalendar.getCalendarPagerSize();
        this.mPageCurrIndex = baseCalendar.getCalendarCurrIndex();
    }

    @Override
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public BaseCalendar getCalendar() {
        return this.mCalendar;
    }

    protected abstract CalendarType getCalendarType();

    @Override
    public int getCount() {
        return this.mPageSize;
    }

    LocalDate getInitializeDate() {
        return this.mInitializeDate;
    }

    int getPageCurrIndex() {
        return this.mPageCurrIndex;
    }

    protected abstract LocalDate getPageInitializeDate(int i);

    @Override
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        LocalDate pageInitializeDate = getPageInitializeDate(i);
        View calendarView = this.mCalendar.getCalendarBuild() == CalendarBuild.DRAW ? new CalendarView(this.mContext, this.mCalendar, pageInitializeDate, getCalendarType()) : new CalendarView2(this.mContext, this.mCalendar, pageInitializeDate, getCalendarType());
        View view = calendarView;
        view.setTag(Integer.valueOf(i));
        viewGroup.addView(view);
        return calendarView;
    }

    @Override
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
