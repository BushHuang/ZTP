package com.xh.response.libcommon.filter;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J:\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/filter/LengthFilter;", "Landroid/text/InputFilter;", "max", "", "call", "Lkotlin/Function1;", "", "(ILkotlin/jvm/functions/Function1;)V", "getCall", "()Lkotlin/jvm/functions/Function1;", "filter", "", "source", "start", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LengthFilter implements InputFilter {
    private final Function1<Integer, Unit> call;
    private final int max;

    public LengthFilter(int i, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "call");
        this.max = i;
        this.call = function1;
    }

    @Override
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        int length = this.max - (dest.length() - (dend - dstart));
        if (length <= 0) {
            this.call.invoke(Integer.valueOf(this.max));
            return "";
        }
        if (length >= end - start) {
            return (CharSequence) null;
        }
        int i = length + start;
        if (Character.isHighSurrogate(source.charAt(i - 1)) && i - 1 == start) {
            this.call.invoke(Integer.valueOf(this.max));
            return "";
        }
        this.call.invoke(Integer.valueOf(this.max));
        return source.subSequence(start, i);
    }

    public final Function1<Integer, Unit> getCall() {
        return this.call;
    }
}
