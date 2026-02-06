package com.xh.module.taskrewardstu.modules.main;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.http.response.UserStarResponse;
import com.xh.module.taskrewardstu.modules.taskwards.bean.TaskDetailResponse;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/main/TaskRewardModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "getTaskDetail", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/modules/taskwards/bean/TaskDetailResponse;", "startDateTime", "", "studentTaskId", "", "getUserStar", "Lcom/xh/module/taskrewardstu/http/response/UserStarResponse;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardModel extends BaseRequestModel {
    public final Flow<TaskDetailResponse> getTaskDetail(final long startDateTime, final String studentTaskId) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        return checkUserId(new Function1<Long, Flow<? extends TaskDetailResponse>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends TaskDetailResponse> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<TaskDetailResponse> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = TaskRewardModel.this.getRequest(HttpRequestMethod.GET, "/api/v1/task/users/" + j + "/detail").addParams("startDateTime", Long.valueOf(startDateTime)).addParams("studentTaskId", studentTaskId);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<TaskDetailResponse>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardModel$getTaskDetail$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取任务详情失败");
            }
        });
    }

    public final Flow<UserStarResponse> getUserStar() {
        return checkUserId(new Function1<Long, Flow<? extends UserStarResponse>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends UserStarResponse> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<UserStarResponse> invoke(long j) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("/api/v1/students/%d/stars", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest request = TaskRewardModel.this.getRequest(HttpRequestMethod.GET, str);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<UserStarResponse>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardModel$getUserStar$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取我的星星失败");
            }
        });
    }
}
