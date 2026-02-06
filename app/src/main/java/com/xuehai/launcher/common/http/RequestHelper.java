package com.xuehai.launcher.common.http;

import com.xh.xhcore.common.http.XHMicroServer;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RequestHelper {
    private static final List<ErrorResponseListener> listeners = new ArrayList();

    public interface ErrorResponseListener {
        void onTokenFailure();
    }

    public static void addErrorResponseListener(ErrorResponseListener errorResponseListener) {
        if (errorResponseListener != null) {
            listeners.add(errorResponseListener);
        }
    }

    public static void removeErrorResponseListener(ErrorResponseListener errorResponseListener) {
        listeners.remove(errorResponseListener);
    }

    public static void reqMicroService(final ZCallback<String> zCallback) {
        XHMicroServer.getInstance().getMicroServiceIPListWithRESTFul(new XHRequestCallBack.HttpCallBack<String>() {
            @Override
            public void failed(int i, String str) {
                ZCallback zCallback2 = zCallback;
                if (zCallback2 != null) {
                    zCallback2.onError(i, str);
                    zCallback.onCompleted();
                }
            }

            @Override
            public void success(String str) {
                ZCallback zCallback2 = zCallback;
                if (zCallback2 != null) {
                    zCallback2.onNext(str);
                    zCallback.onCompleted();
                }
            }
        });
    }

    public static int requestWithRestful(LRequest lRequest, ZCallback<String> zCallback) {
        return new LCall(lRequest).execute(zCallback);
    }

    public static Observable<LResponse> requestWithRestfulByRx(LRequest lRequest) {
        return new LCall(lRequest).executeByRx().subscribeOn(ThreadPlugins.requestScheduler()).observeOn(ThreadPlugins.ioScheduler());
    }

    public static LResponse requestWithRestfulSync(LRequest lRequest) {
        return new LCall(lRequest).execute();
    }

    public static void unifyErrorDispose(LResponse lResponse) {
        if (lResponse.isSessionFailed()) {
            MyLog.i("[Lc]::Http", "token失效");
            Iterator<ErrorResponseListener> it = listeners.iterator();
            while (it.hasNext()) {
                it.next().onTokenFailure();
            }
        }
    }
}
