package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

public class q extends d {

    /* renamed from: q  reason: collision with root package name */
    private static final boolean f6057q = false;

    /* renamed from: p  reason: collision with root package name */
    k f6058p;

    q(String str) {
        this.f5924a = str;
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
        this.f6058p = e(Arrays.copyOf(dArr, i10 + 1));
    }

    private static k d(String str) {
        String[] split = str.split("\\s+");
        int length = split.length;
        double[] dArr = new double[length];
        for (int i10 = 0; i10 < length; i10++) {
            dArr[i10] = Double.parseDouble(split[i10]);
        }
        return e(dArr);
    }

    private static k e(double[] dArr) {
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
        k kVar = new k(dArr4, dArr3);
        System.out.println(" 0 " + kVar.c(0.0d, 0));
        System.out.println(" 1 " + kVar.c(1.0d, 0));
        return kVar;
    }

    public double a(double d10) {
        return this.f6058p.c(d10, 0);
    }

    public double b(double d10) {
        return this.f6058p.f(d10, 0);
    }
}
