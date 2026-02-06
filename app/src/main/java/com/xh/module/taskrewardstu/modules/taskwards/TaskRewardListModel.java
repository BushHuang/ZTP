package com.xh.module.taskrewardstu.modules.taskwards;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.http.request.CancelImportantRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskCopyRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskDeleteRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskImportantRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskSelfCommentRequest;
import com.xh.module.taskrewardstu.http.response.DailyTaskResponse;
import com.xh.module.taskrewardstu.utils.UuidUtil;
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

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u0012J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0015\u001a\u00020\bJ3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "cancelImportant", "Lkotlinx/coroutines/flow/Flow;", "", "studentTaskId", "time", "", "comment", "request", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskSelfCommentRequest;", "copyTasks", "dailyTaskCopyRequest", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCopyRequest;", "createReward", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "deleteReward", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskDeleteRequest;", "getRewardList", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskResponse;", "startDateTime", "setImportant", "important", "", "type", "", "(ZLjava/lang/String;JLjava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardListModel extends BaseRequestModel {
    public final Flow<String> cancelImportant(final String studentTaskId, final long time) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                IHttpApiRequest params = this.getRequest(HttpRequestMethod.POST, "/api/v1/daily/task/users/" + j + "/cancel/important").setParams(new CancelImportantRequest(time, studentTaskId));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardListModel$cancelImportant$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "设置重要事项失败");
            }
        });
    }

    public final Flow<String> comment(final DailyTaskSelfCommentRequest request) {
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
                IHttpApiRequest params = TaskRewardListModel.this.getRequest(HttpRequestMethod.POST, "/api/v1/daily/task/users/" + j + "/self/comment").setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardListModel$comment$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "切换每日任务完成状态失败");
            }
        });
    }

    public final Flow<String> copyTasks(final DailyTaskCopyRequest dailyTaskCopyRequest) {
        Intrinsics.checkNotNullParameter(dailyTaskCopyRequest, "dailyTaskCopyRequest");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("/api/v2/daily/task/users/%d/create/batch", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest params = TaskRewardListModel.this.getRequest(HttpRequestMethod.POST, str).setParams(dailyTaskCopyRequest);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardListModel$copyTasks$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "复制清单失败");
            }
        });
    }

    public final Flow<String> createReward(final DailyTaskCreateRequest request) {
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
                request.setStudentId(j);
                IHttpApiRequest params = this.getRequest(HttpRequestMethod.POST, "/api/v2/daily/task/users/" + j + "/create").setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardListModel$createReward$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "创建每日任务失败");
            }
        });
    }

    public final Flow<String> deleteReward(final DailyTaskDeleteRequest request) {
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
                IHttpApiRequest params = TaskRewardListModel.this.getRequest(HttpRequestMethod.POST, "/api/v1/daily/task/users/" + j + "/delete").setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardListModel$deleteReward$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "删除每日任务失败");
            }
        });
    }

    public final Flow<DailyTaskResponse> getRewardList(final long startDateTime) {
        return checkUserId(new Function1<Long, Flow<? extends DailyTaskResponse>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends DailyTaskResponse> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<DailyTaskResponse> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = TaskRewardListModel.this.getRequest(HttpRequestMethod.GET, "/api/v3/daily/task/users/" + j + "/list").addParams("studentId", Long.valueOf(j)).addParams("dayTime", Long.valueOf(startDateTime));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<DailyTaskResponse>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardListModel$getRewardList$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取每日任务列表失败");
            }
        });
    }

    public final Flow<String> setImportant(final boolean important, final String studentTaskId, final long time, final Integer type) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                IHttpApiRequest params = this.getRequest(HttpRequestMethod.POST, "/api/v1/daily/task/users/" + j + "/important").setParams(new DailyTaskImportantRequest(important, UuidUtil.createLocalId(), time, j, studentTaskId, type));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type2 = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardListModel$setImportant$1$invoke$$inlined$sendAsFlowWithTip$2(params, type2, null)), "设置重要事项失败");
            }
        });
    }
}
