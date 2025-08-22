package androidx.core.location;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import androidx.annotation.GuardedBy;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.util.Iterator;

@RestrictTo({RestrictTo.Scope.LIBRARY})
class f extends GnssStatusCompat {

    /* renamed from: n  reason: collision with root package name */
    private static final int f9047n = 0;

    /* renamed from: o  reason: collision with root package name */
    private static final int f9048o = 32;

    /* renamed from: p  reason: collision with root package name */
    private static final int f9049p = 33;

    /* renamed from: q  reason: collision with root package name */
    private static final int f9050q = 64;

    /* renamed from: r  reason: collision with root package name */
    private static final int f9051r = -87;

    /* renamed from: s  reason: collision with root package name */
    private static final int f9052s = 64;

    /* renamed from: t  reason: collision with root package name */
    private static final int f9053t = 24;

    /* renamed from: u  reason: collision with root package name */
    private static final int f9054u = 193;

    /* renamed from: v  reason: collision with root package name */
    private static final int f9055v = 200;

    /* renamed from: w  reason: collision with root package name */
    private static final int f9056w = 200;

    /* renamed from: x  reason: collision with root package name */
    private static final int f9057x = 35;

    /* renamed from: i  reason: collision with root package name */
    private final GpsStatus f9058i;
    @GuardedBy("mWrapped")

    /* renamed from: j  reason: collision with root package name */
    private int f9059j = -1;
    @GuardedBy("mWrapped")

    /* renamed from: k  reason: collision with root package name */
    private Iterator<GpsSatellite> f9060k;
    @GuardedBy("mWrapped")

    /* renamed from: l  reason: collision with root package name */
    private int f9061l;
    @GuardedBy("mWrapped")

    /* renamed from: m  reason: collision with root package name */
    private GpsSatellite f9062m;

    f(GpsStatus gpsStatus) {
        GpsStatus gpsStatus2 = (GpsStatus) r.l(gpsStatus);
        this.f9058i = gpsStatus2;
        this.f9060k = gpsStatus2.getSatellites().iterator();
        this.f9061l = -1;
        this.f9062m = null;
    }

    private static int p(int i10) {
        if (i10 > 0 && i10 <= 32) {
            return 1;
        }
        if (i10 >= 33 && i10 <= 64) {
            return 2;
        }
        if (i10 > 64 && i10 <= 88) {
            return 3;
        }
        if (i10 <= 200 || i10 > 235) {
            return (i10 < f9054u || i10 > 200) ? 0 : 4;
        }
        return 5;
    }

    private GpsSatellite q(int i10) {
        GpsSatellite gpsSatellite;
        synchronized (this.f9058i) {
            if (i10 < this.f9061l) {
                this.f9060k = this.f9058i.getSatellites().iterator();
                this.f9061l = -1;
            }
            while (true) {
                int i11 = this.f9061l;
                if (i11 >= i10) {
                    break;
                }
                this.f9061l = i11 + 1;
                if (!this.f9060k.hasNext()) {
                    this.f9062m = null;
                    break;
                }
                this.f9062m = this.f9060k.next();
            }
            gpsSatellite = this.f9062m;
        }
        return (GpsSatellite) r.l(gpsSatellite);
    }

    private static int r(int i10) {
        int p10 = p(i10);
        return p10 != 2 ? p10 != 3 ? p10 != 5 ? i10 : i10 - 200 : i10 - 64 : i10 + 87;
    }

    public float a(int i10) {
        return q(i10).getAzimuth();
    }

    public float b(int i10) {
        throw new UnsupportedOperationException();
    }

    public float c(int i10) {
        throw new UnsupportedOperationException();
    }

    public float d(int i10) {
        return q(i10).getSnr();
    }

    public int e(int i10) {
        return p(q(i10).getPrn());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        return this.f9058i.equals(((f) obj).f9058i);
    }

    public float f(int i10) {
        return q(i10).getElevation();
    }

    public int g() {
        int i10;
        synchronized (this.f9058i) {
            if (this.f9059j == -1) {
                for (GpsSatellite next : this.f9058i.getSatellites()) {
                    this.f9059j++;
                }
                this.f9059j++;
            }
            i10 = this.f9059j;
        }
        return i10;
    }

    public int h(int i10) {
        return r(q(i10).getPrn());
    }

    public int hashCode() {
        return this.f9058i.hashCode();
    }

    public boolean i(int i10) {
        return q(i10).hasAlmanac();
    }

    public boolean j(int i10) {
        return false;
    }

    public boolean k(int i10) {
        return false;
    }

    public boolean l(int i10) {
        return q(i10).hasEphemeris();
    }

    public boolean m(int i10) {
        return q(i10).usedInFix();
    }
}
