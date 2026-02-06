package com.xuehai.launcher.data.spring;

import com.tencent.mmkv.MMKV;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.spring.SpringLabel;
import com.zaze.utils.date.DateUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u0002J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\tH\u0007¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/data/spring/SpringLabelManager;", "", "()V", "getLocalSpringLabels", "", "Lcom/xuehai/launcher/data/spring/SpringLabel;", "getMMKVLocalCachePath", "", "isHasSpringLabel", "", "timeMillis", "", "returnMMKV", "Lcom/tencent/mmkv/MMKV;", "filePath", "saveToLocal", "", "springLabel", "flag", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SpringLabelManager {
    public static final SpringLabelManager INSTANCE = new SpringLabelManager();

    private SpringLabelManager() {
    }

    private final String getMMKVLocalCachePath() {
        return FilePath.KEEP_DIR + "/filebases/" + BaseApplication.INSTANCE.getInstance().getPackageName() + "/spring_label";
    }

    public static boolean isHasSpringLabel$default(SpringLabelManager springLabelManager, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return springLabelManager.isHasSpringLabel(j);
    }

    private final MMKV returnMMKV(String filePath) {
        if (XHStringUtil.isSpace(filePath)) {
            throw new NullPointerException("Filepath must not be empty!");
        }
        String fileName = XHFileUtil.getFileName(filePath);
        String fileParentPath = XHFileUtil.getFileParentPath(filePath);
        if (Intrinsics.areEqual(fileName, filePath) || Intrinsics.areEqual(fileParentPath, filePath)) {
            throw new IllegalArgumentException("It's must be file!");
        }
        try {
            return MMKV.mmkvWithID(fileName, 2, "", fileParentPath);
        } catch (Exception e) {
            MyLog.e(e);
            return (MMKV) null;
        }
    }

    static MMKV returnMMKV$default(SpringLabelManager springLabelManager, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = springLabelManager.getMMKVLocalCachePath();
        }
        return springLabelManager.returnMMKV(str);
    }

    @JvmStatic
    public static final void saveToLocal(SpringLabel springLabel, boolean flag) {
        Intrinsics.checkNotNullParameter(springLabel, "springLabel");
        MMKV mmkvReturnMMKV$default = returnMMKV$default(INSTANCE, null, 1, null);
        if (mmkvReturnMMKV$default != null) {
            mmkvReturnMMKV$default.putBoolean(String.valueOf(springLabel.dayStart()), flag).apply();
        }
    }

    public static void saveToLocal$default(SpringLabel springLabel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        saveToLocal(springLabel, z);
    }

    public final List<SpringLabel> getLocalSpringLabels() {
        boolean z = true;
        MMKV mmkvReturnMMKV$default = returnMMKV$default(this, null, 1, null);
        if (mmkvReturnMMKV$default == null) {
            return null;
        }
        String[] strArrAllKeys = mmkvReturnMMKV$default.allKeys();
        if (strArrAllKeys != null) {
            if (!(strArrAllKeys.length == 0)) {
                z = false;
            }
        }
        if (z) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArrAllKeys.length);
        for (String str : strArrAllKeys) {
            if (mmkvReturnMMKV$default.getBoolean(str, false)) {
                SpringLabel.Companion companion = SpringLabel.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(str, "it");
                SpringLabel springLabel = companion.getSpringLabel(Long.parseLong(str));
                if (springLabel != null) {
                    arrayList.add(springLabel);
                }
            }
        }
        return arrayList;
    }

    public final boolean isHasSpringLabel(long timeMillis) {
        long dayStart = DateUtil.getDayStart(timeMillis);
        MMKV mmkvReturnMMKV$default = returnMMKV$default(this, null, 1, null);
        if (mmkvReturnMMKV$default != null) {
            return mmkvReturnMMKV$default.getBoolean(String.valueOf(dayStart), false);
        }
        return false;
    }
}
