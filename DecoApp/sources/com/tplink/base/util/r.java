package com.tplink.base.util;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class r {

    /* renamed from: a  reason: collision with root package name */
    private static final double f45412a = 6378.137d;

    /* renamed from: b  reason: collision with root package name */
    private static final int f45413b = 0;

    public static Double a(double d10, double d11, double d12, double d13) {
        try {
            double c10 = c(d10);
            double c11 = c(d12);
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
            decimalFormat.applyPattern("#0.00");
            return Double.valueOf(decimalFormat.format(((double) Math.round(((Math.asin(Math.sqrt(Math.pow(Math.sin((c10 - c11) / 2.0d), 2.0d) + ((Math.cos(c10) * Math.cos(c11)) * Math.pow(Math.sin((c(d11) - c(d13)) / 2.0d), 2.0d)))) * 2.0d) * f45412a) * 10000.0d)) / 10000.0d));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Location b(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        Location location = null;
        for (String lastKnownLocation : locationManager.getProviders(true)) {
            Location lastKnownLocation2 = locationManager.getLastKnownLocation(lastKnownLocation);
            if (lastKnownLocation2 != null && (location == null || lastKnownLocation2.getAccuracy() < location.getAccuracy())) {
                location = lastKnownLocation2;
            }
        }
        return location;
    }

    private static double c(double d10) {
        return (d10 * 3.141592653589793d) / 180.0d;
    }
}
