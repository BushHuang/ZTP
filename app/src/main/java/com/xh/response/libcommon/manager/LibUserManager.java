package com.xh.response.libcommon.manager;

import com.xh.response.libcommon.event.UserChildChangeEvent;
import com.xh.response.libcommon.exception.UserErrorException;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ9\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\n0\u000eH\u0086\bø\u0001\u0000J\u0006\u0010\u0011\u001a\u00020\u0004J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\r\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\r\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ9\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\n0\u000eH\u0086\bø\u0001\u0000J\u0006\u0010\u0017\u001a\u00020\u0004J\u001f\u0010\u0018\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\f¢\u0006\u0002\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u001cR\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001e"}, d2 = {"Lcom/xh/response/libcommon/manager/LibUserManager;", "", "()V", "childUserId", "", "Ljava/lang/Long;", "userId", "getChildUserId", "()Ljava/lang/Long;", "getChildUserIdWithCheck", "", "throwError", "", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "getChildUserIdWithError", "getCpvdUser", "Lcom/xuehai/provider/core/dto/CPVDUser;", "getCpvdUserId", "getUserId", "getUserIdWithCheck", "getUserIdWithError", "setChildUserId", "event", "(Ljava/lang/Long;Z)V", "setUserId", "(Ljava/lang/Long;)V", "Companion", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LibUserManager {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<LibUserManager> instance$delegate = LazyKt.lazy(new Function0<LibUserManager>() {
        @Override
        public final LibUserManager invoke() {
            return new LibUserManager(null);
        }
    });
    private Long childUserId;
    private Long userId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/xh/response/libcommon/manager/LibUserManager$Companion;", "", "()V", "instance", "Lcom/xh/response/libcommon/manager/LibUserManager;", "getInstance", "()Lcom/xh/response/libcommon/manager/LibUserManager;", "instance$delegate", "Lkotlin/Lazy;", "get", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final LibUserManager getInstance() {
            return (LibUserManager) LibUserManager.instance$delegate.getValue();
        }

        @JvmStatic
        public final LibUserManager get() {
            return getInstance();
        }
    }

    private LibUserManager() {
    }

    public LibUserManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final LibUserManager get() {
        return INSTANCE.get();
    }

    public static void getChildUserIdWithCheck$default(LibUserManager libUserManager, boolean z, Function1 function1, int i, Object obj) throws Throwable {
        Object objM1512constructorimpl;
        if ((i & 1) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(function1, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Long.valueOf(libUserManager.getChildUserIdWithError()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
            function1.invoke(Long.valueOf(((Number) objM1512constructorimpl).longValue()));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null && z) {
            throw thM1515exceptionOrNullimpl;
        }
    }

    public static void getUserIdWithCheck$default(LibUserManager libUserManager, boolean z, Function1 function1, int i, Object obj) throws Throwable {
        Object objM1512constructorimpl;
        if ((i & 1) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(function1, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Long.valueOf(libUserManager.getUserIdWithError()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
            function1.invoke(Long.valueOf(((Number) objM1512constructorimpl).longValue()));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null && z) {
            throw thM1515exceptionOrNullimpl;
        }
    }

    public static void setChildUserId$default(LibUserManager libUserManager, Long l, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        libUserManager.setChildUserId(l, z);
    }

    public final Long getChildUserId() {
        return this.childUserId;
    }

    public final void getChildUserIdWithCheck(boolean throwError, Function1<? super Long, Unit> block) throws Throwable {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Long.valueOf(getChildUserIdWithError()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
            block.invoke(Long.valueOf(((Number) objM1512constructorimpl).longValue()));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null && throwError) {
            throw thM1515exceptionOrNullimpl;
        }
    }

    public final long getChildUserIdWithError() throws UserErrorException {
        Long childUserId = getChildUserId();
        if (childUserId != null) {
            return childUserId.longValue();
        }
        throw new UserErrorException(0, "用户信息错误", 1, null);
    }

    public final CPVDUser getCpvdUser() {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(CPVDUserData.getUser(XhBaseApplication.mContext));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
            LogUtils.INSTANCE.e("获取CPVD用户数据失败");
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        return (CPVDUser) objM1512constructorimpl;
    }

    public final Long getCpvdUserId() {
        CPVDUser cpvdUser = getCpvdUser();
        if (cpvdUser == null) {
            return null;
        }
        return Long.valueOf(cpvdUser.getUserId());
    }

    public final Long getUserId() {
        Long l = this.userId;
        return l == null ? getCpvdUserId() : l;
    }

    public final void getUserIdWithCheck(boolean throwError, Function1<? super Long, Unit> block) throws Throwable {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Long.valueOf(getUserIdWithError()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
            block.invoke(Long.valueOf(((Number) objM1512constructorimpl).longValue()));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null && throwError) {
            throw thM1515exceptionOrNullimpl;
        }
    }

    public final long getUserIdWithError() throws UserErrorException {
        Long userId = getUserId();
        if (userId != null) {
            return userId.longValue();
        }
        throw new UserErrorException(0, "用户信息错误", 1, null);
    }

    public final void setChildUserId(Long childUserId, boolean event) {
        this.childUserId = childUserId;
        if (event) {
            EventBusUtil.send(new UserChildChangeEvent(childUserId));
        }
    }

    public final void setUserId(Long userId) {
        this.userId = userId;
    }
}
