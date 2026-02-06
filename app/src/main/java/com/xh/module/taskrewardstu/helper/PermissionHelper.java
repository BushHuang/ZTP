package com.xh.module.taskrewardstu.helper;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.os.Build;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.xh.response.libcommon.manager.AppManager;
import com.xh.view.TipDialogHelper;
import com.xh.view.XHAlertDialog;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ<\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¨\u0006\u0014"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/PermissionHelper;", "", "()V", "checkCameraPermission", "", "activity", "Landroid/app/Activity;", "callBack", "Lcom/xh/module/taskrewardstu/helper/PermissionHelper$IPermissionCallBack;", "checkFilePermission", "showPermission", "titleText", "", "contentText", "negativeText", "positiveText", "callback", "Lcom/xh/module/taskrewardstu/helper/PermissionHelper$DialogCallback;", "DialogCallback", "IPermissionCallBack", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PermissionHelper {
    public static final PermissionHelper INSTANCE = new PermissionHelper();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/PermissionHelper$DialogCallback;", "", "()V", "onCancel", "", "onConfirm", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class DialogCallback {
        public void onCancel() {
        }

        public abstract void onConfirm();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/PermissionHelper$IPermissionCallBack;", "", "onGranted", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface IPermissionCallBack {
        void onGranted();
    }

    private PermissionHelper() {
    }

    public static void checkCameraPermission$default(PermissionHelper permissionHelper, Activity activity, IPermissionCallBack iPermissionCallBack, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 2) != 0) {
            iPermissionCallBack = null;
        }
        permissionHelper.checkCameraPermission(activity, iPermissionCallBack);
    }

    public static void checkFilePermission$default(PermissionHelper permissionHelper, Activity activity, IPermissionCallBack iPermissionCallBack, int i, Object obj) throws NoSuchMethodException, SecurityException {
        if ((i & 2) != 0) {
            iPermissionCallBack = null;
        }
        permissionHelper.checkFilePermission(activity, iPermissionCallBack);
    }

    public static void showPermission$default(PermissionHelper permissionHelper, Activity activity, String str, String str2, String str3, String str4, DialogCallback dialogCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "取消";
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            str4 = "确定";
        }
        permissionHelper.showPermission(activity, str, str2, str5, str4, dialogCallback);
    }

    public final void checkCameraPermission(final Activity activity, final IPermissionCallBack callBack) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        XXPermissions.with(activity).permission("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").request(new OnPermissionCallback() {
            @Override
            public void onDenied(List<String> permissions, boolean never) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (never) {
                    PermissionHelper permissionHelper = PermissionHelper.INSTANCE;
                    final Activity activity2 = activity;
                    permissionHelper.showPermission(activity2, "所需权限", "拍照与存储功能无使用权限，需清除应用数据。", "暂时退出应用", "清除应用数据", new DialogCallback() {
                        @Override
                        public void onCancel() {
                            AppManager.exitApp();
                        }

                        @Override
                        public void onConfirm() {
                            Object systemService = activity2.getSystemService("activity");
                            if (systemService == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
                            }
                            ActivityManager activityManager = (ActivityManager) systemService;
                            if (Build.VERSION.SDK_INT >= 19) {
                                try {
                                    activityManager.clearApplicationUserData();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    });
                }
            }

            @Override
            public void onGranted(List<String> permissions, boolean all) {
                IPermissionCallBack iPermissionCallBack;
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (!all || (iPermissionCallBack = callBack) == null) {
                    return;
                }
                iPermissionCallBack.onGranted();
            }
        });
    }

    public final void checkFilePermission(final Activity activity, final IPermissionCallBack callBack) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        XXPermissions.with(activity).permission("android.permission.WRITE_EXTERNAL_STORAGE").permission("android.permission.READ_EXTERNAL_STORAGE").request(new OnPermissionCallback() {
            @Override
            public void onDenied(List<String> permissions, boolean never) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (!never) {
                    PermissionHelper permissionHelper = PermissionHelper.INSTANCE;
                    final Activity activity2 = activity;
                    permissionHelper.showPermission(activity2, "您拒绝了该权限", "请授予权限，否则应用无法正常工作", "取消", "确定", new DialogCallback() {
                        @Override
                        public void onCancel() {
                            AppManager.exitApp();
                        }

                        @Override
                        public void onConfirm() throws NoSuchMethodException, SecurityException {
                            PermissionHelper.checkFilePermission$default(PermissionHelper.INSTANCE, activity2, null, 2, null);
                        }
                    });
                    return;
                }
                CPVDUser user = CPVDUserData.getUser(activity);
                if (user == null || 4 != user.getUserType()) {
                    PermissionHelper permissionHelper2 = PermissionHelper.INSTANCE;
                    final Activity activity3 = activity;
                    permissionHelper2.showPermission(activity3, "所需权限", "存储功能无使用权限，需清除应用数据。", "暂时退出应用", "清除应用数据", new DialogCallback() {
                        @Override
                        public void onCancel() {
                            AppManager.exitApp();
                        }

                        @Override
                        public void onConfirm() {
                            Object systemService = activity3.getSystemService("activity");
                            if (systemService == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
                            }
                            ActivityManager activityManager = (ActivityManager) systemService;
                            if (Build.VERSION.SDK_INT >= 19) {
                                try {
                                    activityManager.clearApplicationUserData();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    });
                } else {
                    PermissionHelper permissionHelper3 = PermissionHelper.INSTANCE;
                    final Activity activity4 = activity;
                    permissionHelper3.showPermission(activity4, "所需权限", "如果没有存储权限，此应用无法正常工作。打开应用程序设置屏幕以修改应用程序权限", "取消", "确定", new DialogCallback() {
                        @Override
                        public void onCancel() {
                            AppManager.exitApp();
                        }

                        @Override
                        public void onConfirm() {
                            XXPermissions.startPermissionActivity(activity4, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                        }
                    });
                }
            }

            @Override
            public void onGranted(List<String> permissions, boolean all) {
                IPermissionCallBack iPermissionCallBack;
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (!all || (iPermissionCallBack = callBack) == null) {
                    return;
                }
                iPermissionCallBack.onGranted();
            }
        });
    }

    public final void showPermission(Activity activity, String titleText, String contentText, String negativeText, String positiveText, final DialogCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        XHAlertDialog.DialogProperty dialogProperty = new XHAlertDialog.DialogProperty();
        dialogProperty.setTitle(titleText);
        dialogProperty.setContent(contentText);
        dialogProperty.setNegativeLab(negativeText);
        dialogProperty.setPositiveLab(positiveText);
        TipDialogHelper.show(activity, dialogProperty, new XHAlertDialog.DialogActionListener() {
            @Override
            public void onNegativeAction(Dialog p0) {
                if (p0 != null) {
                    p0.dismiss();
                }
                DialogCallback dialogCallback = callback;
                if (dialogCallback == null) {
                    return;
                }
                dialogCallback.onCancel();
            }

            @Override
            public void onPositiveAction(Dialog p0) {
                if (p0 != null) {
                    p0.dismiss();
                }
                DialogCallback dialogCallback = callback;
                if (dialogCallback == null) {
                    return;
                }
                dialogCallback.onConfirm();
            }

            @Override
            public void onReportAction(Dialog p0) {
                if (p0 == null) {
                    return;
                }
                p0.dismiss();
            }
        });
    }
}
