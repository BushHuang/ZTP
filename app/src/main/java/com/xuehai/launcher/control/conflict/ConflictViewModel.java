package com.xuehai.launcher.control.conflict;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.ControlDetailEntity;
import com.xuehai.launcher.common.data.entity.EntryImpl;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.common.model.ClassModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.UnusualStatusFragment;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.service.date.DateUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 c2\u00020\u0001:\u0001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010B\u001a\u00020C2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0006\u0010E\u001a\u00020CJ\u0006\u0010F\u001a\u00020CJ.\u0010G\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u000e0\u001a2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J\u000e\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u00020\u0007J$\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010L\u001a\u00020\u000fH\u0002J$\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010N\u001a\u00020\u0012H\u0002J$\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010L\u001a\u00020\u000fH\u0002J$\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010N\u001a\u00020\u0012H\u0002J\u000e\u0010Q\u001a\u00020C2\u0006\u0010J\u001a\u00020\u0007J\u0010\u0010R\u001a\u00020C2\b\b\u0002\u0010S\u001a\u00020\u000fJ(\u0010\u001c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u000e0\u001a2\u0006\u0010T\u001a\u00020\u0007H\u0002J\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010T\u001a\u00020\u0007H\u0002J\u0010\u0010V\u001a\u00020C2\u0006\u0010W\u001a\u000208H\u0002J\u0006\u0010X\u001a\u00020CJ\u0006\u0010Y\u001a\u00020CJ\u0016\u0010Z\u001a\u00020C2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0\u001aH\u0002J\u0016\u0010]\u001a\u00020C2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020#0\u001aH\u0002J\u0012\u0010_\u001a\u00020C2\b\u0010`\u001a\u0004\u0018\u00010aH\u0002J\u0006\u0010b\u001a\u00020CR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR)\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\tR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0019\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u000e0\u001a0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001a0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001a0\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR,\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\t\"\u0004\b*\u0010\u000bR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\tR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\tR\u001e\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u000f00j\b\u0012\u0004\u0012\u00020\u000f`1X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\tR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\tR\u001d\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\tR\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00109\u001a\b\u0012\u0004\u0012\u0002050\r¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0014\"\u0004\b>\u0010\u0016R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\t¨\u0006d"}, d2 = {"Lcom/xuehai/launcher/control/conflict/ConflictViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "allControlClickable", "Landroidx/lifecycle/MutableLiveData;", "", "getAllControlClickable", "()Landroidx/lifecycle/MutableLiveData;", "setAllControlClickable", "(Landroidx/lifecycle/MutableLiveData;)V", "applicationList", "", "", "", "getApplicationList", "classId", "", "getClassId", "()J", "setClassId", "(J)V", "classModel", "Lcom/xuehai/launcher/common/model/ClassModel;", "controlDetailList", "", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$FullPeriodsBean;", "getControlDetailList", "controlEffectList", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$AffectPeriodsBean;", "getControlEffectList", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "curfewDetailList", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$FullCurfewsBean;", "getCurfewDetailList", "currentChoicePackageName", "getCurrentChoicePackageName", "setCurrentChoicePackageName", "effectControlClickable", "getEffectControlClickable", "setEffectControlClickable", "effectCurfewTime", "getEffectCurfewTime", "forceAllData", "getForceAllData", "forceAppList", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "isShowAllControlDetail", "isShowAllEffectControl", "showStuInfoList", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "getShowStuInfoList", "stuControlDetail", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity;", "stuInfos", "getStuInfos", "()Ljava/util/List;", "studentId", "getStudentId", "setStudentId", "unusualStatus", "Lcom/xuehai/launcher/common/widget/UnusualStatusFragment$UnusualStatus;", "getUnusualStatus", "changeApp", "", "appInfo", "changeDetailControl", "changeEffectControl", "classifyControlDetail", "list", "filterControlDetail", "isShow", "filterDetailByPackageName", "packageName", "filterDetailByTimeSection", "time", "filterEffectByPackageName", "filterEffectByTimeSection", "filterEffectControl", "filterStudentInfo", "filter", "switch", "getEffectControlList", "refreshPages", "result", "reqStuControlDetail", "reqStudentList", "setApplicationList", "fullPeriods", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$AppsBean;", "setCurfewList", "fullCurfews", "setEffectCurfew", "affectCurfew", "Lcom/xuehai/launcher/common/data/entity/ControlDetailEntity$AffectCurfewBean;", "toggleStudentForceControlStatus", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConflictViewModel extends AbsAndroidViewModel {

    public static final Companion INSTANCE = new Companion(null);
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm");
    private MutableLiveData<Boolean> allControlClickable;
    private final MutableLiveData<List<Map.Entry<String, String>>> applicationList;
    private long classId;
    private final ClassModel classModel;
    private final MutableLiveData<List<Map.Entry<String, List<ControlDetailEntity.FullPeriodsBean>>>> controlDetailList;
    private final MutableLiveData<List<ControlDetailEntity.AffectPeriodsBean>> controlEffectList;
    private final ControlRepository controlRepository;
    private final MutableLiveData<List<ControlDetailEntity.FullCurfewsBean>> curfewDetailList;
    private MutableLiveData<Map.Entry<String, String>> currentChoicePackageName;
    private MutableLiveData<Boolean> effectControlClickable;
    private final MutableLiveData<String> effectCurfewTime;
    private final MutableLiveData<Boolean> forceAllData;
    private final HashSet<String> forceAppList;
    private final MutableLiveData<Boolean> isShowAllControlDetail;
    private final MutableLiveData<Boolean> isShowAllEffectControl;
    private final MutableLiveData<List<StudentSimpleInfo>> showStuInfoList;
    private ControlDetailEntity stuControlDetail;
    private final List<StudentSimpleInfo> stuInfos;
    private long studentId;
    private final MutableLiveData<UnusualStatusFragment.UnusualStatus> unusualStatus;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/control/conflict/ConflictViewModel$Companion;", "", "()V", "dateFormat", "Ljava/text/SimpleDateFormat;", "getTimeRegion", "", "beginTime", "", "endTime", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final String getTimeRegion(long beginTime, long endTime) {
            String str = ConflictViewModel.dateFormat.format(new Date(beginTime));
            String str2 = ConflictViewModel.dateFormat.format(new Date(endTime));
            MyLog.d("测试", "beginTime=" + beginTime + ",endTime=" + endTime + ",begin=" + str + ",end=" + str2);
            return str + '-' + str2;
        }
    }

    public ConflictViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.classModel = ModelFactory.getClassModel();
        this.controlRepository = new ControlRepository();
        this.forceAllData = new MutableLiveData<>();
        this.forceAppList = new HashSet<>();
        this.stuInfos = new ArrayList();
        this.showStuInfoList = new MutableLiveData<>();
        this.curfewDetailList = new MutableLiveData<>();
        this.effectCurfewTime = new MutableLiveData<>();
        this.isShowAllControlDetail = new MutableLiveData<>();
        this.isShowAllEffectControl = new MutableLiveData<>();
        this.controlEffectList = new MutableLiveData<>();
        this.controlDetailList = new MutableLiveData<>();
        this.applicationList = new MutableLiveData<>();
        this.classId = -1L;
        this.studentId = -1L;
        this.currentChoicePackageName = new MutableLiveData<>();
        this.unusualStatus = new MutableLiveData<>();
        this.effectControlClickable = new MutableLiveData<>();
        this.allControlClickable = new MutableLiveData<>();
    }

    private final List<Map.Entry<String, List<ControlDetailEntity.FullPeriodsBean>>> classifyControlDetail(List<? extends ControlDetailEntity.FullPeriodsBean> list) {
        TreeMap treeMap = new TreeMap(new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return ConflictViewModel.m655classifyControlDetail$lambda7((String) obj, (String) obj2);
            }
        });
        for (ControlDetailEntity.FullPeriodsBean fullPeriodsBean : list) {
            List list2 = (List) treeMap.get(fullPeriodsBean.getClassName());
            if (list2 != null) {
                Boolean.valueOf(list2.add(fullPeriodsBean));
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(fullPeriodsBean);
                String className = fullPeriodsBean.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "it.className");
                treeMap.put(className, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            CollectionsKt.sortWith((List) entry.getValue(), new Comparator() {
                @Override
                public final int compare(Object obj, Object obj2) {
                    return ConflictViewModel.m654classifyControlDetail$lambda11$lambda10((ControlDetailEntity.FullPeriodsBean) obj, (ControlDetailEntity.FullPeriodsBean) obj2);
                }
            });
            arrayList2.add(new EntryImpl(entry.getKey(), entry.getValue()));
        }
        return arrayList2;
    }

    private static final int m654classifyControlDetail$lambda11$lambda10(ControlDetailEntity.FullPeriodsBean fullPeriodsBean, ControlDetailEntity.FullPeriodsBean fullPeriodsBean2) {
        return (int) (DateUtil.transTodayMillis(fullPeriodsBean.getBeginTime()) - DateUtil.transTodayMillis(fullPeriodsBean2.getBeginTime()));
    }

    private static final int m655classifyControlDetail$lambda7(String str, String str2) {
        return !Intrinsics.areEqual(str, str2) ? 1 : 0;
    }

    private final List<ControlDetailEntity.FullPeriodsBean> filterDetailByPackageName(List<? extends ControlDetailEntity.FullPeriodsBean> controlDetailList, String packageName) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : controlDetailList) {
            if (Intrinsics.areEqual(((ControlDetailEntity.FullPeriodsBean) obj).getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<ControlDetailEntity.FullPeriodsBean> filterDetailByTimeSection(List<? extends ControlDetailEntity.FullPeriodsBean> controlDetailList, long time) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : controlDetailList) {
            ControlDetailEntity.FullPeriodsBean fullPeriodsBean = (ControlDetailEntity.FullPeriodsBean) obj;
            if (time > DateUtil.transTodayMillis(fullPeriodsBean.getBeginTime()) && time < DateUtil.transTodayMillis(fullPeriodsBean.getEndTime())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<ControlDetailEntity.AffectPeriodsBean> filterEffectByPackageName(List<? extends ControlDetailEntity.AffectPeriodsBean> controlEffectList, String packageName) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : controlEffectList) {
            if (Intrinsics.areEqual(((ControlDetailEntity.AffectPeriodsBean) obj).getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<ControlDetailEntity.AffectPeriodsBean> filterEffectByTimeSection(List<? extends ControlDetailEntity.AffectPeriodsBean> controlEffectList, long time) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : controlEffectList) {
            ControlDetailEntity.AffectPeriodsBean affectPeriodsBean = (ControlDetailEntity.AffectPeriodsBean) obj;
            if (time > DateUtil.transTodayMillis(affectPeriodsBean.getBeginTime()) && time < DateUtil.transTodayMillis(affectPeriodsBean.getEndTime())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void filterStudentInfo$default(ConflictViewModel conflictViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        conflictViewModel.filterStudentInfo(str);
    }

    private final List<Map.Entry<String, List<ControlDetailEntity.FullPeriodsBean>>> getControlDetailList(boolean z) {
        String str;
        List<ControlDetailEntity.FullPeriodsBean> fullPeriods;
        Map.Entry entry = (Map.Entry) LiveDataExtKt.get(this.currentChoicePackageName);
        if (entry == null || (str = (String) entry.getKey()) == null) {
            return new ArrayList();
        }
        ControlDetailEntity controlDetailEntity = this.stuControlDetail;
        if (controlDetailEntity == null || (fullPeriods = controlDetailEntity.getFullPeriods()) == null) {
            return new ArrayList();
        }
        List<ControlDetailEntity.FullPeriodsBean> listFilterDetailByPackageName = filterDetailByPackageName(fullPeriods, str);
        LiveDataExtKt.set(this.allControlClickable, Boolean.valueOf(!fullPeriods.isEmpty()));
        if (!z) {
            listFilterDetailByPackageName = filterDetailByTimeSection(listFilterDetailByPackageName, System.currentTimeMillis());
        }
        return classifyControlDetail(listFilterDetailByPackageName);
    }

    private final List<ControlDetailEntity.AffectPeriodsBean> getEffectControlList(boolean z) {
        String str;
        List<? extends ControlDetailEntity.AffectPeriodsBean> affectPeriods;
        Map.Entry entry = (Map.Entry) LiveDataExtKt.get(this.currentChoicePackageName);
        if (entry == null || (str = (String) entry.getKey()) == null) {
            return new ArrayList();
        }
        ControlDetailEntity controlDetailEntity = this.stuControlDetail;
        if (controlDetailEntity == null || (affectPeriods = controlDetailEntity.getAffectPeriods()) == null) {
            return new ArrayList();
        }
        List<ControlDetailEntity.AffectPeriodsBean> listFilterEffectByPackageName = filterEffectByPackageName(affectPeriods, str);
        LiveDataExtKt.set(this.effectControlClickable, Boolean.valueOf(!affectPeriods.isEmpty()));
        List<ControlDetailEntity.AffectPeriodsBean> listSortedWith = CollectionsKt.sortedWith(listFilterEffectByPackageName, new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return ConflictViewModel.m656getEffectControlList$lambda4$lambda3$lambda2((ControlDetailEntity.AffectPeriodsBean) obj, (ControlDetailEntity.AffectPeriodsBean) obj2);
            }
        });
        return z ? listSortedWith : filterEffectByTimeSection(listSortedWith, System.currentTimeMillis());
    }

    private static final int m656getEffectControlList$lambda4$lambda3$lambda2(ControlDetailEntity.AffectPeriodsBean affectPeriodsBean, ControlDetailEntity.AffectPeriodsBean affectPeriodsBean2) {
        return (int) (DateUtil.transTodayMillis(affectPeriodsBean.getBeginTime()) - DateUtil.transTodayMillis(affectPeriodsBean2.getBeginTime()));
    }

    @JvmStatic
    public static final String getTimeRegion(long j, long j2) {
        return INSTANCE.getTimeRegion(j, j2);
    }

    private final void refreshPages(ControlDetailEntity result) {
        this.stuControlDetail = result;
        setEffectCurfew(result.getAffectCurfew());
        ArrayList fullCurfews = result.getFullCurfews();
        if (fullCurfews == null) {
            fullCurfews = new ArrayList();
        }
        setCurfewList(fullCurfews);
        ArrayList apps = result.getApps();
        if (apps == null) {
            apps = new ArrayList();
        }
        setApplicationList(apps);
    }

    private final void setApplicationList(List<? extends ControlDetailEntity.AppsBean> fullPeriods) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (ControlDetailEntity.AppsBean appsBean : fullPeriods) {
            String packageName = appsBean.getPackageName();
            String str = "";
            if (packageName == null) {
                packageName = "";
            } else {
                Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName ?: \"\"");
            }
            String appName = appsBean.getAppName();
            if (appName == null) {
                appName = "";
            } else {
                Intrinsics.checkNotNullExpressionValue(appName, "it.appName ?: \"\"");
            }
            arrayList.add(new EntryImpl(packageName, appName));
            if (appsBean.isForceAll()) {
                String packageName2 = appsBean.getPackageName();
                if (packageName2 != null) {
                    Intrinsics.checkNotNullExpressionValue(packageName2, "it.packageName ?: \"\"");
                    str = packageName2;
                }
                hashSet.add(str);
            }
        }
        this.forceAppList.clear();
        this.forceAppList.addAll(hashSet);
        this.applicationList.setValue(arrayList);
        if (arrayList.size() > 0) {
            changeApp((Map.Entry) arrayList.get(0));
        }
    }

    private final void setCurfewList(List<? extends ControlDetailEntity.FullCurfewsBean> fullCurfews) {
        LiveDataExtKt.set(this.curfewDetailList, fullCurfews);
    }

    private final void setEffectCurfew(ControlDetailEntity.AffectCurfewBean affectCurfew) {
        if (affectCurfew == null) {
            LiveDataExtKt.set(this.effectCurfewTime, "");
        } else {
            LiveDataExtKt.set(this.effectCurfewTime, INSTANCE.getTimeRegion(affectCurfew.getBeginTime(), affectCurfew.getEndTime()));
        }
    }

    private static final void m660toggleStudentForceControlStatus$lambda16(ConflictViewModel conflictViewModel) {
        Intrinsics.checkNotNullParameter(conflictViewModel, "this$0");
        AbsViewModel.hideProgress$default(conflictViewModel, 0L, 1, null);
    }

    public final void changeApp(Map.Entry<String, String> appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.currentChoicePackageName.setValue(appInfo);
        LiveDataExtKt.set(this.forceAllData, Boolean.valueOf(this.forceAppList.contains(appInfo.getKey())));
        filterEffectControl(false);
        filterControlDetail(false);
    }

    public final void changeDetailControl() {
        filterControlDetail(!(((Boolean) LiveDataExtKt.get(this.isShowAllControlDetail)) != null ? r0.booleanValue() : false));
    }

    public final void changeEffectControl() {
        filterEffectControl(!(((Boolean) LiveDataExtKt.get(this.isShowAllEffectControl)) != null ? r0.booleanValue() : false));
    }

    public final void filterControlDetail(boolean isShow) {
        this.isShowAllControlDetail.setValue(Boolean.valueOf(isShow));
        LiveDataExtKt.set(this.controlDetailList, getControlDetailList(isShow));
    }

    public final void filterEffectControl(boolean isShow) {
        this.isShowAllEffectControl.setValue(Boolean.valueOf(isShow));
        LiveDataExtKt.set(this.controlEffectList, getEffectControlList(isShow));
    }

    public final void filterStudentInfo(String filter) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(filter, "filter");
        String str = filter;
        if (TextUtils.isEmpty(str)) {
            arrayList = this.stuInfos;
        } else {
            arrayList = new ArrayList();
            for (StudentSimpleInfo studentSimpleInfo : this.stuInfos) {
                String name = studentSimpleInfo.getName();
                if (name != null && StringsKt.contains$default((CharSequence) name, (CharSequence) str, false, 2, (Object) null)) {
                    arrayList.add(studentSimpleInfo);
                }
            }
        }
        if (arrayList.isEmpty()) {
            LiveDataExtKt.set(this.unusualStatus, new UnusualStatusFragment.UnusualStatus(Integer.valueOf(R.drawable.empty_sousuo_img), "抱歉，没有搜索到该同学。", null, 4, null));
        } else {
            LiveDataExtKt.set(this.unusualStatus, null);
        }
        LiveDataExtKt.set(this.showStuInfoList, arrayList);
    }

    public final MutableLiveData<Boolean> getAllControlClickable() {
        return this.allControlClickable;
    }

    public final MutableLiveData<List<Map.Entry<String, String>>> getApplicationList() {
        return this.applicationList;
    }

    public final long getClassId() {
        return this.classId;
    }

    public final MutableLiveData<List<Map.Entry<String, List<ControlDetailEntity.FullPeriodsBean>>>> getControlDetailList() {
        return this.controlDetailList;
    }

    public final MutableLiveData<List<ControlDetailEntity.AffectPeriodsBean>> getControlEffectList() {
        return this.controlEffectList;
    }

    public final MutableLiveData<List<ControlDetailEntity.FullCurfewsBean>> getCurfewDetailList() {
        return this.curfewDetailList;
    }

    public final MutableLiveData<Map.Entry<String, String>> getCurrentChoicePackageName() {
        return this.currentChoicePackageName;
    }

    public final MutableLiveData<Boolean> getEffectControlClickable() {
        return this.effectControlClickable;
    }

    public final MutableLiveData<String> getEffectCurfewTime() {
        return this.effectCurfewTime;
    }

    public final MutableLiveData<Boolean> getForceAllData() {
        return this.forceAllData;
    }

    public final MutableLiveData<List<StudentSimpleInfo>> getShowStuInfoList() {
        return this.showStuInfoList;
    }

    public final List<StudentSimpleInfo> getStuInfos() {
        return this.stuInfos;
    }

    public final long getStudentId() {
        return this.studentId;
    }

    public final MutableLiveData<UnusualStatusFragment.UnusualStatus> getUnusualStatus() {
        return this.unusualStatus;
    }

    public final MutableLiveData<Boolean> isShowAllControlDetail() {
        return this.isShowAllControlDetail;
    }

    public final MutableLiveData<Boolean> isShowAllEffectControl() {
        return this.isShowAllEffectControl;
    }

    public final void reqStuControlDetail() {
        LiveDataExtKt.set(getDataLoading(), true);
        this.controlRepository.reqStuControlDetail(this.studentId).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<ControlDetailEntity>(getCompositeDisposable()) {
            @Override
            public void onComplete() {
                super.onComplete();
                LiveDataExtKt.set(ConflictViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ConflictViewModel.this.getDataLoading(), false);
                LiveDataExtKt.set(ConflictViewModel.this.getShowMessage(), "读取学生管控详失败：" + e.getMessage());
            }

            @Override
            public void onNext(ControlDetailEntity result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                ConflictViewModel.this.refreshPages(result);
            }
        });
    }

    public final void reqStudentList() {
        this.stuInfos.clear();
        this.classModel.reqStuClassList(this.classId).subscribe(new MyObserver<List<? extends StudentSimpleInfo>>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ConflictViewModel.this.getShowMessage(), "加载学生列表失败\n" + e.getMessage());
            }

            @Override
            public void onNext(List<StudentSimpleInfo> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                ConflictViewModel.this.getStuInfos().clear();
                ConflictViewModel.this.getStuInfos().addAll(result);
                ConflictViewModel.filterStudentInfo$default(ConflictViewModel.this, null, 1, null);
            }
        });
    }

    public final void setAllControlClickable(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.allControlClickable = mutableLiveData;
    }

    public final void setClassId(long j) {
        this.classId = j;
    }

    public final void setCurrentChoicePackageName(MutableLiveData<Map.Entry<String, String>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.currentChoicePackageName = mutableLiveData;
    }

    public final void setEffectControlClickable(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.effectControlClickable = mutableLiveData;
    }

    public final void setStudentId(long j) {
        this.studentId = j;
    }

    public final void toggleStudentForceControlStatus() {
        final String str;
        Boolean bool = (Boolean) LiveDataExtKt.get(this.forceAllData);
        final boolean z = !(bool != null ? bool.booleanValue() : false);
        Map.Entry entry = (Map.Entry) LiveDataExtKt.get(this.currentChoicePackageName);
        if (entry == null || (str = (String) entry.getKey()) == null) {
            return;
        }
        showProgress("");
        this.controlRepository.toggleStudentForceControlStatus(str, this.studentId, z).doFinally(new Action() {
            @Override
            public final void run() {
                ConflictViewModel.m660toggleStudentForceControlStatus$lambda16(this.f$0);
            }
        }).subscribe(new MyObserver<Boolean>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                ConflictViewModel.this.toastMessage("修改失败: " + e.getMessage());
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass2) Boolean.valueOf(result));
                LiveDataExtKt.set(ConflictViewModel.this.getForceAllData(), Boolean.valueOf(z));
                if (z) {
                    ConflictViewModel.this.forceAppList.add(str);
                } else {
                    ConflictViewModel.this.forceAppList.remove(str);
                }
            }
        });
    }
}
