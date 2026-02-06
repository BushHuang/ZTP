package com.xuehai.launcher.application.applock.locklist;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.model.AppLockModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0012\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0006\u0010!\u001a\u00020\"R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\nR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockListViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appLockList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/application/applock/locklist/AppLockBean;", "getAppLockList", "()Landroidx/lifecycle/MutableLiveData;", "appLockModel", "Lcom/xuehai/launcher/common/model/AppLockModel;", "getAppLockModel", "()Lcom/xuehai/launcher/common/model/AppLockModel;", "appLockModel$delegate", "Lkotlin/Lazy;", "appRepository", "Lcom/xuehai/launcher/application/data/AppRepository;", "isShowEmptyPage", "", "isShowErrorPage", "needShowAppList", "", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "getNeedShowAppList", "()Ljava/util/List;", "setNeedShowAppList", "(Ljava/util/List;)V", "getLocalAppList", "isSpecialApp", "packageName", "", "reqFitAppLockList", "", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockListViewModel extends AbsAndroidViewModel {

    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> SPECIAL_LIST = CollectionsKt.listOf("");
    private final MutableLiveData<List<AppLockBean>> appLockList;

    private final Lazy appLockModel;
    private final AppRepository appRepository;
    private final MutableLiveData<Boolean> isShowEmptyPage;
    private final MutableLiveData<Boolean> isShowErrorPage;
    private List<AppInfo> needShowAppList;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockListViewModel$Companion;", "", "()V", "SPECIAL_LIST", "", "", "getSPECIAL_LIST", "()Ljava/util/List;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<String> getSPECIAL_LIST() {
            return AppLockListViewModel.SPECIAL_LIST;
        }
    }

    public AppLockListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.appRepository = new AppRepository();
        this.appLockModel = LazyKt.lazy(new Function0<AppLockModel>() {
            @Override
            public final AppLockModel invoke() {
                return ModelFactory.getAppLockModel();
            }
        });
        this.isShowEmptyPage = new MutableLiveData<>();
        this.isShowErrorPage = new MutableLiveData<>();
        this.appLockList = new MutableLiveData<>();
    }

    private final AppLockModel getAppLockModel() {
        return (AppLockModel) this.appLockModel.getValue();
    }

    private final List<AppInfo> getLocalAppList() {
        List<AppInfo> list = this.needShowAppList;
        if (list != null) {
            return list;
        }
        Set<String> setKeySet = ApplicationManager.getInstalledApps().keySet();
        List<AppInfo> needShowAppList = this.appRepository.getNeedShowAppList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : needShowAppList) {
            AppInfo appInfo = (AppInfo) obj;
            if (!isSpecialApp(appInfo.getPackageName()) && setKeySet.contains(appInfo.getPackageName())) {
                arrayList.add(obj);
            }
        }
        List<AppInfo> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        this.needShowAppList = mutableList;
        return mutableList;
    }

    private final boolean isSpecialApp(String packageName) {
        return CollectionsKt.contains(SPECIAL_LIST, packageName);
    }

    public final MutableLiveData<List<AppLockBean>> getAppLockList() {
        return this.appLockList;
    }

    public final List<AppInfo> getNeedShowAppList() {
        return this.needShowAppList;
    }

    public final MutableLiveData<Boolean> isShowEmptyPage() {
        return this.isShowEmptyPage;
    }

    public final MutableLiveData<Boolean> isShowErrorPage() {
        return this.isShowErrorPage;
    }

    public final void reqFitAppLockList() {
        LiveDataExtKt.set(this.isShowErrorPage, false);
        LiveDataExtKt.set(this.isShowEmptyPage, false);
        ModelFactory.getAppLockModel().reqCanUseAppLockList(new ZCallback<String>() {
            @Override
            public void onCompleted() {
                LiveDataExtKt.set(AppLockListViewModel.this.getDragLoading(), false);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                LiveDataExtKt.set(AppLockListViewModel.this.getShowMessage(), ZStringUtil.format("获取远程应用锁列表失败:\n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
                LiveDataExtKt.set(AppLockListViewModel.this.isShowErrorPage(), true);
            }

            @Override
            public void onNext(String result) {
                List<RemoteAppLockInfo> list = (List) new Gson().fromJson(result, new TypeToken<List<? extends RemoteAppLockInfo>>() {
                }.getType());
                if (list == null) {
                    LiveDataExtKt.set(AppLockListViewModel.this.getShowMessage(), "数据解析异常");
                    LiveDataExtKt.set(AppLockListViewModel.this.isShowErrorPage(), true);
                    return;
                }
                List<AppInfo> localAppList = AppLockListViewModel.this.getLocalAppList();
                Set<String> appLockList = AppLockListViewModel.this.getAppLockModel().readAppLockList();
                Set<String> alwaysAppLockList = AppLockListViewModel.this.getAppLockModel().readAlwaysAppLockList();
                ArrayList arrayList = new ArrayList();
                for (RemoteAppLockInfo remoteAppLockInfo : list) {
                    for (AppInfo appInfo : localAppList) {
                        if (Intrinsics.areEqual(remoteAppLockInfo.getPackageName(), appInfo.getPackageName())) {
                            String packageName = appInfo.getPackageName();
                            String showAppName = appInfo.getShowAppName();
                            Integer numValueOf = Integer.valueOf(appInfo.getVersionCode());
                            String versionName = remoteAppLockInfo.getVersionName();
                            String str = versionName == null ? "" : versionName;
                            Integer versionCode = remoteAppLockInfo.getVersionCode();
                            Integer numValueOf2 = Integer.valueOf(versionCode != null ? versionCode.intValue() : 0);
                            String privateVersionName = remoteAppLockInfo.getPrivateVersionName();
                            String str2 = privateVersionName == null ? "" : privateVersionName;
                            Integer privateVersionCode = remoteAppLockInfo.getPrivateVersionCode();
                            arrayList.add(new AppLockBean(packageName, showAppName, numValueOf, str, numValueOf2, str2, Integer.valueOf(privateVersionCode != null ? privateVersionCode.intValue() : 0), appLockList.contains(appInfo.getPackageName()) ? 1 : alwaysAppLockList.contains(appInfo.getPackageName()) ? 2 : 0));
                        }
                    }
                }
                if (arrayList.size() == 0) {
                    LiveDataExtKt.set(AppLockListViewModel.this.isShowEmptyPage(), true);
                }
                LiveDataExtKt.set(AppLockListViewModel.this.getAppLockList(), arrayList);
            }
        });
    }

    public final void setNeedShowAppList(List<AppInfo> list) {
        this.needShowAppList = list;
    }
}
