package com.xh.module.taskrewardstu.flutter.channel;

import android.content.Context;
import com.xh.module.taskrewardstu.manager.UserManager;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.util.PlatformUtil;
import com.xh.xhcore.jni.XHCoreJniCache;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001c\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\t*\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/flutter/channel/SignMethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "context", "Landroid/content/Context;", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "(Landroid/content/Context;Lio/flutter/plugin/common/BinaryMessenger;)V", "log", "", "msg", "", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "successWithLog", "obj", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignMethodChannel extends MethodChannel implements MethodChannel.MethodCallHandler {
    private static final String ENCRYPT_KEY = "eptim]q34imt5b]-q04i5q=fdkfjfsadlkjfasdfrt573df4pltoy]-pn965498d";
    private static final String KEY_VERSION = "000";
    private static final String TAG = "SignMethodChannel";
    private final Context context;

    public SignMethodChannel(Context context, BinaryMessenger binaryMessenger) {
        super(binaryMessenger, "com.xh.flutter/sign");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binaryMessenger, "messenger");
        this.context = context;
        setMethodCallHandler(this);
    }

    private final void log(String msg) {
        LogUtils.Companion.i$default(LogUtils.INSTANCE, "SignMethodChannel", msg, null, 4, null);
    }

    private final void successWithLog(MethodChannel.Result result, Object obj, MethodCall methodCall) {
        log("onMethodCall return ->method(" + ((Object) methodCall.method) + ") success(" + obj + ')');
        result.success(obj);
    }

    @Override
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        log("onMethodCall->(method:" + ((Object) call.method) + ",arguments=" + call.arguments + ')');
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1810410064:
                    if (str.equals("getEncryptKey")) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(XHCoreJniCache.getSignKey()[1]);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                            objM1512constructorimpl = null;
                        }
                        String str2 = (String) objM1512constructorimpl;
                        String str3 = str2;
                        if ((str3 == null || StringsKt.isBlank(str3)) || Intrinsics.areEqual(str2, "-1")) {
                            str2 = "eptim]q34imt5b]-q04i5q=fdkfjfsadlkjfasdfrt573df4pltoy]-pn965498d";
                        }
                        successWithLog(result, str2, call);
                        break;
                    }
                    break;
                case -75080655:
                    if (str.equals("getUuid")) {
                        successWithLog(result, UUID.randomUUID().toString(), call);
                        break;
                    }
                    break;
                case 428782959:
                    if (str.equals("getKeyVersion")) {
                        String str4 = (String) ArraysKt.firstOrNull(XHCoreJniCache.getSignKey());
                        String str5 = str4;
                        if ((str5 == null || StringsKt.isBlank(str5)) || Intrinsics.areEqual(str4, "-1")) {
                            str4 = "000";
                        }
                        successWithLog(result, str4, call);
                        break;
                    }
                    break;
                case 859984188:
                    if (str.equals("getUserId")) {
                        successWithLog(result, String.valueOf(UserManager.getInstance().getLongUserId()), call);
                        break;
                    }
                    break;
                case 1047663179:
                    if (str.equals("signError")) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            PlatformUtil.INSTANCE.notifyLogoutPlatform((Integer) call.argument("code"), (String) call.argument("msg"));
                            successWithLog(result, "", call);
                            Result.m1512constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m1512constructorimpl(ResultKt.createFailure(th2));
                            return;
                        }
                    }
                    break;
            }
        }
    }
}
