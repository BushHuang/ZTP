package com.xuehai.open.api;

import com.xuehai.open.base.BaseRequest;
import com.xuehai.open.base.BaseResponse;

public interface IXHAPIEventHandler {
    void onRequest(BaseRequest baseRequest);

    void onResponse(BaseResponse baseResponse);
}
