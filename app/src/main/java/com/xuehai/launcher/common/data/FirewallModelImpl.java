package com.xuehai.launcher.common.data;

import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.data.entity.FirewallRule;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.FirewallModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.firewall.FirewallData;
import com.xuehai.launcher.component.firewall.FirewallManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.source.local.FirewallLocalDataSource;
import com.xuehai.launcher.data.source.remote.FirewallRemoteDataSource;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.manager.ApplicationComponentNameListManager;
import com.zaze.utils.ZCommand;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000bH\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0011\u0010\u0016\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u001c\u001a\u00020\u0012H\u0016J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001bH\u0016J$\u0010!\u001a\u00020\b2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010#j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`$H\u0016J,\u0010!\u001a\u00020\b2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010#j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`$2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u001bH\u0016J\u0010\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/common/data/FirewallModelImpl;", "Lcom/xuehai/launcher/common/model/FirewallModel;", "()V", "localDataSource", "Lcom/xuehai/launcher/data/source/local/FirewallLocalDataSource;", "remoteDataSource", "Lcom/xuehai/launcher/data/source/remote/FirewallRemoteDataSource;", "doFirewallRules", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFirewallRoster", "", "Lcom/xuehai/launcher/common/data/entity/FirewallRoster;", "getAppInterfaceLevelFirewallRoster", "getComponentNameFirewallRoster", "getFirewallConfigs", "Lcom/xuehai/launcher/common/data/entity/FirewallConfig;", "getFirewallRosterLatestVersion", "", "getFirewallRules", "Lcom/xuehai/launcher/common/data/entity/FirewallRule;", "getUsefulFirewallRoster", "initFirewall", "parseAppNewFirewall", "jsonObject", "Lorg/json/JSONObject;", "refreshDynamicAppFirewall", "Lio/reactivex/Observable;", "delay", "reqFirewallConfigs", "version", "reqFirewallRules", "reqFirewallUserAppConfigs", "saveFirewallRoster", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "updateDomainFirewall", "updateFirewall", "packageName", "", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FirewallModelImpl implements FirewallModel {
    private final FirewallLocalDataSource localDataSource = new FirewallLocalDataSource();
    private final FirewallRemoteDataSource remoteDataSource = new FirewallRemoteDataSource();

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.common.data.FirewallModelImpl", f = "FirewallModelImpl.kt", i = {}, l = {198, 201}, m = "doFirewallRules", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FirewallModelImpl.this.doFirewallRules(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.common.data.FirewallModelImpl$doFirewallRules$2", f = "FirewallModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final FirewallData $firewallRules;
        int label;

        AnonymousClass2(FirewallData firewallData, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$firewallRules = firewallData;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$firewallRules, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FirewallManager.INSTANCE.dealFirewallData(this.$firewallRules);
            FirewallManager.INSTANCE.executeFirewall();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.common.data.FirewallModelImpl", f = "FirewallModelImpl.kt", i = {}, l = {192}, m = "initFirewall", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FirewallModelImpl.this.initFirewall(this);
        }
    }

    private final void parseAppNewFirewall(JSONObject jsonObject) {
        if (jsonObject != null) {
            List<? extends FirewallRoster> jsonToList = UtilExtKt.parseJsonToList(jsonObject.optString("applications", ""), FirewallRoster.class);
            List<? extends FirewallRoster> list = jsonToList;
            if (list == null || list.isEmpty()) {
                return;
            }
            ModelFactory.getFirewallModel().saveFirewallRoster(new ArrayList<>(list));
            ApplicationComponentNameListManager.INSTANCE.saveComponentNameToKeepData(jsonToList);
        }
    }

    private static final Unit m517refreshDynamicAppFirewall$lambda10(FirewallData firewallData) {
        Intrinsics.checkNotNullParameter(firewallData, "it");
        FirewallManager.INSTANCE.dealFirewallData(firewallData);
        return Unit.INSTANCE;
    }

    private static final Unit m518refreshDynamicAppFirewall$lambda11(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        FirewallManager.INSTANCE.refreshDynamicAppFirewall(0L);
        return Unit.INSTANCE;
    }

    private static final void m519refreshDynamicAppFirewall$lambda9(ObservableEmitter observableEmitter) {
        Intrinsics.checkNotNullParameter(observableEmitter, "it");
        observableEmitter.onNext(FirewallManager.INSTANCE.loadFirewallData());
        observableEmitter.onComplete();
    }

    private static final Unit m520reqFirewallConfigs$lambda7(FirewallModelImpl firewallModelImpl, LResponse lResponse) {
        Intrinsics.checkNotNullParameter(firewallModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "response");
        MyLog.i("[Lc]::Debug", String.valueOf(lResponse.getResponseBody()));
        if (lResponse.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(lResponse.getResponseBody());
            List<FirewallConfig> jsonToList = UtilExtKt.parseJsonToList(jSONObject.optString("content"), FirewallConfig.class);
            List list = jsonToList;
            if (!(list == null || list.isEmpty())) {
                HashMap map = new HashMap();
                List<FirewallConfig> firewallConfigs = firewallModelImpl.localDataSource.getFirewallConfigs();
                Intrinsics.checkNotNullExpressionValue(firewallConfigs, "localDataSource.getFirewallConfigs()");
                for (FirewallConfig firewallConfig : firewallConfigs) {
                    String firewallId = firewallConfig.getFirewallId();
                    Intrinsics.checkNotNullExpressionValue(firewallId, "it.firewallId");
                    map.put(firewallId, firewallConfig.getId());
                }
                for (FirewallConfig firewallConfig2 : jsonToList) {
                    firewallConfig2.setId((Long) map.get(firewallConfig2.getFirewallId()));
                }
                firewallModelImpl.localDataSource.saveFirewallConfigs(new ArrayList<>(list));
                ModelFactory.getVersionModel().updateFirewallConfigVersion(jSONObject.optLong("changeVersion", 0L));
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit m521reqFirewallRules$lambda4(FirewallModelImpl firewallModelImpl, LResponse lResponse) {
        Intrinsics.checkNotNullParameter(firewallModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "response");
        if (lResponse.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(lResponse.getResponseBody());
            List jsonToList = UtilExtKt.parseJsonToList(jSONObject.optString("networks"), FirewallRule.class);
            List<FirewallRule> listSortedWith = jsonToList != null ? CollectionsKt.sortedWith(jsonToList, new Comparator() {
                @Override
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((FirewallRule) t2).getUpdateAt()), Long.valueOf(((FirewallRule) t).getUpdateAt()));
                }
            }) : null;
            List list = listSortedWith;
            if (list == null || list.isEmpty()) {
                return Unit.INSTANCE;
            }
            HashMap map = new HashMap();
            List<FirewallRule> firewallRules = firewallModelImpl.localDataSource.getFirewallRules();
            Intrinsics.checkNotNullExpressionValue(firewallRules, "localDataSource.getFirewallRules()");
            for (FirewallRule firewallRule : firewallRules) {
                Long id = firewallRule.getId();
                if (id != null) {
                    Intrinsics.checkNotNullExpressionValue(id, "id");
                    long jLongValue = id.longValue();
                    String url = firewallRule.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "it.url");
                    map.put(url, Long.valueOf(jLongValue));
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList<FirewallRule> arrayList = new ArrayList<>();
            for (FirewallRule firewallRule2 : listSortedWith) {
                String url2 = firewallRule2.getUrl();
                if (!hashSet.contains(url2)) {
                    hashSet.add(url2);
                    Long l = (Long) map.get(url2);
                    if (l != null && l.longValue() > 0) {
                        firewallRule2.setId(l);
                    }
                    arrayList.add(firewallRule2);
                }
            }
            if (!arrayList.isEmpty()) {
                firewallModelImpl.localDataSource.saveFirewallRules(arrayList);
                ModelFactory.getVersionModel().updateFirewallRulesVersion(jSONObject.optLong("version", 0L));
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit m522reqFirewallUserAppConfigs$lambda8(FirewallModelImpl firewallModelImpl, LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(firewallModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        MyLog.i("[Lc]::Debug", lResponse.getResponseBody());
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        JSONObject jSONObject = new JSONObject(lResponse.getResponseBody());
        if (SessionData.isStudent()) {
            firewallModelImpl.parseAppNewFirewall(jSONObject);
        }
        return Unit.INSTANCE;
    }

    private static final Long m523updateDomainFirewall$lambda12() {
        return Long.valueOf(ModelFactory.getVersionModel().getFirewallRulesVersion());
    }

    private static final ObservableSource m524updateDomainFirewall$lambda13(Long l) {
        Intrinsics.checkNotNullParameter(l, "it");
        return ModelFactory.getFirewallModel().reqFirewallRules(l.longValue());
    }

    private static final void m525updateDomainFirewall$lambda14() {
        FirewallManager.INSTANCE.executeDomainFirewall();
    }

    @Override
    public Object doFirewallRules(Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            ExecutorCoroutineDispatcher ioDispatcher = ThreadPlugins.INSTANCE.getIoDispatcher();
            FirewallModelImpl$doFirewallRules$firewallRules$1 firewallModelImpl$doFirewallRules$firewallRules$1 = new FirewallModelImpl$doFirewallRules$firewallRules$1(null);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(ioDispatcher, firewallModelImpl$doFirewallRules$firewallRules$1, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        ExecutorCoroutineDispatcher coroutineDispatcher = ThreadPlugins.INSTANCE.getFirewallExecutorStub().getCoroutineDispatcher();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2((FirewallData) objWithContext, null);
        anonymousClass1.label = 2;
        if (BuildersKt.withContext(coroutineDispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override
    public List<FirewallRoster> getAllFirewallRoster() {
        List<FirewallRoster> allFirewallRoster = this.localDataSource.getAllFirewallRoster();
        Intrinsics.checkNotNullExpressionValue(allFirewallRoster, "localDataSource.getAllFirewallRoster()");
        return allFirewallRoster;
    }

    @Override
    public List<FirewallRoster> getAppInterfaceLevelFirewallRoster() {
        List<FirewallRoster> appInterfaceLevelFirewallRoster = this.localDataSource.getAppInterfaceLevelFirewallRoster();
        Intrinsics.checkNotNullExpressionValue(appInterfaceLevelFirewallRoster, "localDataSource.getAppIn…faceLevelFirewallRoster()");
        return appInterfaceLevelFirewallRoster;
    }

    @Override
    public List<FirewallRoster> getComponentNameFirewallRoster() {
        List<FirewallRoster> componentNameFirewallRoster = this.localDataSource.getComponentNameFirewallRoster();
        Intrinsics.checkNotNullExpressionValue(componentNameFirewallRoster, "localDataSource.getComponentNameFirewallRoster()");
        return componentNameFirewallRoster;
    }

    @Override
    public List<FirewallConfig> getFirewallConfigs() {
        List<FirewallConfig> firewallConfigs = this.localDataSource.getFirewallConfigs();
        Intrinsics.checkNotNullExpressionValue(firewallConfigs, "localDataSource.getFirewallConfigs()");
        return firewallConfigs;
    }

    @Override
    public long getFirewallRosterLatestVersion() {
        return this.localDataSource.getFirewallRosterLatestVersion();
    }

    @Override
    public List<FirewallRule> getFirewallRules() {
        List<FirewallRule> firewallRules = this.localDataSource.getFirewallRules();
        Intrinsics.checkNotNullExpressionValue(firewallRules, "localDataSource.getFirewallRules()");
        return firewallRules;
    }

    @Override
    public List<FirewallRoster> getUsefulFirewallRoster() {
        List<FirewallRoster> usefulFirewallRoster = this.localDataSource.getUsefulFirewallRoster();
        Intrinsics.checkNotNullExpressionValue(usefulFirewallRoster, "localDataSource.getUsefulFirewallRoster()");
        return usefulFirewallRoster;
    }

    @Override
    public Object initFirewall(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TraceHelper.beginSection("initFirewall");
            if (ZCommand.isRoot() || DeviceSupportCompat.INSTANCE.isLenovoSupportDevice() || DeviceSupportCompat.INSTANCE.isHuaWeiSupportDevice() || DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                MyLog.i("[Lc]::Firewall", "初始化防火墙");
                anonymousClass1.label = 1;
                if (doFirewallRules(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TraceHelper.endSection("initFirewall");
        return Unit.INSTANCE;
    }

    @Override
    public Observable<Unit> refreshDynamicAppFirewall(long delay) {
        Observable<Unit> map = Observable.create(new ObservableOnSubscribe() {
            @Override
            public final void subscribe(ObservableEmitter observableEmitter) {
                FirewallModelImpl.m519refreshDynamicAppFirewall$lambda9(observableEmitter);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(ThreadPlugins.firewallScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return FirewallModelImpl.m517refreshDynamicAppFirewall$lambda10((FirewallData) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return FirewallModelImpl.m518refreshDynamicAppFirewall$lambda11((Unit) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "create<FirewallData> {\n …Firewall(0)\n            }");
        return map;
    }

    @Override
    public Observable<Unit> reqFirewallConfigs(long version) {
        Observable map = this.remoteDataSource.reqFirewallConfigs(version).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return FirewallModelImpl.m520reqFirewallConfigs$lambda7(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqFire…          }\n            }");
        return map;
    }

    @Override
    public Observable<Unit> reqFirewallRules(long version) {
        Observable map = this.remoteDataSource.reqFirewallRules(version).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return FirewallModelImpl.m521reqFirewallRules$lambda4(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqFire…          }\n            }");
        return map;
    }

    @Override
    public Observable<Unit> reqFirewallUserAppConfigs() {
        Observable map = this.remoteDataSource.reqFirewallUserAppConfigs().observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return FirewallModelImpl.m522reqFirewallUserAppConfigs$lambda8(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqFire…          }\n            }");
        return map;
    }

    @Override
    public void saveFirewallRoster(ArrayList<FirewallRoster> list) {
        this.localDataSource.saveFirewallRoster(list);
    }

    @Override
    public void saveFirewallRoster(ArrayList<FirewallRoster> list, long version) {
        this.localDataSource.saveFirewallRoster(list, version);
    }

    @Override
    public Observable<Unit> updateDomainFirewall() {
        Observable<Unit> observableDoFinally = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return FirewallModelImpl.m523updateDomainFirewall$lambda12();
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return FirewallModelImpl.m524updateDomainFirewall$lambda13((Long) obj);
            }
        }).observeOn(Schedulers.io()).doFinally(new Action() {
            @Override
            public final void run() {
                FirewallModelImpl.m525updateDomainFirewall$lambda14();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDoFinally, "fromCallable {\n         …nFirewall()\n            }");
        return observableDoFinally;
    }

    @Override
    public void updateFirewall(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        FirewallManager.INSTANCE.whenAppChanged(packageName);
    }
}
