package com.xuehai.launcher.plugin;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.open.msg.EntryItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R!\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/plugin/ShareApp;", "", "packageName", "", "action", "(Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "appIcon", "Landroid/graphics/Bitmap;", "getAppIcon", "()Landroid/graphics/Bitmap;", "setAppIcon", "(Landroid/graphics/Bitmap;)V", "appName", "getAppName", "setAppName", "(Ljava/lang/String;)V", "getPackageName", "scenes", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/plugin/ShareApp$Scene;", "Lkotlin/collections/ArrayList;", "getScenes", "()Ljava/util/ArrayList;", "toString", "Companion", "Scene", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ShareApp {

    public static final Companion INSTANCE = new Companion(null);
    private final String action;
    private Bitmap appIcon;
    private String appName;
    private final String packageName;
    private final ArrayList<Scene> scenes;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/plugin/ShareApp$Companion;", "", "()V", "transform", "Lcom/xuehai/launcher/plugin/ShareApp;", "entry", "Lcom/xuehai/open/msg/EntryItem;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShareApp transform(EntryItem entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            String packageName = entry.getPackageName();
            if (packageName == null || packageName.length() == 0) {
                return null;
            }
            String action = entry.getAction();
            if (action == null || action.length() == 0) {
                return null;
            }
            String packageName2 = entry.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "entry.packageName");
            String action2 = entry.getAction();
            Intrinsics.checkNotNullExpressionValue(action2, "entry.action");
            ShareApp shareApp = new ShareApp(packageName2, action2);
            shareApp.setAppIcon(ApplicationManager.getAppIcon(entry.getPackageName()));
            shareApp.setAppName(ApplicationManager.getAppNameHasDefault(entry.getPackageName(), ""));
            List<EntryItem.Scene> scenes = entry.getScenes();
            if (scenes != null) {
                for (EntryItem.Scene scene : scenes) {
                    Scene.Companion companion = Scene.INSTANCE;
                    String packageName3 = entry.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName3, "entry.packageName");
                    Intrinsics.checkNotNullExpressionValue(scene, "scene");
                    Scene sceneTransform = companion.transform(packageName3, scene);
                    if (sceneTransform != null) {
                        shareApp.getScenes().add(sceneTransform);
                    }
                }
            }
            return shareApp;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/plugin/ShareApp$Scene;", "", "sceneName", "", "type", "(Ljava/lang/String;Ljava/lang/String;)V", "sceneIcon", "Landroid/graphics/Bitmap;", "getSceneIcon", "()Landroid/graphics/Bitmap;", "setSceneIcon", "(Landroid/graphics/Bitmap;)V", "getSceneName", "()Ljava/lang/String;", "getType", "toString", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Scene {
        private static final String ASSETS_TAG = "asset://";

        public static final Companion INSTANCE = new Companion(null);
        private Bitmap sceneIcon;
        private final String sceneName;
        private final String type;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/plugin/ShareApp$Scene$Companion;", "", "()V", "ASSETS_TAG", "", "transform", "Lcom/xuehai/launcher/plugin/ShareApp$Scene;", "packageName", "sc", "Lcom/xuehai/open/msg/EntryItem$Scene;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Scene transform(String packageName, EntryItem.Scene sc) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(sc, "sc");
                String type = sc.getType();
                if (type == null || type.length() == 0) {
                    return null;
                }
                String name = sc.getName();
                String type2 = sc.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "sc.type");
                Scene scene = new Scene(name, type2);
                String icon = sc.getIcon();
                if (!(icon == null || icon.length() == 0)) {
                    String icon2 = sc.getIcon();
                    Intrinsics.checkNotNullExpressionValue(icon2, "sc.icon");
                    if (StringsKt.startsWith$default(icon2, "asset://", false, 2, (Object) null)) {
                        try {
                            AssetManager assets = BaseApplication.INSTANCE.getInstance().getPackageManager().getResourcesForApplication(packageName).getAssets();
                            String icon3 = sc.getIcon();
                            Intrinsics.checkNotNullExpressionValue(icon3, "sc.icon");
                            scene.setSceneIcon(BitmapFactory.decodeStream(assets.open((String) StringsKt.split$default((CharSequence) icon3, new String[]{"asset://"}, false, 0, 6, (Object) null).get(1))));
                        } catch (Exception e) {
                            MyLog.w("[Lc]::Debug", "load scene icon failed : " + e.getMessage());
                        }
                    }
                }
                return scene;
            }
        }

        public Scene(String str, String str2) {
            Intrinsics.checkNotNullParameter(str2, "type");
            this.sceneName = str;
            this.type = str2;
        }

        public final Bitmap getSceneIcon() {
            return this.sceneIcon;
        }

        public final String getSceneName() {
            return this.sceneName;
        }

        public final String getType() {
            return this.type;
        }

        public final void setSceneIcon(Bitmap bitmap) {
            this.sceneIcon = bitmap;
        }

        public String toString() {
            return "Scene(sceneName=" + this.sceneName + ", type='" + this.type + "', sceneIcon=" + this.sceneIcon + ')';
        }
    }

    public ShareApp(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "action");
        this.packageName = str;
        this.action = str2;
        this.scenes = new ArrayList<>();
    }

    public final String getAction() {
        return this.action;
    }

    public final Bitmap getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final ArrayList<Scene> getScenes() {
        return this.scenes;
    }

    public final void setAppIcon(Bitmap bitmap) {
        this.appIcon = bitmap;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public String toString() {
        return "ShareApp(packageName='" + this.packageName + "', action='" + this.action + "', appIcon=" + this.appIcon + ", appName=" + this.appName + ", scenes=" + this.scenes + ')';
    }
}
