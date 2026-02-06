package com.xh.module.taskrewardstu.modules.quality.helper;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.xh.module.taskrewardstu.OnTaskRewardPlatformListener;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.event.RefreshDailyTaskListEvent;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskEditRequest;
import com.xh.module.taskrewardstu.http.request.RepeatCheckReq;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.manager.TaskRewardAppJumpManager;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangDialog;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangeType;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.bean.QualityCatalogBean;
import com.xh.module.taskrewardstu.modules.quality.dialog.QualityTaskAddDialog;
import com.xh.module.taskrewardstu.modules.quality.model.QualityModel;
import com.xh.module.taskrewardstu.modules.quality.net.UserServiceCode;
import com.xh.module.taskrewardstu.modules.quality.widget.catalog.bean.CatalogWarp;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.response.libcommon.utils.PackageInfoUtil;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.yzy.http.exception.BusinessBean;
import com.yzy.http.exception.XhNetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fJL\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cJ&\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002J,\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cJ>\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cJ.\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002J\"\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\nJ\u000e\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nJ$\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u00103\u001a\u00020\u0004H\u0002J\u0016\u00104\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00105\u001a\u00020\nJ&\u00104\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00105\u001a\u00020\n2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002J\u001e\u00107\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020\nJ(\u0010:\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020-2\u0006\u0010;\u001a\u00020\u0004H\u0002J \u0010<\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00105\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010>J0\u0010?\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020\u00192\b\u0010=\u001a\u0004\u0018\u00010>J.\u0010C\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002J\u0018\u0010E\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010F\u001a\u00020\nH\u0002J&\u0010G\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010H\u001a\u00020IR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskHelper;", "", "()V", "ERROR_CODE_QUALITY_PROGRESS", "", "ERROR_CODE_QUALITY_REPEAT", "catalogWarpToCatalogBean", "", "Lcom/xh/module/taskrewardstu/modules/quality/bean/QualityCatalogBean;", "bookId", "", "catalogs", "", "Lcom/xh/module/taskrewardstu/modules/quality/widget/catalog/bean/CatalogWarp;", "checkAndEditTask", "", "context", "Landroid/content/Context;", "fm", "Landroidx/fragment/app/FragmentManager;", "viewModel", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "taskBean", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "isSingleChangeDate", "", "oldActualDayList", "successBlock", "Lkotlin/Function0;", "checkCanArrangement", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "success", "createTask", "req", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "deleteTask", "baseViewModel", "task", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "startDateTime", "editTask", "genQualityTaskName", "taskTypeEnum", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "studyTarget", "", "institutionName", "getLaunchAppUninstalledTipsText", "appName", "getWithoutHistoryDate", "dateList", "now", "launchAiClassroomApp", "classroomId", "errorBlock", "launchQualityApp", "qualityType", "qualityId", "launchQualityAppWithGuide", "dataTime", "openAiClassroom", "listener", "Lcom/xh/module/taskrewardstu/OnTaskRewardPlatformListener;", "openQualityApp", "typeEnum", "data", "isFromPlatform", "repeatCheck", "startDayTime", "showQualityTaskRepeatDialog", "msg", "showTaskAdd", "date", "Lorg/joda/time/LocalDate;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskHelper {
    private static final long ERROR_CODE_QUALITY_PROGRESS = 1003;
    private static final long ERROR_CODE_QUALITY_REPEAT = 1001;
    public static final QualityTaskHelper INSTANCE = new QualityTaskHelper();

    private QualityTaskHelper() {
    }

    private final void checkCanArrangement(LibBaseViewModel viewModel, final Context context, final Function0<Unit> success) {
        final Flow<UserServiceCode> userCode = QualityModel.INSTANCE.getUserCode();
        ViewModelReqsKt.request$default(viewModel, FlowKt.m2971catch(new Flow<Boolean>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$checkCanArrangement$$inlined$map$1$2", f = "QualityTaskHelper.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                        Boolean boolBoxBoolean = Boxing.boxBoolean(((UserServiceCode) obj).checkNext());
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = userCode.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new QualityTaskHelper$checkCanArrangement$req$2(null)), null, new Function1<ViewModelReqBuilder<Boolean>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$checkCanArrangement$1$1", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00561 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                final Context $context;
                final Function0<Unit> $success;
                boolean Z$0;
                int label;

                C00561(Function0<Unit> function0, Context context, Continuation<? super C00561> continuation) {
                    super(2, continuation);
                    this.$success = function0;
                    this.$context = context;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00561 c00561 = new C00561(this.$success, this.$context, continuation);
                    c00561.Z$0 = ((Boolean) obj).booleanValue();
                    return c00561;
                }

                @Override
                public Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                    return invoke(bool.booleanValue(), continuation);
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return ((C00561) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.Z$0) {
                        this.$success.invoke();
                    } else {
                        Dialogs.showTipDialog(this.$context, "仅家庭版有此服务", "我知道了");
                    }
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<Boolean> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<Boolean> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00561(success, context, null));
            }
        }, 2, null);
    }

    private final void editTask(final Context context, BaseViewModel viewModel, DailyTaskEditRequest req, final Function0<Unit> successBlock) {
        final Long startDateTime = req.getStartDateTime();
        ViewModelReqsKt.request$default(viewModel, QualityModel.INSTANCE.onBatchEditTask(req), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$editTask$1$1", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00601 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final Long $startDateTime;
                final Function0<Unit> $successBlock;
                int label;

                C00601(Long l, Function0<Unit> function0, Continuation<? super C00601> continuation) {
                    super(2, continuation);
                    this.$startDateTime = l;
                    this.$successBlock = function0;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00601(this.$startDateTime, this.$successBlock, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00601) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ToastExtendKt.toast$default("素养任务布置成功", false, 1, (Object) null);
                    EventBusUtil.send(new RefreshDailyTaskListEvent(this.$startDateTime));
                    this.$successBlock.invoke();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "business", "Lcom/yzy/http/exception/BusinessBean;", "<anonymous parameter 1>", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$editTask$1$2", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function4<FlowCollector<? super String>, BusinessBean, XhNetException, Continuation<? super Unit>, Object> {
                final Context $context;
                Object L$0;
                int label;

                AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
                    super(4, continuation);
                    this.$context = context;
                }

                @Override
                public final Object invoke(FlowCollector<? super String> flowCollector, BusinessBean businessBean, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, continuation);
                    anonymousClass2.L$0 = businessBean;
                    return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BusinessBean businessBean = (BusinessBean) this.L$0;
                    QualityTaskHelper qualityTaskHelper = QualityTaskHelper.INSTANCE;
                    Context context = this.$context;
                    String msg = businessBean.getMsg();
                    if (msg == null) {
                        msg = "";
                    }
                    qualityTaskHelper.showQualityTaskRepeatDialog(context, msg);
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "business", "Lcom/yzy/http/exception/BusinessBean;", "<anonymous parameter 1>", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$editTask$1$3", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass3 extends SuspendLambda implements Function4<FlowCollector<? super String>, BusinessBean, XhNetException, Continuation<? super Unit>, Object> {
                final Context $context;
                Object L$0;
                int label;

                AnonymousClass3(Context context, Continuation<? super AnonymousClass3> continuation) {
                    super(4, continuation);
                    this.$context = context;
                }

                @Override
                public final Object invoke(FlowCollector<? super String> flowCollector, BusinessBean businessBean, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$context, continuation);
                    anonymousClass3.L$0 = businessBean;
                    return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BusinessBean businessBean = (BusinessBean) this.L$0;
                    QualityTaskHelper qualityTaskHelper = QualityTaskHelper.INSTANCE;
                    Context context = this.$context;
                    String msg = businessBean.getMsg();
                    if (msg == null) {
                        msg = "";
                    }
                    qualityTaskHelper.showQualityTaskRepeatDialog(context, msg);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00601(startDateTime, successBlock, null));
                viewModelReqBuilder.onBusinessCode(1001L, new AnonymousClass2(context, null));
                viewModelReqBuilder.onBusinessCode(1003L, new AnonymousClass3(context, null));
            }
        }, 2, null);
    }

    public static String genQualityTaskName$default(QualityTaskHelper qualityTaskHelper, QualityTaskTypeEnum qualityTaskTypeEnum, int i, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        return qualityTaskHelper.genQualityTaskName(qualityTaskTypeEnum, i, str);
    }

    private final List<Long> getWithoutHistoryDate(List<Long> dateList, long now) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : dateList) {
            if (((Number) obj).longValue() >= now) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void launchAiClassroomApp(Context context, String classroomId, Function0<Unit> errorBlock) {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Intrinsics.stringPlus("course://com.fen.afmstu/open?classroomId=", classroomId))));
            objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl == null) {
            return;
        }
        LogUtils.INSTANCE.e(thM1515exceptionOrNullimpl);
        errorBlock.invoke();
    }

    private final void launchQualityAppWithGuide(final Context context, final String qualityId, int qualityType, final long dataTime) {
        TaskRewardAppJumpManager.INSTANCE.get().checkAndLaunchApp(context, "com.xh.basicliteracy", "基础素养", new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("bl://com.xh.basicliteracy/gwt?qualityId=" + qualityId + "&createFrom=2&datetime=" + dataTime));
                intent.setFlags(268435456);
                context.startActivity(intent);
            }
        }, new Function2<String, String, Unit>() {
            {
                super(2);
            }

            @Override
            public Unit invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str, String str2) {
                Object objM1512constructorimpl;
                Intrinsics.checkNotNullParameter(str, "$noName_0");
                Intrinsics.checkNotNullParameter(str2, "msg");
                Context context2 = context;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Dialogs.showLaunchAppErrorDialog(context2, str2);
                    objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) == null) {
                    return;
                }
                ToastExtendKt.toast$default(str2, false, 1, (Object) null);
            }
        });
    }

    private final void repeatCheck(BaseViewModel viewModel, DailyTaskEditRequest taskBean, long startDayTime, final Function0<Unit> successBlock) {
        BaseViewModel baseViewModel = viewModel;
        ViewModelReqsKt.request$default(baseViewModel, QualityModel.INSTANCE.repeatCheck(new RepeatCheckReq(taskBean.getQualityType(), Long.valueOf(startDayTime), null, null, taskBean.getName(), 1, 2, 12, null)), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$repeatCheck$1$1", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00621 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final Function0<Unit> $successBlock;
                int label;

                C00621(Function0<Unit> function0, Continuation<? super C00621> continuation) {
                    super(2, continuation);
                    this.$successBlock = function0;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00621(this.$successBlock, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00621) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$successBlock.invoke();
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00621(successBlock, null));
            }
        }, 2, null);
    }

    private final void showQualityTaskRepeatDialog(Context context, String msg) {
        Dialogs.showTipDialog(context, msg, "我知道了");
    }

    public final List<QualityCatalogBean> catalogWarpToCatalogBean(String bookId, List<CatalogWarp> catalogs) {
        ArrayList arrayList = new ArrayList();
        if (catalogs != null) {
            for (CatalogWarp catalogWarp : catalogs) {
                arrayList.add(new QualityCatalogBean(catalogWarp.getCatalogId(), catalogWarp.getCatalog().getCatalogName(), bookId));
            }
        }
        return arrayList;
    }

    public final void checkAndEditTask(final Context context, FragmentManager fm, final BaseViewModel viewModel, final DailyTaskEditRequest taskBean, boolean isSingleChangeDate, List<Long> oldActualDayList, final Function0<Unit> successBlock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(taskBean, "taskBean");
        Intrinsics.checkNotNullParameter(oldActualDayList, "oldActualDayList");
        Intrinsics.checkNotNullParameter(successBlock, "successBlock");
        long time = LocalDate.now().toDate().getTime();
        ArrayList actualDayList = taskBean.getActualDayList();
        if (actualDayList == null) {
            actualDayList = new ArrayList();
        }
        List<Long> withoutHistoryDate = getWithoutHistoryDate(actualDayList, time);
        if (withoutHistoryDate.size() == 1) {
            long jLongValue = ((Number) CollectionsKt.first((List) withoutHistoryDate)).longValue();
            if (!oldActualDayList.contains(Long.valueOf(jLongValue))) {
                repeatCheck(viewModel, taskBean, jLongValue, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        taskBean.setEditType(ChooseRangeType.Single.name());
                        QualityTaskHelper.INSTANCE.editTask(context, viewModel, taskBean, successBlock);
                    }
                });
                return;
            } else {
                taskBean.setEditType(ChooseRangeType.Single.name());
                editTask(context, viewModel, taskBean, successBlock);
                return;
            }
        }
        if (isSingleChangeDate) {
            taskBean.setEditType(actualDayList.size() <= 1 ? ChooseRangeType.Single.name() : ChooseRangeType.AllInGroup.name());
            editTask(context, viewModel, taskBean, successBlock);
        } else if (DateExtendKt.hasAfterDay(taskBean.getStartDateTime(), taskBean.getActualDayList())) {
            ChooseRangDialog.INSTANCE.newInstance("此任务为周期任务，请选择修改范围", new Function1<ChooseRangeType, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(ChooseRangeType chooseRangeType) {
                    invoke2(chooseRangeType);
                    return Unit.INSTANCE;
                }

                public final void invoke2(ChooseRangeType chooseRangeType) {
                    Intrinsics.checkNotNullParameter(chooseRangeType, "it");
                    taskBean.setEditType(chooseRangeType.name());
                    QualityTaskHelper.INSTANCE.editTask(context, viewModel, taskBean, successBlock);
                }
            }).show(fm);
        } else {
            taskBean.setEditType(actualDayList.size() <= 1 ? ChooseRangeType.Single.name() : ChooseRangeType.AllInGroup.name());
            editTask(context, viewModel, taskBean, successBlock);
        }
    }

    public final void createTask(final Context context, BaseViewModel viewModel, DailyTaskCreateRequest req, final Function0<Unit> successBlock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(successBlock, "successBlock");
        final Long startDateTime = req.getStartDateTime();
        ViewModelReqsKt.request$default(viewModel, QualityModel.INSTANCE.createReward(req), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$createTask$1$1", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00571 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final Long $startDateTime;
                final Function0<Unit> $successBlock;
                int label;

                C00571(Long l, Function0<Unit> function0, Continuation<? super C00571> continuation) {
                    super(2, continuation);
                    this.$startDateTime = l;
                    this.$successBlock = function0;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00571(this.$startDateTime, this.$successBlock, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00571) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ToastExtendKt.toast$default("素养任务布置成功", false, 1, (Object) null);
                    EventBusUtil.send(new RefreshDailyTaskListEvent(this.$startDateTime));
                    this.$successBlock.invoke();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "business", "Lcom/yzy/http/exception/BusinessBean;", "<anonymous parameter 1>", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$createTask$1$2", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function4<FlowCollector<? super String>, BusinessBean, XhNetException, Continuation<? super Unit>, Object> {
                final Context $context;
                Object L$0;
                int label;

                AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
                    super(4, continuation);
                    this.$context = context;
                }

                @Override
                public final Object invoke(FlowCollector<? super String> flowCollector, BusinessBean businessBean, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, continuation);
                    anonymousClass2.L$0 = businessBean;
                    return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BusinessBean businessBean = (BusinessBean) this.L$0;
                    QualityTaskHelper qualityTaskHelper = QualityTaskHelper.INSTANCE;
                    Context context = this.$context;
                    String msg = businessBean.getMsg();
                    if (msg == null) {
                        msg = "";
                    }
                    qualityTaskHelper.showQualityTaskRepeatDialog(context, msg);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00571(startDateTime, successBlock, null));
                viewModelReqBuilder.onBusinessCode(1001L, new AnonymousClass2(context, null));
            }
        }, 2, null);
    }

    public final void deleteTask(Context context, FragmentManager fm, final BaseViewModel baseViewModel, final DailyTaskDto task, final long startDateTime, final Function0<Unit> success) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(baseViewModel, "baseViewModel");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(success, "success");
        if (DateExtendKt.hasAfterDay(Long.valueOf(startDateTime), task.getActualDayList())) {
            ChooseRangDialog.INSTANCE.newInstance("此任务为周期任务，请选择删除范围", new Function1<ChooseRangeType, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(ChooseRangeType chooseRangeType) {
                    invoke2(chooseRangeType);
                    return Unit.INSTANCE;
                }

                public final void invoke2(ChooseRangeType chooseRangeType) {
                    Intrinsics.checkNotNullParameter(chooseRangeType, "it");
                    BaseViewModel baseViewModel2 = baseViewModel;
                    Flow<String> flowOnBatchDeleteTask = QualityModel.INSTANCE.onBatchDeleteTask(startDateTime, task.getId(), chooseRangeType);
                    final Function0<Unit> function0 = success;
                    ViewModelReqsKt.request$default(baseViewModel2, flowOnBatchDeleteTask, null, new Function1<ViewModelReqBuilder<String>, Unit>() {

                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$deleteTask$1$1$1", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        static final class C00591 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                            final Function0<Unit> $success;
                            int label;

                            C00591(Function0<Unit> function0, Continuation<? super C00591> continuation) {
                                super(2, continuation);
                                this.$success = function0;
                            }

                            @Override
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C00591(this.$success, continuation);
                            }

                            @Override
                            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                                return ((C00591) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override
                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                if (this.label != 0) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                this.$success.invoke();
                                return Unit.INSTANCE;
                            }
                        }

                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                            invoke2(viewModelReqBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                            Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                            viewModelReqBuilder.success(new C00591(function0, null));
                        }
                    }, 2, null);
                }
            }).show(fm);
            return;
        }
        String name = task.getName();
        if (name == null) {
            name = "";
        }
        Dialogs.showDeletePrompt(context, name, new Dialogs.DialogCallback() {
            @Override
            public void onConfirm(Object any) {
                BaseViewModel baseViewModel2 = baseViewModel;
                Flow<String> flowOnBatchDeleteTask = QualityModel.INSTANCE.onBatchDeleteTask(startDateTime, task.getId(), ChooseRangeType.Single);
                final Function0<Unit> function0 = success;
                ViewModelReqsKt.request$default(baseViewModel2, flowOnBatchDeleteTask, null, new Function1<ViewModelReqBuilder<String>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper$deleteTask$2$onConfirm$1$1", f = "QualityTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                        final Function0<Unit> $success;
                        int label;

                        AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$success = function0;
                        }

                        @Override
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$success, continuation);
                        }

                        @Override
                        public final Object invoke(String str, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            this.$success.invoke();
                            return Unit.INSTANCE;
                        }
                    }

                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                        invoke2(viewModelReqBuilder);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                        Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                        viewModelReqBuilder.success(new AnonymousClass1(function0, null));
                    }
                }, 2, null);
            }
        });
    }

    public final String genQualityTaskName(QualityTaskTypeEnum taskTypeEnum, int studyTarget, String institutionName) {
        Intrinsics.checkNotNullParameter(taskTypeEnum, "taskTypeEnum");
        String str = taskTypeEnum.getTypeName() + '-' + studyTarget + taskTypeEnum.getUnitEnum().getUnitName();
        String str2 = institutionName;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return str;
        }
        return str + '-' + ((Object) institutionName);
    }

    public final String getLaunchAppUninstalledTipsText(String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        return "咦？还没有『" + appName + "』呢，快让爸爸妈妈装一个吧~";
    }

    public final void launchAiClassroomApp(final Context context, final String classroomId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(classroomId, "classroomId");
        launchAiClassroomApp(context, classroomId, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                Bundle bundle = new Bundle();
                bundle.putString("classroomId", classroomId);
                final Context context2 = context;
                PackageInfoUtil.launchIntentForPackage(context2, "com.fen.afmstu", bundle, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        Dialogs.showLaunchAppErrorDialog(context2, QualityTaskHelper.INSTANCE.getLaunchAppUninstalledTipsText("AI课堂"));
                    }
                });
            }
        });
    }

    public final void launchQualityApp(final Context context, int qualityType, String qualityId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qualityId, "qualityId");
        Bundle bundle = new Bundle();
        bundle.putInt("qualityType", qualityType);
        bundle.putString("qualityId", qualityId);
        PackageInfoUtil.launchIntentForPackage$default(context, "com.xh.basicliteracy", null, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                Dialogs.showLaunchAppErrorDialog(context, QualityTaskHelper.INSTANCE.getLaunchAppUninstalledTipsText("基础素养"));
            }
        }, 4, null);
    }

    public final void openAiClassroom(Context context, String classroomId, OnTaskRewardPlatformListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(classroomId, "classroomId");
        if (listener != null) {
            listener.launchAiClassroomAPP(classroomId);
        } else {
            launchAiClassroomApp(context, classroomId);
        }
    }

    public final void openQualityApp(Context context, QualityTaskTypeEnum typeEnum, DailyTaskDto data, boolean isFromPlatform, OnTaskRewardPlatformListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        Intrinsics.checkNotNullParameter(data, "data");
        String qualityId = data.getQualityId();
        if (qualityId == null) {
            qualityId = "";
        }
        String str = qualityId;
        int value = typeEnum.getValue();
        if (data.isAcademicGuidanceTask()) {
            launchQualityAppWithGuide(context, str, value, data.getStartDateTime());
        } else if (!isFromPlatform || listener == null) {
            launchQualityApp(context, value, str);
        } else {
            listener.launchQualityApp(value, str);
        }
    }

    public final void showTaskAdd(LibBaseViewModel viewModel, final FragmentManager fm, Context context, final LocalDate date) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        checkCanArrangement(viewModel, context, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                QualityTaskAddDialog.INSTANCE.newInstance(date).show(fm);
            }
        });
    }
}
