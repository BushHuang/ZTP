package com.xh.module.taskrewardstu.modules.taskwards.dialog;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.module.taskrewardstu.modules.usertask.adapter.FiveStepWheelAdapter;
import com.xh.module.taskrewardstu.widget.wheel.DefineTimeNumericWheelAdapter;
import com.xh.module.taskrewardstu.widget.wheel.OnWheelScrollListener;
import com.xh.module.taskrewardstu.widget.wheel.WheelView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u0006H\u0002J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0002J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0006H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskChoiceContinueTimeDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog;", "()V", "callBack", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskChoiceContinueTimeDialog$Result;", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "defResult", "getDefResult", "()Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskChoiceContinueTimeDialog$Result;", "setDefResult", "(Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskChoiceContinueTimeDialog$Result;)V", "hourView", "Lcom/xh/module/taskrewardstu/widget/wheel/WheelView;", "getHourView", "()Lcom/xh/module/taskrewardstu/widget/wheel/WheelView;", "hourView$delegate", "Lkotlin/Lazy;", "minView", "getMinView", "minView$delegate", "minuteStepNum", "", "getDef", "getLayoutId", "initConfiguration", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initHour", "initListener", "initMin", "initView", "view", "Landroid/view/View;", "onConfirm", "Result", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskChoiceContinueTimeDialog extends BaseDialog {
    private Function1<? super Result, Unit> callBack;
    private Result defResult;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy hourView = LazyKt.lazy(new Function0<WheelView>() {
        {
            super(0);
        }

        @Override
        public final WheelView invoke() {
            return (WheelView) this.this$0.findViewById(R.id.hour);
        }
    });

    private final Lazy minView = LazyKt.lazy(new Function0<WheelView>() {
        {
            super(0);
        }

        @Override
        public final WheelView invoke() {
            return (WheelView) this.this$0.findViewById(R.id.min);
        }
    });
    private final int minuteStepNum = 5;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskChoiceContinueTimeDialog$Result;", "", "hour", "", "minute", "(II)V", "getHour", "()I", "getMinute", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {
        private final int hour;
        private final int minute;

        public Result(int i, int i2) {
            this.hour = i;
            this.minute = i2;
        }

        public static Result copy$default(Result result, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = result.hour;
            }
            if ((i3 & 2) != 0) {
                i2 = result.minute;
            }
            return result.copy(i, i2);
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public final Result copy(int hour, int minute) {
            return new Result(hour, minute);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.hour == result.hour && this.minute == result.minute;
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public int hashCode() {
            return (this.hour * 31) + this.minute;
        }

        public String toString() {
            return "Result(hour=" + this.hour + ", minute=" + this.minute + ')';
        }
    }

    private final Result getDef() {
        return new Result(0, 30);
    }

    private final WheelView getHourView() {
        return (WheelView) this.hourView.getValue();
    }

    private final WheelView getMinView() {
        return (WheelView) this.minView.getValue();
    }

    private final void initHour() {
        final WheelView hourView = getHourView();
        if (hourView == null) {
            return;
        }
        Context context = hourView.getContext();
        hourView.setCyclic(true);
        final DefineTimeNumericWheelAdapter defineTimeNumericWheelAdapter = new DefineTimeNumericWheelAdapter(context, 0, 23);
        defineTimeNumericWheelAdapter.setLabel("");
        defineTimeNumericWheelAdapter.setTextSize(24);
        defineTimeNumericWheelAdapter.setTextColor(ContextCompat.getColor(context, R.color.taskrewardstu_000000_80));
        hourView.setViewAdapter(defineTimeNumericWheelAdapter);
        hourView.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                defineTimeNumericWheelAdapter.setPosition(hourView.getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
    }

    private final void initMin() {
        final WheelView minView = getMinView();
        if (minView == null) {
            return;
        }
        Context context = minView.getContext();
        minView.setCyclic(true);
        ArrayList arrayList = new ArrayList();
        long j = this.minuteStepNum;
        long j2 = 0;
        if (j <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + j + '.');
        }
        long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0L, 55L, j);
        if (0 <= progressionLastElement) {
            while (true) {
                long j3 = j2 + j;
                arrayList.add(Long.valueOf(j2));
                if (j2 == progressionLastElement) {
                    break;
                } else {
                    j2 = j3;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final FiveStepWheelAdapter fiveStepWheelAdapter = new FiveStepWheelAdapter(context, arrayList);
        fiveStepWheelAdapter.setTextSize(24);
        fiveStepWheelAdapter.setTextColor(ContextCompat.getColor(context, R.color.taskrewardstu_000000_80));
        minView.setViewAdapter(fiveStepWheelAdapter);
        minView.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                fiveStepWheelAdapter.setPosition(minView.getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
    }

    private final void onConfirm() {
        WheelView minView;
        WheelView hourView = getHourView();
        if (hourView == null || (minView = getMinView()) == null) {
            return;
        }
        int currentItem = hourView.getCurrentItem();
        int currentItem2 = minView.getCurrentItem() * this.minuteStepNum;
        if (currentItem == 0 && currentItem2 == 0) {
            Function1<? super Result, Unit> function1 = this.callBack;
            if (function1 != null) {
                function1.invoke(null);
            }
        } else {
            Function1<? super Result, Unit> function12 = this.callBack;
            if (function12 != null) {
                function12.invoke(new Result(currentItem, currentItem2));
            }
        }
        dismissDialog();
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

    public final Function1<Result, Unit> getCallBack() {
        return this.callBack;
    }

    public final Result getDefResult() {
        return this.defResult;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_task_choice_continue_time;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.setDialogAnimation(R.style.TaskRewardStu_AnimNull);
    }

    @Override
    public void initListener() {
        super.initListener();
        View viewFindViewById = findViewById(R.id.tv_dialog_cancel);
        if (viewFindViewById != null) {
            ViewExtendKt.shakeClickNoMsg(viewFindViewById, new Function1<View, Unit>() {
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
                    TaskChoiceContinueTimeDialog.this.dismissDialog();
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.tv_dialog_confirm);
        if (viewFindViewById2 != null) {
            ViewExtendKt.shakeClickNoMsg(viewFindViewById2, new Function1<View, Unit>() {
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
                    TaskChoiceContinueTimeDialog.this.onConfirm();
                }
            });
        }
        View viewFindViewById3 = findViewById(R.id.tv_clear);
        if (viewFindViewById3 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(viewFindViewById3, new Function1<View, Unit>() {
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
                Function1<Result, Unit> callBack = TaskChoiceContinueTimeDialog.this.getCallBack();
                if (callBack != null) {
                    callBack.invoke(null);
                }
                TaskChoiceContinueTimeDialog.this.dismissDialog();
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initHour();
        initMin();
        Result def = this.defResult;
        if (def == null) {
            def = getDef();
        }
        WheelView hourView = getHourView();
        if (hourView != null) {
            hourView.setCurrentItem(def.getHour());
        }
        WheelView minView = getMinView();
        if (minView == null) {
            return;
        }
        minView.setCurrentItem(def.getMinute() / this.minuteStepNum);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallBack(Function1<? super Result, Unit> function1) {
        this.callBack = function1;
    }

    public final void setDefResult(Result result) {
        this.defResult = result;
    }
}
