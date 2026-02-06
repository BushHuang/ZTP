package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import android.util.SparseArray;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.common.data.entity.PersonAppDetailBean;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.event.ChangePersonControlStateEvent;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0(J\u0018\u0010-\u001a\u00020\u00062\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010(H\u0002J\u0006\u00100\u001a\u000201J\u001f\u00102\u001a\u0002012\u0006\u00103\u001a\u00020/2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u00105J\b\u00106\u001a\u000201H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000fR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010$\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/PersonAppControlViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appName", "", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "changePersonControlState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "getChangePersonControlState", "()Landroidx/lifecycle/MutableLiveData;", "className", "getClassName", "setClassName", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "detailInfo", "Lcom/xuehai/launcher/common/data/entity/PersonAppDetailBean;", "getDetailInfo", "packageName", "getPackageName", "setPackageName", "title", "getTitle", "userId", "", "getUserId", "()Ljava/lang/Long;", "setUserId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "userName", "getUserName", "setUserName", "weekStrList", "", "dealConfigData", "", "configs", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Configs;", "getWeekStr", "days", "", "initData", "", "requestChangePersonControlState", "forceAll", "disableDuration", "(ILjava/lang/Long;)V", "requestPageInfo", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonAppControlViewModel extends AbsAndroidViewModel {
    private String appName;
    private final MutableLiveData<PersonControlStateEnum> changePersonControlState;
    private String className;
    private final ControlRepository controlRepository;
    private final MutableLiveData<PersonAppDetailBean> detailInfo;
    private String packageName;
    private final MutableLiveData<String> title;
    private Long userId;
    private String userName;
    private final List<String> weekStrList;

    public PersonAppControlViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.weekStrList = CollectionsKt.mutableListOf("", "周一", "周二", "周三", "周四", "周五", "周六", "周日");
        this.title = new MutableLiveData<>();
        this.detailInfo = new MutableLiveData<>();
        this.changePersonControlState = new MutableLiveData<>();
    }

    private final String getWeekStr(List<Integer> days) {
        StringBuilder sb = new StringBuilder();
        List<Integer> list = days;
        if (!(list == null || list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray = new SparseArray();
            int size = days.size() - 1;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (Object obj : days) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                if (i == 0) {
                    arrayList.add(Integer.valueOf(iIntValue));
                } else if (iIntValue - i3 == 1) {
                    arrayList.add(Integer.valueOf(iIntValue));
                    if (i == size) {
                        sparseArray.put(i2, arrayList);
                    }
                } else {
                    sparseArray.put(i2, arrayList);
                    i2++;
                    arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(iIntValue));
                    sparseArray.put(i2, arrayList);
                }
                i3 = iIntValue;
                i = i4;
            }
            if (days.size() == 1) {
                sparseArray.put(i2, arrayList);
            }
            int size2 = sparseArray.size();
            for (int i5 = 0; i5 < size2; i5++) {
                int iKeyAt = sparseArray.keyAt(i5);
                ArrayList arrayList2 = (ArrayList) sparseArray.valueAt(i5);
                if (arrayList2.size() > 1) {
                    Object obj2 = arrayList2.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj2, "value[0]");
                    int iIntValue2 = ((Number) obj2).intValue();
                    Object obj3 = arrayList2.get(CollectionsKt.getLastIndex(arrayList2));
                    Intrinsics.checkNotNullExpressionValue(obj3, "value[value.lastIndex]");
                    int iIntValue3 = ((Number) obj3).intValue();
                    if (arrayList2.size() == 2) {
                        sb.append(this.weekStrList.get(iIntValue2));
                        sb.append("、");
                        sb.append(this.weekStrList.get(iIntValue3));
                    } else {
                        sb.append(this.weekStrList.get(iIntValue2));
                        sb.append("至");
                        sb.append(this.weekStrList.get(iIntValue3));
                    }
                } else if (!arrayList2.isEmpty()) {
                    List<String> list2 = this.weekStrList;
                    Object obj4 = arrayList2.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj4, "value[0]");
                    sb.append(list2.get(((Number) obj4).intValue()));
                }
                if (iKeyAt != i2) {
                    sb.append("、");
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "str.toString()");
        return string;
    }

    public static void requestChangePersonControlState$default(PersonAppControlViewModel personAppControlViewModel, int i, Long l, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            l = 0L;
        }
        personAppControlViewModel.requestChangePersonControlState(i, l);
    }

    private static final void m873requestChangePersonControlState$lambda5(PersonAppControlViewModel personAppControlViewModel) {
        Intrinsics.checkNotNullParameter(personAppControlViewModel, "this$0");
        AbsViewModel.hideProgress$default(personAppControlViewModel, 0L, 1, null);
    }

    private final void requestPageInfo() {
        showProgress("加载数据");
        ControlRepository controlRepository = this.controlRepository;
        Long l = this.userId;
        long jLongValue = l != null ? l.longValue() : 0L;
        String str = this.packageName;
        if (str == null) {
            str = "";
        }
        ControlRepository.requestPersonAppControlDetail$default(controlRepository, jLongValue, str, false, 4, null).doFinally(new Action() {
            @Override
            public final void run() {
                PersonAppControlViewModel.m874requestPageInfo$lambda0(this.f$0);
            }
        }).subscribe(new MyObserver<PersonAppDetailBean>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(PersonAppControlViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(PersonAppDetailBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(PersonAppControlViewModel.this.getDetailInfo(), result);
            }
        });
    }

    private static final void m874requestPageInfo$lambda0(PersonAppControlViewModel personAppControlViewModel) {
        Intrinsics.checkNotNullParameter(personAppControlViewModel, "this$0");
        AbsViewModel.hideProgress$default(personAppControlViewModel, 0L, 1, null);
    }

    public final boolean dealConfigData(List<AppDetailBean.Configs> configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        Iterator<T> it = configs.iterator();
        int size = 0;
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            AppDetailBean.Configs configs2 = (AppDetailBean.Configs) it.next();
            List<AppDetailBean.Periods> periods = configs2.getPeriods();
            List<Integer> days = configs2.getDays();
            size += days != null ? days.size() : 0;
            List<AppDetailBean.Periods> list = periods;
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            if (!z) {
                StringBuilder sb = new StringBuilder("每日管控时段: ");
                Intrinsics.checkNotNullExpressionValue(periods, "periods");
                int lastIndex = CollectionsKt.getLastIndex(periods);
                int i = 0;
                for (Object obj : periods) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    AppDetailBean.Periods periods2 = (AppDetailBean.Periods) obj;
                    long start = periods2.getStart();
                    long end = periods2.getEnd();
                    sb.append(DateTimeUtils.INSTANCE.getStrFromMin(start));
                    sb.append("-");
                    sb.append(DateTimeUtils.INSTANCE.getStrFromMin(end));
                    if (i != lastIndex) {
                        sb.append("、");
                    }
                    i = i2;
                }
                configs2.setForbidText(sb.toString());
            }
            List<Integer> days2 = configs2.getDays();
            Intrinsics.checkNotNullExpressionValue(days2, "selectDays");
            CollectionsKt.sort(days2);
            configs2.setWeekText(getWeekStr(days2));
        }
        return size >= 7;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final MutableLiveData<PersonControlStateEnum> getChangePersonControlState() {
        return this.changePersonControlState;
    }

    public final String getClassName() {
        return this.className;
    }

    public final MutableLiveData<PersonAppDetailBean> getDetailInfo() {
        return this.detailInfo;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final MutableLiveData<String> getTitle() {
        return this.title;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final void initData() {
        LiveDataExtKt.set(this.title, this.className + " | " + this.userName);
        requestPageInfo();
    }

    public final void requestChangePersonControlState(final int forceAll, final Long disableDuration) {
        showProgress("请求中");
        ControlRepository controlRepository = this.controlRepository;
        Long l = this.userId;
        long jLongValue = l != null ? l.longValue() : 0L;
        String str = this.packageName;
        if (str == null) {
            str = "";
        }
        controlRepository.requestChangePersonControlState(jLongValue, str, forceAll, disableDuration).doFinally(new Action() {
            @Override
            public final void run() {
                PersonAppControlViewModel.m873requestChangePersonControlState$lambda5(this.f$0);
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
                super.onNext((AnonymousClass2) Boolean.valueOf(result));
                if (PersonControlStateEnum.INSTANCE.getCloseTemporaryTime(Integer.valueOf(forceAll), disableDuration, 0L, false) > 0) {
                    LiveDataExtKt.set(this.getChangePersonControlState(), PersonControlStateEnum.PERSON_CLOSE_TEMPORARY);
                } else {
                    LiveDataExtKt.set(this.getChangePersonControlState(), PersonControlStateEnum.INSTANCE.getEnumByCode(Integer.valueOf(forceAll)));
                }
                EventBus.getDefault().post(new ChangePersonControlStateEvent());
                this.requestPageInfo();
            }
        });
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }
}
