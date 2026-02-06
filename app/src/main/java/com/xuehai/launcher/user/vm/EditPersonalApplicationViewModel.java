package com.xuehai.launcher.user.vm;

import android.app.Application;
import android.content.res.Resources;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.PersonalAppData;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.CameraUtils;
import com.xuehai.launcher.common.util.GalleryUtils;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.user.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rJ\u001a\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u00110\rH\u0002J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0002J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019J\b\u0010\u001a\u001a\u00020\u0015H\u0002R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/user/vm/EditPersonalApplicationViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "ztyAppSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "isAddPackageNameToList", "", "packageName", "loadInstalledApps", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "loadPersonalAppList", "", "Lcom/xuehai/launcher/common/data/entity/PersonalAppData;", "loadSystemInstalledApplications", "onSaveOrDeletePersonalApp", "", "appShortcut", "isAdd", "blocker", "Lkotlin/Function0;", "setXhAppPackageName", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EditPersonalApplicationViewModel extends AbsAndroidViewModel {
    private final HashSet<String> ztyAppSet;

    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "systemAppList", "personalAppMap", "", "", "Lcom/xuehai/launcher/common/data/entity/PersonalAppData;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.EditPersonalApplicationViewModel$loadInstalledApps$1", f = "EditPersonalApplicationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends AppShortcut>, Map<String, ? extends PersonalAppData>, Continuation<? super List<? extends AppShortcut>>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override
        public Object invoke(List<? extends AppShortcut> list, Map<String, ? extends PersonalAppData> map, Continuation<? super List<? extends AppShortcut>> continuation) {
            return invoke2((List<AppShortcut>) list, map, (Continuation<? super List<AppShortcut>>) continuation);
        }

        public final Object invoke2(List<AppShortcut> list, Map<String, ? extends PersonalAppData> map, Continuation<? super List<AppShortcut>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = map;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<AppShortcut> list = (List) this.L$0;
            Map map = (Map) this.L$1;
            for (AppShortcut appShortcut : list) {
                appShortcut.setAddToPersonalAppList(map.containsKey(appShortcut.getPackageName()));
            }
            return list;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.EditPersonalApplicationViewModel$loadInstalledApps$2", f = "EditPersonalApplicationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends AppShortcut>>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override
        public Object invoke(FlowCollector<? super List<? extends AppShortcut>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<AppShortcut>>) flowCollector, th, continuation);
        }

        public final Object invoke2(FlowCollector<? super List<AppShortcut>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return EditPersonalApplicationViewModel.this.new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AbsViewModel.hideProgress$default(EditPersonalApplicationViewModel.this, 0L, 1, null);
            return Unit.INSTANCE;
        }
    }

    public EditPersonalApplicationViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.ztyAppSet = new HashSet<>();
    }

    private final boolean isAddPackageNameToList(String packageName) {
        return !this.ztyAppSet.contains(packageName);
    }

    private final Flow<Map<String, PersonalAppData>> loadPersonalAppList() {
        final Flow flowFlowOf = FlowKt.flowOf(ModelFactory.getPersonalAppModel().loadPersonalAppData());
        return FlowKt.flowOn(new Flow<Map<String, PersonalAppData>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.vm.EditPersonalApplicationViewModel$loadPersonalAppList$$inlined$map$1$2", f = "EditPersonalApplicationViewModel.kt", i = {}, l = {230}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List<PersonalAppData> list = (List) obj;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (list != null) {
                            for (PersonalAppData personalAppData : list) {
                                String packageName = personalAppData.getPackageName();
                                Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName");
                                linkedHashMap.put(packageName, personalAppData);
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(linkedHashMap, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super Map<String, PersonalAppData>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getIoDispatcher());
    }

    private final Flow<List<AppShortcut>> loadSystemInstalledApplications() throws Resources.NotFoundException {
        setXhAppPackageName();
        final Flow flowFlowOf = FlowKt.flowOf(ApplicationUtil.getInstalledLauncherPackages());
        return FlowKt.flowOn(new Flow<List<AppShortcut>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final EditPersonalApplicationViewModel this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.vm.EditPersonalApplicationViewModel$loadSystemInstalledApplications$$inlined$map$1$2", f = "EditPersonalApplicationViewModel.kt", i = {}, l = {266}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, EditPersonalApplicationViewModel editPersonalApplicationViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = editPersonalApplicationViewModel;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    String strSearchCamera;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Set<String> set = (Set) obj;
                        Iterator<T> it = ModelFactory.getAppModel().getAppList().iterator();
                        while (it.hasNext()) {
                            String packageName = ((AppInfo) it.next()).getPackageName();
                            if (Intrinsics.areEqual(packageName, GalleryUtils.INSTANCE.getXhGallery())) {
                                String strSearchGallery = GalleryUtils.INSTANCE.searchGallery();
                                if (strSearchGallery != null) {
                                    this.this$0.ztyAppSet.add(strSearchGallery);
                                }
                            } else if (Intrinsics.areEqual(packageName, CameraUtils.INSTANCE.getXhCamera()) && (strSearchCamera = CameraUtils.INSTANCE.searchCamera()) != null) {
                                this.this$0.ztyAppSet.add(strSearchCamera);
                            }
                            this.this$0.ztyAppSet.add(packageName);
                        }
                        ArrayList arrayList = new ArrayList();
                        for (String strSearchCamera2 : set) {
                            if (!Intrinsics.areEqual(strSearchCamera2, GalleryUtils.INSTANCE.getXhGallery()) ? !(!Intrinsics.areEqual(strSearchCamera2, CameraUtils.INSTANCE.getXhCamera()) || (strSearchCamera2 = CameraUtils.INSTANCE.searchCamera()) != null) : (strSearchCamera2 = GalleryUtils.INSTANCE.searchGallery()) == null) {
                                strSearchCamera2 = "";
                            }
                            if (this.this$0.isAddPackageNameToList(strSearchCamera2)) {
                                AppShortcut appShortcut = ApplicationManager.getAppShortcut(strSearchCamera2);
                                Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(packageName)");
                                if (appShortcut.isInstalled()) {
                                    appShortcut.setAppIcon(ApplicationManager.getAppIcon(strSearchCamera2, ""));
                                    arrayList.add(appShortcut);
                                }
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super List<AppShortcut>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getIoDispatcher());
    }

    private final void setXhAppPackageName() throws Resources.NotFoundException {
        String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.all_xh_app_package_name);
        Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta….all_xh_app_package_name)");
        CollectionsKt.addAll(this.ztyAppSet, stringArray);
        this.ztyAppSet.addAll(ClientConfig.INSTANCE.getPlatformLevelApps());
    }

    public final Flow<List<AppShortcut>> loadInstalledApps() {
        showProgress("加载应用中");
        return FlowKt.onCompletion(FlowKt.flowOn(FlowKt.zip(loadSystemInstalledApplications(), loadPersonalAppList(), new AnonymousClass1(null)), ThreadPlugins.INSTANCE.getIoDispatcher()), new AnonymousClass2(null));
    }

    public final void onSaveOrDeletePersonalApp(AppShortcut appShortcut, boolean isAdd, Function0<Unit> blocker) {
        Intrinsics.checkNotNullParameter(appShortcut, "appShortcut");
        Intrinsics.checkNotNullParameter(blocker, "blocker");
        if (isAdd) {
            ModelFactory.getPersonalAppModel().savePersonalAppData(appShortcut.getPackageName());
        } else {
            ModelFactory.getPersonalAppModel().deletePersonalAppData(appShortcut.getPackageName());
        }
        blocker.invoke();
    }
}
