package com.xuehai.launcher.user.vm;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.lifecycle.MutableLiveData;
import com.tencent.mm.opensdk.diffdev.DiffDevOAuthFactory;
import com.tencent.mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.mm.opensdk.diffdev.OAuthListener;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.WxSignatureInfoEntity;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.data.entity.AccountBindRequest;
import com.xuehai.launcher.data.entity.WeChatResultStatus;
import com.xuehai.launcher.data.util.WxHandlerUtils;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.UserRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\tH\u0002J\u0012\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0006\u0010!\u001a\u00020\u001aJ\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/user/vm/UserBindViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "retryAction", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "Lcom/xuehai/launcher/data/entity/WeChatResultStatus;", "getRetryAction", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "sceneId", "", "getSceneId", "()Ljava/lang/String;", "setSceneId", "(Ljava/lang/String;)V", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "weChatBindQrCodeData", "Landroidx/lifecycle/MutableLiveData;", "Landroid/graphics/Bitmap;", "getWeChatBindQrCodeData", "()Landroidx/lifecycle/MutableLiveData;", "loginByAppWeChatQrCode", "", "markBind", "retry", "message", "startShowWeChatCode", "result", "Lcom/xuehai/launcher/common/data/entity/WxSignatureInfoEntity;", "stopWeCode", "weChatQrBind", "authCode", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserBindViewModel extends AbsAndroidViewModel {
    private final AccountRepository accountRepository;
    private final SingleLiveEvent<WeChatResultStatus> retryAction;
    private String sceneId;
    private final UserRepository userRepository;
    private final MutableLiveData<Bitmap> weChatBindQrCodeData;

    public UserBindViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
        this.weChatBindQrCodeData = new MutableLiveData<>();
        this.retryAction = new SingleLiveEvent<>();
    }

    private final void markBind() {
        LiveDataExtKt.action(getFinish());
    }

    private final void retry(WeChatResultStatus message) {
        LiveDataExtKt.set(this.retryAction, message);
    }

    private final void startShowWeChatCode(WxSignatureInfoEntity result) {
        WxHandlerUtils.INSTANCE.auth(result, new OAuthListener() {
            @Override
            public void onAuthFinish(OAuthErrCode errCode, String authCode) {
                Intrinsics.checkNotNullParameter(errCode, "errCode");
                if (errCode == OAuthErrCode.WechatAuth_Err_OK) {
                    if (authCode != null) {
                        UserBindViewModel.this.weChatQrBind(authCode);
                    }
                } else if (errCode == OAuthErrCode.WechatAuth_Err_Timeout) {
                    UserBindViewModel.this.retry(WeChatResultStatus.TIME_OUT);
                } else if (errCode == OAuthErrCode.WechatAuth_Err_Cancel) {
                    UserBindViewModel.this.retry(WeChatResultStatus.CANCEL);
                } else {
                    UserBindViewModel.this.retry(WeChatResultStatus.CODE_ERROR);
                }
                AbsViewModel.hideProgress$default(UserBindViewModel.this, 0L, 1, null);
            }

            @Override
            public void onAuthGotQrcode(String qrcodeImgPath, byte[] imgBuf) {
                AbsViewModel.hideProgress$default(UserBindViewModel.this, 0L, 1, null);
                LiveDataExtKt.set(UserBindViewModel.this.getWeChatBindQrCodeData(), imgBuf != null ? BitmapFactory.decodeByteArray(imgBuf, 0, imgBuf.length) : null);
            }

            @Override
            public void onQrcodeScanned() {
                UserBindViewModel.this.retry(WeChatResultStatus.SCANNED);
                AbsViewModel.hideProgress$default(UserBindViewModel.this, 0L, 1, null);
            }
        });
    }

    private final void weChatQrBind(String authCode) {
        this.accountRepository.bindAccountInfo(AccountBindRequest.INSTANCE.weChatBind(authCode)).subscribe(new MyObserver<Account>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                if (e instanceof ResponseException) {
                    ResponseException responseException = (ResponseException) e;
                    if (responseException.getResponse().getCode() == 400 && StringsKt.contains$default((CharSequence) responseException.getResponse().getResponseBody(), (CharSequence) "已绑定", false, 2, (Object) null)) {
                        UserBindViewModel.this.markBind();
                        return;
                    }
                }
                UserBindViewModel.this.retry(WeChatResultStatus.BIND_ERROR);
                UserBindViewModel userBindViewModel = UserBindViewModel.this;
                String message = e.getMessage();
                if (message == null) {
                    message = "绑定失败";
                }
                userBindViewModel.toastMessage(message);
            }

            @Override
            public void onNext(Account result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                UserBindViewModel.this.toastMessage("绑定成功");
                UserBindViewModel.this.markBind();
            }
        });
    }

    public final SingleLiveEvent<WeChatResultStatus> getRetryAction() {
        return this.retryAction;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public final MutableLiveData<Bitmap> getWeChatBindQrCodeData() {
        return this.weChatBindQrCodeData;
    }

    public final void loginByAppWeChatQrCode() {
        showProgress("加载二维码中");
        this.userRepository.reqWeChatAppSignature().subscribe(new MyObserver<WxSignatureInfoEntity>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                AbsViewModel.hideProgress$default(UserBindViewModel.this, 0L, 1, null);
                UserBindViewModel.this.toastMessage("获取二维码失败: " + e.getMessage());
                UserBindViewModel.this.retry(WeChatResultStatus.CODE_ERROR);
            }

            @Override
            public void onNext(WxSignatureInfoEntity result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                UserBindViewModel.this.startShowWeChatCode(result);
            }
        });
    }

    public final void setSceneId(String str) {
        this.sceneId = str;
    }

    public final void stopWeCode() {
        DiffDevOAuthFactory.getDiffDevOAuth().stopAuth();
    }
}
