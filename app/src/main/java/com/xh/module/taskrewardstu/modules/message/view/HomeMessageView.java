package com.xh.module.taskrewardstu.modules.message.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.helper.UserRelationHelper;
import com.xh.module.taskrewardstu.http.response.MessageDto;
import com.xh.module.taskrewardstu.manager.UserManager;
import com.xh.module.taskrewardstu.modules.message.model.MessageListResp;
import com.xh.module.taskrewardstu.modules.message.model.RedDotResp;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.response.libcommon.avatar.LibUserAvatarHelper;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xuehai.provider.utils.TextAvatarDrawable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001*B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010%\u001a\u00020$2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0&J\u001a\u0010'\u001a\u00020$2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020(0&J\b\u0010)\u001a\u00020$H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b\u001e\u0010\u001bR\u001b\u0010 \u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b!\u0010\u001b¨\u0006+"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/view/HomeMessageView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "curTime", "Lorg/joda/time/LocalDate;", "data", "Lcom/xh/module/taskrewardstu/modules/message/model/MessageListResp;", "ivEdit", "Landroid/widget/ImageView;", "getIvEdit", "()Landroid/widget/ImageView;", "ivEdit$delegate", "Lkotlin/Lazy;", "ivHeader", "getIvHeader", "ivHeader$delegate", "mCallBack", "Lcom/xh/module/taskrewardstu/modules/message/view/HomeMessageView$CallBack;", "getMCallBack", "()Lcom/xh/module/taskrewardstu/modules/message/view/HomeMessageView$CallBack;", "setMCallBack", "(Lcom/xh/module/taskrewardstu/modules/message/view/HomeMessageView$CallBack;)V", "tvContent", "Landroid/widget/TextView;", "getTvContent", "()Landroid/widget/TextView;", "tvContent$delegate", "tvName", "getTvName", "tvName$delegate", "tvTime", "getTvTime", "tvTime$delegate", "updateCurTime", "", "updateData", "Lkotlin/Pair;", "updateRed", "Lcom/xh/module/taskrewardstu/modules/message/model/RedDotResp;", "updateView", "CallBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeMessageView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private LocalDate curTime;
    private MessageListResp data;

    private final Lazy ivEdit;

    private final Lazy ivHeader;
    private CallBack mCallBack;

    private final Lazy tvContent;

    private final Lazy tvName;

    private final Lazy tvTime;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/view/HomeMessageView$CallBack;", "", "onDetail", "", "data", "Lcom/xh/module/taskrewardstu/modules/message/model/MessageListResp;", "curTime", "Lorg/joda/time/LocalDate;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack {
        void onDetail(MessageListResp data, LocalDate curTime);
    }

    public HomeMessageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.taskrewardstu_item_message_home_list, (ViewGroup) this, true).setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ViewExtendKt.gone(this);
        this.ivHeader = LazyKt.lazy(new Function0<ImageView>() {
            {
                super(0);
            }

            @Override
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R.id.ivHeader);
            }
        });
        this.tvName = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvName);
            }
        });
        this.tvTime = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvTime);
            }
        });
        this.tvContent = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvContent);
            }
        });
        this.ivEdit = LazyKt.lazy(new Function0<ImageView>() {
            {
                super(0);
            }

            @Override
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R.id.ivEdit);
            }
        });
    }

    private final ImageView getIvEdit() {
        Object value = this.ivEdit.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ivEdit>(...)");
        return (ImageView) value;
    }

    private final ImageView getIvHeader() {
        Object value = this.ivHeader.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ivHeader>(...)");
        return (ImageView) value;
    }

    private final TextView getTvContent() {
        Object value = this.tvContent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvContent>(...)");
        return (TextView) value;
    }

    private final TextView getTvName() {
        Object value = this.tvName.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvName>(...)");
        return (TextView) value;
    }

    private final TextView getTvTime() {
        Object value = this.tvTime.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvTime>(...)");
        return (TextView) value;
    }

    private final void updateView() {
        boolean z;
        Object next;
        MessageDto messageDto;
        String content;
        TextView tvContent;
        Unit unit;
        String relationTitle;
        Object objM1512constructorimpl;
        final MessageListResp messageListResp = this.data;
        final LocalDate localDate = this.curTime;
        if (localDate == null || messageListResp == null) {
            ViewExtendKt.gone(this);
            return;
        }
        final boolean z2 = !localDate.isAfter(LocalDate.now());
        HomeMessageView homeMessageView = this;
        ViewExtendKt.shakeClickNoMsg(homeMessageView, new Function1<View, Unit>() {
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
                if (z2) {
                    ViewExtendKt.gone(this._$_findCachedViewById(R.id.redDotView));
                    CallBack mCallBack = this.getMCallBack();
                    if (mCallBack == null) {
                        return;
                    }
                    mCallBack.onDetail(messageListResp, localDate);
                }
            }
        });
        List<MessageDto> messageDtoList = messageListResp.getMessageDtoList();
        if (z2) {
            List<MessageDto> list = messageDtoList;
            if (!(list == null || list.isEmpty())) {
                z = true;
            }
        } else {
            z = false;
        }
        ViewExtendKt.show(homeMessageView, z);
        String content2 = null;
        if (messageDtoList == null) {
            messageDto = null;
        } else {
            Iterator<T> it = messageDtoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((MessageDto) next).getState() == 1) {
                        break;
                    }
                }
            }
            messageDto = (MessageDto) next;
        }
        getTvContent().setText((messageDto == null || (content = messageDto.getContent()) == null) ? "" : content);
        getTvTime().setText(TimeUtils.INSTANCE.formatMessageTimeText(messageDto == null ? 0L : messageDto.getCreateTime()));
        UserRelationHelper userRelationHelper = UserRelationHelper.INSTANCE;
        ImageView ivHeader = getIvHeader();
        Long userId = messageDto == null ? null : messageDto.getUserId();
        if (userId == null) {
            if (ivHeader != null) {
                ivHeader.setImageDrawable(new TextAvatarDrawable("", 0L));
            }
            getTvName().setText(Intrinsics.stringPlus("", "："));
            tvContent = getTvContent();
            if (messageDto != null) {
                content2 = messageDto.getContent();
            }
        } else if (userRelationHelper.checkIsChild(userId.longValue())) {
            long jLongValue = userId.longValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                String userName = UserManager.getInstance().getUserName();
                if (userName == null) {
                    userName = "孩子";
                }
                objM1512constructorimpl = Result.m1512constructorimpl(userName);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
            String str = (String) (Result.m1518isFailureimpl(objM1512constructorimpl) ? "孩子" : objM1512constructorimpl);
            if (ivHeader != null) {
                ivHeader.setImageDrawable(new TextAvatarDrawable(str, jLongValue));
            }
            getTvName().setText(Intrinsics.stringPlus(str, "："));
            tvContent = getTvContent();
            if (messageDto != null) {
            }
        } else {
            UserRelationHelper.RelationDto relation = userRelationHelper.getRelation(userId.longValue());
            String str2 = "家长";
            if (relation != null && (relationTitle = relation.getRelationTitle()) != null) {
                str2 = relationTitle;
            }
            int resByTitle = LibUserAvatarHelper.INSTANCE.getResByTitle(str2);
            try {
                Result.Companion companion3 = Result.INSTANCE;
                if (ivHeader == null) {
                    unit = null;
                } else {
                    ivHeader.setImageResource(resByTitle);
                    unit = Unit.INSTANCE;
                }
                Result.m1512constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m1512constructorimpl(ResultKt.createFailure(th2));
            }
            getTvName().setText(Intrinsics.stringPlus(str2, "："));
            tvContent = getTvContent();
            if (messageDto != null) {
            }
        }
        tvContent.setText(String.valueOf(content2));
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final CallBack getMCallBack() {
        return this.mCallBack;
    }

    public final void setMCallBack(CallBack callBack) {
        this.mCallBack = callBack;
    }

    public final void updateCurTime(LocalDate curTime) {
        Intrinsics.checkNotNullParameter(curTime, "curTime");
        this.curTime = curTime;
        this.data = null;
        updateView();
    }

    public final void updateData(Pair<LocalDate, MessageListResp> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getFirst().isEqual(this.curTime)) {
            this.data = data.getSecond();
            updateView();
        }
    }

    public final void updateRed(Pair<LocalDate, RedDotResp> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getFirst().isEqual(this.curTime)) {
            ViewExtendKt.show(_$_findCachedViewById(R.id.redDotView), data.getSecond().getCount() > 0);
        }
    }
}
