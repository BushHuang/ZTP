package com.xuehai.launcher.user.data;

import android.os.Build;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.user.data.SignatureDataSource;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import okhttp3.Response;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0016\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/data/SignatureRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/user/data/SignatureDataSource$Remote;", "()V", "downloadRarelyWordFile", "", "safePath", "", "downloadCallback", "Lcom/xuehai/launcher/common/download/DownloadCallback;", "getRarelyWordsChangeTime", "Lio/reactivex/Observable;", "", "reqFittingsInfos", "callback", "Lcom/zaze/utils/ZCallback;", "reqSignatureState", "Lcom/xuehai/launcher/common/http/LResponse;", "signedIgnored", "Lkotlinx/coroutines/flow/Flow;", "uploadSignatureForm", "json", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureRemoteDataSource extends BaseRemoteDataSource implements SignatureDataSource.Remote {
    private static final String m1289getRarelyWordsChangeTime$lambda0() {
        return "https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/CA106002/launcher/1/RarelyWord.txt";
    }

    private static final Long m1290getRarelyWordsChangeTime$lambda1(String str) throws InterruptedException {
        Intrinsics.checkNotNullParameter(str, "path");
        MyLog.i("[Lc]::Http", "获取生僻字文件变更时间" + str);
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = -1L;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ((XHDownloadOkHttpProxy) ((XHDownloadOkHttpProxy) ((XHDownloadOkHttpProxy) XHDownloadOkHttpProxy.createOkHttp().setUrl(str)).setMethod("HEAD")).setDownloadType(1).setSavePath("").setCallback(new XHRequestCallBack.XHDownloadCallBack() {
            @Override
            public void failed(int code, String msg) {
                MyLog.d("[Lc]::Http", "失败" + msg);
                countDownLatch.countDown();
            }

            @Override
            public void success(String savePath) {
            }

            @Override
            public void successInner(Response rep) {
                super.successInner(rep);
                String strHeader = rep != null ? rep.header("Last-Modified", null) : null;
                try {
                    longRef.element = new Date(strHeader).getTime();
                } catch (IllegalArgumentException unused) {
                    MyLog.d("[Lc]::Http", "解析生僻字文件最近修改时间出错" + strHeader);
                }
                MyLog.d("[Lc]::Http", "成功" + longRef.element);
                countDownLatch.countDown();
            }
        })).request();
        countDownLatch.await();
        return Long.valueOf(longRef.element);
    }

    @Override
    public void downloadRarelyWordFile(String safePath, DownloadCallback downloadCallback) {
        Intrinsics.checkNotNullParameter(safePath, "safePath");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        String str = "https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/CA106002/launcher/" + Configuration.getEnvironmentMode() + "/RarelyWord.txt";
        MyLog.i("[Lc]::Http", "获取生僻字文件变更时间" + str);
        DownloadManager.INSTANCE.download(str, safePath, null, downloadCallback);
    }

    @Override
    public Observable<Long> getRarelyWordsChangeTime() {
        Observable<Long> observableObserveOn = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return SignatureRemoteDataSource.m1289getRarelyWordsChangeTime$lambda0();
            }
        }).subscribeOn(ThreadPlugins.requestScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SignatureRemoteDataSource.m1290getRarelyWordsChangeTime$lambda1((String) obj);
            }
        }).observeOn(ThreadPlugins.ioScheduler());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "fromCallable {\n         …eadPlugins.ioScheduler())");
        return observableObserveOn;
    }

    @Override
    public void reqFittingsInfos(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "MODEL");
        map.put("model", str);
        requestGetFul("/api/v1/admin/platform/getAccessory", map, callback);
    }

    @Override
    public Observable<LResponse> reqSignatureState() {
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(SessionData.getUserId()));
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        map.put("deviceId", deviceId);
        return getSync("/api/v1/admin/platform/getSignInStatus", map);
    }

    @Override
    public Flow<LResponse> signedIgnored() {
        HashMap map = new HashMap();
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        map.put("deviceId", deviceId);
        LRequest.Builder builder = new LRequest.Builder();
        LRequestBody lRequestBodyCreate = LRequestBody.create("");
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(\"\")");
        return requestByFlow(builder.post(lRequestBodyCreate).url(url() + "/api/v1/pub/users/" + SessionData.getUserId() + "/signed/ignored", map).build());
    }

    @Override
    public void uploadSignatureForm(String json, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestPostFul("/api/v1/admin/platform/signForDevice", json, callback);
    }
}
