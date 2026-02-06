package com.xuehai.launcher.control.period;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.ControlPolicy;
import com.xuehai.launcher.common.data.entity.ControlResponseEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.widget.UnusualStatusFragment;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.service.date.DateUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u00105\u001a\u00020%2\b\u00106\u001a\u0004\u0018\u00010\n2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u000208J\u0018\u0010:\u001a\u00020%2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u000208H\u0002J\u0018\u0010;\u001a\u00020%2\u0006\u00106\u001a\u00020\n2\u0006\u0010<\u001a\u00020=H\u0002J\u000e\u0010>\u001a\u00020%2\u0006\u00106\u001a\u00020\nJ\u0016\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u0002082\u0006\u0010A\u001a\u000208J\u0018\u0010B\u001a\u00020%2\u0006\u00106\u001a\u00020\n2\u0006\u0010C\u001a\u00020DH\u0002J\u001e\u0010E\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010F\u001a\u00020%2\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00150+J\"\u0010H\u001a\u00020%2\u0006\u00106\u001a\u00020\n2\b\b\u0002\u0010I\u001a\u00020=2\b\b\u0002\u0010<\u001a\u00020=J\u0006\u0010J\u001a\u00020%R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R4\u0010!\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020%\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R \u00101\u001a\b\u0012\u0004\u0012\u0002020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100¨\u0006K"}, d2 = {"Lcom/xuehai/launcher/control/period/AppPeriodViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appName", "", "appPackageName", "appPeriodList", "Landroidx/databinding/ObservableArrayList;", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$PeriodsBean;", "getAppPeriodList", "()Landroidx/databinding/ObservableArrayList;", "classEntity", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "getClassEntity", "()Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "setClassEntity", "(Lcom/xuehai/launcher/common/data/entity/ClassEntity;)V", "controlEditable", "Landroidx/lifecycle/LiveData;", "", "getControlEditable", "()Landroidx/lifecycle/LiveData;", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "controlSwitchable", "getControlSwitchable", "modifyPeriods", "getModifyPeriods", "()Lcom/xuehai/launcher/common/data/entity/ControlEntity$PeriodsBean;", "setModifyPeriods", "(Lcom/xuehai/launcher/common/data/entity/ControlEntity$PeriodsBean;)V", "onConflictListener", "Lkotlin/Function2;", "", "Lcom/xuehai/launcher/common/data/entity/ControlResponseEntity$StuListBean;", "", "getOnConflictListener", "()Lkotlin/jvm/functions/Function2;", "setOnConflictListener", "(Lkotlin/jvm/functions/Function2;)V", "periodTimeRange", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/common/data/entity/ControlPolicy$PeriodsTimeRange;", "getPeriodTimeRange", "()Landroidx/lifecycle/MutableLiveData;", "setPeriodTimeRange", "(Landroidx/lifecycle/MutableLiveData;)V", "unusualStatus", "Lcom/xuehai/launcher/common/widget/UnusualStatusFragment$UnusualStatus;", "getUnusualStatus", "setUnusualStatus", "addOrModifyPeriodTime", "periodsBean", "beginTime", "", "endTime", "addPeriod", "bury", "businessType", "", "changePeriodStatus", "deletePeriod", "id", "version", "disposeConflict", "responseEntity", "Lcom/xuehai/launcher/common/data/entity/ControlResponseEntity;", "init", "loadAppPeriod", "loading", "modifyPeriodStatus", "needCheck", "reqControlPolicy", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppPeriodViewModel extends AbsAndroidViewModel {
    private String appName;
    private String appPackageName;
    private final ObservableArrayList<ControlEntity.PeriodsBean> appPeriodList;
    public ClassEntity classEntity;
    private final LiveData<Boolean> controlEditable;
    private final ControlRepository controlRepository;
    private final LiveData<Boolean> controlSwitchable;
    private ControlEntity.PeriodsBean modifyPeriods;
    private Function2<? super List<ControlResponseEntity.StuListBean>, ? super ControlEntity.PeriodsBean, Unit> onConflictListener;
    private MutableLiveData<ControlPolicy.PeriodsTimeRange> periodTimeRange;
    private MutableLiveData<UnusualStatusFragment.UnusualStatus> unusualStatus;

    public AppPeriodViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.periodTimeRange = new MutableLiveData<>();
        this.appPeriodList = new ObservableArrayList<>();
        LiveData<Boolean> map = Transformations.map(this.controlRepository.getControlAuth(), new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppPeriodViewModel.m711controlEditable$lambda0((ControlEntity.AuthBean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(controlRepository.ge…      it.isEditable\n    }");
        this.controlEditable = map;
        LiveData<Boolean> map2 = Transformations.map(this.controlRepository.getControlAuth(), new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppPeriodViewModel.m712controlSwitchable$lambda1((ControlEntity.AuthBean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "map(controlRepository.ge…    it.isSwitchable\n    }");
        this.controlSwitchable = map2;
        this.unusualStatus = new MutableLiveData<>();
    }

    private final void addPeriod(long beginTime, long endTime) {
        LiveDataExtKt.set(getDataLoading(), true);
        ControlRepository controlRepository = this.controlRepository;
        long classId = getClassEntity().getClassId();
        String className = getClassEntity().getClassName();
        String str = this.appPackageName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appPackageName");
            str = null;
        }
        controlRepository.addAppPeriods(classId, className, str, DateUtil.transTimeZoneTo8(beginTime), DateUtil.transTimeZoneTo8(endTime)).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(AppPeriodViewModel.this.getDataLoading(), false);
                LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), "添加课时失败 \n" + e.getMessage());
            }

            @Override
            public void onNext(LResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (result.isSuccessful()) {
                    AppPeriodViewModel appPeriodViewModel = AppPeriodViewModel.this;
                    appPeriodViewModel.loadAppPeriod(appPeriodViewModel.getDataLoading());
                    return;
                }
                LiveDataExtKt.set(AppPeriodViewModel.this.getDataLoading(), false);
                LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), "添加课时失败 \n" + result.getResponseBody() + '(' + result.getCode() + ')');
            }
        });
    }

    private final void bury(ControlEntity.PeriodsBean periodsBean, int businessType) {
        if (businessType == 1) {
            BuryDetail.onClick("10150");
        } else if (businessType == 2 && !periodsBean.isOpen()) {
            BuryDetail.onClick("10145");
        }
    }

    private static final Boolean m711controlEditable$lambda0(ControlEntity.AuthBean authBean) {
        return Boolean.valueOf(authBean.isEditable());
    }

    private static final Boolean m712controlSwitchable$lambda1(ControlEntity.AuthBean authBean) {
        return Boolean.valueOf(authBean.isSwitchable());
    }

    private final void disposeConflict(ControlEntity.PeriodsBean periodsBean, ControlResponseEntity responseEntity) {
        if (responseEntity.getStuList() == null || responseEntity.getStuList().size() == 0) {
            modifyPeriodStatus$default(this, periodsBean, 0, 0, 4, null);
            return;
        }
        LiveDataExtKt.set(getDataLoading(), false);
        Function2<? super List<ControlResponseEntity.StuListBean>, ? super ControlEntity.PeriodsBean, Unit> function2 = this.onConflictListener;
        if (function2 != null) {
            List<ControlResponseEntity.StuListBean> stuList = responseEntity.getStuList();
            Intrinsics.checkNotNullExpressionValue(stuList, "responseEntity.stuList");
            function2.invoke(stuList, periodsBean);
        }
    }

    public static void loadAppPeriod$default(AppPeriodViewModel appPeriodViewModel, MutableLiveData mutableLiveData, int i, Object obj) {
        if ((i & 1) != 0) {
            mutableLiveData = appPeriodViewModel.getDragLoading();
        }
        appPeriodViewModel.loadAppPeriod(mutableLiveData);
    }

    public static void modifyPeriodStatus$default(AppPeriodViewModel appPeriodViewModel, ControlEntity.PeriodsBean periodsBean, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        appPeriodViewModel.modifyPeriodStatus(periodsBean, i, i2);
    }

    public final void addOrModifyPeriodTime(ControlEntity.PeriodsBean periodsBean, long beginTime, long endTime) {
        Unit unit;
        BuryDetail.onClick(periodsBean == null ? "10146" : "10147");
        if (periodsBean != null) {
            ControlEntity.PeriodsBean periodsBeanObtain = ControlEntity.PeriodsBean.obtain(periodsBean);
            periodsBeanObtain.setBeginTime(beginTime);
            periodsBeanObtain.setEndTime(endTime);
            Intrinsics.checkNotNullExpressionValue(periodsBeanObtain, "obtain(periodsBean).also…e = endTime\n            }");
            modifyPeriodStatus(periodsBeanObtain, 1, 1);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            addPeriod(beginTime, endTime);
        }
    }

    public final void changePeriodStatus(ControlEntity.PeriodsBean periodsBean) {
        Intrinsics.checkNotNullParameter(periodsBean, "periodsBean");
        if (isLoading()) {
            return;
        }
        ControlEntity.PeriodsBean periodsBeanObtain = ControlEntity.PeriodsBean.obtain(periodsBean);
        periodsBeanObtain.setStatus(periodsBeanObtain.isOpen() ? 2 : 1);
        BuryDetail.onClick(periodsBeanObtain.isOpen() ? "10144" : "10149");
        Intrinsics.checkNotNullExpressionValue(periodsBeanObtain, "obtain(periodsBean).also…SWITCH_OFF)\n            }");
        modifyPeriodStatus(periodsBeanObtain, 1, 2);
    }

    public final void deletePeriod(long id, long version) {
        BuryDetail.onClick("10148");
        LiveDataExtKt.set(getDataLoading(), true);
        this.controlRepository.deleteAppPeriods(id, version).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
            @Override
            public void onComplete() {
                super.onComplete();
                AppPeriodViewModel appPeriodViewModel = AppPeriodViewModel.this;
                appPeriodViewModel.loadAppPeriod(appPeriodViewModel.getDataLoading());
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), ZStringUtil.format("删除课时失败:\n%s", e.getMessage()));
            }

            @Override
            public void onNext(LResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (result.isSuccessful()) {
                    return;
                }
                LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), "删除课时失败:\n" + result.getResponseBody() + '(' + result.getCode() + ')');
            }
        });
    }

    public final ObservableArrayList<ControlEntity.PeriodsBean> getAppPeriodList() {
        return this.appPeriodList;
    }

    public final ClassEntity getClassEntity() {
        ClassEntity classEntity = this.classEntity;
        if (classEntity != null) {
            return classEntity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("classEntity");
        return null;
    }

    public final LiveData<Boolean> getControlEditable() {
        return this.controlEditable;
    }

    public final LiveData<Boolean> getControlSwitchable() {
        return this.controlSwitchable;
    }

    public final ControlEntity.PeriodsBean getModifyPeriods() {
        return this.modifyPeriods;
    }

    public final Function2<List<ControlResponseEntity.StuListBean>, ControlEntity.PeriodsBean, Unit> getOnConflictListener() {
        return this.onConflictListener;
    }

    public final MutableLiveData<ControlPolicy.PeriodsTimeRange> getPeriodTimeRange() {
        return this.periodTimeRange;
    }

    public final MutableLiveData<UnusualStatusFragment.UnusualStatus> getUnusualStatus() {
        return this.unusualStatus;
    }

    public final void init(String appName, String appPackageName, ClassEntity classEntity) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appPackageName, "appPackageName");
        Intrinsics.checkNotNullParameter(classEntity, "classEntity");
        this.appName = appName;
        this.appPackageName = appPackageName;
        setClassEntity(classEntity);
    }

    public final void loadAppPeriod(final MutableLiveData<Boolean> loading) {
        Intrinsics.checkNotNullParameter(loading, "loading");
        LiveDataExtKt.set(loading, true);
        ControlRepository controlRepository = this.controlRepository;
        long classId = getClassEntity().getClassId();
        String str = this.appPackageName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appPackageName");
            str = null;
        }
        controlRepository.reqAppPeriods(classId, str, new ZCallback<String>() {
            @Override
            public void onCompleted() {
                LiveDataExtKt.set(loading, false);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), "请求课时列表失败(长期) \n" + errorMsg + '(' + errorCode + ')');
                if (BaseApplication.INSTANCE.getInstance().isOnline()) {
                    LiveDataExtKt.set(AppPeriodViewModel.this.getUnusualStatus(), new UnusualStatusFragment.UnusualStatus(Integer.valueOf(R.drawable.empty_cucuo_img), "加载失败，请下拉刷新重试。", null, 4, null));
                } else {
                    LiveDataExtKt.set(AppPeriodViewModel.this.getUnusualStatus(), new UnusualStatusFragment.UnusualStatus(Integer.valueOf(R.drawable.empty_network_img), "网络不可用，请检查你的网络后重试。", null, 4, null));
                }
            }

            @Override
            public void onNext(String result) {
                AppPeriodViewModel.this.getAppPeriodList().clear();
                List<ControlEntity.PeriodsBean> jsonToList = JsonUtil.parseJsonToList(result, new TypeToken<List<? extends ControlEntity.PeriodsBean>>() {
                }.getType());
                if (jsonToList != null) {
                    AppPeriodViewModel appPeriodViewModel = AppPeriodViewModel.this;
                    for (ControlEntity.PeriodsBean periodsBean : jsonToList) {
                        periodsBean.setBeginTime(DateUtil.transTimeZoneFrom8(periodsBean.getBeginTime()));
                        periodsBean.setEndTime(DateUtil.transTimeZoneFrom8(periodsBean.getEndTime()));
                    }
                    if (jsonToList.size() > 1) {
                        CollectionsKt.sortWith(jsonToList, new Comparator() {
                            @Override
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Long.valueOf(DateUtil.transTodayMillis(((ControlEntity.PeriodsBean) t).getBeginTime())), Long.valueOf(DateUtil.transTodayMillis(((ControlEntity.PeriodsBean) t2).getBeginTime())));
                            }
                        });
                    }
                    appPeriodViewModel.getAppPeriodList().addAll(jsonToList);
                }
                if (!AppPeriodViewModel.this.getAppPeriodList().isEmpty()) {
                    LiveDataExtKt.set(AppPeriodViewModel.this.getUnusualStatus(), null);
                    return;
                }
                MutableLiveData<UnusualStatusFragment.UnusualStatus> unusualStatus = AppPeriodViewModel.this.getUnusualStatus();
                Integer numValueOf = Integer.valueOf(R.drawable.empty_nothing_img);
                StringBuilder sb = new StringBuilder();
                sb.append("暂无可管控的课时");
                sb.append(Intrinsics.areEqual((Object) true, (Object) AppPeriodViewModel.this.getControlSwitchable().getValue()) ? "，\n请点击右上角「课时设置」进行设置。" : "");
                LiveDataExtKt.set(unusualStatus, new UnusualStatusFragment.UnusualStatus(numValueOf, sb.toString(), null, 4, null));
            }
        });
    }

    public final void modifyPeriodStatus(final ControlEntity.PeriodsBean periodsBean, int needCheck, final int businessType) {
        Intrinsics.checkNotNullParameter(periodsBean, "periodsBean");
        periodsBean.setBeginTime(DateUtil.transTimeZoneTo8(periodsBean.getBeginTime()));
        periodsBean.setEndTime(DateUtil.transTimeZoneTo8(periodsBean.getEndTime()));
        LiveDataExtKt.set(getDataLoading(), true);
        this.controlRepository.modifyPeriodsStatus(periodsBean, needCheck).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), ZStringUtil.format("修改课时状态失败:\n%s", e.getMessage()));
                AppPeriodViewModel appPeriodViewModel = AppPeriodViewModel.this;
                appPeriodViewModel.loadAppPeriod(appPeriodViewModel.getDataLoading());
            }

            @Override
            public void onNext(LResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                if (!result.isSuccessful()) {
                    LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), "修改课时状态失败:\n" + result.getResponseBody() + '(' + result.getCode() + ')');
                    AppPeriodViewModel appPeriodViewModel = AppPeriodViewModel.this;
                    appPeriodViewModel.loadAppPeriod(appPeriodViewModel.getDataLoading());
                    return;
                }
                ControlResponseEntity controlResponseEntity = (ControlResponseEntity) JsonUtil.parseJson(result.getResponseBody(), ControlResponseEntity.class);
                if (controlResponseEntity == null) {
                    LiveDataExtKt.set(AppPeriodViewModel.this.getShowMessage(), "数据解析失败");
                    AppPeriodViewModel appPeriodViewModel2 = AppPeriodViewModel.this;
                    appPeriodViewModel2.loadAppPeriod(appPeriodViewModel2.getDataLoading());
                } else if (200 == controlResponseEntity.getCode()) {
                    AppPeriodViewModel.this.bury(periodsBean, businessType);
                    AppPeriodViewModel appPeriodViewModel3 = AppPeriodViewModel.this;
                    appPeriodViewModel3.loadAppPeriod(appPeriodViewModel3.getDataLoading());
                } else if (409 == controlResponseEntity.getCode()) {
                    AppPeriodViewModel.this.disposeConflict(periodsBean, controlResponseEntity);
                    LiveDataExtKt.set(AppPeriodViewModel.this.getDataLoading(), false);
                }
            }
        });
    }

    public final void reqControlPolicy() {
        LiveDataExtKt.set(getDataLoading(), true);
        this.controlRepository.reqControlPolicy().subscribe(new MyObserver<ControlPolicy>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onComplete() {
                super.onComplete();
                LiveDataExtKt.set(AppPeriodViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                MutableLiveData<ControlPolicy.PeriodsTimeRange> periodTimeRange = AppPeriodViewModel.this.getPeriodTimeRange();
                ControlPolicy.PeriodsTimeRange periodsTimeRangeObtainDefault = (ControlPolicy.PeriodsTimeRange) LiveDataExtKt.get(AppPeriodViewModel.this.getPeriodTimeRange());
                if (periodsTimeRangeObtainDefault == null) {
                    periodsTimeRangeObtainDefault = ControlPolicy.PeriodsTimeRange.obtainDefault();
                }
                LiveDataExtKt.set(periodTimeRange, periodsTimeRangeObtainDefault);
                LiveDataExtKt.set(AppPeriodViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onNext(ControlPolicy result) {
                Unit unit;
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                ControlPolicy.PeriodsTimeRange periods = result.getPeriods();
                if (periods != null) {
                    LiveDataExtKt.set(AppPeriodViewModel.this.getPeriodTimeRange(), periods);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    MutableLiveData<ControlPolicy.PeriodsTimeRange> periodTimeRange = AppPeriodViewModel.this.getPeriodTimeRange();
                    ControlPolicy.PeriodsTimeRange periodsTimeRangeObtainDefault = (ControlPolicy.PeriodsTimeRange) LiveDataExtKt.get(AppPeriodViewModel.this.getPeriodTimeRange());
                    if (periodsTimeRangeObtainDefault == null) {
                        periodsTimeRangeObtainDefault = ControlPolicy.PeriodsTimeRange.obtainDefault();
                    }
                    LiveDataExtKt.set(periodTimeRange, periodsTimeRangeObtainDefault);
                }
            }
        });
    }

    public final void setClassEntity(ClassEntity classEntity) {
        Intrinsics.checkNotNullParameter(classEntity, "<set-?>");
        this.classEntity = classEntity;
    }

    public final void setModifyPeriods(ControlEntity.PeriodsBean periodsBean) {
        this.modifyPeriods = periodsBean;
    }

    public final void setOnConflictListener(Function2<? super List<ControlResponseEntity.StuListBean>, ? super ControlEntity.PeriodsBean, Unit> function2) {
        this.onConflictListener = function2;
    }

    public final void setPeriodTimeRange(MutableLiveData<ControlPolicy.PeriodsTimeRange> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.periodTimeRange = mutableLiveData;
    }

    public final void setUnusualStatus(MutableLiveData<UnusualStatusFragment.UnusualStatus> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.unusualStatus = mutableLiveData;
    }
}
