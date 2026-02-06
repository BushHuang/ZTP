package com.xuehai.launcher.data.util.ext;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.concurrent.atomic.AtomicBoolean;

public class SingleLiveEvent<T> extends MutableLiveData<T> {
    private final AtomicBoolean mPending = new AtomicBoolean(false);

    public void lambda$observe$0$SingleLiveEvent(Observer observer, Object obj) {
        if (this.mPending.compareAndSet(true, false)) {
            observer.onChanged(obj);
        }
    }

    @Override
    public void observe(LifecycleOwner lifecycleOwner, final Observer<? super T> observer) {
        super.observe(lifecycleOwner, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                this.f$0.lambda$observe$0$SingleLiveEvent(observer, obj);
            }
        });
    }

    @Override
    public void setValue(T t) {
        this.mPending.set(true);
        super.setValue(t);
    }
}
