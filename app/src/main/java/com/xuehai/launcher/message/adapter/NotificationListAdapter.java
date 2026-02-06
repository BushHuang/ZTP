package com.xuehai.launcher.message.adapter;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.daimajia.swipe.SwipeLayout;
import com.xuehai.launcher.common.adapter.BaseOtherRecyclerAdapter;
import com.xuehai.launcher.common.adapter.BaseOtherViewHolder;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.data.entity.BaseMessage;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.RippleUtil;
import com.xuehai.launcher.message.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\rH\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/message/adapter/NotificationListAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseOtherRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/BaseMessage;", "Lcom/xuehai/launcher/message/adapter/NotificationListAdapter$SelfNotificationViewHolder;", "data", "", "(Ljava/util/List;)V", "format", "Ljava/text/SimpleDateFormat;", "getFormat", "()Ljava/text/SimpleDateFormat;", "onItemClickListener", "Lkotlin/Function1;", "", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onItemDeleteListener", "getOnItemDeleteListener", "setOnItemDeleteListener", "bindHolder", "holder", "value", "position", "SelfNotificationViewHolder", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationListAdapter extends BaseOtherRecyclerAdapter<BaseMessage, SelfNotificationViewHolder> {
    private final SimpleDateFormat format;
    private Function1<? super Integer, Unit> onItemClickListener;
    private Function1<? super Integer, Unit> onItemDeleteListener;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010 \u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/message/adapter/NotificationListAdapter$SelfNotificationViewHolder;", "Lcom/xuehai/launcher/common/adapter/BaseOtherViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "messageApplicationSwipeLayout", "Lcom/daimajia/swipe/SwipeLayout;", "getMessageApplicationSwipeLayout", "()Lcom/daimajia/swipe/SwipeLayout;", "messageClAppNotificationContent", "getMessageClAppNotificationContent", "()Landroid/view/View;", "messageGroupAppNotificationNeedGone", "Landroidx/constraintlayout/widget/Group;", "getMessageGroupAppNotificationNeedGone", "()Landroidx/constraintlayout/widget/Group;", "messageLlAppNotificationDelete", "Landroid/widget/FrameLayout;", "getMessageLlAppNotificationDelete", "()Landroid/widget/FrameLayout;", "messageTvAppNotificationContent", "Landroid/widget/TextView;", "getMessageTvAppNotificationContent", "()Landroid/widget/TextView;", "messageTvAppNotificationDelete", "getMessageTvAppNotificationDelete", "messageTvAppNotificationReadStatus", "Landroid/widget/ImageView;", "getMessageTvAppNotificationReadStatus", "()Landroid/widget/ImageView;", "messageTvAppNotificationTime", "getMessageTvAppNotificationTime", "messageTvAppNotificationTitle", "getMessageTvAppNotificationTitle", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SelfNotificationViewHolder extends BaseOtherViewHolder {
        private final SwipeLayout messageApplicationSwipeLayout;
        private final View messageClAppNotificationContent;
        private final Group messageGroupAppNotificationNeedGone;
        private final FrameLayout messageLlAppNotificationDelete;
        private final TextView messageTvAppNotificationContent;
        private final TextView messageTvAppNotificationDelete;
        private final ImageView messageTvAppNotificationReadStatus;
        private final TextView messageTvAppNotificationTime;
        private final TextView messageTvAppNotificationTitle;

        public SelfNotificationViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = this.itemView.findViewById(R.id.messageTvAppNotificationTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.…geTvAppNotificationTitle)");
            this.messageTvAppNotificationTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.messageTvAppNotificationReadStatus);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.…ppNotificationReadStatus)");
            this.messageTvAppNotificationReadStatus = (ImageView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.messageTvAppNotificationTime);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.…ageTvAppNotificationTime)");
            this.messageTvAppNotificationTime = (TextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.messageTvAppNotificationContent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.…TvAppNotificationContent)");
            this.messageTvAppNotificationContent = (TextView) viewFindViewById4;
            View viewFindViewById5 = this.itemView.findViewById(R.id.messageGroupAppNotificationNeedGone);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.…pAppNotificationNeedGone)");
            this.messageGroupAppNotificationNeedGone = (Group) viewFindViewById5;
            View viewFindViewById6 = this.itemView.findViewById(R.id.messageApplicationSwipeLayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "itemView.findViewById(R.…geApplicationSwipeLayout)");
            this.messageApplicationSwipeLayout = (SwipeLayout) viewFindViewById6;
            View viewFindViewById7 = this.itemView.findViewById(R.id.messageTvAppNotificationDelete);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "itemView.findViewById(R.…eTvAppNotificationDelete)");
            this.messageTvAppNotificationDelete = (TextView) viewFindViewById7;
            View viewFindViewById8 = this.itemView.findViewById(R.id.messageLlAppNotificationDelete);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "itemView.findViewById(R.…eLlAppNotificationDelete)");
            this.messageLlAppNotificationDelete = (FrameLayout) viewFindViewById8;
            View viewFindViewById9 = this.itemView.findViewById(R.id.messageClAppNotificationContent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "itemView.findViewById(R.…ClAppNotificationContent)");
            this.messageClAppNotificationContent = viewFindViewById9;
            this.messageApplicationSwipeLayout.addDrag(SwipeLayout.DragEdge.Right, this.messageLlAppNotificationDelete);
            this.messageApplicationSwipeLayout.setClickToClose(true);
            this.messageApplicationSwipeLayout.setShowMode(SwipeLayout.ShowMode.LayDown);
            this.messageClAppNotificationContent.setBackground(RippleUtil.getRippleDrawable(R.drawable.bg_white_radius_8, R.color.ripple_color_white));
        }

        public final SwipeLayout getMessageApplicationSwipeLayout() {
            return this.messageApplicationSwipeLayout;
        }

        public final View getMessageClAppNotificationContent() {
            return this.messageClAppNotificationContent;
        }

        public final Group getMessageGroupAppNotificationNeedGone() {
            return this.messageGroupAppNotificationNeedGone;
        }

        public final FrameLayout getMessageLlAppNotificationDelete() {
            return this.messageLlAppNotificationDelete;
        }

        public final TextView getMessageTvAppNotificationContent() {
            return this.messageTvAppNotificationContent;
        }

        public final TextView getMessageTvAppNotificationDelete() {
            return this.messageTvAppNotificationDelete;
        }

        public final ImageView getMessageTvAppNotificationReadStatus() {
            return this.messageTvAppNotificationReadStatus;
        }

        public final TextView getMessageTvAppNotificationTime() {
            return this.messageTvAppNotificationTime;
        }

        public final TextView getMessageTvAppNotificationTitle() {
            return this.messageTvAppNotificationTitle;
        }
    }

    public NotificationListAdapter(List<BaseMessage> list) {
        super(R.layout.message_notification_app_item, list);
        Intrinsics.checkNotNullParameter(list, "data");
        this.format = new SimpleDateFormat("yyyy/MM/dd HH:mm");
    }

    @Override
    public void bindHolder(SelfNotificationViewHolder holder, BaseMessage value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getMessageTvAppNotificationTitle().setText(value.getMessageTitle());
        holder.getMessageTvAppNotificationContent().setText(value.getMessageContent());
        holder.getMessageTvAppNotificationReadStatus().setVisibility(value.isMessageRead() ? 8 : 0);
        holder.getMessageTvAppNotificationTime().setText(this.format.format(new Date(value.getMessageReceiveTime())));
        ViewExtKt.onClick(holder.getMessageClAppNotificationContent(), new Function1<View, Unit>() {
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
                Function1<Integer, Unit> onItemClickListener = NotificationListAdapter.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.invoke(Integer.valueOf(position));
                }
            }
        });
        ViewExtKt.onClick(holder.getMessageTvAppNotificationDelete(), new Function1<View, Unit>() {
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
                Function1<Integer, Unit> onItemDeleteListener = NotificationListAdapter.this.getOnItemDeleteListener();
                if (onItemDeleteListener != null) {
                    onItemDeleteListener.invoke(Integer.valueOf(position));
                }
            }
        });
        if (!(value instanceof AppNotification)) {
            holder.getMessageApplicationSwipeLayout().setSwipeEnabled(false);
            holder.getMessageGroupAppNotificationNeedGone().setVisibility(0);
            return;
        }
        holder.getMessageApplicationSwipeLayout().setSwipeEnabled(true);
        if (Intrinsics.areEqual(((AppNotification) value).getPackageName(), BaseApplication.INSTANCE.getInstance().getPackageName())) {
            holder.getMessageGroupAppNotificationNeedGone().setVisibility(8);
        } else {
            holder.getMessageGroupAppNotificationNeedGone().setVisibility(0);
        }
    }

    public final SimpleDateFormat getFormat() {
        return this.format;
    }

    public final Function1<Integer, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final Function1<Integer, Unit> getOnItemDeleteListener() {
        return this.onItemDeleteListener;
    }

    public final void setOnItemClickListener(Function1<? super Integer, Unit> function1) {
        this.onItemClickListener = function1;
    }

    public final void setOnItemDeleteListener(Function1<? super Integer, Unit> function1) {
        this.onItemDeleteListener = function1;
    }
}
