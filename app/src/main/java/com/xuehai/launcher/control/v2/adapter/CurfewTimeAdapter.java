package com.xuehai.launcher.control.v2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.DataRecyclerAdapter;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/CurfewTimeAdapter;", "Lcom/xuehai/launcher/common/adapter/DataRecyclerAdapter;", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "Lcom/xuehai/launcher/control/v2/adapter/CurfewTimeAdapter$CurfewHolder;", "items", "", "(Ljava/util/Collection;)V", "onBindViewHolder", "", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "CurfewHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CurfewTimeAdapter extends DataRecyclerAdapter<ControlTimeEntity, CurfewHolder> {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/CurfewTimeAdapter$CurfewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "curfewTimeContentLayout", "Landroid/widget/LinearLayout;", "getCurfewTimeContentLayout", "()Landroid/widget/LinearLayout;", "curfewTimeEmptyTv", "Landroid/widget/TextView;", "getCurfewTimeEmptyTv", "()Landroid/widget/TextView;", "curfewTimeNameTv", "getCurfewTimeNameTv", "curfewTimeStatusTv", "getCurfewTimeStatusTv", "setUp", "", "controlTimeEntity", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CurfewHolder extends RecyclerView.ViewHolder {
        private final LinearLayout curfewTimeContentLayout;
        private final TextView curfewTimeEmptyTv;
        private final TextView curfewTimeNameTv;
        private final TextView curfewTimeStatusTv;

        public CurfewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.curfewTimeNameTv = (TextView) view.findViewById(R.id.curfewTimeNameTv);
            this.curfewTimeStatusTv = (TextView) view.findViewById(R.id.curfewTimeStatusTv);
            this.curfewTimeContentLayout = (LinearLayout) view.findViewById(R.id.curfewTimeContentLayout);
            this.curfewTimeEmptyTv = (TextView) view.findViewById(R.id.curfewTimeEmptyTv);
        }

        public final LinearLayout getCurfewTimeContentLayout() {
            return this.curfewTimeContentLayout;
        }

        public final TextView getCurfewTimeEmptyTv() {
            return this.curfewTimeEmptyTv;
        }

        public final TextView getCurfewTimeNameTv() {
            return this.curfewTimeNameTv;
        }

        public final TextView getCurfewTimeStatusTv() {
            return this.curfewTimeStatusTv;
        }

        public final void setUp(ControlTimeEntity controlTimeEntity) {
            Intrinsics.checkNotNullParameter(controlTimeEntity, "controlTimeEntity");
            LinearLayout linearLayout = this.curfewTimeContentLayout;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            TextView textView = this.curfewTimeEmptyTv;
            if (textView != null) {
                ViewExtKt.showView(textView, Boolean.valueOf(controlTimeEntity.getHideDetail()));
            }
            if (controlTimeEntity.getHideDetail()) {
                return;
            }
            for (final ControlTimeEntity.DayRange dayRange : controlTimeEntity.getDayRanges()) {
                LinearLayout linearLayout2 = this.curfewTimeContentLayout;
                if (linearLayout2 != null) {
                    linearLayout2.addView(ControlTimeHolderKt.controlTimeHolder(linearLayout2, new Function2<ControlTimeHolder, ControlTimeHolder, Unit>() {
                        {
                            super(2);
                        }

                        @Override
                        public Unit invoke(ControlTimeHolder controlTimeHolder, ControlTimeHolder controlTimeHolder2) {
                            invoke2(controlTimeHolder, controlTimeHolder2);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(ControlTimeHolder controlTimeHolder, ControlTimeHolder controlTimeHolder2) {
                            Intrinsics.checkNotNullParameter(controlTimeHolder, "$this$controlTimeHolder");
                            Intrinsics.checkNotNullParameter(controlTimeHolder2, "it");
                            controlTimeHolder2.getControlTimeDaysTv().setVisibility(8);
                            controlTimeHolder2.getControlTimeDescTv().setText(controlTimeHolder.buildTimeDesc(dayRange.getTimeRanges()));
                        }
                    }).getView());
                }
            }
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ControlStatus.values().length];
            iArr[ControlStatus.OPEN_CONTROL.ordinal()] = 1;
            iArr[ControlStatus.CLOSE_CONTROL.ordinal()] = 2;
            iArr[ControlStatus.PAUSE_CONTROL.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CurfewTimeAdapter(Collection<ControlTimeEntity> collection) {
        super(collection);
    }

    @Override
    public void onBindViewHolder(CurfewHolder holder, int position) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ControlTimeEntity item = getItem(position);
        TextView curfewTimeNameTv = holder.getCurfewTimeNameTv();
        if (curfewTimeNameTv != null) {
            curfewTimeNameTv.setText(item != null ? item.getTitle() : null);
        }
        TextView curfewTimeStatusTv = holder.getCurfewTimeStatusTv();
        if (curfewTimeStatusTv != null) {
            ControlStatus controlStatus = item != null ? item.getControlStatus() : null;
            int i = controlStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[controlStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        charSequence = "临时解禁至" + DateExtKt.toCloseTemporaryText(item.getDisableUntil());
                    }
                }
            }
            curfewTimeStatusTv.setText(charSequence);
        }
        if (item != null) {
            holder.setUp(item);
        }
    }

    @Override
    public CurfewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.curfew_time_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…time_item, parent, false)");
        return new CurfewHolder(viewInflate);
    }
}
