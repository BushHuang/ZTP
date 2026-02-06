package com.xh.response.libcommon.helper;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0006\b\u0000\u0010\n\u0018\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0087\b¢\u0006\u0002\u0010\rJ'\u0010\u000e\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u0004\u0018\u0001H\n\"\u0006\b\u0000\u0010\n\u0018\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0087\b¢\u0006\u0002\u0010\rJ\u0011\u0010\u0013\u001a\u00020\u0010\"\u0006\b\u0000\u0010\n\u0018\u0001H\u0086\bJ\u0012\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0007J\u001e\u0010\u0016\u001a\u0004\u0018\u0001H\n\"\u0006\b\u0000\u0010\n\u0018\u0001*\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0002\u0010\rJ\f\u0010\u0017\u001a\u00020\f*\u0004\u0018\u00010\u0001R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0018"}, d2 = {"Lcom/xh/response/libcommon/helper/GsonHelper;", "", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "fromJson", "T", "json", "", "(Ljava/lang/String;)Ljava/lang/Object;", "fromJsonJava", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "fromJsonWithError", "gsonTypeOf", "toJson", "src", "fromJsonExt", "toJsonExt", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GsonHelper {
    public static final GsonHelper INSTANCE = new GsonHelper();

    private static final Lazy gson = LazyKt.lazy(new Function0<Gson>() {
        @Override
        public final Gson invoke() {
            return new Gson();
        }
    });

    private GsonHelper() {
    }

    @JvmStatic
    public static final <T> T fromJson(String json) {
        T t;
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson2 = INSTANCE.getGson();
            Intrinsics.needClassReification();
            Type type = new TypeToken<T>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            t = (T) Result.m1512constructorimpl(gson2.fromJson(json, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            t = (T) Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    @JvmStatic
    public static final <T> T fromJsonJava(String json, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) INSTANCE.getGson().fromJson(json, type);
    }

    @JvmStatic
    public static final <T> T fromJsonWithError(String json) throws JsonSyntaxException {
        Gson gson2 = INSTANCE.getGson();
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        return (T) gson2.fromJson(json, type);
    }

    @JvmStatic
    public static final String toJson(Object src) {
        Object objM1512constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(INSTANCE.getGson().toJson(src));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        String str = "";
        if (src != null && (string = src.toString()) != null) {
            str = string;
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = str;
        }
        return (String) objM1512constructorimpl;
    }

    public final <T> T fromJsonExt(String str) {
        T t;
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson2 = INSTANCE.getGson();
            Intrinsics.needClassReification();
            Type type = new TypeToken<T>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            t = (T) Result.m1512constructorimpl(gson2.fromJson(str, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            t = (T) Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public final Gson getGson() {
        return (Gson) gson.getValue();
    }

    public final <T> Type gsonTypeOf() {
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        return type;
    }

    public final String toJsonExt(Object obj) {
        return toJson(obj);
    }
}
