package com.xuehai.launcher.control;

import android.app.Application;
import android.text.TextUtils;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.KeepConfig;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.ControlModeEntity;
import com.xuehai.launcher.common.data.entity.ControlPolicy;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.ClassModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.UnusualStatusFragment;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.data.ControlSharedPreferences;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.service.date.DateUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 a2\u00020\u0001:\u0001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020=H\u0002J\u0013\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010@¢\u0006\u0002\u0010AJ\u0006\u0010B\u001a\u000204J\u0006\u0010C\u001a\u00020=J\b\u0010D\u001a\u00020=H\u0002J\u000e\u0010E\u001a\u00020=2\u0006\u0010F\u001a\u00020GJ\u0010\u0010H\u001a\u00020=2\u0006\u0010I\u001a\u00020\bH\u0002J\u0016\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020G2\u0006\u0010L\u001a\u00020GJ\u0006\u0010M\u001a\u00020=J\u0006\u0010N\u001a\u00020=J\u0006\u0010O\u001a\u00020=J\b\u0010P\u001a\u00020=H\u0002J\u0006\u0010Q\u001a\u00020=J\u0014\u0010R\u001a\u00020=2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u0007J\u0010\u0010U\u001a\u00020=2\b\b\u0002\u0010V\u001a\u000204J\u0018\u0010W\u001a\u00020=2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u0007H\u0002J\u0012\u0010Y\u001a\u00020=2\b\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0002J\u0018\u0010[\u001a\u00020=2\u0006\u0010K\u001a\u00020G2\u0006\u0010L\u001a\u00020GH\u0002J\u0012\u0010\\\u001a\u00020=2\b\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u000e\u0010_\u001a\u00020=2\u0006\u0010`\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0018R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u0002000/¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0018R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0018R \u00108\u001a\b\u0012\u0004\u0012\u0002090\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010#¨\u0006b"}, d2 = {"Lcom/xuehai/launcher/control/ControlViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "chooseClassCommand", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "getChooseClassCommand", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "classList", "Ljava/util/ArrayList;", "classModel", "Lcom/xuehai/launcher/common/model/ClassModel;", "controlAuthData", "Landroidx/lifecycle/LiveData;", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$AuthBean;", "getControlAuthData", "()Landroidx/lifecycle/LiveData;", "controlModelNameData", "Landroidx/lifecycle/MutableLiveData;", "", "getControlModelNameData", "()Landroidx/lifecycle/MutableLiveData;", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "curfewBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$CurfewBean;", "getCurfewBean", "()Lcom/xuehai/launcher/common/data/entity/ControlEntity$CurfewBean;", "curfewTimeRange", "Lcom/xuehai/launcher/common/data/entity/ControlPolicy$CurfewTimeRange;", "getCurfewTimeRange", "setCurfewTimeRange", "(Landroidx/lifecycle/MutableLiveData;)V", "curfewTimeStr", "Landroidx/databinding/ObservableField;", "getCurfewTimeStr", "()Landroidx/databinding/ObservableField;", "forbiddenSwitch", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$ForbiddenSwitch;", "getForbiddenSwitch", "()Lcom/xuehai/launcher/common/data/entity/ControlEntity$ForbiddenSwitch;", "lastChangeMessageData", "getLastChangeMessageData", "periodAppList", "Landroidx/databinding/ObservableArrayList;", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$ControlAppBean;", "getPeriodAppList", "()Landroidx/databinding/ObservableArrayList;", "periodIsOpen", "", "getPeriodIsOpen", "selectedClassData", "getSelectedClassData", "unusualStatusData", "Lcom/xuehai/launcher/common/widget/UnusualStatusFragment$UnusualStatus;", "getUnusualStatusData", "setUnusualStatusData", "chooseClass", "", "chooseClasses", "getCurfewTimeArray", "", "()[Ljava/lang/String;", "isUpdate", "load", "loadClass", "loadControlModelList", "classId", "", "loadControlSetting", "classEntity", "modifyCurfew", "beginTime", "endTime", "periodStatusChanged", "reqControlApp", "reqControlPolicy", "reqCurfews", "reqForbidSwitches", "setEffectControlSettingName", "settings", "Lcom/xuehai/launcher/common/data/entity/ControlModeEntity;", "trySelectClass", "force", "updateControlApps", "newApps", "updateControlAuth", "auth", "updateCurfewTimeStr", "updateLatelyChangeMessage", "lastModify", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$LastModifyBean;", "updateSelectedClass", "selectClass", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlViewModel extends AbsAndroidViewModel {
    public static final String CURFEW_SPLIT = " - ";
    private final SingleLiveEvent<List<ClassEntity>> chooseClassCommand;
    private final ArrayList<ClassEntity> classList;
    private final ClassModel classModel;
    private final LiveData<ControlEntity.AuthBean> controlAuthData;
    private final MutableLiveData<String> controlModelNameData;
    private final ControlRepository controlRepository;
    private final ControlEntity.CurfewBean curfewBean;
    private MutableLiveData<ControlPolicy.CurfewTimeRange> curfewTimeRange;
    private final ObservableField<String> curfewTimeStr;
    private final ControlEntity.ForbiddenSwitch forbiddenSwitch;
    private final MutableLiveData<String> lastChangeMessageData;
    private final ObservableArrayList<ControlEntity.ControlAppBean> periodAppList;
    private final MutableLiveData<Boolean> periodIsOpen;
    private final MutableLiveData<ClassEntity> selectedClassData;
    private MutableLiveData<UnusualStatusFragment.UnusualStatus> unusualStatusData;

    public ControlViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.classModel = ModelFactory.getClassModel();
        this.controlRepository = new ControlRepository();
        this.classList = new ArrayList<>();
        this.chooseClassCommand = new SingleLiveEvent<>();
        this.selectedClassData = new MutableLiveData<>();
        this.curfewTimeStr = new ObservableField<>();
        this.curfewBean = new ControlEntity.CurfewBean();
        this.curfewTimeRange = new MutableLiveData<>();
        this.periodIsOpen = new MutableLiveData<>();
        ControlEntity.ForbiddenSwitch forbiddenSwitch = new ControlEntity.ForbiddenSwitch();
        forbiddenSwitch.setSwitchType(1);
        forbiddenSwitch.setStatus(2);
        this.forbiddenSwitch = forbiddenSwitch;
        this.periodAppList = new ObservableArrayList<>();
        this.lastChangeMessageData = new MutableLiveData<>();
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(this.controlRepository.getControlAuth(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlViewModel.m644controlAuthData$lambda2$lambda1(mediatorLiveData, (ControlEntity.AuthBean) obj);
            }
        });
        this.controlAuthData = mediatorLiveData;
        this.unusualStatusData = new MutableLiveData<>();
        this.controlModelNameData = new MutableLiveData<>();
    }

    private final void chooseClass() {
        Observable.create(new ObservableOnSubscribe() {
            @Override
            public final void subscribe(ObservableEmitter observableEmitter) {
                ControlViewModel.m643chooseClass$lambda4(this.f$0, observableEmitter);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new io.reactivex.Observer<List<? extends ClassEntity>>() {
            @Override
            public void onComplete() {
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                e.printStackTrace();
                LiveDataExtKt.set(ControlViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(List<? extends ClassEntity> classEntities) {
                Intrinsics.checkNotNullParameter(classEntities, "classEntities");
                ControlViewModel.this.classList.clear();
                ControlViewModel.this.classList.addAll(classEntities);
                ControlViewModel.trySelectClass$default(ControlViewModel.this, false, 1, null);
            }

            @Override
            public void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                ControlViewModel.this.getCompositeDisposable().add(d);
            }
        });
    }

    private static final void m643chooseClass$lambda4(ControlViewModel controlViewModel, ObservableEmitter observableEmitter) {
        Intrinsics.checkNotNullParameter(controlViewModel, "this$0");
        Intrinsics.checkNotNullParameter(observableEmitter, "emitter");
        List<ClassEntity> classList = controlViewModel.classModel.getClassList();
        if (classList.isEmpty()) {
            observableEmitter.onError(new NullPointerException("没有对应班级"));
        } else {
            observableEmitter.onNext(classList);
        }
        observableEmitter.onComplete();
    }

    private final void chooseClasses() {
        LiveDataExtKt.set(this.chooseClassCommand, this.classList);
    }

    private static final void m644controlAuthData$lambda2$lambda1(MediatorLiveData mediatorLiveData, ControlEntity.AuthBean authBean) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "$this_apply");
        mediatorLiveData.setValue(authBean);
    }

    private final void loadClass() {
        LiveDataExtKt.set(getDragLoading(), true);
        this.classModel.reqTeaClassList(new ZCallback<String>() {
            @Override
            public void onCompleted() {
                LiveDataExtKt.set(ControlViewModel.this.getDragLoading(), false);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(ControlViewModel.this.getShowMessage(), ZStringUtil.format("加载班级信息失败:\n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
            }

            @Override
            public void onNext(String result) {
                ControlViewModel.this.chooseClass();
            }
        });
    }

    private final void loadControlSetting(ClassEntity classEntity) {
        LiveDataExtKt.set(getDragLoading(), true);
        this.controlRepository.reqTeaForbiddenDetail(classEntity.getClassId()).observeOn(Schedulers.computation()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlViewModel.m646loadControlSetting$lambda6(this.f$0, (ControlEntity) obj);
            }
        }).subscribe(new MyObserver<Unit>(getCompositeDisposable()) {
            @Override
            public void onComplete() {
                super.onComplete();
                LiveDataExtKt.set(ControlViewModel.this.getDragLoading(), false);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlViewModel.this.getDragLoading(), false);
                if (BaseApplication.INSTANCE.getInstance().isOnline()) {
                    LiveDataExtKt.set(ControlViewModel.this.getUnusualStatusData(), new UnusualStatusFragment.UnusualStatus(Integer.valueOf(R.drawable.empty_cucuo_img), "加载失败，请下拉刷新重试。", null, 4, null));
                } else {
                    LiveDataExtKt.set(ControlViewModel.this.getUnusualStatusData(), new UnusualStatusFragment.UnusualStatus(Integer.valueOf(R.drawable.empty_network_img), "网络不可用，请检查你的网络后重试。", null, 4, null));
                }
            }
        });
    }

    private static final Unit m646loadControlSetting$lambda6(ControlViewModel controlViewModel, ControlEntity controlEntity) {
        Intrinsics.checkNotNullParameter(controlViewModel, "this$0");
        Intrinsics.checkNotNullParameter(controlEntity, "controlEntity");
        ControlEntity.CurfewBean curfew = controlEntity.getCurfew();
        ControlEntity.ForbiddenSwitch forbiddenSwitch = controlEntity.getForbiddenSwitch();
        controlViewModel.curfewBean.copy(curfew);
        long beginTime = curfew.getBeginTime();
        long endTime = curfew.getEndTime();
        if (beginTime <= 0) {
            beginTime = NightForbidManager.getDefaultNightForbidStart();
        }
        if (endTime <= 0) {
            endTime = NightForbidManager.getDefaultNightForbidEnd();
        }
        controlViewModel.updateCurfewTimeStr(DateUtil.transTimeZoneFrom8(beginTime), DateUtil.transTimeZoneFrom8(endTime));
        if (forbiddenSwitch.isPeriod()) {
            controlViewModel.forbiddenSwitch.copy(forbiddenSwitch);
            LiveDataExtKt.set(controlViewModel.periodIsOpen, Boolean.valueOf(forbiddenSwitch.isOpen()));
        }
        controlViewModel.updateControlApps(controlEntity.getApplications());
        controlViewModel.updateControlAuth(controlEntity.getAuth());
        controlViewModel.updateLatelyChangeMessage(controlEntity.getLastModify());
        LiveDataExtKt.set(controlViewModel.unusualStatusData, null);
        return Unit.INSTANCE;
    }

    private final void reqCurfews() {
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(this.selectedClassData);
        if (classEntity != null) {
            this.controlRepository.reqCurfews(classEntity.getClassId(), new ZCallback<String>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onNext(String result) {
                    ControlEntity.CurfewBean curfewBean = (ControlEntity.CurfewBean) JsonUtil.parseJson(result, ControlEntity.CurfewBean.class);
                    if (curfewBean != null) {
                        this.this$0.getCurfewBean().copy(curfewBean);
                    }
                }
            });
        }
    }

    public static void trySelectClass$default(ControlViewModel controlViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        controlViewModel.trySelectClass(z);
    }

    private final void updateControlApps(List<? extends ControlEntity.ControlAppBean> newApps) {
        this.periodAppList.clear();
        ArrayList arrayList = new ArrayList();
        if (newApps != null) {
            for (ControlEntity.ControlAppBean controlAppBean : newApps) {
                if (controlAppBean.isPeriod()) {
                    arrayList.add(controlAppBean);
                }
            }
        }
        this.periodAppList.addAll(arrayList);
    }

    private final void updateControlAuth(ControlEntity.AuthBean auth) {
        this.controlRepository.updateControlAuth(auth);
    }

    private final void updateCurfewTimeStr(long beginTime, long endTime) {
        this.curfewTimeStr.set(ZStringUtil.format("%s - %s", DateUtil.timeMillisToString(beginTime, "HH:mm"), DateUtil.timeMillisToString(endTime, "HH:mm")));
    }

    private final void updateLatelyChangeMessage(ControlEntity.LastModifyBean lastModify) {
        if (lastModify != null) {
            LiveDataExtKt.set(this.lastChangeMessageData, "最近修改： " + DateUtil.timeMillisToString(lastModify.getModifyTime(), "yyyy.MM.dd HH:mm") + "  " + lastModify.getModifyFrom());
        }
    }

    public final SingleLiveEvent<List<ClassEntity>> getChooseClassCommand() {
        return this.chooseClassCommand;
    }

    public final LiveData<ControlEntity.AuthBean> getControlAuthData() {
        return this.controlAuthData;
    }

    public final MutableLiveData<String> getControlModelNameData() {
        return this.controlModelNameData;
    }

    public final ControlEntity.CurfewBean getCurfewBean() {
        return this.curfewBean;
    }

    public final String[] getCurfewTimeArray() {
        List listEmptyList;
        String str = this.curfewTimeStr.get();
        if (str != null) {
            List<String> listSplit = new Regex(" - ").split(str, 0);
            if (listSplit != null) {
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    if (listEmptyList != null) {
                    }
                } else {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (!(listIterator.previous().length() == 0)) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    if (listEmptyList != null) {
                        Object[] array = listEmptyList.toArray(new String[0]);
                        if (array != null) {
                            return (String[]) array;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                }
            }
        }
        return null;
    }

    public final MutableLiveData<ControlPolicy.CurfewTimeRange> getCurfewTimeRange() {
        return this.curfewTimeRange;
    }

    public final ObservableField<String> getCurfewTimeStr() {
        return this.curfewTimeStr;
    }

    public final ControlEntity.ForbiddenSwitch getForbiddenSwitch() {
        return this.forbiddenSwitch;
    }

    public final MutableLiveData<String> getLastChangeMessageData() {
        return this.lastChangeMessageData;
    }

    public final ObservableArrayList<ControlEntity.ControlAppBean> getPeriodAppList() {
        return this.periodAppList;
    }

    public final MutableLiveData<Boolean> getPeriodIsOpen() {
        return this.periodIsOpen;
    }

    public final MutableLiveData<ClassEntity> getSelectedClassData() {
        return this.selectedClassData;
    }

    public final MutableLiveData<UnusualStatusFragment.UnusualStatus> getUnusualStatusData() {
        return this.unusualStatusData;
    }

    public final boolean isUpdate() throws Throwable {
        if (!TextUtils.isEmpty(KeepConfig.getInstance().getProperty("controlVersion"))) {
            return false;
        }
        KeepConfig.getInstance().setProperty("controlVersion", "1");
        return true;
    }

    public final void load() {
        Unit unit;
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(this.selectedClassData);
        if (classEntity != null) {
            loadControlSetting(classEntity);
            loadControlModelList(classEntity.getClassId());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            loadClass();
        }
    }

    public final void loadControlModelList(long classId) {
        this.controlRepository.reqTeaControlModeList(classId).subscribe(new MyObserver<List<? extends ControlModeEntity>>(getCompositeDisposable()) {
            @Override
            public void onNext(List<? extends ControlModeEntity> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                ControlViewModel.this.setEffectControlSettingName(result);
            }
        });
    }

    public final void modifyCurfew(final long beginTime, long endTime) {
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(this.selectedClassData);
        if (classEntity == null) {
            LiveDataExtKt.set(getProgress(), "修改夜禁时间失败:\n 请选择班级");
            return;
        }
        LiveDataExtKt.set(getDataLoading(), true);
        if (beginTime > endTime) {
            endTime += 86400000;
        }
        final long j = endTime;
        ControlRepository controlRepository = this.controlRepository;
        ControlEntity.CurfewBean curfewBeanObtain = ControlEntity.CurfewBean.obtain(this.curfewBean);
        curfewBeanObtain.setBeginTime(DateUtil.transTimeZoneTo8(beginTime));
        curfewBeanObtain.setEndTime(DateUtil.transTimeZoneTo8(j));
        Unit unit = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(curfewBeanObtain, "obtain(curfewBean).apply…TimeMillis)\n            }");
        controlRepository.modifyCurfewTime(classEntity, curfewBeanObtain).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
            @Override
            public void onComplete() {
                super.onComplete();
                LiveDataExtKt.set(ControlViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlViewModel.this.getShowMessage(), "修改夜禁时间失败:\n" + e.getMessage());
                ControlViewModel.this.reqCurfews();
            }

            @Override
            public void onNext(LResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                if (result.isSuccessful()) {
                    ControlEntity.CurfewBean curfewBean = (ControlEntity.CurfewBean) JsonUtil.parseJson(result.getResponseBody(), ControlEntity.CurfewBean.class);
                    if (curfewBean != null) {
                        ControlViewModel.this.getCurfewBean().copy(curfewBean);
                    }
                    ControlViewModel.this.updateCurfewTimeStr(beginTime, j);
                    return;
                }
                LiveDataExtKt.set(ControlViewModel.this.getShowMessage(), "修改夜禁时间失败:\n" + result.getResponseBody() + '(' + result.getCode() + ')');
                ControlViewModel.this.reqCurfews();
            }
        });
    }

    public final void periodStatusChanged() {
        ControlEntity.AuthBean value = this.controlAuthData.getValue();
        if (!(value != null && value.isSwitchable())) {
            toastMessage("暂无此权限");
            return;
        }
        if (isLoading()) {
            return;
        }
        Boolean bool = (Boolean) LiveDataExtKt.get(this.periodIsOpen);
        final boolean z = !(bool != null ? bool.booleanValue() : false);
        BuryDetail.onClick(z ? "10143" : "10142");
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(this.selectedClassData);
        if (classEntity != null) {
            LiveDataExtKt.set(getDataLoading(), true);
            ControlRepository controlRepository = this.controlRepository;
            ControlEntity.ForbiddenSwitch forbiddenSwitchObtain = ControlEntity.ForbiddenSwitch.obtain(this.forbiddenSwitch);
            forbiddenSwitchObtain.setSwitchType(1);
            forbiddenSwitchObtain.setStatus(z ? 1 : 2);
            Unit unit = Unit.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(forbiddenSwitchObtain, "obtain(forbiddenSwitch).…OSE\n                    }");
            controlRepository.updateForbidSwitches(classEntity, forbiddenSwitchObtain, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    super.onError(errorCode, errorMsg);
                    LiveDataExtKt.set(this.this$0.getPeriodIsOpen(), Boolean.valueOf(!z));
                    LiveDataExtKt.set(this.this$0.getShowMessage(), ZStringUtil.format("修改管控状态失败: \n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
                    LiveDataExtKt.set(this.this$0.getDataLoading(), false);
                    this.this$0.reqForbidSwitches();
                }

                @Override
                public void onNext(String result) {
                    this.this$0.getForbiddenSwitch().copy((ControlEntity.ForbiddenSwitch) JsonUtil.parseJson(result, ControlEntity.ForbiddenSwitch.class));
                    LiveDataExtKt.set(this.this$0.getPeriodIsOpen(), Boolean.valueOf(this.this$0.getForbiddenSwitch().isOpen()));
                    if (z) {
                        this.this$0.reqControlApp();
                    } else {
                        LiveDataExtKt.set(this.this$0.getDataLoading(), false);
                    }
                }
            });
        }
    }

    public final void reqControlApp() {
        LiveDataExtKt.set(getDataLoading(), true);
        this.controlRepository.reqControlApps(new ZCallback<String>() {
            @Override
            public void onCompleted() {
                LiveDataExtKt.set(ControlViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(ControlViewModel.this.getShowMessage(), ZStringUtil.format("获取长期管控应用列表失败:\n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
            }

            @Override
            public void onNext(String result) {
                ControlViewModel.this.updateControlApps(JsonUtil.parseJsonToList(result, new TypeToken<List<? extends ControlEntity.ControlAppBean>>() {
                }.getType()));
            }
        });
    }

    public final void reqControlPolicy() {
        if (Intrinsics.areEqual(LiveDataExtKt.get(getDataLoading()), (Object) true)) {
            return;
        }
        ControlEntity.AuthBean value = this.controlAuthData.getValue();
        if (value != null && value.isEditable()) {
            LiveDataExtKt.set(getDataLoading(), true);
            this.controlRepository.reqControlPolicy().subscribe(new MyObserver<ControlPolicy>() {
                {
                    super(null, 1, null);
                }

                @Override
                public void onComplete() {
                    super.onComplete();
                    LiveDataExtKt.set(ControlViewModel.this.getDataLoading(), false);
                }

                @Override
                public void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    MutableLiveData<ControlPolicy.CurfewTimeRange> curfewTimeRange = ControlViewModel.this.getCurfewTimeRange();
                    ControlPolicy.CurfewTimeRange curfewTimeRangeObtainDefault = (ControlPolicy.CurfewTimeRange) LiveDataExtKt.get(ControlViewModel.this.getCurfewTimeRange());
                    if (curfewTimeRangeObtainDefault == null) {
                        curfewTimeRangeObtainDefault = ControlPolicy.CurfewTimeRange.obtainDefault();
                    }
                    LiveDataExtKt.set(curfewTimeRange, curfewTimeRangeObtainDefault);
                    LiveDataExtKt.set(ControlViewModel.this.getDataLoading(), false);
                }

                @Override
                public void onNext(ControlPolicy result) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(result, "result");
                    super.onNext((AnonymousClass1) result);
                    ControlPolicy.CurfewTimeRange curfew = result.getCurfew();
                    if (curfew != null) {
                        LiveDataExtKt.set(ControlViewModel.this.getCurfewTimeRange(), curfew);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        MutableLiveData<ControlPolicy.CurfewTimeRange> curfewTimeRange = ControlViewModel.this.getCurfewTimeRange();
                        ControlPolicy.CurfewTimeRange curfewTimeRangeObtainDefault = (ControlPolicy.CurfewTimeRange) LiveDataExtKt.get(ControlViewModel.this.getCurfewTimeRange());
                        if (curfewTimeRangeObtainDefault == null) {
                            curfewTimeRangeObtainDefault = ControlPolicy.CurfewTimeRange.obtainDefault();
                        }
                        LiveDataExtKt.set(curfewTimeRange, curfewTimeRangeObtainDefault);
                    }
                }
            });
        }
    }

    public final void reqForbidSwitches() {
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(this.selectedClassData);
        if (classEntity != null) {
            LiveDataExtKt.set(getDataLoading(), true);
            this.controlRepository.reqForbidSwitches(classEntity.getClassId(), 1, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                    LiveDataExtKt.set(this.this$0.getDataLoading(), false);
                }

                @Override
                public void onNext(String result) {
                    ControlEntity.ForbiddenSwitch forbiddenSwitch = (ControlEntity.ForbiddenSwitch) JsonUtil.parseJson(result, ControlEntity.ForbiddenSwitch.class);
                    if (forbiddenSwitch != null) {
                        ControlViewModel controlViewModel = this.this$0;
                        if (forbiddenSwitch.isPeriod()) {
                            controlViewModel.getForbiddenSwitch().copy(forbiddenSwitch);
                            LiveDataExtKt.set(controlViewModel.getPeriodIsOpen(), Boolean.valueOf(forbiddenSwitch.isOpen()));
                        }
                    }
                }
            });
        }
    }

    public final void setCurfewTimeRange(MutableLiveData<ControlPolicy.CurfewTimeRange> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.curfewTimeRange = mutableLiveData;
    }

    public final void setEffectControlSettingName(List<? extends ControlModeEntity> settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        for (ControlModeEntity controlModeEntity : settings) {
            if (controlModeEntity.isUsing()) {
                LiveDataExtKt.set(this.controlModelNameData, controlModeEntity.getName());
                return;
            }
        }
        LiveDataExtKt.set(this.controlModelNameData, null);
    }

    public final void setUnusualStatusData(MutableLiveData<UnusualStatusFragment.UnusualStatus> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.unusualStatusData = mutableLiveData;
    }

    public final void trySelectClass(boolean force) {
        Object next;
        if (this.classList.isEmpty()) {
            LiveDataExtKt.set(getShowMessage(), "没有可选择的班级");
            return;
        }
        if (force) {
            chooseClasses();
            return;
        }
        if (this.classList.size() == 1) {
            ClassEntity classEntity = this.classList.get(0);
            Intrinsics.checkNotNullExpressionValue(classEntity, "classList[0]");
            updateSelectedClass(classEntity);
            return;
        }
        long latelySelectedClass = ControlSharedPreferences.INSTANCE.getLatelySelectedClass();
        Iterator<T> it = this.classList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ClassEntity) next).getClassId() == latelySelectedClass) {
                    break;
                }
            }
        }
        ClassEntity classEntity2 = (ClassEntity) next;
        if (classEntity2 != null) {
            updateSelectedClass(classEntity2);
        } else {
            chooseClasses();
        }
    }

    public final void updateSelectedClass(ClassEntity selectClass) {
        Intrinsics.checkNotNullParameter(selectClass, "selectClass");
        ClassEntity classEntity = (ClassEntity) LiveDataExtKt.get(this.selectedClassData);
        boolean z = false;
        if (classEntity != null && classEntity.getClassId() == selectClass.getClassId()) {
            z = true;
        }
        if (z) {
            return;
        }
        MyLog.i("[Lc]::Control", "selected " + selectClass.getClassName());
        ControlSharedPreferences.INSTANCE.saveLatelySelectedClass(selectClass.getClassId());
        LiveDataExtKt.set(this.selectedClassData, selectClass);
        loadControlSetting(selectClass);
        loadControlModelList(selectClass.getClassId());
    }
}
