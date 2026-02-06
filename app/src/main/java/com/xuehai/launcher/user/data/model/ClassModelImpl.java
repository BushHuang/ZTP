package com.xuehai.launcher.user.data.model;

import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.common.data.entity.ControlStudentAuthResponse;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.common.model.ClassModel;
import com.xuehai.launcher.user.data.ClassRepository;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0016J\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\nH\u0016J\u0016\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0016J\u0014\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00060\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/user/data/model/ClassModelImpl;", "Lcom/xuehai/launcher/common/model/ClassModel;", "()V", "classRepository", "Lcom/xuehai/launcher/user/data/ClassRepository;", "getAdminClasses", "", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "getClassList", "onBatchStudentAuthControl", "Lio/reactivex/Observable;", "", "authStatus", "", "studentIds", "", "reqStuClassList", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "clazzId", "reqStuListBatchControl", "Lcom/xuehai/launcher/common/data/entity/ControlStudentAuthResponse;", "reqTeaClassList", "", "callback", "Lcom/zaze/utils/ZCallback;", "requestControlClassList", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClassModelImpl implements ClassModel {
    private final ClassRepository classRepository = new ClassRepository();

    @Override
    public List<ClassEntity> getAdminClasses() {
        return this.classRepository.getAdminClasses();
    }

    @Override
    public List<ClassEntity> getClassList() {
        return this.classRepository.getClassList();
    }

    @Override
    public Observable<String> onBatchStudentAuthControl(int authStatus, List<Long> studentIds) {
        Intrinsics.checkNotNullParameter(studentIds, "studentIds");
        return this.classRepository.onBatchStudentAuthControl(authStatus, studentIds);
    }

    @Override
    public Observable<List<StudentSimpleInfo>> reqStuClassList(long clazzId) {
        return this.classRepository.reqStuClassList(clazzId);
    }

    @Override
    public Observable<ControlStudentAuthResponse> reqStuListBatchControl() {
        return this.classRepository.reqStuListBatchControl();
    }

    @Override
    public void reqTeaClassList(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.classRepository.reqTeaClassList(callback);
    }

    @Override
    public Observable<List<ClassInfoEntity>> requestControlClassList() {
        return this.classRepository.requestControlClassList();
    }
}
