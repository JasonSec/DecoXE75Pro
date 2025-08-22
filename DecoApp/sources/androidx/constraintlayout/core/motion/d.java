package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.e;
import androidx.constraintlayout.core.motion.key.e;
import java.util.Arrays;
import java.util.HashMap;

public class d implements Comparable<d> {
    static final int A = 4;
    static final int B = 5;
    public static final int C = 1;
    public static final int D = 0;
    public static final int E = 2;
    static String[] F = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: t  reason: collision with root package name */
    public static final String f5747t = "MotionPaths";

    /* renamed from: u  reason: collision with root package name */
    public static final boolean f5748u = false;

    /* renamed from: v  reason: collision with root package name */
    public static final boolean f5749v = false;

    /* renamed from: w  reason: collision with root package name */
    static final int f5750w = 0;

    /* renamed from: x  reason: collision with root package name */
    static final int f5751x = 1;

    /* renamed from: y  reason: collision with root package name */
    static final int f5752y = 2;

    /* renamed from: z  reason: collision with root package name */
    static final int f5753z = 3;

    /* renamed from: a  reason: collision with root package name */
    androidx.constraintlayout.core.motion.utils.d f5754a;

    /* renamed from: b  reason: collision with root package name */
    int f5755b = 0;

    /* renamed from: c  reason: collision with root package name */
    float f5756c;

    /* renamed from: d  reason: collision with root package name */
    float f5757d;

    /* renamed from: e  reason: collision with root package name */
    float f5758e;

    /* renamed from: f  reason: collision with root package name */
    float f5759f;

    /* renamed from: g  reason: collision with root package name */
    float f5760g;

    /* renamed from: h  reason: collision with root package name */
    float f5761h;

    /* renamed from: i  reason: collision with root package name */
    float f5762i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    float f5763j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    int f5764k = -1;

    /* renamed from: l  reason: collision with root package name */
    int f5765l = -1;

    /* renamed from: m  reason: collision with root package name */
    float f5766m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    b f5767n = null;

    /* renamed from: o  reason: collision with root package name */
    HashMap<String, a> f5768o = new HashMap<>();

    /* renamed from: p  reason: collision with root package name */
    int f5769p = 0;

    /* renamed from: q  reason: collision with root package name */
    int f5770q;

    /* renamed from: r  reason: collision with root package name */
    double[] f5771r = new double[18];

    /* renamed from: s  reason: collision with root package name */
    double[] f5772s = new double[18];

    public d() {
    }

    public d(int i10, int i11, e eVar, d dVar, d dVar2) {
        if (dVar.f5765l != -1) {
            w(i10, i11, eVar, dVar, dVar2);
            return;
        }
        int i12 = eVar.I;
        if (i12 == 1) {
            v(eVar, dVar, dVar2);
        } else if (i12 != 2) {
            u(eVar, dVar, dVar2);
        } else {
            x(i10, i11, eVar, dVar, dVar2);
        }
    }

    private static final float C(float f10, float f11, float f12, float f13, float f14, float f15) {
        return (((f14 - f12) * f11) - ((f15 - f13) * f10)) + f12;
    }

    private static final float D(float f10, float f11, float f12, float f13, float f14, float f15) {
        return ((f14 - f12) * f10) + ((f15 - f13) * f11) + f13;
    }

    private boolean g(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* access modifiers changed from: package-private */
    public void A(float f10, e eVar, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f11;
        float f12;
        e eVar2 = eVar;
        int[] iArr2 = iArr;
        double[] dArr4 = dArr2;
        float f13 = this.f5758e;
        float f14 = this.f5759f;
        float f15 = this.f5760g;
        float f16 = this.f5761h;
        if (iArr2.length != 0 && this.f5771r.length <= iArr2[iArr2.length - 1]) {
            int i10 = iArr2[iArr2.length - 1] + 1;
            this.f5771r = new double[i10];
            this.f5772s = new double[i10];
        }
        Arrays.fill(this.f5771r, Double.NaN);
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            double[] dArr5 = this.f5771r;
            int i12 = iArr2[i11];
            dArr5[i12] = dArr[i11];
            this.f5772s[i12] = dArr4[i11];
        }
        float f17 = Float.NaN;
        int i13 = 0;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        while (true) {
            double[] dArr6 = this.f5771r;
            if (i13 >= dArr6.length) {
                break;
            }
            double d10 = 0.0d;
            if (!Double.isNaN(dArr6[i13]) || !(dArr3 == null || dArr3[i13] == 0.0d)) {
                if (dArr3 != null) {
                    d10 = dArr3[i13];
                }
                if (!Double.isNaN(this.f5771r[i13])) {
                    d10 = this.f5771r[i13] + d10;
                }
                f12 = f17;
                float f22 = (float) d10;
                float f23 = (float) this.f5772s[i13];
                if (i13 == 1) {
                    f17 = f12;
                    f18 = f23;
                    f13 = f22;
                } else if (i13 == 2) {
                    f17 = f12;
                    f19 = f23;
                    f14 = f22;
                } else if (i13 == 3) {
                    f17 = f12;
                    f20 = f23;
                    f15 = f22;
                } else if (i13 == 4) {
                    f17 = f12;
                    f21 = f23;
                    f16 = f22;
                } else if (i13 == 5) {
                    f17 = f22;
                }
                i13++;
                double[] dArr7 = dArr2;
            } else {
                f12 = f17;
            }
            f17 = f12;
            i13++;
            double[] dArr72 = dArr2;
        }
        float f24 = f17;
        b bVar = this.f5767n;
        if (bVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            bVar.q((double) f10, fArr, fArr2);
            float f25 = fArr[0];
            float f26 = fArr[1];
            float f27 = fArr2[0];
            float f28 = fArr2[1];
            double d11 = (double) f13;
            double d12 = (double) f14;
            double sin = ((double) f25) + (Math.sin(d12) * d11);
            f11 = f16;
            float f29 = (float) (sin - ((double) (f15 / 2.0f)));
            float cos = (float) ((((double) f26) - (Math.cos(d12) * d11)) - ((double) (f16 / 2.0f)));
            double d13 = (double) f18;
            double d14 = (double) f19;
            float sin2 = (float) (((double) f27) + (Math.sin(d12) * d13) + (Math.cos(d12) * d11 * d14));
            float f30 = f29;
            float cos2 = (float) ((((double) f28) - (d13 * Math.cos(d12))) + (d11 * Math.sin(d12) * d14));
            double[] dArr8 = dArr2;
            if (dArr8.length >= 2) {
                dArr8[0] = (double) sin2;
                dArr8[1] = (double) cos2;
            }
            if (!Float.isNaN(f24)) {
                eVar2.Q((float) (((double) f24) + Math.toDegrees(Math.atan2((double) cos2, (double) sin2))));
            }
            f13 = f30;
            f14 = cos;
        } else {
            float f31 = f24;
            f11 = f16;
            if (!Float.isNaN(f31)) {
                eVar2.Q((float) (((double) 0.0f) + ((double) f31) + Math.toDegrees(Math.atan2((double) (f19 + (f21 / 2.0f)), (double) (f18 + (f20 / 2.0f))))));
            }
        }
        float f32 = f13 + 0.5f;
        float f33 = f14 + 0.5f;
        eVar2.F((int) f32, (int) f33, (int) (f32 + f15), (int) (f33 + f11));
    }

    public void B(b bVar, d dVar) {
        double d10 = (double) (((this.f5758e + (this.f5760g / 2.0f)) - dVar.f5758e) - (dVar.f5760g / 2.0f));
        double d11 = (double) (((this.f5759f + (this.f5761h / 2.0f)) - dVar.f5759f) - (dVar.f5761h / 2.0f));
        this.f5767n = bVar;
        this.f5758e = (float) Math.hypot(d11, d10);
        this.f5759f = (float) (Float.isNaN(this.f5766m) ? Math.atan2(d11, d10) + 1.5707963267948966d : Math.toRadians((double) this.f5766m));
    }

    public void a(e eVar) {
        this.f5754a = androidx.constraintlayout.core.motion.utils.d.c(eVar.f5788i.f5797c);
        e.a aVar = eVar.f5788i;
        this.f5764k = aVar.f5798d;
        this.f5765l = aVar.f5795a;
        this.f5762i = aVar.f5802h;
        this.f5755b = aVar.f5799e;
        this.f5770q = aVar.f5796b;
        this.f5763j = eVar.f5789j.f5811d;
        this.f5766m = 0.0f;
        for (String next : eVar.i()) {
            a h10 = eVar.h(next);
            if (h10 != null && h10.q()) {
                this.f5768o.put(next, h10);
            }
        }
    }

    /* renamed from: c */
    public int compareTo(d dVar) {
        return Float.compare(this.f5757d, dVar.f5757d);
    }

    public void e(b bVar) {
        bVar.E((double) this.f5763j);
    }

    /* access modifiers changed from: package-private */
    public void h(d dVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean g10 = g(this.f5758e, dVar.f5758e);
        boolean g11 = g(this.f5759f, dVar.f5759f);
        zArr[0] = zArr[0] | g(this.f5757d, dVar.f5757d);
        boolean z11 = g10 | g11 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | g(this.f5760g, dVar.f5760g);
        zArr[4] = g(this.f5761h, dVar.f5761h) | zArr[4];
    }

    /* access modifiers changed from: package-private */
    public void j(double[] dArr, int[] iArr) {
        float[] fArr = {this.f5757d, this.f5758e, this.f5759f, this.f5760g, this.f5761h, this.f5762i};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = (double) fArr[i11];
                i10++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f5760g;
        float f11 = this.f5761h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        fArr[i10] = f10;
        fArr[i10 + 1] = f11;
    }

    /* access modifiers changed from: package-private */
    public void l(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        int[] iArr2 = iArr;
        float f10 = this.f5758e;
        float f11 = this.f5759f;
        float f12 = this.f5760g;
        float f13 = this.f5761h;
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            float f14 = (float) dArr[i11];
            int i12 = iArr2[i11];
            if (i12 == 1) {
                f10 = f14;
            } else if (i12 == 2) {
                f11 = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        b bVar = this.f5767n;
        if (bVar != null) {
            float[] fArr2 = new float[2];
            bVar.q(d10, fArr2, new float[2]);
            float f15 = fArr2[0];
            float f16 = fArr2[1];
            double d11 = (double) f15;
            double d12 = (double) f10;
            double d13 = (double) f11;
            f10 = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            f11 = (float) ((((double) f16) - (d12 * Math.cos(d13))) - ((double) (f13 / 2.0f)));
        }
        fArr[i10] = f10 + (f12 / 2.0f) + 0.0f;
        fArr[i10 + 1] = f11 + (f13 / 2.0f) + 0.0f;
    }

    /* access modifiers changed from: package-private */
    public void m(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        int[] iArr2 = iArr;
        float f11 = this.f5758e;
        float f12 = this.f5759f;
        float f13 = this.f5760g;
        float f14 = this.f5761h;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            float f19 = (float) dArr[i10];
            float f20 = (float) dArr2[i10];
            int i11 = iArr2[i10];
            if (i11 == 1) {
                f11 = f19;
                f15 = f20;
            } else if (i11 == 2) {
                f12 = f19;
                f17 = f20;
            } else if (i11 == 3) {
                f13 = f19;
                f16 = f20;
            } else if (i11 == 4) {
                f14 = f19;
                f18 = f20;
            }
        }
        float f21 = 2.0f;
        float f22 = (f16 / 2.0f) + f15;
        float f23 = (f18 / 2.0f) + f17;
        b bVar = this.f5767n;
        if (bVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            bVar.q(d10, fArr3, fArr4);
            float f24 = fArr3[0];
            float f25 = fArr3[1];
            float f26 = fArr4[0];
            double d11 = (double) f11;
            float f27 = fArr4[1];
            double d12 = (double) f12;
            f10 = f13;
            double d13 = (double) f15;
            double d14 = (double) f17;
            float sin = (float) (((double) f26) + (Math.sin(d12) * d13) + (Math.cos(d12) * d14));
            f23 = (float) ((((double) f27) - (d13 * Math.cos(d12))) + (Math.sin(d12) * d14));
            f22 = sin;
            f11 = (float) ((((double) f24) + (Math.sin(d12) * d11)) - ((double) (f13 / 2.0f)));
            f12 = (float) ((((double) f25) - (d11 * Math.cos(d12))) - ((double) (f14 / 2.0f)));
            f21 = 2.0f;
        } else {
            f10 = f13;
        }
        fArr[0] = f11 + (f10 / f21) + 0.0f;
        fArr[1] = f12 + (f14 / f21) + 0.0f;
        fArr2[0] = f22;
        fArr2[1] = f23;
    }

    /* access modifiers changed from: package-private */
    public void p(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        int[] iArr2 = iArr;
        float f10 = this.f5758e;
        float f11 = this.f5759f;
        float f12 = this.f5760g;
        float f13 = this.f5761h;
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            float f14 = (float) dArr[i11];
            int i12 = iArr2[i11];
            if (i12 == 1) {
                f10 = f14;
            } else if (i12 == 2) {
                f11 = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        b bVar = this.f5767n;
        if (bVar != null) {
            float[] fArr2 = new float[2];
            bVar.q(d10, fArr2, new float[2]);
            float f15 = fArr2[0];
            float f16 = fArr2[1];
            double d11 = (double) f15;
            double d12 = (double) f10;
            double d13 = (double) f11;
            f10 = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            f11 = (float) ((((double) f16) - (d12 * Math.cos(d13))) - ((double) (f13 / 2.0f)));
        }
        fArr[i10] = f10 + (f12 / 2.0f) + 0.0f;
        fArr[i10 + 1] = f11 + (f13 / 2.0f) + 0.0f;
    }

    /* access modifiers changed from: package-private */
    public int q(String str, double[] dArr, int i10) {
        a aVar = this.f5768o.get(str);
        int i11 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.r() == 1) {
            dArr[i10] = (double) aVar.n();
            return 1;
        }
        int r10 = aVar.r();
        float[] fArr = new float[r10];
        aVar.o(fArr);
        while (i11 < r10) {
            dArr[i10] = (double) fArr[i11];
            i11++;
            i10++;
        }
        return r10;
    }

    /* access modifiers changed from: package-private */
    public int r(String str) {
        a aVar = this.f5768o.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.r();
    }

    /* access modifiers changed from: package-private */
    public void s(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f5758e;
        float f11 = this.f5759f;
        float f12 = this.f5760g;
        float f13 = this.f5761h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f14 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f14;
            } else if (i12 == 2) {
                f11 = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        b bVar = this.f5767n;
        if (bVar != null) {
            float r10 = bVar.r();
            double d10 = (double) f10;
            double d11 = (double) f11;
            f11 = (float) ((((double) this.f5767n.s()) - (d10 * Math.cos(d11))) - ((double) (f13 / 2.0f)));
            f10 = (float) ((((double) r10) + (Math.sin(d11) * d10)) - ((double) (f12 / 2.0f)));
        }
        float f15 = f12 + f10;
        float f16 = f13 + f11;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i13 = i10 + 1;
        fArr[i10] = f10 + 0.0f;
        int i14 = i13 + 1;
        fArr[i13] = f11 + 0.0f;
        int i15 = i14 + 1;
        fArr[i14] = f15 + 0.0f;
        int i16 = i15 + 1;
        fArr[i15] = f11 + 0.0f;
        int i17 = i16 + 1;
        fArr[i16] = f15 + 0.0f;
        int i18 = i17 + 1;
        fArr[i17] = f16 + 0.0f;
        fArr[i18] = f10 + 0.0f;
        fArr[i18 + 1] = f16 + 0.0f;
    }

    /* access modifiers changed from: package-private */
    public boolean t(String str) {
        return this.f5768o.containsKey(str);
    }

    /* access modifiers changed from: package-private */
    public void u(androidx.constraintlayout.core.motion.key.e eVar, d dVar, d dVar2) {
        androidx.constraintlayout.core.motion.key.e eVar2 = eVar;
        d dVar3 = dVar;
        d dVar4 = dVar2;
        float f10 = ((float) eVar2.f5837h) / 100.0f;
        this.f5756c = f10;
        this.f5755b = eVar2.B;
        float f11 = Float.isNaN(eVar2.C) ? f10 : eVar2.C;
        float f12 = Float.isNaN(eVar2.D) ? f10 : eVar2.D;
        float f13 = dVar4.f5760g;
        float f14 = dVar3.f5760g;
        float f15 = dVar4.f5761h;
        float f16 = dVar3.f5761h;
        this.f5757d = this.f5756c;
        float f17 = dVar3.f5758e;
        float f18 = dVar3.f5759f;
        float f19 = (dVar4.f5758e + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f20 = (dVar4.f5759f + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f21 = (f13 - f14) * f11;
        float f22 = f21 / 2.0f;
        this.f5758e = (float) ((int) ((f17 + (f19 * f10)) - f22));
        float f23 = (f15 - f16) * f12;
        float f24 = f23 / 2.0f;
        this.f5759f = (float) ((int) ((f18 + (f20 * f10)) - f24));
        this.f5760g = (float) ((int) (f14 + f21));
        this.f5761h = (float) ((int) (f16 + f23));
        androidx.constraintlayout.core.motion.key.e eVar3 = eVar;
        float f25 = Float.isNaN(eVar3.E) ? f10 : eVar3.E;
        float f26 = 0.0f;
        float f27 = Float.isNaN(eVar3.H) ? 0.0f : eVar3.H;
        if (!Float.isNaN(eVar3.F)) {
            f10 = eVar3.F;
        }
        if (!Float.isNaN(eVar3.G)) {
            f26 = eVar3.G;
        }
        this.f5769p = 0;
        d dVar5 = dVar;
        this.f5758e = (float) ((int) (((dVar5.f5758e + (f25 * f19)) + (f26 * f20)) - f22));
        this.f5759f = (float) ((int) (((dVar5.f5759f + (f19 * f27)) + (f20 * f10)) - f24));
        this.f5754a = androidx.constraintlayout.core.motion.utils.d.c(eVar3.f5852z);
        this.f5764k = eVar3.A;
    }

    /* access modifiers changed from: package-private */
    public void v(androidx.constraintlayout.core.motion.key.e eVar, d dVar, d dVar2) {
        androidx.constraintlayout.core.motion.key.e eVar2 = eVar;
        d dVar3 = dVar;
        d dVar4 = dVar2;
        float f10 = ((float) eVar2.f5837h) / 100.0f;
        this.f5756c = f10;
        this.f5755b = eVar2.B;
        float f11 = Float.isNaN(eVar2.C) ? f10 : eVar2.C;
        float f12 = Float.isNaN(eVar2.D) ? f10 : eVar2.D;
        float f13 = dVar4.f5760g - dVar3.f5760g;
        float f14 = dVar4.f5761h - dVar3.f5761h;
        this.f5757d = this.f5756c;
        if (!Float.isNaN(eVar2.E)) {
            f10 = eVar2.E;
        }
        float f15 = dVar3.f5758e;
        float f16 = dVar3.f5760g;
        float f17 = dVar3.f5759f;
        float f18 = dVar3.f5761h;
        float f19 = (dVar4.f5758e + (dVar4.f5760g / 2.0f)) - ((f16 / 2.0f) + f15);
        float f20 = (dVar4.f5759f + (dVar4.f5761h / 2.0f)) - ((f18 / 2.0f) + f17);
        float f21 = f19 * f10;
        float f22 = f13 * f11;
        float f23 = f22 / 2.0f;
        this.f5758e = (float) ((int) ((f15 + f21) - f23));
        float f24 = f10 * f20;
        float f25 = f14 * f12;
        float f26 = f25 / 2.0f;
        this.f5759f = (float) ((int) ((f17 + f24) - f26));
        this.f5760g = (float) ((int) (f16 + f22));
        this.f5761h = (float) ((int) (f18 + f25));
        androidx.constraintlayout.core.motion.key.e eVar3 = eVar;
        float f27 = Float.isNaN(eVar3.F) ? 0.0f : eVar3.F;
        float f28 = (-f20) * f27;
        float f29 = f19 * f27;
        this.f5769p = 1;
        d dVar5 = dVar;
        this.f5758e = ((float) ((int) ((dVar5.f5758e + f21) - f23))) + f28;
        this.f5759f = ((float) ((int) ((dVar5.f5759f + f24) - f26))) + f29;
        this.f5765l = this.f5765l;
        this.f5754a = androidx.constraintlayout.core.motion.utils.d.c(eVar3.f5852z);
        this.f5764k = eVar3.A;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0065, code lost:
        if (java.lang.Float.isNaN(r9.F) != false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b4, code lost:
        if (java.lang.Float.isNaN(r9.F) != false) goto L_0x006a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w(int r7, int r8, androidx.constraintlayout.core.motion.key.e r9, androidx.constraintlayout.core.motion.d r10, androidx.constraintlayout.core.motion.d r11) {
        /*
            r6 = this;
            int r7 = r9.f5837h
            float r7 = (float) r7
            r8 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 / r8
            r6.f5756c = r7
            int r8 = r9.B
            r6.f5755b = r8
            int r8 = r9.I
            r6.f5769p = r8
            float r8 = r9.C
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x001a
            r8 = r7
            goto L_0x001c
        L_0x001a:
            float r8 = r9.C
        L_0x001c:
            float r0 = r9.D
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0026
            r0 = r7
            goto L_0x0028
        L_0x0026:
            float r0 = r9.D
        L_0x0028:
            float r1 = r11.f5760g
            float r2 = r10.f5760g
            float r1 = r1 - r2
            float r3 = r11.f5761h
            float r4 = r10.f5761h
            float r3 = r3 - r4
            float r5 = r6.f5756c
            r6.f5757d = r5
            float r1 = r1 * r8
            float r2 = r2 + r1
            int r1 = (int) r2
            float r1 = (float) r1
            r6.f5760g = r1
            float r3 = r3 * r0
            float r4 = r4 + r3
            int r1 = (int) r4
            float r1 = (float) r1
            r6.f5761h = r1
            int r1 = r9.I
            r2 = 1
            if (r1 == r2) goto L_0x0099
            r2 = 2
            if (r1 == r2) goto L_0x0074
            float r8 = r9.E
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0054
            r8 = r7
            goto L_0x0056
        L_0x0054:
            float r8 = r9.E
        L_0x0056:
            float r0 = r11.f5758e
            float r1 = r10.f5758e
            float r0 = r0 - r1
            float r8 = r8 * r0
            float r8 = r8 + r1
            r6.f5758e = r8
            float r8 = r9.F
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            float r7 = r9.F
        L_0x006a:
            float r8 = r11.f5759f
            float r11 = r10.f5759f
            float r8 = r8 - r11
            float r7 = r7 * r8
            float r7 = r7 + r11
        L_0x0071:
            r6.f5759f = r7
            goto L_0x00b7
        L_0x0074:
            float r1 = r9.E
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0084
            float r8 = r11.f5758e
            float r0 = r10.f5758e
            float r8 = r8 - r0
            float r8 = r8 * r7
            float r8 = r8 + r0
            goto L_0x008b
        L_0x0084:
            float r1 = r9.E
            float r8 = java.lang.Math.min(r0, r8)
            float r8 = r8 * r1
        L_0x008b:
            r6.f5758e = r8
            float r8 = r9.F
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0096
            goto L_0x006a
        L_0x0096:
            float r7 = r9.F
            goto L_0x0071
        L_0x0099:
            float r8 = r9.E
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x00a3
            r8 = r7
            goto L_0x00a5
        L_0x00a3:
            float r8 = r9.E
        L_0x00a5:
            float r0 = r11.f5758e
            float r1 = r10.f5758e
            float r0 = r0 - r1
            float r8 = r8 * r0
            float r8 = r8 + r1
            r6.f5758e = r8
            float r8 = r9.F
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0068
            goto L_0x006a
        L_0x00b7:
            int r7 = r10.f5765l
            r6.f5765l = r7
            java.lang.String r7 = r9.f5852z
            androidx.constraintlayout.core.motion.utils.d r7 = androidx.constraintlayout.core.motion.utils.d.c(r7)
            r6.f5754a = r7
            int r7 = r9.A
            r6.f5764k = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.d.w(int, int, androidx.constraintlayout.core.motion.key.e, androidx.constraintlayout.core.motion.d, androidx.constraintlayout.core.motion.d):void");
    }

    /* access modifiers changed from: package-private */
    public void x(int i10, int i11, androidx.constraintlayout.core.motion.key.e eVar, d dVar, d dVar2) {
        androidx.constraintlayout.core.motion.key.e eVar2 = eVar;
        d dVar3 = dVar;
        d dVar4 = dVar2;
        float f10 = ((float) eVar2.f5837h) / 100.0f;
        this.f5756c = f10;
        this.f5755b = eVar2.B;
        float f11 = Float.isNaN(eVar2.C) ? f10 : eVar2.C;
        float f12 = Float.isNaN(eVar2.D) ? f10 : eVar2.D;
        float f13 = dVar4.f5760g;
        float f14 = dVar3.f5760g;
        float f15 = dVar4.f5761h;
        float f16 = dVar3.f5761h;
        this.f5757d = this.f5756c;
        float f17 = dVar3.f5758e;
        float f18 = dVar3.f5759f;
        float f19 = dVar4.f5758e + (f13 / 2.0f);
        float f20 = dVar4.f5759f + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.f5758e = (float) ((int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f)));
        float f22 = (f15 - f16) * f12;
        this.f5759f = (float) ((int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f)));
        this.f5760g = (float) ((int) (f14 + f21));
        this.f5761h = (float) ((int) (f16 + f22));
        this.f5769p = 2;
        androidx.constraintlayout.core.motion.key.e eVar3 = eVar;
        if (!Float.isNaN(eVar3.E)) {
            this.f5758e = (float) ((int) (eVar3.E * ((float) ((int) (((float) i10) - this.f5760g)))));
        }
        if (!Float.isNaN(eVar3.F)) {
            this.f5759f = (float) ((int) (eVar3.F * ((float) ((int) (((float) i11) - this.f5761h)))));
        }
        this.f5765l = this.f5765l;
        this.f5754a = androidx.constraintlayout.core.motion.utils.d.c(eVar3.f5852z);
        this.f5764k = eVar3.A;
    }

    /* access modifiers changed from: package-private */
    public void y(float f10, float f11, float f12, float f13) {
        this.f5758e = f10;
        this.f5759f = f11;
        this.f5760g = f12;
        this.f5761h = f13;
    }

    /* access modifiers changed from: package-private */
    public void z(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        int[] iArr2 = iArr;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr2[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (f17 * (1.0f - f10)) + (((f13 * 1.0f) + f17) * f10) + 0.0f;
        fArr[1] = (f18 * (1.0f - f11)) + (((f15 * 1.0f) + f18) * f11) + 0.0f;
    }
}
