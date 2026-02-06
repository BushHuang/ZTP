package com.xuehai.launcher.common.error;

import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.component.MyLog;
import io.reactivex.functions.Consumer;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016R.\u0010\u0004\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00060\u0005j\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/error/RxJavaErrorHandler;", "Lio/reactivex/functions/Consumer;", "", "()V", "catchTypes", "Ljava/util/HashSet;", "Ljava/lang/Class;", "Lkotlin/collections/HashSet;", "accept", "", "t", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RxJavaErrorHandler implements Consumer<Throwable> {
    private final HashSet<Class<? extends Throwable>> catchTypes = SetsKt.hashSetOf(ResponseException.class);

    @Override
    public void accept(Throwable t) throws Throwable {
        if (t == null) {
            throw new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if (!this.catchTypes.contains(t.getClass())) {
            throw t;
        }
        MyLog.e("[Lc]::Error", "Rxjava 未捕获异常，case by " + t);
    }
}
