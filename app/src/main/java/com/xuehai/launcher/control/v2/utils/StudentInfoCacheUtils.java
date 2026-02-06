package com.xuehai.launcher.control.v2.utils;

import com.xuehai.launcher.common.data.entity.SearchStudentEntity;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010\u001f\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180!JA\u0010\"\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0!2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010#J-\u0010$\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0!2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0!2\u0006\u0010'\u001a\u00020\u0004J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00180!2\u0006\u0010'\u001a\u00020\u0004J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0!2\u0006\u0010'\u001a\u00020\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/StudentInfoCacheUtils;", "", "()V", "appName", "", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "className", "getClassName", "setClassName", "packageName", "getPackageName", "setPackageName", "studentBatchControlInfo", "", "Lcom/xuehai/launcher/common/data/entity/SearchStudentEntity;", "studentInfo", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "studentUserTimeInfo", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "clear", "", "putSearchStudentValue", "data", "", "putTimeValue", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "putValue", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)V", "searchStudentByName", "name", "searchStudentListByName", "searchStudentUseTimeByName", "Companion", "SingletonHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentInfoCacheUtils {

    public static final Companion INSTANCE = new Companion(null);
    private static final StudentInfoCacheUtils instance = SingletonHolder.INSTANCE.getHolder();
    private String appName;
    private Long classId;
    private String className;
    private String packageName;
    private List<SearchStudentEntity> studentBatchControlInfo;
    private List<StudentSimpleInfo> studentInfo;
    private List<StudentControlInfoEntity> studentUserTimeInfo;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/StudentInfoCacheUtils$Companion;", "", "()V", "instance", "Lcom/xuehai/launcher/control/v2/utils/StudentInfoCacheUtils;", "getInstance", "()Lcom/xuehai/launcher/control/v2/utils/StudentInfoCacheUtils;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StudentInfoCacheUtils getInstance() {
            return StudentInfoCacheUtils.instance;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/StudentInfoCacheUtils$SingletonHolder;", "", "()V", "holder", "Lcom/xuehai/launcher/control/v2/utils/StudentInfoCacheUtils;", "getHolder", "()Lcom/xuehai/launcher/control/v2/utils/StudentInfoCacheUtils;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class SingletonHolder {
        public static final SingletonHolder INSTANCE = new SingletonHolder();
        private static final StudentInfoCacheUtils holder = new StudentInfoCacheUtils(null);

        private SingletonHolder() {
        }

        public final StudentInfoCacheUtils getHolder() {
            return holder;
        }
    }

    private StudentInfoCacheUtils() {
    }

    public StudentInfoCacheUtils(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void clear() {
        List<StudentSimpleInfo> list = this.studentInfo;
        if (list != null) {
            list.clear();
        }
        List<StudentControlInfoEntity> list2 = this.studentUserTimeInfo;
        if (list2 != null) {
            list2.clear();
        }
        List<SearchStudentEntity> list3 = this.studentBatchControlInfo;
        if (list3 != null) {
            list3.clear();
        }
        this.classId = null;
        this.className = null;
        this.appName = null;
        this.packageName = null;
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

    public final String getPackageName() {
        return this.packageName;
    }

    public final void putSearchStudentValue(List<SearchStudentEntity> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = this.studentBatchControlInfo;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        this.studentBatchControlInfo = arrayList;
        if (arrayList != null) {
            arrayList.addAll(data);
        }
    }

    public final void putTimeValue(List<StudentControlInfoEntity> data, Long classId, String className, String appName, String packageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = this.studentUserTimeInfo;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        this.studentUserTimeInfo = arrayList;
        if (arrayList != null) {
            arrayList.addAll(data);
        }
        this.classId = classId;
        this.className = className;
        this.appName = appName;
        this.packageName = packageName;
    }

    public final void putValue(List<StudentSimpleInfo> data, Long classId, String className) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = this.studentInfo;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        this.studentInfo = arrayList;
        if (arrayList != null) {
            arrayList.addAll(data);
        }
        this.classId = classId;
        this.className = className;
    }

    public final List<StudentSimpleInfo> searchStudentByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = new ArrayList();
        List<StudentSimpleInfo> list = this.studentInfo;
        if (list != null) {
            for (StudentSimpleInfo studentSimpleInfo : list) {
                String name2 = studentSimpleInfo.getName();
                boolean z = false;
                if (name2 != null && StringsKt.indexOf$default((CharSequence) name2, name, 0, false, 6, (Object) null) == -1) {
                    z = true;
                }
                if (!z) {
                    arrayList.add(studentSimpleInfo);
                }
            }
        }
        return arrayList;
    }

    public final List<SearchStudentEntity> searchStudentListByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = new ArrayList();
        List<SearchStudentEntity> list = this.studentBatchControlInfo;
        if (list != null) {
            for (SearchStudentEntity searchStudentEntity : list) {
                String stuName = searchStudentEntity.getStuName();
                boolean z = false;
                if (stuName != null && StringsKt.indexOf$default((CharSequence) stuName, name, 0, false, 6, (Object) null) == -1) {
                    z = true;
                }
                if (!z) {
                    arrayList.add(searchStudentEntity);
                }
            }
        }
        return arrayList;
    }

    public final List<StudentControlInfoEntity> searchStudentUseTimeByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = new ArrayList();
        List<StudentControlInfoEntity> list = this.studentUserTimeInfo;
        if (list != null) {
            for (StudentControlInfoEntity studentControlInfoEntity : list) {
                String userName = studentControlInfoEntity.getUserName();
                boolean z = false;
                if (userName != null && StringsKt.indexOf$default((CharSequence) userName, name, 0, false, 6, (Object) null) == -1) {
                    z = true;
                }
                if (!z) {
                    arrayList.add(studentControlInfoEntity);
                }
            }
        }
        return arrayList;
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

    public final void setPackageName(String str) {
        this.packageName = str;
    }
}
