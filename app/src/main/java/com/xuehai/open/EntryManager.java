package com.xuehai.open;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.xuehai.open.msg.EntryItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\tH\u0002J\u0016\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0005J\u0016\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0005R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u000bj\b\u0012\u0004\u0012\u00020\u0005`\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/open/EntryManager;", "", "()V", "entryItemMap", "Ljava/util/HashMap;", "", "Lcom/xuehai/open/msg/EntryItem;", "Lkotlin/collections/HashMap;", "isInit", "", "supportMedias", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "findEntry", "context", "Landroid/content/Context;", "scene", "targetPkg", "getAllEntries", "", "init", "", "force", "isMediaTypeSupport", "mediaType", "removeEntry", "packageName", "tryToAddEntry", "open_release"}, k = 1, mv = {1, 1, 15})
public final class EntryManager {
    private static boolean isInit;
    public static final EntryManager INSTANCE = new EntryManager();
    private static final HashMap<String, EntryItem> entryItemMap = new HashMap<>();
    private static final HashSet<String> supportMedias = new HashSet<>();

    private EntryManager() {
    }

    public static EntryItem findEntry$default(EntryManager entryManager, Context context, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "all";
        }
        return entryManager.findEntry(context, str, str2);
    }

    private final void init(Context context, boolean force) {
        if (force || !isInit) {
            List<ApplicationInfo> installedApplications = context.getPackageManager().getInstalledApplications(0);
            Intrinsics.checkExpressionValueIsNotNull(installedApplications, "context.packageManager.getInstalledApplications(0)");
            ArrayList<ApplicationInfo> arrayList = new ArrayList();
            Iterator<T> it = installedApplications.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((((ApplicationInfo) next).flags & 1) == 0) {
                    arrayList.add(next);
                }
            }
            for (ApplicationInfo applicationInfo : arrayList) {
                EntryManager entryManager = INSTANCE;
                String str = applicationInfo.packageName;
                Intrinsics.checkExpressionValueIsNotNull(str, "app.packageName");
                entryManager.tryToAddEntry(context, str);
            }
            isInit = true;
        }
    }

    static void init$default(EntryManager entryManager, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        entryManager.init(context, z);
    }

    public final synchronized EntryItem findEntry(Context context, String scene, String targetPkg) {
        String str;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (Intrinsics.areEqual("all", scene)) {
            Map<String, EntryItem> allEntries = getAllEntries(context);
            EntryItem entryItem = allEntries.get("com.xh.zhitongyunstu");
            if (entryItem == null) {
                entryItem = allEntries.get("com.xh.zhitongyuntch");
            }
            if (entryItem != null) {
                return entryItem;
            }
            str = targetPkg;
            if (!(str != null || str.length() == 0)) {
                return null;
            }
            if (!entryItemMap.containsKey(targetPkg)) {
                tryToAddEntry(context, targetPkg);
            }
            return entryItemMap.get(targetPkg);
        }
        String str2 = scene;
        if (str2 == null || str2.length() == 0) {
        }
        str = targetPkg;
        if (str != null) {
            if (!(str != null || str.length() == 0)) {
            }
        }
    }

    public final synchronized Map<String, EntryItem> getAllEntries(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        init$default(this, context, false, 2, null);
        return entryItemMap;
    }

    public final synchronized boolean isMediaTypeSupport(Context context, String mediaType) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(mediaType, "mediaType");
        init$default(this, context, false, 2, null);
        return supportMedias.contains(mediaType);
    }

    public final synchronized void removeEntry(String packageName) {
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        entryItemMap.remove(packageName);
        supportMedias.clear();
        Collection<EntryItem> collectionValues = entryItemMap.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "entryItemMap.values");
        for (EntryItem entryItem : collectionValues) {
            Intrinsics.checkExpressionValueIsNotNull(entryItem, "item");
            List<EntryItem.Scene> scenes = entryItem.getScenes();
            if (scenes != null) {
                Iterator<T> it = scenes.iterator();
                while (it.hasNext()) {
                    supportMedias.addAll(((EntryItem.Scene) it.next()).mediaSet());
                }
            }
        }
    }

    public final synchronized void tryToAddEntry(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        if (packageName == context.getPackageName()) {
            return;
        }
        Log.v("addEntry", "addEntry " + packageName);
        EntryItem entryItem = (EntryItem) OpenUtil.parseJson(OpenUtil.INSTANCE.readAssetResource(context, packageName), EntryItem.class);
        if (entryItem != null) {
            String action = entryItem.getAction();
            if (!(action == null || action.length() == 0)) {
                entryItem.setPackageName(packageName);
                entryItemMap.put(packageName, entryItem);
                List<EntryItem.Scene> scenes = entryItem.getScenes();
                if (scenes != null) {
                    Iterator<T> it = scenes.iterator();
                    while (it.hasNext()) {
                        supportMedias.addAll(((EntryItem.Scene) it.next()).mediaSet());
                    }
                }
            }
        }
    }
}
