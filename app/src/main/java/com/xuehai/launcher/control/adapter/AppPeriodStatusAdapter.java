package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.period.AppPeriodViewModel;
import com.zaze.utils.ZOnClickHelper;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.date.DateUtil;
import java.util.Collection;
import java.util.TimeZone;

public class AppPeriodStatusAdapter extends BaseRecyclerAdapter<ControlEntity.PeriodsBean, PeriodHolder> {
    private final String[] chinaNum;
    private boolean switchable;
    private final AppPeriodViewModel viewModel;

    class PeriodHolder extends RecyclerView.ViewHolder {
        TextView itemControlAppPeriodDetail;
        TextView itemControlAppPeriodName;
        ImageView itemControlAppPeriodStatus;

        public PeriodHolder(View view) {
            super(view);
            this.itemControlAppPeriodName = (TextView) AppPeriodStatusAdapter.this.findView(view, R.id.control_app_period_name);
            this.itemControlAppPeriodDetail = (TextView) AppPeriodStatusAdapter.this.findView(view, R.id.control_app_period_detail);
            this.itemControlAppPeriodStatus = (ImageView) AppPeriodStatusAdapter.this.findView(view, R.id.control_app_period_status);
        }
    }

    public AppPeriodStatusAdapter(Context context, Collection<ControlEntity.PeriodsBean> collection, AppPeriodViewModel appPeriodViewModel) {
        super(context, collection);
        this.switchable = false;
        this.chinaNum = new String[]{"", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十"};
        this.viewModel = appPeriodViewModel;
        this.switchable = Boolean.TRUE == appPeriodViewModel.getControlSwitchable().getValue();
    }

    private String numToChina(int i) {
        if (i <= 0) {
            return "";
        }
        if (i <= 10) {
            return this.chinaNum[i];
        }
        if (i < 20) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.chinaNum[r2.length - 1]);
            sb.append(this.chinaNum[i % 10]);
            return sb.toString();
        }
        if (i >= 100) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.chinaNum[i / 10]);
        sb2.append(this.chinaNum[r2.length - 1]);
        sb2.append(this.chinaNum[i % 10]);
        return sb2.toString();
    }

    @Override
    public PeriodHolder createViewHolder(View view) {
        return new PeriodHolder(view);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_app_period_status_item;
    }

    @Override
    public void onBindView(PeriodHolder periodHolder, final ControlEntity.PeriodsBean periodsBean, int i) {
        periodHolder.itemControlAppPeriodName.setText(ZStringUtil.format("第%s节课", numToChina(i + 1)));
        periodHolder.itemControlAppPeriodDetail.setText(ZStringUtil.format("%s-%s", DateUtil.timeMillisToString(periodsBean.getBeginTime(), "HH:mm", TimeZone.getDefault()), DateUtil.timeMillisToString(periodsBean.getEndTime(), "HH:mm", TimeZone.getDefault())));
        if (periodsBean.isOpen()) {
            periodHolder.itemControlAppPeriodStatus.setImageResource(R.mipmap.toggle_on_ic);
        } else {
            periodHolder.itemControlAppPeriodStatus.setImageResource(R.mipmap.toggle_off_ic);
        }
        ZOnClickHelper.setOnClickListener(periodHolder.itemControlAppPeriodStatus, new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (AppPeriodStatusAdapter.this.switchable) {
                    AppPeriodStatusAdapter.this.viewModel.changePeriodStatus(periodsBean);
                } else {
                    AppPeriodStatusAdapter.this.viewModel.toastMessage("暂无此权限");
                }
            }
        });
    }

    public void setSwitchable(boolean z) {
        this.switchable = z;
    }
}
