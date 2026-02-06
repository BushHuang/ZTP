package com.xh.module.taskrewardstu.modules.usertask.model;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.http.request.DailyTaskDeleteRequest;
import com.xh.module.taskrewardstu.modules.usertask.bean.CreateMyTaskReqBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.GradeBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryResp;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import com.yzy.http.exception.XhNetException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bJ\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0010\u001a\u00020\u000bJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004J\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0004J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/model/UserTaskModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "createMyTask", "Lkotlinx/coroutines/flow/Flow;", "", "createMyTaskReqBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/CreateMyTaskReqBean;", "createTask", "", "taskBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "deleteReward", "request", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskDeleteRequest;", "deleteTask", "editTaskBean", "editUserTask", "getStandardTasks", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryResp;", "getUserAllTask", "getUserGrade", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "judgeName", "taskNames", "", "editTaskId", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserTaskModel extends BaseRequestModel {
    public final Flow<String> createMyTask(final CreateMyTaskReqBean createMyTaskReqBean) {
        Intrinsics.checkNotNullParameter(createMyTaskReqBean, "createMyTaskReqBean");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {

            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel$createMyTask$1$1", f = "UserTaskModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00911 extends SuspendLambda implements Function3<FlowCollector<? super String>, XhNetException, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;

                C00911(Continuation<? super C00911> continuation) {
                    super(3, continuation);
                }

                @Override
                public final Object invoke(FlowCollector<? super String> flowCollector, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                    C00911 c00911 = new C00911(continuation);
                    c00911.L$0 = xhNetException;
                    return c00911.invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) throws XhNetException {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    XhNetException xhNetException = (XhNetException) this.L$0;
                    xhNetException.getFailBean().setTip("创建我的任务失败");
                    throw xhNetException;
                }
            }

            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("/api/v1/library/task/users/%d/studentId/%d/create", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(j)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest params = UserTaskModel.this.getRequest(HttpRequestMethod.POST, str).setParams(createMyTaskReqBean);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchInstance(FlowKt.flow(new UserTaskModel$createMyTask$1$invoke$$inlined$sendAsFlow$2(params, type, null)), XhNetException.class, new C00911(null));
            }
        });
    }

    public final Object createTask(UserTaskBean taskBean) {
        return checkUserId(new Function1<Long, Flow<? extends List<UserTaskBean>>>() {

            @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "it", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel$createTask$1$2", f = "UserTaskModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<UserTaskBean>>, XhNetException, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;

                AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                    super(3, continuation);
                }

                @Override
                public final Object invoke(FlowCollector<? super List<UserTaskBean>> flowCollector, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                    anonymousClass2.L$0 = xhNetException;
                    return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) throws XhNetException {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    XhNetException xhNetException = (XhNetException) this.L$0;
                    xhNetException.getFailBean().setTip("获取分类下的部分任务失败");
                    throw xhNetException;
                }
            }

            {
                super(1);
            }

            @Override
            public Flow<? extends List<UserTaskBean>> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<List<UserTaskBean>> invoke(long j) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("/api/v1/library/task/users/%d/studentId/%d/list/all", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest iHttpApiRequestAddParams = UserTaskModel.this.getRequest(HttpRequestMethod.GET, str).addParams("userId", Long.valueOf(j));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<UserTaskCategoryResp>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                final Flow flow = FlowKt.flow(new UserTaskModel$createTask$1$invoke$$inlined$sendAsFlow$2(iHttpApiRequestAddParams, type, null));
                return FlowExtendKt.catchInstance(new Flow<List<UserTaskBean>>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel$createTask$1$invoke$$inlined$map$1$2", f = "UserTaskModel.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        @Override
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = anonymousClass1.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                List<UserTaskBean> userTaskList = ((UserTaskCategoryResp) obj).getUserTaskList();
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(userTaskList, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override
                    public Object collect(FlowCollector<? super List<UserTaskBean>> flowCollector, Continuation continuation) {
                        Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, XhNetException.class, new AnonymousClass2(null));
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
                IHttpApiRequest params = UserTaskModel.this.getRequest(HttpRequestMethod.POST, "/api/v1/daily/task/users/" + j + "/delete").setParams(request);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserTaskModel$deleteReward$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "删除每日任务失败");
            }
        });
    }

    public final Flow<String> deleteTask(final UserTaskBean editTaskBean) {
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
                Object[] objArr = new Object[3];
                objArr[0] = Long.valueOf(j);
                objArr[1] = Long.valueOf(j);
                UserTaskBean userTaskBean = editTaskBean;
                objArr[2] = userTaskBean == null ? null : userTaskBean.getTaskId();
                String str = String.format("/api/v1/library/task/users/%d/studentId/%d/taskId/%s/delete", Arrays.copyOf(objArr, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest request = this.getRequest(HttpRequestMethod.DELETE, str);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserTaskModel$deleteTask$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "删除任务失败");
            }
        });
    }

    public final Flow<String> editUserTask(final UserTaskBean editTaskBean) {
        Intrinsics.checkNotNullParameter(editTaskBean, "editTaskBean");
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
                String str = String.format("/api/v1/library/task/users/%d/studentId/%d/update", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(j)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest params = UserTaskModel.this.getRequest(HttpRequestMethod.POST, str).setParams(editTaskBean);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserTaskModel$editUserTask$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "编辑任务失败");
            }
        });
    }

    public final Flow<UserTaskCategoryResp> getStandardTasks() {
        return checkUserId(new Function1<Long, Flow<? extends UserTaskCategoryResp>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends UserTaskCategoryResp> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<UserTaskCategoryResp> invoke(long j) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("/api/v1/library/task/users/%d/sample/list", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest request = UserTaskModel.this.getRequest(HttpRequestMethod.GET, str);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<UserTaskCategoryResp>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserTaskModel$getStandardTasks$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取分类下的推荐任务失败");
            }
        });
    }

    public final Flow<UserTaskCategoryResp> getUserAllTask() {
        return checkUserId(new Function1<Long, Flow<? extends UserTaskCategoryResp>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends UserTaskCategoryResp> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<UserTaskCategoryResp> invoke(long j) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("/api/v1/library/task/users/%d/studentId/%d/list/all", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(j)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest request = UserTaskModel.this.getRequest(HttpRequestMethod.GET, str);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<UserTaskCategoryResp>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserTaskModel$getUserAllTask$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取我的任务失败");
            }
        });
    }

    public final Flow<GradeBean> getUserGrade() {
        return checkUserId(new Function1<Long, Flow<? extends GradeBean>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends GradeBean> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<GradeBean> invoke(long j) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("/api/v1/configure/users/%d/student/%d/info", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(j)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest request = UserTaskModel.this.getRequest(HttpRequestMethod.GET, str);
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<GradeBean>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserTaskModel$getUserGrade$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取我的学段失败");
            }
        });
    }

    public final Flow<String> judgeName(final List<String> taskNames, final String editTaskId) {
        Intrinsics.checkNotNullParameter(taskNames, "taskNames");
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
                String str = String.format("/api/v1/library/task/users/%s/studentId/%s/task/name/judge", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(j)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                IHttpApiRequest params = UserTaskModel.this.getRequest(HttpRequestMethod.POST, str).setParams(new JudgeTaskNameRequest(taskNames, editTaskId));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserTaskModel$judgeName$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "任务名称查询失败");
            }
        });
    }
}
