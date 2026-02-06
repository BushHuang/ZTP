package com.xh.module.taskrewardstu.modules.models;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.http.request.DailyTaskEditRequest;
import com.xh.module.taskrewardstu.http.request.RepeatCheckReq;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/models/BatchReqModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "deleteTask", "Lkotlinx/coroutines/flow/Flow;", "", "taskId", "dayTime", "", "deleteType", "editTask", "request", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "repeatCheck", "Lcom/xh/module/taskrewardstu/http/request/RepeatCheckReq;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BatchReqModel extends BaseRequestModel {
    public final Flow<String> deleteTask(final String taskId, final long dayTime, final String deleteType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(deleteType, "deleteType");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                String str = String.format("/api/v1/daily/tasks/%s/delete/batch", Arrays.copyOf(new Object[]{taskId}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                IHttpApiRequest iHttpApiRequestAddParams = this.getRequest(HttpRequestMethod.DELETE, str).addParams("deleteType", deleteType).addParams("dayTime", Long.valueOf(dayTime));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new BatchReqModel$deleteTask$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "删除任务失败");
            }
        });
    }

    public final Flow<String> editTask(final DailyTaskEditRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                request.setStudentId(Long.valueOf(j));
                String str = String.format("/api/v2/daily/tasks/%s/edit/batch", Arrays.copyOf(new Object[]{request.getStudentTaskId()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                IHttpApiRequest params = this.getRequest(HttpRequestMethod.PUT, str).setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new BatchReqModel$editTask$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "编辑任务失败");
            }
        });
    }

    public final Flow<String> repeatCheck(final RepeatCheckReq request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                request.setStudentId(Long.valueOf(j));
                String str = String.format("/api/v1/daily/task/users/%s/repeat/check", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                IHttpApiRequest params = this.getRequest(HttpRequestMethod.POST, str).setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new BatchReqModel$repeatCheck$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "验证接口调用失败");
            }
        });
    }
}
