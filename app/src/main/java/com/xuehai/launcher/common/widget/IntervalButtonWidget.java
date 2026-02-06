package com.xuehai.launcher.common.widget;

import android.text.TextUtils;
import android.widget.TextView;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

public class IntervalButtonWidget {
    private final TextView button;
    private final String defaultText;
    private Disposable disposable;
    private String formatStr;
    private final Observable<Long> observable;

    public IntervalButtonWidget(TextView textView, String str) {
        this(textView, str, 60L);
    }

    public IntervalButtonWidget(TextView textView, String str, final long j) {
        this.formatStr = "重新发送(%ss)";
        this.button = textView;
        this.defaultText = str;
        this.observable = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(1 + j).map(new Function<Long, Long>() {
            @Override
            public Long apply(Long l) throws Exception {
                return Long.valueOf(j - l.longValue());
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    private void updateButton(String str, boolean z) {
        TextView textView = this.button;
        if (textView != null) {
            textView.setText(ZStringUtil.parseString(str));
            this.button.setEnabled(z);
        }
    }

    public boolean isStart() {
        if (this.disposable == null) {
            return false;
        }
        return !r0.isDisposed();
    }

    public void setFormatStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.formatStr = str;
    }

    public void start() {
        this.observable.subscribe(new Observer<Long>() {
            @Override
            public void onComplete() {
                IntervalButtonWidget intervalButtonWidget = IntervalButtonWidget.this;
                intervalButtonWidget.updateButton(intervalButtonWidget.defaultText, true);
            }

            @Override
            public void onError(Throwable th) {
                IntervalButtonWidget intervalButtonWidget = IntervalButtonWidget.this;
                intervalButtonWidget.updateButton(intervalButtonWidget.defaultText, true);
            }

            @Override
            public void onNext(Long l) {
                IntervalButtonWidget intervalButtonWidget = IntervalButtonWidget.this;
                intervalButtonWidget.updateButton(ZStringUtil.format(intervalButtonWidget.formatStr, l), false);
            }

            @Override
            public void onSubscribe(Disposable disposable) {
                IntervalButtonWidget.this.disposable = disposable;
                IntervalButtonWidget intervalButtonWidget = IntervalButtonWidget.this;
                intervalButtonWidget.updateButton(intervalButtonWidget.defaultText, false);
            }
        });
    }

    public void stop() {
        Disposable disposable = this.disposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.disposable.dispose();
        }
        updateButton(this.defaultText, true);
    }
}
