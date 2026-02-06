package com.xuehai.message.utils;

public abstract class PushCallback<D> {
    public abstract void onCompleted();

    public void onError(int i, String str) {
    }

    public abstract void onNext(D d);

    public D preNext(D d) {
        return d;
    }
}
