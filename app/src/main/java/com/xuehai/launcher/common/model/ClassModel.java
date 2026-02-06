package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.common.data.entity.ControlStudentAuthResponse;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H&J\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\u00072\u0006\u0010\u000f\u001a\u00020\fH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H&J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H&J\u0014\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00030\u0007H&¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/common/model/ClassModel;", "", "getAdminClasses", "", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "getClassList", "onBatchStudentAuthControl", "Lio/reactivex/Observable;", "", "authStatus", "", "studentIds", "", "reqStuClassList", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "clazzId", "reqStuListBatchControl", "Lcom/xuehai/launcher/common/data/entity/ControlStudentAuthResponse;", "reqTeaClassList", "", "callback", "Lcom/zaze/utils/ZCallback;", "requestControlClassList", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ClassModel {
    List<ClassEntity> getAdminClasses();

    List<ClassEntity> getClassList();

    Observable<String> onBatchStudentAuthControl(int authStatus, List<Long> studentIds);

    Observable<List<StudentSimpleInfo>> reqStuClassList(long clazzId);

    Observable<ControlStudentAuthResponse> reqStuListBatchControl();

    void reqTeaClassList(ZCallback<String> callback);

    Observable<List<ClassInfoEntity>> requestControlClassList();
}
