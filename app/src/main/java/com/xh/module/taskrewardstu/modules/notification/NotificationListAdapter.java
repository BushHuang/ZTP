package com.xh.module.taskrewardstu.modules.notification;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.ext.TextViewExtKt;
import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0015¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/notification/NotificationListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationDTO;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationListAdapter extends BaseQuickAdapter<NotificationDTO, BaseViewHolder> {
    public NotificationListAdapter() {
        super(R.layout.taskrewardstu_item_notification, null, 2, null);
    }

    @Override
    protected void convert(BaseViewHolder holder, NotificationDTO item) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) holder.getView(R.id.tvDate);
        TextView textView2 = (TextView) holder.getView(R.id.tvContent);
        TextView textView3 = (TextView) holder.getView(R.id.tvMark);
        View view = holder.getView(R.id.dotView);
        Long createdDate = item.getCreatedDate();
        Boolean boolValueOf = null;
        textView.setText(createdDate == null ? null : DateExtendKt.formatToDateStr(createdDate.longValue(), "yyyy年MM月dd日"));
        boolean z = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(getItem(holder.getAbsoluteAdapterPosition() - 1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        NotificationDTO notificationDTO = (NotificationDTO) objM1512constructorimpl;
        if (notificationDTO != null) {
            boolValueOf = Boolean.valueOf(!Intrinsics.areEqual(r3, notificationDTO.getCreatedDate() != null ? DateExtendKt.formatToDateStr(r11.longValue(), "yyyy年MM月dd日") : null));
        }
        ViewExtendKt.show(textView, boolValueOf == null ? true : boolValueOf.booleanValue());
        textView2.setText(item.getContent());
        String colorText = item.getColorText();
        if (colorText != null) {
            TextViewExtKt.colorText$default(textView2, colorText, "#3091F2", null, 4, null);
        }
        ViewExtendKt.show(view, !(item.getRead() == null ? false : r11.booleanValue()));
        String remark = item.getRemark();
        String str = remark;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            ViewExtendKt.gone(textView3);
        } else {
            ViewExtendKt.visible(textView3);
            textView3.setText(Intrinsics.stringPlus("备注：", remark));
        }
    }
}
