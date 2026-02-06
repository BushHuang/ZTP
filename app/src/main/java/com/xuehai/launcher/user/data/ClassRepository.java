package com.xuehai.launcher.user.data;

import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ClassInfoEntity;
import com.xuehai.launcher.common.data.entity.ControlStudentAuthResponse;
import com.xuehai.launcher.common.data.entity.MemberEntity;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.user.data.ClassDataSource;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\rJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\rJ\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\r0\u00152\u0006\u0010\u001b\u001a\u00020\u0010J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015J\u0014\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160!J\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\r0\u0015J\"\u0010$\u001a\u00020\u001f2\u001a\u0010%\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010&j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`'J\"\u0010(\u001a\u00020\u001f2\u001a\u0010%\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010&j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`'R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/user/data/ClassRepository;", "", "()V", "localDataSource", "Lcom/xuehai/launcher/user/data/ClassDataSource$Local;", "remoteDataSource", "Lcom/xuehai/launcher/user/data/ClassDataSource$Remote;", "getAdminClassGrades", "Ljava/util/HashMap;", "", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "Lkotlin/collections/HashMap;", "getAdminClasses", "", "getClassEntity", "classId", "", "getClassList", "getClassMemberList", "Lcom/xuehai/launcher/common/data/entity/MemberEntity;", "onBatchStudentAuthControl", "Lio/reactivex/Observable;", "", "authStatus", "studentIds", "reqStuClassList", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "clazzId", "reqStuListBatchControl", "Lcom/xuehai/launcher/common/data/entity/ControlStudentAuthResponse;", "reqTeaClassList", "", "callback", "Lcom/zaze/utils/ZCallback;", "requestControlClassList", "Lcom/xuehai/launcher/common/data/entity/ClassInfoEntity;", "saveClassList", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "saveClassMemberList", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClassRepository {
    private final ClassDataSource.Local localDataSource = new ClassLocalDataSource();
    private final ClassDataSource.Remote remoteDataSource = new ClassRemoteDataSource();

    private static final String m1285onBatchStudentAuthControl$lambda3(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return lResponse.getResponseBody();
        }
        throw new ResponseException(lResponse);
    }

    private static final List m1286reqStuClassList$lambda0(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return JsonUtil.parseJsonToList(lResponse.getResponseBody(), new TypeToken<List<? extends StudentSimpleInfo>>() {
            }.getType());
        }
        throw new ResponseException(lResponse);
    }

    private static final ControlStudentAuthResponse m1287reqStuListBatchControl$lambda2(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (ControlStudentAuthResponse) JsonUtil.parseJson(lResponse.getResponseBody(), ControlStudentAuthResponse.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final List m1288requestControlClassList$lambda1(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return JsonUtil.parseJsonToList(lResponse.getResponseBody(), new TypeToken<List<? extends ClassInfoEntity>>() {
            }.getType());
        }
        throw new ResponseException(lResponse);
    }

    public final HashMap<Integer, ClassEntity> getAdminClassGrades() {
        return this.localDataSource.getAdminClassGrades();
    }

    public final List<ClassEntity> getAdminClasses() {
        return this.localDataSource.getAdminClasses();
    }

    public final ClassEntity getClassEntity(long classId) {
        return this.localDataSource.getClassEntity(classId);
    }

    public final List<ClassEntity> getClassList() {
        return this.localDataSource.getClassList();
    }

    public final List<MemberEntity> getClassMemberList(long classId) {
        return this.localDataSource.getClassMemberList(classId);
    }

    public final Observable<String> onBatchStudentAuthControl(int authStatus, List<Long> studentIds) {
        Intrinsics.checkNotNullParameter(studentIds, "studentIds");
        Observable map = this.remoteDataSource.onBatchStudentAuthControl(authStatus, studentIds).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ClassRepository.m1285onBatchStudentAuthControl$lambda3((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.onBatch…)\n            }\n        }");
        return map;
    }

    public final Observable<List<StudentSimpleInfo>> reqStuClassList(long clazzId) {
        Observable map = this.remoteDataSource.reqStuClassList(clazzId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ClassRepository.m1286reqStuClassList$lambda0((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqStuC…)\n            }\n        }");
        return map;
    }

    public final Observable<ControlStudentAuthResponse> reqStuListBatchControl() {
        Observable map = this.remoteDataSource.reqStuListBatchControl().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ClassRepository.m1287reqStuListBatchControl$lambda2((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqStuL…)\n            }\n        }");
        return map;
    }

    public final void reqTeaClassList(final ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqTeaClassList(new ZCallback<String>() {
            @Override
            public void onCompleted() {
                callback.onCompleted();
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                callback.onError(errorCode, errorMsg);
            }

            @Override
            public void onNext(String result) {
                callback.onNext(result);
            }

            @Override
            public String preNext(String result) {
                List jsonToList = JsonUtil.parseJsonToList(result, new TypeToken<List<? extends ClassEntity>>() {
                }.getType());
                if (jsonToList != null) {
                    this.localDataSource.saveClassList(new ArrayList<>(jsonToList));
                }
                return result;
            }
        });
    }

    public final Observable<List<ClassInfoEntity>> requestControlClassList() {
        Observable map = this.remoteDataSource.requestControlClassList().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ClassRepository.m1288requestControlClassList$lambda1((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…)\n            }\n        }");
        return map;
    }

    public final void saveClassList(ArrayList<ClassEntity> list) {
        this.localDataSource.saveClassList(list);
    }

    public final void saveClassMemberList(ArrayList<MemberEntity> list) {
        this.localDataSource.saveClassMemberList(list);
    }
}
