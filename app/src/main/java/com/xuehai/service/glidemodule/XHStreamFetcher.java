package com.xuehai.service.glidemodule;

import android.os.Environment;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.service.file.AbsFileService;
import com.xuehai.service.file.FileServiceCallback;
import com.xuehai.service.file.FileServiceStatus;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class XHStreamFetcher implements DataFetcher<InputStream> {
    public static final String TAG = "XHStreamFetcher";
    private AbsFileService fileService;
    private ResponseBody responseBody;
    private InputStream stream = null;
    private long timeout;
    private final GlideUrl url;

    public XHStreamFetcher(AbsFileService absFileService, GlideUrl glideUrl, long j) {
        this.fileService = absFileService;
        this.url = glideUrl;
        this.timeout = j;
        LogUtils.i("XHStreamFetcher", "Load imgUrl = " + glideUrl + " and timeout : " + j);
    }

    @Override
    public void cancel() {
    }

    @Override
    public void cleanup() throws IOException {
        try {
            if (this.stream != null) {
                this.stream.close();
            }
            if (this.responseBody != null) {
                this.responseBody.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String getId() {
        return this.url.getCacheKey();
    }

    @Override
    public InputStream loadData(Priority priority) throws Exception {
        LogUtils.i("XHStreamFetcher", "loadData priority: " + priority);
        if (XHStringUtil.isEmpty(this.url.toStringUrl())) {
            return null;
        }
        this.fileService.download(new FileServiceStatus.DownRequest(this.url.toStringUrl(), Environment.getExternalStorageDirectory().getAbsolutePath() + "/xuehai/image/glide.jpg"), new FileServiceCallback.Download() {
            @Override
            public void beforeStart(boolean z, XHDownloadOkHttpProxy xHDownloadOkHttpProxy) {
                LogUtils.i("XHStreamFetcher", "Download Url From Box = " + z);
                if (XHStreamFetcher.this.timeout > 10000) {
                    xHDownloadOkHttpProxy.setTimeout(XHStreamFetcher.this.timeout);
                }
                xHDownloadOkHttpProxy.setDownloadType(1);
                xHDownloadOkHttpProxy.setIsAsync(false);
            }

            @Override
            public void failed(int i, String str) {
                LogUtils.i("XHStreamFetcher", "code" + i + "  msg" + str);
            }

            @Override
            public void success(String str) {
            }

            @Override
            public void successInner(Response response) {
                LogUtils.i("XHStreamFetcher", response.toString());
                super.successInner(response);
                if (response != null) {
                    XHStreamFetcher.this.responseBody = response.body();
                    if (XHStreamFetcher.this.responseBody != null) {
                        XHStreamFetcher xHStreamFetcher = XHStreamFetcher.this;
                        xHStreamFetcher.stream = ContentLengthInputStream.obtain(xHStreamFetcher.responseBody.byteStream(), XHStreamFetcher.this.responseBody.contentLength());
                    }
                }
            }
        });
        return this.stream;
    }
}
