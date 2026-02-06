package com.xuehai.launcher.message.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.adapter.BaseOtherRecyclerAdapter;
import com.xuehai.launcher.common.adapter.BaseOtherViewHolder;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.widget.RoundBitmapDrawable;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.RippleUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.message.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001:\u0001\u0018B)\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ,\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0017\u001a\u00020\u0004H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/message/adapter/MessageAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseOtherRecyclerAdapter;", "", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "", "Lcom/xuehai/launcher/message/adapter/MessageAdapter$MessageCenterHolder;", "list", "", "format", "Ljava/text/SimpleDateFormat;", "(Ljava/util/List;Ljava/text/SimpleDateFormat;)V", "getFormat", "()Ljava/text/SimpleDateFormat;", "onItemClick", "Lkotlin/Function1;", "", "getOnItemClick", "()Lkotlin/jvm/functions/Function1;", "setOnItemClick", "(Lkotlin/jvm/functions/Function1;)V", "bindHolder", "holder", "value", "position", "MessageCenterHolder", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageAdapter extends BaseOtherRecyclerAdapter<Map.Entry<? extends AppNotification, ? extends Integer>, MessageCenterHolder> {
    private final SimpleDateFormat format;
    private Function1<? super Integer, Unit> onItemClick;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/message/adapter/MessageAdapter$MessageCenterHolder;", "Lcom/xuehai/launcher/common/adapter/BaseOtherViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "messageAppIconIv", "Landroid/widget/ImageView;", "getMessageAppIconIv", "()Landroid/widget/ImageView;", "messageAppNameTv", "Landroid/widget/TextView;", "getMessageAppNameTv", "()Landroid/widget/TextView;", "messageAppNoReadCountTv", "getMessageAppNoReadCountTv", "messageAppNotificationContentTv", "getMessageAppNotificationContentTv", "messageAppNotificationDivider", "getMessageAppNotificationDivider", "()Landroid/view/View;", "messageAppNotificationTimeTv", "getMessageAppNotificationTimeTv", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MessageCenterHolder extends BaseOtherViewHolder {
        private final ImageView messageAppIconIv;
        private final TextView messageAppNameTv;
        private final TextView messageAppNoReadCountTv;
        private final TextView messageAppNotificationContentTv;
        private final View messageAppNotificationDivider;
        private final TextView messageAppNotificationTimeTv;

        public MessageCenterHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = this.itemView.findViewById(R.id.messageAppIconIv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.messageAppIconIv)");
            this.messageAppIconIv = (ImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.messageAppNoReadCountTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.….messageAppNoReadCountTv)");
            this.messageAppNoReadCountTv = (TextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.messageAppNameTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.messageAppNameTv)");
            this.messageAppNameTv = (TextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.messageAppNotificationContentTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.…AppNotificationContentTv)");
            this.messageAppNotificationContentTv = (TextView) viewFindViewById4;
            View viewFindViewById5 = this.itemView.findViewById(R.id.messageAppNotificationTimeTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.…ageAppNotificationTimeTv)");
            this.messageAppNotificationTimeTv = (TextView) viewFindViewById5;
            View viewFindViewById6 = this.itemView.findViewById(R.id.messageAppNotificationDivider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "itemView.findViewById(R.…geAppNotificationDivider)");
            this.messageAppNotificationDivider = viewFindViewById6;
        }

        public final ImageView getMessageAppIconIv() {
            return this.messageAppIconIv;
        }

        public final TextView getMessageAppNameTv() {
            return this.messageAppNameTv;
        }

        public final TextView getMessageAppNoReadCountTv() {
            return this.messageAppNoReadCountTv;
        }

        public final TextView getMessageAppNotificationContentTv() {
            return this.messageAppNotificationContentTv;
        }

        public final View getMessageAppNotificationDivider() {
            return this.messageAppNotificationDivider;
        }

        public final TextView getMessageAppNotificationTimeTv() {
            return this.messageAppNotificationTimeTv;
        }
    }

    public MessageAdapter(List<Map.Entry<AppNotification, Integer>> list, SimpleDateFormat simpleDateFormat) {
        super(R.layout.message_item, list);
        Intrinsics.checkNotNullParameter(simpleDateFormat, "format");
        this.format = simpleDateFormat;
    }

    @Override
    public void bindHolder(BaseOtherViewHolder baseOtherViewHolder, Map.Entry<? extends AppNotification, ? extends Integer> entry, int i) {
        bindHolder((MessageCenterHolder) baseOtherViewHolder, (Map.Entry<? extends AppNotification, Integer>) entry, i);
    }

    public void bindHolder(MessageCenterHolder holder, Map.Entry<? extends AppNotification, Integer> value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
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
                Intrinsics.checkNotNullParameter(view2, "it");
                Function1<Integer, Unit> onItemClick = MessageAdapter.this.getOnItemClick();
                if (onItemClick != null) {
                    onItemClick.invoke(Integer.valueOf(position));
                }
            }
        });
        holder.getMessageAppIconIv().setImageDrawable(new RoundBitmapDrawable(ApplicationManager.getAppIconHasDefault(value.getKey().getMessagePackageName())));
        TextView messageAppNameTv = holder.getMessageAppNameTv();
        String appName = ApplicationManager.getAppShortcut(value.getKey().getMessagePackageName()).getAppName();
        if (appName == null) {
            appName = "未知";
        }
        messageAppNameTv.setText(appName);
        holder.getMessageAppNotificationTimeTv().setText(this.format.format(new Date(value.getKey().getMessageReceiveTime())));
        holder.getMessageAppNoReadCountTv().setVisibility(value.getValue().intValue() == 0 ? 8 : 0);
        holder.getMessageAppNoReadCountTv().setText(String.valueOf(value.getValue().intValue()));
        holder.getMessageAppNotificationContentTv().setText(value.getKey().getMessageContent());
        holder.itemView.setBackground(RippleUtil.getRippleDrawable(position == 0 ? getData().size() == 1 ? R.drawable.bg_white_radius_8 : R.drawable.bg_white_top_radius_8 : position == getData().size() - 1 ? R.drawable.bg_white_bottom_radius_8 : R.color.color_white, R.color.ripple_color_white));
        if (position == getData().size() - 1) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = DisplayUtil.dp2px(XhApplication.mContext, 24.0f);
            }
            holder.getMessageAppNotificationDivider().setVisibility(8);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        }
        holder.getMessageAppNotificationDivider().setVisibility(0);
    }

    public final SimpleDateFormat getFormat() {
        return this.format;
    }

    public final Function1<Integer, Unit> getOnItemClick() {
        return this.onItemClick;
    }

    public final void setOnItemClick(Function1<? super Integer, Unit> function1) {
        this.onItemClick = function1;
    }
}
