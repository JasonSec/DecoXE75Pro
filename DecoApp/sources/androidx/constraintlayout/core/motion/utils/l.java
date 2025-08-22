package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

public class l {

    /* renamed from: i  reason: collision with root package name */
    public static String f6006i = "Oscillator";

    /* renamed from: j  reason: collision with root package name */
    public static final int f6007j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static final int f6008k = 1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f6009l = 2;

    /* renamed from: m  reason: collision with root package name */
    public static final int f6010m = 3;

    /* renamed from: n  reason: collision with root package name */
    public static final int f6011n = 4;

    /* renamed from: o  reason: collision with root package name */
    public static final int f6012o = 5;

    /* renamed from: p  reason: collision with root package name */
    public static final int f6013p = 6;

    /* renamed from: q  reason: collision with root package name */
    public static final int f6014q = 7;

    /* renamed from: a  reason: collision with root package name */
    float[] f6015a = new float[0];

    /* renamed from: b  reason: collision with root package name */
    double[] f6016b = new double[0];

    /* renamed from: c  reason: collision with root package name */
    double[] f6017c;

    /* renamed from: d  reason: collision with root package name */
    String f6018d;

    /* renamed from: e  reason: collision with root package name */
    k f6019e;

    /* renamed from: f  reason: collision with root package name */
    int f6020f;

    /* renamed from: g  reason: collision with root package name */
    double f6021g = 6.283185307179586d;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6022h = false;

    public void a(double d10, float f10) {
        int length = this.f6015a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f6016b, d10);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f6016b = Arrays.copyOf(this.f6016b, length);
        this.f6015a = Arrays.copyOf(this.f6015a, length);
        this.f6017c = new double[length];
        double[] dArr = this.f6016b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f6016b[binarySearch] = d10;
        this.f6015a[binarySearch] = f10;
        this.f6022h = false;
    }

    /* access modifiers changed from: package-private */
    public double b(double d10) {
        if (d10 <= 0.0d) {
            d10 = 1.0E-5d;
        } else if (d10 >= 1.0d) {
            d10 = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f6016b, d10);
        if (binarySearch > 0 || binarySearch == 0) {
            return 0.0d;
        }
        int i10 = (-binarySearch) - 1;
        float[] fArr = this.f6015a;
        float f10 = fArr[i10];
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        double d11 = (double) (f10 - f11);
        double[] dArr = this.f6016b;
        double d12 = dArr[i10];
        double d13 = dArr[i11];
        double d14 = d11 / (d12 - d13);
        return (((double) f11) - (d14 * d13)) + (d10 * d14);
    }

    /* access modifiers changed from: package-private */
    public double c(double d10) {
        if (d10 < 0.0d) {
            d10 = 0.0d;
        } else if (d10 > 1.0d) {
            d10 = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f6016b, d10);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i10 = (-binarySearch) - 1;
        float[] fArr = this.f6015a;
        float f10 = fArr[i10];
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        double d11 = (double) (f10 - f11);
        double[] dArr = this.f6016b;
        double d12 = dArr[i10];
        double d13 = dArr[i11];
        double d14 = d11 / (d12 - d13);
        return this.f6017c[i11] + ((((double) f11) - (d14 * d13)) * (d10 - d13)) + ((d14 * ((d10 * d10) - (d13 * d13))) / 2.0d);
    }

    public double d(double d10, double d11, double d12) {
        double c10 = d11 + c(d10);
        double b10 = b(d10) + d12;
        switch (this.f6020f) {
            case 1:
                return 0.0d;
            case 2:
                return b10 * 4.0d * Math.signum((((c10 * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return b10 * 2.0d;
            case 4:
                return (-b10) * 2.0d;
            case 5:
                double d13 = this.f6021g;
                return (-d13) * b10 * Math.sin(d13 * c10);
            case 6:
                return b10 * 4.0d * ((((c10 * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.f6019e.f(c10 % 1.0d, 0);
            default:
                double d14 = this.f6021g;
                return b10 * d14 * Math.cos(d14 * c10);
        }
    }

    public double e(double d10, double d11) {
        double abs;
        double c10 = c(d10) + d11;
        switch (this.f6020f) {
            case 1:
                return Math.signum(0.5d - (c10 % 1.0d));
            case 2:
                abs = Math.abs((((c10 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((c10 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((c10 * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f6021g * (d11 + c10));
            case 6:
                double abs2 = 1.0d - Math.abs(((c10 * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            case 7:
                return this.f6019e.c(c10 % 1.0d, 0);
            default:
                return Math.sin(this.f6021g * c10);
        }
        return 1.0d - abs;
    }

    public void f() {
        double d10 = 0.0d;
        int i10 = 0;
        while (true) {
            float[] fArr = this.f6015a;
            if (i10 >= fArr.length) {
                break;
            }
            d10 += (double) fArr[i10];
            i10++;
        }
        double d11 = 0.0d;
        int i11 = 1;
        while (true) {
            float[] fArr2 = this.f6015a;
            if (i11 >= fArr2.length) {
                break;
            }
            int i12 = i11 - 1;
            double[] dArr = this.f6016b;
            d11 += (dArr[i11] - dArr[i12]) * ((double) ((fArr2[i12] + fArr2[i11]) / 2.0f));
            i11++;
        }
        int i13 = 0;
        while (true) {
            float[] fArr3 = this.f6015a;
            if (i13 >= fArr3.length) {
                break;
            }
            fArr3[i13] = (float) (((double) fArr3[i13]) * (d10 / d11));
            i13++;
        }
        this.f6017c[0] = 0.0d;
        int i14 = 1;
        while (true) {
            float[] fArr4 = this.f6015a;
            if (i14 < fArr4.length) {
                int i15 = i14 - 1;
                double[] dArr2 = this.f6016b;
                double d12 = dArr2[i14] - dArr2[i15];
                double[] dArr3 = this.f6017c;
                dArr3[i14] = dArr3[i15] + (d12 * ((double) ((fArr4[i15] + fArr4[i14]) / 2.0f)));
                i14++;
            } else {
                this.f6022h = true;
                return;
            }
        }
    }

    public void g(int i10, String str) {
        this.f6020f = i10;
        this.f6018d = str;
        if (str != null) {
            this.f6019e = k.i(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f6016b) + " period=" + Arrays.toString(this.f6015a);
    }
}
