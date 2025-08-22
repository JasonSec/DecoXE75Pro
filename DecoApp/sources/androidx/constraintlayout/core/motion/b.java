package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.e;
import androidx.constraintlayout.core.motion.key.g;
import androidx.constraintlayout.core.motion.utils.c;
import androidx.constraintlayout.core.motion.utils.d;
import androidx.constraintlayout.core.motion.utils.h;
import androidx.constraintlayout.core.motion.utils.m;
import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.t;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.motion.utils.w;
import androidx.constraintlayout.core.motion.utils.x;
import androidx.constraintlayout.core.motion.utils.y;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public class b implements v {
    public static final int T = 0;
    public static final int U = 1;
    public static final int V = 2;
    public static final int W = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 0;

    /* renamed from: a0  reason: collision with root package name */
    public static final int f5680a0 = 1;

    /* renamed from: b0  reason: collision with root package name */
    public static final int f5681b0 = 2;

    /* renamed from: c0  reason: collision with root package name */
    public static final int f5682c0 = 3;

    /* renamed from: d0  reason: collision with root package name */
    public static final int f5683d0 = 4;

    /* renamed from: e0  reason: collision with root package name */
    public static final int f5684e0 = 5;

    /* renamed from: f0  reason: collision with root package name */
    public static final int f5685f0 = 6;

    /* renamed from: g0  reason: collision with root package name */
    public static final int f5686g0 = 1;

    /* renamed from: h0  reason: collision with root package name */
    public static final int f5687h0 = 2;

    /* renamed from: i0  reason: collision with root package name */
    private static final String f5688i0 = "MotionController";

    /* renamed from: j0  reason: collision with root package name */
    private static final boolean f5689j0 = false;

    /* renamed from: k0  reason: collision with root package name */
    private static final boolean f5690k0 = false;

    /* renamed from: l0  reason: collision with root package name */
    static final int f5691l0 = 0;

    /* renamed from: m0  reason: collision with root package name */
    static final int f5692m0 = 1;

    /* renamed from: n0  reason: collision with root package name */
    static final int f5693n0 = 2;

    /* renamed from: o0  reason: collision with root package name */
    static final int f5694o0 = 3;

    /* renamed from: p0  reason: collision with root package name */
    static final int f5695p0 = 4;

    /* renamed from: q0  reason: collision with root package name */
    static final int f5696q0 = 5;

    /* renamed from: r0  reason: collision with root package name */
    private static final int f5697r0 = -1;

    /* renamed from: s0  reason: collision with root package name */
    private static final int f5698s0 = -2;

    /* renamed from: t0  reason: collision with root package name */
    private static final int f5699t0 = -3;
    private String[] A;
    private int[] B;
    private int C = 4;
    private float[] D = new float[4];
    private ArrayList<d> E = new ArrayList<>();
    private float[] F = new float[1];
    private ArrayList<androidx.constraintlayout.core.motion.key.b> G = new ArrayList<>();
    private HashMap<String, t> H;
    private HashMap<String, o> I;
    private HashMap<String, h> J;
    private g[] K;
    private int L = -1;
    private int M = -1;
    private e N = null;
    private int O = -1;
    private float P = Float.NaN;
    private c Q = null;
    private boolean R = false;
    String[] S;

    /* renamed from: h  reason: collision with root package name */
    m f5700h = new m();

    /* renamed from: i  reason: collision with root package name */
    e f5701i;

    /* renamed from: j  reason: collision with root package name */
    int f5702j;

    /* renamed from: k  reason: collision with root package name */
    String f5703k;

    /* renamed from: l  reason: collision with root package name */
    private int f5704l = -1;

    /* renamed from: m  reason: collision with root package name */
    private d f5705m = new d();

    /* renamed from: n  reason: collision with root package name */
    private d f5706n = new d();

    /* renamed from: o  reason: collision with root package name */
    private c f5707o = new c();

    /* renamed from: p  reason: collision with root package name */
    private c f5708p = new c();

    /* renamed from: q  reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.b[] f5709q;

    /* renamed from: r  reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.b f5710r;

    /* renamed from: s  reason: collision with root package name */
    float f5711s = Float.NaN;

    /* renamed from: t  reason: collision with root package name */
    float f5712t = 0.0f;

    /* renamed from: u  reason: collision with root package name */
    float f5713u = 1.0f;

    /* renamed from: v  reason: collision with root package name */
    float f5714v;

    /* renamed from: w  reason: collision with root package name */
    float f5715w;

    /* renamed from: x  reason: collision with root package name */
    private int[] f5716x;

    /* renamed from: y  reason: collision with root package name */
    private double[] f5717y;

    /* renamed from: z  reason: collision with root package name */
    private double[] f5718z;

    static class a implements c {

        /* renamed from: a  reason: collision with root package name */
        float f5719a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f5720b;

        a(d dVar) {
            this.f5720b = dVar;
        }

        public float a() {
            return (float) this.f5720b.b((double) this.f5719a);
        }

        public float getInterpolation(float f10) {
            this.f5719a = f10;
            return (float) this.f5720b.a((double) f10);
        }
    }

    public b(e eVar) {
        b0(eVar);
    }

    private float H() {
        char c10;
        float f10;
        float[] fArr = new float[2];
        float f11 = 1.0f / ((float) 99);
        double d10 = 0.0d;
        double d11 = 0.0d;
        float f12 = 0.0f;
        int i10 = 0;
        while (i10 < 100) {
            float f13 = ((float) i10) * f11;
            double d12 = (double) f13;
            d dVar = this.f5705m.f5754a;
            Iterator<d> it2 = this.E.iterator();
            float f14 = Float.NaN;
            float f15 = 0.0f;
            while (it2.hasNext()) {
                d next = it2.next();
                d dVar2 = next.f5754a;
                if (dVar2 != null) {
                    float f16 = next.f5756c;
                    if (f16 < f13) {
                        dVar = dVar2;
                        f15 = f16;
                    } else if (Float.isNaN(f14)) {
                        f14 = next.f5756c;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f14)) {
                    f14 = 1.0f;
                }
                float f17 = f14 - f15;
                d12 = (double) ((((float) dVar.a((double) ((f13 - f15) / f17))) * f17) + f15);
            }
            this.f5709q[0].d(d12, this.f5717y);
            float f18 = f12;
            int i11 = i10;
            this.f5705m.l(d12, this.f5716x, this.f5717y, fArr, 0);
            if (i11 > 0) {
                c10 = 0;
                f10 = (float) (((double) f18) + Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0])));
            } else {
                c10 = 0;
                f10 = f18;
            }
            d10 = (double) fArr[c10];
            i10 = i11 + 1;
            f12 = f10;
            d11 = (double) fArr[1];
        }
        return f12;
    }

    private void O(d dVar) {
        Iterator<d> it2 = this.E.iterator();
        d dVar2 = null;
        while (it2.hasNext()) {
            d next = it2.next();
            if (dVar.f5757d == next.f5757d) {
                dVar2 = next;
            }
        }
        if (dVar2 != null) {
            this.E.remove(dVar2);
        }
        int binarySearch = Collections.binarySearch(this.E, dVar);
        if (binarySearch == 0) {
            w.f(f5688i0, " KeyPath position \"" + dVar.f5757d + "\" outside of range");
        }
        this.E.add((-binarySearch) - 1, dVar);
    }

    private void S(d dVar) {
        dVar.y((float) this.f5701i.D(), (float) this.f5701i.E(), (float) this.f5701i.C(), (float) this.f5701i.j());
    }

    private float n(float f10, float[] fArr) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f13 = this.f5713u;
            if (((double) f13) != 1.0d) {
                float f14 = this.f5712t;
                if (f10 < f14) {
                    f10 = 0.0f;
                }
                if (f10 > f14 && ((double) f10) < 1.0d) {
                    f10 = Math.min((f10 - f14) * f13, 1.0f);
                }
            }
        }
        d dVar = this.f5705m.f5754a;
        Iterator<d> it2 = this.E.iterator();
        float f15 = Float.NaN;
        while (it2.hasNext()) {
            d next = it2.next();
            d dVar2 = next.f5754a;
            if (dVar2 != null) {
                float f16 = next.f5756c;
                if (f16 < f10) {
                    dVar = dVar2;
                    f11 = f16;
                } else if (Float.isNaN(f15)) {
                    f15 = next.f5756c;
                }
            }
        }
        if (dVar != null) {
            if (!Float.isNaN(f15)) {
                f12 = f15;
            }
            float f17 = f12 - f11;
            double d10 = (double) ((f10 - f11) / f17);
            f10 = (((float) dVar.a(d10)) * f17) + f11;
            if (fArr != null) {
                fArr[0] = (float) dVar.b(d10);
            }
        }
        return f10;
    }

    private static c z(int i10, String str, int i11) {
        if (i10 != -1) {
            return null;
        }
        return new a(d.c(str));
    }

    public d A(int i10) {
        return this.E.get(i10);
    }

    public int B(int i10, int[] iArr) {
        int i11 = i10;
        float[] fArr = new float[2];
        Iterator<androidx.constraintlayout.core.motion.key.b> it2 = this.G.iterator();
        int i12 = 0;
        int i13 = 0;
        while (it2.hasNext()) {
            androidx.constraintlayout.core.motion.key.b next = it2.next();
            int i14 = next.f5840k;
            if (i14 == i11 || i11 != -1) {
                iArr[i13] = 0;
                int i15 = i13 + 1;
                iArr[i15] = i14;
                int i16 = i15 + 1;
                int i17 = next.f5837h;
                iArr[i16] = i17;
                double d10 = (double) (((float) i17) / 100.0f);
                this.f5709q[0].d(d10, this.f5717y);
                this.f5705m.l(d10, this.f5716x, this.f5717y, fArr, 0);
                int i18 = i16 + 1;
                iArr[i18] = Float.floatToIntBits(fArr[0]);
                int i19 = i18 + 1;
                iArr[i19] = Float.floatToIntBits(fArr[1]);
                if (next instanceof e) {
                    e eVar = (e) next;
                    int i20 = i19 + 1;
                    iArr[i20] = eVar.I;
                    int i21 = i20 + 1;
                    iArr[i21] = Float.floatToIntBits(eVar.E);
                    i19 = i21 + 1;
                    iArr[i19] = Float.floatToIntBits(eVar.F);
                }
                int i22 = i19 + 1;
                iArr[i13] = i22 - i13;
                i12++;
                i13 = i22;
            }
        }
        return i12;
    }

    /* access modifiers changed from: package-private */
    public float C(int i10, float f10, float f11) {
        d dVar = this.f5706n;
        float f12 = dVar.f5758e;
        d dVar2 = this.f5705m;
        float f13 = dVar2.f5758e;
        float f14 = f12 - f13;
        float f15 = dVar.f5759f;
        float f16 = dVar2.f5759f;
        float f17 = f15 - f16;
        float f18 = f13 + (dVar2.f5760g / 2.0f);
        float f19 = f16 + (dVar2.f5761h / 2.0f);
        float hypot = (float) Math.hypot((double) f14, (double) f17);
        if (((double) hypot) < 1.0E-7d) {
            return Float.NaN;
        }
        float f20 = f10 - f18;
        float f21 = f11 - f19;
        if (((float) Math.hypot((double) f20, (double) f21)) == 0.0f) {
            return 0.0f;
        }
        float f22 = (f20 * f14) + (f21 * f17);
        if (i10 == 0) {
            return f22 / hypot;
        }
        if (i10 == 1) {
            return (float) Math.sqrt((double) ((hypot * hypot) - (f22 * f22)));
        }
        if (i10 == 2) {
            return f20 / f14;
        }
        if (i10 == 3) {
            return f21 / f14;
        }
        if (i10 == 4) {
            return f20 / f17;
        }
        if (i10 != 5) {
            return 0.0f;
        }
        return f21 / f17;
    }

    public int D(int[] iArr, float[] fArr) {
        Iterator<androidx.constraintlayout.core.motion.key.b> it2 = this.G.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it2.hasNext()) {
            androidx.constraintlayout.core.motion.key.b next = it2.next();
            int i12 = next.f5837h;
            iArr[i10] = (next.f5840k * 1000) + i12;
            double d10 = (double) (((float) i12) / 100.0f);
            this.f5709q[0].d(d10, this.f5717y);
            this.f5705m.l(d10, this.f5716x, this.f5717y, fArr, i11);
            i11 += 2;
            i10++;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public double[] E(double d10) {
        this.f5709q[0].d(d10, this.f5717y);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f5710r;
        if (bVar != null) {
            double[] dArr = this.f5717y;
            if (dArr.length > 0) {
                bVar.d(d10, dArr);
            }
        }
        return this.f5717y;
    }

    /* access modifiers changed from: package-private */
    public e F(int i10, int i11, float f10, float f11) {
        androidx.constraintlayout.core.motion.utils.e eVar = new androidx.constraintlayout.core.motion.utils.e();
        d dVar = this.f5705m;
        float f12 = dVar.f5758e;
        eVar.f5932b = f12;
        float f13 = dVar.f5759f;
        eVar.f5934d = f13;
        eVar.f5933c = f12 + dVar.f5760g;
        eVar.f5931a = f13 + dVar.f5761h;
        androidx.constraintlayout.core.motion.utils.e eVar2 = new androidx.constraintlayout.core.motion.utils.e();
        d dVar2 = this.f5706n;
        float f14 = dVar2.f5758e;
        eVar2.f5932b = f14;
        float f15 = dVar2.f5759f;
        eVar2.f5934d = f15;
        eVar2.f5933c = f14 + dVar2.f5760g;
        eVar2.f5931a = f15 + dVar2.f5761h;
        Iterator<androidx.constraintlayout.core.motion.key.b> it2 = this.G.iterator();
        while (it2.hasNext()) {
            androidx.constraintlayout.core.motion.key.b next = it2.next();
            if (next instanceof e) {
                e eVar3 = (e) next;
                if (eVar3.A(i10, i11, eVar, eVar2, f10, f11)) {
                    return eVar3;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void G(float f10, int i10, int i11, float f11, float f12, float[] fArr) {
        float n10 = n(f10, this.F);
        HashMap<String, o> hashMap = this.I;
        h hVar = null;
        o oVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, o> hashMap2 = this.I;
        o oVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, o> hashMap3 = this.I;
        o oVar3 = hashMap3 == null ? null : hashMap3.get("rotationZ");
        HashMap<String, o> hashMap4 = this.I;
        o oVar4 = hashMap4 == null ? null : hashMap4.get("scaleX");
        HashMap<String, o> hashMap5 = this.I;
        o oVar5 = hashMap5 == null ? null : hashMap5.get("scaleY");
        HashMap<String, h> hashMap6 = this.J;
        h hVar2 = hashMap6 == null ? null : hashMap6.get("translationX");
        HashMap<String, h> hashMap7 = this.J;
        h hVar3 = hashMap7 == null ? null : hashMap7.get("translationY");
        HashMap<String, h> hashMap8 = this.J;
        h hVar4 = hashMap8 == null ? null : hashMap8.get("rotationZ");
        HashMap<String, h> hashMap9 = this.J;
        h hVar5 = hashMap9 == null ? null : hashMap9.get("scaleX");
        HashMap<String, h> hashMap10 = this.J;
        if (hashMap10 != null) {
            hVar = hashMap10.get("scaleY");
        }
        x xVar = new x();
        xVar.b();
        xVar.d(oVar3, n10);
        xVar.h(oVar, oVar2, n10);
        xVar.f(oVar4, oVar5, n10);
        xVar.c(hVar4, n10);
        xVar.g(hVar2, hVar3, n10);
        xVar.e(hVar5, hVar, n10);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f5710r;
        if (bVar != null) {
            double[] dArr = this.f5717y;
            if (dArr.length > 0) {
                double d10 = (double) n10;
                bVar.d(d10, dArr);
                this.f5710r.g(d10, this.f5718z);
                this.f5705m.z(f11, f12, fArr, this.f5716x, this.f5718z, this.f5717y);
            }
            xVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        int i12 = 0;
        if (this.f5709q != null) {
            double n11 = (double) n(n10, this.F);
            this.f5709q[0].g(n11, this.f5718z);
            this.f5709q[0].d(n11, this.f5717y);
            float f13 = this.F[0];
            while (true) {
                double[] dArr2 = this.f5718z;
                if (i12 < dArr2.length) {
                    dArr2[i12] = dArr2[i12] * ((double) f13);
                    i12++;
                } else {
                    float f14 = f11;
                    float f15 = f12;
                    this.f5705m.z(f14, f15, fArr, this.f5716x, dArr2, this.f5717y);
                    xVar.a(f14, f15, i10, i11, fArr);
                    return;
                }
            }
        } else {
            d dVar = this.f5706n;
            float f16 = dVar.f5758e;
            d dVar2 = this.f5705m;
            float f17 = f16 - dVar2.f5758e;
            float f18 = dVar.f5759f - dVar2.f5759f;
            h hVar6 = hVar5;
            float f19 = (dVar.f5761h - dVar2.f5761h) + f18;
            fArr[0] = (f17 * (1.0f - f11)) + (((dVar.f5760g - dVar2.f5760g) + f17) * f11);
            fArr[1] = (f18 * (1.0f - f12)) + (f19 * f12);
            xVar.b();
            xVar.d(oVar3, n10);
            xVar.h(oVar, oVar2, n10);
            xVar.f(oVar4, oVar5, n10);
            xVar.c(hVar4, n10);
            xVar.g(hVar2, hVar3, n10);
            xVar.e(hVar6, hVar, n10);
            xVar.a(f11, f12, i10, i11, fArr);
        }
    }

    public float I() {
        return this.f5705m.f5761h;
    }

    public float J() {
        return this.f5705m.f5760g;
    }

    public float K() {
        return this.f5705m.f5758e;
    }

    public float L() {
        return this.f5705m.f5759f;
    }

    public int M() {
        return this.M;
    }

    public e N() {
        return this.f5701i;
    }

    public boolean P(e eVar, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
        double d10;
        int i10;
        e eVar2 = eVar;
        float n10 = n(f10, (float[]) null);
        int i11 = this.O;
        if (i11 != -1) {
            float f11 = 1.0f / ((float) i11);
            float floor = ((float) Math.floor((double) (n10 / f11))) * f11;
            float f12 = (n10 % f11) / f11;
            if (!Float.isNaN(this.P)) {
                f12 = (f12 + this.P) % 1.0f;
            }
            c cVar = this.Q;
            n10 = ((cVar != null ? cVar.getInterpolation(f12) : ((double) f12) > 0.5d ? 1.0f : 0.0f) * f11) + floor;
        }
        float f13 = n10;
        HashMap<String, o> hashMap = this.I;
        if (hashMap != null) {
            for (o h10 : hashMap.values()) {
                h10.h(eVar2, f13);
            }
        }
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f5709q;
        if (bVarArr != null) {
            double d11 = (double) f13;
            bVarArr[0].d(d11, this.f5717y);
            this.f5709q[0].g(d11, this.f5718z);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f5710r;
            if (bVar != null) {
                double[] dArr = this.f5717y;
                if (dArr.length > 0) {
                    bVar.d(d11, dArr);
                    this.f5710r.g(d11, this.f5718z);
                }
            }
            if (!this.R) {
                d10 = d11;
                this.f5705m.A(f13, eVar, this.f5716x, this.f5717y, this.f5718z, (double[]) null);
            } else {
                d10 = d11;
            }
            if (this.M != -1) {
                if (this.N == null) {
                    this.N = eVar.m().e(this.M);
                }
                e eVar3 = this.N;
                if (eVar3 != null) {
                    float v10 = ((float) (eVar3.v() + this.N.g())) / 2.0f;
                    float k10 = ((float) (this.N.k() + this.N.p())) / 2.0f;
                    if (eVar.p() - eVar.k() > 0 && eVar.g() - eVar.v() > 0) {
                        eVar2.M(k10 - ((float) eVar.k()));
                        eVar2.N(v10 - ((float) eVar.v()));
                    }
                }
            }
            int i12 = 1;
            while (true) {
                androidx.constraintlayout.core.motion.utils.b[] bVarArr2 = this.f5709q;
                if (i12 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i12].e(d10, this.D);
                this.f5705m.f5768o.get(this.A[i12 - 1]).w(eVar2, this.D);
                i12++;
            }
            c cVar2 = this.f5707o;
            if (cVar2.f5722b == 0) {
                if (f13 > 0.0f) {
                    if (f13 >= 1.0f) {
                        cVar2 = this.f5708p;
                    } else if (this.f5708p.f5723c != cVar2.f5723c) {
                        i10 = 4;
                        eVar2.a0(i10);
                    }
                }
                i10 = cVar2.f5723c;
                eVar2.a0(i10);
            }
            if (this.K != null) {
                int i13 = 0;
                while (true) {
                    g[] gVarArr = this.K;
                    if (i13 >= gVarArr.length) {
                        break;
                    }
                    gVarArr[i13].u(f13, eVar2);
                    i13++;
                }
            }
        } else {
            d dVar = this.f5705m;
            float f14 = dVar.f5758e;
            d dVar2 = this.f5706n;
            float f15 = f14 + ((dVar2.f5758e - f14) * f13);
            float f16 = dVar.f5759f;
            float f17 = f16 + ((dVar2.f5759f - f16) * f13);
            float f18 = dVar.f5760g;
            float f19 = f18 + ((dVar2.f5760g - f18) * f13);
            float f20 = dVar.f5761h;
            float f21 = f15 + 0.5f;
            float f22 = f17 + 0.5f;
            eVar2.F((int) f21, (int) f22, (int) (f21 + f19), (int) (f22 + f20 + ((dVar2.f5761h - f20) * f13)));
        }
        HashMap<String, h> hashMap2 = this.J;
        if (hashMap2 == null) {
            return false;
        }
        for (h next : hashMap2.values()) {
            if (next instanceof h.f) {
                double[] dArr2 = this.f5718z;
                ((h.f) next).l(eVar, f13, dArr2[0], dArr2[1]);
            } else {
                next.h(eVar2, f13);
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public String Q() {
        return this.f5701i.l();
    }

    /* access modifiers changed from: package-private */
    public void R(e eVar, e eVar2, float f10, float f11, String[] strArr, float[] fArr) {
        androidx.constraintlayout.core.motion.utils.e eVar3 = new androidx.constraintlayout.core.motion.utils.e();
        d dVar = this.f5705m;
        float f12 = dVar.f5758e;
        eVar3.f5932b = f12;
        float f13 = dVar.f5759f;
        eVar3.f5934d = f13;
        eVar3.f5933c = f12 + dVar.f5760g;
        eVar3.f5931a = f13 + dVar.f5761h;
        androidx.constraintlayout.core.motion.utils.e eVar4 = new androidx.constraintlayout.core.motion.utils.e();
        d dVar2 = this.f5706n;
        float f14 = dVar2.f5758e;
        eVar4.f5932b = f14;
        float f15 = dVar2.f5759f;
        eVar4.f5934d = f15;
        eVar4.f5933c = f14 + dVar2.f5760g;
        eVar4.f5931a = f15 + dVar2.f5761h;
        eVar2.B(eVar, eVar3, eVar4, f10, f11, strArr, fArr);
    }

    /* access modifiers changed from: package-private */
    public void T(m mVar, m mVar2, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        if (i10 != 1) {
            if (i10 == 2) {
                i16 = mVar.f6024b + mVar.f6025c;
                i15 = mVar.f6026d;
                i17 = mVar.f6023a;
            } else if (i10 == 3) {
                i14 = mVar.f6024b + mVar.f6025c;
                i13 = ((mVar.a() / 2) + mVar.f6026d) - (i14 / 2);
            } else if (i10 == 4) {
                i16 = mVar.f6024b + mVar.f6025c;
                i15 = mVar.f6023a;
                i17 = mVar.f6026d;
            } else {
                return;
            }
            mVar2.f6024b = i11 - (((i15 + i17) + mVar.b()) / 2);
            mVar2.f6026d = (i16 - mVar.a()) / 2;
            mVar2.f6025c = mVar2.f6024b + mVar.b();
            mVar2.f6023a = mVar2.f6026d + mVar.a();
        }
        i14 = mVar.f6024b + mVar.f6025c;
        i13 = ((mVar.f6026d + mVar.f6023a) - mVar.b()) / 2;
        mVar2.f6024b = i13;
        mVar2.f6026d = i12 - ((i14 + mVar.a()) / 2);
        mVar2.f6025c = mVar2.f6024b + mVar.b();
        mVar2.f6023a = mVar2.f6026d + mVar.a();
    }

    /* access modifiers changed from: package-private */
    public void U(e eVar) {
        d dVar = this.f5705m;
        dVar.f5756c = 0.0f;
        dVar.f5757d = 0.0f;
        this.R = true;
        dVar.y((float) eVar.D(), (float) eVar.E(), (float) eVar.C(), (float) eVar.j());
        this.f5706n.y((float) eVar.D(), (float) eVar.E(), (float) eVar.C(), (float) eVar.j());
        this.f5707o.r(eVar);
        this.f5708p.r(eVar);
    }

    public void V(int i10) {
        this.f5705m.f5755b = i10;
    }

    public void W(e eVar) {
        d dVar = this.f5706n;
        dVar.f5756c = 1.0f;
        dVar.f5757d = 1.0f;
        S(dVar);
        this.f5706n.y((float) eVar.k(), (float) eVar.v(), (float) eVar.C(), (float) eVar.j());
        this.f5706n.a(eVar);
        this.f5708p.r(eVar);
    }

    public void X(int i10) {
        this.L = i10;
    }

    public void Y(e eVar) {
        d dVar = this.f5705m;
        dVar.f5756c = 0.0f;
        dVar.f5757d = 0.0f;
        dVar.y((float) eVar.D(), (float) eVar.E(), (float) eVar.C(), (float) eVar.j());
        this.f5705m.a(eVar);
        this.f5707o.r(eVar);
    }

    public void Z(y yVar, e eVar, int i10, int i11, int i12) {
        int i13;
        d dVar = this.f5705m;
        dVar.f5756c = 0.0f;
        dVar.f5757d = 0.0f;
        m mVar = new m();
        if (i10 != 1) {
            if (i10 == 2) {
                int i14 = yVar.f6318b + yVar.f6320d;
                mVar.f6024b = i12 - (((yVar.f6319c + yVar.f6321e) + yVar.c()) / 2);
                i13 = (i14 - yVar.b()) / 2;
            }
            this.f5705m.y((float) mVar.f6024b, (float) mVar.f6026d, (float) mVar.b(), (float) mVar.a());
            this.f5707o.s(mVar, eVar, i10, yVar.f6317a);
        }
        int i15 = yVar.f6318b + yVar.f6320d;
        mVar.f6024b = ((yVar.f6319c + yVar.f6321e) - yVar.c()) / 2;
        i13 = i11 - ((i15 + yVar.b()) / 2);
        mVar.f6026d = i13;
        mVar.f6025c = mVar.f6024b + yVar.c();
        mVar.f6023a = mVar.f6026d + yVar.b();
        this.f5705m.y((float) mVar.f6024b, (float) mVar.f6026d, (float) mVar.b(), (float) mVar.a());
        this.f5707o.s(mVar, eVar, i10, yVar.f6317a);
    }

    public int a(String str) {
        return 0;
    }

    public void a0(int i10) {
        this.M = i10;
        this.N = null;
    }

    public boolean b(int i10, float f10) {
        return false;
    }

    public void b0(e eVar) {
        this.f5701i = eVar;
    }

    public boolean c(int i10, boolean z10) {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x015b, code lost:
        r9 = (java.lang.Integer) r6.get(r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c0(int r20, int r21, float r22, long r23) {
        /*
            r19 = this;
            r0 = r19
            r1 = r23
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r7 = r0.L
            r8 = -1
            if (r7 == r8) goto L_0x0026
            androidx.constraintlayout.core.motion.d r9 = r0.f5705m
            r9.f5764k = r7
        L_0x0026:
            androidx.constraintlayout.core.motion.c r7 = r0.f5707o
            androidx.constraintlayout.core.motion.c r9 = r0.f5708p
            r7.h(r9, r4)
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.b> r7 = r0.G
            if (r7 == 0) goto L_0x008e
            java.util.Iterator r7 = r7.iterator()
            r10 = 0
        L_0x0036:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x008f
            java.lang.Object r11 = r7.next()
            androidx.constraintlayout.core.motion.key.b r11 = (androidx.constraintlayout.core.motion.key.b) r11
            boolean r12 = r11 instanceof androidx.constraintlayout.core.motion.key.e
            if (r12 == 0) goto L_0x0066
            androidx.constraintlayout.core.motion.key.e r11 = (androidx.constraintlayout.core.motion.key.e) r11
            androidx.constraintlayout.core.motion.d r12 = new androidx.constraintlayout.core.motion.d
            androidx.constraintlayout.core.motion.d r15 = r0.f5705m
            androidx.constraintlayout.core.motion.d r14 = r0.f5706n
            r13 = r12
            r18 = r14
            r14 = r20
            r17 = r15
            r15 = r21
            r16 = r11
            r13.<init>(r14, r15, r16, r17, r18)
            r0.O(r12)
            int r11 = r11.f5851y
            if (r11 == r8) goto L_0x0036
            r0.f5704l = r11
            goto L_0x0036
        L_0x0066:
            boolean r12 = r11 instanceof androidx.constraintlayout.core.motion.key.d
            if (r12 == 0) goto L_0x006e
            r11.h(r5)
            goto L_0x0036
        L_0x006e:
            boolean r12 = r11 instanceof androidx.constraintlayout.core.motion.key.f
            if (r12 == 0) goto L_0x0076
            r11.h(r3)
            goto L_0x0036
        L_0x0076:
            boolean r12 = r11 instanceof androidx.constraintlayout.core.motion.key.g
            if (r12 == 0) goto L_0x0087
            if (r10 != 0) goto L_0x0081
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L_0x0081:
            androidx.constraintlayout.core.motion.key.g r11 = (androidx.constraintlayout.core.motion.key.g) r11
            r10.add(r11)
            goto L_0x0036
        L_0x0087:
            r11.p(r6)
            r11.h(r4)
            goto L_0x0036
        L_0x008e:
            r10 = 0
        L_0x008f:
            r7 = 0
            if (r10 == 0) goto L_0x009c
            androidx.constraintlayout.core.motion.key.g[] r11 = new androidx.constraintlayout.core.motion.key.g[r7]
            java.lang.Object[] r10 = r10.toArray(r11)
            androidx.constraintlayout.core.motion.key.g[] r10 = (androidx.constraintlayout.core.motion.key.g[]) r10
            r0.K = r10
        L_0x009c:
            boolean r10 = r4.isEmpty()
            java.lang.String r11 = ","
            java.lang.String r12 = "CUSTOM,"
            r13 = 1
            if (r10 != 0) goto L_0x0177
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            r0.I = r10
            java.util.Iterator r10 = r4.iterator()
        L_0x00b2:
            boolean r14 = r10.hasNext()
            if (r14 == 0) goto L_0x0110
            java.lang.Object r14 = r10.next()
            java.lang.String r14 = (java.lang.String) r14
            boolean r15 = r14.startsWith(r12)
            if (r15 == 0) goto L_0x00fd
            androidx.constraintlayout.core.motion.utils.i$b r15 = new androidx.constraintlayout.core.motion.utils.i$b
            r15.<init>()
            java.lang.String[] r16 = r14.split(r11)
            r9 = r16[r13]
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.b> r8 = r0.G
            java.util.Iterator r8 = r8.iterator()
        L_0x00d5:
            boolean r17 = r8.hasNext()
            if (r17 == 0) goto L_0x00f8
            java.lang.Object r17 = r8.next()
            r13 = r17
            androidx.constraintlayout.core.motion.key.b r13 = (androidx.constraintlayout.core.motion.key.b) r13
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r7 = r13.f5841l
            if (r7 != 0) goto L_0x00ea
        L_0x00e7:
            r7 = 0
            r13 = 1
            goto L_0x00d5
        L_0x00ea:
            java.lang.Object r7 = r7.get(r9)
            androidx.constraintlayout.core.motion.a r7 = (androidx.constraintlayout.core.motion.a) r7
            if (r7 == 0) goto L_0x00e7
            int r13 = r13.f5837h
            r15.a(r13, r7)
            goto L_0x00e7
        L_0x00f8:
            androidx.constraintlayout.core.motion.utils.o r7 = androidx.constraintlayout.core.motion.utils.o.e(r14, r15)
            goto L_0x0101
        L_0x00fd:
            androidx.constraintlayout.core.motion.utils.o r7 = androidx.constraintlayout.core.motion.utils.o.f(r14, r1)
        L_0x0101:
            if (r7 != 0) goto L_0x0104
            goto L_0x010c
        L_0x0104:
            r7.i(r14)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r8 = r0.I
            r8.put(r14, r7)
        L_0x010c:
            r7 = 0
            r8 = -1
            r13 = 1
            goto L_0x00b2
        L_0x0110:
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.b> r7 = r0.G
            if (r7 == 0) goto L_0x012e
            java.util.Iterator r7 = r7.iterator()
        L_0x0118:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x012e
            java.lang.Object r8 = r7.next()
            androidx.constraintlayout.core.motion.key.b r8 = (androidx.constraintlayout.core.motion.key.b) r8
            boolean r9 = r8 instanceof androidx.constraintlayout.core.motion.key.c
            if (r9 == 0) goto L_0x0118
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r9 = r0.I
            r8.e(r9)
            goto L_0x0118
        L_0x012e:
            androidx.constraintlayout.core.motion.c r7 = r0.f5707o
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r8 = r0.I
            r9 = 0
            r7.a(r8, r9)
            androidx.constraintlayout.core.motion.c r7 = r0.f5708p
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r8 = r0.I
            r9 = 100
            r7.a(r8, r9)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r7 = r0.I
            java.util.Set r7 = r7.keySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x0149:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0177
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r9 = r6.containsKey(r8)
            if (r9 == 0) goto L_0x0168
            java.lang.Object r9 = r6.get(r8)
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto L_0x0168
            int r9 = r9.intValue()
            goto L_0x0169
        L_0x0168:
            r9 = 0
        L_0x0169:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r10 = r0.I
            java.lang.Object r8 = r10.get(r8)
            androidx.constraintlayout.core.motion.utils.o r8 = (androidx.constraintlayout.core.motion.utils.o) r8
            if (r8 == 0) goto L_0x0149
            r8.j(r9)
            goto L_0x0149
        L_0x0177:
            boolean r7 = r3.isEmpty()
            if (r7 != 0) goto L_0x023c
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.t> r7 = r0.H
            if (r7 != 0) goto L_0x0188
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r0.H = r7
        L_0x0188:
            java.util.Iterator r3 = r3.iterator()
        L_0x018c:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L_0x01e8
            java.lang.Object r7 = r3.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.t> r8 = r0.H
            boolean r8 = r8.containsKey(r7)
            if (r8 == 0) goto L_0x01a1
            goto L_0x018c
        L_0x01a1:
            boolean r8 = r7.startsWith(r12)
            if (r8 == 0) goto L_0x01dd
            androidx.constraintlayout.core.motion.utils.i$b r8 = new androidx.constraintlayout.core.motion.utils.i$b
            r8.<init>()
            java.lang.String[] r9 = r7.split(r11)
            r10 = 1
            r9 = r9[r10]
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.b> r10 = r0.G
            java.util.Iterator r10 = r10.iterator()
        L_0x01b9:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L_0x01d8
            java.lang.Object r13 = r10.next()
            androidx.constraintlayout.core.motion.key.b r13 = (androidx.constraintlayout.core.motion.key.b) r13
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r14 = r13.f5841l
            if (r14 != 0) goto L_0x01ca
            goto L_0x01b9
        L_0x01ca:
            java.lang.Object r14 = r14.get(r9)
            androidx.constraintlayout.core.motion.a r14 = (androidx.constraintlayout.core.motion.a) r14
            if (r14 == 0) goto L_0x01b9
            int r13 = r13.f5837h
            r8.a(r13, r14)
            goto L_0x01b9
        L_0x01d8:
            androidx.constraintlayout.core.motion.utils.o r8 = androidx.constraintlayout.core.motion.utils.o.e(r7, r8)
            goto L_0x01e1
        L_0x01dd:
            androidx.constraintlayout.core.motion.utils.o r8 = androidx.constraintlayout.core.motion.utils.o.f(r7, r1)
        L_0x01e1:
            if (r8 != 0) goto L_0x01e4
            goto L_0x018c
        L_0x01e4:
            r8.i(r7)
            goto L_0x018c
        L_0x01e8:
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.b> r1 = r0.G
            if (r1 == 0) goto L_0x0208
            java.util.Iterator r1 = r1.iterator()
        L_0x01f0:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0208
            java.lang.Object r2 = r1.next()
            androidx.constraintlayout.core.motion.key.b r2 = (androidx.constraintlayout.core.motion.key.b) r2
            boolean r3 = r2 instanceof androidx.constraintlayout.core.motion.key.f
            if (r3 == 0) goto L_0x01f0
            androidx.constraintlayout.core.motion.key.f r2 = (androidx.constraintlayout.core.motion.key.f) r2
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.t> r3 = r0.H
            r2.u(r3)
            goto L_0x01f0
        L_0x0208:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.t> r1 = r0.H
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0212:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x023c
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r6.containsKey(r2)
            if (r3 == 0) goto L_0x022f
            java.lang.Object r3 = r6.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L_0x0230
        L_0x022f:
            r3 = 0
        L_0x0230:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.t> r7 = r0.H
            java.lang.Object r2 = r7.get(r2)
            androidx.constraintlayout.core.motion.utils.t r2 = (androidx.constraintlayout.core.motion.utils.t) r2
            r2.f(r3)
            goto L_0x0212
        L_0x023c:
            java.util.ArrayList<androidx.constraintlayout.core.motion.d> r1 = r0.E
            int r1 = r1.size()
            r2 = 2
            int r1 = r1 + r2
            androidx.constraintlayout.core.motion.d[] r3 = new androidx.constraintlayout.core.motion.d[r1]
            androidx.constraintlayout.core.motion.d r6 = r0.f5705m
            r7 = 0
            r3[r7] = r6
            int r6 = r1 + -1
            androidx.constraintlayout.core.motion.d r8 = r0.f5706n
            r3[r6] = r8
            java.util.ArrayList<androidx.constraintlayout.core.motion.d> r6 = r0.E
            int r6 = r6.size()
            if (r6 <= 0) goto L_0x0261
            int r6 = r0.f5704l
            int r8 = androidx.constraintlayout.core.motion.key.b.f5825m
            if (r6 != r8) goto L_0x0261
            r0.f5704l = r7
        L_0x0261:
            java.util.ArrayList<androidx.constraintlayout.core.motion.d> r6 = r0.E
            java.util.Iterator r6 = r6.iterator()
            r7 = 1
        L_0x0268:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x027a
            java.lang.Object r8 = r6.next()
            androidx.constraintlayout.core.motion.d r8 = (androidx.constraintlayout.core.motion.d) r8
            int r9 = r7 + 1
            r3[r7] = r8
            r7 = r9
            goto L_0x0268
        L_0x027a:
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            androidx.constraintlayout.core.motion.d r7 = r0.f5706n
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r7 = r7.f5768o
            java.util.Set r7 = r7.keySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x028b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x02ba
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            androidx.constraintlayout.core.motion.d r9 = r0.f5705m
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r9 = r9.f5768o
            boolean r9 = r9.containsKey(r8)
            if (r9 == 0) goto L_0x028b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r12)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            boolean r9 = r4.contains(r9)
            if (r9 != 0) goto L_0x028b
            r6.add(r8)
            goto L_0x028b
        L_0x02ba:
            r8 = 0
            java.lang.String[] r4 = new java.lang.String[r8]
            java.lang.Object[] r4 = r6.toArray(r4)
            java.lang.String[] r4 = (java.lang.String[]) r4
            r0.A = r4
            int r4 = r4.length
            int[] r4 = new int[r4]
            r0.B = r4
            r4 = 0
        L_0x02cb:
            java.lang.String[] r6 = r0.A
            int r7 = r6.length
            if (r4 >= r7) goto L_0x0302
            r6 = r6[r4]
            int[] r7 = r0.B
            r8 = 0
            r7[r4] = r8
            r7 = 0
        L_0x02d8:
            if (r7 >= r1) goto L_0x02ff
            r8 = r3[r7]
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r8 = r8.f5768o
            boolean r8 = r8.containsKey(r6)
            if (r8 == 0) goto L_0x02fc
            r8 = r3[r7]
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r8 = r8.f5768o
            java.lang.Object r8 = r8.get(r6)
            androidx.constraintlayout.core.motion.a r8 = (androidx.constraintlayout.core.motion.a) r8
            if (r8 == 0) goto L_0x02fc
            int[] r6 = r0.B
            r7 = r6[r4]
            int r8 = r8.r()
            int r7 = r7 + r8
            r6[r4] = r7
            goto L_0x02ff
        L_0x02fc:
            int r7 = r7 + 1
            goto L_0x02d8
        L_0x02ff:
            int r4 = r4 + 1
            goto L_0x02cb
        L_0x0302:
            r4 = 0
            r7 = r3[r4]
            int r4 = r7.f5764k
            r7 = -1
            if (r4 == r7) goto L_0x030c
            r4 = 1
            goto L_0x030d
        L_0x030c:
            r4 = 0
        L_0x030d:
            int r6 = r6.length
            r7 = 18
            int r7 = r7 + r6
            boolean[] r6 = new boolean[r7]
            r8 = 1
        L_0x0314:
            if (r8 >= r1) goto L_0x0324
            r9 = r3[r8]
            int r10 = r8 + -1
            r10 = r3[r10]
            java.lang.String[] r11 = r0.A
            r9.h(r10, r6, r11, r4)
            int r8 = r8 + 1
            goto L_0x0314
        L_0x0324:
            r4 = 1
            r8 = 0
        L_0x0326:
            if (r4 >= r7) goto L_0x0331
            boolean r9 = r6[r4]
            if (r9 == 0) goto L_0x032e
            int r8 = r8 + 1
        L_0x032e:
            int r4 = r4 + 1
            goto L_0x0326
        L_0x0331:
            int[] r4 = new int[r8]
            r0.f5716x = r4
            int r4 = java.lang.Math.max(r2, r8)
            double[] r8 = new double[r4]
            r0.f5717y = r8
            double[] r4 = new double[r4]
            r0.f5718z = r4
            r4 = 1
            r8 = 0
        L_0x0343:
            if (r4 >= r7) goto L_0x0353
            boolean r9 = r6[r4]
            if (r9 == 0) goto L_0x0350
            int[] r9 = r0.f5716x
            int r10 = r8 + 1
            r9[r8] = r4
            r8 = r10
        L_0x0350:
            int r4 = r4 + 1
            goto L_0x0343
        L_0x0353:
            int[] r4 = r0.f5716x
            int r4 = r4.length
            int[] r6 = new int[r2]
            r7 = 1
            r6[r7] = r4
            r4 = 0
            r6[r4] = r1
            java.lang.Class r4 = java.lang.Double.TYPE
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r6)
            double[][] r4 = (double[][]) r4
            double[] r6 = new double[r1]
            r7 = 0
        L_0x0369:
            if (r7 >= r1) goto L_0x037e
            r8 = r3[r7]
            r9 = r4[r7]
            int[] r10 = r0.f5716x
            r8.j(r9, r10)
            r8 = r3[r7]
            float r8 = r8.f5756c
            double r8 = (double) r8
            r6[r7] = r8
            int r7 = r7 + 1
            goto L_0x0369
        L_0x037e:
            r7 = 0
        L_0x037f:
            int[] r8 = r0.f5716x
            int r9 = r8.length
            if (r7 >= r9) goto L_0x03c1
            r8 = r8[r7]
            java.lang.String[] r9 = androidx.constraintlayout.core.motion.d.F
            int r9 = r9.length
            if (r8 >= r9) goto L_0x03be
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String[] r9 = androidx.constraintlayout.core.motion.d.F
            int[] r10 = r0.f5716x
            r10 = r10[r7]
            r9 = r9[r10]
            r8.append(r9)
            java.lang.String r9 = " ["
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r9 = r8
            r8 = 0
        L_0x03a6:
            if (r8 >= r1) goto L_0x03be
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            r9 = r4[r8]
            r11 = r9[r7]
            r10.append(r11)
            java.lang.String r9 = r10.toString()
            int r8 = r8 + 1
            goto L_0x03a6
        L_0x03be:
            int r7 = r7 + 1
            goto L_0x037f
        L_0x03c1:
            java.lang.String[] r7 = r0.A
            int r7 = r7.length
            r8 = 1
            int r7 = r7 + r8
            androidx.constraintlayout.core.motion.utils.b[] r7 = new androidx.constraintlayout.core.motion.utils.b[r7]
            r0.f5709q = r7
            r7 = 0
        L_0x03cb:
            java.lang.String[] r8 = r0.A
            int r9 = r8.length
            if (r7 >= r9) goto L_0x0431
            r8 = r8[r7]
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
        L_0x03d6:
            if (r9 >= r1) goto L_0x0415
            r13 = r3[r9]
            boolean r13 = r13.t(r8)
            if (r13 == 0) goto L_0x040d
            if (r12 != 0) goto L_0x03fb
            double[] r11 = new double[r1]
            r12 = r3[r9]
            int r12 = r12.r(r8)
            int[] r13 = new int[r2]
            r14 = 1
            r13[r14] = r12
            r14 = 0
            r13[r14] = r1
            java.lang.Class r12 = java.lang.Double.TYPE
            java.lang.Object r12 = java.lang.reflect.Array.newInstance(r12, r13)
            double[][] r12 = (double[][]) r12
            goto L_0x03fc
        L_0x03fb:
            r14 = 0
        L_0x03fc:
            r13 = r3[r9]
            float r15 = r13.f5756c
            r17 = r3
            double r2 = (double) r15
            r11[r10] = r2
            r2 = r12[r10]
            r13.q(r8, r2, r14)
            int r10 = r10 + 1
            goto L_0x040f
        L_0x040d:
            r17 = r3
        L_0x040f:
            int r9 = r9 + 1
            r3 = r17
            r2 = 2
            goto L_0x03d6
        L_0x0415:
            r17 = r3
            double[] r2 = java.util.Arrays.copyOf(r11, r10)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r12, r10)
            double[][] r3 = (double[][]) r3
            androidx.constraintlayout.core.motion.utils.b[] r8 = r0.f5709q
            int r7 = r7 + 1
            int r9 = r0.f5704l
            androidx.constraintlayout.core.motion.utils.b r2 = androidx.constraintlayout.core.motion.utils.b.a(r9, r2, r3)
            r8[r7] = r2
            r3 = r17
            r2 = 2
            goto L_0x03cb
        L_0x0431:
            r17 = r3
            androidx.constraintlayout.core.motion.utils.b[] r2 = r0.f5709q
            int r3 = r0.f5704l
            androidx.constraintlayout.core.motion.utils.b r3 = androidx.constraintlayout.core.motion.utils.b.a(r3, r6, r4)
            r4 = 0
            r2[r4] = r3
            r2 = r17[r4]
            int r2 = r2.f5764k
            r3 = -1
            if (r2 == r3) goto L_0x047e
            int[] r2 = new int[r1]
            double[] r3 = new double[r1]
            r6 = 2
            int[] r7 = new int[r6]
            r8 = 1
            r7[r8] = r6
            r7[r4] = r1
            java.lang.Class r4 = java.lang.Double.TYPE
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r7)
            double[][] r4 = (double[][]) r4
            r9 = 0
        L_0x045a:
            if (r9 >= r1) goto L_0x0478
            r6 = r17[r9]
            int r7 = r6.f5764k
            r2[r9] = r7
            float r7 = r6.f5756c
            double r7 = (double) r7
            r3[r9] = r7
            r7 = r4[r9]
            float r8 = r6.f5758e
            double r10 = (double) r8
            r8 = 0
            r7[r8] = r10
            float r6 = r6.f5759f
            double r10 = (double) r6
            r6 = 1
            r7[r6] = r10
            int r9 = r9 + 1
            goto L_0x045a
        L_0x0478:
            androidx.constraintlayout.core.motion.utils.b r1 = androidx.constraintlayout.core.motion.utils.b.b(r2, r3, r4)
            r0.f5710r = r1
        L_0x047e:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.J = r1
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.b> r1 = r0.G
            if (r1 == 0) goto L_0x04f3
            java.util.Iterator r1 = r5.iterator()
            r2 = 2143289344(0x7fc00000, float:NaN)
        L_0x048f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x04bb
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            androidx.constraintlayout.core.motion.utils.h r4 = androidx.constraintlayout.core.motion.utils.h.d(r3)
            if (r4 != 0) goto L_0x04a2
            goto L_0x048f
        L_0x04a2:
            boolean r5 = r4.k()
            if (r5 == 0) goto L_0x04b2
            boolean r5 = java.lang.Float.isNaN(r2)
            if (r5 == 0) goto L_0x04b2
            float r2 = r19.H()
        L_0x04b2:
            r4.i(r3)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.h> r5 = r0.J
            r5.put(r3, r4)
            goto L_0x048f
        L_0x04bb:
            java.util.ArrayList<androidx.constraintlayout.core.motion.key.b> r1 = r0.G
            java.util.Iterator r1 = r1.iterator()
        L_0x04c1:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x04d9
            java.lang.Object r3 = r1.next()
            androidx.constraintlayout.core.motion.key.b r3 = (androidx.constraintlayout.core.motion.key.b) r3
            boolean r4 = r3 instanceof androidx.constraintlayout.core.motion.key.d
            if (r4 == 0) goto L_0x04c1
            androidx.constraintlayout.core.motion.key.d r3 = (androidx.constraintlayout.core.motion.key.d) r3
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.h> r4 = r0.J
            r3.u(r4)
            goto L_0x04c1
        L_0x04d9:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.h> r1 = r0.J
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x04e3:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x04f3
            java.lang.Object r3 = r1.next()
            androidx.constraintlayout.core.motion.utils.h r3 = (androidx.constraintlayout.core.motion.utils.h) r3
            r3.j(r2)
            goto L_0x04e3
        L_0x04f3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.b.c0(int, int, float, long):void");
    }

    public boolean d(int i10, String str) {
        if (705 == i10) {
            PrintStream printStream = System.out;
            printStream.println("TYPE_INTERPOLATOR  " + str);
            this.Q = z(-1, str, 0);
        }
        return false;
    }

    public void d0(b bVar) {
        this.f5705m.B(bVar, bVar.f5705m);
        this.f5706n.B(bVar, bVar.f5706n);
    }

    public void e(androidx.constraintlayout.core.motion.key.b bVar) {
        this.G.add(bVar);
    }

    /* access modifiers changed from: package-private */
    public void f(ArrayList<androidx.constraintlayout.core.motion.key.b> arrayList) {
        this.G.addAll(arrayList);
    }

    /* access modifiers changed from: package-private */
    public void g(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f / ((float) (i11 - 1));
        HashMap<String, o> hashMap = this.I;
        if (hashMap != null) {
            o oVar = hashMap.get("translationX");
        }
        HashMap<String, o> hashMap2 = this.I;
        if (hashMap2 != null) {
            o oVar2 = hashMap2.get("translationY");
        }
        HashMap<String, h> hashMap3 = this.J;
        if (hashMap3 != null) {
            h hVar = hashMap3.get("translationX");
        }
        HashMap<String, h> hashMap4 = this.J;
        if (hashMap4 != null) {
            h hVar2 = hashMap4.get("translationY");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            float f11 = ((float) i12) * f10;
            float f12 = this.f5713u;
            float f13 = 0.0f;
            if (f12 != 1.0f) {
                float f14 = this.f5712t;
                if (f11 < f14) {
                    f11 = 0.0f;
                }
                if (f11 > f14 && ((double) f11) < 1.0d) {
                    f11 = Math.min((f11 - f14) * f12, 1.0f);
                }
            }
            double d10 = (double) f11;
            d dVar = this.f5705m.f5754a;
            Iterator<d> it2 = this.E.iterator();
            float f15 = Float.NaN;
            while (it2.hasNext()) {
                d next = it2.next();
                d dVar2 = next.f5754a;
                if (dVar2 != null) {
                    float f16 = next.f5756c;
                    if (f16 < f11) {
                        dVar = dVar2;
                        f13 = f16;
                    } else if (Float.isNaN(f15)) {
                        f15 = next.f5756c;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                float f17 = f15 - f13;
                d10 = (double) ((((float) dVar.a((double) ((f11 - f13) / f17))) * f17) + f13);
            }
            this.f5709q[0].d(d10, this.f5717y);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f5710r;
            if (bVar != null) {
                double[] dArr = this.f5717y;
                if (dArr.length > 0) {
                    bVar.d(d10, dArr);
                }
            }
            this.f5705m.k(this.f5716x, this.f5717y, fArr, i12 * 2);
        }
    }

    /* access modifiers changed from: package-private */
    public int h(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] h10 = this.f5709q[0].h();
        if (iArr != null) {
            Iterator<d> it2 = this.E.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                iArr[i10] = it2.next().f5769p;
                i10++;
            }
        }
        int i11 = 0;
        for (double d10 : h10) {
            this.f5709q[0].d(d10, this.f5717y);
            this.f5705m.k(this.f5716x, this.f5717y, fArr, i11);
            i11 += 2;
        }
        return i11 / 2;
    }

    public int i(float[] fArr, int[] iArr, int[] iArr2) {
        if (fArr == null) {
            return 0;
        }
        double[] h10 = this.f5709q[0].h();
        if (iArr != null) {
            Iterator<d> it2 = this.E.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                iArr[i10] = it2.next().f5769p;
                i10++;
            }
        }
        if (iArr2 != null) {
            Iterator<d> it3 = this.E.iterator();
            int i11 = 0;
            while (it3.hasNext()) {
                iArr2[i11] = (int) (it3.next().f5757d * 100.0f);
                i11++;
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < h10.length; i13++) {
            this.f5709q[0].d(h10[i13], this.f5717y);
            this.f5705m.l(h10[i13], this.f5716x, this.f5717y, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    public void j(float[] fArr, int i10) {
        double d10;
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / ((float) (i11 - 1));
        HashMap<String, o> hashMap = this.I;
        h hVar = null;
        o oVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, o> hashMap2 = this.I;
        o oVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, h> hashMap3 = this.J;
        h hVar2 = hashMap3 == null ? null : hashMap3.get("translationX");
        HashMap<String, h> hashMap4 = this.J;
        if (hashMap4 != null) {
            hVar = hashMap4.get("translationY");
        }
        h hVar3 = hVar;
        int i12 = 0;
        while (i12 < i11) {
            float f12 = ((float) i12) * f11;
            float f13 = this.f5713u;
            float f14 = 0.0f;
            if (f13 != f10) {
                float f15 = this.f5712t;
                if (f12 < f15) {
                    f12 = 0.0f;
                }
                if (f12 > f15 && ((double) f12) < 1.0d) {
                    f12 = Math.min((f12 - f15) * f13, f10);
                }
            }
            float f16 = f12;
            double d11 = (double) f16;
            d dVar = this.f5705m.f5754a;
            Iterator<d> it2 = this.E.iterator();
            float f17 = Float.NaN;
            while (it2.hasNext()) {
                d next = it2.next();
                d dVar2 = next.f5754a;
                double d12 = d11;
                if (dVar2 != null) {
                    float f18 = next.f5756c;
                    if (f18 < f16) {
                        f14 = f18;
                        dVar = dVar2;
                    } else if (Float.isNaN(f17)) {
                        f17 = next.f5756c;
                    }
                }
                d11 = d12;
            }
            double d13 = d11;
            if (dVar != null) {
                if (Float.isNaN(f17)) {
                    f17 = 1.0f;
                }
                float f19 = f17 - f14;
                d10 = (double) ((((float) dVar.a((double) ((f16 - f14) / f19))) * f19) + f14);
            } else {
                d10 = d13;
            }
            this.f5709q[0].d(d10, this.f5717y);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f5710r;
            if (bVar != null) {
                double[] dArr = this.f5717y;
                if (dArr.length > 0) {
                    bVar.d(d10, dArr);
                }
            }
            int i13 = i12 * 2;
            float f20 = f16;
            int i14 = i12;
            this.f5705m.l(d10, this.f5716x, this.f5717y, fArr, i13);
            if (hVar2 != null) {
                fArr[i13] = fArr[i13] + hVar2.a(f20);
            } else if (oVar != null) {
                fArr[i13] = fArr[i13] + oVar.a(f20);
            }
            if (hVar3 != null) {
                int i15 = i13 + 1;
                fArr[i15] = fArr[i15] + hVar3.a(f20);
            } else if (oVar2 != null) {
                int i16 = i13 + 1;
                fArr[i16] = fArr[i16] + oVar2.a(f20);
            }
            i12 = i14 + 1;
            f10 = 1.0f;
        }
    }

    public void k(float f10, float[] fArr, int i10) {
        this.f5709q[0].d((double) n(f10, (float[]) null), this.f5717y);
        this.f5705m.s(this.f5716x, this.f5717y, fArr, i10);
    }

    /* access modifiers changed from: package-private */
    public void l(float[] fArr, int i10) {
        float f10 = 1.0f / ((float) (i10 - 1));
        for (int i11 = 0; i11 < i10; i11++) {
            this.f5709q[0].d((double) n(((float) i11) * f10, (float[]) null), this.f5717y);
            this.f5705m.s(this.f5716x, this.f5717y, fArr, i11 * 8);
        }
    }

    /* access modifiers changed from: package-private */
    public void m(boolean z10) {
    }

    public int o() {
        return this.f5705m.f5765l;
    }

    /* access modifiers changed from: package-private */
    public int p(String str, float[] fArr, int i10) {
        o oVar = this.I.get(str);
        if (oVar == null) {
            return -1;
        }
        for (int i11 = 0; i11 < fArr.length; i11++) {
            fArr[i11] = oVar.a((float) (i11 / (fArr.length - 1)));
        }
        return fArr.length;
    }

    public void q(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f5709q[0].d(d10, dArr);
        this.f5709q[0].g(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f5705m.m(d10, this.f5716x, dArr, fArr, dArr2, fArr2);
    }

    public float r() {
        return this.f5714v;
    }

    public float s() {
        return this.f5715w;
    }

    public boolean setValue(int i10, int i11) {
        if (i10 != 509) {
            return i10 == 704;
        }
        X(i11);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void t(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float n10 = n(f10, this.F);
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f5709q;
        int i10 = 0;
        if (bVarArr != null) {
            double d10 = (double) n10;
            bVarArr[0].g(d10, this.f5718z);
            this.f5709q[0].d(d10, this.f5717y);
            float f13 = this.F[0];
            while (true) {
                dArr = this.f5718z;
                if (i10 >= dArr.length) {
                    break;
                }
                dArr[i10] = dArr[i10] * ((double) f13);
                i10++;
            }
            androidx.constraintlayout.core.motion.utils.b bVar = this.f5710r;
            if (bVar != null) {
                double[] dArr2 = this.f5717y;
                if (dArr2.length > 0) {
                    bVar.d(d10, dArr2);
                    this.f5710r.g(d10, this.f5718z);
                    this.f5705m.z(f11, f12, fArr, this.f5716x, this.f5718z, this.f5717y);
                    return;
                }
                return;
            }
            this.f5705m.z(f11, f12, fArr, this.f5716x, dArr, this.f5717y);
            return;
        }
        d dVar = this.f5706n;
        float f14 = dVar.f5758e;
        d dVar2 = this.f5705m;
        float f15 = f14 - dVar2.f5758e;
        float f16 = dVar.f5759f - dVar2.f5759f;
        float f17 = (dVar.f5760g - dVar2.f5760g) + f15;
        float f18 = (dVar.f5761h - dVar2.f5761h) + f16;
        fArr[0] = (f15 * (1.0f - f11)) + (f17 * f11);
        fArr[1] = (f16 * (1.0f - f12)) + (f18 * f12);
    }

    public String toString() {
        return " start: x: " + this.f5705m.f5758e + " y: " + this.f5705m.f5759f + " end: x: " + this.f5706n.f5758e + " y: " + this.f5706n.f5759f;
    }

    public int u() {
        int i10 = this.f5705m.f5755b;
        Iterator<d> it2 = this.E.iterator();
        while (it2.hasNext()) {
            i10 = Math.max(i10, it2.next().f5755b);
        }
        return Math.max(i10, this.f5706n.f5755b);
    }

    public float v() {
        return this.f5706n.f5761h;
    }

    public float w() {
        return this.f5706n.f5760g;
    }

    public float x() {
        return this.f5706n.f5758e;
    }

    public float y() {
        return this.f5706n.f5759f;
    }
}
