package com.xuehai.launcher.data.util;

import com.tencent.mm.opensdk.diffdev.DiffDevOAuthFactory;
import com.tencent.mm.opensdk.diffdev.IDiffDevOAuth;
import com.tencent.mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.mm.opensdk.diffdev.OAuthListener;
import com.xuehai.launcher.common.data.entity.WxSignatureInfoEntity;
import com.xuehai.launcher.data.entity.WeChatResultStatus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/data/util/WxHandlerUtils;", "", "()V", "oauth", "Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;", "kotlin.jvm.PlatformType", "getOauth", "()Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;", "oauth$delegate", "Lkotlin/Lazy;", "auth", "", "result", "Lcom/xuehai/launcher/common/data/entity/WxSignatureInfoEntity;", "listener", "Lcom/tencent/mm/opensdk/diffdev/OAuthListener;", "stopAuth", "transWeChatResultStatus", "Lcom/xuehai/launcher/data/entity/WeChatResultStatus;", "errCode", "Lcom/tencent/mm/opensdk/diffdev/OAuthErrCode;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WxHandlerUtils {
    public static final WxHandlerUtils INSTANCE = new WxHandlerUtils();

    private static final Lazy oauth = LazyKt.lazy(new Function0<IDiffDevOAuth>() {
        @Override
        public final IDiffDevOAuth invoke() {
            return DiffDevOAuthFactory.getDiffDevOAuth();
        }
    });

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OAuthErrCode.values().length];
            iArr[OAuthErrCode.WechatAuth_Err_OK.ordinal()] = 1;
            iArr[OAuthErrCode.WechatAuth_Err_Timeout.ordinal()] = 2;
            iArr[OAuthErrCode.WechatAuth_Err_Cancel.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private WxHandlerUtils() {
    }

    private final IDiffDevOAuth getOauth() {
        return (IDiffDevOAuth) oauth.getValue();
    }

    public final void auth(WxSignatureInfoEntity result, OAuthListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (result != null) {
            INSTANCE.stopAuth();
            IDiffDevOAuth oauth2 = INSTANCE.getOauth();
            String appId = result.getAppId();
            String nonceStr = result.getNonceStr();
            Long timestamp = result.getTimestamp();
            oauth2.auth(appId, "snsapi_userinfo", nonceStr, timestamp != null ? timestamp.toString() : null, result.getSignature(), listener);
        }
    }

    public final void stopAuth() {
        getOauth().removeAllListeners();
        getOauth().stopAuth();
    }

    public final WeChatResultStatus transWeChatResultStatus(OAuthErrCode errCode) {
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        int i = WhenMappings.$EnumSwitchMapping$0[errCode.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? WeChatResultStatus.CODE_ERROR : WeChatResultStatus.CANCEL : WeChatResultStatus.TIME_OUT : WeChatResultStatus.OK;
    }
}
