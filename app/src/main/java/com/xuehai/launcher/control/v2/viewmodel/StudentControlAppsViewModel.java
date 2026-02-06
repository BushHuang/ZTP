package com.xuehai.launcher.control.v2.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.event.ChangePersonControlStateEvent;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\"R\u001f\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\bR\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\b¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/StudentControlAppsViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "appsData", "Landroidx/lifecycle/LiveData;", "", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity$AppUseTimeDTO;", "getAppsData", "()Landroidx/lifecycle/LiveData;", "campusModeUserAuth", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity$UserAuthResponse;", "getCampusModeUserAuth", "changePersonSchoolControlState", "Landroidx/lifecycle/MutableLiveData;", "getChangePersonSchoolControlState", "()Landroidx/lifecycle/MutableLiveData;", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "curfewData", "", "kotlin.jvm.PlatformType", "getCurfewData", "studentControlData", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "userAuthResponsesData", "getUserAuthResponsesData", "loadData", "", "userId", "", "requestChangePersonSchoolControlState", "forceAll", "", "disableDuration", "(JILjava/lang/Long;)V", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentControlAppsViewModel extends AbsViewModel {
    private final LiveData<List<StudentControlInfoEntity.AppUseTimeDTO>> appsData;
    private final LiveData<StudentControlInfoEntity.UserAuthResponse> campusModeUserAuth;
    private final MutableLiveData<StudentControlInfoEntity.UserAuthResponse> changePersonSchoolControlState;
    private final ControlRepository controlRepository = new ControlRepository();
    private final LiveData<String> curfewData;
    private final MutableLiveData<StudentControlInfoEntity> studentControlData;
    private final LiveData<List<StudentControlInfoEntity.UserAuthResponse>> userAuthResponsesData;

    public StudentControlAppsViewModel() {
        MutableLiveData<StudentControlInfoEntity> mutableLiveData = new MutableLiveData<>();
        this.studentControlData = mutableLiveData;
        LiveData<List<StudentControlInfoEntity.AppUseTimeDTO>> map = Transformations.map(mutableLiveData, new Function() {
            @Override
            public final Object apply(Object obj) {
                return ((StudentControlInfoEntity) obj).getApps();
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(studentControlData) {\n        it.apps\n    }");
        this.appsData = map;
        LiveData<String> map2 = Transformations.map(this.studentControlData, new Function() {
            @Override
            public final Object apply(Object obj) {
                return StudentControlAppsViewModel.m886curfewData$lambda2((StudentControlInfoEntity) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "map(studentControlData) … }\"\n        } ?: \"\"\n    }");
        this.curfewData = map2;
        LiveData<List<StudentControlInfoEntity.UserAuthResponse>> map3 = Transformations.map(this.studentControlData, new Function() {
            @Override
            public final Object apply(Object obj) {
                return ((StudentControlInfoEntity) obj).getUserAuthResponses();
            }
        });
        Intrinsics.checkNotNullExpressionValue(map3, "map(studentControlData) …t.userAuthResponses\n    }");
        this.userAuthResponsesData = map3;
        LiveData<StudentControlInfoEntity.UserAuthResponse> map4 = Transformations.map(this.studentControlData, new Function() {
            @Override
            public final Object apply(Object obj) {
                return ((StudentControlInfoEntity) obj).getCampusModeUserAuth();
            }
        });
        Intrinsics.checkNotNullExpressionValue(map4, "map(studentControlData) ….campusModeUserAuth\n    }");
        this.campusModeUserAuth = map4;
        this.changePersonSchoolControlState = new MutableLiveData<>();
    }

    private static final String m886curfewData$lambda2(StudentControlInfoEntity studentControlInfoEntity) {
        StudentControlInfoEntity.CurfewEntity curfew = studentControlInfoEntity.getCurfew();
        if (curfew != null) {
            StringBuilder sb = new StringBuilder();
            DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
            Long beginTime = curfew.getBeginTime();
            sb.append(dateTimeUtils.transformDateTextToHHmm(beginTime != null ? beginTime.longValue() : 0L));
            sb.append('-');
            DateTimeUtils dateTimeUtils2 = DateTimeUtils.INSTANCE;
            Long endTime = curfew.getEndTime();
            sb.append(dateTimeUtils2.transformDateTextToHHmm(endTime != null ? endTime.longValue() : 0L));
            String string = sb.toString();
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    private static final void m891loadData$lambda5(StudentControlAppsViewModel studentControlAppsViewModel) {
        Intrinsics.checkNotNullParameter(studentControlAppsViewModel, "this$0");
        LiveDataExtKt.set(studentControlAppsViewModel.getDragLoading(), false);
        AbsViewModel.hideProgress$default(studentControlAppsViewModel, 0L, 1, null);
    }

    public static void requestChangePersonSchoolControlState$default(StudentControlAppsViewModel studentControlAppsViewModel, long j, int i, Long l, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            l = 0L;
        }
        studentControlAppsViewModel.requestChangePersonSchoolControlState(j, i, l);
    }

    private static final void m892requestChangePersonSchoolControlState$lambda6(StudentControlAppsViewModel studentControlAppsViewModel) {
        Intrinsics.checkNotNullParameter(studentControlAppsViewModel, "this$0");
        AbsViewModel.hideProgress$default(studentControlAppsViewModel, 0L, 1, null);
    }

    public final LiveData<List<StudentControlInfoEntity.AppUseTimeDTO>> getAppsData() {
        return this.appsData;
    }

    public final LiveData<StudentControlInfoEntity.UserAuthResponse> getCampusModeUserAuth() {
        return this.campusModeUserAuth;
    }

    public final MutableLiveData<StudentControlInfoEntity.UserAuthResponse> getChangePersonSchoolControlState() {
        return this.changePersonSchoolControlState;
    }

    public final LiveData<String> getCurfewData() {
        return this.curfewData;
    }

    public final LiveData<List<StudentControlInfoEntity.UserAuthResponse>> getUserAuthResponsesData() {
        return this.userAuthResponsesData;
    }

    public final void loadData(long userId) {
        if (userId <= 0) {
            AbsViewModel.hideProgress$default(this, 0L, 1, null);
            LiveDataExtKt.set(getDragLoading(), false);
            LiveDataExtKt.action(getFinish());
        } else {
            LiveDataExtKt.set(getDragLoading(), true);
            Pair<String, String> weekTimeFromTime = DateTimeUtils.INSTANCE.getWeekTimeFromTime(System.currentTimeMillis());
            this.controlRepository.requestStudentUseTimeDetail(userId, weekTimeFromTime.getFirst(), weekTimeFromTime.getSecond()).doFinally(new Action() {
                @Override
                public final void run() {
                    StudentControlAppsViewModel.m891loadData$lambda5(this.f$0);
                }
            }).subscribe(new MyObserver<StudentControlInfoEntity>() {
                {
                    super(null, 1, null);
                }

                @Override
                public void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    LiveDataExtKt.set(StudentControlAppsViewModel.this.getShowMessage(), e.getMessage());
                }

                @Override
                public void onNext(StudentControlInfoEntity result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    super.onNext((AnonymousClass2) result);
                    LiveDataExtKt.set(StudentControlAppsViewModel.this.getChangePersonSchoolControlState(), result.getCampusModeUserAuth());
                    StudentControlAppsViewModel.this.studentControlData.postValue(result);
                }
            });
        }
    }

    public final void requestChangePersonSchoolControlState(long userId, final int forceAll, final Long disableDuration) {
        String packageName;
        showProgress("请求中");
        ControlRepository controlRepository = this.controlRepository;
        StudentControlInfoEntity.UserAuthResponse value = this.campusModeUserAuth.getValue();
        if (value == null || (packageName = value.getPackageName()) == null) {
            packageName = "";
        }
        controlRepository.requestChangePersonControlState(userId, packageName, forceAll, disableDuration).doFinally(new Action() {
            @Override
            public final void run() {
                StudentControlAppsViewModel.m892requestChangePersonSchoolControlState$lambda6(this.f$0);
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
                StudentControlInfoEntity.UserAuthResponse userAuthResponse;
                super.onNext((AnonymousClass2) Boolean.valueOf(result));
                Long l = disableDuration;
                long jLongValue = l != null ? l.longValue() : 0L;
                if (jLongValue > 0) {
                    userAuthResponse = new StudentControlInfoEntity.UserAuthResponse();
                    userAuthResponse.setForceAll(Integer.valueOf(PersonControlStateEnum.PERSON_OBEY.getCode()));
                    userAuthResponse.setPersonDisableUntil(Long.valueOf(System.currentTimeMillis() + (jLongValue * 60 * 1000)));
                    userAuthResponse.setDisableUntil(null);
                } else {
                    userAuthResponse = new StudentControlInfoEntity.UserAuthResponse();
                    userAuthResponse.setForceAll(Integer.valueOf(forceAll));
                    userAuthResponse.setPersonDisableUntil(null);
                    userAuthResponse.setDisableUntil(null);
                }
                LiveDataExtKt.set(this.getChangePersonSchoolControlState(), userAuthResponse);
                EventBus.getDefault().post(new ChangePersonControlStateEvent());
            }
        });
    }
}
