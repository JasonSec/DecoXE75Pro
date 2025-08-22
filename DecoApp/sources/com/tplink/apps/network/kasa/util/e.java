package com.tplink.apps.network.kasa.util;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import td.a;

public class e implements LocationListener {

    /* renamed from: a  reason: collision with root package name */
    private String f44289a = e.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private LocationListener f44290b;

    /* renamed from: c  reason: collision with root package name */
    private LocationManager f44291c;

    public e(LocationListener locationListener, LocationManager locationManager) {
        this.f44290b = locationListener;
        this.f44291c = locationManager;
    }

    public void onLocationChanged(Location location) {
        LocationManager locationManager = this.f44291c;
        if (locationManager != null) {
            try {
                locationManager.removeUpdates(this);
            } catch (SecurityException e10) {
                a.e(this.f44289a, Log.getStackTraceString(e10));
            }
        }
        LocationListener locationListener = this.f44290b;
        if (locationListener != null) {
            locationListener.onLocationChanged(location);
        }
    }

    public void onProviderDisabled(String str) {
        LocationListener locationListener = this.f44290b;
        if (locationListener != null) {
            locationListener.onProviderDisabled(str);
        }
    }

    public void onProviderEnabled(String str) {
        LocationListener locationListener = this.f44290b;
        if (locationListener != null) {
            locationListener.onProviderEnabled(str);
        }
    }

    public void onStatusChanged(String str, int i10, Bundle bundle) {
        LocationListener locationListener = this.f44290b;
        if (locationListener != null) {
            locationListener.onStatusChanged(str, i10, bundle);
        }
    }
}
