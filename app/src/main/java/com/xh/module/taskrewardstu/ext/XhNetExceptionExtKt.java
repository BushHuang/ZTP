package com.xh.module.taskrewardstu.ext;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xh.response.libcommon.helper.GsonHelper;
import com.yzy.http.exception.BusinessBean;
import com.yzy.http.exception.RequestFailBean;
import com.yzy.http.exception.XhNetException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getBusinessBean", "Lcom/yzy/http/exception/BusinessBean;", "", "module_task_reward_stu_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class XhNetExceptionExtKt {
    public static final BusinessBean getBusinessBean(Throwable th) {
        Object objM1512constructorimpl;
        RequestFailBean failBean;
        Object objM1512constructorimpl2;
        Intrinsics.checkNotNullParameter(th, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            GsonHelper gsonHelper = GsonHelper.INSTANCE;
            XhNetException xhNetException = th instanceof XhNetException ? (XhNetException) th : null;
            String msg = (xhNetException == null || (failBean = xhNetException.getFailBean()) == null) ? null : failBean.getMsg();
            try {
                Result.Companion companion2 = Result.INSTANCE;
                Gson gson = GsonHelper.INSTANCE.getGson();
                GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
                Type type = new TypeToken<BusinessBean>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                objM1512constructorimpl2 = Result.m1512constructorimpl(gson.fromJson(msg, type));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM1512constructorimpl2 = Result.m1512constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m1518isFailureimpl(objM1512constructorimpl2)) {
                objM1512constructorimpl2 = null;
            }
            objM1512constructorimpl = Result.m1512constructorimpl((BusinessBean) objM1512constructorimpl2);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th3));
        }
        return (BusinessBean) (Result.m1518isFailureimpl(objM1512constructorimpl) ? null : objM1512constructorimpl);
    }
}
