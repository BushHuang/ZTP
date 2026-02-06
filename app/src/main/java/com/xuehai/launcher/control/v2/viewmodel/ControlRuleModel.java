package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.data.TimeAreaBean;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001bJ\u0010\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0014H\u0002J\u0010\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010\u0010J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0'H\u0002J\u0016\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0014J&\u0010(\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u0010JD\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u00102\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010'2\b\u00103\u001a\u0004\u0018\u00010\u0010H\u0002J>\u00104\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00102\u0006\u00105\u001a\u00020\u001d2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010'2\u0006\u00103\u001a\u00020\u0010J\u0018\u00106\u001a\u00020 2\u000e\u00107\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\tH\u0002J\u001c\u00109\u001a\b\u0012\u0004\u0012\u0002080\t2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/ControlRuleModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "defaultTimeArea", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/control/v2/data/TimeAreaBean;", "getDefaultTimeArea", "()Landroidx/lifecycle/MutableLiveData;", "setDefaultTimeArea", "(Landroidx/lifecycle/MutableLiveData;)V", "editRuleResult", "", "getEditRuleResult", "setEditRuleResult", "mClassId", "", "getMClassId", "()Ljava/lang/Long;", "setMClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "maxSize", "", "checkRecyclerData", "", "size", "deleteRule", "", "configIds", "formatDataStr", "time", "getDefaultRuleJson", "periodJson", "getEveryWeekDays", "", "getTimeBean", "startTimeMillis", "endTimeMillis", "startMin", "overMin", "startStr", "overStr", "realRequest", "isDel", "timeAreaBeans", "curSelectDays", "packageName", "saveEditRule", "isSelectSelf", "transToTimeAreaBean", "list", "Lcom/xuehai/launcher/common/data/entity/AppDetailBean$Periods;", "transformArea", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlRuleModel extends AbsAndroidViewModel {
    private final ControlRepository controlRepository;
    private MutableLiveData<List<TimeAreaBean>> defaultTimeArea;
    private MutableLiveData<String> editRuleResult;
    private Long mClassId;
    private final int maxSize;

    public ControlRuleModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.maxSize = Integer.MAX_VALUE;
        this.editRuleResult = new MutableLiveData<>();
        this.defaultTimeArea = new MutableLiveData<>();
    }

    private final String formatDataStr(long time) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Long.valueOf(time)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    private final Set<Integer> getEveryWeekDays() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 1; i < 8; i++) {
            linkedHashSet.add(Integer.valueOf(i));
        }
        return linkedHashSet;
    }

    private final void realRequest(boolean isDel, String configIds, List<TimeAreaBean> timeAreaBeans, Set<Integer> curSelectDays, String packageName) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (isDel) {
            if (configIds == null) {
                configIds = "";
            }
            linkedHashMap.put("configId", configIds);
            linkedHashMap.put("operator", Long.valueOf(SessionData.getUserId()));
            str = "DELETE";
        } else {
            String str2 = configIds;
            if (str2 == null || StringsKt.isBlank(str2)) {
                Long l = this.mClassId;
                linkedHashMap.put("classId", Long.valueOf(l != null ? l.longValue() : 0L));
                if (packageName == null) {
                    packageName = "";
                }
                linkedHashMap.put("packageName", packageName);
                if (curSelectDays == null) {
                    curSelectDays = new LinkedHashSet();
                }
                linkedHashMap.put("days", curSelectDays);
                linkedHashMap.put("operator", Long.valueOf(SessionData.getUserId()));
                if (timeAreaBeans == null) {
                    timeAreaBeans = new ArrayList();
                }
                linkedHashMap.put("periods", transformArea(timeAreaBeans));
                str = "POST";
            } else {
                linkedHashMap.put("configId", configIds);
                if (curSelectDays == null) {
                    curSelectDays = new LinkedHashSet();
                }
                linkedHashMap.put("days", curSelectDays);
                linkedHashMap.put("operator", Long.valueOf(SessionData.getUserId()));
                if (timeAreaBeans == null) {
                    timeAreaBeans = new ArrayList();
                }
                linkedHashMap.put("periods", transformArea(timeAreaBeans));
                str = "PUT";
            }
        }
        showProgress("请等待");
        this.controlRepository.requestAppControlRule(str, linkedHashMap).doFinally(new Action() {
            @Override
            public final void run() {
                ControlRuleModel.m863realRequest$lambda1(this.f$0);
            }
        }).subscribe(new MyObserver<Boolean>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlRuleModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass2) Boolean.valueOf(result));
                LiveDataExtKt.action(ControlRuleModel.this.getEditRuleResult());
            }
        });
    }

    private static final void m863realRequest$lambda1(ControlRuleModel controlRuleModel) {
        Intrinsics.checkNotNullParameter(controlRuleModel, "this$0");
        AbsViewModel.hideProgress$default(controlRuleModel, 0L, 1, null);
    }

    private final void transToTimeAreaBean(List<AppDetailBean.Periods> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (AppDetailBean.Periods periods : list) {
                long start = periods.getStart();
                long end = periods.getEnd();
                arrayList.add(getTimeBean(start, end, DateTimeUtils.INSTANCE.getStrFromMin(start), DateTimeUtils.INSTANCE.getStrFromMin(end)));
            }
        }
        this.defaultTimeArea.setValue(arrayList);
    }

    private final List<AppDetailBean.Periods> transformArea(List<TimeAreaBean> timeAreaBeans) {
        ArrayList arrayList = new ArrayList();
        for (TimeAreaBean timeAreaBean : timeAreaBeans) {
            AppDetailBean.Periods periods = new AppDetailBean.Periods();
            periods.setStart(timeAreaBean.getStartMin());
            periods.setEnd(timeAreaBean.getOverMin());
            arrayList.add(periods);
        }
        return arrayList;
    }

    public final boolean checkRecyclerData(int size) {
        return size >= this.maxSize;
    }

    public final void deleteRule(String configIds) {
        realRequest(true, configIds, null, null, null);
    }

    public final void getDefaultRuleJson(String periodJson) {
        String str = periodJson;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            transToTimeAreaBean((List) new Gson().fromJson(periodJson, new TypeToken<List<AppDetailBean.Periods>>() {
            }.getType()));
        } catch (Exception e) {
            e.printStackTrace();
            this.defaultTimeArea.setValue(new ArrayList());
        }
    }

    public final MutableLiveData<List<TimeAreaBean>> getDefaultTimeArea() {
        return this.defaultTimeArea;
    }

    public final MutableLiveData<String> getEditRuleResult() {
        return this.editRuleResult;
    }

    public final Long getMClassId() {
        return this.mClassId;
    }

    public final TimeAreaBean getTimeBean(long startTimeMillis, long endTimeMillis) {
        long jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis());
        long j = (startTimeMillis - jFloorToDayStart) / 60000;
        long j2 = (endTimeMillis - jFloorToDayStart) / 60000;
        StringBuilder sb = new StringBuilder();
        long j3 = 60;
        sb.append(formatDataStr(j / j3));
        sb.append(':');
        sb.append(formatDataStr(j % j3));
        return new TimeAreaBean(j, j2, sb.toString(), formatDataStr(j2 / j3) + ':' + formatDataStr(j2 % j3));
    }

    public final TimeAreaBean getTimeBean(long startMin, long overMin, String startStr, String overStr) {
        Intrinsics.checkNotNullParameter(startStr, "startStr");
        Intrinsics.checkNotNullParameter(overStr, "overStr");
        return new TimeAreaBean(startMin, overMin, startStr, overStr);
    }

    public final void saveEditRule(String configIds, boolean isSelectSelf, List<TimeAreaBean> timeAreaBeans, Set<Integer> curSelectDays, String packageName) {
        Intrinsics.checkNotNullParameter(timeAreaBeans, "timeAreaBeans");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!isSelectSelf) {
            curSelectDays = getEveryWeekDays();
        }
        realRequest(false, configIds, timeAreaBeans, curSelectDays, packageName);
    }

    public final void setDefaultTimeArea(MutableLiveData<List<TimeAreaBean>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.defaultTimeArea = mutableLiveData;
    }

    public final void setEditRuleResult(MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.editRuleResult = mutableLiveData;
    }

    public final void setMClassId(Long l) {
        this.mClassId = l;
    }
}
