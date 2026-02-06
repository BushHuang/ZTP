package com.xh.module.taskrewardstu.modules.notification;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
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

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/notification/NotificationModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "getList", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationResp;", "pageIndex", "", "getUnReadCount", "Lcom/xh/module/taskrewardstu/modules/notification/UnReadResp;", "read", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationModel extends BaseRequestModel {
    public final Flow<NotificationResp> getList(final int pageIndex) {
        return checkUserId(new Function1<Long, Flow<? extends NotificationResp>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends NotificationResp> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<NotificationResp> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = NotificationModel.this.getRequest(HttpRequestMethod.GET, "/api/v1/notifications/student").addParams("studentId", Long.valueOf(j)).addParams("page", Integer.valueOf(pageIndex)).addParams("size", 20);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<NotificationResp>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new NotificationModel$getList$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取消息列表失败");
            }
        });
    }

    public final Flow<UnReadResp> getUnReadCount() {
        return checkUserId(new Function1<Long, Flow<? extends UnReadResp>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends UnReadResp> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<UnReadResp> invoke(long j) {
                IHttpApiRequest request = NotificationModel.this.getRequest(HttpRequestMethod.GET, "/api/v1/notifications/students/" + j + "/unread");
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<UnReadResp>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new NotificationModel$getUnReadCount$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取未读消息失败");
            }
        });
    }

    public final Flow<String> read() {
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                IHttpApiRequest request = NotificationModel.this.getRequest(HttpRequestMethod.PUT, "/api/v1/notifications/students/" + j + "/read");
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new NotificationModel$read$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "读消息失败");
            }
        });
    }
}
