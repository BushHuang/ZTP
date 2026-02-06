package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.Period;
import com.xuehai.launcher.common.data.entity.PeriodConfig;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001(B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\rH\u0016J\u0006\u0010\u001d\u001a\u00020\nJ \u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u000e\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/SchoolControlPeriodConfigAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/PeriodConfig;", "Lcom/xuehai/launcher/control/v2/adapter/SchoolControlPeriodConfigAdapter$PeriodConfigHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/List;)V", "batchOperating", "", "itemCallback", "Lkotlin/Function2;", "", "", "getItemCallback", "()Lkotlin/jvm/functions/Function2;", "setItemCallback", "(Lkotlin/jvm/functions/Function2;)V", "itemSelectedCallback", "Lkotlin/Function1;", "getItemSelectedCallback", "()Lkotlin/jvm/functions/Function1;", "setItemSelectedCallback", "(Lkotlin/jvm/functions/Function1;)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "isBatchOperating", "onBindView", "holder", "value", "position", "rangeTimeText", "", "period", "Lcom/xuehai/launcher/common/data/entity/Period;", "switchBatchOperating", "isBatch", "PeriodConfigHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SchoolControlPeriodConfigAdapter extends BaseRecyclerAdapter<PeriodConfig, PeriodConfigHolder> {
    private boolean batchOperating;
    private Function2<? super PeriodConfig, ? super Integer, Unit> itemCallback;
    private Function1<? super Boolean, Unit> itemSelectedCallback;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/SchoolControlPeriodConfigAdapter$PeriodConfigHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "periodSwitch", "Landroid/widget/ImageView;", "getPeriodSwitch", "()Landroid/widget/ImageView;", "rangeTimeTv", "Landroid/widget/TextView;", "getRangeTimeTv", "()Landroid/widget/TextView;", "weekTv", "getWeekTv", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PeriodConfigHolder extends RecyclerView.ViewHolder {
        private final ImageView periodSwitch;
        private final TextView rangeTimeTv;
        private final TextView weekTv;

        public PeriodConfigHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.period_switch);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.period_switch)");
            this.periodSwitch = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.week_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.week_tv)");
            this.weekTv = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.range_time_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.range_time_tv)");
            this.rangeTimeTv = (TextView) viewFindViewById3;
        }

        public final ImageView getPeriodSwitch() {
            return this.periodSwitch;
        }

        public final TextView getRangeTimeTv() {
            return this.rangeTimeTv;
        }

        public final TextView getWeekTv() {
            return this.weekTv;
        }
    }

    public SchoolControlPeriodConfigAdapter(Context context, List<PeriodConfig> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    private final String rangeTimeText(Period period) {
        return DateTimeUtils.INSTANCE.getStrFromMin(period.getStart()) + " - " + DateTimeUtils.INSTANCE.getStrFromMin(period.getEnd());
    }

    @Override
    public PeriodConfigHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new PeriodConfigHolder(convertView);
    }

    public final Function2<PeriodConfig, Integer, Unit> getItemCallback() {
        return this.itemCallback;
    }

    public final Function1<Boolean, Unit> getItemSelectedCallback() {
        return this.itemSelectedCallback;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_school_control_period;
    }

    public final boolean getBatchOperating() {
        return this.batchOperating;
    }

    @Override
    public void onBindView(PeriodConfigHolder holder, final PeriodConfig value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        final ImageView periodSwitch = holder.getPeriodSwitch();
        ImageView imageView = periodSwitch;
        ViewExtKt.showView(imageView, Boolean.valueOf(this.batchOperating));
        periodSwitch.setSelected(value.getSelected());
        ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Object next;
                Intrinsics.checkNotNullParameter(view, "it");
                value.setSelected(!r5.getSelected());
                periodSwitch.setSelected(value.getSelected());
                Function1<Boolean, Unit> itemSelectedCallback = this.getItemSelectedCallback();
                if (itemSelectedCallback != null) {
                    Iterator<T> it = this.getDataList().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (!((PeriodConfig) next).getSelected()) {
                                break;
                            }
                        }
                    }
                    itemSelectedCallback.invoke(Boolean.valueOf(next == null));
                }
            }
        });
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        ViewExtKt.onClick(view, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Function2<PeriodConfig, Integer, Unit> itemCallback;
                Intrinsics.checkNotNullParameter(view2, "it");
                if (SchoolControlPeriodConfigAdapter.this.batchOperating || (itemCallback = SchoolControlPeriodConfigAdapter.this.getItemCallback()) == null) {
                    return;
                }
                itemCallback.invoke(value, Integer.valueOf(position));
            }
        });
        holder.getWeekTv().setText(value.dayText());
        holder.getRangeTimeTv().setText(rangeTimeText(value.getPeriods()));
    }

    public final void setItemCallback(Function2<? super PeriodConfig, ? super Integer, Unit> function2) {
        this.itemCallback = function2;
    }

    public final void setItemSelectedCallback(Function1<? super Boolean, Unit> function1) {
        this.itemSelectedCallback = function1;
    }

    public final void switchBatchOperating(boolean isBatch) {
        this.batchOperating = isBatch;
        notifyChangedAll();
    }
}
