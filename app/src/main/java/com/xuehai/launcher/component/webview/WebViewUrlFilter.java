package com.xuehai.launcher.component.webview;

import android.text.TextUtils;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.regular.RegularProcessor;
import com.zaze.utils.ZStringUtil;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewUrlFilter;", "", "()V", "URL_FORMAT", "", "sourceWhiteUrlSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "whiteUrlSet", "addSourceWhiteList", "", "host", "getDomainFromUrl", "strUrl", "initBaseUrl", "url", "isUrlSupportingDomain", "", "matchUrl", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class WebViewUrlFilter {
    private static final String TAG = "WebViewUrlFilter";
    private final HashSet<String> whiteUrlSet = new HashSet<>();
    private final String URL_FORMAT = "http[s]?://%s(:[\\d]+)?(/.*)?";
    private final HashSet<String> sourceWhiteUrlSet = new HashSet<>();

    public WebViewUrlFilter() {
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, "192.168.5.5"));
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, "192.168.5.51"));
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, "43.227.195.106"));
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, "\\w*.xh.com"));
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, "\\w*.xht.com"));
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, "\\w*.staging.yunzuoye.net"));
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, "\\w*.yunzuoye.net"));
        this.sourceWhiteUrlSet.add("oss-cn-hangzhou.aliyuncs.com");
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
        Intrinsics.checkNotNullExpressionValue(host, "host");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) host, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return host;
        }
        String strSubstring = host.substring(iIndexOf$default + 1, host.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        List listSplit$default = StringsKt.split$default((CharSequence) strSubstring, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 2) {
            return strSubstring;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            strM1512constructorimpl = Result.m1512constructorimpl(((String) listSplit$default.get(listSplit$default.size() - 2)) + '.' + ((String) listSplit$default.get(listSplit$default.size() - 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            strM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(strM1512constructorimpl) == null) {
            strSubstring = strM1512constructorimpl;
        }
        return strSubstring;
    }

    public final void initBaseUrl(String url) {
        String str = url;
        if ((str == null || str.length() == 0) || StringsKt.startsWith$default(url, "file:///android_asset", false, 2, (Object) null)) {
            return;
        }
        String domain = RegularProcessor.matchUrl(url).getDomain();
        if (TextUtils.isEmpty(domain)) {
            return;
        }
        this.whiteUrlSet.add(ZStringUtil.format(this.URL_FORMAT, domain));
    }

    public boolean isUrlSupportingDomain(String url) {
        MyLog.d("WebViewUrlFilter", "匹配Web url域名: " + url);
        String str = url;
        if (str == null || str.length() == 0) {
            return false;
        }
        boolean zContains = this.sourceWhiteUrlSet.contains(getDomainFromUrl(url));
        if (zContains) {
            MyLog.d("WebViewUrlFilter", "web url域名匹配");
        } else {
            MyLog.d("WebViewUrlFilter", "web url域名不匹配");
        }
        return zContains;
    }

    public boolean matchUrl(String url) {
        MyLog.d("WebViewUrlFilter", "匹配web url : " + url);
        String str = url;
        boolean zMatches = false;
        if (!TextUtils.isEmpty(str) && !this.whiteUrlSet.isEmpty()) {
            Iterator<String> it = this.whiteUrlSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "whiteUrlSet.iterator()");
            while (it.hasNext() && !zMatches) {
                zMatches = Pattern.compile(it.next()).matcher(str).matches();
            }
            if (zMatches) {
                MyLog.d("WebViewUrlFilter", "web url匹配");
            } else {
                MyLog.d("WebViewUrlFilter", "web url不匹配");
            }
        }
        return zMatches;
    }
}
