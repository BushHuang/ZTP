package com.xuehai.launcher.common.model;

import com.xuehai.launcher.router.ZRouter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0007J-\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001e0 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020%H\u0007J\b\u0010&\u001a\u00020'H\u0007J\b\u0010(\u001a\u00020)H\u0007J\b\u0010*\u001a\u00020+H\u0007J\b\u0010,\u001a\u00020-H\u0007J\b\u0010.\u001a\u00020/H\u0007J\b\u00100\u001a\u000201H\u0007J\b\u00102\u001a\u000203H\u0007J\b\u00104\u001a\u000205H\u0007J\b\u00106\u001a\u000207H\u0007J\b\u00108\u001a\u000209H\u0007¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/common/model/ModelFactory;", "", "()V", "getAccountModel", "Lcom/xuehai/launcher/common/model/AccountModel;", "getAppLockModel", "Lcom/xuehai/launcher/common/model/AppLockModel;", "getAppModel", "Lcom/xuehai/launcher/common/model/AppModel;", "getAppUpdateModel", "Lcom/xuehai/launcher/common/model/AppUpdateModel;", "getAssistModel", "Lcom/xuehai/launcher/common/model/AssistModel;", "getAutoLogReportModel", "Lcom/xuehai/launcher/common/model/AutoLogReportModel;", "getBannerModel", "Lcom/xuehai/launcher/common/model/BannerModel;", "getClassModel", "Lcom/xuehai/launcher/common/model/ClassModel;", "getControlModel", "Lcom/xuehai/launcher/common/model/ControlModel;", "getFirewallModel", "Lcom/xuehai/launcher/common/model/FirewallModel;", "getLoginSdkModel", "Lcom/xuehai/launcher/common/model/LoginSdkModel;", "getMdmModel", "Lcom/xuehai/launcher/common/model/MdmModel;", "getMessageModel", "Lcom/xuehai/launcher/common/model/MessageModel;", "getModule", "T", "cls", "Ljava/lang/Class;", "key", "", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "getNotificationModel", "Lcom/xuehai/launcher/common/model/NotificationModel;", "getPersonalAppModel", "Lcom/xuehai/launcher/common/model/PersonalAppModel;", "getResourceUpdateModel", "Lcom/xuehai/launcher/common/model/ResourceUpdateModel;", "getSignatureModel", "Lcom/xuehai/launcher/common/model/SignatureModel;", "getSystemModel", "Lcom/xuehai/launcher/common/model/SystemModel;", "getTestModel", "Lcom/xuehai/launcher/common/model/TestModel;", "getThemeModel", "Lcom/xuehai/launcher/common/model/ThemeModel;", "getTrafficModel", "Lcom/xuehai/launcher/common/model/TrafficModel;", "getUserModel", "Lcom/xuehai/launcher/common/model/UserModel;", "getVersionModel", "Lcom/xuehai/launcher/common/model/VersionModel;", "getViewPageModel", "Lcom/xuehai/launcher/common/model/ViewPageModel;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ModelFactory {
    public static final ModelFactory INSTANCE = new ModelFactory();

    private ModelFactory() {
    }

    @JvmStatic
    public static final AccountModel getAccountModel() {
        return (AccountModel) getModule$default(AccountModel.class, null, 2, null);
    }

    @JvmStatic
    public static final AppLockModel getAppLockModel() {
        return (AppLockModel) getModule$default(AppLockModel.class, null, 2, null);
    }

    @JvmStatic
    public static final AppModel getAppModel() {
        return (AppModel) getModule$default(AppModel.class, null, 2, null);
    }

    @JvmStatic
    public static final AppUpdateModel getAppUpdateModel() {
        return (AppUpdateModel) getModule$default(AppUpdateModel.class, null, 2, null);
    }

    @JvmStatic
    public static final AssistModel getAssistModel() {
        return (AssistModel) getModule$default(AssistModel.class, null, 2, null);
    }

    @JvmStatic
    public static final AutoLogReportModel getAutoLogReportModel() {
        return (AutoLogReportModel) getModule$default(AutoLogReportModel.class, null, 2, null);
    }

    @JvmStatic
    public static final BannerModel getBannerModel() {
        return (BannerModel) getModule$default(BannerModel.class, null, 2, null);
    }

    @JvmStatic
    public static final ClassModel getClassModel() {
        return (ClassModel) getModule$default(ClassModel.class, null, 2, null);
    }

    @JvmStatic
    public static final ControlModel getControlModel() {
        return (ControlModel) getModule$default(ControlModel.class, null, 2, null);
    }

    @JvmStatic
    public static final FirewallModel getFirewallModel() {
        return (FirewallModel) getModule$default(FirewallModel.class, null, 2, null);
    }

    @JvmStatic
    public static final LoginSdkModel getLoginSdkModel() {
        return (LoginSdkModel) getModule$default(LoginSdkModel.class, null, 2, null);
    }

    @JvmStatic
    public static final MdmModel getMdmModel() {
        return (MdmModel) getModule$default(MdmModel.class, null, 2, null);
    }

    @JvmStatic
    public static final MessageModel getMessageModel() {
        return (MessageModel) getModule$default(MessageModel.class, null, 2, null);
    }

    @JvmStatic
    private static final <T> T getModule(Class<T> cls, String key) {
        return (T) ZRouter.INSTANCE.getModel(cls, key);
    }

    static Object getModule$default(Class cls, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return getModule(cls, str);
    }

    @JvmStatic
    public static final NotificationModel getNotificationModel() {
        return (NotificationModel) getModule$default(NotificationModel.class, null, 2, null);
    }

    @JvmStatic
    public static final PersonalAppModel getPersonalAppModel() {
        return (PersonalAppModel) getModule$default(PersonalAppModel.class, null, 2, null);
    }

    @JvmStatic
    public static final ResourceUpdateModel getResourceUpdateModel() {
        return (ResourceUpdateModel) getModule$default(ResourceUpdateModel.class, null, 2, null);
    }

    @JvmStatic
    public static final SignatureModel getSignatureModel() {
        return (SignatureModel) getModule$default(SignatureModel.class, null, 2, null);
    }

    @JvmStatic
    public static final SystemModel getSystemModel() {
        return (SystemModel) getModule$default(SystemModel.class, null, 2, null);
    }

    @JvmStatic
    public static final TestModel getTestModel() {
        return (TestModel) getModule$default(TestModel.class, null, 2, null);
    }

    @JvmStatic
    public static final ThemeModel getThemeModel() {
        return (ThemeModel) getModule$default(ThemeModel.class, null, 2, null);
    }

    @JvmStatic
    public static final TrafficModel getTrafficModel() {
        return (TrafficModel) getModule$default(TrafficModel.class, null, 2, null);
    }

    @JvmStatic
    public static final UserModel getUserModel() {
        return (UserModel) getModule$default(UserModel.class, null, 2, null);
    }

    @JvmStatic
    public static final VersionModel getVersionModel() {
        return (VersionModel) getModule$default(VersionModel.class, null, 2, null);
    }

    @JvmStatic
    public static final ViewPageModel getViewPageModel() {
        return (ViewPageModel) getModule$default(ViewPageModel.class, null, 2, null);
    }
}
