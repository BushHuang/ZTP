package com.xuehai.open;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000eH\u0007¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/xuehai/open/OpenUtil;", "", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "parseJson", "T", "json", "", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "readAssetResource", "context", "Landroid/content/Context;", "packageName", "open_release"}, k = 1, mv = {1, 1, 15})
public final class OpenUtil {
    static final KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OpenUtil.class), "gson", "getGson()Lcom/google/gson/Gson;"))};
    public static final OpenUtil INSTANCE = new OpenUtil();

    private static final Lazy gson = LazyKt.lazy(new Function0<Gson>() {
        @Override
        public final Gson invoke() {
            return new GsonBuilder().create();
        }
    });

    private OpenUtil() {
    }

    private final Gson getGson() {
        Lazy lazy = gson;
        KProperty kProperty = $$delegatedProperties[0];
        return (Gson) lazy.getValue();
    }

    @JvmStatic
    public static final <T> T parseJson(String json, Class<T> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        if (json == null) {
            return null;
        }
        try {
            return (T) INSTANCE.getGson().fromJson(json, (Class) clazz);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final String readAssetResource(Context context, String packageName) throws PackageManager.NameNotFoundException, IOException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        try {
            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
            Intrinsics.checkExpressionValueIsNotNull(resourcesForApplication, "context.packageManager\n …rApplication(packageName)");
            AssetManager assets = resourcesForApplication.getAssets();
            Intrinsics.checkExpressionValueIsNotNull(assets, "context.packageManager\n …ation(packageName).assets");
            InputStream inputStreamOpen = assets.open("share.json");
            Intrinsics.checkExpressionValueIsNotNull(inputStreamOpen, "assetManager.open(\"share.json\")");
            return FileUtil.readByBytes(inputStreamOpen).toString();
        } catch (FileNotFoundException unused) {
            return null;
        } catch (Exception e) {
            Log.w("openSDK.", "load share json failed " + packageName + ": ", e);
            return null;
        }
    }
}
