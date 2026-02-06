package com.xh.module.taskrewardstu.modules.usertask.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.usertask.bean.CreateMyTaskReqBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.GradeBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.TaskLabelInfo;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryBean;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskCategoryResp;
import com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010,\u001a\u00020-2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u0015J\u0018\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u00122\b\u00102\u001a\u0004\u0018\u00010/J\u000e\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020/J\u0010\u00105\u001a\u00020-2\b\u00106\u001a\u0004\u0018\u00010\u0004J\b\u00107\u001a\u00020-H\u0002J\u0006\u00108\u001a\u00020-J\u0006\u00109\u001a\u00020-J \u0010:\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00152\u0010\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u00010\u0015H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00150\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010&R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010&¨\u0006<"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/viewmodel/UserTaskViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "checkGrade", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "getCheckGrade", "()Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;", "setCheckGrade", "(Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;)V", "createState", "Landroidx/lifecycle/MutableLiveData;", "", "getCreateState", "()Landroidx/lifecycle/MutableLiveData;", "defaultGrade", "getDefaultGrade", "setDefaultGrade", "deleteState", "", "getDeleteState", "gradeList", "", "getGradeList", "()Ljava/util/List;", "isRefresh", "", "listData", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryBean;", "getListData", "model", "Lcom/xh/module/taskrewardstu/modules/usertask/model/UserTaskModel;", "standardOriginal", "getStandardOriginal", "setStandardOriginal", "(Landroidx/lifecycle/MutableLiveData;)V", "standardOriginalList", "getStandardOriginalList", "setStandardOriginalList", "(Ljava/util/List;)V", "taskLabelInfoList", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "getTaskLabelInfoList", "setTaskLabelInfoList", "createMyTask", "", "checkTaskBeans", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "deleteTask", "categoryPosition", "taskBean", "editUserTask", "editTaskBean", "filterTaskByGrade", "gradeBean", "getStandardTasks", "getUserGrade", "getUserTasks", "transformData", "it", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserTaskViewModel extends BaseViewModel {
    private GradeBean checkGrade;
    private GradeBean defaultGrade;
    private List<TaskLabelInfo> taskLabelInfoList;
    private final MutableLiveData<List<UserTaskCategoryBean>> listData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isRefresh = new MutableLiveData<>();
    private final MutableLiveData<String> createState = new MutableLiveData<>();
    private final List<GradeBean> gradeList = new ArrayList();
    private List<UserTaskCategoryBean> standardOriginalList = new ArrayList();
    private MutableLiveData<List<UserTaskCategoryBean>> standardOriginal = new MutableLiveData<>();
    private final UserTaskModel model = new UserTaskModel();
    private final MutableLiveData<Integer> deleteState = new MutableLiveData<>();

    private final void getStandardTasks() {
        this.isRefresh.setValue(true);
        ViewModelReqsKt.requestNoLoading(this, this.model.getStandardTasks(), new Function1<ViewModelReqBuilder<UserTaskCategoryResp>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel$getStandardTasks$1$1", f = "UserTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00951 extends SuspendLambda implements Function2<UserTaskCategoryResp, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final UserTaskViewModel this$0;

                C00951(UserTaskViewModel userTaskViewModel, Continuation<? super C00951> continuation) {
                    super(2, continuation);
                    this.this$0 = userTaskViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00951 c00951 = new C00951(this.this$0, continuation);
                    c00951.L$0 = obj;
                    return c00951;
                }

                @Override
                public final Object invoke(UserTaskCategoryResp userTaskCategoryResp, Continuation<? super Unit> continuation) {
                    return ((C00951) create(userTaskCategoryResp, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    GradeBean gradeBean;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    UserTaskCategoryResp userTaskCategoryResp = (UserTaskCategoryResp) this.L$0;
                    this.this$0.setTaskLabelInfoList(userTaskCategoryResp.getTaskLabelInfoList());
                    UserTaskViewModel userTaskViewModel = this.this$0;
                    userTaskViewModel.setStandardOriginalList(userTaskViewModel.transformData(userTaskCategoryResp.getUserTaskList()));
                    if (this.this$0.getCheckGrade() == null) {
                        UserTaskViewModel userTaskViewModel2 = this.this$0;
                        if (userTaskViewModel2.getDefaultGrade() != null) {
                            List<GradeBean> gradeList = this.this$0.getGradeList();
                            UserTaskViewModel userTaskViewModel3 = this.this$0;
                            for (GradeBean gradeBean2 : gradeList) {
                                Integer gradeId = gradeBean2.getGradeId();
                                GradeBean defaultGrade = userTaskViewModel3.getDefaultGrade();
                                if (Intrinsics.areEqual(gradeId, defaultGrade == null ? null : defaultGrade.getGradeId())) {
                                    gradeBean = gradeBean2;
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        gradeBean = (GradeBean) CollectionsKt.first((List) this.this$0.getGradeList());
                        userTaskViewModel2.setCheckGrade(gradeBean);
                    }
                    UserTaskViewModel userTaskViewModel4 = this.this$0;
                    userTaskViewModel4.filterTaskByGrade(userTaskViewModel4.getCheckGrade());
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
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00951(UserTaskViewModel.this, null));
                final UserTaskViewModel userTaskViewModel = UserTaskViewModel.this;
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
                        userTaskViewModel.getListData().setValue(null);
                    }
                });
                final UserTaskViewModel userTaskViewModel2 = UserTaskViewModel.this;
                viewModelReqBuilder.completion(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        userTaskViewModel2.isRefresh().setValue(false);
                    }
                });
            }
        });
    }

    private final List<UserTaskCategoryBean> transformData(List<UserTaskBean> it) {
        String imgUrl;
        List<UserTaskBean> userTasks;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        this.gradeList.clear();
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
                if (!map.containsKey(userTaskBean == null ? null : Integer.valueOf(userTaskBean.getPeriodId()))) {
                    if (userTaskBean != null) {
                        Integer numValueOf2 = Integer.valueOf(Integer.valueOf(userTaskBean.getPeriodId()).intValue());
                        String period = userTaskBean.getPeriod();
                    }
                    getGradeList().add(new GradeBean(userTaskBean == null ? null : userTaskBean.getPeriod(), userTaskBean != null ? Integer.valueOf(userTaskBean.getPeriodId()) : null, null, null, null, 28, null));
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

    public final void createMyTask(List<UserTaskBean> checkTaskBeans) {
        Intrinsics.checkNotNullParameter(checkTaskBeans, "checkTaskBeans");
        for (UserTaskBean userTaskBean : checkTaskBeans) {
            if (userTaskBean != null) {
                userTaskBean.setLocalId(UuidUtil.createLocalId());
            }
        }
        ViewModelReqsKt.request$default(this, this.model.createMyTask(new CreateMyTaskReqBean(checkTaskBeans)), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel$createMyTask$2$1", f = "UserTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final UserTaskViewModel this$0;

                AnonymousClass1(UserTaskViewModel userTaskViewModel, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = userTaskViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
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
                viewModelReqBuilder.success(new AnonymousClass1(UserTaskViewModel.this, null));
            }
        }, 2, null);
    }

    public final void deleteTask(final int categoryPosition, final UserTaskBean taskBean) {
        ViewModelReqsKt.request$default(this, this.model.deleteTask(taskBean), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel$deleteTask$1$1", f = "UserTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00931 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final int $categoryPosition;
                final UserTaskBean $taskBean;
                int label;
                final UserTaskViewModel this$0;

                C00931(UserTaskViewModel userTaskViewModel, int i, UserTaskBean userTaskBean, Continuation<? super C00931> continuation) {
                    super(2, continuation);
                    this.this$0 = userTaskViewModel;
                    this.$categoryPosition = i;
                    this.$taskBean = userTaskBean;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00931(this.this$0, this.$categoryPosition, this.$taskBean, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00931) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    List<UserTaskBean> userTasks;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    List<UserTaskCategoryBean> value = this.this$0.getListData().getValue();
                    UserTaskCategoryBean userTaskCategoryBean = value == null ? null : value.get(this.$categoryPosition);
                    if (userTaskCategoryBean != null && (userTasks = userTaskCategoryBean.getUserTasks()) != null) {
                        Boxing.boxBoolean(userTasks.remove(this.$taskBean));
                    }
                    this.this$0.getDeleteState().setValue(Boxing.boxInt(this.$categoryPosition));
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
                viewModelReqBuilder.success(new C00931(UserTaskViewModel.this, categoryPosition, taskBean, null));
            }
        }, 2, null);
    }

    public final void editUserTask(UserTaskBean editTaskBean) {
        Intrinsics.checkNotNullParameter(editTaskBean, "editTaskBean");
        ViewModelReqsKt.request$default(this, this.model.editUserTask(editTaskBean), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel$editUserTask$1$1", f = "UserTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00941 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final UserTaskViewModel this$0;

                C00941(UserTaskViewModel userTaskViewModel, Continuation<? super C00941> continuation) {
                    super(2, continuation);
                    this.this$0 = userTaskViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00941 c00941 = new C00941(this.this$0, continuation);
                    c00941.L$0 = obj;
                    return c00941;
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00941) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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
                viewModelReqBuilder.success(new C00941(UserTaskViewModel.this, null));
            }
        }, 2, null);
    }

    public final void filterTaskByGrade(GradeBean gradeBean) {
        List<UserTaskBean> filterTasks;
        this.checkGrade = gradeBean;
        for (UserTaskCategoryBean userTaskCategoryBean : this.standardOriginalList) {
            List<UserTaskBean> filterTasks2 = userTaskCategoryBean.getFilterTasks();
            if (filterTasks2 != null) {
                filterTasks2.clear();
            }
            List<UserTaskBean> userTasks = userTaskCategoryBean.getUserTasks();
            if (userTasks != null) {
                for (UserTaskBean userTaskBean : userTasks) {
                    GradeBean checkGrade = getCheckGrade();
                    if (Intrinsics.areEqual(checkGrade == null ? null : checkGrade.getGradeId(), userTaskBean != null ? Integer.valueOf(userTaskBean.getPeriodId()) : null) && (filterTasks = userTaskCategoryBean.getFilterTasks()) != null) {
                        filterTasks.add(userTaskBean);
                    }
                }
            }
        }
        this.standardOriginal.setValue(this.standardOriginalList);
    }

    public final GradeBean getCheckGrade() {
        return this.checkGrade;
    }

    public final MutableLiveData<String> getCreateState() {
        return this.createState;
    }

    public final GradeBean getDefaultGrade() {
        return this.defaultGrade;
    }

    public final MutableLiveData<Integer> getDeleteState() {
        return this.deleteState;
    }

    public final List<GradeBean> getGradeList() {
        return this.gradeList;
    }

    public final MutableLiveData<List<UserTaskCategoryBean>> getListData() {
        return this.listData;
    }

    public final MutableLiveData<List<UserTaskCategoryBean>> getStandardOriginal() {
        return this.standardOriginal;
    }

    public final List<UserTaskCategoryBean> getStandardOriginalList() {
        return this.standardOriginalList;
    }

    public final List<TaskLabelInfo> getTaskLabelInfoList() {
        return this.taskLabelInfoList;
    }

    public final void getUserGrade() {
        if (this.defaultGrade != null) {
            getStandardTasks();
        } else {
            ViewModelReqsKt.requestNoLoading(this, this.model.getUserGrade(), new Function1<ViewModelReqBuilder<GradeBean>, Unit>() {

                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/GradeBean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel$getUserGrade$1$1", f = "UserTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C00961 extends SuspendLambda implements Function2<GradeBean, Continuation<? super Unit>, Object> {
                    Object L$0;
                    int label;
                    final UserTaskViewModel this$0;

                    C00961(UserTaskViewModel userTaskViewModel, Continuation<? super C00961> continuation) {
                        super(2, continuation);
                        this.this$0 = userTaskViewModel;
                    }

                    @Override
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00961 c00961 = new C00961(this.this$0, continuation);
                        c00961.L$0 = obj;
                        return c00961;
                    }

                    @Override
                    public final Object invoke(GradeBean gradeBean, Continuation<? super Unit> continuation) {
                        return ((C00961) create(gradeBean, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.setDefaultGrade((GradeBean) this.L$0);
                        return Unit.INSTANCE;
                    }
                }

                {
                    super(1);
                }

                @Override
                public Unit invoke(ViewModelReqBuilder<GradeBean> viewModelReqBuilder) {
                    invoke2(viewModelReqBuilder);
                    return Unit.INSTANCE;
                }

                public final void invoke2(ViewModelReqBuilder<GradeBean> viewModelReqBuilder) {
                    Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                    viewModelReqBuilder.success(new C00961(UserTaskViewModel.this, null));
                    final UserTaskViewModel userTaskViewModel = UserTaskViewModel.this;
                    viewModelReqBuilder.completion(new Function1<Throwable, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(Throwable th) {
                            userTaskViewModel.getStandardTasks();
                        }
                    });
                }
            });
        }
    }

    public final void getUserTasks() {
        ViewModelReqsKt.requestNoLoading(this, this.model.getUserAllTask(), new Function1<ViewModelReqBuilder<UserTaskCategoryResp>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskCategoryResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.viewmodel.UserTaskViewModel$getUserTasks$1$1", f = "UserTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00971 extends SuspendLambda implements Function2<UserTaskCategoryResp, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final UserTaskViewModel this$0;

                C00971(UserTaskViewModel userTaskViewModel, Continuation<? super C00971> continuation) {
                    super(2, continuation);
                    this.this$0 = userTaskViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00971 c00971 = new C00971(this.this$0, continuation);
                    c00971.L$0 = obj;
                    return c00971;
                }

                @Override
                public final Object invoke(UserTaskCategoryResp userTaskCategoryResp, Continuation<? super Unit> continuation) {
                    return ((C00971) create(userTaskCategoryResp, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    UserTaskCategoryResp userTaskCategoryResp = (UserTaskCategoryResp) this.L$0;
                    List<UserTaskCategoryBean> value = this.this$0.getListData().getValue();
                    if (value != null) {
                        value.clear();
                    }
                    this.this$0.getListData().setValue(this.this$0.transformData(userTaskCategoryResp.getUserTaskList()));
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
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00971(UserTaskViewModel.this, null));
                final UserTaskViewModel userTaskViewModel = UserTaskViewModel.this;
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
                        userTaskViewModel.getListData().setValue(null);
                    }
                });
                final UserTaskViewModel userTaskViewModel2 = UserTaskViewModel.this;
                viewModelReqBuilder.completion(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        userTaskViewModel2.isRefresh().setValue(false);
                    }
                });
            }
        });
    }

    public final MutableLiveData<Boolean> isRefresh() {
        return this.isRefresh;
    }

    public final void setCheckGrade(GradeBean gradeBean) {
        this.checkGrade = gradeBean;
    }

    public final void setDefaultGrade(GradeBean gradeBean) {
        this.defaultGrade = gradeBean;
    }

    public final void setStandardOriginal(MutableLiveData<List<UserTaskCategoryBean>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.standardOriginal = mutableLiveData;
    }

    public final void setStandardOriginalList(List<UserTaskCategoryBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.standardOriginalList = list;
    }

    public final void setTaskLabelInfoList(List<TaskLabelInfo> list) {
        this.taskLabelInfoList = list;
    }
}
