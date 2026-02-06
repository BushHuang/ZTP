package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.ClassModeConfigResponse;
import com.xuehai.launcher.common.data.entity.ControlPolicy;
import com.xuehai.launcher.common.data.entity.ControlSwitchResponse;
import com.xuehai.launcher.common.data.entity.HolidaySwitchState;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.data.entity.PeriodConfig;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.ControlSwitchRequest;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010)\u001a\u00020'J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020+J%\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u00103J\u001d\u00104\u001a\u00020+2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u00105\u001a\u000201¢\u0006\u0002\u00106J\u0016\u00107\u001a\u00020+2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\rJ\u000e\u0010:\u001a\u00020+2\u0006\u0010;\u001a\u00020'J\u000e\u0010<\u001a\u00020+2\u0006\u0010;\u001a\u00020'J\u0014\u0010=\u001a\u00020+2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?J%\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020'2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u00105\u001a\u00020C¢\u0006\u0002\u0010DJ\u0012\u0010E\u001a\u00020+2\b\u0010F\u001a\u0004\u0018\u00010\u0014H\u0002R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00190\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\tR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\t¨\u0006G"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/PackageListViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "changeCurfewStateResponse", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/common/data/entity/ControlSwitchResponse;", "getChangeCurfewStateResponse", "()Landroidx/lifecycle/MutableLiveData;", "changeStateResponse", "getChangeStateResponse", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "classModeConfigResponse", "Lcom/xuehai/launcher/common/data/entity/ClassModeConfigResponse;", "getClassModeConfigResponse", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "curfewTimePair", "Lkotlin/Pair;", "getCurfewTimePair", "curfewTimeRange", "Lcom/xuehai/launcher/common/data/entity/ControlPolicy$CurfewTimeRange;", "getCurfewTimeRange", "setCurfewTimeRange", "(Landroidx/lifecycle/MutableLiveData;)V", "holidaySwitchState", "Lcom/xuehai/launcher/common/data/entity/HolidaySwitchState;", "getHolidaySwitchState", "pageInfo", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity;", "getPageInfo", "refreshFlag", "", "getRefreshFlag", "hasSchoolControlSwitchPermission", "loadPackageInfo", "", "reqControlPolicy", "requestChangeControlSwitchState", "packageName", "", "status", "", "disableUntil", "(Ljava/lang/String;ILjava/lang/Long;)V", "requestChangeCurfewsState", "state", "(Ljava/lang/Long;I)V", "requestChangeCurfewsTime", "beginTime", "endTime", "requestPkgChangeHolidayState", "autoCancel", "requestSchoolControlHolidayState", "requestSchoolControlPeriods", "periods", "", "Lcom/xuehai/launcher/common/data/entity/PeriodConfig;", "requestSchoolControlState", "isLocked", "Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "(ZLjava/lang/Long;Lcom/xuehai/launcher/control/v2/data/ControlStatus;)V", "updateClassModeConfigResponse", "response", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PackageListViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<ControlSwitchResponse> changeCurfewStateResponse;
    private final MutableLiveData<ControlSwitchResponse> changeStateResponse;
    private Long classId;
    private final MutableLiveData<ClassModeConfigResponse> classModeConfigResponse;
    private final ControlRepository controlRepository;
    private final MutableLiveData<Pair<Long, Long>> curfewTimePair;
    private MutableLiveData<ControlPolicy.CurfewTimeRange> curfewTimeRange;
    private final MutableLiveData<HolidaySwitchState> holidaySwitchState;
    private final MutableLiveData<PackageListInfoEntity> pageInfo;
    private final MutableLiveData<Boolean> refreshFlag;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.v2.viewmodel.PackageListViewModel$requestSchoolControlHolidayState$1", f = "PackageListViewModel.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final boolean $autoCancel;
        int label;

        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$autoCancel = z;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageListViewModel.this.new AnonymousClass1(this.$autoCancel, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            ClassModeConfigResponse classModeConfigResponse;
            ClassModeConfigResponse classModeConfigResponse2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Long[] lArr = new Long[1];
                PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(PackageListViewModel.this.getPageInfo());
                lArr[0] = (packageListInfoEntity == null || (classModeConfigResponse = packageListInfoEntity.getClassModeConfigResponse()) == null) ? null : classModeConfigResponse.getClassId();
                this.label = 1;
                obj = PackageListViewModel.this.controlRepository.requestSchoolControlHolidayState(lArr, this.$autoCancel, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ClassModeConfigResponse classModeConfigResponse3 = (ClassModeConfigResponse) obj;
            if (classModeConfigResponse3 != null) {
                PackageListViewModel packageListViewModel = PackageListViewModel.this;
                PackageListInfoEntity packageListInfoEntity2 = (PackageListInfoEntity) LiveDataExtKt.get(packageListViewModel.getPageInfo());
                if (packageListInfoEntity2 != null && (classModeConfigResponse2 = packageListInfoEntity2.getClassModeConfigResponse()) != null && classModeConfigResponse2.update(classModeConfigResponse3) != null) {
                    LiveDataExtKt.set(packageListViewModel.getClassModeConfigResponse(), classModeConfigResponse3);
                }
            }
            AbsViewModel.hideProgress$default(PackageListViewModel.this, 0L, 1, null);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.v2.viewmodel.PackageListViewModel$requestSchoolControlPeriods$1", f = "PackageListViewModel.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final List<PeriodConfig> $periods;
        Object L$0;
        int label;

        AnonymousClass1(List<PeriodConfig> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$periods = list;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageListViewModel.this.new AnonymousClass1(this.$periods, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            PackageListViewModel packageListViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (PackageListViewModel.this.getClassModeConfigResponse().getValue() != null) {
                    PackageListViewModel packageListViewModel2 = PackageListViewModel.this;
                    List<PeriodConfig> list = this.$periods;
                    ControlRepository controlRepository = packageListViewModel2.controlRepository;
                    Long[] lArr = {packageListViewModel2.getClassId()};
                    this.L$0 = packageListViewModel2;
                    this.label = 1;
                    Object objRequestSchoolControlState = controlRepository.requestSchoolControlState(null, lArr, null, list, this);
                    if (objRequestSchoolControlState == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    packageListViewModel = packageListViewModel2;
                    obj = objRequestSchoolControlState;
                }
                AbsViewModel.hideProgress$default(PackageListViewModel.this, 0L, 1, null);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            packageListViewModel = (PackageListViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            packageListViewModel.updateClassModeConfigResponse((ClassModeConfigResponse) obj);
            AbsViewModel.hideProgress$default(PackageListViewModel.this, 0L, 1, null);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.v2.viewmodel.PackageListViewModel$requestSchoolControlState$1", f = "PackageListViewModel.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Long $disableUntil;
        final boolean $isLocked;
        final ControlStatus $state;
        Object L$0;
        int label;
        final PackageListViewModel this$0;

        AnonymousClass1(Long l, PackageListViewModel packageListViewModel, ControlStatus controlStatus, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$disableUntil = l;
            this.this$0 = packageListViewModel;
            this.$state = controlStatus;
            this.$isLocked = z;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$disableUntil, this.this$0, this.$state, this.$isLocked, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object objRequestSchoolControlState$default;
            PackageListViewModel packageListViewModel;
            ClassModeConfigResponse classModeConfigResponse;
            Long unlockUntil;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Long l = this.$disableUntil;
                objectRef.element = l != null ? Boxing.boxLong(TimeUnit.MINUTES.toSeconds(l.longValue())) : 0;
                PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(this.this$0.getPageInfo());
                if (packageListInfoEntity != null && (classModeConfigResponse = packageListInfoEntity.getClassModeConfigResponse()) != null && (unlockUntil = classModeConfigResponse.getUnlockUntil()) != null) {
                    boolean z = this.$isLocked;
                    unlockUntil.longValue();
                    if (z) {
                        objectRef.element = Boxing.boxLong(0L);
                    }
                }
                boolean z2 = this.$state == ControlStatus.PAUSE_CONTROL ? 1 : this.$isLocked;
                Long[] lArr = {this.this$0.getClassId()};
                PackageListViewModel packageListViewModel2 = this.this$0;
                this.L$0 = packageListViewModel2;
                this.label = 1;
                objRequestSchoolControlState$default = ControlRepository.requestSchoolControlState$default(packageListViewModel2.controlRepository, Boxing.boxInt(!z2), lArr, (Long) objectRef.element, null, this, 8, null);
                if (objRequestSchoolControlState$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                packageListViewModel = packageListViewModel2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                packageListViewModel = (PackageListViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                objRequestSchoolControlState$default = obj;
            }
            packageListViewModel.updateClassModeConfigResponse((ClassModeConfigResponse) objRequestSchoolControlState$default);
            AbsViewModel.hideProgress$default(this.this$0, 0L, 1, null);
            return Unit.INSTANCE;
        }
    }

    public PackageListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.pageInfo = new MutableLiveData<>();
        this.refreshFlag = new MutableLiveData<>();
        this.changeStateResponse = new MutableLiveData<>();
        this.changeCurfewStateResponse = new MutableLiveData<>();
        this.curfewTimePair = new MutableLiveData<>();
        this.holidaySwitchState = new MutableLiveData<>();
        this.curfewTimeRange = new MutableLiveData<>();
        this.classModeConfigResponse = new MutableLiveData<>();
    }

    private static final void m867loadPackageInfo$lambda0(PackageListViewModel packageListViewModel) {
        Intrinsics.checkNotNullParameter(packageListViewModel, "this$0");
        LiveDataExtKt.set(packageListViewModel.refreshFlag, false);
    }

    private static final void m868requestChangeControlSwitchState$lambda2(PackageListViewModel packageListViewModel) {
        Intrinsics.checkNotNullParameter(packageListViewModel, "this$0");
        AbsViewModel.hideProgress$default(packageListViewModel, 0L, 1, null);
    }

    private static final void m869requestChangeCurfewsState$lambda4(PackageListViewModel packageListViewModel) {
        Intrinsics.checkNotNullParameter(packageListViewModel, "this$0");
        AbsViewModel.hideProgress$default(packageListViewModel, 0L, 1, null);
    }

    private static final void m870requestChangeCurfewsTime$lambda3(PackageListViewModel packageListViewModel) {
        Intrinsics.checkNotNullParameter(packageListViewModel, "this$0");
        AbsViewModel.hideProgress$default(packageListViewModel, 0L, 1, null);
    }

    private static final void m871requestPkgChangeHolidayState$lambda5(PackageListViewModel packageListViewModel) {
        Intrinsics.checkNotNullParameter(packageListViewModel, "this$0");
        AbsViewModel.hideProgress$default(packageListViewModel, 0L, 1, null);
    }

    private final void updateClassModeConfigResponse(ClassModeConfigResponse response) {
        PackageListInfoEntity packageListInfoEntity;
        ClassModeConfigResponse classModeConfigResponse;
        if (response == null || (packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(this.pageInfo)) == null || (classModeConfigResponse = packageListInfoEntity.getClassModeConfigResponse()) == null || classModeConfigResponse.update(response) == null) {
            return;
        }
        LiveDataExtKt.set(this.classModeConfigResponse, response);
    }

    public final MutableLiveData<ControlSwitchResponse> getChangeCurfewStateResponse() {
        return this.changeCurfewStateResponse;
    }

    public final MutableLiveData<ControlSwitchResponse> getChangeStateResponse() {
        return this.changeStateResponse;
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final MutableLiveData<ClassModeConfigResponse> getClassModeConfigResponse() {
        return this.classModeConfigResponse;
    }

    public final MutableLiveData<Pair<Long, Long>> getCurfewTimePair() {
        return this.curfewTimePair;
    }

    public final MutableLiveData<ControlPolicy.CurfewTimeRange> getCurfewTimeRange() {
        return this.curfewTimeRange;
    }

    public final MutableLiveData<HolidaySwitchState> getHolidaySwitchState() {
        return this.holidaySwitchState;
    }

    public final MutableLiveData<PackageListInfoEntity> getPageInfo() {
        return this.pageInfo;
    }

    public final MutableLiveData<Boolean> getRefreshFlag() {
        return this.refreshFlag;
    }

    public final boolean hasSchoolControlSwitchPermission() {
        PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(this.pageInfo);
        if (packageListInfoEntity == null) {
            return false;
        }
        PackageListInfoEntity.TeacherAuthResponse teacherAuthResponse = packageListInfoEntity.getTeacherAuthResponse();
        if (teacherAuthResponse != null ? Intrinsics.areEqual((Object) teacherAuthResponse.getSchoolModeSwitchEnabled(), (Object) true) : false) {
            return true;
        }
        CustomToast.showToast("暂无权限");
        return false;
    }

    public final void loadPackageInfo() {
        this.controlRepository.getAppListControlInfo(this.classId).doFinally(new Action() {
            @Override
            public final void run() {
                PackageListViewModel.m867loadPackageInfo$lambda0(this.f$0);
            }
        }).subscribe(new MyObserver<PackageListInfoEntity>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(PackageListViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(PackageListInfoEntity result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(PackageListViewModel.this.getPageInfo(), result);
                LiveDataExtKt.set(PackageListViewModel.this.getClassModeConfigResponse(), result.getClassModeConfigResponse());
            }
        });
    }

    public final void reqControlPolicy() {
        this.controlRepository.reqControlPolicy().subscribe(new MyObserver<ControlPolicy>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                MutableLiveData<ControlPolicy.CurfewTimeRange> curfewTimeRange = PackageListViewModel.this.getCurfewTimeRange();
                ControlPolicy.CurfewTimeRange curfewTimeRangeObtainDefault = (ControlPolicy.CurfewTimeRange) LiveDataExtKt.get(PackageListViewModel.this.getCurfewTimeRange());
                if (curfewTimeRangeObtainDefault == null) {
                    curfewTimeRangeObtainDefault = ControlPolicy.CurfewTimeRange.obtainDefault();
                }
                LiveDataExtKt.set(curfewTimeRange, curfewTimeRangeObtainDefault);
            }

            @Override
            public void onNext(ControlPolicy result) {
                Unit unit;
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                ControlPolicy.CurfewTimeRange curfew = result.getCurfew();
                if (curfew != null) {
                    LiveDataExtKt.set(PackageListViewModel.this.getCurfewTimeRange(), curfew);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    MutableLiveData<ControlPolicy.CurfewTimeRange> curfewTimeRange = PackageListViewModel.this.getCurfewTimeRange();
                    ControlPolicy.CurfewTimeRange curfewTimeRangeObtainDefault = (ControlPolicy.CurfewTimeRange) LiveDataExtKt.get(PackageListViewModel.this.getCurfewTimeRange());
                    if (curfewTimeRangeObtainDefault == null) {
                        curfewTimeRangeObtainDefault = ControlPolicy.CurfewTimeRange.obtainDefault();
                    }
                    LiveDataExtKt.set(curfewTimeRange, curfewTimeRangeObtainDefault);
                }
            }
        });
    }

    public final void requestChangeControlSwitchState(String packageName, int status, Long disableUntil) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        showProgress("请求数据中");
        ControlSwitchRequest controlSwitchRequest = new ControlSwitchRequest();
        controlSwitchRequest.setPackageName(packageName);
        controlSwitchRequest.setStatus(Integer.valueOf(status));
        controlSwitchRequest.setDisableDuration(disableUntil);
        controlSwitchRequest.setClassId(this.classId);
        controlSwitchRequest.setOperator(Long.valueOf(SessionData.getUserId()));
        this.controlRepository.changeAppControlStatusByPageName(controlSwitchRequest).doFinally(new Action() {
            @Override
            public final void run() {
                PackageListViewModel.m868requestChangeControlSwitchState$lambda2(this.f$0);
            }
        }).subscribe(new MyObserver<ControlSwitchResponse>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(PackageListViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(ControlSwitchResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(PackageListViewModel.this.getChangeStateResponse(), result);
            }
        });
    }

    public final void requestChangeCurfewsState(Long disableUntil, int state) {
        showProgress("修改夜禁状态中...");
        ControlRepository controlRepository = this.controlRepository;
        Long l = this.classId;
        controlRepository.requestUpdateCurfewsStateByClassId(l != null ? l.longValue() : 0L, disableUntil, state).doFinally(new Action() {
            @Override
            public final void run() {
                PackageListViewModel.m869requestChangeCurfewsState$lambda4(this.f$0);
            }
        }).subscribe(new MyObserver<ControlSwitchResponse>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(PackageListViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(ControlSwitchResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(PackageListViewModel.this.getChangeCurfewStateResponse(), result);
            }
        });
    }

    public final void requestChangeCurfewsTime(final long beginTime, final long endTime) {
        showProgress("修改时间时间中...");
        ControlRepository controlRepository = this.controlRepository;
        Long l = this.classId;
        controlRepository.requestUpdateCurfewsTimeByClassId(l != null ? l.longValue() : 0L, beginTime, endTime).doFinally(new Action() {
            @Override
            public final void run() {
                PackageListViewModel.m870requestChangeCurfewsTime$lambda3(this.f$0);
            }
        }).subscribe(new MyObserver<Boolean>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                PackageListInfoEntity.ClassCurfewResponseBean classCurfewResponse;
                super.onNext((AnonymousClass2) Boolean.valueOf(result));
                Pair pair = new Pair(Long.valueOf(beginTime), Long.valueOf(endTime));
                PackageListInfoEntity packageListInfoEntity = (PackageListInfoEntity) LiveDataExtKt.get(this.getPageInfo());
                if (packageListInfoEntity != null && (classCurfewResponse = packageListInfoEntity.getClassCurfewResponse()) != null) {
                    long j = beginTime;
                    long j2 = endTime;
                    classCurfewResponse.setStart(Long.valueOf(j));
                    classCurfewResponse.setEnd(Long.valueOf(j2));
                }
                LiveDataExtKt.set(this.getCurfewTimePair(), pair);
            }
        });
    }

    public final void requestPkgChangeHolidayState(boolean autoCancel) {
        showProgress("修改应用管控节假日状态中...");
        ControlRepository controlRepository = this.controlRepository;
        Long l = this.classId;
        controlRepository.requestChangeHolidayState(autoCancel, l != null ? l.longValue() : 0L).doFinally(new Action() {
            @Override
            public final void run() {
                PackageListViewModel.m871requestPkgChangeHolidayState$lambda5(this.f$0);
            }
        }).subscribe(new MyObserver<HolidaySwitchState>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(PackageListViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(HolidaySwitchState result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(PackageListViewModel.this.getHolidaySwitchState(), result);
            }
        });
    }

    public final void requestSchoolControlHolidayState(boolean autoCancel) {
        showProgress("修改校园管控节假日状态中...");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(autoCancel, null), 2, null);
    }

    public final void requestSchoolControlPeriods(List<PeriodConfig> periods) {
        Intrinsics.checkNotNullParameter(periods, "periods");
        showProgress("修改校园管控时间段...");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getRequestDispatcher(), null, new AnonymousClass1(periods, null), 2, null);
    }

    public final void requestSchoolControlState(boolean isLocked, Long disableUntil, ControlStatus state) {
        Intrinsics.checkNotNullParameter(state, "state");
        showProgress("修改校园管控状态中...");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getRequestDispatcher(), null, new AnonymousClass1(disableUntil, this, state, isLocked, null), 2, null);
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setCurfewTimeRange(MutableLiveData<ControlPolicy.CurfewTimeRange> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.curfewTimeRange = mutableLiveData;
    }
}
