package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.MyQrCode;
import com.xuehai.launcher.common.data.entity.NationSchoolTodoItem;
import com.xuehai.launcher.common.data.entity.WxSignatureInfoEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.entity.UserJoinSchoolApplicationResponse;
import com.xuehai.launcher.db.room.entities.AppEdition;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.xuehai.launcher.db.room.entities.UserResourceBook;
import com.xuehai.launcher.db.room.entities.UserResourceGrade;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H&J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u0003H&J\u001f\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b0\u0003H&J\u0014\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b0\u0003H&J\u0010\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0003H&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003H&J0\u0010\u0019\u001a\"\u0012\u001e\u0012\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000b0\u001a\u0018\u00010\u000b0\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0016\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b0\u0003H&J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH&J\b\u0010\"\u001a\u00020\bH&J\u0019\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u001bH¦@ø\u0001\u0000¢\u0006\u0002\u0010%J\u001c\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00032\u0006\u0010'\u001a\u00020\u0004H&J \u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0+H&J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-H&J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u0002000-H&J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003H&J\u0010\u00102\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J)\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020\b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH&J6\u0010:\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u001b2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010<\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0+H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/xuehai/launcher/common/model/UserModel;", "", "activeAppEdition", "Lkotlinx/coroutines/flow/Flow;", "", "appEdition", "Lcom/xuehai/launcher/db/room/entities/AppEdition;", "deleteAppEditions", "", "getActivatedEdition", "getAllAppEditions", "", "getCountdownStatus", "Lcom/xuehai/launcher/data/CountDown;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyQrCode", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/xuehai/launcher/common/data/entity/MyQrCode;", "getNationSchoolCoursesList", "Lcom/xuehai/launcher/common/data/entity/NationSchoolTodoItem;", "getNationSchoolTodoList", "getUserJoinSchoolStatus", "Lcom/xuehai/launcher/data/entity/UserJoinSchoolApplicationResponse;", "getUserManager", "Lcom/xuehai/launcher/db/room/entities/UserInfo;", "getUserResourceBooksAsFlow", "Lkotlin/Pair;", "", "Lcom/xuehai/launcher/db/room/entities/UserResourceBook;", "gradeId", "", "getUserResourceGradesAsFlow", "Lcom/xuehai/launcher/db/room/entities/UserResourceGrade;", "loadAppEditions", "refreshUserInfo", "reportUseInfo", "json", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reqAppEditions", "needFamilyManager", "reqSecurityQuestions", "accountName", "callback", "Lcom/zaze/utils/ZCallback;", "reqTenants", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "reqWeChatAppSignature", "Lcom/xuehai/launcher/common/data/entity/WxSignatureInfoEntity;", "requestUserQrCode", "selectedAppEdition", "switchCountdownStatus", "id", "", "enabled", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppEditions", "appEditions", "verifySecurityQuestions", "answerList", "isLimit", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface UserModel {
    Flow<Boolean> activeAppEdition(AppEdition appEdition);

    void deleteAppEditions();

    AppEdition getActivatedEdition();

    Flow<List<AppEdition>> getAllAppEditions();

    Object getCountdownStatus(Continuation<? super Flow<? extends List<? extends CountDown>>> continuation);

    SharedFlow<MyQrCode> getMyQrCode();

    Flow<List<NationSchoolTodoItem>> getNationSchoolCoursesList();

    Flow<List<NationSchoolTodoItem>> getNationSchoolTodoList();

    Flow<UserJoinSchoolApplicationResponse> getUserJoinSchoolStatus();

    Flow<UserInfo> getUserManager();

    Flow<List<Pair<String, List<UserResourceBook>>>> getUserResourceBooksAsFlow(int gradeId);

    Flow<List<UserResourceGrade>> getUserResourceGradesAsFlow();

    List<AppEdition> loadAppEditions();

    void refreshUserInfo();

    Object reportUseInfo(String str, Continuation<? super Boolean> continuation);

    Flow<List<AppEdition>> reqAppEditions(boolean needFamilyManager);

    void reqSecurityQuestions(String accountName, ZCallback<String> callback);

    Observable<LResponse> reqTenants();

    Observable<WxSignatureInfoEntity> reqWeChatAppSignature();

    Flow<MyQrCode> requestUserQrCode();

    boolean selectedAppEdition(AppEdition appEdition);

    Object switchCountdownStatus(long j, boolean z, Continuation<? super Flow<? extends CountDown>> continuation);

    void updateAppEditions(List<AppEdition> appEditions);

    void verifySecurityQuestions(String accountName, List<String> answerList, boolean isLimit, ZCallback<String> callback);
}
