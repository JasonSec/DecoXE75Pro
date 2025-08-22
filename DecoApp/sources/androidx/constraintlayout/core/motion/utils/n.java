package androidx.constraintlayout.core.motion.utils;

public class n extends d {

    /* renamed from: s  reason: collision with root package name */
    private static final boolean f6027s = false;

    /* renamed from: p  reason: collision with root package name */
    double f6028p;

    /* renamed from: q  reason: collision with root package name */
    double f6029q;

    /* renamed from: r  reason: collision with root package name */
    double f6030r;

    n(String str) {
        this.f5924a = str;
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(44, indexOf);
        this.f6028p = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
        int i10 = indexOf2 + 1;
        this.f6029q = Double.parseDouble(str.substring(i10, str.indexOf(44, i10)).trim());
    }

    private double d(double d10) {
        double d11 = this.f6029q;
        if (d10 < d11) {
            double d12 = this.f6028p;
            return ((d12 * d11) * d11) / ((((d11 - d10) * d12) + d10) * ((d12 * (d11 - d10)) + d10));
        }
        double d13 = this.f6028p;
        return (((d11 - 1.0d) * d13) * (d11 - 1.0d)) / (((((-d13) * (d11 - d10)) - d10) + 1.0d) * ((((-d13) * (d11 - d10)) - d10) + 1.0d));
    }

    private double e(double d10) {
        double d11 = this.f6029q;
        return d10 < d11 ? (d11 * d10) / (d10 + (this.f6028p * (d11 - d10))) : ((1.0d - d11) * (d10 - 1.0d)) / ((1.0d - d10) - (this.f6028p * (d11 - d10)));
    }

    public double a(double d10) {
        return e(d10);
    }

    public double b(double d10) {
        return d(d10);
    }
}
