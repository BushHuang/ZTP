package com.xuehai.open.api;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.xuehai.open.EntryManager;
import com.xuehai.open.base.BaseRequest;
import com.xuehai.open.base.BaseResponse;
import com.xuehai.open.msg.EntryItem;
import com.xuehai.open.msg.SendMessageToXH;

class XHApi implements IXHAPI {
    private static final String TAG = "XHAPI";
    private Context context;
    private boolean detached = false;
    private IXHAPIEventHandler eventHandler;

    public XHApi(Context context) {
        this.context = context;
    }

    private void addSDKVersion(Bundle bundle) {
        bundle.putLong("_xh_base_sdkVersion", 3L);
    }

    private long getSDKVersion(Bundle bundle) {
        return bundle.getLong("_xh_base_sdkVersion", 0L);
    }

    private boolean send(Intent intent) {
        try {
            this.context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            Log.e("XHAPI", "send exception =  ", th);
            return false;
        }
    }

    private boolean sendDirect(Bundle bundle) {
        char c;
        Log.d("XHAPI", "send message direct");
        String mediaType = SendMessageToXH.Req.getMediaType(bundle);
        switch (mediaType.hashCode()) {
            case -1354571749:
                if (!mediaType.equals("course")) {
                    c = 65535;
                    break;
                } else {
                    c = 4;
                    break;
                }
            case -485149584:
                if (mediaType.equals("homework")) {
                    c = 1;
                    break;
                }
                break;
            case -312009999:
                if (mediaType.equals("answer_card")) {
                    c = 2;
                    break;
                }
                break;
            case 3127327:
                if (mediaType.equals("exam")) {
                    c = 3;
                    break;
                }
                break;
            case 100313435:
                if (mediaType.equals("image")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c != 0 && c != 1 && c != 2 && c != 3 && c != 4) {
            Log.e("XHAPI", "send direct fail, not support the request type !！");
            return false;
        }
        Intent intent = new Intent("com.xh.arespunc.share");
        intent.setPackage("com.xh.arespunc");
        intent.putExtras(bundle);
        intent.addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 19) {
            intent.addFlags(134217728);
        }
        return send(intent);
    }

    @Override
    public void detach() {
        Log.d("XHAPI", "detach");
        this.detached = true;
        this.context = null;
        EventHandlerManager.INSTANCE.removeEventHandler(this.eventHandler);
        this.eventHandler = null;
    }

    @Override
    public boolean handleIntent(Intent intent, IXHAPIEventHandler iXHAPIEventHandler) {
        int intExtra;
        if (iXHAPIEventHandler == null || intent == null || intent.getExtras() == null) {
            Log.w("XHAPI", "handleIntent fail, check args");
            return false;
        }
        if (this.detached) {
            Log.e("XHAPI", "handleIntent fail, is detached ");
            return false;
        }
        try {
            Log.i("XHAPI", "handleIntent from sdk version:" + getSDKVersion(intent.getExtras()));
            Log.i("XHAPI", "handleIntent my sdk version is 3");
            intExtra = intent.getIntExtra("_xh_command_type", 0);
        } catch (Exception e) {
            Log.e("XHAPI", "handleIntent exception ", e);
        }
        if (intExtra == 1) {
            SendMessageToXH.Req req = new SendMessageToXH.Req();
            req.fromBundle(intent.getExtras());
            iXHAPIEventHandler.onRequest(req);
            return true;
        }
        if (intExtra == 2) {
            SendMessageToXH.Resp resp = new SendMessageToXH.Resp();
            resp.fromBundle(intent.getExtras());
            iXHAPIEventHandler.onResponse(resp);
            return true;
        }
        Log.e("XHAPI", "handleIntent unSupport command " + intExtra);
        return false;
    }

    @Override
    public boolean request(BaseRequest baseRequest) {
        EventHandlerManager.INSTANCE.addEventHandler(this.eventHandler);
        Bundle bundle = new Bundle();
        baseRequest.packageName = this.context.getPackageName();
        baseRequest.toBundle(bundle);
        addSDKVersion(bundle);
        if (baseRequest.getType() != 1) {
            Log.e("XHAPI", "send fail, not support the request type !！");
            return false;
        }
        if (baseRequest instanceof SendMessageToXH.Req) {
            SendMessageToXH.Req req = (SendMessageToXH.Req) baseRequest;
            EntryItem entryItemFindEntry = EntryManager.INSTANCE.findEntry(this.context, req.scene, req.targetApp);
            if (entryItemFindEntry != null) {
                Intent intent = new Intent();
                intent.setAction(entryItemFindEntry.getAction());
                intent.putExtras(bundle);
                intent.setPackage(entryItemFindEntry.getPackageName());
                return send(intent);
            }
        }
        Log.w("XHAPI", "try to send direct, can not found support app !！");
        boolean zSendDirect = sendDirect(bundle);
        IXHAPIEventHandler eventHandler = EventHandlerManager.INSTANCE.getEventHandler();
        if (eventHandler != null) {
            SendMessageToXH.Resp resp = new SendMessageToXH.Resp();
            resp.targetApp = this.context.getPackageName();
            resp.transaction = baseRequest.transaction;
            if (zSendDirect) {
                resp.errorCode = 0;
            } else {
                resp.errorCode = -3;
                resp.errorStr = "send direct fail, not support the request type !！";
            }
            eventHandler.onResponse(resp);
        }
        return zSendDirect;
    }

    @Override
    public boolean response(BaseResponse baseResponse) {
        Bundle bundle = new Bundle();
        baseResponse.packageName = this.context.getPackageName();
        baseResponse.toBundle(bundle);
        addSDKVersion(bundle);
        if (baseResponse.getType() != 2) {
            Log.e("XHAPI", "send fail, not support the response type !！");
            return false;
        }
        if (!(baseResponse instanceof SendMessageToXH.Resp)) {
            return false;
        }
        String str = ((SendMessageToXH.Resp) baseResponse).targetApp;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intent intent = new Intent();
        intent.setPackage(str);
        intent.putExtras(bundle);
        intent.setClassName(str, "com.xuehai.open.XHReturnActivity");
        return send(intent);
    }

    @Override
    public void setEventHandler(IXHAPIEventHandler iXHAPIEventHandler) {
        this.eventHandler = iXHAPIEventHandler;
    }
}
