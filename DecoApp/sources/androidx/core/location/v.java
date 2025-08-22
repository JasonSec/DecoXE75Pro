package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.core.location.GnssStatusCompat;
import androidx.core.util.r;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public final class v {

    /* renamed from: a  reason: collision with root package name */
    private static final long f9112a = 30000;

    /* renamed from: b  reason: collision with root package name */
    private static final long f9113b = 10000;

    /* renamed from: c  reason: collision with root package name */
    private static final long f9114c = 5;

    /* renamed from: d  reason: collision with root package name */
    private static Field f9115d;

    /* renamed from: e  reason: collision with root package name */
    private static Class<?> f9116e;

    /* renamed from: f  reason: collision with root package name */
    private static Method f9117f;

    /* renamed from: g  reason: collision with root package name */
    private static Method f9118g;
    @GuardedBy("sLocationListeners")

    /* renamed from: h  reason: collision with root package name */
    static final WeakHashMap<k, WeakReference<l>> f9119h = new WeakHashMap<>();

    @RequiresApi(19)
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Class<?> f9120a;

        /* renamed from: b  reason: collision with root package name */
        private static Method f9121b;

        private a() {
        }

        @DoNotInline
        static boolean a(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, r rVar, Looper looper) {
            try {
                if (f9120a == null) {
                    f9120a = Class.forName("android.location.LocationRequest");
                }
                if (f9121b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", new Class[]{f9120a, LocationListener.class, Looper.class});
                    f9121b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest i10 = locationRequestCompat.i(str);
                if (i10 != null) {
                    f9121b.invoke(locationManager, new Object[]{i10, rVar, looper});
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        @DoNotInline
        static boolean b(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, l lVar) {
            try {
                if (f9120a == null) {
                    f9120a = Class.forName("android.location.LocationRequest");
                }
                if (f9121b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", new Class[]{f9120a, LocationListener.class, Looper.class});
                    f9121b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest i10 = locationRequestCompat.i(str);
                if (i10 != null) {
                    synchronized (v.f9119h) {
                        f9121b.invoke(locationManager, new Object[]{i10, lVar, Looper.getMainLooper()});
                        v.p(locationManager, lVar);
                    }
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }
    }

    @RequiresApi(24)
    static class b {
        private b() {
        }

        @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
        @DoNotInline
        static boolean a(@NonNull LocationManager locationManager, @NonNull GnssMeasurementsEvent.Callback callback, @NonNull Handler handler) {
            return locationManager.registerGnssMeasurementsCallback(callback, handler);
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        @DoNotInline
        static boolean b(LocationManager locationManager, Handler handler, Executor executor, GnssStatusCompat.a aVar) {
            r.a(handler != null);
            androidx.collection.l<Object, Object> lVar = g.f9130a;
            synchronized (lVar) {
                m mVar = (m) lVar.get(aVar);
                if (mVar == null) {
                    mVar = new m(aVar);
                } else {
                    mVar.j();
                }
                mVar.i(executor);
                if (!locationManager.registerGnssStatusCallback(mVar, handler)) {
                    return false;
                }
                lVar.put(aVar, mVar);
                return true;
            }
        }

        @DoNotInline
        static void c(@NonNull LocationManager locationManager, @NonNull GnssMeasurementsEvent.Callback callback) {
            locationManager.unregisterGnssMeasurementsCallback(callback);
        }

        @DoNotInline
        static void d(LocationManager locationManager, Object obj) {
            if (obj instanceof m) {
                ((m) obj).j();
            }
            locationManager.unregisterGnssStatusCallback((GnssStatus.Callback) obj);
        }
    }

    @RequiresApi(28)
    private static class c {
        private c() {
        }

        @DoNotInline
        static String a(LocationManager locationManager) {
            return locationManager.getGnssHardwareModelName();
        }

        @DoNotInline
        static int b(LocationManager locationManager) {
            return locationManager.getGnssYearOfHardware();
        }

        @DoNotInline
        static boolean c(LocationManager locationManager) {
            return locationManager.isLocationEnabled();
        }
    }

    @RequiresApi(30)
    private static class d {

        /* renamed from: a  reason: collision with root package name */
        private static Class<?> f9122a;

        /* renamed from: b  reason: collision with root package name */
        private static Method f9123b;

        private d() {
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        @DoNotInline
        static void a(LocationManager locationManager, @NonNull String str, @Nullable androidx.core.os.d dVar, @NonNull Executor executor, @NonNull androidx.core.util.d<Location> dVar2) {
            CancellationSignal cancellationSignal = dVar != null ? (CancellationSignal) dVar.b() : null;
            Objects.requireNonNull(dVar2);
            locationManager.getCurrentLocation(str, cancellationSignal, executor, new b0(dVar2));
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        @DoNotInline
        public static boolean b(LocationManager locationManager, Handler handler, Executor executor, GnssStatusCompat.a aVar) {
            androidx.collection.l<Object, Object> lVar = g.f9130a;
            synchronized (lVar) {
                h hVar = (h) lVar.get(aVar);
                if (hVar == null) {
                    hVar = new h(aVar);
                }
                if (!locationManager.registerGnssStatusCallback(executor, hVar)) {
                    return false;
                }
                lVar.put(aVar, hVar);
                return true;
            }
        }

        @DoNotInline
        public static boolean c(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, Executor executor, r rVar) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    if (f9122a == null) {
                        f9122a = Class.forName("android.location.LocationRequest");
                    }
                    if (f9123b == null) {
                        Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", new Class[]{f9122a, Executor.class, LocationListener.class});
                        f9123b = declaredMethod;
                        declaredMethod.setAccessible(true);
                    }
                    LocationRequest i10 = locationRequestCompat.i(str);
                    if (i10 != null) {
                        f9123b.invoke(locationManager, new Object[]{i10, executor, rVar});
                        return true;
                    }
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                }
            }
            return false;
        }
    }

    @RequiresApi(31)
    private static class e {
        private e() {
        }

        @DoNotInline
        static boolean a(LocationManager locationManager, @NonNull String str) {
            return locationManager.hasProvider(str);
        }

        @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
        @DoNotInline
        static boolean b(@NonNull LocationManager locationManager, @NonNull Executor executor, @NonNull GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(executor, callback);
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        @DoNotInline
        static void c(LocationManager locationManager, @NonNull String str, @NonNull LocationRequest locationRequest, @NonNull Executor executor, @NonNull LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    private static final class f implements LocationListener {

        /* renamed from: a  reason: collision with root package name */
        private final LocationManager f9124a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f9125b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f9126c = new Handler(Looper.getMainLooper());

        /* renamed from: d  reason: collision with root package name */
        private androidx.core.util.d<Location> f9127d;
        @GuardedBy("this")

        /* renamed from: e  reason: collision with root package name */
        private boolean f9128e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        Runnable f9129f;

        f(LocationManager locationManager, Executor executor, androidx.core.util.d<Location> dVar) {
            this.f9124a = locationManager;
            this.f9125b = executor;
            this.f9127d = dVar;
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        private void d() {
            this.f9127d = null;
            this.f9124a.removeUpdates(this);
            Runnable runnable = this.f9129f;
            if (runnable != null) {
                this.f9126c.removeCallbacks(runnable);
                this.f9129f = null;
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f() {
            this.f9129f = null;
            onLocationChanged((Location) null);
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void c() {
            synchronized (this) {
                if (!this.f9128e) {
                    this.f9128e = true;
                    d();
                }
            }
        }

        @SuppressLint({"MissingPermission"})
        public void g(long j10) {
            synchronized (this) {
                if (!this.f9128e) {
                    f0 f0Var = new f0(this);
                    this.f9129f = f0Var;
                    this.f9126c.postDelayed(f0Var, j10);
                }
            }
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void onLocationChanged(@Nullable Location location) {
            synchronized (this) {
                if (!this.f9128e) {
                    this.f9128e = true;
                    this.f9125b.execute(new g0(this.f9127d, location));
                    d();
                }
            }
        }

        @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void onProviderDisabled(@NonNull String str) {
            onLocationChanged((Location) null);
        }

        public void onProviderEnabled(@NonNull String str) {
        }

        public void onStatusChanged(String str, int i10, Bundle bundle) {
        }
    }

    private static class g {
        @GuardedBy("sGnssStatusListeners")

        /* renamed from: a  reason: collision with root package name */
        static final androidx.collection.l<Object, Object> f9130a = new androidx.collection.l<>();

        private g() {
        }
    }

    @RequiresApi(30)
    private static class h extends GnssStatus.Callback {

        /* renamed from: a  reason: collision with root package name */
        final GnssStatusCompat.a f9131a;

        h(GnssStatusCompat.a aVar) {
            r.b(aVar != null, "invalid null callback");
            this.f9131a = aVar;
        }

        public void onFirstFix(int i10) {
            this.f9131a.a(i10);
        }

        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            this.f9131a.b(GnssStatusCompat.n(gnssStatus));
        }

        public void onStarted() {
            this.f9131a.c();
        }

        public void onStopped() {
            this.f9131a.d();
        }
    }

    private static class i implements GpsStatus.Listener {

        /* renamed from: a  reason: collision with root package name */
        private final LocationManager f9132a;

        /* renamed from: b  reason: collision with root package name */
        final GnssStatusCompat.a f9133b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        volatile Executor f9134c;

        i(LocationManager locationManager, GnssStatusCompat.a aVar) {
            r.b(aVar != null, "invalid null callback");
            this.f9132a = locationManager;
            this.f9133b = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(Executor executor) {
            if (this.f9134c == executor) {
                this.f9133b.c();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(Executor executor) {
            if (this.f9134c == executor) {
                this.f9133b.d();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(Executor executor, int i10) {
            if (this.f9134c == executor) {
                this.f9133b.a(i10);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(Executor executor, GnssStatusCompat gnssStatusCompat) {
            if (this.f9134c == executor) {
                this.f9133b.b(gnssStatusCompat);
            }
        }

        public void i(Executor executor) {
            r.n(this.f9134c == null);
            this.f9134c = executor;
        }

        public void j() {
            this.f9134c = null;
        }

        @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
        public void onGpsStatusChanged(int i10) {
            Runnable runnable;
            Runnable runnable2;
            GpsStatus gpsStatus;
            Executor executor = this.f9134c;
            if (executor != null) {
                if (i10 == 1) {
                    runnable = new h0(this, executor);
                } else if (i10 != 2) {
                    if (i10 == 3) {
                        GpsStatus gpsStatus2 = this.f9132a.getGpsStatus((GpsStatus) null);
                        if (gpsStatus2 != null) {
                            runnable2 = new j0(this, executor, gpsStatus2.getTimeToFirstFix());
                        } else {
                            return;
                        }
                    } else if (i10 == 4 && (gpsStatus = this.f9132a.getGpsStatus((GpsStatus) null)) != null) {
                        runnable2 = new k0(this, executor, GnssStatusCompat.o(gpsStatus));
                    } else {
                        return;
                    }
                    executor.execute(runnable2);
                    return;
                } else {
                    runnable = new i0(this, executor);
                }
                executor.execute(runnable);
            }
        }
    }

    private static final class j implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f9135a;

        j(@NonNull Handler handler) {
            this.f9135a = (Handler) r.l(handler);
        }

        public void execute(@NonNull Runnable runnable) {
            if (Looper.myLooper() == this.f9135a.getLooper()) {
                runnable.run();
            } else if (!this.f9135a.post((Runnable) r.l(runnable))) {
                throw new RejectedExecutionException(this.f9135a + " is shutting down");
            }
        }
    }

    private static class k {

        /* renamed from: a  reason: collision with root package name */
        final String f9136a;

        /* renamed from: b  reason: collision with root package name */
        final r f9137b;

        k(String str, r rVar) {
            this.f9136a = (String) androidx.core.util.m.e(str, "invalid null provider");
            this.f9137b = (r) androidx.core.util.m.e(rVar, "invalid null listener");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f9136a.equals(kVar.f9136a) && this.f9137b.equals(kVar.f9137b);
        }

        public int hashCode() {
            return androidx.core.util.m.b(this.f9136a, this.f9137b);
        }
    }

    private static class l implements LocationListener {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        volatile k f9138a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f9139b;

        l(@Nullable k kVar, Executor executor) {
            this.f9138a = kVar;
            this.f9139b = executor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(int i10) {
            k kVar = this.f9138a;
            if (kVar != null) {
                kVar.f9137b.onFlushComplete(i10);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(Location location) {
            k kVar = this.f9138a;
            if (kVar != null) {
                kVar.f9137b.onLocationChanged(location);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(List list) {
            k kVar = this.f9138a;
            if (kVar != null) {
                kVar.f9137b.onLocationChanged(list);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k(String str) {
            k kVar = this.f9138a;
            if (kVar != null) {
                kVar.f9137b.onProviderDisabled(str);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void l(String str) {
            k kVar = this.f9138a;
            if (kVar != null) {
                kVar.f9137b.onProviderEnabled(str);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void m(String str, int i10, Bundle bundle) {
            k kVar = this.f9138a;
            if (kVar != null) {
                kVar.f9137b.onStatusChanged(str, i10, bundle);
            }
        }

        public k g() {
            return (k) androidx.core.util.m.d(this.f9138a);
        }

        public void n() {
            this.f9138a = null;
        }

        public void onFlushComplete(int i10) {
            if (this.f9138a != null) {
                this.f9139b.execute(new m0(this, i10));
            }
        }

        public void onLocationChanged(@NonNull Location location) {
            if (this.f9138a != null) {
                this.f9139b.execute(new p0(this, location));
            }
        }

        public void onLocationChanged(@NonNull List<Location> list) {
            if (this.f9138a != null) {
                this.f9139b.execute(new n0(this, list));
            }
        }

        public void onProviderDisabled(@NonNull String str) {
            if (this.f9138a != null) {
                this.f9139b.execute(new o0(this, str));
            }
        }

        public void onProviderEnabled(@NonNull String str) {
            if (this.f9138a != null) {
                this.f9139b.execute(new l0(this, str));
            }
        }

        public void onStatusChanged(String str, int i10, Bundle bundle) {
            if (this.f9138a != null) {
                this.f9139b.execute(new q0(this, str, i10, bundle));
            }
        }
    }

    @RequiresApi(24)
    private static class m extends GnssStatus.Callback {

        /* renamed from: a  reason: collision with root package name */
        final GnssStatusCompat.a f9140a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        volatile Executor f9141b;

        m(GnssStatusCompat.a aVar) {
            r.b(aVar != null, "invalid null callback");
            this.f9140a = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(Executor executor, int i10) {
            if (this.f9141b == executor) {
                this.f9140a.a(i10);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(Executor executor, GnssStatus gnssStatus) {
            if (this.f9141b == executor) {
                this.f9140a.b(GnssStatusCompat.n(gnssStatus));
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(Executor executor) {
            if (this.f9141b == executor) {
                this.f9140a.c();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(Executor executor) {
            if (this.f9141b == executor) {
                this.f9140a.d();
            }
        }

        public void i(Executor executor) {
            boolean z10 = true;
            r.b(executor != null, "invalid null executor");
            if (this.f9141b != null) {
                z10 = false;
            }
            r.n(z10);
            this.f9141b = executor;
        }

        public void j() {
            this.f9141b = null;
        }

        public void onFirstFix(int i10) {
            Executor executor = this.f9141b;
            if (executor != null) {
                executor.execute(new t0(this, executor, i10));
            }
        }

        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            Executor executor = this.f9141b;
            if (executor != null) {
                executor.execute(new s0(this, executor, gnssStatus));
            }
        }

        public void onStarted() {
            Executor executor = this.f9141b;
            if (executor != null) {
                executor.execute(new r0(this, executor));
            }
        }

        public void onStopped() {
            Executor executor = this.f9141b;
            if (executor != null) {
                executor.execute(new u0(this, executor));
            }
        }
    }

    private v() {
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void c(@NonNull LocationManager locationManager, @NonNull String str, @Nullable androidx.core.os.d dVar, @NonNull Executor executor, @NonNull androidx.core.util.d<Location> dVar2) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.a(locationManager, str, dVar, executor, dVar2);
            return;
        }
        if (dVar != null) {
            dVar.e();
        }
        Location lastKnownLocation = locationManager.getLastKnownLocation(str);
        if (lastKnownLocation == null || SystemClock.elapsedRealtime() - g.c(lastKnownLocation) >= f9113b) {
            f fVar = new f(locationManager, executor, dVar2);
            locationManager.requestLocationUpdates(str, 0, 0.0f, fVar, Looper.getMainLooper());
            if (dVar != null) {
                dVar.d(new u(fVar));
            }
            fVar.g(30000);
            return;
        }
        executor.execute(new t(dVar2, lastKnownLocation));
    }

    @Nullable
    public static String d(@NonNull LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(locationManager);
        }
        return null;
    }

    public static int e(@NonNull LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.b(locationManager);
        }
        return 0;
    }

    public static boolean f(@NonNull LocationManager locationManager, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e.a(locationManager, str);
        }
        if (locationManager.getAllProviders().contains(str)) {
            return true;
        }
        try {
            return locationManager.getProvider(str) != null;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static boolean g(@NonNull LocationManager locationManager) {
        return Build.VERSION.SDK_INT >= 28 ? c.c(locationManager) : locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    @RequiresApi(24)
    @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
    public static boolean j(@NonNull LocationManager locationManager, @NonNull GnssMeasurementsEvent.Callback callback, @NonNull Handler handler) {
        return Build.VERSION.SDK_INT != 30 ? b.a(locationManager, callback, handler) : l(locationManager, androidx.core.os.g.a(handler), callback);
    }

    @RequiresApi(30)
    @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
    public static boolean k(@NonNull LocationManager locationManager, @NonNull Executor executor, @NonNull GnssMeasurementsEvent.Callback callback) {
        return Build.VERSION.SDK_INT > 30 ? e.b(locationManager, executor, callback) : l(locationManager, executor, callback);
    }

    @RequiresApi(30)
    private static boolean l(@NonNull LocationManager locationManager, @NonNull Executor executor, @NonNull GnssMeasurementsEvent.Callback callback) {
        if (Build.VERSION.SDK_INT == 30) {
            try {
                if (f9116e == null) {
                    f9116e = Class.forName("android.location.GnssRequest$Builder");
                }
                if (f9117f == null) {
                    Method declaredMethod = f9116e.getDeclaredMethod("build", new Class[0]);
                    f9117f = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                if (f9118g == null) {
                    Method declaredMethod2 = LocationManager.class.getDeclaredMethod("registerGnssMeasurementsCallback", new Class[]{Class.forName("android.location.GnssRequest"), Executor.class, GnssMeasurementsEvent.Callback.class});
                    f9118g = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                Object invoke = f9118g.invoke(locationManager, new Object[]{f9117f.invoke(f9116e.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]), executor, callback});
                return invoke != null && ((Boolean) invoke).booleanValue();
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                return false;
            }
        } else {
            throw new IllegalStateException();
        }
    }

    @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
    private static boolean m(LocationManager locationManager, Handler handler, Executor executor, GnssStatusCompat.a aVar) {
        return Build.VERSION.SDK_INT >= 30 ? d.b(locationManager, handler, executor, aVar) : b.b(locationManager, handler, executor, aVar);
    }

    @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
    public static boolean n(@NonNull LocationManager locationManager, @NonNull GnssStatusCompat.a aVar, @NonNull Handler handler) {
        return Build.VERSION.SDK_INT >= 30 ? o(locationManager, androidx.core.os.g.a(handler), aVar) : o(locationManager, new j(handler), aVar);
    }

    @RequiresPermission("android.permission.ACCESS_FINE_LOCATION")
    public static boolean o(@NonNull LocationManager locationManager, @NonNull Executor executor, @NonNull GnssStatusCompat.a aVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m(locationManager, (Handler) null, executor, aVar);
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        return m(locationManager, new Handler(myLooper), executor, aVar);
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @GuardedBy("sLocationListeners")
    static void p(LocationManager locationManager, l lVar) {
        WeakReference put = f9119h.put(lVar.g(), new WeakReference(lVar));
        l lVar2 = put != null ? (l) put.get() : null;
        if (lVar2 != null) {
            lVar2.n();
            locationManager.removeUpdates(lVar2);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void q(@NonNull LocationManager locationManager, @NonNull r rVar) {
        WeakHashMap<k, WeakReference<l>> weakHashMap = f9119h;
        synchronized (weakHashMap) {
            ArrayList arrayList = null;
            for (WeakReference<l> weakReference : weakHashMap.values()) {
                l lVar = (l) weakReference.get();
                if (lVar != null) {
                    k g10 = lVar.g();
                    if (g10.f9137b == rVar) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(g10);
                        lVar.n();
                        locationManager.removeUpdates(lVar);
                    }
                }
            }
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    f9119h.remove((k) it2.next());
                }
            }
        }
        locationManager.removeUpdates(rVar);
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void r(@NonNull LocationManager locationManager, @NonNull String str, @NonNull LocationRequestCompat locationRequestCompat, @NonNull r rVar, @NonNull Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            e.c(locationManager, str, locationRequestCompat.h(), androidx.core.os.g.a(new Handler(looper)), rVar);
        } else if (!a.a(locationManager, str, locationRequestCompat, rVar, looper)) {
            locationManager.requestLocationUpdates(str, locationRequestCompat.b(), locationRequestCompat.e(), rVar, looper);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void s(@NonNull LocationManager locationManager, @NonNull String str, @NonNull LocationRequestCompat locationRequestCompat, @NonNull Executor executor, @NonNull r rVar) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            e.c(locationManager, str, locationRequestCompat.h(), executor, rVar);
        } else if (i10 < 30 || !d.c(locationManager, str, locationRequestCompat, executor, rVar)) {
            l lVar = new l(new k(str, rVar), executor);
            if (!a.b(locationManager, str, locationRequestCompat, lVar)) {
                synchronized (f9119h) {
                    locationManager.requestLocationUpdates(str, locationRequestCompat.b(), locationRequestCompat.e(), lVar, Looper.getMainLooper());
                    p(locationManager, lVar);
                }
            }
        }
    }

    @RequiresApi(24)
    public static void t(@NonNull LocationManager locationManager, @NonNull GnssMeasurementsEvent.Callback callback) {
        b.c(locationManager, callback);
    }

    public static void u(@NonNull LocationManager locationManager, @NonNull GnssStatusCompat.a aVar) {
        androidx.collection.l<Object, Object> lVar = g.f9130a;
        synchronized (lVar) {
            Object remove = lVar.remove(aVar);
            if (remove != null) {
                b.d(locationManager, remove);
            }
        }
    }
}
