package com.xh.module.taskrewardstu.modules.plan.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.plan.http.res.StudyPlanBean;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.StringExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "callBack", "Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter$CallBack;", "getCallBack", "()Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter$CallBack;", "setCallBack", "(Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter$CallBack;)V", "convert", "", "holder", "item", "loadPic", "CallBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyStudyPlanAdapter extends BaseQuickAdapter<StudyPlanBean, BaseViewHolder> {
    private CallBack callBack;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/adapter/MyStudyPlanAdapter$CallBack;", "", "goPlanDetail", "", "item", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;", "goPoP", "view", "Landroid/view/View;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack {
        void goPlanDetail(StudyPlanBean item);

        void goPoP(StudyPlanBean item, View view);
    }

    public MyStudyPlanAdapter() {
        super(R.layout.taskrewardstu_rcv_item_my_study_plan2, null, 2, 0 == true ? 1 : 0);
    }

    private final void loadPic(BaseViewHolder holder, StudyPlanBean item) {
        ImageView imageView;
        Context context = holder.itemView.getContext();
        if (2 == item.getPlanType()) {
            holder.getView(R.id.tv_process_real).setVisibility(0);
            ((ImageView) holder.getView(R.id.iv_photo)).setVisibility(8);
            imageView = (ImageView) holder.getView(R.id.iv_photo2);
        } else {
            holder.getView(R.id.tv_process_real).setVisibility(8);
            ((ImageView) holder.getView(R.id.iv_photo2)).setVisibility(8);
            imageView = (ImageView) holder.getView(R.id.iv_photo);
        }
        imageView.setVisibility(0);
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m1512constructorimpl(Glide.with(context).load(item.getImg()).placeholder(R.mipmap.taskrewardstu_ic_img_loading).error(R.mipmap.taskrewardstu_ic_img_loadingfail).into(imageView));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override
    protected void convert(BaseViewHolder holder, final StudyPlanBean item) {
        String strStringPlus;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        loadPic(holder, item);
        holder.setImageResource(R.id.iv_state, item.getStateRes());
        int i = R.id.tv_name;
        String planTitle = item.getPlanTitle();
        String str = "";
        if (planTitle == null) {
            planTitle = "";
        }
        holder.setText(i, planTitle);
        int i2 = R.id.tv_tip;
        String planSubTitle = item.getPlanSubTitle();
        if (planSubTitle == null) {
            planSubTitle = "";
        }
        holder.setText(i2, planSubTitle);
        String str2 = "完成进度 ";
        if (item.isWorking()) {
            holder.setText(R.id.tv_state, "进行中");
            ((FontAdjustTextView) holder.getView(R.id.tv_state)).setTextColor(ContextCompat.getColor(getContext(), R.color.taskrewardstu_3091F2_80));
            holder.getView(R.id.ll_bar).setSelected(false);
            holder.getView(R.id.tv_name).setSelected(false);
            StringBuilder sb = new StringBuilder();
            sb.append("完成进度 ");
            Double learnProgressRate = item.getLearnProgressRate();
            sb.append(learnProgressRate == null ? 0 : (int) (learnProgressRate.doubleValue() * 100));
            sb.append('%');
            strStringPlus = sb.toString();
        } else if (item.isFinished()) {
            holder.setText(R.id.tv_state, "已结束");
            ((FontAdjustTextView) holder.getView(R.id.tv_state)).setTextColor(ContextCompat.getColor(getContext(), R.color.taskrewardstu_000000_30));
            holder.getView(R.id.ll_bar).setSelected(true);
            holder.getView(R.id.tv_name).setSelected(true);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("完成进度 ");
            Double learnProgressRate2 = item.getLearnProgressRate();
            sb2.append(learnProgressRate2 == null ? 0 : (int) (learnProgressRate2.doubleValue() * 100));
            sb2.append('%');
            strStringPlus = sb2.toString();
        } else {
            holder.setText(R.id.tv_state, "未开始");
            ((FontAdjustTextView) holder.getView(R.id.tv_state)).setTextColor(ContextCompat.getColor(getContext(), R.color.libcommon_color_80_000000));
            holder.getView(R.id.ll_bar).setSelected(false);
            holder.getView(R.id.tv_name).setSelected(false);
            String startDate = item.getStartDate();
            if (startDate == null) {
                startDate = "";
            }
            strStringPlus = Intrinsics.stringPlus("开始时间", startDate);
        }
        if (2 == item.getPlanType()) {
            int i3 = R.id.tv_process_real;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("<u>");
            Double learnProgressRate3 = item.getLearnProgressRate();
            sb3.append(learnProgressRate3 != null ? (int) (learnProgressRate3.doubleValue() * 100) : 0);
            sb3.append("%</u>");
            holder.setText(i3, StringExtendKt.fromHtml(sb3.toString()));
            int i4 = R.id.tv_tip;
            String bookAuthor = item.getBookAuthor();
            if (bookAuthor == null || (string = StringsKt.trim((CharSequence) bookAuthor).toString()) == null) {
                string = "";
            }
            holder.setText(i4, string);
            int i5 = R.id.tv_description;
            String description = item.getDescription();
            if (description != null && (string2 = StringsKt.trim((CharSequence) description).toString()) != null) {
                str = string2;
            }
            holder.setText(i5, str);
            ViewExtendKt.visible(holder.getView(R.id.tv_description));
        } else {
            ViewExtendKt.gone(holder.getView(R.id.tv_description));
            str2 = strStringPlus;
        }
        holder.setText(R.id.tv_process, str2);
        ViewExtendKt.shakeClickNoMsg(holder.itemView, new Function1<View, Unit>() {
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
                CallBack callBack = MyStudyPlanAdapter.this.getCallBack();
                if (callBack == null) {
                    return;
                }
                callBack.goPlanDetail(item);
            }
        });
        ViewExtendKt.shakeClickNoMsg(holder.getView(R.id.tv_process_real), new Function1<View, Unit>() {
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
                CallBack callBack = MyStudyPlanAdapter.this.getCallBack();
                if (callBack == null) {
                    return;
                }
                callBack.goPoP(item, view);
            }
        });
        holder.setGone(R.id.v_space, item.isExiting());
        holder.setGone(R.id.tv_exiting, !item.isExiting());
    }

    public final CallBack getCallBack() {
        return this.callBack;
    }

    public final void setCallBack(CallBack callBack) {
        this.callBack = callBack;
    }
}
