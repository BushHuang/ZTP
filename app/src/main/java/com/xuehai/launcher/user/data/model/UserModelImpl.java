package com.xuehai.launcher.user.data.model;

import com.xuehai.launcher.common.data.entity.MyQrCode;
import com.xuehai.launcher.common.data.entity.NationSchoolTodoItem;
import com.xuehai.launcher.common.data.entity.WxSignatureInfoEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.UserModel;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.entity.UserJoinSchoolApplicationResponse;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.AppEdition;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.xuehai.launcher.db.room.entities.UserResourceBook;
import com.xuehai.launcher.db.room.entities.UserResourceGrade;
import com.xuehai.launcher.user.data.UserRepository;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\u0006H\u0016J\u001f\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0014\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000e0\u0006H\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000e0\u0006H\u0016J\u0010\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0006H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006H\u0016J0\u0010\u001c\u001a\"\u0012\u001e\u0012\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000e0\u001d\u0018\u00010\u000e0\u00062\u0006\u0010 \u001a\u00020!H\u0016J\u0016\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000e0\u0006H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0016J\b\u0010%\u001a\u00020\u000bH\u0016J\u0019\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010(J\u001c\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\u00062\u0006\u0010*\u001a\u00020\u0007H\u0016J \u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u001e2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0.H\u0016J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0016J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020300H\u0016J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006H\u0016J\u0010\u00105\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J)\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020\u000b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0016J6\u0010=\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u001e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\u0006\u0010?\u001a\u00020\u00072\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0.H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006@"}, d2 = {"Lcom/xuehai/launcher/user/data/model/UserModelImpl;", "Lcom/xuehai/launcher/common/model/UserModel;", "()V", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "activeAppEdition", "Lkotlinx/coroutines/flow/Flow;", "", "appEdition", "Lcom/xuehai/launcher/db/room/entities/AppEdition;", "deleteAppEditions", "", "getActivatedEdition", "getAllAppEditions", "", "getCountdownStatus", "Lcom/xuehai/launcher/data/CountDown;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyQrCode", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/xuehai/launcher/common/data/entity/MyQrCode;", "getNationSchoolCoursesList", "Lcom/xuehai/launcher/common/data/entity/NationSchoolTodoItem;", "getNationSchoolTodoList", "getUserJoinSchoolStatus", "Lcom/xuehai/launcher/data/entity/UserJoinSchoolApplicationResponse;", "getUserManager", "Lcom/xuehai/launcher/db/room/entities/UserInfo;", "getUserResourceBooksAsFlow", "Lkotlin/Pair;", "", "Lcom/xuehai/launcher/db/room/entities/UserResourceBook;", "gradeId", "", "getUserResourceGradesAsFlow", "Lcom/xuehai/launcher/db/room/entities/UserResourceGrade;", "loadAppEditions", "refreshUserInfo", "reportUseInfo", "json", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reqAppEditions", "needFamilyManager", "reqSecurityQuestions", "accountName", "callback", "Lcom/zaze/utils/ZCallback;", "reqTenants", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "reqWeChatAppSignature", "Lcom/xuehai/launcher/common/data/entity/WxSignatureInfoEntity;", "requestUserQrCode", "selectedAppEdition", "switchCountdownStatus", "id", "", "enabled", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppEditions", "appEditions", "verifySecurityQuestions", "answerList", "isLimit", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserModelImpl implements UserModel {
    private final UserRepository userRepository = new UserRepository();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.data.model.UserModelImpl$reportUseInfo$2", f = "UserModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final String $json;
        int label;

        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$json = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserModelImpl.this.new AnonymousClass2(this.$json, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(UserModelImpl.this.userRepository.reportUseInfo(this.$json));
        }
    }

    @Override
    public Flow<Boolean> activeAppEdition(AppEdition appEdition) {
        Intrinsics.checkNotNullParameter(appEdition, "appEdition");
        return this.userRepository.activeAppEdition(appEdition);
    }

    @Override
    public void deleteAppEditions() {
        this.userRepository.deleteAppEditions();
    }

    @Override
    public AppEdition getActivatedEdition() {
        return this.userRepository.getActivatedEdition();
    }

    @Override
    public Flow<List<AppEdition>> getAllAppEditions() {
        return this.userRepository.getAllAppEditions();
    }

    @Override
    public Object getCountdownStatus(Continuation<? super Flow<? extends List<? extends CountDown>>> continuation) {
        return this.userRepository.getCountdownStatus(continuation);
    }

    @Override
    public SharedFlow<MyQrCode> getMyQrCode() {
        return this.userRepository.getMyQrcode();
    }

    @Override
    public Flow<List<NationSchoolTodoItem>> getNationSchoolCoursesList() {
        return this.userRepository.getNationSchoolCoursesList();
    }

    @Override
    public Flow<List<NationSchoolTodoItem>> getNationSchoolTodoList() {
        return this.userRepository.getNationSchoolTodoList();
    }

    @Override
    public Flow<UserJoinSchoolApplicationResponse> getUserJoinSchoolStatus() {
        return this.userRepository.getUserJoinSchoolStatus();
    }

    @Override
    public Flow<UserInfo> getUserManager() {
        return this.userRepository.getUserManager();
    }

    @Override
    public Flow<List<Pair<String, List<UserResourceBook>>>> getUserResourceBooksAsFlow(int gradeId) {
        return this.userRepository.getUserResourceBooksAsFlow(gradeId);
    }

    @Override
    public Flow<List<UserResourceGrade>> getUserResourceGradesAsFlow() {
        return this.userRepository.getUserResourceGradesAsFlow();
    }

    @Override
    public List<AppEdition> loadAppEditions() {
        return this.userRepository.loadAppEditions();
    }

    @Override
    public void refreshUserInfo() {
        this.userRepository.requestUserInfo().subscribe();
    }

    @Override
    public Object reportUseInfo(String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(ThreadPlugins.INSTANCE.getRequestDispatcher(), new AnonymousClass2(str, null), continuation);
    }

    @Override
    public Flow<List<AppEdition>> reqAppEditions(boolean needFamilyManager) {
        return this.userRepository.reqAppEditions(needFamilyManager);
    }

    @Override
    public void reqSecurityQuestions(String accountName, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.userRepository.reqSecurityQuestions(accountName, callback);
    }

    @Override
    public Observable<LResponse> reqTenants() {
        return this.userRepository.reqTenants();
    }

    @Override
    public Observable<WxSignatureInfoEntity> reqWeChatAppSignature() {
        return this.userRepository.reqWeChatAppSignature();
    }

    @Override
    public Flow<MyQrCode> requestUserQrCode() {
        return this.userRepository.requestUserQrCode();
    }

    @Override
    public boolean selectedAppEdition(AppEdition appEdition) {
        Intrinsics.checkNotNullParameter(appEdition, "appEdition");
        return this.userRepository.selectedAppEdition(appEdition);
    }

    @Override
    public Object switchCountdownStatus(long j, boolean z, Continuation<? super Flow<? extends CountDown>> continuation) {
        return this.userRepository.switchCountdownStatus(j, z, continuation);
    }

    @Override
    public void updateAppEditions(List<AppEdition> appEditions) {
        Intrinsics.checkNotNullParameter(appEditions, "appEditions");
        this.userRepository.updateAppEditions(appEditions);
    }

    @Override
    public void verifySecurityQuestions(String accountName, List<String> answerList, boolean isLimit, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(answerList, "answerList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.userRepository.verifySecurityQuestions(accountName, answerList, isLimit, callback);
    }
}
