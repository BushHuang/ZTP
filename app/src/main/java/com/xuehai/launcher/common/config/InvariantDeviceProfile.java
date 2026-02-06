package com.xuehai.launcher.common.config;

import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.DisplayUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class InvariantDeviceProfile {
    private static final float ICON_SIZE_DEFINED_IN_APP_DP = 60.0f;
    private static final String TAG = "[Lc]::DeviceProfile";
    private int fillResIconDpi;
    private int iconBitmapSize;
    private float iconSize;
    private float minHeightDps;
    private float minWidthDps;
    private String name;
    public int numColumns;
    public int numRows;

    public InvariantDeviceProfile() {
        this.numColumns = 4;
        init(getPredefinedDeviceProfiles());
    }

    private InvariantDeviceProfile(String str, int i, int i2, int i3, int i4, int i5) {
        this.numColumns = 4;
        this.name = str;
        this.minWidthDps = i;
        this.minHeightDps = i2;
        this.iconSize = i5;
        this.numRows = i3;
        this.numColumns = i4;
    }

    public InvariantDeviceProfile(ArrayList<InvariantDeviceProfile> arrayList) {
        this.numColumns = 4;
        init(arrayList);
    }

    static float dist(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    private static ArrayList<InvariantDeviceProfile> findClosestDeviceProfiles(final float f, final float f2, ArrayList<InvariantDeviceProfile> arrayList) {
        MyLog.v("[Lc]::DeviceProfile", "findClosestDeviceProfiles >> " + f + ":" + f2);
        Collections.sort(arrayList, new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return InvariantDeviceProfile.lambda$findClosestDeviceProfiles$0(f, f2, (InvariantDeviceProfile) obj, (InvariantDeviceProfile) obj2);
            }
        });
        return arrayList;
    }

    private int getLauncherIconDensity(int i) {
        int[] iArr = {120, 160, 213, 240, 320, 480};
        int i2 = Build.VERSION.SDK_INT >= 18 ? 640 : 480;
        for (int i3 = 5; i3 >= 0; i3--) {
            if ((iArr[i3] * 60.0f) / 160.0f >= i) {
                i2 = iArr[i3];
            }
        }
        return i2;
    }

    private ArrayList<InvariantDeviceProfile> getPredefinedDeviceProfiles() {
        ArrayList<InvariantDeviceProfile> arrayList = new ArrayList<>();
        if (ClientConfig.is2C()) {
            int iPxFromDp = (int) DisplayUtil.pxFromDp(72.0f);
            arrayList.add(new InvariantDeviceProfile("SM-P355C", 768, 1024, 4, 4, iPxFromDp));
            arrayList.add(new InvariantDeviceProfile("SM-P615C", 800, 1318, 5, 4, iPxFromDp));
            arrayList.add(new InvariantDeviceProfile("SM-P620", 800, 1318, 5, 4, iPxFromDp));
        } else {
            int iPxFromDp2 = (int) DisplayUtil.pxFromDp(60.0f);
            arrayList.add(new InvariantDeviceProfile("SM-P200", 600, 912, 5, 4, iPxFromDp2));
            arrayList.add(new InvariantDeviceProfile("SM-P200 接入屏幕适配后", 695, 1057, 5, 4, iPxFromDp2));
            arrayList.add(new InvariantDeviceProfile("BZT-W09", 600, 960, 5, 4, iPxFromDp2));
            arrayList.add(new InvariantDeviceProfile("BZT-W09 虚拟导航", 600, 926, 5, 4, iPxFromDp2));
            arrayList.add(new InvariantDeviceProfile("Lenovo TB-8604F", 601, 913, 5, 4, iPxFromDp2));
            arrayList.add(new InvariantDeviceProfile("SM-P355C", 768, 1024, 5, 4, iPxFromDp2));
            arrayList.add(new InvariantDeviceProfile("SM-P615C", 800, 1318, 6, 4, iPxFromDp2));
            arrayList.add(new InvariantDeviceProfile("SM-P620", 800, 1318, 6, 4, iPxFromDp2));
        }
        return arrayList;
    }

    private void init(ArrayList<InvariantDeviceProfile> arrayList) {
        DisplayUtil.init(BaseApplication.INSTANCE.getInstance());
        this.minWidthDps = DisplayUtil.getScreenWidthDp();
        float screenHeightDp = DisplayUtil.getScreenHeightDp();
        this.minHeightDps = screenHeightDp;
        InvariantDeviceProfile invariantDeviceProfile = findClosestDeviceProfiles(this.minWidthDps, screenHeightDp, arrayList).get(0);
        this.name = invariantDeviceProfile.name;
        float f = invariantDeviceProfile.iconSize;
        this.iconSize = f;
        this.numRows = invariantDeviceProfile.numRows;
        this.numColumns = invariantDeviceProfile.numColumns;
        int iRound = Math.round(DisplayUtil.pxFromDp(f));
        this.iconBitmapSize = iRound;
        if (iRound % 2 != 0) {
            this.iconBitmapSize = iRound + 1;
        }
        this.fillResIconDpi = getLauncherIconDensity(this.iconBitmapSize);
        MyLog.v("[Lc]::DeviceProfile", toString());
    }

    static int lambda$findClosestDeviceProfiles$0(float f, float f2, InvariantDeviceProfile invariantDeviceProfile, InvariantDeviceProfile invariantDeviceProfile2) {
        return (int) (dist(f, f2, invariantDeviceProfile.minWidthDps, invariantDeviceProfile.minHeightDps) - dist(f, f2, invariantDeviceProfile2.minWidthDps, invariantDeviceProfile2.minHeightDps));
    }

    public int getFillResIconDpi() {
        return this.fillResIconDpi;
    }

    public int getIconBitmapSize() {
        return this.iconBitmapSize;
    }

    public String toString() {
        return "InvariantDeviceProfile{name='" + this.name + "', iconSize=" + this.iconSize + ", iconBitmapSize=" + this.iconBitmapSize + ", fillResIconDpi=" + this.fillResIconDpi + ", numRows=" + this.numRows + ", numColumns=" + this.numColumns + ", minWidthDps=" + this.minWidthDps + ", minHeightDps=" + this.minHeightDps + '}';
    }
}
