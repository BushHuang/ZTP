package com.xuehai.launcher.application.applock.unlock;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.model.AppLockModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 12\u00020\u0001:\u00011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\u0006\u0010$\u001a\u00020\"J\u000e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u000eJ \u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0002J\u0010\u0010+\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u000eH\u0002J\b\u0010,\u001a\u00020\"H\u0002J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u000eH\u0002J\u0010\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020\nH\u0002J\b\u00100\u001a\u00020\"H\u0002R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00062"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/AppLockPasswordViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_needVerifyAgain", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "currentStatus", "", "getCurrentStatus", "()Landroidx/lifecycle/MutableLiveData;", "errorText", "", "getErrorText", "firstInput", "getFirstInput", "()Ljava/lang/String;", "setFirstInput", "(Ljava/lang/String;)V", "hintText", "getHintText", "isFinish", "needVerifyAgain", "Landroidx/lifecycle/LiveData;", "getNeedVerifyAgain", "()Landroidx/lifecycle/LiveData;", "objectiveType", "getObjectiveType", "()I", "setObjectiveType", "(I)V", "clearInput", "", "firstInputFinishBury", "initStatus", "inputFinish", "password", "secondInputFinishBury", "consistent", "set", "equal", "secondSetPasswordInputFinish", "setPasswordSuccess", "verifyAppLockPassword", "verifyAppLockPasswordBury", "pass", "verifySuccess", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockPasswordViewModel extends AbsAndroidViewModel {
    public static final int CLOSE_APP_LOCK_PASSWORD = 4;
    public static final int LOCK_STATUS_SET = 2;
    public static final int LOCK_STATUS_VERIFY = 1;
    public static final int OTHER_VERIFY_APP_LOCK_PASSWORD = 5;
    public static final int RESET_APP_LOCK_PASSWORD = 3;
    public static final int SET_APP_LOCK_PASSWORD = 1;
    public static final int VERIFY_APP_LOCK_PASSWORD = 2;
    private final MutableLiveData<Boolean> _needVerifyAgain;
    private final MutableLiveData<Integer> currentStatus;
    private final MutableLiveData<String> errorText;
    private String firstInput;
    private final MutableLiveData<String> hintText;
    private final MutableLiveData<Boolean> isFinish;
    private final LiveData<Boolean> needVerifyAgain;
    private int objectiveType;

    public AppLockPasswordViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.objectiveType = -1;
        this.currentStatus = new MutableLiveData<>();
        this.hintText = new MutableLiveData<>();
        this.errorText = new MutableLiveData<>();
        this.isFinish = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(false);
        this._needVerifyAgain = mutableLiveData;
        this.needVerifyAgain = mutableLiveData;
    }

    private final void clearInput() {
        this.firstInput = null;
        LiveDataExtKt.set(this.hintText, "设置解锁密码");
    }

    private final void firstInputFinishBury() {
        int i = this.objectiveType;
        if (i == 1) {
            BuryDetail.onClick("10060");
        } else if (i == 2) {
            BuryDetail.onClick("10032");
        } else {
            if (i != 3) {
                return;
            }
            BuryDetail.onClick("10044");
        }
    }

    private final void secondInputFinishBury(int consistent, int set, int equal) {
        int i = this.objectiveType;
        if (i == 1) {
            BuryDetail.setAppLockPassword(consistent, set);
        } else if (i == 2) {
            BuryDetail.forgetPasswordSetPassword(consistent, set, equal);
        } else {
            if (i != 3) {
                return;
            }
            BuryDetail.changeAppLockPasswordResult(consistent, set, equal);
        }
    }

    private final boolean secondSetPasswordInputFinish(String password) {
        if (!Intrinsics.areEqual(this.firstInput, password)) {
            secondInputFinishBury(0, 0, 0);
            LiveDataExtKt.set(this.errorText, "*密码不一致，请重新设置");
            return false;
        }
        if (ModelFactory.getAppLockModel().verifyAppLockPassword(password, false).getFirst().booleanValue()) {
            secondInputFinishBury(1, 0, 1);
            LiveDataExtKt.set(this.errorText, "*与旧密码相同，请输入其他密码");
            return false;
        }
        if (this.objectiveType != 1) {
            LiveDataExtKt.set(getProgress(), "密码修改成功");
        } else {
            LiveDataExtKt.set(getProgress(), "密码设置成功");
        }
        secondInputFinishBury(1, 1, 0);
        return true;
    }

    private final void setPasswordSuccess() {
        LiveDataExtKt.set(this.isFinish, true);
    }

    private final boolean verifyAppLockPassword(String password) {
        Pair pairVerifyAppLockPassword$default = AppLockModel.DefaultImpls.verifyAppLockPassword$default(ModelFactory.getAppLockModel(), password, false, 2, null);
        verifyAppLockPasswordBury(((Boolean) pairVerifyAppLockPassword$default.getFirst()).booleanValue() ? 1 : 0);
        if (((Number) pairVerifyAppLockPassword$default.getSecond()).intValue() >= 3) {
            this._needVerifyAgain.postValue(true);
        }
        return ((Boolean) pairVerifyAppLockPassword$default.getFirst()).booleanValue();
    }

    private final void verifyAppLockPasswordBury(int pass) {
        int i = this.objectiveType;
        if (i == 2) {
            BuryDetail.verifyPassword(pass);
            return;
        }
        if (i == 3) {
            BuryDetail.changeAppLockPassword(pass);
        } else if (i == 4) {
            BuryDetail.closeAppLock(pass);
        } else {
            if (i != 5) {
                return;
            }
            BuryDetail.unlockResult(pass);
        }
    }

    private final void verifySuccess() {
        int i = this.objectiveType;
        if (i != 2) {
            if (i == 3) {
                LiveDataExtKt.set(this.currentStatus, 2);
                return;
            } else if (i != 4 && i != 5) {
                return;
            }
        }
        LiveDataExtKt.set(this.isFinish, true);
    }

    public final MutableLiveData<Integer> getCurrentStatus() {
        return this.currentStatus;
    }

    public final MutableLiveData<String> getErrorText() {
        return this.errorText;
    }

    public final String getFirstInput() {
        return this.firstInput;
    }

    public final MutableLiveData<String> getHintText() {
        return this.hintText;
    }

    public final LiveData<Boolean> getNeedVerifyAgain() {
        return this.needVerifyAgain;
    }

    public final int getObjectiveType() {
        return this.objectiveType;
    }

    public final void initStatus() {
        int i = this.objectiveType;
        if (i == 1) {
            LiveDataExtKt.set(this.currentStatus, 2);
        } else if (i == 2 || i == 3 || i == 4 || i == 5) {
            LiveDataExtKt.set(this.currentStatus, 1);
        }
    }

    public final void inputFinish(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        Integer num = (Integer) LiveDataExtKt.get(this.currentStatus);
        if (num != null && num.intValue() == 1) {
            if (verifyAppLockPassword(password)) {
                verifySuccess();
                return;
            } else {
                LiveDataExtKt.set(this.errorText, "*密码错误，请重新输入");
                return;
            }
        }
        if (num != null && num.intValue() == 2) {
            if (TextUtils.isEmpty(this.firstInput)) {
                firstInputFinishBury();
                this.firstInput = password;
                LiveDataExtKt.set(this.hintText, "再次输入解锁密码");
                LiveDataExtKt.set(this.errorText, "");
                return;
            }
            if (!secondSetPasswordInputFinish(password)) {
                clearInput();
            } else {
                ModelFactory.getAppLockModel().settingAppLockPassword(password);
                setPasswordSuccess();
            }
        }
    }

    public final MutableLiveData<Boolean> isFinish() {
        return this.isFinish;
    }

    public final void setFirstInput(String str) {
        this.firstInput = str;
    }

    public final void setObjectiveType(int i) {
        this.objectiveType = i;
    }
}
