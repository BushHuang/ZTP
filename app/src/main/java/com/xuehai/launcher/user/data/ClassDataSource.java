package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.MemberEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/user/data/ClassDataSource;", "", "Local", "Remote", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ClassDataSource {

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\n\u001a\u00020\u000bH&J$\u0010\u000f\u001a\u00020\u00102\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0013H&J$\u0010\u0014\u001a\u00020\u00102\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u0013H&¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/user/data/ClassDataSource$Local;", "", "getAdminClassGrades", "Ljava/util/HashMap;", "", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "Lkotlin/collections/HashMap;", "getAdminClasses", "", "getClassEntity", "classId", "", "getClassList", "getClassMemberList", "Lcom/xuehai/launcher/common/data/entity/MemberEntity;", "saveClassList", "", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "saveClassMemberList", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        HashMap<Integer, ClassEntity> getAdminClassGrades();

        List<ClassEntity> getAdminClasses();

        ClassEntity getClassEntity(long classId);

        List<ClassEntity> getClassList();

        List<MemberEntity> getClassMemberList(long classId);

        void saveClassList(ArrayList<ClassEntity> list);

        void saveClassMemberList(ArrayList<MemberEntity> list);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\tH&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/user/data/ClassDataSource$Remote;", "", "onBatchStudentAuthControl", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "authStatus", "", "studentIds", "", "", "reqStuClassList", "clazzId", "reqStuListBatchControl", "reqTeaClassList", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "requestControlClassList", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        Observable<LResponse> onBatchStudentAuthControl(int authStatus, List<Long> studentIds);

        Observable<LResponse> reqStuClassList(long clazzId);

        Observable<LResponse> reqStuListBatchControl();

        void reqTeaClassList(ZCallback<String> callback);

        Observable<LResponse> requestControlClassList();
    }
}
