package com.xuehai.launcher.component.utils;

import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SystemClock;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0002J\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000fJ\u0016\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0003J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/component/utils/SafeCheckUtils;", "", "()V", "CHECK_INTERVAL", "", "checkDeviceAdminJob", "Lkotlinx/coroutines/Job;", "checkSafeDirJob", "lastCheckTime", "check", "", "checkExtraDeviceAdmin", "checkKeyguardSecure", "checkSafeDirWarning", "getSafeDir", "", "Lkotlin/Pair;", "", "getShareApps", "", "Landroid/content/pm/ResolveInfo;", "isKeyguardSecure", "", "shouldCheckNow", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SafeCheckUtils {
    private static final long CHECK_INTERVAL = 300000;
    public static final SafeCheckUtils INSTANCE = new SafeCheckUtils();
    private static Job checkDeviceAdminJob;
    private static Job checkSafeDirJob;
    private static long lastCheckTime;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.SafeCheckUtils$checkExtraDeviceAdmin$1", f = "SafeCheckUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Set set;
            List<ComponentName> activeAdmins;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                DevicePolicyManager devicePolicyManager = (DevicePolicyManager) ContextCompat.getSystemService(BaseApplication.INSTANCE.getInstance(), DevicePolicyManager.class);
                boolean z = false;
                if (devicePolicyManager == null || (activeAdmins = devicePolicyManager.getActiveAdmins()) == null) {
                    set = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : activeAdmins) {
                        ComponentName componentName = (ComponentName) obj2;
                        if ((Intrinsics.areEqual("com.xuehai.launcher", componentName.getPackageName()) || Intrinsics.areEqual("com.google.android.gms", componentName.getPackageName())) ? false : true) {
                            arrayList.add(obj2);
                        }
                    }
                    set = CollectionsKt.toSet(arrayList);
                }
                if (set != null && (!set.isEmpty())) {
                    z = true;
                }
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("检测到用户设置了多个设备管理器！ >>> ");
                    Set set2 = set;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((ComponentName) it.next()).getPackageName());
                    }
                    sb.append(CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null));
                    MyLog.saveAppErrorLog(sb.toString());
                }
            } catch (Exception e) {
                MdmLog.e("SafeCheckUtils", "检测设备管理器失败: ", e);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.SafeCheckUtils$checkSafeDirWarning$1", f = "SafeCheckUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Pair<String, String>> safeDir = SafeCheckUtils.INSTANCE.getSafeDir();
            List<Pair<String, String>> list = safeDir;
            if (!(list == null || list.isEmpty())) {
                Iterator<T> it = safeDir.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    MyLog.saveAppErrorLog("检测到用户可能开启了安全文件夹！ >>> " + ((String) pair.getSecond()) + '(' + ((String) pair.getFirst()) + ')');
                }
            }
            return Unit.INSTANCE;
        }
    }

    private SafeCheckUtils() {
    }

    private final void checkExtraDeviceAdmin() {
        Job job = checkDeviceAdminJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        checkDeviceAdminJob = ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(null));
    }

    private final void checkKeyguardSecure() {
        if (isKeyguardSecure()) {
            MyLog.saveAppErrorLog("检测到用户已开启安全锁屏！");
        }
    }

    private final void checkSafeDirWarning() {
        Job job = checkSafeDirJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        checkSafeDirJob = ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(null));
    }

    private final Map<String, ResolveInfo> getShareApps() {
        Intent intent = new Intent("android.intent.action.SEND", (Uri) null);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setType("text/plain");
        List<ResolveInfo> listQueryIntentActivities = BaseApplication.INSTANCE.getInstance().getPackageManager().queryIntentActivities(intent, 0);
        List<ResolveInfo> list = listQueryIntentActivities;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "list");
        List<ResolveInfo> list2 = listQueryIntentActivities;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(((ResolveInfo) obj).activityInfo.packageName, obj);
        }
        return MapsKt.toMutableMap(linkedHashMap);
    }

    private final boolean shouldCheckNow() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis <= lastCheckTime + 300000) {
            return false;
        }
        lastCheckTime = jUptimeMillis;
        return true;
    }

    public final void check() {
        if (ClientConfig.INSTANCE.isStudentClient() && shouldCheckNow()) {
            checkKeyguardSecure();
            checkSafeDirWarning();
            checkExtraDeviceAdmin();
        }
    }

    public final List<Pair<String, String>> getSafeDir() {
        Map<String, ResolveInfo> shareApps = getShareApps();
        if (shareApps == null || shareApps.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ResolveInfo>> it = shareApps.entrySet().iterator();
        while (it.hasNext()) {
            ResolveInfo value = it.next().getValue();
            String str = value.activityInfo.packageName;
            String string = value.loadLabel(BaseApplication.INSTANCE.getInstance().getPackageManager()).toString();
            if (Intrinsics.areEqual("安全文件夹", string) || Intrinsics.areEqual("android", str)) {
                arrayList.add(TuplesKt.to(str, string));
            }
        }
        return arrayList;
    }

    public final boolean isKeyguardSecure() {
        Object systemService = XhApplication.getInstance().getSystemService("keyguard");
        if (systemService != null) {
            return ((KeyguardManager) systemService).isKeyguardSecure();
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.KeyguardManager");
    }
}
