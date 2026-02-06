package com.xuehai.launcher.common.data.entity;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/WeChatQrCode;", "", "qrCodeUrl", "", "sceneId", "expiresInSeconds", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getExpiresInSeconds", "()I", "setExpiresInSeconds", "(I)V", "getQrCodeUrl", "()Ljava/lang/String;", "setQrCodeUrl", "(Ljava/lang/String;)V", "getSceneId", "setSceneId", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeChatQrCode {
    private int expiresInSeconds;
    private String qrCodeUrl;
    private String sceneId;

    public WeChatQrCode(String str, String str2, int i) {
        this.qrCodeUrl = str;
        this.sceneId = str2;
        this.expiresInSeconds = i;
    }

    public final int getExpiresInSeconds() {
        return this.expiresInSeconds;
    }

    public final String getQrCodeUrl() {
        return this.qrCodeUrl;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public final void setExpiresInSeconds(int i) {
        this.expiresInSeconds = i;
    }

    public final void setQrCodeUrl(String str) {
        this.qrCodeUrl = str;
    }

    public final void setSceneId(String str) {
        this.sceneId = str;
    }
}
