package com.xuehai.launcher.plugin;

import android.app.Application;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.ShareConfig;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.plugin.ShareApp;
import com.xuehai.open.EntryManager;
import com.xuehai.open.msg.EntryItem;
import com.xuehai.open.msg.SendMessageToXH;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0014J\b\u0010!\u001a\u00020\u001fH\u0002J\u0006\u0010\"\u001a\u00020\u001fJ\u001e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020(J\u0016\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020%J\u0006\u0010-\u001a\u00020\u001fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010¨\u0006."}, d2 = {"Lcom/xuehai/launcher/plugin/EntryViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "bundle", "Landroid/os/Bundle;", "reloadAction", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "Ljava/lang/Void;", "getReloadAction", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "responseData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/open/msg/SendMessageToXH$Resp;", "getResponseData", "()Landroidx/lifecycle/MutableLiveData;", "sendMessageReq", "Lcom/xuehai/open/msg/SendMessageToXH$Req;", "shareAction", "Landroid/content/Intent;", "getShareAction", "supportAppList", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/plugin/ShareApp;", "Lkotlin/collections/ArrayList;", "supportEntriesData", "", "getSupportEntriesData", "createDefault", "handleIntent", "", "intent", "noSupportApp", "reqShareConfig", "share", "packageName", "", "action", "scene", "Lcom/xuehai/launcher/plugin/ShareApp$Scene;", "shareError", "errorCode", "", "errorStr", "userCancel", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EntryViewModel extends AbsAndroidViewModel {
    private Bundle bundle;
    private final SingleLiveEvent<Void> reloadAction;
    private final MutableLiveData<SendMessageToXH.Resp> responseData;
    private SendMessageToXH.Req sendMessageReq;
    private final SingleLiveEvent<Intent> shareAction;
    private final ArrayList<ShareApp> supportAppList;
    private final MutableLiveData<List<ShareApp>> supportEntriesData;

    public EntryViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.supportAppList = new ArrayList<>();
        this.supportEntriesData = new MutableLiveData<>();
        this.shareAction = new SingleLiveEvent<>();
        this.responseData = new MutableLiveData<>();
        this.reloadAction = new SingleLiveEvent<>();
    }

    private final ShareApp createDefault() {
        String mediaType = SendMessageToXH.Req.getMediaType(this.bundle);
        if (mediaType == null) {
            return null;
        }
        switch (mediaType.hashCode()) {
            case -1354571749:
                if (!mediaType.equals("course")) {
                    return null;
                }
                break;
            case -485149584:
                if (!mediaType.equals("homework")) {
                    return null;
                }
                break;
            case -312009999:
                if (!mediaType.equals("answer_card")) {
                    return null;
                }
                break;
            case 3127327:
                if (!mediaType.equals("exam")) {
                    return null;
                }
                break;
            case 100313435:
                if (!mediaType.equals("image")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        ShareApp shareApp = new ShareApp("com.xh.arespunc", "com.xh.arespunc.share");
        shareApp.setAppIcon(ApplicationManager.getAppIcon(shareApp.getPackageName()));
        shareApp.setAppName(ApplicationManager.getAppNameHasDefault(shareApp.getPackageName(), ""));
        ArrayList<ShareApp.Scene> scenes = shareApp.getScenes();
        ShareApp.Scene scene = new ShareApp.Scene("会话", "session");
        scene.setSceneIcon(BitmapFactory.decodeResource(getApplication().getResources(), R.drawable.share_huihua_icon));
        scenes.add(scene);
        return shareApp;
    }

    private final void noSupportApp() {
        shareError(-3, "未找到支持该类型分享的应用");
    }

    private static final void m1146reqShareConfig$lambda7(EntryViewModel entryViewModel) {
        Intrinsics.checkNotNullParameter(entryViewModel, "this$0");
        AbsViewModel.hideProgress$default(entryViewModel, 0L, 1, null);
    }

    public final SingleLiveEvent<Void> getReloadAction() {
        return this.reloadAction;
    }

    public final MutableLiveData<SendMessageToXH.Resp> getResponseData() {
        return this.responseData;
    }

    public final SingleLiveEvent<Intent> getShareAction() {
        return this.shareAction;
    }

    public final MutableLiveData<List<ShareApp>> getSupportEntriesData() {
        return this.supportEntriesData;
    }

    public final void handleIntent(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.bundle = extras;
        SendMessageToXH.Req req = new SendMessageToXH.Req();
        Bundle bundle = this.bundle;
        Intrinsics.checkNotNull(bundle);
        req.fromBundle(bundle);
        this.sendMessageReq = req;
        MyLog.i("[Lc]::", "mediaMessage title : " + req.message.title);
        if (this.sendMessageReq == null) {
            shareError(-1, "没有获取到分享内容");
            return;
        }
        Map<String, EntryItem> allEntries = EntryManager.INSTANCE.getAllEntries(getApplication());
        if (allEntries.isEmpty()) {
            noSupportApp();
            return;
        }
        String mediaType = SendMessageToXH.Req.getMediaType(this.bundle);
        Collection<EntryItem> collectionValues = allEntries.values();
        this.supportAppList.clear();
        for (EntryItem entryItem : collectionValues) {
            ArrayList arrayList = new ArrayList();
            List<EntryItem.Scene> scenes = entryItem.getScenes();
            if (scenes != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : scenes) {
                    if (!Intrinsics.areEqual("all", ((EntryItem.Scene) obj).getType())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (((EntryItem.Scene) obj2).mediaSet().contains(mediaType)) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    arrayList5.add(Boolean.valueOf(arrayList.add((EntryItem.Scene) it.next())));
                }
            }
            if (!arrayList.isEmpty()) {
                ShareApp.Companion companion = ShareApp.INSTANCE;
                EntryItem entryItem2 = new EntryItem();
                entryItem2.setPackageName(entryItem.getPackageName());
                entryItem2.setAction(entryItem.getAction());
                entryItem2.setScenes(arrayList);
                ShareApp shareAppTransform = companion.transform(entryItem2);
                if (shareAppTransform != null) {
                    this.supportAppList.add(shareAppTransform);
                }
            }
        }
        if (this.supportAppList.isEmpty()) {
            ShareApp shareAppCreateDefault = createDefault();
            if (shareAppCreateDefault == null || !ApplicationUtil.isAppInstalled(shareAppCreateDefault.getPackageName())) {
                noSupportApp();
                return;
            }
            this.supportAppList.add(shareAppCreateDefault);
        }
        reqShareConfig();
    }

    public final void reqShareConfig() {
        showProgress("");
        ModelFactory.getSystemModel().reqShareConfig().doFinally(new Action() {
            @Override
            public final void run() {
                EntryViewModel.m1146reqShareConfig$lambda7(this.f$0);
            }
        }).subscribe(new MyObserver<List<? extends ShareConfig>>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                EntryViewModel.this.toastMessage("获取分享配置失败: " + e.getMessage());
                LiveDataExtKt.action(EntryViewModel.this.getReloadAction());
            }

            @Override
            public void onNext(List<? extends ShareConfig> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                HashMap map = new HashMap();
                for (ShareConfig shareConfig : result) {
                    String packageName = shareConfig.getPackageName();
                    List<String> types = shareConfig.getTypes();
                    Intrinsics.checkNotNullExpressionValue(types, "config.types");
                    map.put(packageName, CollectionsKt.toHashSet(types));
                }
                ArrayList<ShareApp> arrayList = new ArrayList(EntryViewModel.this.supportAppList);
                ArrayList arrayList2 = new ArrayList();
                for (ShareApp shareApp : arrayList) {
                    if (map.keySet().contains(shareApp.getPackageName())) {
                        Set set = (Set) map.get(shareApp.getPackageName());
                        Set set2 = set;
                        if (!(set2 == null || set2.isEmpty())) {
                            ArrayList arrayList3 = new ArrayList();
                            for (ShareApp.Scene scene : shareApp.getScenes()) {
                                if (set.contains(scene.getType())) {
                                    arrayList3.add(scene);
                                }
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (true ^ arrayList4.isEmpty()) {
                                shareApp.getScenes().clear();
                                shareApp.getScenes().addAll(arrayList4);
                                arrayList2.add(shareApp);
                            }
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    LiveDataExtKt.set(EntryViewModel.this.getSupportEntriesData(), arrayList2);
                } else {
                    EntryViewModel.this.noSupportApp();
                }
            }
        });
    }

    public final void share(String packageName, String action, ShareApp.Scene scene) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Bundle bundle = this.bundle;
        SendMessageToXH.Req req = this.sendMessageReq;
        if (bundle == null || req == null) {
            return;
        }
        req.scene = scene.getType();
        Intent intent = new Intent(action);
        intent.setPackage(packageName);
        req.toBundle(bundle);
        intent.putExtras(bundle);
        intent.addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 19) {
            intent.addFlags(134217728);
        }
        LiveDataExtKt.set(this.shareAction, intent);
    }

    public final void shareError(int errorCode, String errorStr) {
        Unit unit;
        Intrinsics.checkNotNullParameter(errorStr, "errorStr");
        MyLog.w("[Lc]::", errorStr + '(' + errorCode + ')');
        SendMessageToXH.Req req = this.sendMessageReq;
        if (req != null) {
            SendMessageToXH.Resp resp = new SendMessageToXH.Resp();
            resp.targetApp = req.packageName;
            resp.transaction = req.transaction;
            resp.errorStr = errorStr;
            resp.errorCode = errorCode;
            LiveDataExtKt.set(this.responseData, resp);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            LiveDataExtKt.action(getFinish());
        }
    }

    public final void userCancel() {
        shareError(-2, "用户取消");
    }
}
