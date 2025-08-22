package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class i6 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f23505a = 10;

    /* renamed from: b  reason: collision with root package name */
    private static final double f23506b = 3.0d;

    private static final class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        int f23507a = -1;

        /* renamed from: b  reason: collision with root package name */
        double f23508b = -1.0d;

        a() {
        }

        /* renamed from: a */
        public int compareTo(a aVar) {
            return Double.valueOf(this.f23508b).compareTo(Double.valueOf(aVar.f23508b));
        }
    }

    private i6() {
    }

    public static Map<Integer, Integer> a(int[] iArr, int[] iArr2, int i10) {
        int[] iArr3;
        int i11;
        int i12;
        int i13;
        Integer num;
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        Random random = new Random(272008);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double[][] dArr = new double[iArr4.length][];
        int[] iArr6 = new int[iArr4.length];
        d6 d6Var = new d6();
        int i14 = 0;
        for (int i15 : iArr4) {
            Integer num2 = (Integer) linkedHashMap.get(Integer.valueOf(i15));
            if (num2 == null) {
                dArr[i14] = d6Var.c(i15);
                iArr6[i14] = i15;
                i14++;
                num = Integer.valueOf(i15);
                i13 = 1;
            } else {
                num = Integer.valueOf(i15);
                i13 = Integer.valueOf(num2.intValue() + 1);
            }
            linkedHashMap.put(num, i13);
        }
        int[] iArr7 = new int[i14];
        for (int i16 = 0; i16 < i14; i16++) {
            iArr7[i16] = ((Integer) linkedHashMap.get(Integer.valueOf(iArr6[i16]))).intValue();
        }
        int min = Math.min(i10, i14);
        if (iArr5.length != 0) {
            min = Math.min(min, iArr5.length);
        }
        double[][] dArr2 = new double[min][];
        int i17 = 0;
        for (int i18 = 0; i18 < iArr5.length; i18++) {
            dArr2[i18] = d6Var.c(iArr5[i18]);
            i17++;
        }
        int i19 = min - i17;
        if (i19 > 0) {
            for (int i20 = 0; i20 < i19; i20++) {
            }
        }
        int[] iArr8 = new int[i14];
        for (int i21 = 0; i21 < i14; i21++) {
            iArr8[i21] = random.nextInt(min);
        }
        int[][] iArr9 = new int[min][];
        for (int i22 = 0; i22 < min; i22++) {
            iArr9[i22] = new int[min];
        }
        a[][] aVarArr = new a[min][];
        for (int i23 = 0; i23 < min; i23++) {
            aVarArr[i23] = new a[min];
            for (int i24 = 0; i24 < min; i24++) {
                aVarArr[i23][i24] = new a();
            }
        }
        int[] iArr10 = new int[min];
        int i25 = 0;
        while (true) {
            if (i25 >= 10) {
                iArr3 = iArr10;
                i11 = 0;
                break;
            }
            int i26 = 0;
            while (i26 < min) {
                int i27 = i26 + 1;
                int i28 = i27;
                while (i28 < min) {
                    int[] iArr11 = iArr10;
                    double a10 = d6Var.a(dArr2[i26], dArr2[i28]);
                    a aVar = aVarArr[i28][i26];
                    aVar.f23508b = a10;
                    aVar.f23507a = i26;
                    a aVar2 = aVarArr[i26][i28];
                    aVar2.f23508b = a10;
                    aVar2.f23507a = i28;
                    i28++;
                    iArr10 = iArr11;
                }
                int[] iArr12 = iArr10;
                Arrays.sort(aVarArr[i26]);
                for (int i29 = 0; i29 < min; i29++) {
                    iArr9[i26][i29] = aVarArr[i26][i29].f23507a;
                }
                iArr10 = iArr12;
                i26 = i27;
            }
            int[] iArr13 = iArr10;
            int i30 = 0;
            int i31 = 0;
            while (i30 < i14) {
                double[] dArr3 = dArr[i30];
                int i32 = iArr8[i30];
                double a11 = d6Var.a(dArr3, dArr2[i32]);
                int[][] iArr14 = iArr9;
                int[] iArr15 = iArr7;
                double d10 = a11;
                int i33 = -1;
                int i34 = 0;
                while (i34 < min) {
                    a[][] aVarArr2 = aVarArr;
                    int i35 = i14;
                    if (aVarArr[i32][i34].f23508b < 4.0d * a11) {
                        double a12 = d6Var.a(dArr3, dArr2[i34]);
                        if (a12 < d10) {
                            i33 = i34;
                            d10 = a12;
                        }
                    }
                    i34++;
                    i14 = i35;
                    aVarArr = aVarArr2;
                }
                a[][] aVarArr3 = aVarArr;
                int i36 = i14;
                if (i33 != -1 && Math.abs(Math.sqrt(d10) - Math.sqrt(a11)) > 3.0d) {
                    i31++;
                    iArr8[i30] = i33;
                }
                i30++;
                iArr9 = iArr14;
                iArr7 = iArr15;
                i14 = i36;
                aVarArr = aVarArr3;
            }
            int[] iArr16 = iArr7;
            int[][] iArr17 = iArr9;
            a[][] aVarArr4 = aVarArr;
            int i37 = i14;
            if (i31 == 0 && i25 != 0) {
                i11 = 0;
                iArr3 = iArr13;
                break;
            }
            double[] dArr4 = new double[min];
            double[] dArr5 = new double[min];
            double[] dArr6 = new double[min];
            int[] iArr18 = iArr13;
            char c10 = 0;
            Arrays.fill(iArr18, 0);
            int i38 = 0;
            while (true) {
                i12 = i37;
                if (i38 >= i12) {
                    break;
                }
                int i39 = iArr8[i38];
                double[] dArr7 = dArr[i38];
                int i40 = iArr16[i38];
                iArr18[i39] = iArr18[i39] + i40;
                double d11 = (double) i40;
                dArr4[i39] = dArr4[i39] + (dArr7[c10] * d11);
                dArr5[i39] = dArr5[i39] + (dArr7[1] * d11);
                dArr6[i39] = dArr6[i39] + (dArr7[2] * d11);
                i38++;
                i25 = i25;
                i37 = i12;
                c10 = 0;
            }
            int i41 = i25;
            for (int i42 = 0; i42 < min; i42++) {
                int i43 = iArr18[i42];
                if (i43 == 0) {
                    dArr2[i42] = new double[]{0.0d, 0.0d, 0.0d};
                } else {
                    double d12 = (double) i43;
                    double d13 = dArr4[i42] / d12;
                    double d14 = dArr5[i42] / d12;
                    double d15 = dArr6[i42] / d12;
                    double[] dArr8 = dArr2[i42];
                    dArr8[0] = d13;
                    dArr8[1] = d14;
                    dArr8[2] = d15;
                }
            }
            iArr9 = iArr17;
            i25 = i41 + 1;
            iArr10 = iArr18;
            i14 = i12;
            iArr7 = iArr16;
            aVarArr = aVarArr4;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i44 = i11; i44 < min; i44++) {
            int i45 = iArr3[i44];
            if (i45 != 0) {
                int b10 = d6Var.b(dArr2[i44]);
                if (!linkedHashMap2.containsKey(Integer.valueOf(b10))) {
                    linkedHashMap2.put(Integer.valueOf(b10), Integer.valueOf(i45));
                }
            }
        }
        return linkedHashMap2;
    }
}
