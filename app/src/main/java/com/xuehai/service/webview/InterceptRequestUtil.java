package com.xuehai.service.webview;

import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.xh.download.XHDownloadOkHttpProxy;
import com.xuehai.service.box.BoxServer;
import com.xuehai.service.file.FileServiceCallback;
import com.xuehai.service.file.FileServiceStatus;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class InterceptRequestUtil {
    private static final String TAG = "InterceptRequestUtil";
    private static HashSet<String> baseSuffix = new HashSet<>(Arrays.asList(".jpg", ".jpeg", ".png", ".gif", ".webp", ".bmp", ".ico"));

    public static WebResourceResponse getPicSourceFromBox(String str, HashSet<String> hashSet) {
        if (!TextUtils.isEmpty(str) && Uri.parse(str).getScheme() != null) {
            Uri uri = Uri.parse(str);
            String strTrim = uri.getScheme().trim();
            String host = uri.getHost();
            String path = uri.getPath();
            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(host) && ((strTrim.equalsIgnoreCase("http") || strTrim.equalsIgnoreCase("https")) && isCorrectType(path.toLowerCase(), hashSet))) {
                try {
                    LogUtils.e("InterceptRequestUtil", str);
                    final InputStream[] inputStreamArr = {null};
                    BoxServer.getInstance().getFileService().download(new FileServiceStatus.DownRequest(str, Environment.getExternalStorageDirectory().getAbsolutePath() + "/xuehai/image/glide.jpg"), new FileServiceCallback.Download() {
                        @Override
                        public void beforeStart(boolean z, XHDownloadOkHttpProxy xHDownloadOkHttpProxy) {
                            LogUtils.i("InterceptRequestUtil", "Download Url From Box = " + z);
                            xHDownloadOkHttpProxy.setDownloadType(1);
                            xHDownloadOkHttpProxy.setIsAsync(false);
                        }

                        @Override
                        public void failed(int i, String str2) {
                            LogUtils.i("InterceptRequestUtil", "code" + i + "  msg" + str2);
                        }

                        @Override
                        public void success(String str2) {
                        }

                        @Override
                        public void successInner(Response response) {
                            ResponseBody responseBodyBody;
                            LogUtils.i("InterceptRequestUtil", response.toString());
                            super.successInner(response);
                            if (response == null || (responseBodyBody = response.body()) == null) {
                                return;
                            }
                            inputStreamArr[0] = ContentLengthInputStream.obtain(responseBodyBody.byteStream(), responseBodyBody.contentLength());
                        }
                    });
                    if (inputStreamArr[0] != null) {
                        return new WebResourceResponse(MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str)), "UTF-8", inputStreamArr[0]);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    private static boolean isCorrectType(String str, HashSet<String> hashSet) {
        hashSet.addAll(baseSuffix);
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            if (str.endsWith(it.next().toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}
