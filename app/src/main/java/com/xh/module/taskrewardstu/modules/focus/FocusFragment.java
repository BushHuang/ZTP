package com.xh.module.taskrewardstu.modules.focus;

import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseFragment;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.usertask.adapter.FiveStepWheelAdapter;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.wheel.DefineTimeNumericWheelAdapter;
import com.xh.module.taskrewardstu.widget.wheel.OnWheelScrollListener;
import com.xh.module.taskrewardstu.widget.wheel.WheelView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\u0005H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/focus/FocusFragment;", "Lcom/xh/module/taskrewardstu/base/BaseFragment;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "MAXHOUR", "", "MINHOUR", "initView", "", "layoutId", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FocusFragment extends BaseFragment<BaseViewModel> {
    private final int MINHOUR;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final int MAXHOUR = 23;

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
        WheelView wheelView;
        WheelView wheelView2;
        WheelView wheelView3;
        WheelView wheelView4;
        WheelView wheelView5;
        WheelView wheelView6;
        FontAdjustTextView fontAdjustTextView;
        View view = this.mRootView;
        FontAdjustTextView fontAdjustTextView2 = view == null ? null : (FontAdjustTextView) view.findViewById(R.id.tv_start);
        int currentItem = 0;
        if (fontAdjustTextView2 != null) {
            fontAdjustTextView2.setEnabled(false);
        }
        View view2 = this.mRootView;
        FrameLayout frameLayout = view2 == null ? null : (FrameLayout) view2.findViewById(R.id.layout);
        if (frameLayout != null) {
            frameLayout.setEnabled(false);
        }
        View view3 = this.mRootView;
        if (view3 != null && (fontAdjustTextView = (FontAdjustTextView) view3.findViewById(R.id.tv_start)) != null) {
            ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view4) {
                    invoke2(view4);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view4) {
                    WheelView wheelView7;
                    WheelView wheelView8;
                    Intrinsics.checkNotNullParameter(view4, "it");
                    Intent intent = new Intent(FocusFragment.this.getActivity(), (Class<?>) FocusActivity.class);
                    View view5 = FocusFragment.this.mRootView;
                    int currentItem2 = 0;
                    int currentItem3 = (view5 == null || (wheelView7 = (WheelView) view5.findViewById(R.id.hour)) == null) ? 0 : wheelView7.getCurrentItem();
                    View view6 = FocusFragment.this.mRootView;
                    if (view6 != null && (wheelView8 = (WheelView) view6.findViewById(R.id.min)) != null) {
                        currentItem2 = wheelView8.getCurrentItem();
                    }
                    intent.putExtra("PARAMS_TIME", TimeUtils.INSTANCE.toTimeStamp(currentItem3, currentItem2 * 5));
                    intent.putExtra("PARAMS_TITLE", "专注");
                    FocusFragment.this.startActivity(intent);
                }
            });
        }
        View view4 = this.mRootView;
        WheelView wheelView7 = view4 == null ? null : (WheelView) view4.findViewById(R.id.hour);
        if (wheelView7 != null) {
            wheelView7.setCyclic(true);
        }
        View view5 = this.mRootView;
        WheelView wheelView8 = view5 == null ? null : (WheelView) view5.findViewById(R.id.min);
        if (wheelView8 != null) {
            wheelView8.setCyclic(true);
        }
        View view6 = this.mRootView;
        if (view6 != null && (wheelView6 = (WheelView) view6.findViewById(R.id.hour)) != null) {
            wheelView6.setDrawLine(false);
        }
        View view7 = this.mRootView;
        if (view7 != null && (wheelView5 = (WheelView) view7.findViewById(R.id.min)) != null) {
            wheelView5.setDrawLine(false);
        }
        final DefineTimeNumericWheelAdapter defineTimeNumericWheelAdapter = new DefineTimeNumericWheelAdapter(getContext(), this.MINHOUR, this.MAXHOUR);
        defineTimeNumericWheelAdapter.setItemHeight(getResources().getDimensionPixelOffset(R.dimen.dp_76));
        defineTimeNumericWheelAdapter.setLabel("");
        defineTimeNumericWheelAdapter.setDefaultSize(28);
        defineTimeNumericWheelAdapter.setSelectSize(40);
        defineTimeNumericWheelAdapter.setTextColor(ContextCompat.getColor(getActivity(), R.color.taskrewardstu_000000_80));
        ArrayList arrayList = new ArrayList();
        arrayList.add(0L);
        arrayList.add(5L);
        arrayList.add(10L);
        arrayList.add(15L);
        arrayList.add(20L);
        arrayList.add(25L);
        arrayList.add(30L);
        arrayList.add(35L);
        arrayList.add(40L);
        arrayList.add(45L);
        arrayList.add(50L);
        arrayList.add(55L);
        final FiveStepWheelAdapter fiveStepWheelAdapter = new FiveStepWheelAdapter(getActivity(), arrayList);
        fiveStepWheelAdapter.setItemHeight(getResources().getDimensionPixelOffset(R.dimen.dp_76));
        View view8 = this.mRootView;
        if (view8 != null && (wheelView4 = (WheelView) view8.findViewById(R.id.hour)) != null) {
            wheelView4.addScrollingListener(new OnWheelScrollListener() {
                @Override
                public void onScrollingFinished(WheelView wheel) {
                    WheelView wheelView9;
                    DefineTimeNumericWheelAdapter defineTimeNumericWheelAdapter2 = defineTimeNumericWheelAdapter;
                    View view9 = this.mRootView;
                    boolean z = false;
                    defineTimeNumericWheelAdapter2.setPosition((view9 == null || (wheelView9 = (WheelView) view9.findViewById(R.id.hour)) == null) ? 0 : wheelView9.getCurrentItem());
                    if (defineTimeNumericWheelAdapter.getPosition() == 0 && fiveStepWheelAdapter.getPosition() == 0) {
                        z = true;
                    }
                    View view10 = this.mRootView;
                    FontAdjustTextView fontAdjustTextView3 = view10 == null ? null : (FontAdjustTextView) view10.findViewById(R.id.tv_start);
                    if (fontAdjustTextView3 != null) {
                        fontAdjustTextView3.setEnabled(!z);
                    }
                    View view11 = this.mRootView;
                    FrameLayout frameLayout2 = view11 != null ? (FrameLayout) view11.findViewById(R.id.layout) : null;
                    if (frameLayout2 == null) {
                        return;
                    }
                    frameLayout2.setEnabled(!z);
                }

                @Override
                public void onScrollingStarted(WheelView wheel) {
                }
            });
        }
        View view9 = this.mRootView;
        if (view9 != null && (wheelView3 = (WheelView) view9.findViewById(R.id.min)) != null) {
            wheelView3.addScrollingListener(new OnWheelScrollListener() {
                @Override
                public void onScrollingFinished(WheelView wheel) {
                    WheelView wheelView9;
                    FiveStepWheelAdapter fiveStepWheelAdapter2 = fiveStepWheelAdapter;
                    View view10 = this.mRootView;
                    boolean z = false;
                    fiveStepWheelAdapter2.setPosition((view10 == null || (wheelView9 = (WheelView) view10.findViewById(R.id.min)) == null) ? 0 : wheelView9.getCurrentItem());
                    if (defineTimeNumericWheelAdapter.getPosition() == 0 && fiveStepWheelAdapter.getPosition() == 0) {
                        z = true;
                    }
                    View view11 = this.mRootView;
                    FontAdjustTextView fontAdjustTextView3 = view11 == null ? null : (FontAdjustTextView) view11.findViewById(R.id.tv_start);
                    if (fontAdjustTextView3 != null) {
                        fontAdjustTextView3.setEnabled(!z);
                    }
                    View view12 = this.mRootView;
                    FrameLayout frameLayout2 = view12 != null ? (FrameLayout) view12.findViewById(R.id.layout) : null;
                    if (frameLayout2 == null) {
                        return;
                    }
                    frameLayout2.setEnabled(!z);
                }

                @Override
                public void onScrollingStarted(WheelView wheel) {
                }
            });
        }
        fiveStepWheelAdapter.setDefaultSize(28);
        fiveStepWheelAdapter.setSelectSize(40);
        fiveStepWheelAdapter.setTextColor(ContextCompat.getColor(getActivity(), R.color.taskrewardstu_000000_80));
        View view10 = this.mRootView;
        WheelView wheelView9 = view10 == null ? null : (WheelView) view10.findViewById(R.id.hour);
        if (wheelView9 != null) {
            wheelView9.setViewAdapter(defineTimeNumericWheelAdapter);
        }
        View view11 = this.mRootView;
        WheelView wheelView10 = view11 == null ? null : (WheelView) view11.findViewById(R.id.min);
        if (wheelView10 != null) {
            wheelView10.setViewAdapter(fiveStepWheelAdapter);
        }
        View view12 = this.mRootView;
        WheelView wheelView11 = view12 == null ? null : (WheelView) view12.findViewById(R.id.min);
        if (wheelView11 != null) {
            wheelView11.setCurrentItem(0);
        }
        View view13 = this.mRootView;
        WheelView wheelView12 = view13 != null ? (WheelView) view13.findViewById(R.id.hour) : null;
        if (wheelView12 != null) {
            wheelView12.setCurrentItem(0);
        }
        View view14 = this.mRootView;
        defineTimeNumericWheelAdapter.setPosition((view14 == null || (wheelView = (WheelView) view14.findViewById(R.id.hour)) == null) ? 0 : wheelView.getCurrentItem());
        View view15 = this.mRootView;
        if (view15 != null && (wheelView2 = (WheelView) view15.findViewById(R.id.min)) != null) {
            currentItem = wheelView2.getCurrentItem();
        }
        fiveStepWheelAdapter.setPosition(currentItem);
    }

    @Override
    protected int layoutId() {
        return R.layout.taskrewardstu_fragment_focus;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
