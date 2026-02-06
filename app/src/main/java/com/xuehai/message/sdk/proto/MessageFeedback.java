package com.xuehai.message.sdk.proto;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R!\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/xuehai/message/sdk/proto/MessageFeedback;", "Lcom/xuehai/message/sdk/proto/Proto;", "()V", "entries", "Ljava/util/ArrayList;", "Lcom/xuehai/message/sdk/proto/MessageFeedback$Entry;", "Lkotlin/collections/ArrayList;", "getEntries", "()Ljava/util/ArrayList;", "addEntry", "", "msgId", "", "encodeContent", "buf", "Ljava/nio/ByteBuffer;", "getCMD", "", "getLength", "", "toString", "", "Entry", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class MessageFeedback extends Proto {
    private final ArrayList<Entry> entries = new ArrayList<>();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/xuehai/message/sdk/proto/MessageFeedback$Entry;", "", "msgId", "", "state", "", "(JB)V", "getMsgId", "()J", "getState", "()B", "length", "", "toString", "", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Entry {
        private final long msgId;
        private final byte state;

        public Entry(long j, byte b) {
            this.msgId = j;
            this.state = b;
        }

        public final long getMsgId() {
            return this.msgId;
        }

        public final byte getState() {
            return this.state;
        }

        public final int length() {
            return 9;
        }

        public String toString() {
            return "Entry(msgId=" + this.msgId + ", state=" + ((int) this.state) + ')';
        }
    }

    public final void addEntry(long msgId) {
        this.entries.add(new Entry(msgId, (byte) 1));
    }

    @Override
    public void encodeContent(ByteBuffer buf) {
        Intrinsics.checkParameterIsNotNull(buf, "buf");
        buf.putShort((short) this.entries.size());
        Iterator<Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            buf.putLong(next.getMsgId());
            buf.put(next.getState());
        }
    }

    @Override
    public byte getCMD() {
        return (byte) -125;
    }

    public final ArrayList<Entry> getEntries() {
        return this.entries;
    }

    @Override
    public int getLength() {
        ArrayList<Entry> arrayList = this.entries;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((Entry) it.next()).length()));
        }
        return 5 + CollectionsKt.sumOfInt(arrayList2);
    }

    public String toString() {
        return "MessageFeedback(entries=" + this.entries + ')';
    }
}
