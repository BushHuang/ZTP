package com.xuehai.launcher.data.util;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u001d\b\u0016\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J*\u0010\u0011\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u001e\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/data/util/TextWatchAdapter;", "Landroid/text/TextWatcher;", "()V", "afterTextChangedListener", "Lkotlin/Function1;", "Landroid/text/Editable;", "", "(Lkotlin/jvm/functions/Function1;)V", "listener", "afterTextChanged", "s", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class TextWatchAdapter implements TextWatcher {
    private Function1<? super Editable, Unit> listener;

    public TextWatchAdapter() {
    }

    public TextWatchAdapter(Function1<? super Editable, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "afterTextChangedListener");
        this.listener = function1;
    }

    @Override
    public void afterTextChanged(Editable s) {
        Function1<? super Editable, Unit> function1 = this.listener;
        if (function1 != null) {
            function1.invoke(s);
        }
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }
}
