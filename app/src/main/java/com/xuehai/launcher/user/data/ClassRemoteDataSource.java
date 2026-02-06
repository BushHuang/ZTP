package com.xuehai.launcher.user.data;

import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.user.data.ClassDataSource;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/user/data/ClassRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/user/data/ClassDataSource$Remote;", "()V", "onBatchStudentAuthControl", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "authStatus", "", "studentIds", "", "", "reqStuClassList", "clazzId", "reqStuListBatchControl", "reqTeaClassList", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "requestControlClassList", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClassRemoteDataSource extends BaseRemoteDataSource implements ClassDataSource.Remote {
    @Override
    public Observable<LResponse> onBatchStudentAuthControl(int authStatus, List<Long> studentIds) throws JSONException {
        Intrinsics.checkNotNullParameter(studentIds, "studentIds");
        long userId = SessionData.getUserId();
        MyLog.i("[Lc]::Http", "老师批量设置学生个体管控开关状态，authStatus=" + authStatus + ",studentIds=" + studentIds);
        StringBuilder sb = new StringBuilder();
        sb.append("/api/v1/pub/platform/control/teachers/");
        sb.append(userId);
        sb.append("/student-auths");
        String string = sb.toString();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("authStatus", authStatus);
        jSONObject.put("studentIds", UtilExtKt.toJsonArray(studentIds));
        jSONObject.put("userId", userId);
        return postSync(string, jSONObject);
    }

    @Override
    public Observable<LResponse> reqStuClassList(long clazzId) {
        MyLog.i("[Lc]::Http", "获取班级成员名单,classId=" + clazzId);
        return getSync("/api/v1/platform/users/" + SessionData.getSchoolId() + '/' + clazzId + "/members", null);
    }

    @Override
    public Observable<LResponse> reqStuListBatchControl() {
        long userId = SessionData.getUserId();
        MyLog.i("[Lc]::Http", "老师获取学生个体管控开关状态列表（单独解除、临时解除、单独管控），userId=" + userId);
        return getSync("/api/v1/pub/platform/control/teachers/" + userId + "/student-auths", null);
    }

    @Override
    public void reqTeaClassList(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(SessionData.getUserId()));
        map.put("userType", SessionData.isStudent() ? "1" : "2");
        map.put("isFull", "1");
        requestGetFul("/api/v1/schools/teacher/students/grade/class", map, callback);
    }

    @Override
    public Observable<LResponse> requestControlClassList() {
        StringBuilder sb = new StringBuilder();
        sb.append(url());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("/api/v1/users/%s/classes/teaching", Arrays.copyOf(new Object[]{XhBaseApplication.getXHUserId()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        sb.append(str);
        return requestWithRestfulByRx(LRequest.Builder.url$default(new LRequest.Builder(), sb.toString(), null, 2, null).build());
    }
}
