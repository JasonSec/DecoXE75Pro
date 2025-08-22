package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d6 implements c6 {
    public double a(double[] dArr, double[] dArr2) {
        double d10 = dArr[0] - dArr2[0];
        double d11 = dArr[1] - dArr2[1];
        double d12 = dArr[2] - dArr2[2];
        return (d10 * d10) + (d11 * d11) + (d12 * d12);
    }

    public int b(double[] dArr) {
        return c.b(dArr[0], dArr[1], dArr[2]);
    }

    public double[] c(int i10) {
        double[] l10 = c.l(i10);
        return new double[]{l10[0], l10[1], l10[2]};
    }
}
