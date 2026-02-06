package com.xuehai.service.webview;

import com.xh.xhcore.common.http.strategy.LogUtils;
import java.net.URL;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xuehai/service/webview/WebViewUrlFilter;", "", "()V", "sourceWhiteUrlSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "addSourceWhiteList", "", "host", "getDomainFromUrl", "strUrl", "isUrlSupportingDomain", "", "url", "Companion", "business_release"}, k = 1, mv = {1, 1, 15})
public class WebViewUrlFilter {
    private static final String TAG = "WebViewUrlFilter";
    private final HashSet<String> sourceWhiteUrlSet;

    public WebViewUrlFilter() {
        HashSet<String> hashSet = new HashSet<>();
        this.sourceWhiteUrlSet = hashSet;
        hashSet.add("oss-cn-hangzhou.aliyuncs.com");
        this.sourceWhiteUrlSet.add("aliyuncs.com");
        this.sourceWhiteUrlSet.add("ztytech.com");
        this.sourceWhiteUrlSet.add("ztyedu.com");
        this.sourceWhiteUrlSet.add("zjxhedu.com");
        this.sourceWhiteUrlSet.add("yunzuoye.net");
        this.sourceWhiteUrlSet.add("staging.yunzuoye.net");
        this.sourceWhiteUrlSet.add("xh.com");
        this.sourceWhiteUrlSet.add("xht.com");
        this.sourceWhiteUrlSet.add("100fen.com");
    }

    public final void addSourceWhiteList(String host) {
        String str = host;
        if ((str == null || str.length() == 0) || this.sourceWhiteUrlSet.contains(host)) {
            return;
        }
        this.sourceWhiteUrlSet.add(host);
    }

    public final String getDomainFromUrl(String strUrl) {
        String strM1512constructorimpl;
        String str = strUrl;
        if (str == null || str.length() == 0) {
            return "";
        }
        String host = new URL(strUrl).getHost();
        Intrinsics.checkExpressionValueIsNotNull(host, "host");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) host, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return host;
        }
        String strSubstring = host.substring(iIndexOf$default + 1, host.length());
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        List listSplit$default = StringsKt.split$default((CharSequence) strSubstring, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 2) {
            return strSubstring;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            strM1512constructorimpl = Result.m1512constructorimpl(((String) listSplit$default.get(listSplit$default.size() - 2)) + "." + ((String) listSplit$default.get(listSplit$default.size() - 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            strM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(strM1512constructorimpl) == null) {
            strSubstring = strM1512constructorimpl;
        }
        return strSubstring;
    }

    public boolean isUrlSupportingDomain(String url) {
        LogUtils.Companion.d$default(LogUtils.INSTANCE, "WebViewUrlFilter", "匹配Web url域名: " + url, null, 4, null);
        String str = url;
        if (str == null || str.length() == 0) {
            return false;
        }
        boolean zContains = this.sourceWhiteUrlSet.contains(getDomainFromUrl(url));
        if (zContains) {
            LogUtils.Companion.d$default(LogUtils.INSTANCE, "WebViewUrlFilter", "web url域名匹配", null, 4, null);
        } else {
            LogUtils.Companion.d$default(LogUtils.INSTANCE, "WebViewUrlFilter", "web url域名不匹配", null, 4, null);
        }
        return zContains;
    }
}
