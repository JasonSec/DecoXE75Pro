package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public final Function<a0, Double> f23593a;

    /* renamed from: b  reason: collision with root package name */
    public final Function<a0, Double> f23594b;

    /* renamed from: c  reason: collision with root package name */
    public final Function<a0, Double> f23595c;

    /* renamed from: d  reason: collision with root package name */
    public final Function<a0, Double> f23596d;

    /* renamed from: e  reason: collision with root package name */
    public final Function<a0, z> f23597e;

    /* renamed from: f  reason: collision with root package name */
    public final Function<a0, Double> f23598f;

    /* renamed from: g  reason: collision with root package name */
    public final Function<a0, Double> f23599g;

    /* renamed from: h  reason: collision with root package name */
    public final Function<a0, w6> f23600h;

    /* renamed from: i  reason: collision with root package name */
    private final HashMap<a0, b0> f23601i = new HashMap<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f23602a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.google.android.material.color.utilities.TonePolarity[] r0 = com.google.android.material.color.utilities.TonePolarity.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f23602a = r0
                com.google.android.material.color.utilities.TonePolarity r1 = com.google.android.material.color.utilities.TonePolarity.DARKER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f23602a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.material.color.utilities.TonePolarity r1 = com.google.android.material.color.utilities.TonePolarity.LIGHTER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f23602a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.material.color.utilities.TonePolarity r1 = com.google.android.material.color.utilities.TonePolarity.NO_PREFERENCE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.utilities.z.a.<clinit>():void");
        }
    }

    public z(Function<a0, Double> function, Function<a0, Double> function2, Function<a0, Double> function3, Function<a0, Double> function4, Function<a0, z> function5, Function<a0, Double> function6, Function<a0, Double> function7, Function<a0, w6> function8) {
        this.f23593a = function;
        this.f23594b = function2;
        this.f23595c = function3;
        this.f23596d = function4;
        this.f23597e = function5;
        this.f23598f = function6;
        this.f23599g = function7;
        this.f23600h = function8;
    }

    public static z A(int i10, Function<a0, Double> function, Function<a0, z> function2, Function<a0, w6> function3) {
        return D(new l(i10), function, function2, function3);
    }

    public static z B(Function<a0, v6> function, Function<a0, Double> function2) {
        return D(function, function2, (Function<a0, z>) null, (Function<a0, w6>) null);
    }

    public static z C(Function<a0, v6> function, Function<a0, Double> function2, Function<a0, z> function3) {
        return D(function, function2, function3, (Function<a0, w6>) null);
    }

    public static z D(Function<a0, v6> function, Function<a0, Double> function2, Function<a0, z> function3, Function<a0, w6> function4) {
        return new z(new g(function), new q(function), function2, (Function<a0, Double>) null, function3, new r(function2, function3, function4), new s(function2, function3, function4), function4);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ v6 H(v6 v6Var, a0 a0Var) {
        return v6Var;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ z R(z zVar, a0 a0Var) {
        return zVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double W(Function function, a0 a0Var, Double d10, Double d11) {
        return Double.valueOf(function != null && function.apply(a0Var) != null && ((z) function.apply(a0Var)).f23597e != null && ((z) function.apply(a0Var)).f23597e.apply(a0Var) != null ? u(d11.doubleValue(), 7.0d) : u(d11.doubleValue(), Math.max(7.0d, d10.doubleValue())));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double Y(Function function, a0 a0Var, Function function2, Double d10, Double d11) {
        double doubleValue;
        double doubleValue2;
        double doubleValue3 = ((Double) function.apply(a0Var)).doubleValue();
        if (d10.doubleValue() >= 7.0d) {
            doubleValue = d11.doubleValue();
            doubleValue2 = 4.5d;
        } else {
            if (d10.doubleValue() >= 3.0d) {
                doubleValue3 = u(d11.doubleValue(), 3.0d);
            } else {
                if ((function2 == null || function2.apply(a0Var) == null || ((z) function2.apply(a0Var)).f23597e == null || ((z) function2.apply(a0Var)).f23597e.apply(a0Var) == null) ? false : true) {
                    doubleValue = d11.doubleValue();
                    doubleValue2 = d10.doubleValue();
                }
            }
            return Double.valueOf(doubleValue3);
        }
        doubleValue3 = u(doubleValue, doubleValue2);
        return Double.valueOf(doubleValue3);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double Z(Double d10) {
        return d10;
    }

    public static boolean a0(double d10) {
        return Math.round(d10) <= 49;
    }

    public static double b0(Function<a0, Double> function, Function<a0, z> function2, a0 a0Var, Function<a0, w6> function3) {
        return t(a0Var, function, new o(a0Var), new p(function2, a0Var), function2, function3, (Function<Double, Double>) null, (Function<Double, Double>) null);
    }

    public static double c0(Function<a0, Double> function, Function<a0, z> function2, a0 a0Var, Function<a0, w6> function3) {
        return t(a0Var, function, new t(a0Var), new u(function, a0Var, function2), function2, function3, (Function<Double, Double>) null, new v());
    }

    public static boolean d0(double d10) {
        return Math.round(d10) <= 60;
    }

    public static double t(a0 a0Var, Function<a0, Double> function, Function<z, Double> function2, BiFunction<Double, Double, Double> biFunction, Function<a0, z> function3, Function<a0, w6> function4, Function<Double, Double> function5, Function<Double, Double> function6) {
        a0 a0Var2 = a0Var;
        Function<a0, z> function7 = function3;
        Function<Double, Double> function8 = function5;
        Function<Double, Double> function9 = function6;
        double doubleValue = function.apply(a0Var2).doubleValue();
        z apply = function7 == null ? null : function7.apply(a0Var2);
        if (apply == null) {
            return doubleValue;
        }
        double e10 = d.e(doubleValue, apply.f23595c.apply(a0Var2).doubleValue());
        double doubleValue2 = function2.apply(apply).doubleValue();
        double doubleValue3 = biFunction.apply(Double.valueOf(e10), Double.valueOf(doubleValue2)).doubleValue();
        double e11 = d.e(doubleValue2, doubleValue3);
        double d10 = 1.0d;
        if (!(function8 == null || function8.apply(Double.valueOf(e10)) == null)) {
            d10 = function8.apply(Double.valueOf(e10)).doubleValue();
        }
        double a10 = b6.a(d10, (function9 == null || function9.apply(Double.valueOf(e10)) == null) ? 21.0d : function9.apply(Double.valueOf(e10)).doubleValue(), e11);
        if (a10 != e11) {
            doubleValue3 = u(doubleValue2, a10);
        }
        Function<a0, z> function10 = apply.f23597e;
        return w((function10 == null || function10.apply(a0Var2) == null) ? v(doubleValue3) : doubleValue3, doubleValue, a0Var, function4, function2);
    }

    public static double u(double d10, double d11) {
        double d12 = d.d(d10, d11);
        double b10 = d.b(d10, d11);
        double e10 = d.e(d12, d10);
        double e11 = d.e(b10, d10);
        if (!d0(d10)) {
            return (e11 >= d11 || e11 >= e10) ? b10 : d12;
        }
        return (e10 >= d11 || e10 >= e11 || ((Math.abs(e10 - e11) > 0.1d ? 1 : (Math.abs(e10 - e11) == 0.1d ? 0 : -1)) < 0 && (e10 > d11 ? 1 : (e10 == d11 ? 0 : -1)) < 0 && (e11 > d11 ? 1 : (e11 == d11 ? 0 : -1)) < 0)) ? d12 : b10;
    }

    public static double v(double d10) {
        if (!d0(d10) || a0(d10)) {
            return d10;
        }
        return 49.0d;
    }

    static double w(double d10, double d11, a0 a0Var, Function<a0, w6> function, Function<z, Double> function2) {
        double d12;
        double d13;
        double d14;
        w6 apply = function == null ? null : function.apply(a0Var);
        if (apply == null) {
            return d10;
        }
        double d15 = apply.f23577a;
        double doubleValue = function2.apply(apply.f23578b).doubleValue();
        double abs = Math.abs(d10 - doubleValue);
        if (abs >= d15) {
            return d10;
        }
        int i10 = a.f23602a[apply.f23579c.ordinal()];
        boolean z10 = true;
        if (i10 == 1) {
            d12 = 0.0d;
            d13 = 100.0d;
            d14 = doubleValue + d15;
        } else if (i10 == 2) {
            d12 = 0.0d;
            d13 = 100.0d;
            d14 = doubleValue - d15;
        } else if (i10 != 3) {
            return d10;
        } else {
            boolean z11 = d11 > apply.f23578b.f23595c.apply(a0Var).doubleValue();
            double abs2 = Math.abs(abs - d15);
            if (!z11 ? d10 >= abs2 : d10 + abs2 > 100.0d) {
                z10 = false;
            }
            return z10 ? d10 + abs2 : d10 - abs2;
        }
        return b6.a(d12, d13, d14);
    }

    public static z x(int i10) {
        return B(new m(v6.c(i10)), new n(b0.b(i10)));
    }

    public static z y(int i10, Function<a0, Double> function) {
        return B(new x(i10), function);
    }

    public static z z(int i10, Function<a0, Double> function, Function<a0, z> function2) {
        return C(new w(i10), function, function2);
    }

    public int E(a0 a0Var) {
        int k10 = F(a0Var).k();
        Function<a0, Double> function = this.f23596d;
        if (function == null) {
            return k10;
        }
        return (b6.b(0, 255, (int) Math.round(function.apply(a0Var).doubleValue() * 255.0d)) << 24) | (k10 & 16777215);
    }

    public b0 F(a0 a0Var) {
        b0 b0Var = this.f23601i.get(a0Var);
        if (b0Var != null) {
            return b0Var;
        }
        b0 a10 = b0.a(this.f23593a.apply(a0Var).doubleValue(), this.f23594b.apply(a0Var).doubleValue(), G(a0Var));
        if (this.f23601i.size() > 4) {
            this.f23601i.clear();
        }
        this.f23601i.put(a0Var, a10);
        return a10;
    }

    public double G(a0 a0Var) {
        double d10;
        a0 a0Var2 = a0Var;
        double doubleValue = this.f23595c.apply(a0Var2).doubleValue();
        double d11 = a0Var2.f23428e;
        boolean z10 = true;
        boolean z11 = d11 < 0.0d;
        if (d11 != 0.0d) {
            double doubleValue2 = this.f23595c.apply(a0Var2).doubleValue();
            doubleValue = doubleValue2 + (((z11 ? this.f23598f : this.f23599g).apply(a0Var2).doubleValue() - doubleValue2) * Math.abs(a0Var2.f23428e));
        }
        Function<a0, z> function = this.f23597e;
        z apply = function == null ? null : function.apply(a0Var2);
        double d12 = 1.0d;
        if (apply != null) {
            Function<a0, z> function2 = apply.f23597e;
            if (function2 == null || function2.apply(a0Var2) == null) {
                z10 = false;
            }
            d10 = d.e(this.f23595c.apply(a0Var2).doubleValue(), apply.f23595c.apply(a0Var2).doubleValue());
            if (z11) {
                double e10 = d.e(this.f23598f.apply(a0Var2).doubleValue(), apply.f23598f.apply(a0Var2).doubleValue());
                if (z10) {
                    d12 = e10;
                }
            } else {
                double e11 = d.e(this.f23599g.apply(a0Var2).doubleValue(), apply.f23599g.apply(a0Var2).doubleValue());
                if (z10) {
                    d12 = Math.min(e11, d10);
                }
                if (z10) {
                    d10 = Math.max(e11, d10);
                }
            }
            return t(a0Var, this.f23595c, new y(a0Var2), new h(doubleValue), new i(apply), this.f23600h, new j(d12), new k(d10));
        }
        d10 = 21.0d;
        return t(a0Var, this.f23595c, new y(a0Var2), new h(doubleValue), new i(apply), this.f23600h, new j(d12), new k(d10));
    }
}
