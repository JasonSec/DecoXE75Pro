package com.airbnb.lottie;

import androidx.annotation.RestrictTo;
import androidx.core.os.b0;
import com.alibaba.android.arouter.utils.b;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f16781a = false;

    /* renamed from: b  reason: collision with root package name */
    public static final String f16782b = "LOTTIE";

    /* renamed from: c  reason: collision with root package name */
    private static final int f16783c = 20;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f16784d = false;

    /* renamed from: e  reason: collision with root package name */
    private static String[] f16785e;

    /* renamed from: f  reason: collision with root package name */
    private static long[] f16786f;

    /* renamed from: g  reason: collision with root package name */
    private static int f16787g;

    /* renamed from: h  reason: collision with root package name */
    private static int f16788h;

    public static void a(String str) {
        if (f16784d) {
            int i10 = f16787g;
            if (i10 == 20) {
                f16788h++;
                return;
            }
            f16785e[i10] = str;
            f16786f[i10] = System.nanoTime();
            b0.b(str);
            f16787g++;
        }
    }

    public static float b(String str) {
        int i10 = f16788h;
        if (i10 > 0) {
            f16788h = i10 - 1;
            return 0.0f;
        } else if (!f16784d) {
            return 0.0f;
        } else {
            int i11 = f16787g - 1;
            f16787g = i11;
            if (i11 == -1) {
                throw new IllegalStateException("Can't end trace section. There are none.");
            } else if (str.equals(f16785e[i11])) {
                b0.d();
                return ((float) (System.nanoTime() - f16786f[f16787g])) / 1000000.0f;
            } else {
                throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f16785e[f16787g] + b.f17338h);
            }
        }
    }

    public static void c(boolean z10) {
        if (f16784d != z10) {
            f16784d = z10;
            if (z10) {
                f16785e = new String[20];
                f16786f = new long[20];
            }
        }
    }
}
