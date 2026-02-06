package com.xh.response.libcommon.http.upload;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xh.response.libcommon.config.UploadConfig;
import com.xh.response.libcommon.exception.CustomException;
import com.xh.response.libcommon.exception.CustomExceptionKt;
import com.xh.response.libcommon.helper.GsonHelper;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.xh.upload.XHUploadOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.upload.XHUploadProxy;
import defpackage.C$r8$backportedMethods$utility$Double$1$hashCode;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002J8\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadHelper;", "", "()V", "TAG", "", "logE", "", "msg", "logI", "parseResult", "", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$SuccessFile;", "fileCount", "", "data", "upload", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "localPaths", "jsonParams", "aliYunExtraPath", "", "uploadAsFlow", "proxy", "Lcom/xh/xhcore/common/http/strategy/xh/upload/XHUploadOkHttpProxy;", "UploadResult", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadHelper {
    public static final UploadHelper INSTANCE = new UploadHelper();
    private static final String TAG = "UploadHelper";

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "", "()V", "Failed", "Progress", "Success", "SuccessFile", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Success;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Failed;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Progress;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class UploadResult {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Failed;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "code", "", "msg", "", "isMultiFile", "", "(ILjava/lang/String;Z)V", "getCode", "()I", "()Z", "getMsg", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Failed extends UploadResult {
            private final int code;
            private final boolean isMultiFile;
            private final String msg;

            public Failed(int i, String str, boolean z) {
                super(null);
                this.code = i;
                this.msg = str;
                this.isMultiFile = z;
            }

            public static Failed copy$default(Failed failed, int i, String str, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = failed.code;
                }
                if ((i2 & 2) != 0) {
                    str = failed.msg;
                }
                if ((i2 & 4) != 0) {
                    z = failed.isMultiFile;
                }
                return failed.copy(i, str, z);
            }

            public final int getCode() {
                return this.code;
            }

            public final String getMsg() {
                return this.msg;
            }

            public final boolean getIsMultiFile() {
                return this.isMultiFile;
            }

            public final Failed copy(int code, String msg, boolean isMultiFile) {
                return new Failed(code, msg, isMultiFile);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failed)) {
                    return false;
                }
                Failed failed = (Failed) other;
                return this.code == failed.code && Intrinsics.areEqual(this.msg, failed.msg) && this.isMultiFile == failed.isMultiFile;
            }

            public final int getCode() {
                return this.code;
            }

            public final String getMsg() {
                return this.msg;
            }

            public int hashCode() {
                int i = this.code * 31;
                String str = this.msg;
                int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
                boolean z = this.isMultiFile;
                int i2 = z;
                if (z != 0) {
                    i2 = 1;
                }
                return iHashCode + i2;
            }

            public final boolean isMultiFile() {
                return this.isMultiFile;
            }

            public String toString() {
                return "Failed(code=" + this.code + ", msg=" + ((Object) this.msg) + ", isMultiFile=" + this.isMultiFile + ')';
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Progress;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "id", "", "total", "", "now", "jsonParam", "", "(IDDLjava/lang/String;)V", "getId", "()I", "getJsonParam", "()Ljava/lang/String;", "getNow", "()D", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Progress extends UploadResult {
            private final int id;
            private final String jsonParam;
            private final double now;
            private final double total;

            public Progress(int i, double d, double d2, String str) {
                super(null);
                this.id = i;
                this.total = d;
                this.now = d2;
                this.jsonParam = str;
            }

            public static Progress copy$default(Progress progress, int i, double d, double d2, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = progress.id;
                }
                if ((i2 & 2) != 0) {
                    d = progress.total;
                }
                double d3 = d;
                if ((i2 & 4) != 0) {
                    d2 = progress.now;
                }
                double d4 = d2;
                if ((i2 & 8) != 0) {
                    str = progress.jsonParam;
                }
                return progress.copy(i, d3, d4, str);
            }

            public final int getId() {
                return this.id;
            }

            public final double getTotal() {
                return this.total;
            }

            public final double getNow() {
                return this.now;
            }

            public final String getJsonParam() {
                return this.jsonParam;
            }

            public final Progress copy(int id, double total, double now, String jsonParam) {
                return new Progress(id, total, now, jsonParam);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Progress)) {
                    return false;
                }
                Progress progress = (Progress) other;
                return this.id == progress.id && Intrinsics.areEqual((Object) Double.valueOf(this.total), (Object) Double.valueOf(progress.total)) && Intrinsics.areEqual((Object) Double.valueOf(this.now), (Object) Double.valueOf(progress.now)) && Intrinsics.areEqual(this.jsonParam, progress.jsonParam);
            }

            public final int getId() {
                return this.id;
            }

            public final String getJsonParam() {
                return this.jsonParam;
            }

            public final double getNow() {
                return this.now;
            }

            public final double getTotal() {
                return this.total;
            }

            public int hashCode() {
                int iHashCode = ((((this.id * 31) + C$r8$backportedMethods$utility$Double$1$hashCode.hashCode(this.total)) * 31) + C$r8$backportedMethods$utility$Double$1$hashCode.hashCode(this.now)) * 31;
                String str = this.jsonParam;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Progress(id=" + this.id + ", total=" + this.total + ", now=" + this.now + ", jsonParam=" + ((Object) this.jsonParam) + ')';
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\bHÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Success;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "reqId", "", "files", "", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$SuccessFile;", "isMultiFile", "", "(ILjava/util/List;Z)V", "getFiles", "()Ljava/util/List;", "()Z", "getReqId", "()I", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Success extends UploadResult {
            private final List<SuccessFile> files;
            private final boolean isMultiFile;
            private final int reqId;

            public Success(int i, List<SuccessFile> list, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "files");
                this.reqId = i;
                this.files = list;
                this.isMultiFile = z;
            }

            public static Success copy$default(Success success, int i, List list, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = success.reqId;
                }
                if ((i2 & 2) != 0) {
                    list = success.files;
                }
                if ((i2 & 4) != 0) {
                    z = success.isMultiFile;
                }
                return success.copy(i, list, z);
            }

            public final int getReqId() {
                return this.reqId;
            }

            public final List<SuccessFile> component2() {
                return this.files;
            }

            public final boolean getIsMultiFile() {
                return this.isMultiFile;
            }

            public final Success copy(int reqId, List<SuccessFile> files, boolean isMultiFile) {
                Intrinsics.checkNotNullParameter(files, "files");
                return new Success(reqId, files, isMultiFile);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return this.reqId == success.reqId && Intrinsics.areEqual(this.files, success.files) && this.isMultiFile == success.isMultiFile;
            }

            public final List<SuccessFile> getFiles() {
                return this.files;
            }

            public final int getReqId() {
                return this.reqId;
            }

            public int hashCode() {
                int iHashCode = ((this.reqId * 31) + this.files.hashCode()) * 31;
                boolean z = this.isMultiFile;
                int i = z;
                if (z != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            public final boolean isMultiFile() {
                return this.isMultiFile;
            }

            public String toString() {
                return "Success(reqId=" + this.reqId + ", files=" + this.files + ", isMultiFile=" + this.isMultiFile + ')';
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$SuccessFile;", "", "url", "", "md5", "(Ljava/lang/String;Ljava/lang/String;)V", "getMd5", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class SuccessFile {
            private final String md5;
            private final String url;

            public SuccessFile(String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
                this.md5 = str2;
            }

            public SuccessFile(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2);
            }

            public static SuccessFile copy$default(SuccessFile successFile, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = successFile.url;
                }
                if ((i & 2) != 0) {
                    str2 = successFile.md5;
                }
                return successFile.copy(str, str2);
            }

            public final String getUrl() {
                return this.url;
            }

            public final String getMd5() {
                return this.md5;
            }

            public final SuccessFile copy(String url, String md5) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new SuccessFile(url, md5);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SuccessFile)) {
                    return false;
                }
                SuccessFile successFile = (SuccessFile) other;
                return Intrinsics.areEqual(this.url, successFile.url) && Intrinsics.areEqual(this.md5, successFile.md5);
            }

            public final String getMd5() {
                return this.md5;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                int iHashCode = this.url.hashCode() * 31;
                String str = this.md5;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "SuccessFile(url=" + this.url + ", md5=" + ((Object) this.md5) + ')';
            }
        }

        private UploadResult() {
        }

        public UploadResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.http.upload.UploadHelper$uploadAsFlow$1", f = "UploadHelper.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super UploadResult>, Continuation<? super Unit>, Object> {
        final XHUploadOkHttpProxy $proxy;
        private Object L$0;
        int label;

        AnonymousClass1(XHUploadOkHttpProxy xHUploadOkHttpProxy, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$proxy = xHUploadOkHttpProxy;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$proxy, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(ProducerScope<? super UploadResult> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                final boolean z = this.$proxy.getLocalPaths() != null;
                this.$proxy.setExchangeToMainThread(false);
                final XHUploadOkHttpProxy xHUploadOkHttpProxy = this.$proxy;
                xHUploadOkHttpProxy.setCallback(new XHRequestCallBack.XHUploadCallBack() {
                    @Override
                    public void failed(int code, String msg) {
                        if (z) {
                            UploadHelper.INSTANCE.logE("多文件上传失败，code-->" + code + "，msg-->" + ((Object) msg));
                        } else {
                            UploadHelper.INSTANCE.logE("单文件上传失败，code-->" + code + "，msg-->" + ((Object) msg));
                        }
                        ProducerScope<UploadResult> producerScope2 = producerScope;
                        boolean z2 = z;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            producerScope2.mo2947trySendJP2dKIU(new UploadResult.Failed(code, msg, z2));
                            Result.m1512constructorimpl(Boolean.valueOf(SendChannel.DefaultImpls.close$default(producerScope2, null, 1, null)));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                    }

                    @Override
                    public void onProgress(int id, double total, double now, String jsonParam) {
                        ProducerScope<UploadResult> producerScope2 = producerScope;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Result.m1512constructorimpl(ChannelResult.m2952boximpl(producerScope2.mo2947trySendJP2dKIU(new UploadResult.Progress(id, total, now, jsonParam))));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                    }

                    @Override
                    public void success(int reqId, String filePath) {
                        Object objM1512constructorimpl;
                        int length;
                        boolean z2 = z;
                        XHUploadOkHttpProxy xHUploadOkHttpProxy2 = xHUploadOkHttpProxy;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            if (z2) {
                                String[] localPaths = xHUploadOkHttpProxy2.getLocalPaths();
                                length = localPaths == null ? 0 : localPaths.length;
                            } else {
                                length = 1;
                            }
                            objM1512constructorimpl = Result.m1512constructorimpl(UploadHelper.INSTANCE.parseResult(length, filePath));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        ProducerScope<UploadResult> producerScope2 = producerScope;
                        boolean z3 = z;
                        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                            List list = (List) objM1512constructorimpl;
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                producerScope2.mo2947trySendJP2dKIU(new UploadResult.Success(reqId, list, z3));
                                Result.m1512constructorimpl(Boolean.valueOf(SendChannel.DefaultImpls.close$default(producerScope2, null, 1, null)));
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m1512constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                        if (thM1515exceptionOrNullimpl == null) {
                            return;
                        }
                        failed(-1, thM1515exceptionOrNullimpl.getMessage());
                    }
                });
                final XHUploadOkHttpProxy xHUploadOkHttpProxy2 = (XHUploadOkHttpProxy) this.$proxy.request();
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        if (xHUploadOkHttpProxy2.isCanceled()) {
                            return;
                        }
                        xHUploadOkHttpProxy2.cancel();
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private UploadHelper() {
    }

    private final void logE(String msg) {
        LogUtils.Companion.e$default(LogUtils.INSTANCE, "UploadHelper", msg, null, 4, null);
    }

    private final void logI(String msg) {
        LogUtils.Companion.i$default(LogUtils.INSTANCE, "UploadHelper", msg, null, 4, null);
    }

    private final List<UploadResult.SuccessFile> parseResult(int fileCount, String data) throws CustomException {
        Object objM1512constructorimpl;
        Object objM1512constructorimpl2;
        logI("解析数据，fileCount-->" + fileCount + "，data-->" + ((Object) data));
        byte b = 0;
        byte b2 = 0;
        if (fileCount == 1) {
            String str = data;
            if (!(str == null || StringsKt.isBlank(str))) {
                return CollectionsKt.arrayListOf(new UploadResult.SuccessFile(data, b2 == true ? 1 : 0, 2, b == true ? 1 : 0));
            }
            CustomExceptionKt.customError("单文件上传成功数据解析出错");
            throw new KotlinNothingValueException();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper = GsonHelper.INSTANCE;
            Type type = new TypeToken<List<? extends UploadResult.SuccessFile>>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(data, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        List<UploadResult.SuccessFile> list = (List) (Result.m1518isFailureimpl(objM1512constructorimpl) ? null : objM1512constructorimpl);
        List<UploadResult.SuccessFile> list2 = list;
        if ((list2 == null || list2.isEmpty()) || fileCount != list.size()) {
            CustomExceptionKt.customError("多文件上传成功数据解析出错");
            throw new KotlinNothingValueException();
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                StringsKt.isBlank(((UploadResult.SuccessFile) it.next()).getUrl());
            }
            objM1512constructorimpl2 = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1512constructorimpl2 = Result.m1512constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl2) == null) {
            return list;
        }
        CustomExceptionKt.customError("多文件上传成功数据解析出错");
        throw new KotlinNothingValueException();
    }

    public static Flow upload$default(UploadHelper uploadHelper, List list, String str, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "{\"timeout\":30000}";
        }
        if ((i & 4) != 0) {
            list2 = UploadConfig.INSTANCE.getAliYunExtraPath();
        }
        return uploadHelper.upload(list, str, list2);
    }

    private final Flow<UploadResult> uploadAsFlow(XHUploadOkHttpProxy proxy) {
        return FlowKt.flowOn(FlowKt.callbackFlow(new AnonymousClass1(proxy, null)), Dispatchers.getIO());
    }

    public final Flow<UploadResult> upload(List<String> localPaths, String jsonParams, List<String> aliYunExtraPath) {
        Intrinsics.checkNotNullParameter(localPaths, "localPaths");
        XHUploadOkHttpProxy xHUploadOkHttpProxyCreateOkHttp = XHUploadProxy.createOkHttp();
        if (localPaths.size() == 1) {
            xHUploadOkHttpProxyCreateOkHttp.setUrl(UploadConfig.INSTANCE.getUploadUrl());
            xHUploadOkHttpProxyCreateOkHttp.setLocalPath((String) CollectionsKt.firstOrNull((List) localPaths));
        } else {
            xHUploadOkHttpProxyCreateOkHttp.setUrl(UploadConfig.INSTANCE.getUploadZipUrl());
            Object[] array = localPaths.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            xHUploadOkHttpProxyCreateOkHttp.setLocalPaths((String[]) array);
        }
        xHUploadOkHttpProxyCreateOkHttp.setRequestJsonParams(jsonParams);
        xHUploadOkHttpProxyCreateOkHttp.setAliyunExtraPath(aliYunExtraPath);
        Intrinsics.checkNotNullExpressionValue(xHUploadOkHttpProxyCreateOkHttp, "proxy");
        return uploadAsFlow(xHUploadOkHttpProxyCreateOkHttp);
    }
}
