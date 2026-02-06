package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.ControlRecordFilterResp;
import com.xuehai.launcher.common.data.entity.ControlRecordListResp;
import com.xuehai.launcher.common.data.entity.FilterAppListResp;
import com.xuehai.launcher.common.data.entity.FilterClassListResp;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.data.ControlRecordListItemBean;
import com.xuehai.launcher.control.v2.data.FilterRecordPopMenuBean;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 K2\u00020\u0001:\u0001KB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u00103\u001a\u0002042\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106H\u0002J\u001a\u00108\u001a\u0002042\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000106H\u0002J\b\u0010;\u001a\u00020\u0007H\u0002J\b\u0010<\u001a\u00020\u0007H\u0002J\n\u0010=\u001a\u0004\u0018\u00010\u001aH\u0002J\u000f\u0010>\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\rJ\u0006\u0010?\u001a\u000204J$\u0010@\u001a\u0002042\u0006\u0010A\u001a\u00020'2\b\b\u0002\u0010B\u001a\u00020'2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u001aJ\b\u0010D\u001a\u000204H\u0002J\b\u0010E\u001a\u000204H\u0002J\u001c\u0010F\u001a\u0002042\u0006\u0010G\u001a\u00020\u00072\f\u0010H\u001a\b\u0012\u0004\u0012\u0002040IJ\u001c\u0010J\u001a\u0002042\u0006\u0010G\u001a\u00020\u00072\f\u0010H\u001a\b\u0012\u0004\u0012\u0002040IR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\"¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000fR\u001c\u0010,\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\"¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\"¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%¨\u0006L"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/ControlModifyRecordViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appNamesList", "", "Lcom/xuehai/launcher/control/v2/data/FilterRecordPopMenuBean;", "getAppNamesList", "()Ljava/util/List;", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "classNamesList", "getClassNamesList", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "getControlRepository", "()Lcom/xuehai/launcher/control/data/ControlRepository;", "controlRepository$delegate", "Lkotlin/Lazy;", "mPackageName", "", "getMPackageName", "()Ljava/lang/String;", "setMPackageName", "(Ljava/lang/String;)V", "pageNum", "", "recordDataLiveList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/control/v2/data/ControlRecordListItemBean;", "getRecordDataLiveList", "()Landroidx/lifecycle/MutableLiveData;", "refreshState", "", "getRefreshState", "studentId", "getStudentId", "setStudentId", "studentName", "getStudentName", "setStudentName", "updateSelectedAppData", "getUpdateSelectedAppData", "updateSelectedClassData", "getUpdateSelectedClassData", "buildAppsList", "", "apps", "", "Lcom/xuehai/launcher/common/data/entity/FilterAppListResp;", "buildClassList", "classes", "Lcom/xuehai/launcher/common/data/entity/FilterClassListResp;", "getDefaultAllApp", "getDefaultAllClass", "getSelectedAppPackageName", "getSelectedClassId", "loadControlFilterData", "loadControlRecord", "isRefresh", "isInitRefresh", "searchKeyword", "nextPageNum", "resetPageNum", "updateSelectedAppNames", "checkedItem", "action", "Lkotlin/Function0;", "updateSelectedClassNames", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlModifyRecordViewModel extends AbsAndroidViewModel {
    private static final String DEFAULT_ALL_APP = "所有应用";
    private static final String DEFAULT_ALL_APP_PACKAGE_NAME = "com.xh.TMP_ALL_APP";
    private static final String DEFAULT_ALL_CLASS = "所有班级";
    private static final long DEFAULT_ALL_CLASS_ID = -9999;
    private static final int PAGE_SIZE = 20;
    private final List<FilterRecordPopMenuBean> appNamesList;
    private Long classId;
    private final List<FilterRecordPopMenuBean> classNamesList;

    private final Lazy controlRepository;
    private String mPackageName;
    private int pageNum;
    private final MutableLiveData<ControlRecordListItemBean> recordDataLiveList;
    private final MutableLiveData<Boolean> refreshState;
    private Long studentId;
    private String studentName;
    private final MutableLiveData<FilterRecordPopMenuBean> updateSelectedAppData;
    private final MutableLiveData<FilterRecordPopMenuBean> updateSelectedClassData;

    public ControlModifyRecordViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = LazyKt.lazy(new Function0<ControlRepository>() {
            @Override
            public final ControlRepository invoke() {
                return new ControlRepository();
            }
        });
        this.recordDataLiveList = new MutableLiveData<>();
        this.refreshState = new MutableLiveData<>();
        this.updateSelectedClassData = new MutableLiveData<>();
        this.updateSelectedAppData = new MutableLiveData<>();
        this.classNamesList = new ArrayList();
        this.appNamesList = new ArrayList();
        buildAppsList$default(this, null, 1, null);
        buildClassList$default(this, null, 1, null);
    }

    private final void buildAppsList(List<FilterAppListResp> apps) {
        Object next;
        boolean z;
        this.appNamesList.clear();
        this.appNamesList.add(getDefaultAllApp());
        List<FilterAppListResp> list = apps;
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = false;
        for (FilterAppListResp filterAppListResp : apps) {
            String appName = filterAppListResp.getAppName();
            if (appName != null) {
                String packageName = filterAppListResp.getPackageName();
                if (packageName == null) {
                    packageName = "";
                }
                String str = packageName;
                String str2 = str;
                if ((str2.length() > 0) && TextUtils.equals(str2, this.mPackageName)) {
                    FilterRecordPopMenuBean filterRecordPopMenuBean = (FilterRecordPopMenuBean) CollectionsKt.firstOrNull((List) this.appNamesList);
                    if (filterRecordPopMenuBean != null) {
                        filterRecordPopMenuBean.setSelected(false);
                    }
                    z2 = true;
                    z = true;
                } else {
                    z = false;
                }
                this.appNamesList.add(new FilterRecordPopMenuBean(appName, str, null, null, z, 12, null));
            }
        }
        if (z2) {
            Iterator<T> it = this.appNamesList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((FilterRecordPopMenuBean) next).isSelected()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LiveDataExtKt.set(this.updateSelectedAppData, (FilterRecordPopMenuBean) next);
        }
    }

    static void buildAppsList$default(ControlModifyRecordViewModel controlModifyRecordViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        controlModifyRecordViewModel.buildAppsList(list);
    }

    private final void buildClassList(List<FilterClassListResp> classes) {
        Object next;
        boolean z;
        boolean z2;
        this.classNamesList.clear();
        this.classNamesList.add(getDefaultAllClass());
        List<FilterClassListResp> list = classes;
        boolean z3 = false;
        if (list == null || list.isEmpty()) {
            return;
        }
        Long l = this.classId;
        long jLongValue = l != null ? l.longValue() : 0L;
        boolean z4 = false;
        for (FilterClassListResp filterClassListResp : classes) {
            String className = filterClassListResp.getClassName();
            if (className != null) {
                Long classId = filterClassListResp.getClassId();
                if (classId != null) {
                    long jLongValue2 = classId.longValue();
                    if (jLongValue2 <= 0 || jLongValue2 != jLongValue) {
                        z2 = false;
                    } else {
                        FilterRecordPopMenuBean filterRecordPopMenuBean = (FilterRecordPopMenuBean) CollectionsKt.firstOrNull((List) this.classNamesList);
                        if (filterRecordPopMenuBean != null) {
                            filterRecordPopMenuBean.setSelected(z3);
                        }
                        z4 = true;
                        z2 = true;
                    }
                    z = z2;
                } else {
                    z = false;
                }
                this.classNamesList.add(new FilterRecordPopMenuBean(className, null, filterClassListResp.getClassId(), filterClassListResp.getClassType(), z, 2, null));
            }
            z3 = false;
        }
        if (z4) {
            Iterator<T> it = this.classNamesList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((FilterRecordPopMenuBean) next).isSelected()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LiveDataExtKt.set(this.updateSelectedClassData, (FilterRecordPopMenuBean) next);
        }
    }

    static void buildClassList$default(ControlModifyRecordViewModel controlModifyRecordViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        controlModifyRecordViewModel.buildClassList(list);
    }

    private final ControlRepository getControlRepository() {
        return (ControlRepository) this.controlRepository.getValue();
    }

    private final FilterRecordPopMenuBean getDefaultAllApp() {
        return new FilterRecordPopMenuBean("所有应用", "com.xh.TMP_ALL_APP", null, null, true, 12, null);
    }

    private final FilterRecordPopMenuBean getDefaultAllClass() {
        return new FilterRecordPopMenuBean("所有班级", null, -9999L, null, true, 10, null);
    }

    private final String getSelectedAppPackageName() {
        Object next;
        Iterator<T> it = this.appNamesList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((FilterRecordPopMenuBean) next).isSelected()) {
                break;
            }
        }
        FilterRecordPopMenuBean defaultAllApp = (FilterRecordPopMenuBean) next;
        if (defaultAllApp == null) {
            defaultAllApp = getDefaultAllApp();
        }
        if (TextUtils.equals(defaultAllApp.getPackageName(), "com.xh.TMP_ALL_APP")) {
            return null;
        }
        String str = this.mPackageName;
        return ((str == null || str.length() == 0) || !TextUtils.equals(defaultAllApp.getPackageName(), this.mPackageName)) ? defaultAllApp.getPackageName() : this.mPackageName;
    }

    private final Long getSelectedClassId() {
        Object next;
        Iterator<T> it = this.classNamesList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((FilterRecordPopMenuBean) next).isSelected()) {
                break;
            }
        }
        FilterRecordPopMenuBean defaultAllClass = (FilterRecordPopMenuBean) next;
        if (defaultAllClass == null) {
            defaultAllClass = getDefaultAllClass();
        }
        if (Objects.equals(defaultAllClass.getClassId(), -9999L)) {
            return null;
        }
        return (this.classId == null || !Objects.equals(defaultAllClass.getClassId(), this.classId)) ? defaultAllClass.getClassId() : this.classId;
    }

    public static void loadControlRecord$default(ControlModifyRecordViewModel controlModifyRecordViewModel, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        controlModifyRecordViewModel.loadControlRecord(z, z2, str);
    }

    private static final void m862loadControlRecord$lambda14(ControlModifyRecordViewModel controlModifyRecordViewModel) {
        Intrinsics.checkNotNullParameter(controlModifyRecordViewModel, "this$0");
        AbsViewModel.hideProgress$default(controlModifyRecordViewModel, 0L, 1, null);
        LiveDataExtKt.set(controlModifyRecordViewModel.refreshState, false);
    }

    private final void nextPageNum() {
        this.pageNum++;
    }

    private final void resetPageNum() {
        this.pageNum = 0;
    }

    public final List<FilterRecordPopMenuBean> getAppNamesList() {
        return this.appNamesList;
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final List<FilterRecordPopMenuBean> getClassNamesList() {
        return this.classNamesList;
    }

    public final String getMPackageName() {
        return this.mPackageName;
    }

    public final MutableLiveData<ControlRecordListItemBean> getRecordDataLiveList() {
        return this.recordDataLiveList;
    }

    public final MutableLiveData<Boolean> getRefreshState() {
        return this.refreshState;
    }

    public final Long getStudentId() {
        return this.studentId;
    }

    public final String getStudentName() {
        return this.studentName;
    }

    public final MutableLiveData<FilterRecordPopMenuBean> getUpdateSelectedAppData() {
        return this.updateSelectedAppData;
    }

    public final MutableLiveData<FilterRecordPopMenuBean> getUpdateSelectedClassData() {
        return this.updateSelectedClassData;
    }

    public final void loadControlFilterData() {
        getControlRepository().requestControlRecordFilterData().subscribe(new MyObserver<ControlRecordFilterResp>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlModifyRecordViewModel.this.getShowMessage(), e.getMessage());
                ControlModifyRecordViewModel.buildAppsList$default(ControlModifyRecordViewModel.this, null, 1, null);
                ControlModifyRecordViewModel.buildClassList$default(ControlModifyRecordViewModel.this, null, 1, null);
            }

            @Override
            public void onNext(ControlRecordFilterResp result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                ControlModifyRecordViewModel.this.buildAppsList(result.getApps());
                ControlModifyRecordViewModel.this.buildClassList(result.getClasses());
            }
        });
    }

    public final void loadControlRecord(final boolean isRefresh, boolean isInitRefresh, String searchKeyword) {
        String selectedAppPackageName = getSelectedAppPackageName();
        Long selectedClassId = getSelectedClassId();
        String strValueOf = null;
        if (!isInitRefresh) {
            String str = searchKeyword;
            if (!(str == null || str.length() == 0)) {
                String str2 = this.studentName;
                if (!(str2 == null || str2.length() == 0) && TextUtils.equals(str, this.studentName)) {
                    Long l = this.studentId;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue > 0) {
                            strValueOf = String.valueOf(jLongValue);
                        }
                    }
                    searchKeyword = this.studentName;
                }
            }
        }
        String str3 = searchKeyword;
        String str4 = strValueOf;
        if (isRefresh) {
            resetPageNum();
        }
        getControlRepository().requestControlRecordData(selectedClassId, selectedAppPackageName, str4, str3, this.pageNum, 20).doFinally(new Action() {
            @Override
            public final void run() {
                ControlModifyRecordViewModel.m862loadControlRecord$lambda14(this.f$0);
            }
        }).subscribe(new MyObserver<ControlRecordListResp>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlModifyRecordViewModel.this.getShowMessage(), e.getMessage());
                LiveDataExtKt.set(ControlModifyRecordViewModel.this.getRecordDataLiveList(), new ControlRecordListItemBean(isRefresh, false, null, 6, null));
            }

            @Override
            public void onNext(ControlRecordListResp result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass3) result);
                ControlModifyRecordViewModel.this.nextPageNum();
                LiveDataExtKt.set(ControlModifyRecordViewModel.this.getRecordDataLiveList(), new ControlRecordListItemBean(isRefresh, result.getLast(), result.getContent()));
            }
        });
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setMPackageName(String str) {
        this.mPackageName = str;
    }

    public final void setStudentId(Long l) {
        this.studentId = l;
    }

    public final void setStudentName(String str) {
        this.studentName = str;
    }

    public final void updateSelectedAppNames(FilterRecordPopMenuBean checkedItem, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(checkedItem, "checkedItem");
        Intrinsics.checkNotNullParameter(action, "action");
        for (FilterRecordPopMenuBean filterRecordPopMenuBean : this.appNamesList) {
            String packageName = filterRecordPopMenuBean.getPackageName();
            if (packageName != null) {
                filterRecordPopMenuBean.setSelected(TextUtils.equals(packageName, checkedItem.getPackageName()));
            }
        }
        action.invoke();
    }

    public final void updateSelectedClassNames(FilterRecordPopMenuBean checkedItem, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(checkedItem, "checkedItem");
        Intrinsics.checkNotNullParameter(action, "action");
        for (FilterRecordPopMenuBean filterRecordPopMenuBean : this.classNamesList) {
            Long classId = filterRecordPopMenuBean.getClassId();
            if (classId != null) {
                filterRecordPopMenuBean.setSelected(Objects.equals(Long.valueOf(classId.longValue()), checkedItem.getClassId()));
            }
        }
        action.invoke();
    }
}
