package com.xuehai.launcher.component.location;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.xuehai.launcher.component.MyLog;

public class GpsLocationListener implements LocationListener {
    private final LocationListener locationListener;

    public GpsLocationListener(LocationListener locationListener) {
        this.locationListener = locationListener;
    }

    @Override
    public void onLocationChanged(Location location) {
        LocationListener locationListener;
        MyLog.d("[Lc]::Debug", "gpsLocationListener : onLocationChanged : " + location);
        if (location == null || (locationListener = this.locationListener) == null) {
            return;
        }
        locationListener.onLocationChanged(location);
    }

    @Override
    public void onProviderDisabled(String str) {
        MyLog.d("[Lc]::Debug", "gpsLocationListener : onProviderDisabled : " + str);
        LocationListener locationListener = this.locationListener;
        if (locationListener != null) {
            locationListener.onProviderDisabled(str);
        }
    }

    @Override
    public void onProviderEnabled(String str) {
        MyLog.d("[Lc]::Debug", "gpsLocationListener : onProviderEnabled : " + str);
        LocationListener locationListener = this.locationListener;
        if (locationListener != null) {
            locationListener.onProviderEnabled(str);
        }
    }

    @Override
    public void onStatusChanged(String str, int i, Bundle bundle) {
        MyLog.d("[Lc]::Debug", "gpsLocationListener : onStatusChanged : " + str);
        LocationListener locationListener = this.locationListener;
        if (locationListener != null) {
            locationListener.onStatusChanged(str, i, bundle);
        }
    }
}
