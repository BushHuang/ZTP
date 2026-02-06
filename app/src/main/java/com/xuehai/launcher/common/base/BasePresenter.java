package com.xuehai.launcher.common.base;

import com.xh.xhcore.common.base.XhBasePresenter;
import com.xuehai.launcher.common.base.BaseView;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.ZCallback;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0004J\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\u0013H\u0004J\b\u0010\u0016\u001a\u00020\fH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/common/base/BasePresenter;", "T", "Lcom/xuehai/launcher/common/base/BaseView;", "Lcom/xh/xhcore/common/base/XhBasePresenter;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "addDisposables", "", "disposable", "Lio/reactivex/disposables/Disposable;", "attach", "mView", "(Lcom/xuehai/launcher/common/base/BaseView;)V", "createCallback", "Lcom/zaze/utils/ZCallback;", "D", "callback", "detach", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BasePresenter<T extends BaseView> extends XhBasePresenter<T> {
    private CompositeDisposable compositeDisposable;

    protected final void addDisposables(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    @Override
    public void attach(T mView) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        super.attach((BasePresenter<T>) mView);
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.compositeDisposable = new CompositeDisposable();
    }

    protected final <D> ZCallback<D> createCallback(final ZCallback<D> callback) {
        return new ZCallback<D>() {
            @Override
            public String getMessage() {
                return super.getMessage();
            }

            @Override
            public void onCompleted() {
                if (this.mView == null) {
                    MyLog.w("[Lc]::Error", "view content is null (onCompleted)");
                    return;
                }
                ZCallback<D> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onCompleted();
                }
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                if (this.mView == null) {
                    MyLog.w("[Lc]::Error", "view content is null (onError)");
                    return;
                }
                ZCallback<D> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onError(errorCode, errorMsg);
                }
            }

            @Override
            public void onNext(D result) {
                if (this.mView == null) {
                    MyLog.w("[Lc]::Error", "view content is null (onNext)");
                    return;
                }
                ZCallback<D> zCallback = callback;
                if (zCallback != null) {
                    zCallback.onNext(result);
                }
            }

            @Override
            public D preNext(D result) {
                if (this.mView == null) {
                    MyLog.w("[Lc]::Error", "view content is null (preNext)");
                    return (D) super.preNext(result);
                }
                ZCallback<D> zCallback = callback;
                if (zCallback != null) {
                    return zCallback.preNext(result);
                }
                return null;
            }

            @Override
            public void setMessage(String str) {
                super.setMessage(str);
                ZCallback<D> zCallback = callback;
                if (zCallback == null) {
                    return;
                }
                zCallback.setMessage(str);
            }
        };
    }

    @Override
    public void detach() {
        super.detach();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        this.compositeDisposable = compositeDisposable;
    }
}
