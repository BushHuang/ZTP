package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ControlModeEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.setting.ControlSettingViewModel;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0015H\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ControlModeAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/ControlModeEntity;", "Lcom/xuehai/launcher/control/adapter/ControlModeAdapter$ControlModeHolder;", "context", "Landroid/content/Context;", "dataList", "", "viewModel", "Lcom/xuehai/launcher/control/setting/ControlSettingViewModel;", "(Landroid/content/Context;Ljava/util/Collection;Lcom/xuehai/launcher/control/setting/ControlSettingViewModel;)V", "editable", "", "getEditable", "()Z", "setEditable", "(Z)V", "createViewHolder", "convertView", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "ControlModeHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlModeAdapter extends BaseRecyclerAdapter<ControlModeEntity, ControlModeHolder> {
    private boolean editable;
    private final ControlSettingViewModel viewModel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/control/adapter/ControlModeAdapter$ControlModeHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "controlModeDesc", "Landroid/widget/TextView;", "getControlModeDesc", "()Landroid/widget/TextView;", "controlModeName", "getControlModeName", "controlModeSplitLine", "getControlModeSplitLine", "()Landroid/view/View;", "controlModeStatus", "Landroid/widget/CheckBox;", "getControlModeStatus", "()Landroid/widget/CheckBox;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ControlModeHolder extends RecyclerView.ViewHolder {
        private final TextView controlModeDesc;
        private final TextView controlModeName;
        private final View controlModeSplitLine;
        private final CheckBox controlModeStatus;

        public ControlModeHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.controlModeName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.controlModeName)");
            this.controlModeName = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.controlModeStatus);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.controlModeStatus)");
            this.controlModeStatus = (CheckBox) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.controlModeDesc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.controlModeDesc)");
            this.controlModeDesc = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.controlModeSplitLine);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.controlModeSplitLine)");
            this.controlModeSplitLine = viewFindViewById4;
        }

        public final TextView getControlModeDesc() {
            return this.controlModeDesc;
        }

        public final TextView getControlModeName() {
            return this.controlModeName;
        }

        public final View getControlModeSplitLine() {
            return this.controlModeSplitLine;
        }

        public final CheckBox getControlModeStatus() {
            return this.controlModeStatus;
        }
    }

    public ControlModeAdapter(Context context, Collection<? extends ControlModeEntity> collection, ControlSettingViewModel controlSettingViewModel) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(controlSettingViewModel, "viewModel");
        this.viewModel = controlSettingViewModel;
        Boolean value = controlSettingViewModel.getControlEditable().getValue();
        this.editable = value == null ? false : value.booleanValue();
    }

    private static final void m649onBindView$lambda0(ControlModeAdapter controlModeAdapter, ControlModeEntity controlModeEntity, View view) {
        Intrinsics.checkNotNullParameter(controlModeAdapter, "this$0");
        Intrinsics.checkNotNullParameter(controlModeEntity, "$value");
        if (controlModeAdapter.editable) {
            controlModeAdapter.viewModel.modifyControlModel(controlModeEntity.getPlanId());
        } else {
            controlModeAdapter.viewModel.toastMessage("暂无此权限");
        }
    }

    @Override
    public ControlModeHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new ControlModeHolder(convertView);
    }

    public final boolean getEditable() {
        return this.editable;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_mode_item;
    }

    @Override
    public void onBindView(ControlModeHolder holder, final ControlModeEntity value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.itemView.setOnClickListener(null);
        holder.getControlModeName().setText(value.getName());
        holder.getControlModeStatus().setChecked(value.isUsing());
        holder.getControlModeDesc().setText(value.getDesc());
        if (!value.isUsing()) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    ControlModeAdapter.m649onBindView$lambda0(this.f$0, value, view);
                }
            });
        }
        if (position == getDataList().size() - 1) {
            holder.getControlModeSplitLine().setVisibility(4);
        } else {
            holder.getControlModeSplitLine().setVisibility(0);
        }
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }
}
