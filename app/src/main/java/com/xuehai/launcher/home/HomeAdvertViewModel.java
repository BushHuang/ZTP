package com.xuehai.launcher.home;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.AppConfiguration;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppUpdateExplain;
import com.xuehai.launcher.common.data.entity.Banner;
import com.xuehai.launcher.common.model.AppModel;
import com.xuehai.launcher.common.model.BannerModel;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.SystemModel;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.library.advert.AdvertEntity;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/home/HomeAdvertViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "advertMessage", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/library/advert/AdvertEntity;", "getAdvertMessage", "()Landroidx/lifecycle/MutableLiveData;", "appModel", "Lcom/xuehai/launcher/common/model/AppModel;", "bannerModel", "Lcom/xuehai/launcher/common/model/BannerModel;", "messageModel", "Lcom/xuehai/launcher/common/model/MessageModel;", "systemModel", "Lcom/xuehai/launcher/common/model/SystemModel;", "updateExplain", "Lcom/xuehai/launcher/common/data/entity/AppUpdateExplain;", "getUpdateExplain", "checkQuestionnaire", "", "checkUpdateExplain", "loadAd", "showUnreadNotification", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HomeAdvertViewModel extends AbsViewModel {
    private final AppModel appModel = ModelFactory.getAppModel();
    private final SystemModel systemModel = ModelFactory.getSystemModel();
    private final MessageModel messageModel = ModelFactory.getMessageModel();
    private final BannerModel bannerModel = ModelFactory.getBannerModel();
    private final MutableLiveData<AdvertEntity> advertMessage = new MutableLiveData<>();
    private final MutableLiveData<AppUpdateExplain> updateExplain = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeAdvertViewModel$loadAd$1", f = "HomeAdvertViewModel.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeAdvertViewModel.this.new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HomeAdvertViewModel.this.checkUpdateExplain();
                HomeAdvertViewModel.this.checkQuestionnaire();
                HomeAdvertViewModel.this.showUnreadNotification();
                ControlMode studentSelectedControlMode$default = ControlModel.DefaultImpls.getStudentSelectedControlMode$default(ModelFactory.getControlModel(), false, 1, null);
                if (studentSelectedControlMode$default != null) {
                    HomeAdvertViewModel homeAdvertViewModel = HomeAdvertViewModel.this;
                    if (studentSelectedControlMode$default.isQWMode()) {
                        Flow<List<Banner>> flowRefresh = homeAdvertViewModel.bannerModel.refresh(studentSelectedControlMode$default.getModeId());
                        this.label = 1;
                        if (FlowKt.collect(flowRefresh, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void checkQuestionnaire() {
        TraceHelper.beginSection("checkQuestionnaire");
        this.systemModel.requestCheckSurvey(new ZCallback<String>() {
            @Override
            public void onCompleted() {
                TraceHelper.endSection("checkQuestionnaire");
            }

            @Override
            public void onNext(String result) {
                AdvertEntity advertEntity = (AdvertEntity) JsonUtil.parseJson(result, AdvertEntity.class);
                if (advertEntity == null || advertEntity.getTotal() <= 0) {
                    return;
                }
                LiveDataExtKt.set(HomeAdvertViewModel.this.getAdvertMessage(), advertEntity);
            }
        });
    }

    private final void checkUpdateExplain() {
        final int versionCode = BaseApplication.INSTANCE.getInstance().getVersionCode();
        TraceHelper.beginSection("checkUpdateExplain");
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AppConfiguration.latelyUpdateExplainVersion();
            }
        }).subscribeOn(ThreadPlugins.multiScheduler()).filter(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return HomeAdvertViewModel.m988checkUpdateExplain$lambda1(versionCode, (String) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeAdvertViewModel.m989checkUpdateExplain$lambda2(this.f$0, (String) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeAdvertViewModel.m990checkUpdateExplain$lambda3(this.f$0, versionCode, (String) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                TraceHelper.endSection("checkUpdateExplain");
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }

    private static final boolean m988checkUpdateExplain$lambda1(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "latelyVersion");
        return Intrinsics.areEqual(str, String.valueOf(i));
    }

    private static final String m989checkUpdateExplain$lambda2(HomeAdvertViewModel homeAdvertViewModel, String str) {
        Intrinsics.checkNotNullParameter(homeAdvertViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        AppInfo appInfo = homeAdvertViewModel.appModel.getAppInfo(BaseApplication.INSTANCE.getInstance().getPackageName());
        String appId = appInfo != null ? appInfo.getAppId() : null;
        return appId == null ? BaseApplication.INSTANCE.getInstance().getAppClientArgs().getDefaultApplicationId() : appId;
    }

    private static final Unit m990checkUpdateExplain$lambda3(final HomeAdvertViewModel homeAdvertViewModel, int i, String str) {
        Intrinsics.checkNotNullParameter(homeAdvertViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "appId");
        homeAdvertViewModel.appModel.reqUpdateInfo(str, i, new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onNext(String result) throws JSONException {
                AppUpdateExplain appUpdateExplain;
                if (result != null) {
                    try {
                        String string = new JSONObject(result).getString("description");
                        if (string == null || (appUpdateExplain = (AppUpdateExplain) JsonUtil.parseJson(string, AppUpdateExplain.class)) == null) {
                            return;
                        }
                        LiveDataExtKt.set(this.this$0.getUpdateExplain(), appUpdateExplain);
                    } catch (Exception unused) {
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    private final void showUnreadNotification() {
        TraceHelper.beginSection("showUnreadNotification");
        MessageModel.DefaultImpls.reqRemoteMessageList$default(this.messageModel, false, 1, null).onExceptionResumeNext(new ObservableSource() {
            @Override
            public final void subscribe(Observer observer) {
                HomeAdvertViewModel.m996showUnreadNotification$lambda5(observer);
            }
        }).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return HomeAdvertViewModel.m997showUnreadNotification$lambda6(this.f$0, (List) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                TraceHelper.endSection("showUnreadNotification");
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }

    private static final void m996showUnreadNotification$lambda5(Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "it");
        CollectionsKt.emptyList();
    }

    private static final ObservableSource m997showUnreadNotification$lambda6(HomeAdvertViewModel homeAdvertViewModel, List list) {
        Intrinsics.checkNotNullParameter(homeAdvertViewModel, "this$0");
        Intrinsics.checkNotNullParameter(list, "it");
        return homeAdvertViewModel.messageModel.showNoReadNotification(BaseApplication.INSTANCE.getInstance());
    }

    public final MutableLiveData<AdvertEntity> getAdvertMessage() {
        return this.advertMessage;
    }

    public final MutableLiveData<AppUpdateExplain> getUpdateExplain() {
        return this.updateExplain;
    }

    public void loadAd() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(null), 2, null);
    }
}
