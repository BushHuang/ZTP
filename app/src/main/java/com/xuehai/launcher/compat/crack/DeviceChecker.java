package com.xuehai.launcher.compat.crack;

import android.content.Context;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.JsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/compat/crack/DeviceChecker;", "", "()V", "TAG", "", "isDeviceSafely", "", "latelyHitKey", "detectSafely", "", "context", "Landroid/content/Context;", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeviceChecker {
    private static final String TAG = "DeviceChecker";
    private static final String latelyHitKey = "lately_hit_key";
    public static final DeviceChecker INSTANCE = new DeviceChecker();
    private static boolean isDeviceSafely = true;

    private DeviceChecker() {
    }

    private static final void m566detectSafely$lambda6(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "$context");
        TraceHelper.beginSection("detectSafely");
        StringBuilder sb = new StringBuilder();
        final XposedChecker xposedChecker = new XposedChecker();
        xposedChecker.detectByClassLoader();
        xposedChecker.detectByMaps();
        QemuChecker qemuChecker = new QemuChecker();
        qemuChecker.detectEmulator();
        RootChecker rootChecker = new RootChecker();
        rootChecker.detectRoot();
        MultiUserChecker multiUserChecker = new MultiUserChecker(context);
        multiUserChecker.detectMainUser();
        multiUserChecker.detectMultiUser();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ThreadPlugins.runInUIThread$default(new Runnable() {
            @Override
            public final void run() {
                DeviceChecker.m567detectSafely$lambda6$lambda4(xposedChecker, countDownLatch);
            }
        }, 0L, 2, null);
        countDownLatch.await(10000L, TimeUnit.MILLISECONDS);
        sb.append("MultiUser isError " + multiUserChecker.getResult().isError() + " \n");
        sb.append("Emulator isError " + qemuChecker.getResult().isError() + " \n");
        sb.append("Root isError " + rootChecker.getResult().isError() + "  \n");
        sb.append("Xposed isError " + xposedChecker.getResult().isError() + "  \n");
        sb.append((CharSequence) multiUserChecker.getResult().getMessageBuilder());
        sb.append((CharSequence) qemuChecker.getResult().getMessageBuilder());
        sb.append((CharSequence) rootChecker.getResult().getMessageBuilder());
        sb.append((CharSequence) xposedChecker.getResult().getMessageBuilder());
        MyLog.d("DeviceChecker", "check messages: " + ((Object) sb));
        isDeviceSafely = multiUserChecker.getResult().isSafely() && qemuChecker.getResult().isSafely() && rootChecker.getResult().isSafely() && xposedChecker.getResult().isSafely();
        TraceHelper.endSection("detectSafely");
        if (isDeviceSafely) {
            MyLog.i("DeviceChecker", "device is Safely");
            return;
        }
        if (Math.abs(System.currentTimeMillis() - LauncherSPUtil.getUpdateTimeByKey("lately_hit_key")) < 86400000 && !Permission.checkPermission(8192L)) {
            MyLog.i("DeviceChecker", "一天内已上报到过异常！！不必重新上报");
            return;
        }
        HashMap<String, String> allProp = qemuChecker.getAllProp();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : allProp.entrySet()) {
            if ((StringsKt.startsWith$default(entry.getKey(), "init.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "iwc.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "persist.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "service.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "sys.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "gsm.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "debug.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "dev.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "vold.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "ro.security.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "net.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "pm.dexopt.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "dumpstate.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "ro.cfg.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "wifi.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "dalvik.vm.", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "ro.config.dha_", false, 2, (Object) null) || StringsKt.startsWith$default(entry.getKey(), "security.", false, 2, (Object) null)) ? false : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map map = MapsKt.toMap(linkedHashMap);
        sb.append("---- prop ---\n");
        sb.append(String.valueOf(JsonUtil.mapToJson(map)));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "messageBuilder.toString()");
        MyLog.saveAppErrorLog(string);
        LauncherSPUtil.setUpdateTimeByKey("lately_hit_key");
    }

    private static final void m567detectSafely$lambda6$lambda4(XposedChecker xposedChecker, CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(xposedChecker, "$xposedChecker");
        Intrinsics.checkNotNullParameter(countDownLatch, "$countDownLatch");
        xposedChecker.detectByStackTrace();
        countDownLatch.countDown();
    }

    public final void detectSafely(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isDeviceSafely) {
            ThreadPlugins.runInWorkThread$default(new Runnable() {
                @Override
                public final void run() throws Throwable {
                    DeviceChecker.m566detectSafely$lambda6(context);
                }
            }, 0L, 2, null);
        } else {
            MyLog.w("DeviceChecker", "当前设备已被检测到不安全，不必重新检测！！");
        }
    }
}
