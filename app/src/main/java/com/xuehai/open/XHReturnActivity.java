package com.xuehai.open;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.xuehai.open.api.EventHandlerManager;
import com.xuehai.open.api.IXHAPI;
import com.xuehai.open.api.IXHAPIEventHandler;
import com.xuehai.open.api.XHAPIFactory;
import com.xuehai.open.base.BaseRequest;
import com.xuehai.open.base.BaseResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0014J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xuehai/open/XHReturnActivity;", "Landroid/app/Activity;", "Lcom/xuehai/open/api/IXHAPIEventHandler;", "()V", "api", "Lcom/xuehai/open/api/IXHAPI;", "handleIntent", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onRequest", "request", "Lcom/xuehai/open/base/BaseRequest;", "onResponse", "response", "Lcom/xuehai/open/base/BaseResponse;", "open_release"}, k = 1, mv = {1, 1, 15})
public final class XHReturnActivity extends Activity implements IXHAPIEventHandler {
    private IXHAPI api;

    private final void handleIntent() {
        if (this.api == null) {
            this.api = XHAPIFactory.createXHAPI(this);
        }
        IXHAPI ixhapi = this.api;
        if (ixhapi != null) {
            ixhapi.handleIntent(getIntent(), this);
        }
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        handleIntent();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        IXHAPI ixhapi = this.api;
        if (ixhapi != null) {
            ixhapi.detach();
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent();
    }

    @Override
    public void onRequest(BaseRequest request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        IXHAPIEventHandler eventHandler = EventHandlerManager.INSTANCE.getEventHandler();
        if (eventHandler != null) {
            eventHandler.onRequest(request);
        }
    }

    @Override
    public void onResponse(BaseResponse response) {
        Intrinsics.checkParameterIsNotNull(response, "response");
        IXHAPIEventHandler eventHandler = EventHandlerManager.INSTANCE.getEventHandler();
        if (eventHandler != null) {
            eventHandler.onResponse(response);
        }
    }
}
