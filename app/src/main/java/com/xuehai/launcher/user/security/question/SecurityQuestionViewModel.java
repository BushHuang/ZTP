package com.xuehai.launcher.user.security.question;

import android.app.Application;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.UserEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.UserRepository;
import com.zaze.utils.ZCallback;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010J\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cJ@\u0010\u001d\u001a\u00020\u00172\u001a\u0010\u001e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aj\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b`\u001c2\u001a\u0010\u001f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aj\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b`\u001cH\u0002J\u0006\u0010 \u001a\u00020\u0017J\u0006\u0010!\u001a\u00020\u0017J\u0016\u0010\"\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/user/security/question/SecurityQuestionViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "modifyPassword", "", "getModifyPassword", "()Z", "setModifyPassword", "(Z)V", "needToLogin", "questionsData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/user/security/question/SecurityQuestion;", "getQuestionsData", "()Landroidx/lifecycle/MutableLiveData;", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "commit", "", "securityQuestions", "getQuestions", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "realCommit", "questions", "answers", "replenishFinish", "requestQuestion", "setup", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SecurityQuestionViewModel extends AbsAndroidViewModel {
    private final AccountRepository accountRepository;
    private boolean modifyPassword;
    private boolean needToLogin;
    private final MutableLiveData<List<SecurityQuestion>> questionsData;
    private final UserRepository userRepository;

    public SecurityQuestionViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
        this.questionsData = new MutableLiveData<>();
    }

    private final void realCommit(ArrayList<String> questions, ArrayList<String> answers) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new UserEntity.SecurityQuestionsBean(questions.get(0), answers.get(0)));
        arrayList.add(new UserEntity.SecurityQuestionsBean(questions.get(1), answers.get(1)));
        arrayList.add(new UserEntity.SecurityQuestionsBean(questions.get(2), answers.get(2)));
        UserEntity userEntity = new UserEntity();
        userEntity.setSecurityQuestions(arrayList);
        showProgress("");
        this.userRepository.replenishMessage(userEntity, null, new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(SecurityQuestionViewModel.this.getShowMessage(), LResponse.INSTANCE.buildErrorMessage("补全用户信息失败", errorMsg, errorCode));
                AbsViewModel.hideProgress$default(SecurityQuestionViewModel.this, 0L, 1, null);
                BuryDetail.complementedUserInfoSetQuestionResult("2");
            }

            @Override
            public void onNext(String result) {
                LiveDataExtKt.set(SecurityQuestionViewModel.this.getShowMessage(), SecurityQuestionViewModel.this.getString(R.string.tip_replenish_msg_success));
                BuryDetail.complementedUserInfoSetQuestionResult("1");
                SecurityQuestionViewModel.this.replenishFinish();
            }
        });
    }

    private static final void m1435replenishFinish$lambda6(SecurityQuestionViewModel securityQuestionViewModel) {
        Intrinsics.checkNotNullParameter(securityQuestionViewModel, "this$0");
        LiveDataExtKt.action(securityQuestionViewModel.getFinish());
    }

    public final void commit(List<SecurityQuestion> securityQuestions) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        if (securityQuestions != null) {
            for (SecurityQuestion securityQuestion : securityQuestions) {
                arrayList.add(securityQuestion.getQuestion());
                arrayList2.add(securityQuestion.getAnswer());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (TextUtils.isEmpty((String) it.next())) {
                LiveDataExtKt.set(getShowMessage(), "问题不能为空");
                BuryDetail.complementedUserInfoSetQuestionResult("0");
                return;
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            if (TextUtils.isEmpty((String) it2.next())) {
                LiveDataExtKt.set(getShowMessage(), "答案不能为空");
                BuryDetail.complementedUserInfoSetQuestionResult("0");
                return;
            }
        }
        LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "密保问题的答案很重要噢!\n请认真回答并牢记。", 0, 2, null).positive("已牢记", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                BuryDetail.onClick("10215");
                SecurityQuestionViewModel.this.realCommit(arrayList, arrayList2);
            }
        }), "再看一下", null, 2, null));
    }

    public final boolean getModifyPassword() {
        return this.modifyPassword;
    }

    public final ArrayList<String> getQuestions() throws Resources.NotFoundException {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] stringArray = getApplication().getResources().getStringArray(R.array.security_question);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getApplication<Applicati….array.security_question)");
        CollectionsKt.addAll(arrayList, stringArray);
        return arrayList;
    }

    public final MutableLiveData<List<SecurityQuestion>> getQuestionsData() {
        return this.questionsData;
    }

    public final void replenishFinish() {
        if (!this.modifyPassword) {
            if (this.needToLogin) {
                AccountRepository.userLogout$default(this.accountRepository, false, false, false, 7, null).doOnComplete(new Action() {
                    @Override
                    public final void run() {
                        SecurityQuestionViewModel.m1435replenishFinish$lambda6(this.f$0);
                    }
                }).subscribe(new MyLogoutObserver(getCompositeDisposable()));
                return;
            } else {
                LiveDataExtKt.action(getFinish());
                return;
            }
        }
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/password/modifyByQuestion");
        Bundle bundle = new Bundle();
        bundle.putString("account", SessionData.getAccountName());
        postcardBuild.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcardBuild);
        LiveDataExtKt.action(getFinish());
    }

    public final void requestQuestion() {
        LiveDataExtKt.set(this.questionsData, CollectionsKt.listOf((Object[]) new SecurityQuestion[]{new SecurityQuestion(null, null, 3, null), new SecurityQuestion(null, null, 3, null), new SecurityQuestion(null, null, 3, null)}));
    }

    public final void setModifyPassword(boolean z) {
        this.modifyPassword = z;
    }

    public final void setup(boolean modifyPassword, boolean needToLogin) {
        this.modifyPassword = modifyPassword;
        this.needToLogin = needToLogin;
    }
}
