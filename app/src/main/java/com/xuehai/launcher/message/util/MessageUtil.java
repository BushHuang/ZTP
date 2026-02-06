package com.xuehai.launcher.message.util;

import android.content.Context;
import android.os.Bundle;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\n¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/message/util/MessageUtil;", "", "()V", "getVersion", "", "messageList", "", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "(Ljava/util/List;)Ljava/lang/Long;", "skipToDetailActivity", "", "messageEntity", "activity", "Landroid/content/Context;", "homeSkip", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageUtil {
    public static final MessageUtil INSTANCE = new MessageUtil();

    private MessageUtil() {
    }

    public static boolean skipToDetailActivity$default(MessageUtil messageUtil, MessageEntity messageEntity, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            context = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return messageUtil.skipToDetailActivity(messageEntity, context, z);
    }

    public final Long getVersion(List<? extends MessageEntity> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        Long lValueOf = null;
        for (MessageEntity messageEntity : messageList) {
            if (messageEntity.getUpdateTime() > (lValueOf != null ? lValueOf.longValue() : 0L)) {
                lValueOf = Long.valueOf(messageEntity.getUpdateTime());
            }
        }
        return lValueOf;
    }

    public final boolean skipToDetailActivity(MessageEntity messageEntity, Context activity, boolean homeSkip) {
        Intrinsics.checkNotNullParameter(messageEntity, "messageEntity");
        if (!messageEntity.isEffective()) {
            CustomToast.showToast(XHStringUtil.null2Length0("消息已过期！"));
            MessageManager.INSTANCE.checkInvalidMessage();
            return false;
        }
        Postcard postcardBuild = ZRouter.build("/message/detail");
        Bundle bundle = new Bundle();
        bundle.putSerializable("messageid", messageEntity.getId());
        bundle.putBoolean("homeSkip", homeSkip);
        postcardBuild.setExtras(bundle);
        Postcard.navigate$default(postcardBuild, activity, 0, null, 6, null);
        return true;
    }
}
