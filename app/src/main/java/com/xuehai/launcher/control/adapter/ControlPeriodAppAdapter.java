package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.zaze.utils.ZOnClickHelper;
import java.util.Collection;

public class ControlPeriodAppAdapter extends BaseRecyclerAdapter<ControlEntity.ControlAppBean, PeriodAppHolder> {
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onClick(String str, String str2);
    }

    class PeriodAppHolder extends RecyclerView.ViewHolder {
        View controlPeriodAppDividerView;
        ImageView controlPeriodAppLogoIv;
        TextView controlPeriodAppNameTv;
        ImageView controlPeriodAppNextIv;

        PeriodAppHolder(View view) {
            super(view);
            this.controlPeriodAppLogoIv = (ImageView) ControlPeriodAppAdapter.this.findView(view, R.id.control_period_app_logo_iv);
            this.controlPeriodAppNameTv = (TextView) ControlPeriodAppAdapter.this.findView(view, R.id.control_period_app_name_tv);
            this.controlPeriodAppNextIv = (ImageView) ControlPeriodAppAdapter.this.findView(view, R.id.control_period_app_next_iv);
            this.controlPeriodAppDividerView = ControlPeriodAppAdapter.this.findView(view, R.id.control_period_app_divider_view);
        }
    }

    public ControlPeriodAppAdapter(Context context, Collection<ControlEntity.ControlAppBean> collection) {
        super(context, collection);
    }

    public void addOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.listener = onItemClickListener;
    }

    @Override
    public PeriodAppHolder createViewHolder(View view) {
        return new PeriodAppHolder(view);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_period_app_item;
    }

    @Override
    public void onBindView(PeriodAppHolder periodAppHolder, final ControlEntity.ControlAppBean controlAppBean, int i) {
        if (TextUtils.isEmpty(controlAppBean.getIconUrl())) {
            periodAppHolder.controlPeriodAppLogoIv.setImageBitmap(ApplicationManager.getAppDefaultLogo());
        } else {
            Glide.with(getContext()).load(controlAppBean.getIconUrl()).error(R.drawable.ic_app_logo_default).into(periodAppHolder.controlPeriodAppLogoIv);
        }
        periodAppHolder.controlPeriodAppNameTv.setText(controlAppBean.getAppName());
        ZOnClickHelper.setOnClickListener(periodAppHolder.itemView, new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ControlPeriodAppAdapter.this.listener != null) {
                    ControlPeriodAppAdapter.this.listener.onClick(controlAppBean.getAppName(), controlAppBean.getPackageName());
                }
            }
        });
        if (i == 0) {
            periodAppHolder.controlPeriodAppDividerView.setVisibility(8);
        } else {
            periodAppHolder.controlPeriodAppDividerView.setVisibility(0);
        }
    }
}
