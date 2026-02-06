package com.xh.module.taskrewardstu.modules.operate;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskEditRequest;
import com.xh.module.taskrewardstu.http.request.RepeatCheckReq;
import com.xh.module.taskrewardstu.modules.models.BatchReqModel;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangeType;
import com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListModel;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryResp;
import com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.yzy.http.exception.BusinessBean;
import com.yzy.http.exception.XhNetException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020+J\u0006\u0010.\u001a\u00020(J2\u0010/\u001a\u00020(2\u0006\u0010\"\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020(022\u0014\u00103\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020(04J \u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\u00106\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\nR$\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/operate/OperateTaskRewardViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "allTaskModel", "Lcom/xh/module/taskrewardstu/modules/usertask/model/UserTaskModel;", "allTasks", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "getAllTasks", "()Landroidx/lifecycle/MutableLiveData;", "batModel", "Lcom/xh/module/taskrewardstu/modules/models/BatchReqModel;", "createState", "", "getCreateState", "edit", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "getEdit", "()Lcom/xh/module/taskrewardstu/http/request/DailyTaskEditRequest;", "editState", "getEditState", "errorState", "getErrorState", "finishState", "getFinishState", "list", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "model", "Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListModel;", "request", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "getRequest", "()Lcom/xh/module/taskrewardstu/http/request/DailyTaskCreateRequest;", "uuid", "createReward", "", "deleteRewardBatch", "deleteType", "Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangeType;", "editRewardBatch", "editType", "getAllTask", "repeatCheck", "Lcom/xh/module/taskrewardstu/http/request/RepeatCheckReq;", "successCallback", "Lkotlin/Function0;", "failCallback", "Lkotlin/Function1;", "transformData", "it", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OperateTaskRewardViewModel extends BaseViewModel {
    private final UserTaskModel allTaskModel;
    private final MutableLiveData<List<UserTaskCategoryBean>> allTasks;
    private final MutableLiveData<String> createState;
    private final DailyTaskEditRequest edit;
    private final MutableLiveData<String> editState;
    private final MutableLiveData<String> errorState;
    private final MutableLiveData<String> finishState;
    private List<UserTaskBean> list;
    private final DailyTaskCreateRequest request;
    private final String uuid;
    private final TaskRewardListModel model = new TaskRewardListModel();
    private final BatchReqModel batModel = new BatchReqModel();

    public OperateTaskRewardViewModel() {
        String strCreateLocalId = UuidUtil.createLocalId();
        this.uuid = strCreateLocalId;
        this.request = new DailyTaskCreateRequest(null, 1800000L, "", 0, strCreateLocalId, null, "", 0, Long.valueOf(TimeUtils.INSTANCE.getStartOfToday()), null, 0L, null, 0, null, 0, 0, 0, null, null, null, null, null, null, null, 0, null, 67104768, null);
        this.edit = new DailyTaskEditRequest(1800000L, this.uuid, "", "", 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, 1048320, null);
        this.createState = new MutableLiveData<>();
        this.editState = new MutableLiveData<>();
        this.finishState = new MutableLiveData<>();
        this.errorState = new MutableLiveData<>();
        this.allTasks = new MutableLiveData<>();
        this.allTaskModel = new UserTaskModel();
    }

    private final List<UserTaskCategoryBean> transformData(List<UserTaskBean> it) {
        String imgUrl;
        List<UserTaskBean> userTasks;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        if (it != null && (it.isEmpty() ^ true)) {
            for (UserTaskBean userTaskBean : it) {
                Integer numValueOf = userTaskBean == null ? null : Integer.valueOf(userTaskBean.getTaskLabelId());
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                if (linkedHashMap2.containsKey(numValueOf)) {
                    UserTaskCategoryBean userTaskCategoryBean = (UserTaskCategoryBean) linkedHashMap2.get(numValueOf);
                    if (userTaskCategoryBean != null && (userTasks = userTaskCategoryBean.getUserTasks()) != null) {
                        userTasks.add(userTaskBean);
                    }
                } else {
                    UserTaskCategoryBean userTaskCategoryBean2 = new UserTaskCategoryBean(userTaskBean == null ? null : userTaskBean.getTaskLabelName(), userTaskBean == null ? 0 : userTaskBean.getTaskLabelId(), new ArrayList(), (userTaskBean == null || (imgUrl = userTaskBean.getImgUrl()) == null) ? "" : imgUrl, null, userTaskBean == null ? 0 : userTaskBean.getSort(), 16, null);
                    List<UserTaskBean> userTasks2 = userTaskCategoryBean2.getUserTasks();
                    if (userTasks2 != null) {
                        userTasks2.add(userTaskBean);
                    }
                    linkedHashMap2.put(Integer.valueOf(numValueOf == null ? 0 : numValueOf.intValue()), userTaskCategoryBean2);
                }
                if (!map.containsKey(userTaskBean != null ? Integer.valueOf(userTaskBean.getPeriodId()) : null) && userTaskBean != null) {
                    Integer numValueOf2 = Integer.valueOf(Integer.valueOf(userTaskBean.getPeriodId()).intValue());
                    String period = userTaskBean.getPeriod();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList.add((UserTaskCategoryBean) ((Map.Entry) it2.next()).getValue());
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() {
                @Override
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((UserTaskCategoryBean) t).getSort()), Integer.valueOf(((UserTaskCategoryBean) t2).getSort()));
                }
            });
        }
        return arrayList;
    }

    public final void createReward() {
        ViewModelReqsKt.request$default(this, this.model.createReward(this.request), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.OperateTaskRewardViewModel$createReward$1$1", f = "OperateTaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00451 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final OperateTaskRewardViewModel this$0;

                C00451(OperateTaskRewardViewModel operateTaskRewardViewModel, Continuation<? super C00451> continuation) {
                    super(2, continuation);
                    this.this$0 = operateTaskRewardViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00451 c00451 = new C00451(this.this$0, continuation);
                    c00451.L$0 = obj;
                    return c00451;
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00451) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getCreateState().setValue((String) this.L$0);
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
                viewModelReqBuilder.success(new C00451(OperateTaskRewardViewModel.this, null));
                final OperateTaskRewardViewModel operateTaskRewardViewModel = OperateTaskRewardViewModel.this;
                viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        Intrinsics.checkNotNullParameter(th, "it");
                        operateTaskRewardViewModel.getErrorState().setValue(th.getMessage());
                    }
                });
            }
        }, 2, null);
    }

    public final void deleteRewardBatch(ChooseRangeType deleteType) {
        Long startDateTime;
        Intrinsics.checkNotNullParameter(deleteType, "deleteType");
        if (this.edit.getStudentTaskId() == null || (startDateTime = this.edit.getStartDateTime()) == null) {
            return;
        }
        startDateTime.longValue();
        BatchReqModel batchReqModel = this.batModel;
        String studentTaskId = this.edit.getStudentTaskId();
        Intrinsics.checkNotNull(studentTaskId);
        Long startDateTime2 = this.edit.getStartDateTime();
        Intrinsics.checkNotNull(startDateTime2);
        ViewModelReqsKt.request$default(this, batchReqModel.deleteTask(studentTaskId, startDateTime2.longValue(), deleteType.name()), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.OperateTaskRewardViewModel$deleteRewardBatch$1$1", f = "OperateTaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00461 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                int label;
                final OperateTaskRewardViewModel this$0;

                C00461(OperateTaskRewardViewModel operateTaskRewardViewModel, Continuation<? super C00461> continuation) {
                    super(2, continuation);
                    this.this$0 = operateTaskRewardViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00461(this.this$0, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00461) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getFinishState().setValue("删除每日任务成功");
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
                viewModelReqBuilder.success(new C00461(OperateTaskRewardViewModel.this, null));
                final OperateTaskRewardViewModel operateTaskRewardViewModel = OperateTaskRewardViewModel.this;
                viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        Intrinsics.checkNotNullParameter(th, "it");
                        operateTaskRewardViewModel.getErrorState().setValue(th.getMessage());
                    }
                });
            }
        }, 2, null);
    }

    public final void editRewardBatch(ChooseRangeType editType) {
        Intrinsics.checkNotNullParameter(editType, "editType");
        this.edit.setEditType(editType.name());
        ViewModelReqsKt.request$default(this, this.batModel.editTask(this.edit), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.OperateTaskRewardViewModel$editRewardBatch$1$1", f = "OperateTaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00471 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                int label;
                final OperateTaskRewardViewModel this$0;

                C00471(OperateTaskRewardViewModel operateTaskRewardViewModel, Continuation<? super C00471> continuation) {
                    super(2, continuation);
                    this.this$0 = operateTaskRewardViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00471(this.this$0, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00471) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getFinishState().setValue("编辑每日任务成功");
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
                viewModelReqBuilder.success(new C00471(OperateTaskRewardViewModel.this, null));
                final OperateTaskRewardViewModel operateTaskRewardViewModel = OperateTaskRewardViewModel.this;
                viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        Intrinsics.checkNotNullParameter(th, "it");
                        operateTaskRewardViewModel.getErrorState().setValue(th.getMessage());
                    }
                });
            }
        }, 2, null);
    }

    public final void getAllTask() {
        ViewModelReqsKt.request$default(this, this.allTaskModel.getUserAllTask(), null, new Function1<ViewModelReqBuilder<UserTaskCategoryResp>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.OperateTaskRewardViewModel$getAllTask$1$1", f = "OperateTaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00481 extends SuspendLambda implements Function2<UserTaskCategoryResp, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final OperateTaskRewardViewModel this$0;

                C00481(OperateTaskRewardViewModel operateTaskRewardViewModel, Continuation<? super C00481> continuation) {
                    super(2, continuation);
                    this.this$0 = operateTaskRewardViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00481 c00481 = new C00481(this.this$0, continuation);
                    c00481.L$0 = obj;
                    return c00481;
                }

                @Override
                public final Object invoke(UserTaskCategoryResp userTaskCategoryResp, Continuation<? super Unit> continuation) {
                    return ((C00481) create(userTaskCategoryResp, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getAllTasks().setValue(this.this$0.transformData(((UserTaskCategoryResp) this.L$0).getUserTaskList()));
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<UserTaskCategoryResp> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<UserTaskCategoryResp> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00481(OperateTaskRewardViewModel.this, null));
            }
        }, 2, null);
    }

    public final MutableLiveData<List<UserTaskCategoryBean>> getAllTasks() {
        return this.allTasks;
    }

    public final MutableLiveData<String> getCreateState() {
        return this.createState;
    }

    public final DailyTaskEditRequest getEdit() {
        return this.edit;
    }

    public final MutableLiveData<String> getEditState() {
        return this.editState;
    }

    public final MutableLiveData<String> getErrorState() {
        return this.errorState;
    }

    public final MutableLiveData<String> getFinishState() {
        return this.finishState;
    }

    public final List<UserTaskBean> getList() {
        return this.list;
    }

    public final DailyTaskCreateRequest getRequest() {
        return this.request;
    }

    public final void repeatCheck(RepeatCheckReq request, final Function0<Unit> successCallback, final Function1<? super String, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        ViewModelReqsKt.request$default(this, this.batModel.repeatCheck(request), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.OperateTaskRewardViewModel$repeatCheck$1$1", f = "OperateTaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00491 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final Function0<Unit> $successCallback;
                int label;

                C00491(Function0<Unit> function0, Continuation<? super C00491> continuation) {
                    super(2, continuation);
                    this.$successCallback = function0;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00491(this.$successCallback, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00491) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$successCallback.invoke();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "business", "Lcom/yzy/http/exception/BusinessBean;", "cause", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.operate.OperateTaskRewardViewModel$repeatCheck$1$2", f = "OperateTaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function4<FlowCollector<? super String>, BusinessBean, XhNetException, Continuation<? super Unit>, Object> {
                final Function1<String, Unit> $failCallback;
                Object L$0;
                int label;

                AnonymousClass2(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
                    super(4, continuation);
                    this.$failCallback = function1;
                }

                @Override
                public final Object invoke(FlowCollector<? super String> flowCollector, BusinessBean businessBean, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$failCallback, continuation);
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
                    this.$failCallback.invoke(((BusinessBean) this.L$0).getMsg());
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
                viewModelReqBuilder.success(new C00491(successCallback, null));
                viewModelReqBuilder.onBusinessCode(10101020304L, new AnonymousClass2(failCallback, null));
                final OperateTaskRewardViewModel operateTaskRewardViewModel = this;
                viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        Intrinsics.checkNotNullParameter(th, "it");
                        operateTaskRewardViewModel.getErrorState().setValue(th.getMessage());
                    }
                });
            }
        }, 2, null);
    }

    public final void setList(List<UserTaskBean> list) {
        this.list = list;
    }
}
