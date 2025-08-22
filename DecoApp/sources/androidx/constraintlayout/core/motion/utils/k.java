package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

public class k extends b {

    /* renamed from: i  reason: collision with root package name */
    private static final String f6000i = "MonotonicCurveFit";

    /* renamed from: d  reason: collision with root package name */
    private double[] f6001d;

    /* renamed from: e  reason: collision with root package name */
    private double[][] f6002e;

    /* renamed from: f  reason: collision with root package name */
    private double[][] f6003f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f6004g = true;

    /* renamed from: h  reason: collision with root package name */
    double[] f6005h;

    public k(double[] dArr, double[][] dArr2) {
        double[] dArr3 = dArr;
        double[][] dArr4 = dArr2;
        int length = dArr3.length;
        int length2 = dArr4[0].length;
        this.f6005h = new double[length2];
        int i10 = length - 1;
        int[] iArr = new int[2];
        iArr[1] = length2;
        iArr[0] = i10;
        double[][] dArr5 = (double[][]) Array.newInstance(Double.TYPE, iArr);
        int[] iArr2 = new int[2];
        iArr2[1] = length2;
        iArr2[0] = length;
        double[][] dArr6 = (double[][]) Array.newInstance(Double.TYPE, iArr2);
        for (int i11 = 0; i11 < length2; i11++) {
            int i12 = 0;
            while (i12 < i10) {
                int i13 = i12 + 1;
                double d10 = dArr3[i13] - dArr3[i12];
                double[] dArr7 = dArr5[i12];
                double d11 = (dArr4[i13][i11] - dArr4[i12][i11]) / d10;
                dArr7[i11] = d11;
                if (i12 == 0) {
                    dArr6[i12][i11] = d11;
                } else {
                    dArr6[i12][i11] = (dArr5[i12 - 1][i11] + d11) * 0.5d;
                }
                i12 = i13;
            }
            dArr6[i10][i11] = dArr5[length - 2][i11];
        }
        for (int i14 = 0; i14 < i10; i14++) {
            for (int i15 = 0; i15 < length2; i15++) {
                double d12 = dArr5[i14][i15];
                if (d12 == 0.0d) {
                    dArr6[i14][i15] = 0.0d;
                    dArr6[i14 + 1][i15] = 0.0d;
                } else {
                    double d13 = dArr6[i14][i15] / d12;
                    int i16 = i14 + 1;
                    double d14 = dArr6[i16][i15] / d12;
                    double hypot = Math.hypot(d13, d14);
                    if (hypot > 9.0d) {
                        double d15 = 3.0d / hypot;
                        double[] dArr8 = dArr6[i14];
                        double[] dArr9 = dArr5[i14];
                        dArr8[i15] = d13 * d15 * dArr9[i15];
                        dArr6[i16][i15] = d15 * d14 * dArr9[i15];
                    }
                }
            }
        }
        this.f6001d = dArr3;
        this.f6002e = dArr4;
        this.f6003f = dArr6;
    }

    public static k i(String str) {
        double[] dArr = new double[(str.length() / 2)];
        int indexOf = str.indexOf(40) + 1;
        int indexOf2 = str.indexOf(44, indexOf);
        int i10 = 0;
        while (indexOf2 != -1) {
            dArr[i10] = Double.parseDouble(str.substring(indexOf, indexOf2).trim());
            indexOf = indexOf2 + 1;
            indexOf2 = str.indexOf(44, indexOf);
            i10++;
        }
        dArr[i10] = Double.parseDouble(str.substring(indexOf, str.indexOf(41, indexOf)).trim());
        return j(Arrays.copyOf(dArr, i10 + 1));
    }

    private static k j(double[] dArr) {
        double[] dArr2 = dArr;
        int length = (dArr2.length * 3) - 2;
        int length2 = dArr2.length - 1;
        double d10 = 1.0d / ((double) length2);
        int[] iArr = new int[2];
        iArr[1] = 1;
        iArr[0] = length;
        double[][] dArr3 = (double[][]) Array.newInstance(Double.TYPE, iArr);
        double[] dArr4 = new double[length];
        for (int i10 = 0; i10 < dArr2.length; i10++) {
            double d11 = dArr2[i10];
            int i11 = i10 + length2;
            dArr3[i11][0] = d11;
            double d12 = ((double) i10) * d10;
            dArr4[i11] = d12;
            if (i10 > 0) {
                int i12 = (length2 * 2) + i10;
                dArr3[i12][0] = d11 + 1.0d;
                dArr4[i12] = d12 + 1.0d;
                int i13 = i10 - 1;
                dArr3[i13][0] = (d11 - 1.0d) - d10;
                dArr4[i13] = (d12 - 4.0d) - d10;
            }
        }
        return new k(dArr4, dArr3);
    }

    private static double k(double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d11 * d11;
        double d17 = d11 * 6.0d;
        double d18 = 3.0d * d10;
        return (((((((((-6.0d * d16) * d13) + (d17 * d13)) + ((6.0d * d16) * d12)) - (d17 * d12)) + ((d18 * d15) * d16)) + ((d18 * d14) * d16)) - (((2.0d * d10) * d15) * d11)) - (((4.0d * d10) * d14) * d11)) + (d10 * d14);
    }

    private static double l(double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d11 * d11;
        double d17 = d16 * d11;
        double d18 = 3.0d * d16;
        double d19 = d10 * d15;
        double d20 = d10 * d14;
        return ((((((((((-2.0d * d17) * d13) + (d18 * d13)) + ((d17 * 2.0d) * d12)) - (d18 * d12)) + d12) + (d19 * d17)) + (d17 * d20)) - (d19 * d16)) - (((d10 * 2.0d) * d14) * d16)) + (d20 * d11);
    }

    public double c(double d10, int i10) {
        double d11;
        int i11 = i10;
        double[] dArr = this.f6001d;
        int length = dArr.length;
        int i12 = 0;
        if (this.f6004g) {
            double d12 = dArr[0];
            if (d10 <= d12) {
                d11 = this.f6002e[0][i11];
            } else {
                int i13 = length - 1;
                d12 = dArr[i13];
                if (d10 >= d12) {
                    d11 = this.f6002e[i13][i11];
                }
            }
            return d11 + ((d10 - d12) * f(d12, i11));
        } else if (d10 <= dArr[0]) {
            return this.f6002e[0][i11];
        } else {
            int i14 = length - 1;
            if (d10 >= dArr[i14]) {
                return this.f6002e[i14][i11];
            }
        }
        while (i12 < length - 1) {
            double[] dArr2 = this.f6001d;
            double d13 = dArr2[i12];
            if (d10 == d13) {
                return this.f6002e[i12][i11];
            }
            int i15 = i12 + 1;
            double d14 = dArr2[i15];
            if (d10 < d14) {
                double d15 = d14 - d13;
                double d16 = (d10 - d13) / d15;
                double[][] dArr3 = this.f6002e;
                double d17 = dArr3[i12][i11];
                double d18 = dArr3[i15][i11];
                double[][] dArr4 = this.f6003f;
                return l(d15, d16, d17, d18, dArr4[i12][i11], dArr4[i15][i11]);
            }
            i12 = i15;
        }
        return 0.0d;
    }

    public void d(double d10, double[] dArr) {
        double[] dArr2 = this.f6001d;
        int length = dArr2.length;
        int i10 = 0;
        int length2 = this.f6002e[0].length;
        if (this.f6004g) {
            double d11 = dArr2[0];
            if (d10 <= d11) {
                g(d11, this.f6005h);
                for (int i11 = 0; i11 < length2; i11++) {
                    dArr[i11] = this.f6002e[0][i11] + ((d10 - this.f6001d[0]) * this.f6005h[i11]);
                }
                return;
            }
            int i12 = length - 1;
            double d12 = dArr2[i12];
            if (d10 >= d12) {
                g(d12, this.f6005h);
                while (i10 < length2) {
                    dArr[i10] = this.f6002e[i12][i10] + ((d10 - this.f6001d[i12]) * this.f6005h[i10]);
                    i10++;
                }
                return;
            }
        } else if (d10 <= dArr2[0]) {
            for (int i13 = 0; i13 < length2; i13++) {
                dArr[i13] = this.f6002e[0][i13];
            }
            return;
        } else {
            int i14 = length - 1;
            if (d10 >= dArr2[i14]) {
                while (i10 < length2) {
                    dArr[i10] = this.f6002e[i14][i10];
                    i10++;
                }
                return;
            }
        }
        int i15 = 0;
        while (i15 < length - 1) {
            if (d10 == this.f6001d[i15]) {
                for (int i16 = 0; i16 < length2; i16++) {
                    dArr[i16] = this.f6002e[i15][i16];
                }
            }
            double[] dArr3 = this.f6001d;
            int i17 = i15 + 1;
            double d13 = dArr3[i17];
            if (d10 < d13) {
                double d14 = dArr3[i15];
                double d15 = d13 - d14;
                double d16 = (d10 - d14) / d15;
                while (i10 < length2) {
                    double[][] dArr4 = this.f6002e;
                    double d17 = dArr4[i15][i10];
                    double d18 = dArr4[i17][i10];
                    double[][] dArr5 = this.f6003f;
                    dArr[i10] = l(d15, d16, d17, d18, dArr5[i15][i10], dArr5[i17][i10]);
                    i10++;
                }
                return;
            }
            i15 = i17;
        }
    }

    public void e(double d10, float[] fArr) {
        double[] dArr = this.f6001d;
        int length = dArr.length;
        int i10 = 0;
        int length2 = this.f6002e[0].length;
        if (this.f6004g) {
            double d11 = dArr[0];
            if (d10 <= d11) {
                g(d11, this.f6005h);
                for (int i11 = 0; i11 < length2; i11++) {
                    fArr[i11] = (float) (this.f6002e[0][i11] + ((d10 - this.f6001d[0]) * this.f6005h[i11]));
                }
                return;
            }
            int i12 = length - 1;
            double d12 = dArr[i12];
            if (d10 >= d12) {
                g(d12, this.f6005h);
                while (i10 < length2) {
                    fArr[i10] = (float) (this.f6002e[i12][i10] + ((d10 - this.f6001d[i12]) * this.f6005h[i10]));
                    i10++;
                }
                return;
            }
        } else if (d10 <= dArr[0]) {
            for (int i13 = 0; i13 < length2; i13++) {
                fArr[i13] = (float) this.f6002e[0][i13];
            }
            return;
        } else {
            int i14 = length - 1;
            if (d10 >= dArr[i14]) {
                while (i10 < length2) {
                    fArr[i10] = (float) this.f6002e[i14][i10];
                    i10++;
                }
                return;
            }
        }
        int i15 = 0;
        while (i15 < length - 1) {
            if (d10 == this.f6001d[i15]) {
                for (int i16 = 0; i16 < length2; i16++) {
                    fArr[i16] = (float) this.f6002e[i15][i16];
                }
            }
            double[] dArr2 = this.f6001d;
            int i17 = i15 + 1;
            double d13 = dArr2[i17];
            if (d10 < d13) {
                double d14 = dArr2[i15];
                double d15 = d13 - d14;
                double d16 = (d10 - d14) / d15;
                while (i10 < length2) {
                    double[][] dArr3 = this.f6002e;
                    double d17 = dArr3[i15][i10];
                    double d18 = dArr3[i17][i10];
                    double[][] dArr4 = this.f6003f;
                    fArr[i10] = (float) l(d15, d16, d17, d18, dArr4[i15][i10], dArr4[i17][i10]);
                    i10++;
                }
                return;
            }
            i15 = i17;
        }
    }

    public double f(double d10, int i10) {
        double[] dArr = this.f6001d;
        int length = dArr.length;
        int i11 = 0;
        double d11 = dArr[0];
        if (d10 >= d11) {
            d11 = dArr[length - 1];
            if (d10 < d11) {
                d11 = d10;
            }
        }
        while (i11 < length - 1) {
            double[] dArr2 = this.f6001d;
            int i12 = i11 + 1;
            double d12 = dArr2[i12];
            if (d11 <= d12) {
                double d13 = dArr2[i11];
                double d14 = d12 - d13;
                double[][] dArr3 = this.f6002e;
                double d15 = dArr3[i11][i10];
                double d16 = dArr3[i12][i10];
                double[][] dArr4 = this.f6003f;
                return k(d14, (d11 - d13) / d14, d15, d16, dArr4[i11][i10], dArr4[i12][i10]) / d14;
            }
            i11 = i12;
        }
        return 0.0d;
    }

    public void g(double d10, double[] dArr) {
        double[] dArr2 = this.f6001d;
        int length = dArr2.length;
        int length2 = this.f6002e[0].length;
        double d11 = dArr2[0];
        if (d10 > d11) {
            d11 = dArr2[length - 1];
            if (d10 < d11) {
                d11 = d10;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            double[] dArr3 = this.f6001d;
            int i11 = i10 + 1;
            double d12 = dArr3[i11];
            if (d11 <= d12) {
                double d13 = dArr3[i10];
                double d14 = d12 - d13;
                double d15 = (d11 - d13) / d14;
                for (int i12 = 0; i12 < length2; i12++) {
                    double[][] dArr4 = this.f6002e;
                    double d16 = dArr4[i10][i12];
                    double d17 = dArr4[i11][i12];
                    double[][] dArr5 = this.f6003f;
                    dArr[i12] = k(d14, d15, d16, d17, dArr5[i10][i12], dArr5[i11][i12]) / d14;
                }
                return;
            }
            i10 = i11;
        }
    }

    public double[] h() {
        return this.f6001d;
    }
}
