package com.xuehai.message.sdk.proto;

import com.xuehai.message.utils.PnLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xuehai/message/sdk/proto/ReturnCodes;", "", "()V", "ERR_SIGNATURE", "", "ERR_TOKEN", "SUC_AUTH", "SUC_AUTH_UPDATE_CLIENT_ID", "isSuccess", "", "code", "", "print", "", "message", "", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class ReturnCodes {
    public static final int ERR_SIGNATURE = 201;
    public static final int ERR_TOKEN = 202;
    public static final ReturnCodes INSTANCE = new ReturnCodes();
    public static final int SUC_AUTH = 100;
    public static final int SUC_AUTH_UPDATE_CLIENT_ID = 101;

    private ReturnCodes() {
    }

    public final boolean isSuccess(short code) {
        return code == 100 || code == 101;
    }

    public final void print(short code, String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        PnLog.i("PnMessage[]", "ReturnCodes: " + ((int) code) + "; " + message);
        if (code == 100) {
            PnLog.i("PnMessage[]", "ReturnCodes: 认证通过");
            return;
        }
        if (code == 101) {
            PnLog.i("PnMessage[]", "ReturnCodes: 认证通过，但客户端ID不对，客户端需要重新保存本次返回的clientID");
        } else if (code == 201) {
            PnLog.i("PnMessage[]", "ReturnCodes: 签名校验错误");
        } else {
            if (code != 202) {
                return;
            }
            PnLog.i("PnMessage[]", "ReturnCodes: token 校验错误");
        }
    }
}
