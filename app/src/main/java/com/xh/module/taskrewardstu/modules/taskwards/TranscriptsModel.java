package com.xh.module.taskrewardstu.modules.taskwards;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.http.response.QualityDetailResponse;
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

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "getQualityDetailInfo", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/http/response/QualityDetailResponse;", "studentTaskId", "", "qualityType", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TranscriptsModel extends BaseRequestModel {
    public final Flow<QualityDetailResponse> getQualityDetailInfo(final String studentTaskId, final int qualityType) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        return checkUserId(new Function1<Long, Flow<? extends QualityDetailResponse>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends QualityDetailResponse> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<QualityDetailResponse> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = TranscriptsModel.this.getRequest(HttpRequestMethod.GET, "/api/v1/quality/task/detail/info").addParams("studentTaskId", studentTaskId).addParams("qualityType", Integer.valueOf(qualityType)).addParams("userId", Long.valueOf(j));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<QualityDetailResponse>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TranscriptsModel$getQualityDetailInfo$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取成绩单详情失败");
            }
        });
    }
}
