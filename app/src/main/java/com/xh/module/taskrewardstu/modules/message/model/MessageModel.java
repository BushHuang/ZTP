package com.xh.module.taskrewardstu.modules.message.model;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.helper.UserRelationHelper;
import com.xh.module.taskrewardstu.http.response.MessageDto;
import com.xh.module.taskrewardstu.mmkv.MMKVHelper;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\t\u001a\u00020\u0007J \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\u00042\u0006\u0010\u000e\u001a\u00020\fJ \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000b0\u00042\u0006\u0010\u0011\u001a\u00020\f¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/model/MessageModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "createMsg", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;", "content", "", "deleteMsg", "msgId", "getMsgList", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "Lcom/xh/module/taskrewardstu/modules/message/model/MessageListResp;", "dayTime", "getRedDot", "Lcom/xh/module/taskrewardstu/modules/message/model/RedDotResp;", "startDateTime", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageModel extends BaseRequestModel {

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "Lcom/xh/module/taskrewardstu/modules/message/model/MessageListResp;", "t1", "<anonymous parameter 1>", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserRelationDTO;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.message.model.MessageModel$getMsgList$2", f = "MessageModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<Pair<? extends LocalDate, ? extends MessageListResp>, UserRelationHelper.UserRelationDTO, Continuation<? super Pair<? extends LocalDate, ? extends MessageListResp>>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override
        public Object invoke(Pair<? extends LocalDate, ? extends MessageListResp> pair, UserRelationHelper.UserRelationDTO userRelationDTO, Continuation<? super Pair<? extends LocalDate, ? extends MessageListResp>> continuation) {
            return invoke2((Pair<LocalDate, MessageListResp>) pair, userRelationDTO, (Continuation<? super Pair<LocalDate, MessageListResp>>) continuation);
        }

        public final Object invoke2(Pair<LocalDate, MessageListResp> pair, UserRelationHelper.UserRelationDTO userRelationDTO, Continuation<? super Pair<LocalDate, MessageListResp>> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = pair;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (Pair) this.L$0;
        }
    }

    public final Flow<MessageDto> createMsg(final String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return checkUserId(new Function1<Long, Flow<? extends MessageDto>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends MessageDto> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<MessageDto> invoke(long j) {
                IHttpApiRequest params = this.getRequest(HttpRequestMethod.POST, "/api/v1/message/users/" + j + "/create").setParams(new CreateMessageReq(UuidUtil.createLocalId(), j, j, content));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<MessageDto>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new MessageModel$createMsg$1$invoke$$inlined$sendAsFlowWithTip$2(params, type, null)), "添加留言失败");
            }
        });
    }

    public final Flow<String> deleteMsg(final String msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        return checkUserId(new Function1<Long, Flow<? extends String>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends String> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<String> invoke(long j) {
                IHttpApiRequest request = MessageModel.this.getRequest(HttpRequestMethod.DELETE, "/api/v1/message/" + msgId + "/users/" + j + "/delete");
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<String>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new MessageModel$deleteMsg$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "删除留言失败");
            }
        });
    }

    public final Flow<Pair<LocalDate, MessageListResp>> getMsgList(final LocalDate dayTime) {
        Intrinsics.checkNotNullParameter(dayTime, "dayTime");
        return FlowKt.zip(checkUserId(new Function1<Long, Flow<? extends Pair<? extends LocalDate, ? extends MessageListResp>>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends Pair<? extends LocalDate, ? extends MessageListResp>> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<Pair<LocalDate, MessageListResp>> invoke(long j) {
                long time = dayTime.toDate().getTime();
                IHttpApiRequest iHttpApiRequestAddParams = this.getRequest(HttpRequestMethod.GET, "/api/v1/message/users/" + j + "/list").addParams("dayTime", Long.valueOf(time)).addParams("studentId", Long.valueOf(j)).addParams("userId", Long.valueOf(j));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<MessageListResp>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                final Flow flowCatchXhNetTip = FlowExtendKt.catchXhNetTip(FlowKt.flow(new MessageModel$getMsgList$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "查询留言失败");
                final LocalDate localDate = dayTime;
                return (Flow) new Flow<Pair<? extends LocalDate, ? extends MessageListResp>>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final LocalDate $dayTime$inlined;
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.message.model.MessageModel$getMsgList$1$invoke$$inlined$map$1$2", f = "MessageModel.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                        public AnonymousClass2(FlowCollector flowCollector, LocalDate localDate) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$dayTime$inlined = localDate;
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
                                Pair pair = new Pair(this.$dayTime$inlined, (MessageListResp) obj);
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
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
                    public Object collect(FlowCollector<? super Pair<? extends LocalDate, ? extends MessageListResp>> flowCollector, Continuation continuation) {
                        Object objCollect = flowCatchXhNetTip.collect(new AnonymousClass2(flowCollector, localDate), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
            }
        }), UserRelationHelper.INSTANCE.initUserRelation(), new AnonymousClass2(null));
    }

    public final Flow<Pair<LocalDate, RedDotResp>> getRedDot(final LocalDate startDateTime) {
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        final long time = startDateTime.toDate().getTime();
        return checkUserId(new Function1<Long, Flow<? extends Pair<? extends LocalDate, ? extends RedDotResp>>>() {
            {
                super(1);
            }

            @Override
            public Flow<? extends Pair<? extends LocalDate, ? extends RedDotResp>> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<Pair<LocalDate, RedDotResp>> invoke(long j) {
                long long$default = MMKVHelper.getLong$default(Intrinsics.stringPlus("MESSAGE_RED_DOT_UPDATE_TIME_", startDateTime), 0L, null, 4, null);
                IHttpApiRequest iHttpApiRequestAddParams = this.getRequest(HttpRequestMethod.GET, "/api/v1/message/users/" + j + "/read").addParams("startDateTime", Long.valueOf(time)).addParams("studentId", Long.valueOf(j)).addParams("userId", Long.valueOf(j)).addParams("updateTime", Long.valueOf(long$default));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<RedDotResp>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                final Flow flowCatchXhNetTip = FlowExtendKt.catchXhNetTip(FlowKt.flow(new MessageModel$getRedDot$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取未读消息失败");
                final LocalDate localDate = startDateTime;
                return (Flow) new Flow<Pair<? extends LocalDate, ? extends RedDotResp>>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final LocalDate $startDateTime$inlined;
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.message.model.MessageModel$getRedDot$1$invoke$$inlined$map$1$2", f = "MessageModel.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                        public AnonymousClass2(FlowCollector flowCollector, LocalDate localDate) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$startDateTime$inlined = localDate;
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
                                Pair pair = new Pair(this.$startDateTime$inlined, (RedDotResp) obj);
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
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
                    public Object collect(FlowCollector<? super Pair<? extends LocalDate, ? extends RedDotResp>> flowCollector, Continuation continuation) {
                        Object objCollect = flowCatchXhNetTip.collect(new AnonymousClass2(flowCollector, localDate), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
            }
        });
    }
}
