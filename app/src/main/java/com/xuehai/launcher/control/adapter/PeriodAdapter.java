package com.xuehai.launcher.control.adapter;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.daimajia.swipe.SwipeLayout;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.widget.TimePickerWidget;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.period.AppPeriodViewModel;
import com.zaze.utils.ZOnClickHelper;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.date.DateUtil;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.TimeZone;

public class PeriodAdapter extends BaseRecyclerAdapter<ControlEntity.PeriodsBean, GradeClassHourHolder> {
    private final String[] chinaNum;
    private boolean editable;
    private WeakReference<SwipeLayout> preSwipeLayoutRef;
    private TimePickerWidget timePickerWidget;
    private final AppPeriodViewModel viewModel;

    class GradeClassHourHolder extends RecyclerView.ViewHolder {
        View itemPeriodCenterRl;
        TextView itemPeriodDetailTv;
        TextView itemPeriodHourNameTv;
        LinearLayout itemPeriodRightLl;
        SwipeLayout itemPeriodSwipeLayout;

        public GradeClassHourHolder(View view) {
            super(view);
            this.itemPeriodHourNameTv = (TextView) PeriodAdapter.this.findView(view, R.id.control_period_name_tv);
            this.itemPeriodDetailTv = (TextView) PeriodAdapter.this.findView(view, R.id.control_period_detail_tv);
            this.itemPeriodRightLl = (LinearLayout) PeriodAdapter.this.findView(view, R.id.control_period_right_ll);
            this.itemPeriodCenterRl = PeriodAdapter.this.findView(view, R.id.control_period_center_rl);
            SwipeLayout swipeLayout = (SwipeLayout) PeriodAdapter.this.findView(view, R.id.control_period_swipe_layout);
            this.itemPeriodSwipeLayout = swipeLayout;
            swipeLayout.addDrag(SwipeLayout.DragEdge.Right, this.itemPeriodRightLl);
            this.itemPeriodSwipeLayout.setClickToClose(true);
            this.itemPeriodSwipeLayout.addSwipeListener(new SwipeLayout.SwipeListener() {
                @Override
                public void onClose(SwipeLayout swipeLayout2) {
                }

                @Override
                public void onHandRelease(SwipeLayout swipeLayout2, float f, float f2) {
                }

                @Override
                public void onOpen(SwipeLayout swipeLayout2) {
                    PeriodAdapter.this.closePreSwipeLayout(swipeLayout2);
                }

                @Override
                public void onStartClose(SwipeLayout swipeLayout2) {
                }

                @Override
                public void onStartOpen(SwipeLayout swipeLayout2) {
                }

                @Override
                public void onUpdate(SwipeLayout swipeLayout2, int i, int i2) {
                }
            });
            this.itemPeriodSwipeLayout.setShowMode(SwipeLayout.ShowMode.LayDown);
        }
    }

    public PeriodAdapter(Context context, Collection<ControlEntity.PeriodsBean> collection, AppPeriodViewModel appPeriodViewModel) {
        super(context, collection);
        this.preSwipeLayoutRef = null;
        this.editable = false;
        this.chinaNum = new String[]{"", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十"};
        this.viewModel = appPeriodViewModel;
        this.editable = Boolean.TRUE == appPeriodViewModel.getControlEditable().getValue();
    }

    private void closePreSwipeLayout(SwipeLayout swipeLayout) {
        SwipeLayout swipeLayout2;
        WeakReference<SwipeLayout> weakReference = this.preSwipeLayoutRef;
        if (weakReference != null && (swipeLayout2 = weakReference.get()) != null && swipeLayout2 != swipeLayout) {
            swipeLayout2.close();
        }
        this.preSwipeLayoutRef = new WeakReference<>(swipeLayout);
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
    public GradeClassHourHolder createViewHolder(View view) {
        return new GradeClassHourHolder(view);
    }

    public void dismiss() {
        TimePickerWidget timePickerWidget = this.timePickerWidget;
        if (timePickerWidget != null) {
            timePickerWidget.dismiss();
        }
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.control_period_item;
    }

    @Override
    public void onBindView(final GradeClassHourHolder gradeClassHourHolder, final ControlEntity.PeriodsBean periodsBean, int i) {
        gradeClassHourHolder.itemPeriodHourNameTv.setText(ZStringUtil.format("第%s节课", numToChina(i + 1)));
        gradeClassHourHolder.itemPeriodDetailTv.setText(ZStringUtil.format("%s - %s", DateUtil.timeMillisToString(periodsBean.getBeginTime(), "HH:mm", TimeZone.getDefault()), DateUtil.timeMillisToString(periodsBean.getEndTime(), "HH:mm", TimeZone.getDefault())));
        ZOnClickHelper.setOnClickListener(gradeClassHourHolder.itemPeriodCenterRl, new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (PeriodAdapter.this.editable) {
                    PeriodAdapter.this.viewModel.setModifyPeriods(periodsBean);
                    PeriodAdapter.this.viewModel.reqControlPolicy();
                    PeriodAdapter.this.closePreSwipeLayout(gradeClassHourHolder.itemPeriodSwipeLayout);
                }
            }
        });
        ZOnClickHelper.setOnClickListener(gradeClassHourHolder.itemPeriodRightLl, new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (PeriodAdapter.this.editable) {
                    PeriodAdapter.this.viewModel.deletePeriod(periodsBean.getId(), periodsBean.getVersion());
                }
            }
        });
        gradeClassHourHolder.itemPeriodSwipeLayout.setRightSwipeEnabled(this.editable);
    }

    public void setEditable(boolean z) {
        this.editable = z;
        notifyDataSetChanged();
    }
}
