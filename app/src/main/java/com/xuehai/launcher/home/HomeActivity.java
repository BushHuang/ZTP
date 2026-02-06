package com.xuehai.launcher.home;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.xuehai.launcher.advert.AdvertActivity;
import com.xuehai.launcher.application.storage.AutoLogReportManager;
import com.xuehai.launcher.application.util.AppUpdateManager;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppUpdateExplain;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.common.data.entity.HomePage;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.event.LicenseEvent;
import com.xuehai.launcher.common.event.LogoutEvent;
import com.xuehai.launcher.common.event.TokenRefreshEvent;
import com.xuehai.launcher.common.model.AssistModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.dialog.CustomDialog;
import com.xuehai.launcher.common.widget.dialog.DialogFactory;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.receiver.ScreenReceiver;
import com.xuehai.launcher.component.receiver.ScreenState;
import com.xuehai.launcher.component.utils.SafeCheckUtils;
import com.xuehai.launcher.control.ControlAppManager;
import com.xuehai.launcher.data.PlatformUpdateEvent;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.CheckDataUtil;
import com.xuehai.launcher.data.util.DialogUtil;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.home.HomeActivity;
import com.xuehai.launcher.home.MyTabLayoutMediator;
import com.xuehai.launcher.library.advert.AdvertEntity;
import com.xuehai.launcher.log.LogService;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.reminder.CheckUpdateReminderCenter;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.widget.AppOperateWindow;
import com.xuehai.launcher.widget.UpdateDescriptionDialog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u001bH\u0007J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\b\u0010!\u001a\u00020\"H\u0014J\b\u0010#\u001a\u00020\"H\u0014J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020+H\u0007J\b\u0010,\u001a\u00020\u0017H\u0014J\u0018\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u0018\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u000202H\u0007J\b\u00103\u001a\u00020\u0017H\u0014J\u0010\u00104\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u000205H\u0007J\b\u00106\u001a\u00020\u0017H\u0014J\u0012\u00107\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0012\u0010:\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0012\u0010;\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010<\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020=H\u0007J\u0010\u0010>\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020?H\u0007J\b\u0010@\u001a\u00020\u0017H\u0002J\u0010\u0010A\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020BH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0013\u0010\u0014¨\u0006C"}, d2 = {"Lcom/xuehai/launcher/home/HomeActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "()V", "adViewModel", "Lcom/xuehai/launcher/home/HomeAdvertViewModel;", "getAdViewModel", "()Lcom/xuehai/launcher/home/HomeAdvertViewModel;", "adViewModel$delegate", "Lkotlin/Lazy;", "logServiceConnection", "Landroid/content/ServiceConnection;", "storageFullDialog", "Lcom/xuehai/launcher/common/widget/dialog/CustomDialog;", "tabLayoutMediator", "Lcom/xuehai/launcher/home/MyTabLayoutMediator;", "tipPasswordDialog", "viewModel", "Lcom/xuehai/launcher/home/HomeViewModel;", "getViewModel", "()Lcom/xuehai/launcher/home/HomeViewModel;", "viewModel$delegate", "dealSceneControlEvent", "", "event", "Lcom/xuehai/launcher/common/event/EventObject$RefreshSceneControl;", "dealTimeControlEvent", "Lcom/xuehai/launcher/common/event/EventObject$RefreshTimeControl;", "init", "savedInstanceState", "Landroid/os/Bundle;", "initService", "initViewModel", "isFullScreen", "", "isLayoutFullScreen", "logout", "Lcom/xuehai/launcher/common/event/LogoutEvent;", "onAutoLogReportingEvent", "Lcom/xuehai/launcher/common/event/EventObject$AutoLogReportingEvent;", "onCountDownStatusUpdate", "Lcom/xuehai/launcher/common/event/EventObject$CountDownSwitchEvent;", "onCountDownUpdate", "Lcom/xuehai/launcher/common/event/EventObject$CountDownUpdateEvent;", "onDestroy", "onKeyDown", "keyCode", "", "Landroid/view/KeyEvent;", "onLicenseEvent", "Lcom/xuehai/launcher/common/event/LicenseEvent;", "onPause", "onPlatformUpdate", "Lcom/xuehai/launcher/data/PlatformUpdateEvent;", "onResume", "onTabReselected", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "onThemeEvent", "Lcom/xuehai/launcher/common/event/EventObject$RefreshTheme;", "onWifiConnectedEvent", "Lcom/xuehai/launcher/common/event/EventObject$WifiConnectedEvent;", "refreshCountDown", "tokenRefresh", "Lcom/xuehai/launcher/common/event/TokenRefreshEvent;", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeActivity extends AbsActivity implements TabLayout.OnTabSelectedListener {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy adViewModel;
    private ServiceConnection logServiceConnection;
    private CustomDialog storageFullDialog;
    private MyTabLayoutMediator tabLayoutMediator;
    private CustomDialog tipPasswordDialog;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeActivity$initViewModel$10", f = "HomeActivity.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new AnonymousClass10(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<AppInfo>> apps = HomeActivity.this.getViewModel().getApps();
                final HomeActivity homeActivity = HomeActivity.this;
                this.label = 1;
                if (apps.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((List<? extends AppInfo>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<? extends AppInfo> list, Continuation<? super Unit> continuation) {
                        homeActivity.getViewModel().loadAppPagesAndUpdateAll();
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeActivity$initViewModel$11", f = "HomeActivity.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass11(Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass11 anonymousClass11 = HomeActivity.this.new AnonymousClass11(continuation);
            anonymousClass11.L$0 = obj;
            return anonymousClass11;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                StateFlow<Boolean> topState = BaseApplication.INSTANCE.getInstance().getTopState();
                final HomeActivity homeActivity = HomeActivity.this;
                this.label = 1;
                if (topState.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (z) {
                            homeActivity.getViewModel().returnTop();
                            SafeCheckUtils.INSTANCE.check();
                            if (CheckDataUtil.checkSdcardIsFull()) {
                                CustomDialog customDialog = homeActivity.storageFullDialog;
                                Unit unit = null;
                                if (customDialog != null) {
                                    customDialog.show();
                                    unit = Unit.INSTANCE;
                                } else {
                                    final HomeActivity homeActivity2 = homeActivity;
                                    homeActivity2.storageFullDialog = DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogFactory.INSTANCE.createStorageFullDialog(), null, new Function1<View, Unit>() {
                                        {
                                            super(1);
                                        }

                                        @Override
                                        public Unit invoke(View view) {
                                            invoke2(view);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke2(View view) {
                                            Intrinsics.checkNotNullParameter(view, "it");
                                            Postcard.navigate$default(ZRouter.build("/application/storage"), homeActivity2, 0, null, 6, null);
                                        }
                                    }, 1, null), homeActivity2, null, 2, null);
                                    CustomDialog customDialog2 = homeActivity2.storageFullDialog;
                                    if (customDialog2 != null) {
                                        customDialog2.show();
                                        unit = Unit.INSTANCE;
                                    }
                                }
                                if (unit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return unit;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeActivity$initViewModel$6", f = "HomeActivity.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "list", "", "Lcom/xuehai/launcher/common/data/entity/HomePage;", "emit", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final HomeActivity this$0;

            AnonymousClass1(HomeActivity homeActivity) {
                this.this$0 = homeActivity;
            }

            private static final void m986emit$lambda1(HomeActivity homeActivity, TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(homeActivity, "this$0");
                Intrinsics.checkNotNullParameter(tab, "tab");
                HomePage homePage = homeActivity.getViewModel().getHomePage(i);
                if (homePage != null) {
                    tab.setCustomView(homePage.getIndicator().invoke(homeActivity));
                }
            }

            @Override
            public Object emit(Object obj, Continuation continuation) {
                return emit((List<HomePage>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(List<HomePage> list, Continuation<? super Unit> continuation) throws Resources.NotFoundException {
                FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                Lifecycle lifecycle = this.this$0.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
                ((ViewPager2) this.this$0._$_findCachedViewById(R.id.homeViewPager)).setAdapter(new HomePagerAdapter(supportFragmentManager, lifecycle, list));
                MyTabLayoutMediator myTabLayoutMediator = this.this$0.tabLayoutMediator;
                if (myTabLayoutMediator != null) {
                    myTabLayoutMediator.detach();
                }
                HomeActivity homeActivity = this.this$0;
                TabLayout tabLayout = (TabLayout) homeActivity._$_findCachedViewById(R.id.homeTabLayout);
                ViewPager2 viewPager2 = (ViewPager2) this.this$0._$_findCachedViewById(R.id.homeViewPager);
                final HomeActivity homeActivity2 = this.this$0;
                homeActivity.tabLayoutMediator = new MyTabLayoutMediator(tabLayout, viewPager2, new MyTabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public final void onConfigureTab(TabLayout.Tab tab, int i) throws Resources.NotFoundException {
                        HomeActivity.AnonymousClass6.AnonymousClass1.m986emit$lambda1(homeActivity2, tab, i);
                    }
                });
                MyTabLayoutMediator myTabLayoutMediator2 = this.this$0.tabLayoutMediator;
                if (myTabLayoutMediator2 != null) {
                    myTabLayoutMediator2.attach(false);
                }
                this.this$0.getViewModel().loadAppPages();
                return Unit.INSTANCE;
            }
        }

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new AnonymousClass6(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (HomeActivity.this.getViewModel().getHomePageData().collect(new AnonymousClass1(HomeActivity.this), this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeActivity$initViewModel$7", f = "HomeActivity.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new AnonymousClass7(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Map<Integer, List<List<HomeItem>>>> homePageItemsData = HomeActivity.this.getViewModel().getHomePageItemsData();
                final HomeActivity homeActivity = HomeActivity.this;
                this.label = 1;
                if (homePageItemsData.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((Map<Integer, ? extends List<? extends List<? extends HomeItem>>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Map<Integer, ? extends List<? extends List<? extends HomeItem>>> map, Continuation<? super Unit> continuation) {
                        Set<Integer> setKeySet = map.keySet();
                        if (setKeySet == null || setKeySet.isEmpty()) {
                            TabLayout tabLayout = (TabLayout) homeActivity._$_findCachedViewById(R.id.homeTabLayout);
                            Intrinsics.checkNotNullExpressionValue(tabLayout, "homeTabLayout");
                            ViewExtKt.gone(tabLayout);
                        } else if (map.keySet().size() > 1) {
                            TabLayout tabLayout2 = (TabLayout) homeActivity._$_findCachedViewById(R.id.homeTabLayout);
                            Intrinsics.checkNotNullExpressionValue(tabLayout2, "homeTabLayout");
                            ViewExtKt.visible(tabLayout2);
                        } else if (map.values().iterator().next().size() > 1) {
                            TabLayout tabLayout3 = (TabLayout) homeActivity._$_findCachedViewById(R.id.homeTabLayout);
                            Intrinsics.checkNotNullExpressionValue(tabLayout3, "homeTabLayout");
                            ViewExtKt.visible(tabLayout3);
                        } else {
                            TabLayout tabLayout4 = (TabLayout) homeActivity._$_findCachedViewById(R.id.homeTabLayout);
                            Intrinsics.checkNotNullExpressionValue(tabLayout4, "homeTabLayout");
                            ViewExtKt.invisible(tabLayout4);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeActivity$initViewModel$9", f = "HomeActivity.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass9(Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new AnonymousClass9(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<DayWords> dayWords = HomeActivity.this.getViewModel().getDayWords();
                final HomeActivity homeActivity = HomeActivity.this;
                this.label = 1;
                if (dayWords.collect(new FlowCollector() {
                    public final Object emit(DayWords dayWords2, Continuation<? super Unit> continuation) {
                        homeActivity.getViewModel().loadAppPages();
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((DayWords) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.home.HomeActivity$refreshCountDown$1", f = "HomeActivity.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeActivity.this.new AnonymousClass1(continuation);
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
                StateFlow<ScreenState> screenState = ScreenReceiver.INSTANCE.getScreenState();
                final HomeActivity homeActivity = HomeActivity.this;
                this.label = 1;
                if (screenState.collect(new FlowCollector() {
                    public final Object emit(ScreenState screenState2, Continuation<? super Unit> continuation) {
                        Object objM1512constructorimpl;
                        if (!Intrinsics.areEqual(screenState2, ScreenState.ScreenOn.INSTANCE) && !Intrinsics.areEqual(screenState2, ScreenState.ScreenOff.INSTANCE) && Intrinsics.areEqual(screenState2, ScreenState.UserPresent.INSTANCE)) {
                            HomeActivity homeActivity2 = homeActivity;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                homeActivity2.getViewModel().switchCountdownStatus();
                                objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                            }
                            if (objM1512constructorimpl == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objM1512constructorimpl;
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((ScreenState) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public HomeActivity() {
        final HomeActivity homeActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return homeActivity;
            }
        }, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = homeActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = homeActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.adViewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return homeActivity;
            }
        }, Reflection.getOrCreateKotlinClass(HomeAdvertViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = homeActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = homeActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final HomeAdvertViewModel getAdViewModel() {
        return (HomeAdvertViewModel) this.adViewModel.getValue();
    }

    private final HomeViewModel getViewModel() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    private final void initService() {
        AssistModel assistModel = ModelFactory.getAssistModel();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "this.applicationContext");
        assistModel.bindAssistService(applicationContext);
        ServiceConnection serviceConnection = new ServiceConnection() {
            @Override
            public void onServiceConnected(ComponentName name, IBinder service) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(service, "service");
            }

            @Override
            public void onServiceDisconnected(ComponentName name) {
                Intrinsics.checkNotNullParameter(name, "name");
            }
        };
        bindService(new Intent(this, (Class<?>) LogService.class), serviceConnection, 1);
        this.logServiceConnection = serviceConnection;
    }

    private final void initViewModel() {
        HomeActivity homeActivity = this;
        getViewModel().getThemeData().observe(homeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeActivity.m979initViewModel$lambda1(this.f$0, (Integer) obj);
            }
        });
        getAdViewModel().getAdvertMessage().observe(homeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeActivity.m980initViewModel$lambda3(this.f$0, (AdvertEntity) obj);
            }
        });
        getAdViewModel().getUpdateExplain().observe(homeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeActivity.m981initViewModel$lambda4(this.f$0, (AppUpdateExplain) obj);
            }
        });
        getViewModel().getTipModifyPasswordDialog().observe(homeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeActivity.m982initViewModel$lambda5(this.f$0, (DialogProvider.Builder) obj);
            }
        });
        getViewModel().getMessageShow().observe(homeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeActivity.m983initViewModel$lambda6(this.f$0, (MessageEntity) obj);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeActivity), null, null, new AnonymousClass6(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeActivity), null, null, new AnonymousClass7(null), 3, null);
        getViewModel().getShowAppOperateWindowAction().observe(homeActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                HomeActivity.m984initViewModel$lambda7(this.f$0, (AppShortcut) obj);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeActivity), null, null, new AnonymousClass9(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeActivity), null, null, new AnonymousClass10(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeActivity), null, null, new AnonymousClass11(null), 3, null);
    }

    private static final void m979initViewModel$lambda1(HomeActivity homeActivity, Integer num) {
        Intrinsics.checkNotNullParameter(homeActivity, "this$0");
        if (num != null) {
            homeActivity.setTheme(num.intValue());
        }
    }

    private static final void m980initViewModel$lambda3(final HomeActivity homeActivity, final AdvertEntity advertEntity) {
        Intrinsics.checkNotNullParameter(homeActivity, "this$0");
        if (advertEntity != null) {
            DialogUtil.showCancelDialog(homeActivity, advertEntity.getTitle(), new DialogUtil.BaseCallBack() {
                @Override
                public void onPositive() {
                    AdvertActivity.start(this.this$0, advertEntity);
                }
            });
        }
    }

    private static final void m981initViewModel$lambda4(HomeActivity homeActivity, AppUpdateExplain appUpdateExplain) {
        Intrinsics.checkNotNullParameter(homeActivity, "this$0");
        if (appUpdateExplain != null) {
            new UpdateDescriptionDialog(homeActivity, appUpdateExplain).show();
        }
    }

    private static final void m982initViewModel$lambda5(HomeActivity homeActivity, DialogProvider.Builder builder) {
        Intrinsics.checkNotNullParameter(homeActivity, "this$0");
        CustomDialog customDialog = homeActivity.tipPasswordDialog;
        if (customDialog != null && customDialog.isShowing()) {
            return;
        }
        CustomDialog customDialogBuildCustomDialog$default = builder != null ? DialogProvider.Builder.buildCustomDialog$default(builder, homeActivity, null, 2, null) : null;
        homeActivity.tipPasswordDialog = customDialogBuildCustomDialog$default;
        if (customDialogBuildCustomDialog$default != null) {
            customDialogBuildCustomDialog$default.show();
        }
    }

    private static final void m983initViewModel$lambda6(HomeActivity homeActivity, MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(homeActivity, "this$0");
        ModelFactory.getMessageModel().showMessage(homeActivity, messageEntity);
    }

    private static final void m984initViewModel$lambda7(HomeActivity homeActivity, AppShortcut appShortcut) {
        Intrinsics.checkNotNullParameter(homeActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(appShortcut, "it");
        new AppOperateWindow(homeActivity, appShortcut).show(homeActivity.getWindow().getDecorView());
    }

    private final void refreshCountDown() {
        ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass1(null));
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void dealSceneControlEvent(EventObject.RefreshSceneControl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().loadControlApps();
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void dealTimeControlEvent(EventObject.RefreshTimeControl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().loadControlApps();
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.home_act);
        View childAt = ((ViewPager2) _$_findCachedViewById(R.id.homeViewPager)).getChildAt(0);
        if (childAt != null) {
            childAt.setOverScrollMode(2);
        }
        ((ViewPager2) _$_findCachedViewById(R.id.homeViewPager)).setOffscreenPageLimit(3);
        ((TabLayout) _$_findCachedViewById(R.id.homeTabLayout)).setSelectedTabIndicator((Drawable) null);
        ((TabLayout) _$_findCachedViewById(R.id.homeTabLayout)).setClickable(false);
        ((TabLayout) _$_findCachedViewById(R.id.homeTabLayout)).addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
        initViewModel();
        initService();
        EventBus.getDefault().register(this);
        getViewModel().loadData();
        getAdViewModel().loadAd();
        refreshCountDown();
    }

    @Override
    protected boolean isFullScreen() {
        return true;
    }

    @Override
    protected boolean isLayoutFullScreen() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void logout(LogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ControlAppManager.INSTANCE.reset();
        AppUpdateManager.INSTANCE.stopAllDownloadTasks();
        finish();
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void onAutoLogReportingEvent(EventObject.AutoLogReportingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AutoLogReportManager.INSTANCE.dealWithAutoLogReportAsync();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCountDownStatusUpdate(EventObject.CountDownSwitchEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            getViewModel().switchCountdownStatus();
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void onCountDownUpdate(EventObject.CountDownUpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            getViewModel().requestCountDown();
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        CustomDialog customDialog = this.storageFullDialog;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        CustomDialog customDialog2 = this.tipPasswordDialog;
        if (customDialog2 != null) {
            customDialog2.dismiss();
        }
        AssistModel assistModel = ModelFactory.getAssistModel();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "this.applicationContext");
        assistModel.unBindAssistService(applicationContext);
        ServiceConnection serviceConnection = this.logServiceConnection;
        if (serviceConnection != null) {
            unbindService(serviceConnection);
            this.logServiceConnection = null;
        }
        LauncherUtil.INSTANCE.closeOtherProcess(this);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void onLicenseEvent(LicenseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().onLicenseEvent(event);
    }

    @Override
    protected void onPause() {
        super.onPause();
        getViewModel().onPause();
        SessionData.INSTANCE.setIsHomeActivityTop(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlatformUpdate(PlatformUpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            getViewModel().clearBlackApp();
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        SessionData.INSTANCE.setIsHomeActivityTop(true);
        getViewModel().onResume();
        CheckUpdateReminderCenter.INSTANCE.checkSystemUpdate(this);
    }

    @Override
    public void onTabReselected(TabLayout.Tab tab) {
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        Sequence<View> children;
        int position = tab != null ? tab.getPosition() : -1;
        int tabCount = ((TabLayout) _$_findCachedViewById(R.id.homeTabLayout)).getTabCount();
        int i = 0;
        while (i < tabCount) {
            TabLayout.Tab tabAt = ((TabLayout) _$_findCachedViewById(R.id.homeTabLayout)).getTabAt(i);
            ViewGroup viewGroup = (ViewGroup) (tabAt != null ? tabAt.getCustomView() : null);
            if (viewGroup != null && (children = ViewGroupKt.getChildren(viewGroup)) != null) {
                Iterator<View> it = children.iterator();
                while (it.hasNext()) {
                    it.next().setVisibility(i == position ? 0 : 4);
                }
            }
            i++;
        }
    }

    @Override
    public void onTabUnselected(TabLayout.Tab tab) {
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void onThemeEvent(EventObject.RefreshTheme event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().loadTheme();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onWifiConnectedEvent(EventObject.WifiConnectedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().onAppUpdateByWifiConnected();
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void tokenRefresh(TokenRefreshEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().loadData();
    }
}
