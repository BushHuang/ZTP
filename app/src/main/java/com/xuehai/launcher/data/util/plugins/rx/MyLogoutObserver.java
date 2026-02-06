package com.xuehai.launcher.data.util.plugins.rx;

import com.xuehai.launcher.common.constants.error.RestfulError;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.widget.CustomToast;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u000bB\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/data/util/plugins/rx/MyLogoutObserver;", "T", "Lcom/xuehai/launcher/data/util/plugins/rx/MyObserver;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "(Lio/reactivex/disposables/CompositeDisposable;)V", "onError", "", "e", "", "onLogoutError", "Companion", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyLogoutObserver<T> extends MyObserver<T> {
    public static final int CODE_FREQUENT_LOGOUT = 400020003;
    private final CompositeDisposable compositeDisposable;

    public MyLogoutObserver() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MyLogoutObserver(CompositeDisposable compositeDisposable) {
        super(compositeDisposable);
        this.compositeDisposable = compositeDisposable;
    }

    public MyLogoutObserver(CompositeDisposable compositeDisposable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : compositeDisposable);
    }

    private final void onLogoutError(Throwable e) {
        if (e instanceof ResponseException) {
            LResponse response = ((ResponseException) e).getResponse();
            RestfulError restfulError = response.getRestfulError();
            if ((restfulError != null ? restfulError.getCode() : response.getCode()) == 400020003) {
                String msg = restfulError != null ? restfulError.getMsg() : null;
                if (msg == null) {
                    msg = response.getResponseBody();
                }
                CustomToast.showToast(msg);
            }
        }
    }

    @Override
    public void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.onError(e);
        onLogoutError(e);
    }
}
