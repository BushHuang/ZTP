package com.xuehai.message.sdk.proto;

import com.xuehai.message.utils.PnLog;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/xuehai/message/sdk/proto/Message;", "", "()V", "entries", "", "Lcom/xuehai/message/sdk/proto/Message$Entry;", "getEntries", "()Ljava/util/List;", "setEntries", "(Ljava/util/List;)V", "mode", "", "getMode", "()I", "setMode", "(I)V", "decode", "", "buf", "Ljava/nio/ByteBuffer;", "toString", "", "Entry", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class Message {
    private List<Entry> entries;
    private int mode;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/xuehai/message/sdk/proto/Message$Entry;", "", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "msgId", "", "getMsgId", "()J", "setMsgId", "(J)V", "decode", "", "buf", "Ljava/nio/ByteBuffer;", "toString", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Entry {
        private String content;
        private long msgId;

        public final void decode(ByteBuffer buf) {
            Intrinsics.checkParameterIsNotNull(buf, "buf");
            this.msgId = buf.getLong();
            int i = buf.getInt();
            if (i >= 0 && i <= 10485760) {
                byte[] bArr = new byte[i];
                buf.get(bArr);
                this.content = new String(bArr, Charsets.UTF_8);
            } else {
                PnLog.w("Entry", "数据包长度异常(" + this.msgId + ") >> " + i);
            }
        }

        public final String getContent() {
            return this.content;
        }

        public final long getMsgId() {
            return this.msgId;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setMsgId(long j) {
            this.msgId = j;
        }

        public String toString() {
            return "Entry(msgId=" + this.msgId + ", content=" + this.content + ')';
        }
    }

    public final void decode(ByteBuffer buf) {
        Intrinsics.checkParameterIsNotNull(buf, "buf");
        this.mode = buf.get() & 255;
        int i = buf.getShort() & 65535;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            try {
                Entry entry = new Entry();
                entry.decode(buf);
                arrayList.add(entry);
            } catch (Exception e) {
                PnLog.w("Message.decode error:", "mode:" + this.mode + ", count:" + i, e);
            }
        }
        this.entries = arrayList;
    }

    public final List<Entry> getEntries() {
        return this.entries;
    }

    public final int getMode() {
        return this.mode;
    }

    public final void setEntries(List<Entry> list) {
        this.entries = list;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public String toString() {
        return "Message(mode=" + this.mode + ", entries=" + this.entries + ')';
    }
}
