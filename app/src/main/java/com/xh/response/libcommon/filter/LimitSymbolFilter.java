package com.xh.response.libcommon.filter;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J:\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/filter/LimitSymbolFilter;", "Landroid/text/InputFilter;", "config", "Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolConfig;", "(Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolConfig;)V", "filter", "", "source", "start", "", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "Companion", "LimitSymbolConfig", "LimitSymbolMaxCount", "LimitSymbolSuccessiveCount", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LimitSymbolFilter implements InputFilter {

    public static final Companion INSTANCE = new Companion(null);
    private final LimitSymbolConfig config;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xh/response/libcommon/filter/LimitSymbolFilter$Companion;", "", "()V", "of", "Landroid/text/InputFilter;", "config", "Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolConfig;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InputFilter of(LimitSymbolConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return new LimitSymbolFilter(config);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J:\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolConfig;", "", "()V", "symbol", "", "getSymbol", "()Ljava/lang/String;", "filter", "", "source", "start", "", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolMaxCount;", "Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolSuccessiveCount;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class LimitSymbolConfig {
        private LimitSymbolConfig() {
        }

        public LimitSymbolConfig(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend);

        public abstract String getSymbol();
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001Bf\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012O\b\u0002\u0010\u0006\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003JP\u0010\u0017\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007HÆ\u0003Jn\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052O\b\u0002\u0010\u0006\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J:\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0016J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\u0016\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001RX\u0010\u0006\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006+"}, d2 = {"Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolMaxCount;", "Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolConfig;", "symbol", "", "maxCount", "", "call", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "alreadyCount", "newCount", "config", "", "(Ljava/lang/String;ILkotlin/jvm/functions/Function3;)V", "getCall", "()Lkotlin/jvm/functions/Function3;", "getMaxCount", "()I", "getSymbol", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "filter", "", "source", "start", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "hashCode", "searchCount", "shortStr", "longStr", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LimitSymbolMaxCount extends LimitSymbolConfig {
        private final Function3<Integer, Integer, LimitSymbolMaxCount, Unit> call;
        private final int maxCount;
        private final String symbol;

        public LimitSymbolMaxCount(String str, int i, Function3<? super Integer, ? super Integer, ? super LimitSymbolMaxCount, Unit> function3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "symbol");
            this.symbol = str;
            this.maxCount = i;
            this.call = function3;
        }

        public LimitSymbolMaxCount(String str, int i, Function3 function3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? null : function3);
        }

        public static LimitSymbolMaxCount copy$default(LimitSymbolMaxCount limitSymbolMaxCount, String str, int i, Function3 function3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = limitSymbolMaxCount.getSymbol();
            }
            if ((i2 & 2) != 0) {
                i = limitSymbolMaxCount.maxCount;
            }
            if ((i2 & 4) != 0) {
                function3 = limitSymbolMaxCount.call;
            }
            return limitSymbolMaxCount.copy(str, i, function3);
        }

        public final String component1() {
            return getSymbol();
        }

        public final int getMaxCount() {
            return this.maxCount;
        }

        public final Function3<Integer, Integer, LimitSymbolMaxCount, Unit> component3() {
            return this.call;
        }

        public final LimitSymbolMaxCount copy(String symbol, int maxCount, Function3<? super Integer, ? super Integer, ? super LimitSymbolMaxCount, Unit> call) {
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            return new LimitSymbolMaxCount(symbol, maxCount, call);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LimitSymbolMaxCount)) {
                return false;
            }
            LimitSymbolMaxCount limitSymbolMaxCount = (LimitSymbolMaxCount) other;
            return Intrinsics.areEqual(getSymbol(), limitSymbolMaxCount.getSymbol()) && this.maxCount == limitSymbolMaxCount.maxCount && Intrinsics.areEqual(this.call, limitSymbolMaxCount.call);
        }

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            int iSearchCount = searchCount(getSymbol(), source.toString());
            if (iSearchCount <= 0) {
                return null;
            }
            int iSearchCount2 = searchCount(getSymbol(), dest.toString());
            if (iSearchCount2 + iSearchCount <= this.maxCount) {
                return null;
            }
            Function3<Integer, Integer, LimitSymbolMaxCount, Unit> function3 = this.call;
            if (function3 != null) {
                function3.invoke(Integer.valueOf(iSearchCount2), Integer.valueOf(iSearchCount), this);
            }
            return "";
        }

        public final Function3<Integer, Integer, LimitSymbolMaxCount, Unit> getCall() {
            return this.call;
        }

        public final int getMaxCount() {
            return this.maxCount;
        }

        @Override
        public String getSymbol() {
            return this.symbol;
        }

        public int hashCode() {
            int iHashCode = ((getSymbol().hashCode() * 31) + this.maxCount) * 31;
            Function3<Integer, Integer, LimitSymbolMaxCount, Unit> function3 = this.call;
            return iHashCode + (function3 == null ? 0 : function3.hashCode());
        }

        public final int searchCount(String shortStr, String longStr) {
            Intrinsics.checkNotNullParameter(shortStr, "shortStr");
            Intrinsics.checkNotNullParameter(longStr, "longStr");
            try {
                Result.Companion companion = Result.INSTANCE;
                int i = 0;
                int iCoerceAtLeast = 0;
                while (true) {
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) longStr, shortStr, iCoerceAtLeast, false, 4, (Object) null);
                    if (iIndexOf$default == -1) {
                        return i;
                    }
                    i++;
                    iCoerceAtLeast = RangesKt.coerceAtLeast(iIndexOf$default + shortStr.length(), 0);
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                    objM1512constructorimpl = 0;
                }
                return ((Number) objM1512constructorimpl).intValue();
            }
        }

        public String toString() {
            return "LimitSymbolMaxCount(symbol=" + getSymbol() + ", maxCount=" + this.maxCount + ", call=" + this.call + ')';
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010Bp\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012O\b\u0002\u0010\b\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\u0002\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JP\u0010\u001c\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0003Jx\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072O\b\u0002\u0010\b\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J:\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0016J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\u0016\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003J\u0016\u0010.\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001RX\u0010\b\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u00061"}, d2 = {"Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolSuccessiveCount;", "Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolConfig;", "symbol", "", "successiveCount", "", "handleIntermediate", "", "call", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "alreadyCount", "newCount", "config", "", "(Ljava/lang/String;IZLkotlin/jvm/functions/Function3;)V", "getCall", "()Lkotlin/jvm/functions/Function3;", "getHandleIntermediate", "()Z", "getSuccessiveCount", "()I", "getSymbol", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "filter", "", "source", "start", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "hashCode", "searchSuccessiveEndCount", "shortStr", "longStr", "searchSuccessiveStartCount", "toString", "Companion", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LimitSymbolSuccessiveCount extends LimitSymbolConfig {

        public static final Companion INSTANCE = new Companion(null);
        private final Function3<Integer, Integer, LimitSymbolSuccessiveCount, Unit> call;
        private final boolean handleIntermediate;
        private final int successiveCount;
        private final String symbol;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/xh/response/libcommon/filter/LimitSymbolFilter$LimitSymbolSuccessiveCount$Companion;", "", "()V", "replaceLineBlanks", "", "input", "successiveCount", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String replaceLineBlanks(String input, int successiveCount) {
                Intrinsics.checkNotNullParameter(input, "input");
                if (successiveCount <= 0) {
                    return StringsKt.replace$default(input, "\n", "", false, 4, (Object) null);
                }
                String strReplaceAll = Pattern.compile("(\r?\n(\\s*\r?\n){" + successiveCount + "})").matcher(input).replaceAll(StringsKt.repeat("\n", successiveCount));
                Intrinsics.checkNotNullExpressionValue(strReplaceAll, "compile(\"(\\r?\\n(\\\\s*\\r?\\…).replaceAll(replaceText)");
                return strReplaceAll;
            }
        }

        public LimitSymbolSuccessiveCount(String str, int i, boolean z, Function3<? super Integer, ? super Integer, ? super LimitSymbolSuccessiveCount, Unit> function3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "symbol");
            this.symbol = str;
            this.successiveCount = i;
            this.handleIntermediate = z;
            this.call = function3;
        }

        public LimitSymbolSuccessiveCount(String str, int i, boolean z, Function3 function3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : function3);
        }

        public static LimitSymbolSuccessiveCount copy$default(LimitSymbolSuccessiveCount limitSymbolSuccessiveCount, String str, int i, boolean z, Function3 function3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = limitSymbolSuccessiveCount.getSymbol();
            }
            if ((i2 & 2) != 0) {
                i = limitSymbolSuccessiveCount.successiveCount;
            }
            if ((i2 & 4) != 0) {
                z = limitSymbolSuccessiveCount.handleIntermediate;
            }
            if ((i2 & 8) != 0) {
                function3 = limitSymbolSuccessiveCount.call;
            }
            return limitSymbolSuccessiveCount.copy(str, i, z, function3);
        }

        public final String component1() {
            return getSymbol();
        }

        public final int getSuccessiveCount() {
            return this.successiveCount;
        }

        public final boolean getHandleIntermediate() {
            return this.handleIntermediate;
        }

        public final Function3<Integer, Integer, LimitSymbolSuccessiveCount, Unit> component4() {
            return this.call;
        }

        public final LimitSymbolSuccessiveCount copy(String symbol, int successiveCount, boolean handleIntermediate, Function3<? super Integer, ? super Integer, ? super LimitSymbolSuccessiveCount, Unit> call) {
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            return new LimitSymbolSuccessiveCount(symbol, successiveCount, handleIntermediate, call);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LimitSymbolSuccessiveCount)) {
                return false;
            }
            LimitSymbolSuccessiveCount limitSymbolSuccessiveCount = (LimitSymbolSuccessiveCount) other;
            return Intrinsics.areEqual(getSymbol(), limitSymbolSuccessiveCount.getSymbol()) && this.successiveCount == limitSymbolSuccessiveCount.successiveCount && this.handleIntermediate == limitSymbolSuccessiveCount.handleIntermediate && Intrinsics.areEqual(this.call, limitSymbolSuccessiveCount.call);
        }

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            Object objM1512constructorimpl;
            Object objM1512constructorimpl2;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            int iSearchSuccessiveStartCount = searchSuccessiveStartCount(getSymbol(), source.toString());
            int i = this.successiveCount;
            if (iSearchSuccessiveStartCount > i) {
                Function3<Integer, Integer, LimitSymbolSuccessiveCount, Unit> function3 = this.call;
                if (function3 != null) {
                    function3.invoke(0, Integer.valueOf(iSearchSuccessiveStartCount), this);
                }
                return "";
            }
            if (iSearchSuccessiveStartCount <= 0) {
                return null;
            }
            if (this.handleIntermediate) {
                if (dstart < dest.length()) {
                    i++;
                }
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                String strSubstring = dest.toString().substring(0, dstart);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                objM1512constructorimpl = Result.m1512constructorimpl(strSubstring);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                objM1512constructorimpl = "";
            }
            int iSearchSuccessiveEndCount = searchSuccessiveEndCount(getSymbol(), (String) objM1512constructorimpl);
            if (iSearchSuccessiveEndCount + iSearchSuccessiveStartCount > i) {
                Function3<Integer, Integer, LimitSymbolSuccessiveCount, Unit> function32 = this.call;
                if (function32 != null) {
                    function32.invoke(Integer.valueOf(iSearchSuccessiveEndCount), Integer.valueOf(iSearchSuccessiveStartCount), this);
                }
                return "";
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                String strSubstring2 = dest.toString().substring(dstart, dest.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                objM1512constructorimpl2 = Result.m1512constructorimpl(strSubstring2);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM1512constructorimpl2 = Result.m1512constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m1518isFailureimpl(objM1512constructorimpl2)) {
                objM1512constructorimpl2 = "";
            }
            int iSearchSuccessiveStartCount2 = searchSuccessiveStartCount(getSymbol(), (String) objM1512constructorimpl2) + iSearchSuccessiveEndCount;
            if (iSearchSuccessiveStartCount2 + iSearchSuccessiveStartCount <= i) {
                return null;
            }
            Function3<Integer, Integer, LimitSymbolSuccessiveCount, Unit> function33 = this.call;
            if (function33 != null) {
                function33.invoke(Integer.valueOf(iSearchSuccessiveStartCount2), Integer.valueOf(iSearchSuccessiveStartCount), this);
            }
            return "";
        }

        public final Function3<Integer, Integer, LimitSymbolSuccessiveCount, Unit> getCall() {
            return this.call;
        }

        public final boolean getHandleIntermediate() {
            return this.handleIntermediate;
        }

        public final int getSuccessiveCount() {
            return this.successiveCount;
        }

        @Override
        public String getSymbol() {
            return this.symbol;
        }

        public int hashCode() {
            int iHashCode = ((getSymbol().hashCode() * 31) + this.successiveCount) * 31;
            boolean z = this.handleIntermediate;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (iHashCode + i) * 31;
            Function3<Integer, Integer, LimitSymbolSuccessiveCount, Unit> function3 = this.call;
            return i2 + (function3 == null ? 0 : function3.hashCode());
        }

        public final int searchSuccessiveEndCount(String shortStr, String longStr) {
            Intrinsics.checkNotNullParameter(shortStr, "shortStr");
            Intrinsics.checkNotNullParameter(longStr, "longStr");
            try {
                Result.Companion companion = Result.INSTANCE;
                int length = shortStr.length();
                int lastIndex = StringsKt.getLastIndex(longStr);
                int i = 0;
                while (lastIndex > 0) {
                    int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) longStr, shortStr, lastIndex, false, 4, (Object) null);
                    lastIndex -= length;
                    if (iLastIndexOf$default != lastIndex + 1) {
                        break;
                    }
                    i++;
                }
                return i;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                    objM1512constructorimpl = 0;
                }
                return ((Number) objM1512constructorimpl).intValue();
            }
        }

        public final int searchSuccessiveStartCount(String shortStr, String longStr) {
            Intrinsics.checkNotNullParameter(shortStr, "shortStr");
            Intrinsics.checkNotNullParameter(longStr, "longStr");
            try {
                Result.Companion companion = Result.INSTANCE;
                int length = shortStr.length();
                int length2 = longStr.length();
                int i = 0;
                for (int i2 = 0; i2 < length2; i2 += length) {
                    if (StringsKt.indexOf$default((CharSequence) longStr, shortStr, i2, false, 4, (Object) null) != i2) {
                        break;
                    }
                    i++;
                }
                return i;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                    objM1512constructorimpl = 0;
                }
                return ((Number) objM1512constructorimpl).intValue();
            }
        }

        public String toString() {
            return "LimitSymbolSuccessiveCount(symbol=" + getSymbol() + ", successiveCount=" + this.successiveCount + ", handleIntermediate=" + this.handleIntermediate + ", call=" + this.call + ')';
        }
    }

    public LimitSymbolFilter(LimitSymbolConfig limitSymbolConfig) {
        Intrinsics.checkNotNullParameter(limitSymbolConfig, "config");
        this.config = limitSymbolConfig;
    }

    @Override
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        return (end <= 0 || !StringsKt.contains$default(source, (CharSequence) this.config.getSymbol(), false, 2, (Object) null)) ? (CharSequence) null : this.config.filter(source, start, end, dest, dstart, dend);
    }
}
