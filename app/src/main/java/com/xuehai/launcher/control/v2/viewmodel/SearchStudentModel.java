package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.SearchStudentEntity;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.control.v2.utils.StudentInfoCacheUtils;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0006R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u001c¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u001d\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0$0\u001c¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u001d\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0$0\u001c¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001f¨\u00060"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/SearchStudentModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appName", "", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "className", "getClassName", "setClassName", "dataType", "", "getDataType", "()I", "setDataType", "(I)V", "emptyData", "Landroidx/lifecycle/MutableLiveData;", "", "getEmptyData", "()Landroidx/lifecycle/MutableLiveData;", "packageName", "getPackageName", "setPackageName", "studentBatchControlData", "", "Lcom/xuehai/launcher/common/data/entity/SearchStudentEntity;", "getStudentBatchControlData", "studentControlData", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "getStudentControlData", "studentTimeData", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "getStudentTimeData", "loadDataByText", "", "text", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SearchStudentModel extends AbsAndroidViewModel {
    private String appName;
    private Long classId;
    private String className;
    private int dataType;
    private final MutableLiveData<Boolean> emptyData;
    private String packageName;
    private final MutableLiveData<List<SearchStudentEntity>> studentBatchControlData;
    private final MutableLiveData<List<StudentSimpleInfo>> studentControlData;
    private final MutableLiveData<List<StudentControlInfoEntity>> studentTimeData;

    public SearchStudentModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.studentControlData = new MutableLiveData<>();
        this.studentTimeData = new MutableLiveData<>();
        this.studentBatchControlData = new MutableLiveData<>();
        this.emptyData = new MutableLiveData<>();
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final MutableLiveData<Boolean> getEmptyData() {
        return this.emptyData;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final MutableLiveData<List<SearchStudentEntity>> getStudentBatchControlData() {
        return this.studentBatchControlData;
    }

    public final MutableLiveData<List<StudentSimpleInfo>> getStudentControlData() {
        return this.studentControlData;
    }

    public final MutableLiveData<List<StudentControlInfoEntity>> getStudentTimeData() {
        return this.studentTimeData;
    }

    public final void loadDataByText(String text) {
        String str = text;
        if (str == null || str.length() == 0) {
            return;
        }
        this.classId = StudentInfoCacheUtils.INSTANCE.getInstance().getClassId();
        this.className = StudentInfoCacheUtils.INSTANCE.getInstance().getClassName();
        this.packageName = StudentInfoCacheUtils.INSTANCE.getInstance().getPackageName();
        this.appName = StudentInfoCacheUtils.INSTANCE.getInstance().getAppName();
        int i = this.dataType;
        if (i == 0) {
            List<StudentSimpleInfo> listSearchStudentByName = StudentInfoCacheUtils.INSTANCE.getInstance().searchStudentByName(text);
            LiveDataExtKt.set(this.emptyData, Boolean.valueOf(listSearchStudentByName.isEmpty()));
            LiveDataExtKt.set(this.studentControlData, listSearchStudentByName);
        } else if (i != 3) {
            List<StudentControlInfoEntity> listSearchStudentUseTimeByName = StudentInfoCacheUtils.INSTANCE.getInstance().searchStudentUseTimeByName(text);
            LiveDataExtKt.set(this.emptyData, Boolean.valueOf(listSearchStudentUseTimeByName.isEmpty()));
            LiveDataExtKt.set(this.studentTimeData, listSearchStudentUseTimeByName);
        } else {
            List<SearchStudentEntity> listSearchStudentListByName = StudentInfoCacheUtils.INSTANCE.getInstance().searchStudentListByName(text);
            LiveDataExtKt.set(this.emptyData, Boolean.valueOf(listSearchStudentListByName.isEmpty()));
            LiveDataExtKt.set(this.studentBatchControlData, listSearchStudentListByName);
        }
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setDataType(int i) {
        this.dataType = i;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }
}
