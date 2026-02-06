package com.yzy.http.impl;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.yzy.http.callback.IHttpCallback;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0017\u0010\r\u001a\u00028\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002J$\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH&J\u0017\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0018J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/yzy/http/impl/HttpCallbackImpl;", "T", "Lcom/yzy/http/callback/IHttpCallback;", "autoBean", "", "(Z)V", "callFailure", "", "code", "", "httpMsg", "", "bussMsg", "getJsonData", "json", "(Ljava/lang/String;)Ljava/lang/Object;", "getSuperModelClass", "Ljava/lang/reflect/Type;", "clazz", "Ljava/lang/Class;", "onFailure", "msg", "onSuccess", "t", "(Ljava/lang/Object;)V", "onSuccessData", "result", "parseResponse", "response", "module_http_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class HttpCallbackImpl<T> implements IHttpCallback {
    private final boolean autoBean;

    public HttpCallbackImpl() {
        this(false, 1, null);
    }

    public HttpCallbackImpl(boolean z) {
        this.autoBean = z;
    }

    public HttpCallbackImpl(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    private final T getJsonData(String json) {
        return (T) new Gson().fromJson(json, getSuperModelClass(getClass()));
    }

    private final Type getSuperModelClass(Class<?> clazz) {
        Type genericSuperclass = clazz.getGenericSuperclass();
        if (!(genericSuperclass instanceof ParameterizedType)) {
            throw new RuntimeException("Missing type param");
        }
        Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "superType.actualTypeArguments");
        return actualTypeArguments[0];
    }

    @Override
    public final void callFailure(int code, String httpMsg, String bussMsg) {
        String str = bussMsg;
        if (!(str == null || str.length() == 0)) {
            try {
                JsonElement jsonElement = new JsonParser().parse(bussMsg);
                JsonObject asJsonObject = jsonElement == null ? null : jsonElement.getAsJsonObject();
                if (asJsonObject != null && asJsonObject.has("msg")) {
                    String asString = asJsonObject.get("msg").getAsString();
                    String str2 = asString;
                    if (str2 != null) {
                        boolean z = str2.length() == 0;
                        if (!z) {
                            try {
                                JsonObject asJsonObject2 = new JsonParser().parse(asString).getAsJsonObject();
                                if (asJsonObject2 != null && asJsonObject2.has("msg")) {
                                    String asString2 = asJsonObject2.get("msg").getAsString();
                                    String str3 = asString2;
                                    if (str3 != null) {
                                        boolean z2 = str3.length() == 0;
                                        if (!z2) {
                                            httpMsg = asString2;
                                        }
                                    }
                                }
                                bussMsg = asString;
                            } catch (Exception unused) {
                                httpMsg = asString;
                            }
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        onFailure(code, bussMsg, httpMsg);
    }

    public abstract void onFailure(int code, String httpMsg, String msg);

    public abstract void onSuccess(T t);

    @Override
    public void onSuccessData(String result) {
    }

    @Override
    public final void parseResponse(String response) {
        boolean z = true;
        int asInt = -1;
        try {
            JsonElement jsonElement = new JsonParser().parse(response);
            JsonObject asJsonObject = jsonElement == null ? null : jsonElement.getAsJsonObject();
            boolean z2 = false;
            if (asJsonObject != null && asJsonObject.has("success")) {
                z2 = true;
            }
            if (z2 && asJsonObject.has("code")) {
                boolean asBoolean = asJsonObject.get("success").getAsBoolean();
                asInt = asJsonObject.get("code").getAsInt();
                response = (asBoolean && asInt == 200) ? asJsonObject.get("data").toString() : asJsonObject.get("message").toString();
                z = asBoolean;
            }
        } catch (Exception unused) {
        }
        if (!z) {
            onFailure(asInt, "", response);
        } else if (this.autoBean) {
            onSuccess(getJsonData(response));
        } else {
            onSuccessData(response);
        }
    }
}
