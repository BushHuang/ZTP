package com.xuehai.launcher.component.webview;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewState;", "", "()V", "Forbidden", "PageError", "PageFinished", "PageLoading", "UnLoad", "Lcom/xuehai/launcher/component/webview/WebViewState$UnLoad;", "Lcom/xuehai/launcher/component/webview/WebViewState$PageLoading;", "Lcom/xuehai/launcher/component/webview/WebViewState$PageFinished;", "Lcom/xuehai/launcher/component/webview/WebViewState$PageError;", "Lcom/xuehai/launcher/component/webview/WebViewState$Forbidden;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class WebViewState {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewState$Forbidden;", "Lcom/xuehai/launcher/component/webview/WebViewState;", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Forbidden extends WebViewState {
        private final String url;

        public Forbidden(String str) {
            super(null);
            this.url = str;
        }

        public static Forbidden copy$default(Forbidden forbidden, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = forbidden.url;
            }
            return forbidden.copy(str);
        }

        public final String getUrl() {
            return this.url;
        }

        public final Forbidden copy(String url) {
            return new Forbidden(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Forbidden) && Intrinsics.areEqual(this.url, ((Forbidden) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Forbidden(url=" + this.url + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewState$PageError;", "Lcom/xuehai/launcher/component/webview/WebViewState;", "url", "", "errorCode", "", "description", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getErrorCode", "()I", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PageError extends WebViewState {
        private final String description;
        private final int errorCode;
        private final String url;

        public PageError(String str, int i, String str2) {
            super(null);
            this.url = str;
            this.errorCode = i;
            this.description = str2;
        }

        public static PageError copy$default(PageError pageError, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pageError.url;
            }
            if ((i2 & 2) != 0) {
                i = pageError.errorCode;
            }
            if ((i2 & 4) != 0) {
                str2 = pageError.description;
            }
            return pageError.copy(str, i, str2);
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final String getDescription() {
            return this.description;
        }

        public final PageError copy(String url, int errorCode, String description) {
            return new PageError(url, errorCode, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageError)) {
                return false;
            }
            PageError pageError = (PageError) other;
            return Intrinsics.areEqual(this.url, pageError.url) && this.errorCode == pageError.errorCode && Intrinsics.areEqual(this.description, pageError.description);
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.errorCode) * 31;
            String str2 = this.description;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "PageError(url=" + this.url + ", errorCode=" + this.errorCode + ", description=" + this.description + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewState$PageFinished;", "Lcom/xuehai/launcher/component/webview/WebViewState;", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PageFinished extends WebViewState {
        private final String url;

        public PageFinished(String str) {
            super(null);
            this.url = str;
        }

        public static PageFinished copy$default(PageFinished pageFinished, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pageFinished.url;
            }
            return pageFinished.copy(str);
        }

        public final String getUrl() {
            return this.url;
        }

        public final PageFinished copy(String url) {
            return new PageFinished(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PageFinished) && Intrinsics.areEqual(this.url, ((PageFinished) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "PageFinished(url=" + this.url + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewState$PageLoading;", "Lcom/xuehai/launcher/component/webview/WebViewState;", "url", "", "progress", "", "(Ljava/lang/String;I)V", "getProgress", "()I", "setProgress", "(I)V", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PageLoading extends WebViewState {
        private int progress;
        private final String url;

        public PageLoading(String str, int i) {
            super(null);
            this.url = str;
            this.progress = i;
        }

        public static PageLoading copy$default(PageLoading pageLoading, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pageLoading.url;
            }
            if ((i2 & 2) != 0) {
                i = pageLoading.progress;
            }
            return pageLoading.copy(str, i);
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final PageLoading copy(String url, int progress) {
            return new PageLoading(url, progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageLoading)) {
                return false;
            }
            PageLoading pageLoading = (PageLoading) other;
            return Intrinsics.areEqual(this.url, pageLoading.url) && this.progress == pageLoading.progress;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.progress;
        }

        public final void setProgress(int i) {
            this.progress = i;
        }

        public String toString() {
            return "PageLoading(url=" + this.url + ", progress=" + this.progress + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewState$UnLoad;", "Lcom/xuehai/launcher/component/webview/WebViewState;", "()V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UnLoad extends WebViewState {
        public static final UnLoad INSTANCE = new UnLoad();

        private UnLoad() {
            super(null);
        }
    }

    private WebViewState() {
    }

    public WebViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
