package com.xuehai.launcher.data.util.font;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/data/util/font/FontStatus;", "", "text", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "STATUS_UNKNOW", "STATUS_NEED_DOWNLOAD", "STATUS_UPDATE", "STATUS_FINISH", "STATUS_WAITTING_DOWNLOAD", "STATUS_DOWNLOADING", "STATUS_RETRY", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum FontStatus {
    STATUS_UNKNOW("未知"),
    STATUS_NEED_DOWNLOAD("下载"),
    STATUS_UPDATE("更新"),
    STATUS_FINISH("可用"),
    STATUS_WAITTING_DOWNLOAD("等待下载..."),
    STATUS_DOWNLOADING("正在下载..."),
    STATUS_RETRY("重试");

    private final String text;

    FontStatus(String str) {
        this.text = str;
    }

    public final String getText() {
        return this.text;
    }
}
