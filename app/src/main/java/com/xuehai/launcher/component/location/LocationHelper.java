package com.xuehai.launcher.component.location;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.zaze.utils.ZStringUtil;

public class LocationHelper {
    private static final float MIN_DISTANCE = 5.0f;
    private static final long MIN_TIME = 5000;
    private static final int TWO_MINUTES = 120000;
    private static GpsLocationListener gpsLocationListener;
    private static NetLocationListener netLocationListener;
    private static final LocationManager locationManager = (LocationManager) XhApplication.getInstance().getSystemService("location");
    private static Location currentLocation = null;

    private static boolean checkAndroidPermission(String str) {
        return ActivityCompat.checkSelfPermission(XhApplication.getInstance(), str) == 0;
    }

    public static Location getCurrentLocation() {
        return currentLocation;
    }

    protected static boolean isBetterLocation(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean zIsSameProvider = isSameProvider(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zIsSameProvider;
        }
        return true;
    }

    public static boolean isGpsEnable() {
        return locationManager.isProviderEnabled("gps");
    }

    private static boolean isSameProvider(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    private static void removeGpsUpdates() {
        GpsLocationListener gpsLocationListener2 = gpsLocationListener;
        if (gpsLocationListener2 != null) {
            locationManager.removeUpdates(gpsLocationListener2);
            gpsLocationListener = null;
        }
    }

    private static void removeNetUpdates() {
        NetLocationListener netLocationListener2 = netLocationListener;
        if (netLocationListener2 != null) {
            locationManager.removeUpdates(netLocationListener2);
            netLocationListener = null;
        }
    }

    private static void requestGpsLocationListener() {
        if (gpsLocationListener == null) {
            gpsLocationListener = new GpsLocationListener(new LocationListener() {
                @Override
                public void onLocationChanged(Location location) {
                    if (LocationHelper.isBetterLocation(location, LocationHelper.currentLocation)) {
                        LocationHelper.updateLocation(location);
                    }
                    LocationHelper.removeNetUpdates();
                }

                @Override
                public void onProviderDisabled(String str) {
                    LocationHelper.updateGpsStatus(ZStringUtil.format("onProviderDisabled: %s", str));
                }

                @Override
                public void onProviderEnabled(String str) {
                    LocationHelper.updateGpsStatus(ZStringUtil.format("onProviderEnabled: %s", str));
                }

                @Override
                public void onStatusChanged(String str, int i, Bundle bundle) {
                    LocationHelper.updateGpsStatus(ZStringUtil.format("onStatusChanged: %s, status: %d, extras: %s", str, Integer.valueOf(i), bundle));
                    if (i == 0) {
                        LocationHelper.updateGpsStatus("GPS服务丢失,切换至网络定位");
                        LocationHelper.requestNetLocationUpdates();
                    }
                }
            });
        }
        if (locationManager.getAllProviders().contains("gps")) {
            locationManager.requestLocationUpdates("gps", 5000L, 5.0f, gpsLocationListener);
        }
    }

    private static void requestNetLocationUpdates() {
        if (netLocationListener == null) {
            netLocationListener = new NetLocationListener(new LocationListener() {
                @Override
                public void onLocationChanged(Location location) {
                    LocationHelper.updateLocation(location);
                }

                @Override
                public void onProviderDisabled(String str) {
                    LocationHelper.updateGpsStatus(ZStringUtil.format("onProviderDisabled: %s", str));
                    LocationHelper.removeNetUpdates();
                }

                @Override
                public void onProviderEnabled(String str) {
                    LocationHelper.updateGpsStatus(ZStringUtil.format("onProviderEnabled: %s", str));
                }

                @Override
                public void onStatusChanged(String str, int i, Bundle bundle) {
                    LocationHelper.updateGpsStatus(ZStringUtil.format("onStatusChanged: %s, status: %d, extras: %s", str, Integer.valueOf(i), bundle));
                }
            });
        }
        if (locationManager.getAllProviders().contains("network")) {
            locationManager.requestLocationUpdates("network", 5000L, 0.0f, netLocationListener);
        }
    }

    public static void start() {
    }

    public static void stop() {
        removeNetUpdates();
        removeGpsUpdates();
    }

    private static void updateGpsStatus(String str) {
        MyLog.d("[Lc]::Location", str);
    }

    private static void updateLocation(Location location) {
        if (location != null) {
            currentLocation = location;
            String str = ZStringUtil.format("经纬度 : (%s,%s)", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()));
            MyLog.d("[Lc]::Location", str);
            LauncherSPUtil.setLocationInfo(str);
        }
    }
}
