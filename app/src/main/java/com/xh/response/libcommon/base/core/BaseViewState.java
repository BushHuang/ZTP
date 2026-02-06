package com.xh.response.libcommon.base.core;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/xh/response/libcommon/base/core/BaseViewState;", "", "()V", "HideProgress", "RequestFailed", "ShowProgress", "Toast", "Lcom/xh/response/libcommon/base/core/BaseViewState$ShowProgress;", "Lcom/xh/response/libcommon/base/core/BaseViewState$HideProgress;", "Lcom/xh/response/libcommon/base/core/BaseViewState$Toast;", "Lcom/xh/response/libcommon/base/core/BaseViewState$RequestFailed;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseViewState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xh/response/libcommon/base/core/BaseViewState$HideProgress;", "Lcom/xh/response/libcommon/base/core/BaseViewState;", "()V", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class HideProgress extends BaseViewState {
        public static final HideProgress INSTANCE = new HideProgress();

        private HideProgress() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/xh/response/libcommon/base/core/BaseViewState$RequestFailed;", "Lcom/xh/response/libcommon/base/core/BaseViewState;", "content", "", "", "(Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RequestFailed extends BaseViewState {
        private final List<String> content;

        public RequestFailed(List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "content");
            this.content = list;
        }

        public static RequestFailed copy$default(RequestFailed requestFailed, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = requestFailed.content;
            }
            return requestFailed.copy(list);
        }

        public final List<String> component1() {
            return this.content;
        }

        public final RequestFailed copy(List<String> content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new RequestFailed(content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestFailed) && Intrinsics.areEqual(this.content, ((RequestFailed) other).content);
        }

        public final List<String> getContent() {
            return this.content;
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        public String toString() {
            return "RequestFailed(content=" + this.content + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/xh/response/libcommon/base/core/BaseViewState$ShowProgress;", "Lcom/xh/response/libcommon/base/core/BaseViewState;", "args", "", "", "(Ljava/util/List;)V", "getArgs", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ShowProgress extends BaseViewState {
        private final List<String> args;

        public ShowProgress() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public ShowProgress(List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "args");
            this.args = list;
        }

        public ShowProgress(ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : arrayList);
        }

        public static ShowProgress copy$default(ShowProgress showProgress, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = showProgress.args;
            }
            return showProgress.copy(list);
        }

        public final List<String> component1() {
            return this.args;
        }

        public final ShowProgress copy(List<String> args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return new ShowProgress(args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowProgress) && Intrinsics.areEqual(this.args, ((ShowProgress) other).args);
        }

        public final List<String> getArgs() {
            return this.args;
        }

        public int hashCode() {
            return this.args.hashCode();
        }

        public String toString() {
            return "ShowProgress(args=" + this.args + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xh/response/libcommon/base/core/BaseViewState$Toast;", "Lcom/xh/response/libcommon/base/core/BaseViewState;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Toast extends BaseViewState {
        private final String msg;

        public Toast(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "msg");
            this.msg = str;
        }

        public static Toast copy$default(Toast toast, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toast.msg;
            }
            return toast.copy(str);
        }

        public final String getMsg() {
            return this.msg;
        }

        public final Toast copy(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new Toast(msg);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Toast) && Intrinsics.areEqual(this.msg, ((Toast) other).msg);
        }

        public final String getMsg() {
            return this.msg;
        }

        public int hashCode() {
            return this.msg.hashCode();
        }

        public String toString() {
            return "Toast(msg=" + this.msg + ')';
        }
    }

    private BaseViewState() {
    }

    public BaseViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
