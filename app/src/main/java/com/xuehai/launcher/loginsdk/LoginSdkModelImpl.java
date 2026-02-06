package com.xuehai.launcher.loginsdk;

import android.app.Activity;
import com.iflytek.oauth.EduOauth;
import com.iflytek.oauth.IUIListener;
import com.xuehai.launcher.common.model.LoginSdkModel;
import com.xuehai.launcher.component.MyLog;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/loginsdk/LoginSdkModelImpl;", "Lcom/xuehai/launcher/common/model/LoginSdkModel;", "()V", "TAG", "", "toLogin", "", "activity", "Landroid/app/Activity;", "callback", "Lcom/xuehai/launcher/common/model/LoginSdkModel$OnLoginCallback;", "toLoginTY", "Lcom/xuehai/launcher/common/model/LoginSdkModel$OnTYLoginCallback;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginSdkModelImpl implements LoginSdkModel {
    private final String TAG = "LoginSdkModelImpl";

    @Override
    public void toLogin(Activity activity, final LoginSdkModel.OnLoginCallback callback) {
        EduOauth.getInstance().loginH5(activity, new IUIListener() {
            @Override
            public void onLoginComplete(String data) {
                LoginSdkModel.OnLoginCallback onLoginCallback = callback;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    JSONObject jSONObject = new JSONObject(data);
                    if (Intrinsics.areEqual(jSONObject.optString("code"), "1")) {
                        String strOptString = jSONObject.optString("data");
                        if (onLoginCallback != null) {
                            onLoginCallback.onSuccess(strOptString);
                        }
                    }
                    Result.m1512constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override
            public void onLoginFailed(String p0) {
                MyLog.e(this.TAG, "登录失败:" + p0);
            }
        });
    }

    @Override
    public void toLoginTY(Activity activity, LoginSdkModel.OnTYLoginCallback callback) {
        TYLogin.INSTANCE.getInstance().startLogin(activity, callback);
    }
}
