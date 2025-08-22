package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class u6 {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f23568a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f23569b;

    /* renamed from: c  reason: collision with root package name */
    private List<b0> f23570c;

    /* renamed from: d  reason: collision with root package name */
    private List<b0> f23571d;

    /* renamed from: e  reason: collision with root package name */
    private Map<b0, Double> f23572e;

    private u6() {
        throw new UnsupportedOperationException();
    }

    public u6(b0 b0Var) {
        this.f23568a = b0Var;
    }

    private b0 d() {
        return g().get(0);
    }

    private List<b0> f() {
        List<b0> list = this.f23571d;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d10 = 0.0d; d10 <= 360.0d; d10 += 1.0d) {
            arrayList.add(b0.a(d10, this.f23568a.c(), this.f23568a.e()));
        }
        List<b0> unmodifiableList = Collections.unmodifiableList(arrayList);
        this.f23571d = unmodifiableList;
        return unmodifiableList;
    }

    private List<b0> g() {
        List<b0> list = this.f23570c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(f());
        arrayList.add(this.f23568a);
        Collections.sort(arrayList, Comparator.comparing(new s6(this), new t6()));
        this.f23570c = arrayList;
        return arrayList;
    }

    private Map<b0, Double> i() {
        Map<b0, Double> map = this.f23572e;
        if (map != null) {
            return map;
        }
        ArrayList<b0> arrayList = new ArrayList<>(f());
        arrayList.add(this.f23568a);
        HashMap hashMap = new HashMap();
        for (b0 b0Var : arrayList) {
            hashMap.put(b0Var, Double.valueOf(m(b0Var)));
        }
        this.f23572e = hashMap;
        return hashMap;
    }

    private b0 j() {
        return g().get(g().size() - 1);
    }

    private static boolean k(double d10, double d11, double d12) {
        int i10 = (d11 > d12 ? 1 : (d11 == d12 ? 0 : -1));
        int i11 = (d11 > d10 ? 1 : (d11 == d10 ? 0 : -1));
        return i10 < 0 ? i11 <= 0 && d10 <= d12 : i11 <= 0 || d10 <= d12;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Double l(b0 b0Var) {
        return i().get(b0Var);
    }

    public static double m(b0 b0Var) {
        double[] l10 = c.l(b0Var.k());
        return ((Math.pow(Math.hypot(l10[1], l10[2]), 1.07d) * 0.02d) * Math.cos(Math.toRadians(b6.g(b6.g(Math.toDegrees(Math.atan2(l10[2], l10[1]))) - 50.0d)))) - 8.0d;
    }

    public List<b0> b() {
        return c(5, 12);
    }

    public List<b0> c(int i10, int i11) {
        int size;
        int size2;
        int i12 = i10;
        int i13 = i11;
        int round = (int) Math.round(this.f23568a.d());
        b0 b0Var = f().get(round);
        double h10 = h(b0Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(b0Var);
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i14 = 0;
        while (i14 < 360) {
            double h11 = h(f().get(b6.h(round + i14)));
            d11 += Math.abs(h11 - h10);
            i14++;
            h10 = h11;
        }
        double d12 = d11 / ((double) i13);
        double h12 = h(b0Var);
        int i15 = 1;
        while (true) {
            if (arrayList.size() >= i13) {
                break;
            }
            b0 b0Var2 = f().get(b6.h(round + i15));
            double h13 = h(b0Var2);
            d10 += Math.abs(h13 - h12);
            boolean z10 = d10 >= ((double) arrayList.size()) * d12;
            int i16 = 1;
            while (z10 && arrayList.size() < i13) {
                arrayList.add(b0Var2);
                z10 = d10 >= ((double) (arrayList.size() + i16)) * d12;
                i16++;
            }
            i15++;
            if (i15 > 360) {
                while (arrayList.size() < i13) {
                    arrayList.add(b0Var2);
                }
            } else {
                h12 = h13;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f23568a);
        int floor = (int) Math.floor((((double) i12) - 1.0d) / 2.0d);
        for (int i17 = 1; i17 < floor + 1; i17++) {
            int i18 = 0 - i17;
            while (true) {
                size2 = arrayList.size();
                if (i18 >= 0) {
                    break;
                }
                i18 += size2;
            }
            if (i18 >= size2) {
                i18 %= arrayList.size();
            }
            arrayList2.add(0, (b0) arrayList.get(i18));
        }
        int i19 = (i12 - floor) - 1;
        for (int i20 = 1; i20 < i19 + 1; i20++) {
            int i21 = i20;
            while (true) {
                size = arrayList.size();
                if (i21 >= 0) {
                    break;
                }
                i21 += size;
            }
            if (i21 >= size) {
                i21 %= arrayList.size();
            }
            arrayList2.add((b0) arrayList.get(i21));
        }
        return arrayList2;
    }

    public b0 e() {
        b0 b0Var = this.f23569b;
        if (b0Var != null) {
            return b0Var;
        }
        double d10 = d().d();
        double doubleValue = i().get(d()).doubleValue();
        double d11 = j().d();
        double doubleValue2 = i().get(j()).doubleValue() - doubleValue;
        boolean k10 = k(this.f23568a.d(), d10, d11);
        double d12 = k10 ? d11 : d10;
        if (!k10) {
            d10 = d11;
        }
        b0 b0Var2 = f().get((int) Math.round(this.f23568a.d()));
        double h10 = 1.0d - h(this.f23568a);
        double d13 = 1000.0d;
        for (double d14 = 0.0d; d14 <= 360.0d; d14 += 1.0d) {
            double g10 = b6.g(d12 + (1.0d * d14));
            if (k(g10, d12, d10)) {
                b0 b0Var3 = f().get((int) Math.round(g10));
                double abs = Math.abs(h10 - ((i().get(b0Var3).doubleValue() - doubleValue) / doubleValue2));
                if (abs < d13) {
                    b0Var2 = b0Var3;
                    d13 = abs;
                }
            }
        }
        this.f23569b = b0Var2;
        return b0Var2;
    }

    public double h(b0 b0Var) {
        double doubleValue = i().get(j()).doubleValue() - i().get(d()).doubleValue();
        double doubleValue2 = i().get(b0Var).doubleValue() - i().get(d()).doubleValue();
        if (doubleValue == 0.0d) {
            return 0.5d;
        }
        return doubleValue2 / doubleValue;
    }
}
