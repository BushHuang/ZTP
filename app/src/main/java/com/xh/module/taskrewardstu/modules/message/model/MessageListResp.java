package com.xh.module.taskrewardstu.modules.message.model;

import com.xh.module.taskrewardstu.http.response.MessageDto;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/model/MessageListResp;", "", "messageDtoList", "", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;", "(Ljava/util/List;)V", "getMessageDtoList", "()Ljava/util/List;", "setMessageDtoList", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageListResp {
    private List<MessageDto> messageDtoList;

    public MessageListResp() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MessageListResp(List<MessageDto> list) {
        this.messageDtoList = list;
    }

    public MessageListResp(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public static MessageListResp copy$default(MessageListResp messageListResp, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = messageListResp.messageDtoList;
        }
        return messageListResp.copy(list);
    }

    public final List<MessageDto> component1() {
        return this.messageDtoList;
    }

    public final MessageListResp copy(List<MessageDto> messageDtoList) {
        return new MessageListResp(messageDtoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MessageListResp) && Intrinsics.areEqual(this.messageDtoList, ((MessageListResp) other).messageDtoList);
    }

    public final List<MessageDto> getMessageDtoList() {
        return this.messageDtoList;
    }

    public int hashCode() {
        List<MessageDto> list = this.messageDtoList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setMessageDtoList(List<MessageDto> list) {
        this.messageDtoList = list;
    }

    public String toString() {
        return "MessageListResp(messageDtoList=" + this.messageDtoList + ')';
    }
}
