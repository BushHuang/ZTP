package com.xuehai.service.file;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0006\u0010\u0012\u001a\u00020\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/xuehai/service/file/FileServiceRequest;", "", "()V", "classId", "", "flag", "getFlag", "()I", "setFlag", "(I)V", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "addFlag", "", "getClassId", "hasFlag", "", "isAutoRetry", "removeFlag", "setClassId", "Companion", "services_release"}, k = 1, mv = {1, 1, 15})
public class FileServiceRequest {
    public static final int AUTO_RETRY = 2;
    public static final int ONLY_FROM_BOX = 1;
    private int classId;
    private int flag = 2;
    private String url;

    public void addFlag(int flag) {
        this.flag = flag | this.flag;
    }

    public final int getClassId() {
        return this.classId;
    }

    public final int getFlag() {
        return this.flag;
    }

    public final String getUrl() {
        return this.url;
    }

    public boolean hasFlag(int flag) {
        return (flag & this.flag) > 0;
    }

    public boolean isAutoRetry() {
        return hasFlag(2);
    }

    public void removeFlag(int flag) {
        this.flag = (~flag) & this.flag;
    }

    public FileServiceRequest setClassId(int classId) {
        this.classId = classId;
        return this;
    }

    public final void setFlag(int i) {
        this.flag = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
