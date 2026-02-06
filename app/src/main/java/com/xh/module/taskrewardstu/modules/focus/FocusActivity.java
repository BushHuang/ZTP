package com.xh.module.taskrewardstu.modules.focus;

import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.modules.usertask.adapter.FiveStepWheelAdapter;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.FocusRippleView;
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

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\"\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0014J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\u0012\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/focus/FocusActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/modules/focus/FocusViewModel;", "()V", "name", "", "start", "", "startDate", "taskId", "time", "getLayoutResId", "", "initStatusBar", "", "initView", "initWheel", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onDestroy", "registerLiveData", "stop", "isEnd", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FocusActivity extends BaseActivity<FocusViewModel> {
    private String taskId;
    private long time;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private long start = System.currentTimeMillis();
    private long startDate = TimeUtils.INSTANCE.getStartOfToday();
    private String name = "专注";

    private final void initWheel() {
        WheelView wheelView = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView != null) {
            wheelView.setCyclic(true);
        }
        WheelView wheelView2 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView2 != null) {
            wheelView2.setCyclic(true);
        }
        WheelView wheelView3 = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView3 != null) {
            wheelView3.setDrawLine(false);
        }
        WheelView wheelView4 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView4 != null) {
            wheelView4.setDrawLine(false);
        }
        final DefineTimeNumericWheelAdapter defineTimeNumericWheelAdapter = new DefineTimeNumericWheelAdapter(getContext(), 0, 23);
        defineTimeNumericWheelAdapter.setItemHeight(getResources().getDimensionPixelOffset(R.dimen.dp_76));
        defineTimeNumericWheelAdapter.setLabel("");
        defineTimeNumericWheelAdapter.setDefaultSize(28);
        defineTimeNumericWheelAdapter.setSelectSize(40);
        FocusActivity focusActivity = this;
        defineTimeNumericWheelAdapter.setTextColor(ContextCompat.getColor(focusActivity, R.color.color_white));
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
        final FiveStepWheelAdapter fiveStepWheelAdapter = new FiveStepWheelAdapter(focusActivity, arrayList);
        fiveStepWheelAdapter.setItemHeight(getResources().getDimensionPixelOffset(R.dimen.dp_76));
        WheelView wheelView5 = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView5 != null) {
            wheelView5.addScrollingListener(new OnWheelScrollListener() {
                @Override
                public void onScrollingFinished(WheelView wheel) {
                    DefineTimeNumericWheelAdapter defineTimeNumericWheelAdapter2 = defineTimeNumericWheelAdapter;
                    WheelView wheelView6 = (WheelView) this._$_findCachedViewById(R.id.hour);
                    defineTimeNumericWheelAdapter2.setPosition(wheelView6 == null ? 0 : wheelView6.getCurrentItem());
                    if (defineTimeNumericWheelAdapter.getPosition() == 0) {
                        fiveStepWheelAdapter.getPosition();
                    }
                }

                @Override
                public void onScrollingStarted(WheelView wheel) {
                }
            });
        }
        WheelView wheelView6 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView6 != null) {
            wheelView6.addScrollingListener(new OnWheelScrollListener() {
                @Override
                public void onScrollingFinished(WheelView wheel) {
                    FiveStepWheelAdapter fiveStepWheelAdapter2 = fiveStepWheelAdapter;
                    WheelView wheelView7 = (WheelView) this._$_findCachedViewById(R.id.min);
                    fiveStepWheelAdapter2.setPosition(wheelView7 == null ? 0 : wheelView7.getCurrentItem());
                    if (defineTimeNumericWheelAdapter.getPosition() == 0) {
                        fiveStepWheelAdapter.getPosition();
                    }
                }

                @Override
                public void onScrollingStarted(WheelView wheel) {
                }
            });
        }
        fiveStepWheelAdapter.setDefaultSize(28);
        fiveStepWheelAdapter.setSelectSize(40);
        fiveStepWheelAdapter.setTextColor(ContextCompat.getColor(focusActivity, R.color.color_white));
        WheelView wheelView7 = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView7 != null) {
            wheelView7.setViewAdapter(defineTimeNumericWheelAdapter);
        }
        WheelView wheelView8 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView8 != null) {
            wheelView8.setViewAdapter(fiveStepWheelAdapter);
        }
        WheelView wheelView9 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView9 != null) {
            wheelView9.setCurrentItem(0);
        }
        WheelView wheelView10 = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView10 != null) {
            wheelView10.setCurrentItem(0);
        }
        WheelView wheelView11 = (WheelView) _$_findCachedViewById(R.id.hour);
        defineTimeNumericWheelAdapter.setPosition(wheelView11 == null ? 0 : wheelView11.getCurrentItem());
        WheelView wheelView12 = (WheelView) _$_findCachedViewById(R.id.min);
        fiveStepWheelAdapter.setPosition(wheelView12 != null ? wheelView12.getCurrentItem() : 0);
    }

    private static final void m82registerLiveData$lambda0(FocusActivity focusActivity, String str) {
        Intrinsics.checkNotNullParameter(focusActivity, "this$0");
        Intent intent = new Intent(focusActivity, (Class<?>) FocusEndActivity.class);
        intent.putExtra("PARAMS_TITLE", focusActivity.name);
        focusActivity.startActivity(intent);
        focusActivity.finish();
    }

    private static final void m83registerLiveData$lambda1(FocusActivity focusActivity, String str) {
        Intrinsics.checkNotNullParameter(focusActivity, "this$0");
        focusActivity.showToast(str);
        focusActivity.finish();
    }

    private final void stop(boolean isEnd) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((FocusViewModel) getMViewModel()).stopFocus(isEnd ? this.time : jCurrentTimeMillis - this.start, jCurrentTimeMillis, this.startDate, this.start, this.taskId, this.name);
    }

    static void stop$default(FocusActivity focusActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        focusActivity.stop(z);
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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
    public int getLayoutResId() {
        return R.layout.taskrewardstu_activity_focus;
    }

    @Override
    public void initStatusBar() {
        ImmersionBar.with(this).statusBarDarkFont(false).transparentStatusBar().hideBar(BarHide.FLAG_HIDE_NAVIGATION_BAR).init();
    }

    @Override
    public void initView() {
        Intent intent = getIntent();
        this.time = intent != null ? intent.getLongExtra("PARAMS_TIME", 120000L) : 120000L;
        Intent intent2 = getIntent();
        String stringExtra = intent2 == null ? null : intent2.getStringExtra("PARAMS_TITLE");
        if (stringExtra == null) {
            stringExtra = this.name;
        }
        this.name = stringExtra;
        Intent intent3 = getIntent();
        this.taskId = intent3 != null ? intent3.getStringExtra("PARAMS_ID") : null;
        FocusViewModel focusViewModel = (FocusViewModel) getMViewModel();
        long j = this.start;
        focusViewModel.stopFocus(0L, j, this.startDate, j, this.taskId, this.name);
        WheelView wheelView = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView != null) {
            wheelView.setWheelBackground(R.color.libcommon_color_transparent);
        }
        WheelView wheelView2 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView2 != null) {
            wheelView2.setWheelBackground(R.color.libcommon_color_transparent);
        }
        WheelView wheelView3 = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView3 != null) {
            wheelView3.setWheelForeground(R.color.libcommon_color_transparent);
        }
        WheelView wheelView4 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView4 != null) {
            wheelView4.setWheelForeground(R.color.libcommon_color_transparent);
        }
        WheelView wheelView5 = (WheelView) _$_findCachedViewById(R.id.hour);
        if (wheelView5 != null) {
            wheelView5.setShadowColor(0, 0, 0);
        }
        WheelView wheelView6 = (WheelView) _$_findCachedViewById(R.id.min);
        if (wheelView6 != null) {
            wheelView6.setShadowColor(0, 0, 0);
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_name);
        if (fontAdjustTextView != null) {
            fontAdjustTextView.setText(this.name);
        }
        FocusRippleView focusRippleView = (FocusRippleView) _$_findCachedViewById(R.id.ripple);
        if (focusRippleView != null) {
            focusRippleView.setTimeEnd(new FocusRippleView.IMaxTimeEndBack() {
                @Override
                public void timeEnd(long max, boolean showDialog) {
                    FocusActivity.stop$default(FocusActivity.this, false, 1, null);
                }
            });
        }
        if (0 == this.time) {
            FocusRippleView focusRippleView2 = (FocusRippleView) _$_findCachedViewById(R.id.ripple);
            if (focusRippleView2 != null) {
                ViewExtendKt.gone(focusRippleView2);
            }
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_stop)).setText("开始");
            ViewExtendKt.visible((FrameLayout) _$_findCachedViewById(R.id.wheels));
            initWheel();
        } else {
            ViewExtendKt.gone((FrameLayout) _$_findCachedViewById(R.id.wheels));
            FocusRippleView focusRippleView3 = (FocusRippleView) _$_findCachedViewById(R.id.ripple);
            if (focusRippleView3 != null) {
                ViewExtendKt.visible(focusRippleView3);
            }
            FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_time);
            if (fontAdjustTextView2 != null) {
                fontAdjustTextView2.setText((this.time / TimeUtils.INSTANCE.getMIN()) + "分钟");
            }
            FocusRippleView focusRippleView4 = (FocusRippleView) _$_findCachedViewById(R.id.ripple);
            if (focusRippleView4 != null) {
                focusRippleView4.setMaxTime(this.time / TimeUtils.INSTANCE.getSECOND());
            }
            FocusRippleView focusRippleView5 = (FocusRippleView) _$_findCachedViewById(R.id.ripple);
            if (focusRippleView5 != null) {
                focusRippleView5.start();
            }
        }
        FontAdjustTextView fontAdjustTextView3 = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_stop);
        if (fontAdjustTextView3 != null) {
            ViewExtendKt.shakeClickNoMsg(fontAdjustTextView3, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    if (!Intrinsics.areEqual(((FontAdjustTextView) FocusActivity.this._$_findCachedViewById(R.id.tv_stop)).getText().toString(), "开始")) {
                        Intent intent4 = new Intent(FocusActivity.this, (Class<?>) StopDialog.class);
                        intent4.putExtra("PARAMS_TITLE", FocusActivity.this.name);
                        FocusActivity.this.startActivityForResult(intent4, 0);
                        FocusActivity.this.overridePendingTransition(17432576, 17432577);
                        return;
                    }
                    WheelView wheelView7 = (WheelView) FocusActivity.this._$_findCachedViewById(R.id.hour);
                    int currentItem = wheelView7 == null ? 0 : wheelView7.getCurrentItem();
                    WheelView wheelView8 = (WheelView) FocusActivity.this._$_findCachedViewById(R.id.min);
                    FocusActivity.this.time = TimeUtils.INSTANCE.toTimeStamp(currentItem, (wheelView8 != null ? wheelView8.getCurrentItem() : 0) * 5);
                    if (0 == FocusActivity.this.time) {
                        FocusActivity.this.showToast("最小不可以为0分钟");
                        return;
                    }
                    ViewExtendKt.gone((FrameLayout) FocusActivity.this._$_findCachedViewById(R.id.wheels));
                    FocusRippleView focusRippleView6 = (FocusRippleView) FocusActivity.this._$_findCachedViewById(R.id.ripple);
                    if (focusRippleView6 != null) {
                        ViewExtendKt.visible(focusRippleView6);
                    }
                    ((FontAdjustTextView) FocusActivity.this._$_findCachedViewById(R.id.tv_stop)).setText("结束");
                    FontAdjustTextView fontAdjustTextView4 = (FontAdjustTextView) FocusActivity.this._$_findCachedViewById(R.id.tv_time);
                    if (fontAdjustTextView4 != null) {
                        fontAdjustTextView4.setText((FocusActivity.this.time / TimeUtils.INSTANCE.getMIN()) + "分钟");
                    }
                    FocusRippleView focusRippleView7 = (FocusRippleView) FocusActivity.this._$_findCachedViewById(R.id.ripple);
                    if (focusRippleView7 != null) {
                        focusRippleView7.setMaxTime(FocusActivity.this.time / TimeUtils.INSTANCE.getSECOND());
                    }
                    FocusRippleView focusRippleView8 = (FocusRippleView) FocusActivity.this._$_findCachedViewById(R.id.ripple);
                    if (focusRippleView8 == null) {
                        return;
                    }
                    focusRippleView8.start();
                }
            });
        }
        ViewExtendKt.shakeClickNoMsg((ImageView) _$_findCachedViewById(R.id.iv_close), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                if (Intrinsics.areEqual(((FontAdjustTextView) FocusActivity.this._$_findCachedViewById(R.id.tv_stop)).getText().toString(), "开始")) {
                    FocusActivity.this.finish();
                    return;
                }
                Intent intent4 = new Intent(FocusActivity.this, (Class<?>) StopDialog.class);
                intent4.putExtra("PARAMS_TITLE", FocusActivity.this.name);
                intent4.putExtra("PARAMS_CLOSE", true);
                FocusActivity.this.startActivityForResult(intent4, 0);
                FocusActivity.this.overridePendingTransition(17432576, 17432577);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        if (requestCode == 0) {
            stop(false);
        } else {
            if (requestCode != 1) {
                return;
            }
            stop$default(this, false, 1, null);
        }
    }

    @Override
    public void onBackPressed() {
        FontAdjustTextView fontAdjustTextView;
        if (Intrinsics.areEqual(((FontAdjustTextView) _$_findCachedViewById(R.id.tv_stop)).getText().toString(), "开始") || (fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_stop)) == null) {
            return;
        }
        fontAdjustTextView.performClick();
    }

    @Override
    protected void onDestroy() {
        FocusRippleView focusRippleView = (FocusRippleView) _$_findCachedViewById(R.id.ripple);
        if (focusRippleView != null) {
            focusRippleView.onDestroy();
        }
        super.onDestroy();
    }

    @Override
    public void registerLiveData() {
        super.registerLiveData();
        FocusActivity focusActivity = this;
        ((FocusViewModel) getMViewModel()).getStopStatus().observe(focusActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                FocusActivity.m82registerLiveData$lambda0(this.f$0, (String) obj);
            }
        });
        ((FocusViewModel) getMViewModel()).getErrorStatus().observe(focusActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                FocusActivity.m83registerLiveData$lambda1(this.f$0, (String) obj);
            }
        });
    }
}
