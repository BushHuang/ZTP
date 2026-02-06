package com.xuehai.launcher.component.location;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

public class NetLocationListener implements LocationListener {
    private final LocationListener locationListener;

    public NetLocationListener(LocationListener locationListener) {
        this.locationListener = locationListener;
    }

    @Override
    public void onLocationChanged(Location location) {
        LocationListener locationListener;
        if (location == null || (locationListener = this.locationListener) == null) {
            return;
        }
        locationListener.onLocationChanged(location);
    }

    @Override
    public void onProviderDisabled(String str) {
        LocationListener locationListener = this.locationListener;
        if (locationListener != null) {
            locationListener.onProviderDisabled(str);
        }
    }

    @Override
    public void onProviderEnabled(String str) {
        LocationListener locationListener = this.locationListener;
        if (locationListener != null) {
            locationListener.onProviderEnabled(str);
        }
    }

    @Override
    public void onStatusChanged(String str, int i, Bundle bundle) {
        LocationListener locationListener = this.locationListener;
        if (locationListener != null) {
            locationListener.onStatusChanged(str, i, bundle);
        }
    }
}
