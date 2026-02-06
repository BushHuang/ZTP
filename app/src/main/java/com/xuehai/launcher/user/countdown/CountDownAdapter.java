package com.xuehai.launcher.user.countdown;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.user.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/countdown/CountDownAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xuehai/launcher/data/CountDown;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CountDownAdapter extends BaseQuickAdapter<CountDown, BaseViewHolder> {
    public CountDownAdapter() {
        super(R.layout.item_countdown, null, 2, 0 == true ? 1 : 0);
    }

    @Override
    protected void convert(BaseViewHolder holder, CountDown item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.tvName, item.getExamName());
        int i = R.id.tvDesc;
        StringBuilder sb = new StringBuilder();
        sb.append("考试时间");
        String examDate = item.getExamDate();
        Intrinsics.checkNotNullExpressionValue(examDate, "item.examDate");
        sb.append(StringsKt.replace$default(examDate, "-", ".", false, 4, (Object) null));
        sb.append("，开启后，距离考试");
        sb.append(item.getCountDownDay());
        sb.append("天时，桌面显示倒计时。");
        holder.setText(i, sb.toString());
        ((ImageView) holder.getView(R.id.ivSwitch)).setSelected(item.isPersonalSwitchEnabled());
    }
}
