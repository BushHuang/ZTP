package com.xh.module.taskrewardstu.modules.plan.model;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.modules.plan.http.res.StudyPlanBean;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/model/MyStudyPlanModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "getData", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;", "mockData", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyStudyPlanModel extends BaseRequestModel {
    private final List<StudyPlanBean> mockData() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < 10) {
            int i2 = i + 1;
            arrayList.add(new StudyPlanBean(null, null, null, null, null, null, StringsKt.repeat("我是标题", i2), null, Integer.valueOf(i % 3), null, null, 1, 0, null, null, 30399, null));
            i = i2;
        }
        return arrayList;
    }

    public final Flow<List<StudyPlanBean>> getData() {
        return checkUserId(new Function1<Long, Flow<? extends List<? extends StudyPlanBean>>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends List<? extends StudyPlanBean>> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<List<StudyPlanBean>> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = MyStudyPlanModel.this.getRequest(HttpRequestMethod.GET, "/study-plan/api/v1/plans/brief/join").addParams("studentId", Long.valueOf(j)).addParams("clientType", 2);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<List<? extends StudyPlanBean>>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new MyStudyPlanModel$getData$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取计划列表失败");
            }
        });
    }
}
