package androidx.core.location;

import android.location.GnssStatus;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;

@RequiresApi(24)
@RestrictTo({RestrictTo.Scope.LIBRARY})
class c extends GnssStatusCompat {

    /* renamed from: i  reason: collision with root package name */
    private final GnssStatus f9046i;

    @RequiresApi(26)
    static class a {
        private a() {
        }

        @DoNotInline
        static float a(GnssStatus gnssStatus, int i10) {
            return gnssStatus.getCarrierFrequencyHz(i10);
        }

        @DoNotInline
        static boolean b(GnssStatus gnssStatus, int i10) {
            return gnssStatus.hasCarrierFrequencyHz(i10);
        }
    }

    @RequiresApi(30)
    static class b {
        private b() {
        }

        @DoNotInline
        static float a(GnssStatus gnssStatus, int i10) {
            return gnssStatus.getBasebandCn0DbHz(i10);
        }

        @DoNotInline
        static boolean b(GnssStatus gnssStatus, int i10) {
            return gnssStatus.hasBasebandCn0DbHz(i10);
        }
    }

    c(Object obj) {
        this.f9046i = (GnssStatus) r.l((GnssStatus) obj);
    }

    public float a(int i10) {
        return this.f9046i.getAzimuthDegrees(i10);
    }

    public float b(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return b.a(this.f9046i, i10);
        }
        throw new UnsupportedOperationException();
    }

    public float c(int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            return a.a(this.f9046i, i10);
        }
        throw new UnsupportedOperationException();
    }

    public float d(int i10) {
        return this.f9046i.getCn0DbHz(i10);
    }

    public int e(int i10) {
        return this.f9046i.getConstellationType(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f9046i.equals(((c) obj).f9046i);
    }

    public float f(int i10) {
        return this.f9046i.getElevationDegrees(i10);
    }

    public int g() {
        return this.f9046i.getSatelliteCount();
    }

    public int h(int i10) {
        return this.f9046i.getSvid(i10);
    }

    public int hashCode() {
        return this.f9046i.hashCode();
    }

    public boolean i(int i10) {
        return this.f9046i.hasAlmanacData(i10);
    }

    public boolean j(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return b.b(this.f9046i, i10);
        }
        return false;
    }

    public boolean k(int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            return a.b(this.f9046i, i10);
        }
        return false;
    }

    public boolean l(int i10) {
        return this.f9046i.hasEphemerisData(i10);
    }

    public boolean m(int i10) {
        return this.f9046i.usedInFix(i10);
    }
}
