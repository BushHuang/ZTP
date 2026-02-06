package com.xh.module.taskrewardstu.modules.clock;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.necer.entity.Lunar;
import com.necer.utils.LunarUtil;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.clock.event.ClockModelChangeEvent;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.clock.ClockTextView;
import com.xh.module.taskrewardstu.widget.clock.WatchBoardView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0005H\u0016J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\rH\u0014J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0007H\u0003J\b\u0010\u0016\u001a\u00020\rH\u0002J\b\u0010\u0017\u001a\u00020\rH\u0002J\b\u0010\u0018\u001a\u00020\rH\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/clock/ClockFullActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "clockModel", "", "currentShowDate", "Lorg/joda/time/LocalDate;", "getLayoutResId", "getWeekText", "", "date", "initDateView", "", "initListener", "initStatusBar", "initView", "onClockChangeEvent", "event", "Lcom/xh/module/taskrewardstu/modules/clock/event/ClockModelChangeEvent;", "onResume", "showLocalDate", "switchClockModel", "updateClock", "updateDate", "useEventBus", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClockFullActivity extends BaseActivity<BaseViewModel> {

    public static final Companion INSTANCE = new Companion(null);
    private static final String EXT_CLOCK_MODEL = "ext_clock_Model";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private int clockModel = 11;
    private LocalDate currentShowDate;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/clock/ClockFullActivity$Companion;", "", "()V", "EXT_CLOCK_MODEL", "", "open", "", "context", "Landroid/content/Context;", "clockModel", "", "(Landroid/content/Context;Ljava/lang/Integer;)V", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void open$default(Companion companion, Context context, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            companion.open(context, num);
        }

        public final void open(Context context, Integer clockModel) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ClockFullActivity.class);
            intent.putExtra("ext_clock_Model", clockModel);
            context.startActivity(intent);
        }
    }

    private final void initDateView() {
        updateDate();
        Function0<Unit> function0 = new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.updateDate();
            }
        };
        WatchBoardView watchBoardView = (WatchBoardView) _$_findCachedViewById(R.id.wbv);
        if (watchBoardView != null) {
            watchBoardView.setCallback(function0);
        }
        ClockTextView clockTextView = (ClockTextView) _$_findCachedViewById(R.id.ctv);
        if (clockTextView != null) {
            clockTextView.setCallback(function0);
        }
        updateClock();
    }

    private final void initListener() {
        ViewExtendKt.shakeClickNoMsg((LinearLayout) _$_findCachedViewById(R.id.ll_clock_exit), new Function1<View, Unit>() {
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
                ClockFullActivity.this.finish();
            }
        });
        ((LinearLayout) _$_findCachedViewById(R.id.ll_clock_model)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ClockFullActivity.m80initListener$lambda1(this.f$0, view);
            }
        });
    }

    private static final void m80initListener$lambda1(ClockFullActivity clockFullActivity, View view) {
        Intrinsics.checkNotNullParameter(clockFullActivity, "this$0");
        clockFullActivity.switchClockModel();
    }

    private final void showLocalDate(final LocalDate date) {
        runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                ClockFullActivity.m81showLocalDate$lambda2(date, this);
            }
        });
    }

    private static final void m81showLocalDate$lambda2(LocalDate localDate, ClockFullActivity clockFullActivity) {
        Intrinsics.checkNotNullParameter(localDate, "$date");
        Intrinsics.checkNotNullParameter(clockFullActivity, "this$0");
        Lunar lunar = LunarUtil.getLunar(localDate.getYear(), localDate.getMonthOfYear(), localDate.getDayOfMonth());
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) clockFullActivity._$_findCachedViewById(R.id.tv_time);
        if (fontAdjustTextView != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(localDate.getYear());
            sb.append((char) 24180);
            sb.append(localDate.getMonthOfYear());
            sb.append((char) 26376);
            sb.append(localDate.getDayOfMonth());
            sb.append((char) 26085);
            fontAdjustTextView.setText(sb.toString());
        }
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) clockFullActivity._$_findCachedViewById(R.id.tv_tip);
        if (fontAdjustTextView2 == null) {
            return;
        }
        fontAdjustTextView2.setText(clockFullActivity.getWeekText(localDate) + "  " + ((Object) lunar.lunarDayStr));
    }

    private final void switchClockModel() {
        EventBusUtil.send(new ClockModelChangeEvent(this.clockModel == 11 ? 10 : 11));
    }

    private final void updateClock() {
        WatchBoardView watchBoardView = (WatchBoardView) _$_findCachedViewById(R.id.wbv);
        if (watchBoardView != null) {
            ViewExtendKt.show(watchBoardView, this.clockModel == 11);
        }
        ClockTextView clockTextView = (ClockTextView) _$_findCachedViewById(R.id.ctv);
        if (clockTextView != null) {
            ViewExtendKt.show(clockTextView, this.clockModel == 10);
        }
        boolean z = this.clockModel == 11;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_clock_model);
        if (imageView != null) {
            imageView.setImageResource(z ? R.mipmap.taskrewardstu_ic_clock_number : R.mipmap.taskrewardstu_ic_clock_clock);
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_clock_model);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setText(z ? "数字时钟" : "表盘时钟");
    }

    private final void updateDate() {
        LocalDate localDateNow = LocalDate.now();
        LocalDate localDate = this.currentShowDate;
        boolean z = false;
        if (localDate != null && localDate.isEqual(LocalDate.now())) {
            z = true;
        }
        if (z) {
            return;
        }
        this.currentShowDate = localDateNow;
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now");
        showLocalDate(localDateNow);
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
        return R.layout.taskrewardstu_activity_clock_full;
    }

    public final String getWeekText(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int dayOfWeek = date.getDayOfWeek();
        return dayOfWeek != 1 ? dayOfWeek != 2 ? dayOfWeek != 3 ? dayOfWeek != 4 ? dayOfWeek != 5 ? dayOfWeek != 7 ? "星期六" : "星期日" : "星期五" : "星期四" : "星期三" : "星期二" : "星期一";
    }

    @Override
    public void initStatusBar() {
        ImmersionBar.with(this).statusBarDarkFont(false).transparentStatusBar().hideBar(BarHide.FLAG_HIDE_NAVIGATION_BAR).init();
    }

    @Override
    public void initView() {
        Intent intent = getIntent();
        if (intent != null) {
            this.clockModel = intent.getIntExtra("ext_clock_Model", this.clockModel);
        }
        initDateView();
        initListener();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClockChangeEvent(ClockModelChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.clockModel = event.getModel();
        updateClock();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateDate();
    }

    @Override
    public boolean useEventBus() {
        return true;
    }
}
