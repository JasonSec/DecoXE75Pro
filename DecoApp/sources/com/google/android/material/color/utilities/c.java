package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class c {

    /* renamed from: a  reason: collision with root package name */
    static final double[][] f23480a = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};

    /* renamed from: b  reason: collision with root package name */
    static final double[][] f23481b = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};

    /* renamed from: c  reason: collision with root package name */
    static final double[] f23482c = {95.047d, 100.0d, 108.883d};

    private c() {
    }

    public static int a(int i10) {
        return (i10 >> 24) & 255;
    }

    public static int b(double d10, double d11, double d12) {
        double[] dArr = f23482c;
        double d13 = (d10 + 16.0d) / 116.0d;
        double d14 = d13 - (d12 / 200.0d);
        return f(m((d11 / 500.0d) + d13) * dArr[0], m(d13) * dArr[1], m(d14) * dArr[2]);
    }

    public static int c(double[] dArr) {
        return e(h(dArr[0]), h(dArr[1]), h(dArr[2]));
    }

    public static int d(double d10) {
        int h10 = h(t(d10));
        return e(h10, h10, h10);
    }

    public static int e(int i10, int i11, int i12) {
        return ((i10 & 255) << 16) | -16777216 | ((i11 & 255) << 8) | (i12 & 255);
    }

    public static int f(double d10, double d11, double d12) {
        double[][] dArr = f23481b;
        double[] dArr2 = dArr[0];
        double d13 = (dArr2[0] * d10) + (dArr2[1] * d11) + (dArr2[2] * d12);
        double[] dArr3 = dArr[1];
        double d14 = (dArr3[0] * d10) + (dArr3[1] * d11) + (dArr3[2] * d12);
        double[] dArr4 = dArr[2];
        return e(h(d13), h(d14), h((dArr4[0] * d10) + (dArr4[1] * d11) + (dArr4[2] * d12)));
    }

    public static int g(int i10) {
        return i10 & 255;
    }

    public static int h(double d10) {
        double d11 = d10 / 100.0d;
        return b6.b(0, 255, (int) Math.round((d11 <= 0.0031308d ? d11 * 12.92d : (Math.pow(d11, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d));
    }

    public static int i(int i10) {
        return (i10 >> 8) & 255;
    }

    public static boolean j(int i10) {
        return a(i10) >= 255;
    }

    static double k(double d10) {
        return d10 > 0.008856451679035631d ? Math.pow(d10, 0.3333333333333333d) : ((d10 * 903.2962962962963d) + 16.0d) / 116.0d;
    }

    public static double[] l(int i10) {
        double n10 = n(q(i10));
        double n11 = n(i(i10));
        double n12 = n(g(i10));
        double[][] dArr = f23480a;
        double[] dArr2 = dArr[0];
        double d10 = (dArr2[0] * n10) + (dArr2[1] * n11) + (dArr2[2] * n12);
        double[] dArr3 = dArr[1];
        double d11 = (dArr3[0] * n10) + (dArr3[1] * n11) + (dArr3[2] * n12);
        double[] dArr4 = dArr[2];
        double d12 = (dArr4[0] * n10) + (dArr4[1] * n11) + (dArr4[2] * n12);
        double[] dArr5 = f23482c;
        double d13 = d10 / dArr5[0];
        double d14 = d11 / dArr5[1];
        double k10 = k(d13);
        double k11 = k(d14);
        return new double[]{(116.0d * k11) - 16.0d, (k10 - k11) * 500.0d, (k11 - k(d12 / dArr5[2])) * 200.0d};
    }

    static double m(double d10) {
        double d11 = d10 * d10 * d10;
        return d11 > 0.008856451679035631d ? d11 : ((d10 * 116.0d) - 16.0d) / 903.2962962962963d;
    }

    public static double n(int i10) {
        double d10 = ((double) i10) / 255.0d;
        return (d10 <= 0.040449936d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static double o(int i10) {
        return (k(s(i10)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    public static double p(double d10) {
        return (k(d10 / 100.0d) * 116.0d) - 16.0d;
    }

    public static int q(int i10) {
        return (i10 >> 16) & 255;
    }

    public static double[] r() {
        return f23482c;
    }

    public static double[] s(int i10) {
        return b6.e(new double[]{n(q(i10)), n(i(i10)), n(g(i10))}, f23480a);
    }

    public static double t(double d10) {
        return m((d10 + 16.0d) / 116.0d) * 100.0d;
    }
}
