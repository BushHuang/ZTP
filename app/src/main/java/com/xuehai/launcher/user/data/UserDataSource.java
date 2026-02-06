package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.UserAgreementUrls;
import com.xuehai.launcher.common.data.entity.UserEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.entity.MobileCodeRequest;
import com.xuehai.launcher.db.room.entities.AppEdition;
import com.xuehai.launcher.user.data.entity.MobileCodeVerify;
import com.xuehai.launcher.user.data.entity.ResetAccount;
import com.xuehai.launcher.user.data.entity.ResetPassword;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/user/data/UserDataSource;", "", "Local", "Remote", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface UserDataSource {

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\rH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\rH&J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&J\u001e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH&J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH&J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/user/data/UserDataSource$Local;", "", "deleteAppEditions", "", "getActivatedEdition", "Lcom/xuehai/launcher/db/room/entities/AppEdition;", "getAllAppEditions", "Lkotlinx/coroutines/flow/Flow;", "", "getSelectedEdition", "getTenants", "", "userId", "", "getUserAgreementUrls", "Lcom/xuehai/launcher/common/data/entity/UserAgreementUrls;", "getUserDetail", "Lcom/xuehai/launcher/common/data/entity/UserEntity;", "loadAppEditions", "saveTenants", "tenants", "saveUserAgreementUrls", "urls", "saveUserDetail", "userEntity", "updateAppEditions", "editions", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void deleteAppEditions();

        AppEdition getActivatedEdition();

        Flow<List<AppEdition>> getAllAppEditions();

        AppEdition getSelectedEdition();

        List<String> getTenants(long userId);

        UserAgreementUrls getUserAgreementUrls();

        UserEntity getUserDetail(long userId);

        List<AppEdition> loadAppEditions();

        void saveTenants(long userId, List<String> tenants);

        void saveUserAgreementUrls(UserAgreementUrls urls);

        void saveUserDetail(UserEntity userEntity);

        void updateAppEditions(List<AppEdition> editions);
    }

    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J6\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH&J*\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H&J:\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00192\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J(\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000bH&J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020#H&J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J \u0010%\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030'H&J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030'H&J \u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\n\u001a\u00020,H&J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0006\u001a\u00020\u0007H&J \u00100\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u000203H&J\b\u00104\u001a\u00020\u0003H&J*\u00105\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J\u000e\u00107\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J\u0016\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u00109\u001a\u00020:H&J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000bH&J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u000bH&J\u0010\u0010?\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H&J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u0006\u0010A\u001a\u00020BH&JF\u0010C\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010E\u001a\u0004\u0018\u00010\u000b2\u0006\u0010>\u001a\u0002032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J.\u0010F\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u0006\u0010J\u001a\u00020\u000bH&J\u0016\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u0006\u0010L\u001a\u00020MH&J6\u0010N\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000b2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00192\u0006\u0010P\u001a\u00020#2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH&¨\u0006Q"}, d2 = {"Lcom/xuehai/launcher/user/data/UserDataSource$Remote;", "", "activeAppEdition", "Lcom/xuehai/launcher/common/http/LResponse;", "appEdition", "Lcom/xuehai/launcher/db/room/entities/AppEdition;", "userId", "", "changeBindPhoneInfo", "", "account", "", "captcha", "authCode", "callback", "Lcom/zaze/utils/ZCallback;", "checkPhone", "mobile", "checkWeChatBindingStatus", "Lio/reactivex/Observable;", "sceneId", "modifyPassword", "loginPassword", "newPassword", "tenants", "", "reLoadUserInfoData", "replenishMessage", "userEntity", "Lcom/xuehai/launcher/common/data/entity/UserEntity;", "verifyCode", "reportUseInfo", "json", "reqAppEditions", "needFamilyManager", "", "reqAvatarChoiceList", "reqCompletedCode", "reqNationSchoolCoursesList", "Lkotlinx/coroutines/flow/Flow;", "reqNationSchoolTodoList", "reqSecurityQuestions", "accountName", "reqStudentGraduatedInfo", "Lcom/xuehai/launcher/common/data/entity/Account;", "reqTenants", "reqUserAgreementUrls", "reqUserDetail", "reqUserInfo", "reqUserResourceBooks", "gradeId", "", "reqUserResourceGrades", "reqVerifyCode", "reqWeChatAppSignature", "reqWeChatBindingQrCode", "requestMobileCode", "mobileCodeRequest", "Lcom/xuehai/launcher/data/entity/MobileCodeRequest;", "requestUserAssociations", "tenantCode", "requestUserQrCode", "type", "resetAccount", "Lcom/xuehai/launcher/user/data/entity/ResetAccount;", "resetPassword", "Lcom/xuehai/launcher/user/data/entity/ResetPassword;", "setNewPassword", "loginName", "token", "setUserAvatar", "avatarPath", "avatarMd5", "signProtocols", "bmpUrl", "verifyMobileCode", "verify", "Lcom/xuehai/launcher/user/data/entity/MobileCodeVerify;", "verifySecurityQuestions", "answerList", "isLimit", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        LResponse activeAppEdition(AppEdition appEdition, long userId);

        void changeBindPhoneInfo(String account, String captcha, String authCode, ZCallback<String> callback);

        void checkPhone(String account, String mobile, ZCallback<String> callback);

        Observable<LResponse> checkWeChatBindingStatus(String sceneId, long userId);

        void modifyPassword(String loginPassword, String newPassword, List<String> tenants, ZCallback<String> callback);

        Observable<LResponse> reLoadUserInfoData();

        void replenishMessage(UserEntity userEntity, String verifyCode, ZCallback<String> callback);

        LResponse reportUseInfo(String json);

        LResponse reqAppEditions(long userId, boolean needFamilyManager);

        Observable<LResponse> reqAvatarChoiceList();

        void reqCompletedCode(String mobile, ZCallback<String> callback);

        Flow<LResponse> reqNationSchoolCoursesList();

        Flow<LResponse> reqNationSchoolTodoList();

        void reqSecurityQuestions(String accountName, ZCallback<String> callback);

        Observable<LResponse> reqStudentGraduatedInfo(Account account);

        Observable<LResponse> reqTenants();

        Observable<LResponse> reqUserAgreementUrls();

        Observable<LResponse> reqUserDetail(long userId);

        void reqUserInfo(String account, ZCallback<String> callback);

        LResponse reqUserResourceBooks(int gradeId);

        LResponse reqUserResourceGrades();

        void reqVerifyCode(String account, String mobile, ZCallback<String> callback);

        Observable<LResponse> reqWeChatAppSignature();

        Observable<LResponse> reqWeChatBindingQrCode();

        Observable<LResponse> requestMobileCode(MobileCodeRequest mobileCodeRequest);

        Flow<LResponse> requestUserAssociations(String account, String tenantCode);

        Flow<LResponse> requestUserQrCode(long userId, String type);

        LResponse resetAccount(ResetAccount resetAccount);

        Flow<LResponse> resetPassword(ResetPassword resetPassword);

        void setNewPassword(String loginName, String newPassword, String mobile, String token, int type, ZCallback<String> callback);

        void setUserAvatar(long userId, String avatarPath, String avatarMd5, ZCallback<String> callback);

        Flow<LResponse> signProtocols(String bmpUrl);

        Flow<LResponse> verifyMobileCode(MobileCodeVerify verify);

        void verifySecurityQuestions(String accountName, List<String> answerList, boolean isLimit, ZCallback<String> callback);
    }
}
