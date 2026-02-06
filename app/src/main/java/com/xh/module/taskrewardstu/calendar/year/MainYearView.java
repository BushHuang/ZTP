package com.xh.module.taskrewardstu.calendar.year;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.calendar.year.MainYearItemView;
import com.xh.response.calendar.YearDate;
import com.xh.response.ext.LocalDateExtKt;
import com.xh.response.helper.CalendarHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0018R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/year/MainYearView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "disallowIntercept", "", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "getViewPager", "()Landroidx/viewpager/widget/ViewPager;", "viewPager$delegate", "Lkotlin/Lazy;", "years", "", "Lcom/xh/response/calendar/YearDate;", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "init", "", "start", "Lorg/joda/time/LocalDate;", "end", "callBack", "Lcom/xh/module/taskrewardstu/calendar/year/MainYearView$CallBack;", "jumpTo", "localDate", "CallBack", "YearAdapter", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MainYearView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private boolean disallowIntercept;

    private final Lazy viewPager;
    private List<YearDate> years;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/year/MainYearView$CallBack;", "Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$CallBack;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack extends MainYearItemView.CallBack {
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/year/MainYearView$YearAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "years", "", "Lcom/xh/response/calendar/YearDate;", "callback", "Lcom/xh/module/taskrewardstu/calendar/year/MainYearView$CallBack;", "(Ljava/util/List;Lcom/xh/module/taskrewardstu/calendar/year/MainYearView$CallBack;)V", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "getCount", "instantiateItem", "Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView;", "isViewFromObject", "", "view", "Landroid/view/View;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class YearAdapter extends PagerAdapter {
        private final CallBack callback;
        private final List<YearDate> years;

        public YearAdapter(List<YearDate> list, CallBack callBack) {
            Intrinsics.checkNotNullParameter(list, "years");
            Intrinsics.checkNotNullParameter(callBack, "callback");
            this.years = list;
            this.callback = callBack;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            container.removeView((View) object);
        }

        @Override
        public int getCount() {
            return this.years.size();
        }

        @Override
        public MainYearItemView instantiateItem(ViewGroup container, int position) {
            Intrinsics.checkNotNullParameter(container, "container");
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "container.context");
            MainYearItemView mainYearItemView = new MainYearItemView(context, null, 2, null);
            mainYearItemView.setDate(this.years.get(position));
            mainYearItemView.setMCallBack(this.callback);
            container.addView(mainYearItemView);
            return mainYearItemView;
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(object, "object");
            return Intrinsics.areEqual(view, object);
        }
    }

    public MainYearView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MainYearView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        View.inflate(context, R.layout.taskrewardstu_view_year_main, this);
        this.viewPager = LazyKt.lazy(new Function0<ViewPager>() {
            {
                super(0);
            }

            @Override
            public final ViewPager invoke() {
                return (ViewPager) this.this$0.findViewById(R.id.viewPager);
            }
        });
        this.disallowIntercept = true;
    }

    public MainYearView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final ViewPager getViewPager() {
        Object value = this.viewPager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-viewPager>(...)");
        return (ViewPager) value;
    }

    private static final void m76jumpTo$lambda1(MainYearView mainYearView, LocalDate localDate) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mainYearView, "this$0");
        Intrinsics.checkNotNullParameter(localDate, "$localDate");
        List<YearDate> list = mainYearView.years;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("years");
            list = null;
        }
        Iterator<YearDate> it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (LocalDateExtKt.isEqualYear(it.next().getYear(), localDate)) {
                break;
            } else {
                i++;
            }
        }
        mainYearView.getViewPager().setCurrentItem(i, false);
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

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        ViewParent parent;
        boolean z = false;
        if (ev != null && ev.getAction() == 0) {
            z = true;
        }
        if (z && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(this.disallowIntercept);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void init(LocalDate start, LocalDate end, CallBack callBack) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.years = CalendarHelper.INSTANCE.getYear(start, end, 301, true);
        getViewPager().addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrollStateChanged(int state) {
            }

            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                MainYearView mainYearView = MainYearView.this;
                List list = mainYearView.years;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("years");
                    list = null;
                }
                mainYearView.disallowIntercept = position != list.size() - 1;
            }
        });
        ViewPager viewPager = getViewPager();
        List<YearDate> list = this.years;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("years");
            list = null;
        }
        viewPager.setAdapter(new YearAdapter(list, callBack));
    }

    public final void jumpTo(final LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        getViewPager().post(new Runnable() {
            @Override
            public final void run() throws Resources.NotFoundException {
                MainYearView.m76jumpTo$lambda1(this.f$0, localDate);
            }
        });
    }
}
