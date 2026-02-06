package com.xh.response.libcommon.http.upload;

import com.xh.response.libcommon.extension.StringExtendKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0007\"\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadItem;", "Lcom/xh/response/libcommon/http/upload/IUploadItem;", "localPath", "", "serverPath", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocalPath", "()Ljava/lang/String;", "getServerPath", "setServerPath", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "getILocalPath", "getIServerPath", "hashCode", "", "isICanUpload", "setIServerPath", "", "path", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadItem implements IUploadItem {
    private final String localPath;
    private String serverPath;

    public UploadItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "localPath");
        this.localPath = str;
        this.serverPath = str2;
        if (isICanUpload()) {
            return;
        }
        setIServerPath(this.localPath);
    }

    public UploadItem(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }

    public static UploadItem copy$default(UploadItem uploadItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uploadItem.localPath;
        }
        if ((i & 2) != 0) {
            str2 = uploadItem.serverPath;
        }
        return uploadItem.copy(str, str2);
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final String getServerPath() {
        return this.serverPath;
    }

    public final UploadItem copy(String localPath, String serverPath) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        return new UploadItem(localPath, serverPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadItem)) {
            return false;
        }
        UploadItem uploadItem = (UploadItem) other;
        return Intrinsics.areEqual(this.localPath, uploadItem.localPath) && Intrinsics.areEqual(this.serverPath, uploadItem.serverPath);
    }

    @Override
    public String getILocalPath() {
        return this.localPath;
    }

    @Override
    public String getIServerPath() {
        return this.serverPath;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final String getServerPath() {
        return this.serverPath;
    }

    public int hashCode() {
        int iHashCode = this.localPath.hashCode() * 31;
        String str = this.serverPath;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override
    public boolean isICanUpload() {
        String iServerPath = getIServerPath();
        if (iServerPath == null || StringsKt.isBlank(iServerPath)) {
            return !StringExtendKt.isUrl(getILocalPath());
        }
        return false;
    }

    @Override
    public void setIServerPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.serverPath = path;
    }

    public final void setServerPath(String str) {
        this.serverPath = str;
    }

    public String toString() {
        return "UploadItem(localPath=" + this.localPath + ", serverPath=" + ((Object) this.serverPath) + ')';
    }
}
