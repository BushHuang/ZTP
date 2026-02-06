package com.xh.module.taskrewardstu.modules.taskwards;

import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseFragment;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.clock.ClockSimpleFragment;
import com.xh.module.taskrewardstu.modules.clock.event.ClockModelChangeEvent;
import com.xh.module.taskrewardstu.modules.focus.FocusFragment;
import com.xh.module.taskrewardstu.modules.stopwatch.StopwatchFragment;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.base.adapter.BaseFragmentPagerAdapter;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.response.libcommon.widget.LibViewPager;
import com.xh.response.libcommon.widget.tab.BaseTabAdapter;
import com.xh.response.libcommon.widget.tab.LibSimpleTabLayout;
import com.xuehai.provider.core.font.FontType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001cH\u0002J\u001a\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010$\u001a\u00020%H\u0002J\u001c\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)H\u0002J\b\u0010*\u001a\u00020%H\u0016R#\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR-\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardHandleFragment;", "Lcom/xh/module/taskrewardstu/base/BaseFragment;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "tabLayout", "Lcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout;", "", "getTabLayout", "()Lcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout;", "tabLayout$delegate", "Lkotlin/Lazy;", "tabList", "", "Lkotlin/Pair;", "Landroidx/fragment/app/Fragment;", "getTabList", "()Ljava/util/List;", "tabList$delegate", "vpAdapter", "Lcom/xh/response/libcommon/base/adapter/BaseFragmentPagerAdapter;", "getVpAdapter", "()Lcom/xh/response/libcommon/base/adapter/BaseFragmentPagerAdapter;", "vpAdapter$delegate", "initClockModel", "", "initTab", "initView", "layoutId", "", "onClockChangeEvent", "event", "Lcom/xh/module/taskrewardstu/modules/clock/event/ClockModelChangeEvent;", "onPageChange", "position", "updateClockModel", "model", "sendEvent", "", "updateClockModelView", "select", "textView", "Lcom/xh/module/taskrewardstu/widget/FontAdjustTextView;", "useEventBus", "CTBAdapter", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardHandleFragment extends BaseFragment<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy tabLayout = LazyKt.lazy(new Function0<LibSimpleTabLayout<String>>() {
        {
            super(0);
        }

        @Override
        public final LibSimpleTabLayout<String> invoke() {
            View view = this.this$0.mRootView;
            if (view == null) {
                return null;
            }
            return (LibSimpleTabLayout) view.findViewById(R.id.lstl);
        }
    });

    private final Lazy tabList = LazyKt.lazy(new Function0<ArrayList<Pair<? extends String, ? extends BaseFragment<BaseViewModel>>>>() {
        @Override
        public final ArrayList<Pair<? extends String, ? extends BaseFragment<BaseViewModel>>> invoke() {
            return CollectionsKt.arrayListOf(new Pair("时钟", new ClockSimpleFragment()), new Pair("专注", new FocusFragment()), new Pair("计时", new StopwatchFragment()));
        }
    });

    private final Lazy vpAdapter = LazyKt.lazy(new Function0<BaseFragmentPagerAdapter<Fragment>>() {
        {
            super(0);
        }

        @Override
        public final BaseFragmentPagerAdapter<Fragment> invoke() {
            FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
            List tabList = this.this$0.getTabList();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tabList, 10));
            Iterator it = tabList.iterator();
            while (it.hasNext()) {
                arrayList.add((Fragment) ((Pair) it.next()).getSecond());
            }
            return new BaseFragmentPagerAdapter<>(childFragmentManager, arrayList, null, 4, null);
        }
    });

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0002\u0010\u0005J6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardHandleFragment$CTBAdapter;", "Lcom/xh/response/libcommon/widget/tab/BaseTabAdapter;", "", "data", "", "(Ljava/util/List;)V", "convert", "", "view", "Landroid/view/View;", "item", "position", "", "isSelect", "", "stl", "Lcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout;", "getLayoutId", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CTBAdapter extends BaseTabAdapter<String> {
        public CTBAdapter(List<String> list) {
            super(list);
            Intrinsics.checkNotNullParameter(list, "data");
        }

        @Override
        public void convert(View view, String item, int position, boolean isSelect, LibSimpleTabLayout<String> stl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(stl, "stl");
            FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) view.findViewById(R.id.f7tv);
            fontAdjustTextView.setText(item);
            Intrinsics.checkNotNullExpressionValue(fontAdjustTextView, "textView");
            bindTextView(fontAdjustTextView, isSelect, stl);
            fontAdjustTextView.setFontType(isSelect ? FontType.SANS_MEDIUM : FontType.SANS_REGULAR);
        }

        @Override
        public int getLayoutId(String item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return R.layout.taskrewardstu_tap_handle;
        }
    }

    private final LibSimpleTabLayout<String> getTabLayout() {
        return (LibSimpleTabLayout) this.tabLayout.getValue();
    }

    private final List<Pair<String, Fragment>> getTabList() {
        return (List) this.tabList.getValue();
    }

    private final BaseFragmentPagerAdapter<Fragment> getVpAdapter() {
        return (BaseFragmentPagerAdapter) this.vpAdapter.getValue();
    }

    private final void initClockModel() {
        FontAdjustTextView fontAdjustTextView;
        FontAdjustTextView fontAdjustTextView2;
        View view = this.mRootView;
        if (view != null && (fontAdjustTextView2 = (FontAdjustTextView) view.findViewById(R.id.tv_clock_watch)) != null) {
            fontAdjustTextView2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    TaskRewardHandleFragment.m158initClockModel$lambda4(this.f$0, view2);
                }
            });
        }
        View view2 = this.mRootView;
        if (view2 == null || (fontAdjustTextView = (FontAdjustTextView) view2.findViewById(R.id.tv_clock_text)) == null) {
            return;
        }
        fontAdjustTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                TaskRewardHandleFragment.m159initClockModel$lambda5(this.f$0, view3);
            }
        });
    }

    private static final void m158initClockModel$lambda4(TaskRewardHandleFragment taskRewardHandleFragment, View view) {
        Intrinsics.checkNotNullParameter(taskRewardHandleFragment, "this$0");
        updateClockModel$default(taskRewardHandleFragment, 11, false, 2, null);
    }

    private static final void m159initClockModel$lambda5(TaskRewardHandleFragment taskRewardHandleFragment, View view) {
        Intrinsics.checkNotNullParameter(taskRewardHandleFragment, "this$0");
        updateClockModel$default(taskRewardHandleFragment, 10, false, 2, null);
    }

    private final void initTab() {
        LibViewPager libViewPager;
        View view = this.mRootView;
        if (view == null || (libViewPager = (LibViewPager) view.findViewById(R.id.vp)) == null) {
            return;
        }
        libViewPager.setAdapter(getVpAdapter());
        libViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrollStateChanged(int state) {
            }

            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                this.this$0.onPageChange(position);
            }
        });
        LibSimpleTabLayout<String> tabLayout = getTabLayout();
        if (tabLayout == null) {
            return;
        }
        tabLayout.setViewPager(libViewPager);
        List<Pair<String, Fragment>> tabList = getTabList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tabList, 10));
        Iterator<T> it = tabList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        tabLayout.setAdapter(new CTBAdapter(arrayList));
    }

    private final void onPageChange(int position) {
        LinearLayout linearLayout;
        View view = this.mRootView;
        if (view == null || (linearLayout = (LinearLayout) view.findViewById(R.id.tv_clock)) == null) {
            return;
        }
        ViewExtendKt.show(linearLayout, position == 0);
    }

    private final void updateClockModel(int model, boolean sendEvent) {
        boolean z = model == 11;
        View view = this.mRootView;
        updateClockModelView(z, view == null ? null : (FontAdjustTextView) view.findViewById(R.id.tv_clock_watch));
        boolean z2 = model == 10;
        View view2 = this.mRootView;
        updateClockModelView(z2, view2 != null ? (FontAdjustTextView) view2.findViewById(R.id.tv_clock_text) : null);
        if (sendEvent) {
            EventBusUtil.send(new ClockModelChangeEvent(model));
        }
    }

    static void updateClockModel$default(TaskRewardHandleFragment taskRewardHandleFragment, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        taskRewardHandleFragment.updateClockModel(i, z);
    }

    private final void updateClockModelView(boolean select, FontAdjustTextView textView) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), select ? R.color.taskrewardstu_000000_80 : R.color.taskrewardstu_000000_20));
        textView.setBackgroundResource(select ? R.drawable.taskrewardstu_bg_task_clock_model_select : R.color.libcommon_color_transparent);
        textView.setFontType(select ? FontType.SANS_MEDIUM : FontType.SANS_REGULAR);
    }

    static void updateClockModelView$default(TaskRewardHandleFragment taskRewardHandleFragment, boolean z, FontAdjustTextView fontAdjustTextView, int i, Object obj) {
        if ((i & 2) != 0) {
            fontAdjustTextView = null;
        }
        taskRewardHandleFragment.updateClockModelView(z, fontAdjustTextView);
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    protected void initView() {
        initTab();
        initClockModel();
    }

    @Override
    protected int layoutId() {
        return R.layout.taskrewardstu_fragment_task_reward_handle;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClockChangeEvent(ClockModelChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateClockModel(event.getModel(), false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public boolean useEventBus() {
        return true;
    }
}
