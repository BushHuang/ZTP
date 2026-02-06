package com.xuehai.launcher.application.applock.findpassword;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002J\u001e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fJ \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\u0018\u0010\u0017\u001a\u00020\u00072\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/application/applock/findpassword/VerifyFindPasswordAnswerViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "flowFinish", "Landroidx/lifecycle/MutableLiveData;", "", "getFlowFinish", "()Landroidx/lifecycle/MutableLiveData;", "questionList", "", "", "getQuestionList", "isValidUUID", "uuid", "localVerify", "answer1", "answer2", "answer3", "reqCommitAnswer", "", "reqQuestion", "verifyQuestion", "questions", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VerifyFindPasswordAnswerViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<Boolean> flowFinish;
    private final MutableLiveData<List<String>> questionList;

    public VerifyFindPasswordAnswerViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.questionList = new MutableLiveData<>();
        this.flowFinish = new MutableLiveData<>();
    }

    private final boolean isValidUUID(String uuid) {
        if (uuid == null) {
            return false;
        }
        return Pattern.compile("[0-9a-f]{8}(-[0-9a-f]{4}){3}-[0-9a-f]{12}").matcher(uuid).matches();
    }

    private final void reqCommitAnswer(String answer1, String answer2, String answer3) {
        if (!verifyQuestion((List) LiveDataExtKt.get(this.questionList))) {
            LiveDataExtKt.set(getShowMessage(), "找回问题缺失，请退出重试！");
        } else {
            showProgress("");
            ModelFactory.getUserModel().verifySecurityQuestions(SessionData.getAccountName(), CollectionsKt.listOf((Object[]) new String[]{answer1, answer2, answer3}), false, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                    AbsViewModel.hideProgress$default(VerifyFindPasswordAnswerViewModel.this, 0L, 1, null);
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    BuryDetail.forgetpasswordVerifyAnswer(0, errorMsg == null ? "" : errorMsg);
                    LiveDataExtKt.set(VerifyFindPasswordAnswerViewModel.this.getShowMessage(), ZStringUtil.format("验证密码问题失败:\n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
                }

                @Override
                public void onNext(String result) {
                    if (VerifyFindPasswordAnswerViewModel.this.isValidUUID(result)) {
                        BuryDetail.forgetpasswordVerifyAnswer(1, "");
                        LiveDataExtKt.set(VerifyFindPasswordAnswerViewModel.this.getFlowFinish(), true);
                        return;
                    }
                    BuryDetail.forgetpasswordVerifyAnswer(0, result != null ? result : "");
                    LiveDataExtKt.set(VerifyFindPasswordAnswerViewModel.this.getShowMessage(), "验证密码问题失败\n数据解析异常");
                    MyLog.saveAppErrorLog("验证密码问题失败: " + result);
                }
            });
        }
    }

    private final boolean verifyQuestion(List<String> questions) {
        if (questions == null || questions.size() != 3) {
            return false;
        }
        Iterator<T> it = questions.iterator();
        while (it.hasNext()) {
            if (TextUtils.isEmpty((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final MutableLiveData<Boolean> getFlowFinish() {
        return this.flowFinish;
    }

    public final MutableLiveData<List<String>> getQuestionList() {
        return this.questionList;
    }

    public final boolean localVerify(String answer1, String answer2, String answer3) {
        Intrinsics.checkNotNullParameter(answer1, "answer1");
        Intrinsics.checkNotNullParameter(answer2, "answer2");
        Intrinsics.checkNotNullParameter(answer3, "answer3");
        if (TextUtils.isEmpty(answer1) || TextUtils.isEmpty(answer2) || TextUtils.isEmpty(answer3)) {
            LiveDataExtKt.set(getShowMessage(), "请输入完整的答案！");
            return false;
        }
        reqCommitAnswer(answer1, answer2, answer3);
        return true;
    }

    public final void reqQuestion() {
        showProgress("");
        ModelFactory.getUserModel().reqSecurityQuestions(SessionData.getAccountName(), new ZCallback<String>() {
            @Override
            public void onCompleted() {
                AbsViewModel.hideProgress$default(VerifyFindPasswordAnswerViewModel.this, 0L, 1, null);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(VerifyFindPasswordAnswerViewModel.this.getShowMessage(), ZStringUtil.format("获取密码问题失败:\n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
            }

            @Override
            public void onNext(String result) {
                List jsonToList = JsonUtil.parseJsonToList(result, new TypeToken<List<? extends String>>() {
                }.getType());
                if (jsonToList == null || jsonToList.size() != 3) {
                    LiveDataExtKt.set(VerifyFindPasswordAnswerViewModel.this.getShowMessage(), "验证发生错误，请重试！");
                } else {
                    LiveDataExtKt.set(VerifyFindPasswordAnswerViewModel.this.getQuestionList(), jsonToList);
                }
            }
        });
    }
}
