package com.xh.module.taskrewardstu.modules.message;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.helper.UserRelationHelper;
import com.xh.module.taskrewardstu.http.response.MessageDto;
import com.xh.module.taskrewardstu.manager.UserManager;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.response.libcommon.avatar.LibUserAvatarHelper;
import com.xh.response.libcommon.manager.LibUserManager;
import com.xh.response.libcommon.widget.SwipeMenuLayout;
import com.xuehai.provider.utils.TextAvatarDrawable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/MessageListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "isToday", "", "(Z)V", "convert", "", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageListAdapter extends BaseQuickAdapter<MessageDto, BaseViewHolder> {
    private final boolean isToday;

    public MessageListAdapter(boolean z) {
        super(R.layout.taskrewardstu_item_message_list, null, 2, null);
        this.isToday = z;
    }

    @Override
    protected void convert(BaseViewHolder holder, MessageDto item) {
        Unit unit;
        String relationTitle;
        Object objM1512constructorimpl;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) holder.getView(R.id.swipeMenuLayout);
        TextView textView = (TextView) holder.getView(R.id.tvDesc);
        TextView textView2 = (TextView) holder.getView(R.id.tvTime);
        ImageView imageView = (ImageView) holder.getView(R.id.ivHeader);
        TextView textView3 = (TextView) holder.getView(R.id.tvContent);
        swipeMenuLayout.setSwipeEnable(this.isToday && Intrinsics.areEqual(item.getUserId(), LibUserManager.INSTANCE.get().getUserId()));
        UserRelationHelper userRelationHelper = UserRelationHelper.INSTANCE;
        Long userId = item.getUserId();
        if (userId == null) {
            str = "";
            if (imageView != null) {
                imageView.setImageDrawable(new TextAvatarDrawable("", 0L));
            }
        } else {
            if (!userRelationHelper.checkIsChild(userId.longValue())) {
                UserRelationHelper.RelationDto relation = userRelationHelper.getRelation(userId.longValue());
                String str2 = "家长";
                if (relation != null && (relationTitle = relation.getRelationTitle()) != null) {
                    str2 = relationTitle;
                }
                int resByTitle = LibUserAvatarHelper.INSTANCE.getResByTitle(str2);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (imageView == null) {
                        unit = null;
                    } else {
                        imageView.setImageResource(resByTitle);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1512constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                textView.setText(str2);
                textView3.setText(item.getContent());
                textView2.setText(TimeUtils.INSTANCE.formatMessageDateTimeText(item.getCreateTime()));
            }
            long jLongValue = userId.longValue();
            try {
                Result.Companion companion3 = Result.INSTANCE;
                String userName = UserManager.getInstance().getUserName();
                if (userName == null) {
                    userName = "孩子";
                }
                objM1512constructorimpl = Result.m1512constructorimpl(userName);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th2));
            }
            str = (String) (Result.m1518isFailureimpl(objM1512constructorimpl) ? "孩子" : objM1512constructorimpl);
            if (imageView != null) {
                imageView.setImageDrawable(new TextAvatarDrawable(str, jLongValue));
            }
        }
        textView.setText(str);
        textView3.setText(item.getContent());
        textView2.setText(TimeUtils.INSTANCE.formatMessageDateTimeText(item.getCreateTime()));
    }
}
