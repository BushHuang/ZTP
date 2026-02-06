package com.xuehai.launcher.data.entity;

import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/data/entity/WeChatLoginException;", "Lcom/xuehai/launcher/common/http/ResponseException;", "response", "Lcom/xuehai/launcher/common/http/LResponse;", "(Lcom/xuehai/launcher/common/http/LResponse;)V", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeChatLoginException extends ResponseException {
    public WeChatLoginException(LResponse lResponse) {
        super(lResponse);
        Intrinsics.checkNotNullParameter(lResponse, "response");
    }
}
