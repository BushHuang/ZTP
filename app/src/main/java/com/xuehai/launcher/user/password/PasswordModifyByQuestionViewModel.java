package com.xuehai.launcher.user.password;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.user.data.UserRepository;
import com.zaze.utils.ZCallback;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\bJ&\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordModifyByQuestionViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "questionListData", "Landroidx/lifecycle/MutableLiveData;", "", "", "getQuestionListData", "()Landroidx/lifecycle/MutableLiveData;", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "verifyCodeData", "getVerifyCodeData", "reqStudentQuestion", "", "account", "reqVerifyStuAnswer", "answer1", "answer2", "answer3", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PasswordModifyByQuestionViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<List<String>> questionListData;
    private final UserRepository userRepository;
    private final MutableLiveData<String> verifyCodeData;

    public PasswordModifyByQuestionViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.questionListData = new MutableLiveData<>();
        this.verifyCodeData = new MutableLiveData<>();
    }

    public final MutableLiveData<List<String>> getQuestionListData() {
        return this.questionListData;
    }

    public final MutableLiveData<String> getVerifyCodeData() {
        return this.verifyCodeData;
    }

    public final void reqStudentQuestion(String account) {
        String str = account;
        if (str == null || str.length() == 0) {
            return;
        }
        showProgress("获取安全问题");
        this.userRepository.reqSecurityQuestions(account, new ZCallback<String>() {
            @Override
            public void onCompleted() {
                AbsViewModel.hideProgress$default(PasswordModifyByQuestionViewModel.this, 0L, 1, null);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(PasswordModifyByQuestionViewModel.this.getShowMessage(), LResponse.INSTANCE.buildErrorMessage("获取密码问题失败", errorMsg, errorCode));
            }

            @Override
            public void onNext(String result) {
                List jsonToList = UtilExtKt.parseJsonToList(result, String.class);
                if (jsonToList == null || jsonToList.size() != 3) {
                    LiveDataExtKt.set(PasswordModifyByQuestionViewModel.this.getShowMessage(), "获取密码问题失败:\n 内容格式不正确");
                } else {
                    LiveDataExtKt.set(PasswordModifyByQuestionViewModel.this.getQuestionListData(), jsonToList);
                }
            }
        });
    }

    public final void reqVerifyStuAnswer(String account, String answer1, String answer2, String answer3) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(answer1, "answer1");
        Intrinsics.checkNotNullParameter(answer2, "answer2");
        Intrinsics.checkNotNullParameter(answer3, "answer3");
        BuryDetail.onClick("10205");
        if (TextUtils.isEmpty(answer1) || TextUtils.isEmpty(answer2) || TextUtils.isEmpty(answer3)) {
            LiveDataExtKt.set(getShowMessage(), "请输入完整的答案！");
            BuryDetail.forgetPasswordAnswerQuestionError("0");
            return;
        }
        showProgress("校验密码问题");
        ArrayList arrayList = new ArrayList();
        arrayList.add(answer1);
        arrayList.add(answer2);
        arrayList.add(answer3);
        this.userRepository.verifySecurityQuestions(account, arrayList, true, new ZCallback<String>() {
            @Override
            public void onCompleted() {
                AbsViewModel.hideProgress$default(PasswordModifyByQuestionViewModel.this, 0L, 1, null);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(PasswordModifyByQuestionViewModel.this.getShowMessage(), LResponse.INSTANCE.buildErrorMessage("验证密码问题失败", errorMsg, errorCode));
            }

            @Override
            public void onNext(String result) {
                LiveDataExtKt.set(PasswordModifyByQuestionViewModel.this.getVerifyCodeData(), result);
            }
        });
    }
}
