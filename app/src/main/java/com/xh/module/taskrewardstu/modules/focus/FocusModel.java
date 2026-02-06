package com.xh.module.taskrewardstu.modules.focus;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.http.request.AbsorbedSaveRequest;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/focus/FocusModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "stopFocus", "Lkotlinx/coroutines/flow/Flow;", "", "duration", "", "endTime", "startDateTime", "startTime", "userTaskId", "taskName", "localId", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FocusModel extends BaseRequestModel {
    public final Flow<String> stopFocus(final long duration, final long endTime, final long startDateTime, final long startTime, final String userTaskId, final String taskName, final String localId) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(localId, "localId");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                IHttpApiRequest params = this.getRequest(HttpRequestMethod.POST, "/api/v1/absorbed/studentId/" + j + "/save").setParams(new AbsorbedSaveRequest(duration, endTime, startDateTime, startTime, userTaskId, taskName, 1, localId));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new FocusModel$stopFocus$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "专注保存失败");
            }
        });
    }
}
