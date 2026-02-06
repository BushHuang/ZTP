package com.xuehai.launcher.control.v2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.DataRecyclerAdapter;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/PersonalControlTimeAdapter;", "Lcom/xuehai/launcher/common/adapter/DataRecyclerAdapter;", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "Lcom/xuehai/launcher/control/v2/adapter/PersonalControlTimeAdapter$PersonalAppControlTimeHolder;", "items", "", "(Ljava/util/Collection;)V", "onBindViewHolder", "", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "PersonalAppControlTimeHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalControlTimeAdapter extends DataRecyclerAdapter<ControlTimeEntity, PersonalAppControlTimeHolder> {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/PersonalControlTimeAdapter$PersonalAppControlTimeHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "personalAppControlTimeContentLayout", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "getPersonalAppControlTimeContentLayout", "()Landroid/widget/LinearLayout;", "personalAppControlTimeHolidayTv", "Landroid/widget/TextView;", "getPersonalAppControlTimeHolidayTv", "()Landroid/widget/TextView;", "personalAppControlTimeNameTv", "getPersonalAppControlTimeNameTv", "personalAppControlTimeStatusTv", "getPersonalAppControlTimeStatusTv", "setUp", "", "controlTimeEntity", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PersonalAppControlTimeHolder extends RecyclerView.ViewHolder {
        private final LinearLayout personalAppControlTimeContentLayout;
        private final TextView personalAppControlTimeHolidayTv;
        private final TextView personalAppControlTimeNameTv;
        private final TextView personalAppControlTimeStatusTv;

        public PersonalAppControlTimeHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.personalAppControlTimeNameTv = (TextView) view.findViewById(R.id.personalAppControlTimeNameTv);
            this.personalAppControlTimeStatusTv = (TextView) view.findViewById(R.id.personalAppControlTimeStatusTv);
            this.personalAppControlTimeContentLayout = (LinearLayout) view.findViewById(R.id.personalAppControlTimeContentLayout);
            this.personalAppControlTimeHolidayTv = (TextView) view.findViewById(R.id.personalAppControlTimeHolidayTv);
        }

        public final LinearLayout getPersonalAppControlTimeContentLayout() {
            return this.personalAppControlTimeContentLayout;
        }

        public final TextView getPersonalAppControlTimeHolidayTv() {
            return this.personalAppControlTimeHolidayTv;
        }

        public final TextView getPersonalAppControlTimeNameTv() {
            return this.personalAppControlTimeNameTv;
        }

        public final TextView getPersonalAppControlTimeStatusTv() {
            return this.personalAppControlTimeStatusTv;
        }

        public final void setUp(ControlTimeEntity controlTimeEntity) {
            Intrinsics.checkNotNullParameter(controlTimeEntity, "controlTimeEntity");
            if (controlTimeEntity.getDayRanges().size() == 0) {
                this.personalAppControlTimeHolidayTv.setText("暂无管控规则");
            } else {
                this.personalAppControlTimeHolidayTv.setText("节假日自动解除管控");
            }
            this.personalAppControlTimeContentLayout.removeAllViews();
            if (controlTimeEntity.getHideDetail()) {
                return;
            }
            this.personalAppControlTimeHolidayTv.setVisibility(controlTimeEntity.getHolidayAutoCancel() ? 0 : 8);
            for (final ControlTimeEntity.DayRange dayRange : controlTimeEntity.getDayRanges()) {
                LinearLayout linearLayout = this.personalAppControlTimeContentLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "personalAppControlTimeContentLayout");
                linearLayout.addView(ControlTimeHolderKt.controlTimeHolder(linearLayout, new Function2<ControlTimeHolder, ControlTimeHolder, Unit>() {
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
                        controlTimeHolder2.getControlTimeDaysTv().setText(dayRange.dayFormat());
                        controlTimeHolder2.getControlTimeDescTv().setText("每日禁用时段：" + controlTimeHolder.buildTimeDesc(dayRange.getTimeRanges()));
                    }
                }).getView());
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

    public PersonalControlTimeAdapter(Collection<ControlTimeEntity> collection) {
        super(collection);
    }

    @Override
    public void onBindViewHolder(PersonalAppControlTimeHolder holder, int position) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ControlTimeEntity item = getItem(position);
        holder.getPersonalAppControlTimeNameTv().setText(item != null ? item.getTitle() : null);
        TextView personalAppControlTimeStatusTv = holder.getPersonalAppControlTimeStatusTv();
        ControlStatus controlStatus = item != null ? item.getControlStatus() : null;
        int i = controlStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[controlStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    charSequence = "临时解禁至" + DateExtKt.toCloseTemporaryText(PersonControlStateEnum.INSTANCE.getCloseTemporaryTime(Integer.valueOf(PersonControlStateEnum.PERSON_OBEY.getCode()), Long.valueOf(item.getPersonDisableUntil()), Long.valueOf(item.getDisableUntil()), false));
                }
            }
        }
        personalAppControlTimeStatusTv.setText(charSequence);
        if (item != null) {
            holder.setUp(item);
        }
    }

    @Override
    public PersonalAppControlTimeHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.personal_app_control_time_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …time_item, parent, false)");
        return new PersonalAppControlTimeHolder(viewInflate);
    }
}
