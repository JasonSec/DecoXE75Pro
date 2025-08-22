package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

public class d {

    /* renamed from: b  reason: collision with root package name */
    static d f5910b = new d();

    /* renamed from: c  reason: collision with root package name */
    private static final String f5911c = "cubic(0.4, 0.0, 0.2, 1)";

    /* renamed from: d  reason: collision with root package name */
    private static final String f5912d = "cubic(0.4, 0.05, 0.8, 0.7)";

    /* renamed from: e  reason: collision with root package name */
    private static final String f5913e = "cubic(0.0, 0.0, 0.2, 0.95)";

    /* renamed from: f  reason: collision with root package name */
    private static final String f5914f = "cubic(1, 1, 0, 0)";

    /* renamed from: g  reason: collision with root package name */
    private static final String f5915g = "cubic(0.36, 0, 0.66, -0.56)";

    /* renamed from: h  reason: collision with root package name */
    private static final String f5916h = "cubic(0.34, 1.56, 0.64, 1)";

    /* renamed from: i  reason: collision with root package name */
    private static final String f5917i = "decelerate";

    /* renamed from: j  reason: collision with root package name */
    private static final String f5918j = "accelerate";

    /* renamed from: k  reason: collision with root package name */
    private static final String f5919k = "standard";

    /* renamed from: l  reason: collision with root package name */
    private static final String f5920l = "linear";

    /* renamed from: m  reason: collision with root package name */
    private static final String f5921m = "anticipate";

    /* renamed from: n  reason: collision with root package name */
    private static final String f5922n = "overshoot";

    /* renamed from: o  reason: collision with root package name */
    public static String[] f5923o = {f5919k, f5918j, f5917i, f5920l};

    /* renamed from: a  reason: collision with root package name */
    String f5924a = "identity";

    static class a extends d {

        /* renamed from: t  reason: collision with root package name */
        private static double f5925t = 0.01d;

        /* renamed from: u  reason: collision with root package name */
        private static double f5926u = 1.0E-4d;

        /* renamed from: p  reason: collision with root package name */
        double f5927p;

        /* renamed from: q  reason: collision with root package name */
        double f5928q;

        /* renamed from: r  reason: collision with root package name */
        double f5929r;

        /* renamed from: s  reason: collision with root package name */
        double f5930s;

        public a(double d10, double d11, double d12, double d13) {
            h(d10, d11, d12, d13);
        }

        a(String str) {
            this.f5924a = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f5927p = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i10 = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i10);
            this.f5928q = Double.parseDouble(str.substring(i10, indexOf3).trim());
            int i11 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i11);
            this.f5929r = Double.parseDouble(str.substring(i11, indexOf4).trim());
            int i12 = indexOf4 + 1;
            this.f5930s = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        private double d(double d10) {
            double d11 = 1.0d - d10;
            double d12 = this.f5927p;
            double d13 = this.f5929r;
            return (d11 * 3.0d * d11 * d12) + (d11 * 6.0d * d10 * (d13 - d12)) + (3.0d * d10 * d10 * (1.0d - d13));
        }

        private double e(double d10) {
            double d11 = 1.0d - d10;
            double d12 = this.f5928q;
            double d13 = this.f5930s;
            return (d11 * 3.0d * d11 * d12) + (d11 * 6.0d * d10 * (d13 - d12)) + (3.0d * d10 * d10 * (1.0d - d13));
        }

        private double f(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.f5927p * d11 * d12 * d10) + (this.f5929r * d12 * d10 * d10) + (d10 * d10 * d10);
        }

        private double g(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.f5928q * d11 * d12 * d10) + (this.f5930s * d12 * d10 * d10) + (d10 * d10 * d10);
        }

        public double a(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f5925t) {
                d11 *= 0.5d;
                d12 = f(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double f10 = f(d13);
            double d14 = d12 + d11;
            double f11 = f(d14);
            double g10 = g(d13);
            return (((g(d14) - g10) * (d10 - f10)) / (f11 - f10)) + g10;
        }

        public double b(double d10) {
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f5926u) {
                d11 *= 0.5d;
                d12 = f(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double d14 = d12 + d11;
            return (g(d14) - g(d13)) / (f(d14) - f(d13));
        }

        /* access modifiers changed from: package-private */
        public void h(double d10, double d11, double d12, double d13) {
            this.f5927p = d10;
            this.f5928q = d11;
            this.f5929r = d12;
            this.f5930s = d13;
        }
    }

    public static d c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new q(str);
        }
        if (str.startsWith("Schlick")) {
            return new n(str);
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1354466595:
                if (str.equals(f5918j)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1263948740:
                if (str.equals(f5917i)) {
                    c10 = 1;
                    break;
                }
                break;
            case -1197605014:
                if (str.equals(f5921m)) {
                    c10 = 2;
                    break;
                }
                break;
            case -1102672091:
                if (str.equals(f5920l)) {
                    c10 = 3;
                    break;
                }
                break;
            case -749065269:
                if (str.equals(f5922n)) {
                    c10 = 4;
                    break;
                }
                break;
            case 1312628413:
                if (str.equals(f5919k)) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new a(f5912d);
            case 1:
                return new a(f5913e);
            case 2:
                return new a(f5915g);
            case 3:
                return new a(f5914f);
            case 4:
                return new a(f5916h);
            case 5:
                return new a(f5911c);
            default:
                PrintStream printStream = System.err;
                printStream.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f5923o));
                return f5910b;
        }
    }

    public double a(double d10) {
        return d10;
    }

    public double b(double d10) {
        return 1.0d;
    }

    public String toString() {
        return this.f5924a;
    }
}
