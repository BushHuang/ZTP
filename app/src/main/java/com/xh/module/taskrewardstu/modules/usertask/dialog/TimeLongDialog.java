package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.adapter.FiveStepWheelAdapter;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.wheel.DefineTimeNumericWheelAdapter;
import com.xh.module.taskrewardstu.widget.wheel.OnWheelScrollListener;
import com.xh.module.taskrewardstu.widget.wheel.WheelView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\nH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/TimeLongDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "defaultTimeLong", "", "onTimeLongCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnTimeLongCallBackListener;", "(Landroid/content/Context;Ljava/lang/Long;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnTimeLongCallBackListener;)V", "MAXHOUR", "", "MINHOUR", "Ljava/lang/Long;", "getContentResId", "getTitle", "", "initView", "", "initWheelData", "onConfirmClick", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TimeLongDialog extends BaseDialog {
    private final int MAXHOUR;
    private final int MINHOUR;
    private final Long defaultTimeLong;
    private final OnTimeLongCallBackListener onTimeLongCallBackListener;

    public TimeLongDialog(Context context, Long l, OnTimeLongCallBackListener onTimeLongCallBackListener) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onTimeLongCallBackListener, "onTimeLongCallBackListener");
        this.defaultTimeLong = l;
        this.onTimeLongCallBackListener = onTimeLongCallBackListener;
        this.MAXHOUR = 23;
    }

    private final void initWheelData() {
        ((WheelView) findViewById(R.id.hour)).setCyclic(true);
        ((WheelView) findViewById(R.id.min)).setCyclic(true);
        final DefineTimeNumericWheelAdapter defineTimeNumericWheelAdapter = new DefineTimeNumericWheelAdapter(getContext(), this.MINHOUR, this.MAXHOUR);
        defineTimeNumericWheelAdapter.setLabel("");
        defineTimeNumericWheelAdapter.setTextSize(24);
        defineTimeNumericWheelAdapter.setTextColor(ContextCompat.getColor(getContext(), R.color.taskrewardstu_000000_80));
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
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final FiveStepWheelAdapter fiveStepWheelAdapter = new FiveStepWheelAdapter(context, arrayList);
        ((WheelView) findViewById(R.id.hour)).addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                defineTimeNumericWheelAdapter.setPosition(((WheelView) this.findViewById(R.id.hour)).getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
        ((WheelView) findViewById(R.id.min)).addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                fiveStepWheelAdapter.setPosition(((WheelView) this.findViewById(R.id.min)).getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
        fiveStepWheelAdapter.setTextSize(24);
        fiveStepWheelAdapter.setTextColor(ContextCompat.getColor(getContext(), R.color.taskrewardstu_000000_80));
        ((WheelView) findViewById(R.id.hour)).setViewAdapter(defineTimeNumericWheelAdapter);
        ((WheelView) findViewById(R.id.min)).setViewAdapter(fiveStepWheelAdapter);
        if (this.defaultTimeLong == null) {
            ((WheelView) findViewById(R.id.min)).setCurrentItem(6);
            ((WheelView) findViewById(R.id.hour)).setCurrentItem(0);
            defineTimeNumericWheelAdapter.setPosition(((WheelView) findViewById(R.id.hour)).getCurrentItem());
            fiveStepWheelAdapter.setPosition(((WheelView) findViewById(R.id.min)).getCurrentItem());
            return;
        }
        ((WheelView) findViewById(R.id.hour)).setCurrentItem(TimeUtils.INSTANCE.getHourInt(this.defaultTimeLong.longValue()));
        ((WheelView) findViewById(R.id.min)).setCurrentItem(TimeUtils.INSTANCE.getMinuteInt(this.defaultTimeLong.longValue()) / 5);
        defineTimeNumericWheelAdapter.setPosition(((WheelView) findViewById(R.id.hour)).getCurrentItem());
        fiveStepWheelAdapter.setPosition(((WheelView) findViewById(R.id.min)).getCurrentItem());
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_time_long;
    }

    @Override
    protected String getTitle() {
        return "持续时长";
    }

    @Override
    protected void initView() {
        super.initView();
        initWheelData();
    }

    @Override
    protected void onConfirmClick() {
        super.onConfirmClick();
        int currentItem = ((WheelView) findViewById(R.id.min)).getCurrentItem();
        this.onTimeLongCallBackListener.onTimeLongConfirm(TimeUtils.INSTANCE.toTimeStamp(((WheelView) findViewById(R.id.hour)).getCurrentItem(), currentItem * 5));
    }
}
