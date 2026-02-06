package com.xuehai.open.api;

import android.content.Intent;
import com.xuehai.open.base.BaseRequest;
import com.xuehai.open.base.BaseResponse;

public interface IXHAPI {
    void detach();

    boolean handleIntent(Intent intent, IXHAPIEventHandler iXHAPIEventHandler);

    boolean request(BaseRequest baseRequest);

    boolean response(BaseResponse baseResponse);

    void setEventHandler(IXHAPIEventHandler iXHAPIEventHandler);
}
