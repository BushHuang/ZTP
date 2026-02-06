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
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0011\u001a\u00020\nH\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/StartTimeDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "defaultTimeStampFromZero", "", "onStartTimeCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnStartTimeCallBackListener;", "(Landroid/content/Context;Ljava/lang/Long;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnStartTimeCallBackListener;)V", "MAXHOUR", "", "MINHOUR", "Ljava/lang/Long;", "hourWheelAdapter", "Lcom/xh/module/taskrewardstu/widget/wheel/DefineTimeNumericWheelAdapter;", "minWheelAdapter", "Lcom/xh/module/taskrewardstu/modules/usertask/adapter/FiveStepWheelAdapter;", "getContentResId", "getTitle", "", "initView", "", "initWheelData", "onConfirmClick", "setCurrentItem", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StartTimeDialog extends BaseDialog {
    private final int MAXHOUR;
    private final int MINHOUR;
    private final Long defaultTimeStampFromZero;
    private final DefineTimeNumericWheelAdapter hourWheelAdapter;
    private FiveStepWheelAdapter minWheelAdapter;
    private final OnStartTimeCallBackListener onStartTimeCallBackListener;

    public StartTimeDialog(Context context, Long l, OnStartTimeCallBackListener onStartTimeCallBackListener) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onStartTimeCallBackListener, "onStartTimeCallBackListener");
        this.defaultTimeStampFromZero = l;
        this.onStartTimeCallBackListener = onStartTimeCallBackListener;
        this.MAXHOUR = 23;
        this.hourWheelAdapter = new DefineTimeNumericWheelAdapter(context, this.MINHOUR, 23);
    }

    private final void initWheelData() {
        ((WheelView) findViewById(R.id.hour)).setCyclic(true);
        ((WheelView) findViewById(R.id.min)).setCyclic(true);
        this.hourWheelAdapter.setLabel("");
        this.hourWheelAdapter.setTextSize(24);
        this.hourWheelAdapter.setTextColor(ContextCompat.getColor(getContext(), R.color.taskrewardstu_000000_80));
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
        FiveStepWheelAdapter fiveStepWheelAdapter = new FiveStepWheelAdapter(context, arrayList);
        this.minWheelAdapter = fiveStepWheelAdapter;
        FiveStepWheelAdapter fiveStepWheelAdapter2 = null;
        if (fiveStepWheelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minWheelAdapter");
            fiveStepWheelAdapter = null;
        }
        fiveStepWheelAdapter.setTextSize(24);
        FiveStepWheelAdapter fiveStepWheelAdapter3 = this.minWheelAdapter;
        if (fiveStepWheelAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minWheelAdapter");
            fiveStepWheelAdapter3 = null;
        }
        fiveStepWheelAdapter3.setTextColor(ContextCompat.getColor(getContext(), R.color.taskrewardstu_000000_80));
        ((WheelView) findViewById(R.id.hour)).setViewAdapter(this.hourWheelAdapter);
        ((WheelView) findViewById(R.id.hour)).addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                StartTimeDialog.this.hourWheelAdapter.setPosition(((WheelView) StartTimeDialog.this.findViewById(R.id.hour)).getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
        ((WheelView) findViewById(R.id.min)).addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                FiveStepWheelAdapter fiveStepWheelAdapter4 = StartTimeDialog.this.minWheelAdapter;
                if (fiveStepWheelAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("minWheelAdapter");
                    fiveStepWheelAdapter4 = null;
                }
                fiveStepWheelAdapter4.setPosition(((WheelView) StartTimeDialog.this.findViewById(R.id.min)).getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
        WheelView wheelView = (WheelView) findViewById(R.id.min);
        FiveStepWheelAdapter fiveStepWheelAdapter4 = this.minWheelAdapter;
        if (fiveStepWheelAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minWheelAdapter");
        } else {
            fiveStepWheelAdapter2 = fiveStepWheelAdapter4;
        }
        wheelView.setViewAdapter(fiveStepWheelAdapter2);
        setCurrentItem();
    }

    private final void setCurrentItem() {
        int i;
        FiveStepWheelAdapter fiveStepWheelAdapter = null;
        if (this.defaultTimeStampFromZero != null) {
            ((WheelView) findViewById(R.id.hour)).setCurrentItem(TimeUtils.INSTANCE.getHourInt(this.defaultTimeStampFromZero.longValue()));
            this.hourWheelAdapter.setPosition(((WheelView) findViewById(R.id.hour)).getCurrentItem());
            ((WheelView) findViewById(R.id.min)).setCurrentItem(TimeUtils.INSTANCE.getMinuteInt(this.defaultTimeStampFromZero.longValue()) / 5);
            FiveStepWheelAdapter fiveStepWheelAdapter2 = this.minWheelAdapter;
            if (fiveStepWheelAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minWheelAdapter");
            } else {
                fiveStepWheelAdapter = fiveStepWheelAdapter2;
            }
            fiveStepWheelAdapter.setPosition(((WheelView) findViewById(R.id.min)).getCurrentItem());
            return;
        }
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(11);
        int i3 = calendar.get(12);
        if (i3 > 55) {
            i2++;
            i = 0;
        } else {
            i = (i3 / 5) + 1;
        }
        if (i2 > 23) {
            i2 = 23;
        }
        int i4 = i <= 11 ? i : 11;
        ((WheelView) findViewById(R.id.hour)).setCurrentItem(i2);
        ((WheelView) findViewById(R.id.min)).setCurrentItem(i4);
        this.hourWheelAdapter.setPosition(i2);
        FiveStepWheelAdapter fiveStepWheelAdapter3 = this.minWheelAdapter;
        if (fiveStepWheelAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minWheelAdapter");
        } else {
            fiveStepWheelAdapter = fiveStepWheelAdapter3;
        }
        fiveStepWheelAdapter.setPosition(i4);
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_start_time;
    }

    @Override
    protected String getTitle() {
        return "开始时间";
    }

    @Override
    protected void initView() {
        super.initView();
        initWheelData();
    }

    @Override
    protected void onConfirmClick() {
        super.onConfirmClick();
        this.onStartTimeCallBackListener.onStartTimeCallBack(TimeUtils.INSTANCE.toTimeStamp(((WheelView) findViewById(R.id.hour)).getCurrentItem(), ((WheelView) findViewById(R.id.min)).getCurrentItem() * 5));
    }
}
