package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.PermissionChecker;
import java.util.Calendar;

class w {

    /* renamed from: d  reason: collision with root package name */
    private static final String f470d = "TwilightManager";

    /* renamed from: e  reason: collision with root package name */
    private static final int f471e = 6;

    /* renamed from: f  reason: collision with root package name */
    private static final int f472f = 22;

    /* renamed from: g  reason: collision with root package name */
    private static w f473g;

    /* renamed from: a  reason: collision with root package name */
    private final Context f474a;

    /* renamed from: b  reason: collision with root package name */
    private final LocationManager f475b;

    /* renamed from: c  reason: collision with root package name */
    private final a f476c = new a();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f477a;

        /* renamed from: b  reason: collision with root package name */
        long f478b;

        a() {
        }
    }

    @VisibleForTesting
    w(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f474a = context;
        this.f475b = locationManager;
    }

    static w a(@NonNull Context context) {
        if (f473g == null) {
            Context applicationContext = context.getApplicationContext();
            f473g = new w(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f473g;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location location = null;
        Location c10 = PermissionChecker.d(this.f474a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        if (PermissionChecker.d(this.f474a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = c("gps");
        }
        return (location == null || c10 == null) ? location != null ? location : c10 : location.getTime() > c10.getTime() ? location : c10;
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    private Location c(String str) {
        try {
            if (this.f475b.isProviderEnabled(str)) {
                return this.f475b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d(f470d, "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f476c.f478b > System.currentTimeMillis();
    }

    @VisibleForTesting
    static void f(w wVar) {
        f473g = wVar;
    }

    private void g(@NonNull Location location) {
        long j10;
        a aVar = this.f476c;
        long currentTimeMillis = System.currentTimeMillis();
        v b10 = v.b();
        v vVar = b10;
        vVar.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        vVar.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = true;
        if (b10.f469c != 1) {
            z10 = false;
        }
        boolean z11 = z10;
        long j11 = b10.f468b;
        long j12 = b10.f467a;
        long j13 = j11;
        b10.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j14 = b10.f468b;
        if (j13 == -1 || j12 == -1) {
            j10 = 43200000 + currentTimeMillis;
        } else {
            j10 = (currentTimeMillis > j12 ? j14 + 0 : currentTimeMillis > j13 ? j12 + 0 : j13 + 0) + 60000;
        }
        aVar.f477a = z11;
        aVar.f478b = j10;
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        a aVar = this.f476c;
        if (e()) {
            return aVar.f477a;
        }
        Location b10 = b();
        if (b10 != null) {
            g(b10);
            return aVar.f477a;
        }
        Log.i(f470d, "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
