package com.tplink.apps.network.kasa.util;

import android.app.Application;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.tplink.apps.network.kasa.bean.DeviceLocationInfo;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ol.o;

public class f {

    /* renamed from: e  reason: collision with root package name */
    private static final float f44292e = 1000.0f;

    /* renamed from: f  reason: collision with root package name */
    private static final long f44293f = 60000;

    /* renamed from: g  reason: collision with root package name */
    private static final long f44294g = 5000;

    /* renamed from: h  reason: collision with root package name */
    private static volatile f f44295h;

    /* renamed from: a  reason: collision with root package name */
    private Context f44296a;

    /* renamed from: b  reason: collision with root package name */
    private LocationManager f44297b;

    /* renamed from: c  reason: collision with root package name */
    private e f44298c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public io.reactivex.subjects.c<DeviceLocationInfo> f44299d = PublishSubject.l();

    class a implements ol.a {
        a() {
        }

        public void run() throws Exception {
            f.this.m();
        }
    }

    class b implements ol.a {
        b() {
        }

        public void run() throws Exception {
            f.this.m();
        }
    }

    class c implements o<Boolean, e0<DeviceLocationInfo>> {
        c() {
        }

        /* renamed from: a */
        public e0<DeviceLocationInfo> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? f.this.k() : z.just(new DeviceLocationInfo());
        }
    }

    class d implements LocationListener {
        d() {
        }

        public void onLocationChanged(Location location) {
            f.this.f44299d.onNext(f.this.f(location));
            if (!f.this.f44299d.g() && !f.this.f44299d.i()) {
                f.this.f44299d.onComplete();
            }
        }

        public void onProviderDisabled(String str) {
        }

        public void onProviderEnabled(String str) {
        }

        public void onStatusChanged(String str, int i10, Bundle bundle) {
        }
    }

    private String e() {
        String str;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        try {
            str = this.f44297b.getBestProvider(criteria, true);
        } catch (Exception unused) {
            str = null;
        }
        return TextUtils.isEmpty(str) ? "gps" : str;
    }

    /* access modifiers changed from: private */
    public DeviceLocationInfo f(Location location) {
        if (location != null) {
            Double valueOf = Double.valueOf(location.getLongitude());
            Double valueOf2 = Double.valueOf(location.getLatitude());
            if (!(valueOf.doubleValue() == 0.0d && valueOf2.doubleValue() == 0.0d)) {
                return new DeviceLocationInfo(valueOf, valueOf2);
            }
        }
        return new DeviceLocationInfo();
    }

    public static f h() {
        if (f44295h == null) {
            synchronized (f.class) {
                if (f44295h == null) {
                    f44295h = new f();
                }
            }
        }
        return f44295h;
    }

    private Location i(Context context) {
        List<String> list;
        Location location;
        if (this.f44297b == null) {
            return null;
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return null;
        }
        try {
            list = this.f44297b.getProviders(true);
        } catch (Exception unused) {
            list = null;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        Location location2 = null;
        for (String lastKnownLocation : list) {
            try {
                location = this.f44297b.getLastKnownLocation(lastKnownLocation);
            } catch (SecurityException unused2) {
                location = null;
            }
            if (location != null && (location2 == null || location.getAccuracy() < location2.getAccuracy())) {
                location2 = location;
            }
        }
        return location2;
    }

    /* access modifiers changed from: private */
    public e0<DeviceLocationInfo> k() {
        Location i10 = i(this.f44296a);
        if (i10 == null) {
            i10 = n();
        }
        return i10 != null ? z.just(f(i10)) : l();
    }

    private e0<DeviceLocationInfo> l() {
        DeviceLocationInfo deviceLocationInfo;
        if (this.f44297b == null) {
            deviceLocationInfo = new DeviceLocationInfo();
        } else {
            String e10 = e();
            e eVar = new e(new d(), this.f44297b);
            this.f44298c = eVar;
            try {
                this.f44297b.requestLocationUpdates(e10, f44293f, f44292e, eVar);
                return this.f44299d;
            } catch (SecurityException unused) {
                deviceLocationInfo = new DeviceLocationInfo();
            }
        }
        return z.just(deviceLocationInfo);
    }

    /* access modifiers changed from: private */
    public void m() {
        e eVar;
        LocationManager locationManager = this.f44297b;
        if (locationManager != null && (eVar = this.f44298c) != null) {
            try {
                locationManager.removeUpdates(eVar);
            } catch (Exception unused) {
            }
        }
    }

    private Location n() {
        if (this.f44297b == null) {
            return null;
        }
        try {
            return this.f44297b.getLastKnownLocation(e());
        } catch (SecurityException unused) {
            return null;
        }
    }

    public z<DeviceLocationInfo> g(long j10, boolean z10) {
        return z.just(Boolean.valueOf(z10)).flatMap(new c()).timeout(j10, TimeUnit.MILLISECONDS).onErrorReturnItem(new DeviceLocationInfo()).doOnDispose(new b()).doFinally(new a());
    }

    public void j(Application application) {
        this.f44296a = application;
        this.f44297b = (LocationManager) application.getSystemService("location");
    }
}
