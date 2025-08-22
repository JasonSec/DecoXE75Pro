package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.d;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.c;
import java.util.Arrays;
import java.util.LinkedHashMap;

class r implements Comparable<r> {
    static final int A = 4;
    static final int B = 5;
    static final int C = 1;
    static final int D = 0;
    static final int E = 2;
    static String[] F = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: t  reason: collision with root package name */
    public static final String f7229t = "MotionPaths";

    /* renamed from: u  reason: collision with root package name */
    public static final boolean f7230u = false;

    /* renamed from: v  reason: collision with root package name */
    public static final boolean f7231v = false;

    /* renamed from: w  reason: collision with root package name */
    static final int f7232w = 0;

    /* renamed from: x  reason: collision with root package name */
    static final int f7233x = 1;

    /* renamed from: y  reason: collision with root package name */
    static final int f7234y = 2;

    /* renamed from: z  reason: collision with root package name */
    static final int f7235z = 3;

    /* renamed from: a  reason: collision with root package name */
    d f7236a;

    /* renamed from: b  reason: collision with root package name */
    int f7237b = 0;

    /* renamed from: c  reason: collision with root package name */
    float f7238c;

    /* renamed from: d  reason: collision with root package name */
    float f7239d;

    /* renamed from: e  reason: collision with root package name */
    float f7240e;

    /* renamed from: f  reason: collision with root package name */
    float f7241f;

    /* renamed from: g  reason: collision with root package name */
    float f7242g;

    /* renamed from: h  reason: collision with root package name */
    float f7243h;

    /* renamed from: i  reason: collision with root package name */
    float f7244i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    float f7245j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    int f7246k;

    /* renamed from: l  reason: collision with root package name */
    int f7247l;

    /* renamed from: m  reason: collision with root package name */
    float f7248m;

    /* renamed from: n  reason: collision with root package name */
    o f7249n;

    /* renamed from: o  reason: collision with root package name */
    LinkedHashMap<String, ConstraintAttribute> f7250o;

    /* renamed from: p  reason: collision with root package name */
    int f7251p;

    /* renamed from: q  reason: collision with root package name */
    int f7252q;

    /* renamed from: r  reason: collision with root package name */
    double[] f7253r;

    /* renamed from: s  reason: collision with root package name */
    double[] f7254s;

    public r() {
        int i10 = f.f7006f;
        this.f7246k = i10;
        this.f7247l = i10;
        this.f7248m = Float.NaN;
        this.f7249n = null;
        this.f7250o = new LinkedHashMap<>();
        this.f7251p = 0;
        this.f7253r = new double[18];
        this.f7254s = new double[18];
    }

    public r(int i10, int i11, j jVar, r rVar, r rVar2) {
        int i12 = f.f7006f;
        this.f7246k = i12;
        this.f7247l = i12;
        this.f7248m = Float.NaN;
        this.f7249n = null;
        this.f7250o = new LinkedHashMap<>();
        this.f7251p = 0;
        this.f7253r = new double[18];
        this.f7254s = new double[18];
        if (rVar.f7247l != f.f7006f) {
            w(i10, i11, jVar, rVar, rVar2);
            return;
        }
        int i13 = jVar.O;
        if (i13 == 1) {
            v(jVar, rVar, rVar2);
        } else if (i13 != 2) {
            u(jVar, rVar, rVar2);
        } else {
            x(i10, i11, jVar, rVar, rVar2);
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
    public void A(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        boolean z11;
        boolean z12;
        float f12;
        View view2 = view;
        int[] iArr2 = iArr;
        double[] dArr4 = dArr2;
        float f13 = this.f7240e;
        float f14 = this.f7241f;
        float f15 = this.f7242g;
        float f16 = this.f7243h;
        if (iArr2.length != 0 && this.f7253r.length <= iArr2[iArr2.length - 1]) {
            int i10 = iArr2[iArr2.length - 1] + 1;
            this.f7253r = new double[i10];
            this.f7254s = new double[i10];
        }
        Arrays.fill(this.f7253r, Double.NaN);
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            double[] dArr5 = this.f7253r;
            int i12 = iArr2[i11];
            dArr5[i12] = dArr[i11];
            this.f7254s[i12] = dArr4[i11];
        }
        float f17 = Float.NaN;
        int i13 = 0;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        while (true) {
            double[] dArr6 = this.f7253r;
            if (i13 >= dArr6.length) {
                break;
            }
            double d10 = 0.0d;
            if (!Double.isNaN(dArr6[i13]) || !(dArr3 == null || dArr3[i13] == 0.0d)) {
                if (dArr3 != null) {
                    d10 = dArr3[i13];
                }
                if (!Double.isNaN(this.f7253r[i13])) {
                    d10 = this.f7253r[i13] + d10;
                }
                f12 = f17;
                float f22 = (float) d10;
                float f23 = (float) this.f7254s[i13];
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
        o oVar = this.f7249n;
        if (oVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            oVar.m((double) f10, fArr, fArr2);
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
                z12 = false;
                dArr8[0] = (double) sin2;
                z11 = true;
                dArr8[1] = (double) cos2;
            } else {
                z12 = false;
                z11 = true;
            }
            if (!Float.isNaN(f24)) {
                view2.setRotation((float) (((double) f24) + Math.toDegrees(Math.atan2((double) cos2, (double) sin2))));
            }
            f13 = f30;
            f14 = cos;
        } else {
            float f31 = f24;
            f11 = f16;
            z12 = false;
            z11 = true;
            if (!Float.isNaN(f31)) {
                view2.setRotation((float) (((double) 0.0f) + ((double) f31) + Math.toDegrees(Math.atan2((double) (f19 + (f21 / 2.0f)), (double) (f18 + (f20 / 2.0f))))));
            }
        }
        if (view2 instanceof e) {
            ((e) view2).a(f13, f14, f15 + f13, f14 + f11);
            return;
        }
        float f32 = f13 + 0.5f;
        int i14 = (int) f32;
        float f33 = f14 + 0.5f;
        int i15 = (int) f33;
        int i16 = (int) (f32 + f15);
        int i17 = (int) (f33 + f11);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (!(i18 == view.getMeasuredWidth() && i19 == view.getMeasuredHeight())) {
            z12 = z11;
        }
        if (z12 || z10) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view2.layout(i14, i15, i16, i17);
    }

    public void B(o oVar, r rVar) {
        double d10 = (double) (((this.f7240e + (this.f7242g / 2.0f)) - rVar.f7240e) - (rVar.f7242g / 2.0f));
        double d11 = (double) (((this.f7241f + (this.f7243h / 2.0f)) - rVar.f7241f) - (rVar.f7243h / 2.0f));
        this.f7249n = oVar;
        this.f7240e = (float) Math.hypot(d11, d10);
        this.f7241f = (float) (Float.isNaN(this.f7248m) ? Math.atan2(d11, d10) + 1.5707963267948966d : Math.toRadians((double) this.f7248m));
    }

    public void a(c.a aVar) {
        this.f7236a = d.c(aVar.f7809d.f7923d);
        c.C0052c cVar = aVar.f7809d;
        this.f7246k = cVar.f7924e;
        this.f7247l = cVar.f7921b;
        this.f7244i = cVar.f7928i;
        this.f7237b = cVar.f7925f;
        this.f7252q = cVar.f7922c;
        this.f7245j = aVar.f7808c.f7938e;
        this.f7248m = aVar.f7810e.D;
        for (String next : aVar.f7812g.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f7812g.get(next);
            if (constraintAttribute != null && constraintAttribute.n()) {
                this.f7250o.put(next, constraintAttribute);
            }
        }
    }

    /* renamed from: c */
    public int compareTo(@NonNull r rVar) {
        return Float.compare(this.f7239d, rVar.f7239d);
    }

    public void e(o oVar) {
        oVar.A((double) this.f7245j);
    }

    /* access modifiers changed from: package-private */
    public void h(r rVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean g10 = g(this.f7240e, rVar.f7240e);
        boolean g11 = g(this.f7241f, rVar.f7241f);
        zArr[0] = zArr[0] | g(this.f7239d, rVar.f7239d);
        boolean z11 = g10 | g11 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | g(this.f7242g, rVar.f7242g);
        zArr[4] = g(this.f7243h, rVar.f7243h) | zArr[4];
    }

    /* access modifiers changed from: package-private */
    public void j(double[] dArr, int[] iArr) {
        float[] fArr = {this.f7239d, this.f7240e, this.f7241f, this.f7242g, this.f7243h, this.f7244i};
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
        float f10 = this.f7242g;
        float f11 = this.f7243h;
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
        float f10 = this.f7240e;
        float f11 = this.f7241f;
        float f12 = this.f7242g;
        float f13 = this.f7243h;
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
        o oVar = this.f7249n;
        if (oVar != null) {
            float[] fArr2 = new float[2];
            oVar.m(d10, fArr2, new float[2]);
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
        float f11 = this.f7240e;
        float f12 = this.f7241f;
        float f13 = this.f7242g;
        float f14 = this.f7243h;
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
        o oVar = this.f7249n;
        if (oVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            oVar.m(d10, fArr3, fArr4);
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
        float f10 = this.f7240e;
        float f11 = this.f7241f;
        float f12 = this.f7242g;
        float f13 = this.f7243h;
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
        o oVar = this.f7249n;
        if (oVar != null) {
            float[] fArr2 = new float[2];
            oVar.m(d10, fArr2, new float[2]);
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
        ConstraintAttribute constraintAttribute = this.f7250o.get(str);
        int i11 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.p() == 1) {
            dArr[i10] = (double) constraintAttribute.k();
            return 1;
        }
        int p10 = constraintAttribute.p();
        float[] fArr = new float[p10];
        constraintAttribute.l(fArr);
        while (i11 < p10) {
            dArr[i10] = (double) fArr[i11];
            i11++;
            i10++;
        }
        return p10;
    }

    /* access modifiers changed from: package-private */
    public int r(String str) {
        ConstraintAttribute constraintAttribute = this.f7250o.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.p();
    }

    /* access modifiers changed from: package-private */
    public void s(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f7240e;
        float f11 = this.f7241f;
        float f12 = this.f7242g;
        float f13 = this.f7243h;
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
        o oVar = this.f7249n;
        if (oVar != null) {
            float n10 = oVar.n();
            double d10 = (double) f10;
            double d11 = (double) f11;
            f11 = (float) ((((double) this.f7249n.o()) - (d10 * Math.cos(d11))) - ((double) (f13 / 2.0f)));
            f10 = (float) ((((double) n10) + (Math.sin(d11) * d10)) - ((double) (f12 / 2.0f)));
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
        return this.f7250o.containsKey(str);
    }

    /* access modifiers changed from: package-private */
    public void u(j jVar, r rVar, r rVar2) {
        j jVar2 = jVar;
        r rVar3 = rVar;
        r rVar4 = rVar2;
        float f10 = ((float) jVar2.f7027a) / 100.0f;
        this.f7238c = f10;
        this.f7237b = jVar2.H;
        float f11 = Float.isNaN(jVar2.I) ? f10 : jVar2.I;
        float f12 = Float.isNaN(jVar2.J) ? f10 : jVar2.J;
        float f13 = rVar4.f7242g;
        float f14 = rVar3.f7242g;
        float f15 = rVar4.f7243h;
        float f16 = rVar3.f7243h;
        this.f7239d = this.f7238c;
        float f17 = rVar3.f7240e;
        float f18 = rVar3.f7241f;
        float f19 = (rVar4.f7240e + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f20 = (rVar4.f7241f + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f21 = (f13 - f14) * f11;
        float f22 = f21 / 2.0f;
        this.f7240e = (float) ((int) ((f17 + (f19 * f10)) - f22));
        float f23 = (f15 - f16) * f12;
        float f24 = f23 / 2.0f;
        this.f7241f = (float) ((int) ((f18 + (f20 * f10)) - f24));
        this.f7242g = (float) ((int) (f14 + f21));
        this.f7243h = (float) ((int) (f16 + f23));
        j jVar3 = jVar;
        float f25 = Float.isNaN(jVar3.K) ? f10 : jVar3.K;
        float f26 = 0.0f;
        float f27 = Float.isNaN(jVar3.N) ? 0.0f : jVar3.N;
        if (!Float.isNaN(jVar3.L)) {
            f10 = jVar3.L;
        }
        if (!Float.isNaN(jVar3.M)) {
            f26 = jVar3.M;
        }
        this.f7251p = 0;
        r rVar5 = rVar;
        this.f7240e = (float) ((int) (((rVar5.f7240e + (f25 * f19)) + (f26 * f20)) - f22));
        this.f7241f = (float) ((int) (((rVar5.f7241f + (f19 * f27)) + (f20 * f10)) - f24));
        this.f7236a = d.c(jVar3.F);
        this.f7246k = jVar3.G;
    }

    /* access modifiers changed from: package-private */
    public void v(j jVar, r rVar, r rVar2) {
        j jVar2 = jVar;
        r rVar3 = rVar;
        r rVar4 = rVar2;
        float f10 = ((float) jVar2.f7027a) / 100.0f;
        this.f7238c = f10;
        this.f7237b = jVar2.H;
        float f11 = Float.isNaN(jVar2.I) ? f10 : jVar2.I;
        float f12 = Float.isNaN(jVar2.J) ? f10 : jVar2.J;
        float f13 = rVar4.f7242g - rVar3.f7242g;
        float f14 = rVar4.f7243h - rVar3.f7243h;
        this.f7239d = this.f7238c;
        if (!Float.isNaN(jVar2.K)) {
            f10 = jVar2.K;
        }
        float f15 = rVar3.f7240e;
        float f16 = rVar3.f7242g;
        float f17 = rVar3.f7241f;
        float f18 = rVar3.f7243h;
        float f19 = (rVar4.f7240e + (rVar4.f7242g / 2.0f)) - ((f16 / 2.0f) + f15);
        float f20 = (rVar4.f7241f + (rVar4.f7243h / 2.0f)) - ((f18 / 2.0f) + f17);
        float f21 = f19 * f10;
        float f22 = f13 * f11;
        float f23 = f22 / 2.0f;
        this.f7240e = (float) ((int) ((f15 + f21) - f23));
        float f24 = f10 * f20;
        float f25 = f14 * f12;
        float f26 = f25 / 2.0f;
        this.f7241f = (float) ((int) ((f17 + f24) - f26));
        this.f7242g = (float) ((int) (f16 + f22));
        this.f7243h = (float) ((int) (f18 + f25));
        j jVar3 = jVar;
        float f27 = Float.isNaN(jVar3.L) ? 0.0f : jVar3.L;
        float f28 = (-f20) * f27;
        float f29 = f19 * f27;
        this.f7251p = 1;
        r rVar5 = rVar;
        this.f7240e = ((float) ((int) ((rVar5.f7240e + f21) - f23))) + f28;
        this.f7241f = ((float) ((int) ((rVar5.f7241f + f24) - f26))) + f29;
        this.f7247l = this.f7247l;
        this.f7236a = d.c(jVar3.F);
        this.f7246k = jVar3.G;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0065, code lost:
        if (java.lang.Float.isNaN(r9.L) != false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b4, code lost:
        if (java.lang.Float.isNaN(r9.L) != false) goto L_0x006a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w(int r7, int r8, androidx.constraintlayout.motion.widget.j r9, androidx.constraintlayout.motion.widget.r r10, androidx.constraintlayout.motion.widget.r r11) {
        /*
            r6 = this;
            int r7 = r9.f7027a
            float r7 = (float) r7
            r8 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 / r8
            r6.f7238c = r7
            int r8 = r9.H
            r6.f7237b = r8
            int r8 = r9.O
            r6.f7251p = r8
            float r8 = r9.I
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x001a
            r8 = r7
            goto L_0x001c
        L_0x001a:
            float r8 = r9.I
        L_0x001c:
            float r0 = r9.J
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0026
            r0 = r7
            goto L_0x0028
        L_0x0026:
            float r0 = r9.J
        L_0x0028:
            float r1 = r11.f7242g
            float r2 = r10.f7242g
            float r1 = r1 - r2
            float r3 = r11.f7243h
            float r4 = r10.f7243h
            float r3 = r3 - r4
            float r5 = r6.f7238c
            r6.f7239d = r5
            float r1 = r1 * r8
            float r2 = r2 + r1
            int r1 = (int) r2
            float r1 = (float) r1
            r6.f7242g = r1
            float r3 = r3 * r0
            float r4 = r4 + r3
            int r1 = (int) r4
            float r1 = (float) r1
            r6.f7243h = r1
            int r1 = r9.O
            r2 = 1
            if (r1 == r2) goto L_0x0099
            r2 = 2
            if (r1 == r2) goto L_0x0074
            float r8 = r9.K
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0054
            r8 = r7
            goto L_0x0056
        L_0x0054:
            float r8 = r9.K
        L_0x0056:
            float r0 = r11.f7240e
            float r1 = r10.f7240e
            float r0 = r0 - r1
            float r8 = r8 * r0
            float r8 = r8 + r1
            r6.f7240e = r8
            float r8 = r9.L
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            float r7 = r9.L
        L_0x006a:
            float r8 = r11.f7241f
            float r11 = r10.f7241f
            float r8 = r8 - r11
            float r7 = r7 * r8
            float r7 = r7 + r11
        L_0x0071:
            r6.f7241f = r7
            goto L_0x00b7
        L_0x0074:
            float r1 = r9.K
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0084
            float r8 = r11.f7240e
            float r0 = r10.f7240e
            float r8 = r8 - r0
            float r8 = r8 * r7
            float r8 = r8 + r0
            goto L_0x008b
        L_0x0084:
            float r1 = r9.K
            float r8 = java.lang.Math.min(r0, r8)
            float r8 = r8 * r1
        L_0x008b:
            r6.f7240e = r8
            float r8 = r9.L
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0096
            goto L_0x006a
        L_0x0096:
            float r7 = r9.L
            goto L_0x0071
        L_0x0099:
            float r8 = r9.K
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x00a3
            r8 = r7
            goto L_0x00a5
        L_0x00a3:
            float r8 = r9.K
        L_0x00a5:
            float r0 = r11.f7240e
            float r1 = r10.f7240e
            float r0 = r0 - r1
            float r8 = r8 * r0
            float r8 = r8 + r1
            r6.f7240e = r8
            float r8 = r9.L
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L_0x0068
            goto L_0x006a
        L_0x00b7:
            int r7 = r10.f7247l
            r6.f7247l = r7
            java.lang.String r7 = r9.F
            androidx.constraintlayout.core.motion.utils.d r7 = androidx.constraintlayout.core.motion.utils.d.c(r7)
            r6.f7236a = r7
            int r7 = r9.G
            r6.f7246k = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.r.w(int, int, androidx.constraintlayout.motion.widget.j, androidx.constraintlayout.motion.widget.r, androidx.constraintlayout.motion.widget.r):void");
    }

    /* access modifiers changed from: package-private */
    public void x(int i10, int i11, j jVar, r rVar, r rVar2) {
        j jVar2 = jVar;
        r rVar3 = rVar;
        r rVar4 = rVar2;
        float f10 = ((float) jVar2.f7027a) / 100.0f;
        this.f7238c = f10;
        this.f7237b = jVar2.H;
        float f11 = Float.isNaN(jVar2.I) ? f10 : jVar2.I;
        float f12 = Float.isNaN(jVar2.J) ? f10 : jVar2.J;
        float f13 = rVar4.f7242g;
        float f14 = rVar3.f7242g;
        float f15 = rVar4.f7243h;
        float f16 = rVar3.f7243h;
        this.f7239d = this.f7238c;
        float f17 = rVar3.f7240e;
        float f18 = rVar3.f7241f;
        float f19 = rVar4.f7240e + (f13 / 2.0f);
        float f20 = rVar4.f7241f + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.f7240e = (float) ((int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f)));
        float f22 = (f15 - f16) * f12;
        this.f7241f = (float) ((int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f)));
        this.f7242g = (float) ((int) (f14 + f21));
        this.f7243h = (float) ((int) (f16 + f22));
        this.f7251p = 2;
        j jVar3 = jVar;
        if (!Float.isNaN(jVar3.K)) {
            this.f7240e = (float) ((int) (jVar3.K * ((float) ((int) (((float) i10) - this.f7242g)))));
        }
        if (!Float.isNaN(jVar3.L)) {
            this.f7241f = (float) ((int) (jVar3.L * ((float) ((int) (((float) i11) - this.f7243h)))));
        }
        this.f7247l = this.f7247l;
        this.f7236a = d.c(jVar3.F);
        this.f7246k = jVar3.G;
    }

    /* access modifiers changed from: package-private */
    public void y(float f10, float f11, float f12, float f13) {
        this.f7240e = f10;
        this.f7241f = f11;
        this.f7242g = f12;
        this.f7243h = f13;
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
