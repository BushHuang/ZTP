package com.xh.module.taskrewardstu.base;

import com.xh.response.libcommon.base.LibBaseRequestModel;
import com.yzy.http.callback.IHttpApiRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "Lcom/xh/response/libcommon/base/LibBaseRequestModel;", "()V", "getApiRequest", "Lcom/yzy/http/callback/IHttpApiRequest;", "warpApiPath", "", "key", "url", "apiRequest", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BaseRequestModel extends LibBaseRequestModel {
    @Override
    public IHttpApiRequest getApiRequest() {
        return super.getApiRequest().setServerType("SA101021");
    }

    @Override
    public String warpApiPath(String key, String url, IHttpApiRequest apiRequest) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(apiRequest, "apiRequest");
        return super.warpApiPath("task-reward-stu", url, apiRequest);
    }
}
