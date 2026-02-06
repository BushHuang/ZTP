package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/RecordContentBean;", "Ljava/io/Serializable;", "()V", "dateTime", "", "getDateTime", "()Ljava/lang/String;", "setDateTime", "(Ljava/lang/String;)V", "traceDisplayContent", "", "getTraceDisplayContent", "()Ljava/util/List;", "setTraceDisplayContent", "(Ljava/util/List;)V", "traceDisplayContentString", "getTraceDisplayContentString", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RecordContentBean implements Serializable {
    private static final long serialVersionUID = -73448;
    private String dateTime;
    private List<String> traceDisplayContent;
    private String traceDisplayContentString;

    public final String getDateTime() {
        return this.dateTime;
    }

    public final List<String> getTraceDisplayContent() {
        return this.traceDisplayContent;
    }

    public final String getTraceDisplayContentString() {
        String str = this.traceDisplayContentString;
        if (str == null || str.length() == 0) {
            List<String> list = this.traceDisplayContent;
            this.traceDisplayContentString = list != null ? CollectionsKt.joinToString$default(list, "\n", null, null, 0, null, null, 62, null) : null;
        }
        return this.traceDisplayContentString;
    }

    public final void setDateTime(String str) {
        this.dateTime = str;
    }

    public final void setTraceDisplayContent(List<String> list) {
        this.traceDisplayContent = list;
    }
}
