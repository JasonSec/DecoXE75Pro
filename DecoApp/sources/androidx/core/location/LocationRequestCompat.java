package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class LocationRequestCompat {

    /* renamed from: h  reason: collision with root package name */
    public static final long f9020h = Long.MAX_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public static final int f9021i = 100;

    /* renamed from: j  reason: collision with root package name */
    public static final int f9022j = 102;

    /* renamed from: k  reason: collision with root package name */
    public static final int f9023k = 104;

    /* renamed from: l  reason: collision with root package name */
    private static final long f9024l = -1;

    /* renamed from: a  reason: collision with root package name */
    final int f9025a;

    /* renamed from: b  reason: collision with root package name */
    final long f9026b;

    /* renamed from: c  reason: collision with root package name */
    final long f9027c;

    /* renamed from: d  reason: collision with root package name */
    final long f9028d;

    /* renamed from: e  reason: collision with root package name */
    final int f9029e;

    /* renamed from: f  reason: collision with root package name */
    final float f9030f;

    /* renamed from: g  reason: collision with root package name */
    final long f9031g;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Quality {
    }

    @RequiresApi(19)
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Class<?> f9032a;

        /* renamed from: b  reason: collision with root package name */
        private static Method f9033b;

        /* renamed from: c  reason: collision with root package name */
        private static Method f9034c;

        /* renamed from: d  reason: collision with root package name */
        private static Method f9035d;

        /* renamed from: e  reason: collision with root package name */
        private static Method f9036e;

        /* renamed from: f  reason: collision with root package name */
        private static Method f9037f;

        private a() {
        }

        public static Object a(LocationRequestCompat locationRequestCompat, String str) {
            try {
                if (f9032a == null) {
                    f9032a = Class.forName("android.location.LocationRequest");
                }
                if (f9033b == null) {
                    Method declaredMethod = f9032a.getDeclaredMethod("createFromDeprecatedProvider", new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE});
                    f9033b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object invoke = f9033b.invoke((Object) null, new Object[]{str, Long.valueOf(locationRequestCompat.b()), Float.valueOf(locationRequestCompat.e()), Boolean.FALSE});
                if (invoke == null) {
                    return null;
                }
                if (f9034c == null) {
                    Method declaredMethod2 = f9032a.getDeclaredMethod("setQuality", new Class[]{Integer.TYPE});
                    f9034c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f9034c.invoke(invoke, new Object[]{Integer.valueOf(locationRequestCompat.g())});
                if (f9035d == null) {
                    Method declaredMethod3 = f9032a.getDeclaredMethod("setFastestInterval", new Class[]{Long.TYPE});
                    f9035d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f9035d.invoke(invoke, new Object[]{Long.valueOf(locationRequestCompat.f())});
                if (locationRequestCompat.d() < Integer.MAX_VALUE) {
                    if (f9036e == null) {
                        Method declaredMethod4 = f9032a.getDeclaredMethod("setNumUpdates", new Class[]{Integer.TYPE});
                        f9036e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f9036e.invoke(invoke, new Object[]{Integer.valueOf(locationRequestCompat.d())});
                }
                if (locationRequestCompat.a() < Long.MAX_VALUE) {
                    if (f9037f == null) {
                        Method declaredMethod5 = f9032a.getDeclaredMethod("setExpireIn", new Class[]{Long.TYPE});
                        f9037f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f9037f.invoke(invoke, new Object[]{Long.valueOf(locationRequestCompat.a())});
                }
                return invoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    @RequiresApi(31)
    private static class b {
        private b() {
        }

        @DoNotInline
        public static LocationRequest a(LocationRequestCompat locationRequestCompat) {
            return new LocationRequest.Builder(locationRequestCompat.b()).setQuality(locationRequestCompat.g()).setMinUpdateIntervalMillis(locationRequestCompat.f()).setDurationMillis(locationRequestCompat.a()).setMaxUpdates(locationRequestCompat.d()).setMinUpdateDistanceMeters(locationRequestCompat.e()).setMaxUpdateDelayMillis(locationRequestCompat.c()).build();
        }
    }

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private long f9038a;

        /* renamed from: b  reason: collision with root package name */
        private int f9039b;

        /* renamed from: c  reason: collision with root package name */
        private long f9040c;

        /* renamed from: d  reason: collision with root package name */
        private int f9041d;

        /* renamed from: e  reason: collision with root package name */
        private long f9042e;

        /* renamed from: f  reason: collision with root package name */
        private float f9043f;

        /* renamed from: g  reason: collision with root package name */
        private long f9044g;

        public c(long j10) {
            d(j10);
            this.f9039b = 102;
            this.f9040c = Long.MAX_VALUE;
            this.f9041d = Integer.MAX_VALUE;
            this.f9042e = -1;
            this.f9043f = 0.0f;
            this.f9044g = 0;
        }

        public c(@NonNull LocationRequestCompat locationRequestCompat) {
            this.f9038a = locationRequestCompat.f9026b;
            this.f9039b = locationRequestCompat.f9025a;
            this.f9040c = locationRequestCompat.f9028d;
            this.f9041d = locationRequestCompat.f9029e;
            this.f9042e = locationRequestCompat.f9027c;
            this.f9043f = locationRequestCompat.f9030f;
            this.f9044g = locationRequestCompat.f9031g;
        }

        @NonNull
        public LocationRequestCompat a() {
            r.o((this.f9038a == Long.MAX_VALUE && this.f9042e == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j10 = this.f9038a;
            return new LocationRequestCompat(j10, this.f9039b, this.f9040c, this.f9041d, Math.min(this.f9042e, j10), this.f9043f, this.f9044g);
        }

        @NonNull
        public c b() {
            this.f9042e = -1;
            return this;
        }

        @NonNull
        public c c(@IntRange(from = 1) long j10) {
            this.f9040c = r.h(j10, 1, Long.MAX_VALUE, "durationMillis");
            return this;
        }

        @NonNull
        public c d(@IntRange(from = 0) long j10) {
            this.f9038a = r.h(j10, 0, Long.MAX_VALUE, "intervalMillis");
            return this;
        }

        @NonNull
        public c e(@IntRange(from = 0) long j10) {
            this.f9044g = j10;
            this.f9044g = r.h(j10, 0, Long.MAX_VALUE, "maxUpdateDelayMillis");
            return this;
        }

        @NonNull
        public c f(@IntRange(from = 1, to = 2147483647L) int i10) {
            this.f9041d = r.g(i10, 1, Integer.MAX_VALUE, "maxUpdates");
            return this;
        }

        @NonNull
        public c g(@FloatRange(from = 0.0d, to = 3.4028234663852886E38d) float f10) {
            this.f9043f = f10;
            this.f9043f = r.f(f10, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            return this;
        }

        @NonNull
        public c h(@IntRange(from = 0) long j10) {
            this.f9042e = r.h(j10, 0, Long.MAX_VALUE, "minUpdateIntervalMillis");
            return this;
        }

        @NonNull
        public c i(int i10) {
            r.c(i10 == 104 || i10 == 102 || i10 == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i10));
            this.f9039b = i10;
            return this;
        }
    }

    LocationRequestCompat(long j10, int i10, long j11, int i11, long j12, float f10, long j13) {
        this.f9026b = j10;
        this.f9025a = i10;
        this.f9027c = j12;
        this.f9028d = j11;
        this.f9029e = i11;
        this.f9030f = f10;
        this.f9031g = j13;
    }

    @IntRange(from = 1)
    public long a() {
        return this.f9028d;
    }

    @IntRange(from = 0)
    public long b() {
        return this.f9026b;
    }

    @IntRange(from = 0)
    public long c() {
        return this.f9031g;
    }

    @IntRange(from = 1, to = 2147483647L)
    public int d() {
        return this.f9029e;
    }

    @FloatRange(from = 0.0d, to = 3.4028234663852886E38d)
    public float e() {
        return this.f9030f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequestCompat)) {
            return false;
        }
        LocationRequestCompat locationRequestCompat = (LocationRequestCompat) obj;
        return this.f9025a == locationRequestCompat.f9025a && this.f9026b == locationRequestCompat.f9026b && this.f9027c == locationRequestCompat.f9027c && this.f9028d == locationRequestCompat.f9028d && this.f9029e == locationRequestCompat.f9029e && Float.compare(locationRequestCompat.f9030f, this.f9030f) == 0 && this.f9031g == locationRequestCompat.f9031g;
    }

    @IntRange(from = 0)
    public long f() {
        long j10 = this.f9027c;
        return j10 == -1 ? this.f9026b : j10;
    }

    public int g() {
        return this.f9025a;
    }

    @RequiresApi(31)
    @NonNull
    public LocationRequest h() {
        return b.a(this);
    }

    public int hashCode() {
        long j10 = this.f9026b;
        long j11 = this.f9027c;
        return (((this.f9025a * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)));
    }

    @RequiresApi(19)
    @SuppressLint({"NewApi"})
    @Nullable
    public LocationRequest i(@NonNull String str) {
        return Build.VERSION.SDK_INT >= 31 ? h() : (LocationRequest) a.a(this, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0093  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Request["
            r0.append(r1)
            long r1 = r5.f9026b
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x0037
            java.lang.String r1 = "@"
            r0.append(r1)
            long r1 = r5.f9026b
            androidx.core.util.h0.e(r1, r0)
            int r1 = r5.f9025a
            r2 = 100
            if (r1 == r2) goto L_0x0034
            r2 = 102(0x66, float:1.43E-43)
            if (r1 == r2) goto L_0x0031
            r2 = 104(0x68, float:1.46E-43)
            if (r1 == r2) goto L_0x002e
            goto L_0x003c
        L_0x002e:
            java.lang.String r1 = " LOW_POWER"
            goto L_0x0039
        L_0x0031:
            java.lang.String r1 = " BALANCED"
            goto L_0x0039
        L_0x0034:
            java.lang.String r1 = " HIGH_ACCURACY"
            goto L_0x0039
        L_0x0037:
            java.lang.String r1 = "PASSIVE"
        L_0x0039:
            r0.append(r1)
        L_0x003c:
            long r1 = r5.f9028d
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x004c
            java.lang.String r1 = ", duration="
            r0.append(r1)
            long r1 = r5.f9028d
            androidx.core.util.h0.e(r1, r0)
        L_0x004c:
            int r1 = r5.f9029e
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r2) goto L_0x005d
            java.lang.String r1 = ", maxUpdates="
            r0.append(r1)
            int r1 = r5.f9029e
            r0.append(r1)
        L_0x005d:
            long r1 = r5.f9027c
            r3 = -1
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0075
            long r3 = r5.f9026b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L_0x0075
            java.lang.String r1 = ", minUpdateInterval="
            r0.append(r1)
            long r1 = r5.f9027c
            androidx.core.util.h0.e(r1, r0)
        L_0x0075:
            float r1 = r5.f9030f
            double r1 = (double) r1
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0088
            java.lang.String r1 = ", minUpdateDistance="
            r0.append(r1)
            float r1 = r5.f9030f
            r0.append(r1)
        L_0x0088:
            long r1 = r5.f9031g
            r3 = 2
            long r1 = r1 / r3
            long r3 = r5.f9026b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x009d
            java.lang.String r1 = ", maxUpdateDelay="
            r0.append(r1)
            long r1 = r5.f9031g
            androidx.core.util.h0.e(r1, r0)
        L_0x009d:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationRequestCompat.toString():java.lang.String");
    }
}
