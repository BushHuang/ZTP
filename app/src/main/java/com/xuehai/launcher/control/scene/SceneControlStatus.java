package com.xuehai.launcher.control.scene;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.event.ForceCheckSceneControlEvent;
import com.xuehai.launcher.common.event.ThirdPartyAppListChangedEvent;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.eyeshield.EyeShieldManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.service.control.SceneInfo;
import com.xuehai.service.control.core.SceneInfoControler;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00120\u0012H\u0002J\u001e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012H\u0002JB\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010H\u0002JB\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010H\u0002J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u001fH\u0002J\u001e\u0010!\u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010#\u001a\u00020\fH\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0007J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002J\u0006\u0010(\u001a\u00020\u001fJ\u001e\u0010)\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012H\u0002J\u0010\u0010*\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020+H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/control/scene/SceneControlStatus;", "", "()V", "MODE_NAME", "", "mCurrentForbiddenAppList", "", "mCurrentSceneControlWhiteList", "mSceneControlLooperTask", "com/xuehai/launcher/control/scene/SceneControlStatus$mSceneControlLooperTask$1", "Lcom/xuehai/launcher/control/scene/SceneControlStatus$mSceneControlLooperTask$1;", "nextExecuteTime", "", "sdf", "Ljava/text/SimpleDateFormat;", "calculateCurrentSceneControlWhiteList", "", "currentEfficientSceneInfoList", "", "calculateLatelySceneControlStatusChangeTime", "time", "sceneInfoList", "Lcom/xuehai/service/control/SceneInfo;", "calculateNeedEnableList", "sceneControlStatus", "", "thirdPartyAppList", "sceneControlWhiteList", "forbiddenAppList", "calculateNeedForbiddenList", "checkSceneControlStatus", "", "executeCheckSceneControlStatus", "executeThisTime", "wholeSceneControlInfoList", "currentTime", "forceRefresh", "event", "Lcom/xuehai/launcher/common/event/ForceCheckSceneControlEvent;", "getForbiddenList", "init", "postNextTime", "thirdPartyAppListChanged", "Lcom/xuehai/launcher/common/event/ThirdPartyAppListChangedEvent;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SceneControlStatus {
    public static final SceneControlStatus INSTANCE = new SceneControlStatus();
    public static final String MODE_NAME = "SceneControlMode";
    private static Set<String> mCurrentForbiddenAppList;
    private static Set<String> mCurrentSceneControlWhiteList;
    private static SceneControlStatus$mSceneControlLooperTask$1 mSceneControlLooperTask;
    private static long nextExecuteTime;
    private static SimpleDateFormat sdf;

    static {
        EventBus.getDefault().register(INSTANCE);
        mCurrentSceneControlWhiteList = new HashSet();
        sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        mSceneControlLooperTask = new LooperTask() {
            @Override
            protected long calculateNextDelay() {
                return SceneControlStatus.nextExecuteTime - System.currentTimeMillis();
            }

            @Override
            public void run() {
                SceneControlStatus.INSTANCE.executeCheckSceneControlStatus();
                EventBus.getDefault().post(EventObject.RefreshSceneControl.INSTANCE);
            }
        };
    }

    private SceneControlStatus() {
    }

    private final Set<String> calculateCurrentSceneControlWhiteList(List<? extends List<String>> currentEfficientSceneInfoList) {
        HashSet hashSet = new HashSet();
        Iterator<? extends List<String>> it = currentEfficientSceneInfoList.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next());
        }
        return hashSet;
    }

    private final long calculateLatelySceneControlStatusChangeTime(long time, List<? extends SceneInfo> sceneInfoList) {
        long jCurrentTimeMillis = System.currentTimeMillis() + Integer.MAX_VALUE;
        for (SceneInfo sceneInfo : sceneInfoList) {
            if (sceneInfo.isValid()) {
                long startAt = sceneInfo.getStartAt();
                if (time <= startAt && startAt < jCurrentTimeMillis) {
                    jCurrentTimeMillis = sceneInfo.getStartAt();
                }
                long endAt = sceneInfo.getEndAt();
                if (time <= endAt && endAt < jCurrentTimeMillis) {
                    jCurrentTimeMillis = sceneInfo.getEndAt();
                }
            }
        }
        return jCurrentTimeMillis;
    }

    private final Set<String> calculateNeedEnableList(boolean sceneControlStatus, Set<String> thirdPartyAppList, Set<String> sceneControlWhiteList, Set<String> forbiddenAppList) {
        if (!sceneControlStatus) {
            return forbiddenAppList == null ? thirdPartyAppList : forbiddenAppList;
        }
        if (forbiddenAppList == null) {
            HashSet hashSet = new HashSet(thirdPartyAppList);
            hashSet.retainAll(sceneControlWhiteList);
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(forbiddenAppList);
        hashSet2.retainAll(sceneControlWhiteList);
        return hashSet2;
    }

    private final Set<String> calculateNeedForbiddenList(boolean sceneControlStatus, Set<String> thirdPartyAppList, Set<String> sceneControlWhiteList, Set<String> forbiddenAppList) {
        if (!sceneControlStatus) {
            return SetsKt.emptySet();
        }
        if (forbiddenAppList == null) {
            HashSet hashSet = new HashSet(thirdPartyAppList);
            hashSet.removeAll(sceneControlWhiteList);
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(thirdPartyAppList);
        hashSet2.removeAll(forbiddenAppList);
        hashSet2.removeAll(sceneControlWhiteList);
        return hashSet2;
    }

    private final void executeCheckSceneControlStatus() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<SceneInfo> sceneControlInfos = SceneInfoControler.getSceneControlInfos();
        Intrinsics.checkNotNullExpressionValue(sceneControlInfos, "getSceneControlInfos()");
        executeThisTime(sceneControlInfos, jCurrentTimeMillis);
        postNextTime(jCurrentTimeMillis, sceneControlInfos);
    }

    private final void executeThisTime(List<? extends SceneInfo> wholeSceneControlInfoList, long currentTime) {
        if (SessionData.getSysAuthority().isSceneControlEnable()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = wholeSceneControlInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                SceneInfo sceneInfo = (SceneInfo) next;
                if (sceneInfo.isValid() && sceneInfo.isInTime(currentTime)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((SceneInfo) it2.next()).getPackageNames());
            }
            Set<String> setCalculateCurrentSceneControlWhiteList = calculateCurrentSceneControlWhiteList(arrayList3);
            Set<String> set = setCalculateCurrentSceneControlWhiteList;
            boolean z = !set.isEmpty();
            MyLog.d("[Lc]::Control", "原情景管控 " + mCurrentSceneControlWhiteList + " , 当前情景管控为 " + setCalculateCurrentSceneControlWhiteList);
            if (Intrinsics.areEqual(setCalculateCurrentSceneControlWhiteList, mCurrentSceneControlWhiteList)) {
                return;
            }
            mCurrentSceneControlWhiteList.clear();
            mCurrentSceneControlWhiteList.addAll(set);
            EyeShieldManager.setEyeShieldStop("SceneControlMode", z);
            MyLog.d("[Lc]::Control", "管控状态变化，当前管控状态: " + z);
            com.xuehai.service.control.scene.SceneControlManager.notifyDataChanged$default(BaseApplication.INSTANCE.getInstance(), null, 2, null);
            Set<String> thirdPartyApps = ApplicationManager.getThirdPartyApps();
            Intrinsics.checkNotNullExpressionValue(thirdPartyApps, "getThirdPartyApps()");
            Set<String> set2 = CollectionsKt.toSet(thirdPartyApps);
            MyLog.d("[Lc]::Control", "情景管控计算:newSceneControlStatus = " + z + " ,thirdPartyAppList = " + set2 + "newSceneControlWhiteList = " + setCalculateCurrentSceneControlWhiteList + " , mCurrentForbiddenAppList = " + mCurrentForbiddenAppList + "  ");
            Set<String> setCalculateNeedForbiddenList = calculateNeedForbiddenList(z, set2, setCalculateCurrentSceneControlWhiteList, mCurrentForbiddenAppList);
            Set<String> setCalculateNeedEnableList = calculateNeedEnableList(z, set2, setCalculateCurrentSceneControlWhiteList, mCurrentForbiddenAppList);
            StringBuilder sb = new StringBuilder();
            sb.append("需要禁用列表");
            sb.append(setCalculateNeedForbiddenList);
            sb.append(" , 需要启用列表");
            sb.append(setCalculateNeedEnableList);
            MyLog.d("[Lc]::Control", sb.toString());
            Iterator<T> it3 = setCalculateNeedForbiddenList.iterator();
            while (it3.hasNext()) {
                PolicyManager.getApplicationPolicyProxy().setDisableApplication((String) it3.next());
            }
            Iterator<T> it4 = setCalculateNeedEnableList.iterator();
            while (it4.hasNext()) {
                PolicyManager.getApplicationPolicyProxy().setEnableApplication((String) it4.next());
            }
            getForbiddenList().addAll(setCalculateNeedForbiddenList);
            getForbiddenList().removeAll(setCalculateNeedEnableList);
            MyLog.d("[Lc]::Control", "当前禁用应用列表：" + mCurrentForbiddenAppList);
        }
    }

    private final Set<String> getForbiddenList() {
        Set<String> set = mCurrentForbiddenAppList;
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        mCurrentForbiddenAppList = hashSet;
        return hashSet;
    }

    private final void postNextTime(long currentTime, List<? extends SceneInfo> wholeSceneControlInfoList) {
        long jCalculateLatelySceneControlStatusChangeTime = calculateLatelySceneControlStatusChangeTime(currentTime, wholeSceneControlInfoList);
        StringBuilder sb = new StringBuilder();
        sb.append("下次检查情景管控状态时间：");
        long j = jCalculateLatelySceneControlStatusChangeTime + 1000;
        sb.append(sdf.format(new Date(j)));
        MyLog.d("[Lc]::Control", sb.toString());
        nextExecuteTime = j;
    }

    public final void checkSceneControlStatus() {
        nextExecuteTime = System.currentTimeMillis();
        TaskPlugins.addLooperTask(mSceneControlLooperTask);
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void forceRefresh(ForceCheckSceneControlEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyLog.d("[Lc]::Control", "收到强制刷新管控事件");
        mCurrentForbiddenAppList = null;
        mCurrentSceneControlWhiteList.clear();
        checkSceneControlStatus();
    }

    public final void init() {
        checkSceneControlStatus();
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void thirdPartyAppListChanged(ThirdPartyAppListChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyLog.d("[Lc]::Control", "收到三方应用列表变更事件");
        HashSet<String> hashSet = new HashSet(event.getOldThirdPartyAppList());
        Set<String> newThirdPartyAppList = event.getNewThirdPartyAppList();
        Intrinsics.checkNotNullExpressionValue(newThirdPartyAppList, "event.newThirdPartyAppList");
        hashSet.removeAll(newThirdPartyAppList);
        for (String str : hashSet) {
            ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
            Intrinsics.checkNotNullExpressionValue(str, "packageName");
            applicationPolicyProxy.setEnableApplication(str);
        }
        Set<String> set = mCurrentForbiddenAppList;
        if (set != null) {
            set.removeAll(hashSet);
        }
        checkSceneControlStatus();
    }
}
