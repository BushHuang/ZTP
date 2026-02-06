package com.xh.module.taskrewardstu.modules.clock;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseFragment;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.clock.event.ClockModelChangeEvent;
import com.xh.module.taskrewardstu.widget.clock.ClockTextView;
import com.xh.module.taskrewardstu.widget.clock.WatchBoardView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/clock/ClockSimpleFragment;", "Lcom/xh/module/taskrewardstu/base/BaseFragment;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "clockModel", "", "initView", "", "layoutId", "onClockChangeEvent", "event", "Lcom/xh/module/taskrewardstu/modules/clock/event/ClockModelChangeEvent;", "updateClock", "useEventBus", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClockSimpleFragment extends BaseFragment<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private int clockModel = 11;

    private final void updateClock() {
        ClockTextView clockTextView;
        WatchBoardView watchBoardView;
        View view = this.mRootView;
        if (view != null && (watchBoardView = (WatchBoardView) view.findViewById(R.id.wbv)) != null) {
            ViewExtendKt.show(watchBoardView, this.clockModel == 11);
        }
        View view2 = this.mRootView;
        if (view2 == null || (clockTextView = (ClockTextView) view2.findViewById(R.id.ctv)) == null) {
            return;
        }
        ViewExtendKt.show(clockTextView, this.clockModel == 10);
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
        ImageView imageView;
        View view = this.mRootView;
        if (view == null || (imageView = (ImageView) view.findViewById(R.id.iv_full)) == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                Context context = ClockSimpleFragment.this.getContext();
                if (context == null) {
                    return;
                }
                ClockFullActivity.INSTANCE.open(context, Integer.valueOf(ClockSimpleFragment.this.clockModel));
            }
        });
    }

    @Override
    protected int layoutId() {
        return R.layout.taskrewardstu_fragment_clock_simple;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClockChangeEvent(ClockModelChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.clockModel = event.getModel();
        updateClock();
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
