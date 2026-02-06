package com.xh.module.taskrewardstu.http.response;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB;\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\t\u0010\u0019\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/xh/module/taskrewardstu/http/response/TakeH5UrlResponse;", "", "h5UrlList", "", "Lcom/xh/module/taskrewardstu/http/response/TakeH5UrlResponse$H5Url;", "recommendH5Url", "qualityDetailH5Url", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getH5UrlList", "()Ljava/util/List;", "getQualityDetailH5Url", "getRecommendH5Url", "component1", "component2", "component3", "copy", "equals", "", "other", "getQualityDetailUrl", "", "type", "", "getRecommendUrl", "getUrl", "hashCode", "toString", "H5Url", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TakeH5UrlResponse {
    private final List<H5Url> h5UrlList;
    private final List<H5Url> qualityDetailH5Url;
    private final List<H5Url> recommendH5Url;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/http/response/TakeH5UrlResponse$H5Url;", "", "h5Url", "", "type", "", "(Ljava/lang/String;I)V", "getH5Url", "()Ljava/lang/String;", "getType", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class H5Url {
        private final String h5Url;
        private final int type;

        public H5Url(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "h5Url");
            this.h5Url = str;
            this.type = i;
        }

        public static H5Url copy$default(H5Url h5Url, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = h5Url.h5Url;
            }
            if ((i2 & 2) != 0) {
                i = h5Url.type;
            }
            return h5Url.copy(str, i);
        }

        public final String getH5Url() {
            return this.h5Url;
        }

        public final int getType() {
            return this.type;
        }

        public final H5Url copy(String h5Url, int type) {
            Intrinsics.checkNotNullParameter(h5Url, "h5Url");
            return new H5Url(h5Url, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof H5Url)) {
                return false;
            }
            H5Url h5Url = (H5Url) other;
            return Intrinsics.areEqual(this.h5Url, h5Url.h5Url) && this.type == h5Url.type;
        }

        public final String getH5Url() {
            return this.h5Url;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            return (this.h5Url.hashCode() * 31) + this.type;
        }

        public String toString() {
            return "H5Url(h5Url=" + this.h5Url + ", type=" + this.type + ')';
        }
    }

    public TakeH5UrlResponse() {
        this(null, null, null, 7, null);
    }

    public TakeH5UrlResponse(List<H5Url> list, List<H5Url> list2, List<H5Url> list3) {
        this.h5UrlList = list;
        this.recommendH5Url = list2;
        this.qualityDetailH5Url = list3;
    }

    public TakeH5UrlResponse(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3);
    }

    public static TakeH5UrlResponse copy$default(TakeH5UrlResponse takeH5UrlResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = takeH5UrlResponse.h5UrlList;
        }
        if ((i & 2) != 0) {
            list2 = takeH5UrlResponse.recommendH5Url;
        }
        if ((i & 4) != 0) {
            list3 = takeH5UrlResponse.qualityDetailH5Url;
        }
        return takeH5UrlResponse.copy(list, list2, list3);
    }

    public static String getQualityDetailUrl$default(TakeH5UrlResponse takeH5UrlResponse, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return takeH5UrlResponse.getQualityDetailUrl(i);
    }

    public static String getRecommendUrl$default(TakeH5UrlResponse takeH5UrlResponse, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return takeH5UrlResponse.getRecommendUrl(i);
    }

    public static String getUrl$default(TakeH5UrlResponse takeH5UrlResponse, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return takeH5UrlResponse.getUrl(i);
    }

    public final List<H5Url> component1() {
        return this.h5UrlList;
    }

    public final List<H5Url> component2() {
        return this.recommendH5Url;
    }

    public final List<H5Url> component3() {
        return this.qualityDetailH5Url;
    }

    public final TakeH5UrlResponse copy(List<H5Url> h5UrlList, List<H5Url> recommendH5Url, List<H5Url> qualityDetailH5Url) {
        return new TakeH5UrlResponse(h5UrlList, recommendH5Url, qualityDetailH5Url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TakeH5UrlResponse)) {
            return false;
        }
        TakeH5UrlResponse takeH5UrlResponse = (TakeH5UrlResponse) other;
        return Intrinsics.areEqual(this.h5UrlList, takeH5UrlResponse.h5UrlList) && Intrinsics.areEqual(this.recommendH5Url, takeH5UrlResponse.recommendH5Url) && Intrinsics.areEqual(this.qualityDetailH5Url, takeH5UrlResponse.qualityDetailH5Url);
    }

    public final List<H5Url> getH5UrlList() {
        return this.h5UrlList;
    }

    public final List<H5Url> getQualityDetailH5Url() {
        return this.qualityDetailH5Url;
    }

    public final String getQualityDetailUrl(int type) {
        Object next;
        List<H5Url> list = this.qualityDetailH5Url;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((H5Url) next).getType() == type) {
                break;
            }
        }
        H5Url h5Url = (H5Url) next;
        if (h5Url == null) {
            return null;
        }
        return h5Url.getH5Url();
    }

    public final List<H5Url> getRecommendH5Url() {
        return this.recommendH5Url;
    }

    public final String getRecommendUrl(int type) {
        Object next;
        List<H5Url> list = this.recommendH5Url;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((H5Url) next).getType() == type) {
                break;
            }
        }
        H5Url h5Url = (H5Url) next;
        if (h5Url == null) {
            return null;
        }
        return h5Url.getH5Url();
    }

    public final String getUrl(int type) {
        Object next;
        List<H5Url> list = this.h5UrlList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((H5Url) next).getType() == type) {
                break;
            }
        }
        H5Url h5Url = (H5Url) next;
        if (h5Url == null) {
            return null;
        }
        return h5Url.getH5Url();
    }

    public int hashCode() {
        List<H5Url> list = this.h5UrlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<H5Url> list2 = this.recommendH5Url;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<H5Url> list3 = this.qualityDetailH5Url;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "TakeH5UrlResponse(h5UrlList=" + this.h5UrlList + ", recommendH5Url=" + this.recommendH5Url + ", qualityDetailH5Url=" + this.qualityDetailH5Url + ')';
    }
}
