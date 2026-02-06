package com.xuehai.launcher.common.base;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.multidex.MultiDex;
import com.alibaba.sdk.android.oss.common.OSSLogToFileUtils;
import com.xh.logutils.LogLevel;
import com.xh.logutils.LogManager;
import com.xh.xhcore.common.config.BaseXHAppConfig;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.http.strategy.okhttp.OkHttpClientManager;
import com.xh.xhcore.common.util.XHDeviceUtil;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.crash.CrashLevelManager;
import com.xuehai.launcher.common.crash.MyUncaughtExceptionHandler;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.error.DeadObjectExceptionHandler;
import com.xuehai.launcher.common.error.DumpExceptionHandler;
import com.xuehai.launcher.common.error.ExceptionHandler;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.utils.ClockUtil;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.util.InputMethodReceiver;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.router.ApplicationLike;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.provider.constants.AuthorityUris;
import com.xuehai.provider.log.ContentProviderLog;
import com.zaze.utils.DeviceUtil;
import com.zaze.utils.DisplayUtil;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.log.ZLog;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;

public abstract class XhApplication extends BaseApplication {
    private final ApplicationLikeComponent applicationLike = new ApplicationLikeComponent();
    private ClipboardManager mClipboardManager;

    private void clipboard() {
        if (Permission.checkPermission(32768L)) {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
            this.mClipboardManager = clipboardManager;
            if (clipboardManager != null) {
                clipboardManager.addPrimaryClipChangedListener(new ClipboardManager.OnPrimaryClipChangedListener() {
                    @Override
                    public final void onPrimaryClipChanged() {
                        this.f$0.lambda$clipboard$1$XhApplication();
                    }
                });
            }
        }
    }

    public static XhApplication getInstance() {
        return (XhApplication) BaseApplication.INSTANCE.getInstance();
    }

    @Override
    protected void attachBaseContext(Context context) {
        AuthorityUris.setAuthorityUris("com.xh.zhitongyun.provider");
        OSSLogToFileUtils.getInstance().setUseSdCard(false);
        super.attachBaseContext(context);
        MultiDex.install(context);
        CrashLevelManager.INSTANCE.initLevel(this);
        CrashLevelManager.INSTANCE.onAppStart();
        if (isMainProcess() && CrashLevelManager.INSTANCE.isStartError()) {
            CrashLevelManager.INSTANCE.notifyError(context);
        }
        LogManager.enableFileLooper = false;
        this.applicationLike.getApplicationLikeSet().addAll(getApplications());
        this.applicationLike.attachBaseContext(context);
    }

    protected void doOnMainProcess() {
        ClockUtil.INSTANCE.start();
        this.applicationLike.onCreateOnMainProcess();
        if (DeviceModelUtil.isSMP200()) {
            registerReceiver(new InputMethodReceiver(), InputMethodReceiver.INSTANCE.createIntentFilter());
        }
        clipboard();
    }

    @Override
    protected BaseXHAppConfig getAppConfig() {
        return new XHAppConfig();
    }

    public Set<ApplicationLike> getApplicationLikeSet() {
        return new HashSet(this.applicationLike.getApplicationLikeSet());
    }

    public Set<ApplicationLike> getApplications() {
        return new HashSet();
    }

    @Override
    public String getDeviceId() {
        String serialNumber = PolicyManager.getDevicePolicyProxy().getSerialNumber();
        MyLog.i("获取设备号", "getDeviceId 平台调用MDM中 getSerialNumber:" + serialNumber);
        if (!TextUtils.isEmpty(serialNumber) && !TextUtils.equals(serialNumber, "unknown")) {
            return serialNumber;
        }
        String uuid = XHDeviceUtil.getUUID(this);
        MyLog.i("获取设备号", "getDeviceId 平台调用 getUUID:" + uuid);
        return TextUtils.isEmpty(uuid) ? "" : uuid;
    }

    @Override
    public IDeviceSupportCompat getDeviceSupportCompat() {
        return DeviceSupportCompat.INSTANCE;
    }

    public String getImei() {
        String imei = PolicyManager.getDevicePolicyProxy().getImei();
        if (!TextUtils.isEmpty(imei)) {
            return imei;
        }
        String string = ZStringUtil.parseString(DeviceUtil.getDeviceId(this));
        return !TextUtils.isEmpty(string) ? string : "";
    }

    @Override
    public String getMacAddress() {
        return NetworkUtil.getWLANMacAddress(new Function0() {
            @Override
            public final Object invoke() {
                return PolicyManager.getDevicePolicyProxy().getDeviceMacAddress();
            }
        });
    }

    protected void init() {
        DisplayUtil.init(this);
        initLog();
        Permission.initPermission();
    }

    public void initLog() {
        ExceptionHandler exceptionHandler = new ExceptionHandler(new DumpExceptionHandler(FilePath.LOG_DIR_ERROR + "/launcher_error"));
        exceptionHandler.addHandler(new DeadObjectExceptionHandler());
        MyLog.INSTANCE.setExceptionHandler(exceptionHandler);
        ZLog.setNeedStack(false);
        LogUtils.setLogLevel(LogLevel.LOG_LEVEL_VERBOSE);
        OkHttpClientManager.getInstance().setLogEnable(true);
        ContentProviderLog.LOG = true;
        ZLog.setLogLevel(4);
        LogUtils.setDebug(false);
    }

    public void lambda$clipboard$1$XhApplication() {
        ThreadPlugins.runInWorkThread(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$null$0$XhApplication();
            }
        }, 0L);
    }

    public void lambda$null$0$XhApplication() {
        ClipData primaryClip;
        if (!this.mClipboardManager.hasPrimaryClip() || (primaryClip = this.mClipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0 || TextUtils.equals(primaryClip.getItemAt(0).getText(), "学海教育")) {
            return;
        }
        SystemClock.sleep(100L);
        this.mClipboardManager.setPrimaryClip(ClipData.newPlainText("学海教育", "学海教育"));
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        DisplayUtil.init(this);
        ApplicationManager.onConfigurationChanged(configuration);
        super.onConfigurationChanged(configuration);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        new MyUncaughtExceptionHandler().init(this);
        init();
        MyLog.i("CPU_COUNT", String.valueOf(Runtime.getRuntime().availableProcessors()));
        if (Permission.isDebugMode()) {
            ZRouter.openDebug();
        }
        ZRouter.init(this, "com.xuehai.launcher");
        this.applicationLike.preCreate();
        BaseRemoteDataSource.INSTANCE.initRequest();
        if (isMainProcess()) {
            if (CrashLevelManager.INSTANCE.isSeriousCrash()) {
                MyLog.i("[Lc]::", "当前处于崩溃状态，不执行该流程..");
            } else {
                doOnMainProcess();
            }
        }
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        MyLog.w("[Lc]::Debug", "onLowMemory");
        CacheManager.onLowMemory();
    }

    @Override
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        MyLog.w("[Lc]::Debug", "onTrimMemory : " + i);
        CacheManager.onTrimMemory(i);
    }

    @Override
    protected void whenOnBackground() {
        super.whenOnBackground();
        CrashLevelManager.INSTANCE.markStartupNormally();
        this.applicationLike.whenOnBackground();
    }

    @Override
    protected void whenOnTop() {
        super.whenOnTop();
        if (CrashLevelManager.INSTANCE.isSeriousCrash()) {
            MyLog.i("[Lc]::", "当前处于崩溃状态，不执行该流程..");
            return;
        }
        final ApplicationLikeComponent applicationLikeComponent = this.applicationLike;
        applicationLikeComponent.getClass();
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                applicationLikeComponent.whenOnTop();
            }
        });
    }
}
