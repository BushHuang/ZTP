package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import android.util.SparseArray;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.common.data.entity.ControlSwitchResponse;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.ControlSwitchRequest;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010J$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010J\u001e\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u001b\u001a\u00020\u00112\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0010J\u0018\u0010\u001e\u001a\u00020\u00112\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0010H\u0002J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0011J-\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010(J&\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180+H\u0002R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/AppDetailViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appDetailInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean;", "getAppDetailInfo", "()Landroidx/lifecycle/MutableLiveData;", "changeStatusResponse", "Lcom/xuehai/launcher/common/data/entity/ControlSwitchResponse;", "getChangeStatusResponse", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "weekStrList", "", "", "dealConfigData", "", "configs", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Configs;", "getDisableDays", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getHasCheckDays", "getPeriodJson", "periods", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Periods;", "getWeekStr", "days", "loadAppDetailInfo", "", "classId", "", "packageName", "requestChangeControlSwitchState", "status", "disableUntil", "(JLjava/lang/String;ILjava/lang/Long;)V", "transSetToArrayList", "datas", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppDetailViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<AppDetailBean> appDetailInfo;
    private final MutableLiveData<ControlSwitchResponse> changeStatusResponse;
    private final ControlRepository controlRepository;
    private final List<String> weekStrList;

    public AppDetailViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.weekStrList = CollectionsKt.mutableListOf("", "周一", "周二", "周三", "周四", "周五", "周六", "周日");
        this.appDetailInfo = new MutableLiveData<>();
        this.changeStatusResponse = new MutableLiveData<>();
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

    private static final void m860requestChangeControlSwitchState$lambda9(AppDetailViewModel appDetailViewModel) {
        Intrinsics.checkNotNullParameter(appDetailViewModel, "this$0");
        AbsViewModel.hideProgress$default(appDetailViewModel, 0L, 1, null);
    }

    private final ArrayList<Integer> transSetToArrayList(Set<Integer> datas) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.addAll(datas);
        return arrayList;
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
            List<AppDetailBean.Periods> mergedPeriods = configs2.getMergedPeriods();
            List<Integer> days = configs2.getDays();
            size += days != null ? days.size() : 0;
            List<AppDetailBean.Periods> list = mergedPeriods;
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            if (!z) {
                StringBuilder sb = new StringBuilder("每日管控时段: ");
                Intrinsics.checkNotNullExpressionValue(mergedPeriods, "periods");
                int lastIndex = CollectionsKt.getLastIndex(mergedPeriods);
                int i = 0;
                for (Object obj : mergedPeriods) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    AppDetailBean.Periods periods = (AppDetailBean.Periods) obj;
                    long start = periods.getStart();
                    long end = periods.getEnd();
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

    public final MutableLiveData<AppDetailBean> getAppDetailInfo() {
        return this.appDetailInfo;
    }

    public final MutableLiveData<ControlSwitchResponse> getChangeStatusResponse() {
        return this.changeStatusResponse;
    }

    public final ArrayList<Integer> getDisableDays(List<AppDetailBean.Configs> configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = configs.iterator();
        while (it.hasNext()) {
            List<Integer> days = ((AppDetailBean.Configs) it.next()).getDays();
            if (days != null) {
                Intrinsics.checkNotNullExpressionValue(days, "days");
                linkedHashSet.addAll(days);
            }
        }
        return transSetToArrayList(linkedHashSet);
    }

    public final ArrayList<Integer> getHasCheckDays(AppDetailBean.Configs configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Integer> days = configs.getDays();
        Intrinsics.checkNotNullExpressionValue(days, "it");
        linkedHashSet.addAll(days);
        return transSetToArrayList(linkedHashSet);
    }

    public final String getPeriodJson(List<AppDetailBean.Periods> periods) {
        if (periods == null) {
            return "";
        }
        String json = new Gson().toJson(periods);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(periods)");
        return json;
    }

    public final void loadAppDetailInfo(long classId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.controlRepository.getAppDetailsControlInfo(Long.valueOf(classId), packageName).subscribe(new MyObserver<AppDetailBean>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(AppDetailViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(AppDetailBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                LiveDataExtKt.set(AppDetailViewModel.this.getAppDetailInfo(), result);
            }
        });
    }

    public final void requestChangeControlSwitchState(long classId, String packageName, int status, Long disableUntil) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        showProgress("请求数据中");
        ControlSwitchRequest controlSwitchRequest = new ControlSwitchRequest();
        controlSwitchRequest.setPackageName(packageName);
        controlSwitchRequest.setStatus(Integer.valueOf(status));
        controlSwitchRequest.setDisableDuration(disableUntil);
        controlSwitchRequest.setClassId(Long.valueOf(classId));
        controlSwitchRequest.setOperator(Long.valueOf(SessionData.getUserId()));
        this.controlRepository.changeAppControlStatusByPageName(controlSwitchRequest).doFinally(new Action() {
            @Override
            public final void run() {
                AppDetailViewModel.m860requestChangeControlSwitchState$lambda9(this.f$0);
            }
        }).subscribe(new MyObserver<ControlSwitchResponse>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(AppDetailViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(ControlSwitchResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(AppDetailViewModel.this.getChangeStatusResponse(), result);
            }
        });
    }
}
