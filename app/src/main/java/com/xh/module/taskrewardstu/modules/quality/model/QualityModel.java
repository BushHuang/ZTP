package com.xh.module.taskrewardstu.modules.quality.model;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskEditRequest;
import com.xh.module.taskrewardstu.http.request.RepeatCheckReq;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangeType;
import com.xh.module.taskrewardstu.modules.quality.net.UserServiceCode;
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

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/model/QualityModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "createReward", "Lkotlinx/coroutines/flow/Flow;", "", "request", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "getUserCode", "Lcom/xh/module/taskrewardstu/modules/quality/net/UserServiceCode;", "onBatchDeleteTask", "startDateTime", "", "studentTaskId", "checkedTypeEnum", "Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangeType;", "onBatchEditTask", "bean", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "repeatCheck", "Lcom/xh/module/taskrewardstu/http/request/RepeatCheckReq;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityModel extends BaseRequestModel {
    public static final QualityModel INSTANCE = new QualityModel();

    private QualityModel() {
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
                IHttpApiRequest params = QualityModel.INSTANCE.getRequest(HttpRequestMethod.POST, "/api/v1/quality/task/users/" + j + "/create").setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new QualityModel$createReward$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "创建素养任务失败");
            }
        });
    }

    public final Flow<UserServiceCode> getUserCode() {
        return checkUserId(new Function1<Long, Flow<? extends UserServiceCode>>() {
            @Override
            public Flow<? extends UserServiceCode> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<UserServiceCode> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = QualityModel.INSTANCE.getRequest(HttpRequestMethod.GET, "/api/v1/configure/users/" + j + "/service/code").addParams("studentId", Long.valueOf(j));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<UserServiceCode>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new QualityModel$getUserCode$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取用户服务失败");
            }
        });
    }

    public final Flow<String> onBatchDeleteTask(final long startDateTime, final String studentTaskId, final ChooseRangeType checkedTypeEnum) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        Intrinsics.checkNotNullParameter(checkedTypeEnum, "checkedTypeEnum");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = QualityModel.INSTANCE.getRequest(HttpRequestMethod.DELETE, "/api/v1/daily/tasks/" + studentTaskId + "/delete/batch").addParams("deleteType", checkedTypeEnum.name()).addParams("dayTime", Long.valueOf(startDateTime)).addParams("taskId", studentTaskId).addParams("userId", Long.valueOf(j));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new QualityModel$onBatchDeleteTask$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "删除任务失败");
            }
        });
    }

    public final Flow<String> onBatchEditTask(final DailyTaskEditRequest bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                IHttpApiRequest params = QualityModel.INSTANCE.getRequest(HttpRequestMethod.PUT, "/api/v2/daily/tasks/" + ((Object) bean.getStudentTaskId()) + "/edit/batch").setParams(bean);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new QualityModel$onBatchEditTask$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "任务修改失败");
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
                IHttpApiRequest params = QualityModel.INSTANCE.getRequest(HttpRequestMethod.POST, str).setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new QualityModel$repeatCheck$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "验证接口调用失败");
            }
        });
    }
}
