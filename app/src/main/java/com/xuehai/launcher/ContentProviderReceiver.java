package com.xuehai.launcher;

import com.xh.xhcore.common.util.XhSecretKeyUtils;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.model.AccountModel;
import com.xuehai.launcher.common.model.AppModel;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.box.BoxManager;
import com.xuehai.launcher.data.cache.MessageCache;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.provider.core.CPVDReceiver;
import com.xuehai.provider.core.db.CPVDMessageData;
import com.xuehai.service.ServiceCallback;
import com.xuehai.service.ServiceStatus;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/ContentProviderReceiver;", "Lcom/xuehai/provider/core/CPVDReceiver$BroadcastCallback;", "()V", "onAppCacheUpdate", "", "cacheKey", "", "onLogoutLauncher", "code", "", "msg", "onResourceUpdate", "datacode", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ContentProviderReceiver extends CPVDReceiver.BroadcastCallback {
    private static final void m314onResourceUpdate$lambda0(ServiceStatus serviceStatus) {
        Intrinsics.checkNotNullParameter(serviceStatus, "it");
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new ContentProviderReceiver$onResourceUpdate$1$1(null), 3, null);
    }

    private static final void m315onResourceUpdate$lambda1(JSONObject jSONObject) {
        MyLog.d("[Lc]::MDM", "智通云配置变更，重新远程配置MDM规则");
        ModelFactory.getMdmModel().runConfigurableMdmRules();
    }

    private static final ObservableSource m316onResourceUpdate$lambda2(Long l) {
        Intrinsics.checkNotNullParameter(l, "it");
        return ModelFactory.getFirewallModel().reqFirewallConfigs(l.longValue());
    }

    private static final void m317onResourceUpdate$lambda3() {
        ModelFactory.getFirewallModel().refreshDynamicAppFirewall(0L).subscribe(new MyObserver(null, 1, null));
    }

    private static final void m318onResourceUpdate$lambda4() {
        ModelFactory.getFirewallModel().refreshDynamicAppFirewall(0L).subscribe(new MyObserver(null, 1, null));
    }

    @Override
    public void onAppCacheUpdate(String cacheKey) {
        super.onAppCacheUpdate(cacheKey);
        if (CPVDMessageData.isMessageKey(cacheKey == null ? "" : cacheKey)) {
            MessageCache.INSTANCE.removeMessageCache(cacheKey);
            EventBus.getDefault().post(EventObject.RefreshPageData.INSTANCE);
        }
    }

    @Override
    public void onLogoutLauncher(int code, String msg) {
        super.onLogoutLauncher(code, msg);
        XhSecretKeyUtils.deleteSecretFile();
        AccountModel.DefaultImpls.userLogout$default(ModelFactory.getAccountModel(), false, false, false, 7, null).subscribe(new MyLogoutObserver(null, 1, null));
    }

    @Override
    public void onResourceUpdate(String datacode) {
        super.onResourceUpdate(datacode);
        MyLog.d("[Lc]::Debug", "收到资源同步通知" + datacode);
        if (datacode != null) {
            switch (datacode.hashCode()) {
                case -695889434:
                    if (datacode.equals("CA106004SA1060030001")) {
                        ModelFactory.getResourceUpdateModel().reqConfig(SessionData.getSchoolId()).doOnNext(new Consumer() {
                            @Override
                            public final void accept(Object obj) {
                                ContentProviderReceiver.m315onResourceUpdate$lambda1((JSONObject) obj);
                            }
                        }).subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case -695889433:
                    if (datacode.equals("CA106004SA1060030002")) {
                        ModelFactory.getMdmModel().reqSecretKeyLocalSpecial().subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case -695889432:
                    if (datacode.equals("CA106004SA1060030003")) {
                        EventBus.getDefault().post(EventObject.RefreshStudyDeskBg.INSTANCE);
                        break;
                    }
                    break;
                case -695889404:
                    if (datacode.equals("CA106004SA1060030010")) {
                        EventBus.getDefault().post(EventObject.CountDownUpdateEvent.INSTANCE);
                        break;
                    }
                    break;
                case -695889403:
                    if (datacode.equals("CA106004SA1060030011")) {
                        EventBus.getDefault().post(EventObject.AutoLogReportingEvent.INSTANCE);
                        break;
                    }
                    break;
                case 898215466:
                    if (datacode.equals("CA106004SB1030140001")) {
                        ModelFactory.getAssistModel().requestAssist(null);
                        break;
                    }
                    break;
                case 899138987:
                    if (datacode.equals("CA106004SB1030150001")) {
                        ModelFactory.getControlModel().reqSceneControlDetail(SessionData.getUserId()).subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case 1678009420:
                    if (datacode.equals("CA106004SB1010030001")) {
                        ModelFactory.getUserModel().reqTenants().subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case 1681703504:
                    if (datacode.equals("CA106004SB1010070001") && SessionData.isLogin()) {
                        BoxManager.checkBox(new ServiceCallback.ServerCheck() {
                            @Override
                            public final void onFinish(ServiceStatus serviceStatus) {
                                ContentProviderReceiver.m314onResourceUpdate$lambda0(serviceStatus);
                            }
                        }, false);
                        break;
                    }
                    break;
                case 1681703505:
                    if (datacode.equals("CA106004SB1010070002")) {
                        ModelFactory.getFirewallModel().updateDomainFirewall().subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case 1681703506:
                    if (datacode.equals("CA106004SB1010070003")) {
                        AppModel.DefaultImpls.reqPatchInfos$default(ModelFactory.getAppModel(), null, 1, null).subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case 1681703507:
                    if (datacode.equals("CA106004SB1010070004")) {
                        Observable.just(Long.valueOf(ModelFactory.getVersionModel().getFirewallConfigVersion())).subscribeOn(Schedulers.io()).concatMap(new Function() {
                            @Override
                            public final Object apply(Object obj) {
                                return ContentProviderReceiver.m316onResourceUpdate$lambda2((Long) obj);
                            }
                        }).doFinally(new Action() {
                            @Override
                            public final void run() {
                                ContentProviderReceiver.m317onResourceUpdate$lambda3();
                            }
                        }).subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case 1681703508:
                    if (datacode.equals("CA106004SB1010070005")) {
                        ModelFactory.getAppModel().reqAppModulePermission().subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case 1681703509:
                    if (datacode.equals("CA106004SB1010070006")) {
                        ModelFactory.getFirewallModel().reqFirewallUserAppConfigs().doFinally(new Action() {
                            @Override
                            public final void run() {
                                ContentProviderReceiver.m318onResourceUpdate$lambda4();
                            }
                        }).subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
                case 1706638571:
                    if (datacode.equals("CA106004SB1010130001")) {
                        MessageModel.DefaultImpls.reqRemoteMessageList$default(ModelFactory.getMessageModel(), false, 1, null).subscribe(new MyObserver(null, 1, null));
                        break;
                    }
                    break;
            }
        }
    }
}
