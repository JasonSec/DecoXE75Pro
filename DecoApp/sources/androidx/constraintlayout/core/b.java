package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.e;
import java.util.ArrayList;

public class b implements e.a {

    /* renamed from: g  reason: collision with root package name */
    private static final boolean f5566g = false;

    /* renamed from: h  reason: collision with root package name */
    private static final boolean f5567h = false;

    /* renamed from: a  reason: collision with root package name */
    SolverVariable f5568a = null;

    /* renamed from: b  reason: collision with root package name */
    float f5569b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    boolean f5570c = false;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<SolverVariable> f5571d = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public a f5572e;

    /* renamed from: f  reason: collision with root package name */
    boolean f5573f = false;

    public interface a {
        void a();

        void clear();

        int d();

        int e(SolverVariable solverVariable);

        boolean f(SolverVariable solverVariable);

        SolverVariable g(int i10);

        void h(SolverVariable solverVariable, float f10, boolean z10);

        float i(SolverVariable solverVariable, boolean z10);

        int j();

        void k();

        float l(b bVar, boolean z10);

        void m(SolverVariable solverVariable, float f10);

        float n(int i10);

        float o(SolverVariable solverVariable);

        void p(float f10);
    }

    public b() {
    }

    public b(c cVar) {
        this.f5572e = new a(this, cVar);
    }

    private SolverVariable B(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int d10 = this.f5572e.d();
        SolverVariable solverVariable2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < d10; i10++) {
            float n10 = this.f5572e.n(i10);
            if (n10 < 0.0f) {
                SolverVariable g10 = this.f5572e.g(i10);
                if ((zArr == null || !zArr[g10.f5535c]) && g10 != solverVariable && (((type = g10.f5542j) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && n10 < f10)) {
                    f10 = n10;
                    solverVariable2 = g10;
                }
            }
        }
        return solverVariable2;
    }

    private boolean z(SolverVariable solverVariable, e eVar) {
        return solverVariable.f5545m <= 1;
    }

    public SolverVariable A(SolverVariable solverVariable) {
        return B((boolean[]) null, solverVariable);
    }

    /* access modifiers changed from: package-private */
    public void C(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f5568a;
        if (solverVariable2 != null) {
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5568a.f5536d = -1;
            this.f5568a = null;
        }
        float i10 = this.f5572e.i(solverVariable, true) * -1.0f;
        this.f5568a = solverVariable;
        if (i10 != 1.0f) {
            this.f5569b /= i10;
            this.f5572e.p(i10);
        }
    }

    public void D() {
        this.f5568a = null;
        this.f5572e.clear();
        this.f5569b = 0.0f;
        this.f5573f = false;
    }

    /* access modifiers changed from: package-private */
    public int E() {
        return (this.f5568a != null ? 4 : 0) + 4 + 4 + this.f5572e.j();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String F() {
        /*
            r10 = this;
            androidx.constraintlayout.core.SolverVariable r0 = r10.f5568a
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0014
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "0"
            r0.append(r1)
            goto L_0x0021
        L_0x0014:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            androidx.constraintlayout.core.SolverVariable r1 = r10.f5568a
            r0.append(r1)
        L_0x0021:
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " = "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r1 = r10.f5569b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0052
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.f5569b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = r4
            goto L_0x0053
        L_0x0052:
            r1 = r3
        L_0x0053:
            androidx.constraintlayout.core.b$a r5 = r10.f5572e
            int r5 = r5.d()
        L_0x0059:
            if (r3 >= r5) goto L_0x00d1
            androidx.constraintlayout.core.b$a r6 = r10.f5572e
            androidx.constraintlayout.core.SolverVariable r6 = r6.g(r3)
            if (r6 != 0) goto L_0x0064
            goto L_0x00ce
        L_0x0064:
            androidx.constraintlayout.core.b$a r7 = r10.f5572e
            float r7 = r7.n(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L_0x006f
            goto L_0x00ce
        L_0x006f:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0086
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x00aa
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "- "
            goto L_0x00a2
        L_0x0086:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            if (r8 <= 0) goto L_0x009a
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " + "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L_0x00aa
        L_0x009a:
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " - "
        L_0x00a2:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r7 = r7 * r9
        L_0x00aa:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x00b6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto L_0x00c3
        L_0x00b6:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
        L_0x00c3:
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            r1 = r4
        L_0x00ce:
            int r3 = r3 + 1
            goto L_0x0059
        L_0x00d1:
            if (r1 != 0) goto L_0x00e4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "0.0"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L_0x00e4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.F():java.lang.String");
    }

    public void G(e eVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable != null && solverVariable.f5546n) {
            float o10 = this.f5572e.o(solverVariable);
            this.f5569b += solverVariable.f5548p * o10;
            this.f5572e.i(solverVariable, z10);
            if (z10) {
                solverVariable.j(this);
            }
            this.f5572e.h(eVar.f5600n.f5577d[solverVariable.f5547o], o10, z10);
            if (e.f5584x && this.f5572e.d() == 0) {
                this.f5573f = true;
                eVar.f5587a = true;
            }
        }
    }

    public void a(e eVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable != null && solverVariable.f5539g) {
            this.f5569b += solverVariable.f5538f * this.f5572e.o(solverVariable);
            this.f5572e.i(solverVariable, z10);
            if (z10) {
                solverVariable.j(this);
            }
            if (e.f5584x && this.f5572e.d() == 0) {
                this.f5573f = true;
                eVar.f5587a = true;
            }
        }
    }

    public void b(e eVar) {
        if (eVar.f5593g.length != 0) {
            boolean z10 = false;
            while (!z10) {
                int d10 = this.f5572e.d();
                for (int i10 = 0; i10 < d10; i10++) {
                    SolverVariable g10 = this.f5572e.g(i10);
                    if (g10.f5536d != -1 || g10.f5539g || g10.f5546n) {
                        this.f5571d.add(g10);
                    }
                }
                int size = this.f5571d.size();
                if (size > 0) {
                    for (int i11 = 0; i11 < size; i11++) {
                        SolverVariable solverVariable = this.f5571d.get(i11);
                        if (solverVariable.f5539g) {
                            a(eVar, solverVariable, true);
                        } else if (solverVariable.f5546n) {
                            G(eVar, solverVariable, true);
                        } else {
                            c(eVar, eVar.f5593g[solverVariable.f5536d], true);
                        }
                    }
                    this.f5571d.clear();
                } else {
                    z10 = true;
                }
            }
            if (e.f5584x && this.f5568a != null && this.f5572e.d() == 0) {
                this.f5573f = true;
                eVar.f5587a = true;
            }
        }
    }

    public void c(e eVar, b bVar, boolean z10) {
        this.f5569b += bVar.f5569b * this.f5572e.l(bVar, z10);
        if (z10) {
            bVar.f5568a.j(this);
        }
        if (e.f5584x && this.f5568a != null && this.f5572e.d() == 0) {
            this.f5573f = true;
            eVar.f5587a = true;
        }
    }

    public void clear() {
        this.f5572e.clear();
        this.f5568a = null;
        this.f5569b = 0.0f;
    }

    public void d(e.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f5568a = null;
            this.f5572e.clear();
            for (int i10 = 0; i10 < bVar.f5572e.d(); i10++) {
                this.f5572e.h(bVar.f5572e.g(i10), bVar.f5572e.n(i10), true);
            }
        }
    }

    public SolverVariable e(e eVar, boolean[] zArr) {
        return B(zArr, (SolverVariable) null);
    }

    public void f(SolverVariable solverVariable) {
        int i10 = solverVariable.f5537e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f5572e.m(solverVariable, f10);
    }

    public b g(e eVar, int i10) {
        this.f5572e.m(eVar.s(i10, "ep"), 1.0f);
        this.f5572e.m(eVar.s(i10, "em"), -1.0f);
        return this;
    }

    public SolverVariable getKey() {
        return this.f5568a;
    }

    /* access modifiers changed from: package-private */
    public b h(SolverVariable solverVariable, int i10) {
        this.f5572e.m(solverVariable, (float) i10);
        return this;
    }

    /* access modifiers changed from: package-private */
    public boolean i(e eVar) {
        boolean z10;
        SolverVariable j10 = j(eVar);
        if (j10 == null) {
            z10 = true;
        } else {
            C(j10);
            z10 = false;
        }
        if (this.f5572e.d() == 0) {
            this.f5573f = true;
        }
        return z10;
    }

    public boolean isEmpty() {
        return this.f5568a == null && this.f5569b == 0.0f && this.f5572e.d() == 0;
    }

    /* access modifiers changed from: package-private */
    public SolverVariable j(e eVar) {
        int d10 = this.f5572e.d();
        SolverVariable solverVariable = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        SolverVariable solverVariable2 = null;
        for (int i10 = 0; i10 < d10; i10++) {
            float n10 = this.f5572e.n(i10);
            SolverVariable g10 = this.f5572e.g(i10);
            if (g10.f5542j == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f10 > n10) {
                    z10 = z(g10, eVar);
                    f10 = n10;
                    solverVariable = g10;
                } else if (!z10 && z(g10, eVar)) {
                    f10 = n10;
                    solverVariable = g10;
                    z10 = true;
                }
            } else if (solverVariable == null && n10 < 0.0f) {
                if (solverVariable2 == null || f11 > n10) {
                    z11 = z(g10, eVar);
                    f11 = n10;
                    solverVariable2 = g10;
                } else if (!z11 && z(g10, eVar)) {
                    f11 = n10;
                    solverVariable2 = g10;
                    z11 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    /* access modifiers changed from: package-private */
    public b k(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11) {
        float f11;
        int i12;
        if (solverVariable2 == solverVariable3) {
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable4, 1.0f);
            this.f5572e.m(solverVariable2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5572e.m(solverVariable3, -1.0f);
            this.f5572e.m(solverVariable4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                i12 = (-i10) + i11;
            }
            return this;
        }
        if (f10 <= 0.0f) {
            this.f5572e.m(solverVariable, -1.0f);
            this.f5572e.m(solverVariable2, 1.0f);
            f11 = (float) i10;
        } else if (f10 >= 1.0f) {
            this.f5572e.m(solverVariable4, -1.0f);
            this.f5572e.m(solverVariable3, 1.0f);
            i12 = -i11;
        } else {
            float f12 = 1.0f - f10;
            this.f5572e.m(solverVariable, f12 * 1.0f);
            this.f5572e.m(solverVariable2, f12 * -1.0f);
            this.f5572e.m(solverVariable3, -1.0f * f10);
            this.f5572e.m(solverVariable4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                f11 = (((float) (-i10)) * f12) + (((float) i11) * f10);
            }
            return this;
        }
        this.f5569b = f11;
        return this;
        f11 = (float) i12;
        this.f5569b = f11;
        return this;
    }

    /* access modifiers changed from: package-private */
    public b l(SolverVariable solverVariable, int i10) {
        this.f5568a = solverVariable;
        float f10 = (float) i10;
        solverVariable.f5538f = f10;
        this.f5569b = f10;
        this.f5573f = true;
        return this;
    }

    /* access modifiers changed from: package-private */
    public b m(SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        this.f5572e.m(solverVariable, -1.0f);
        this.f5572e.m(solverVariable2, f10);
        return this;
    }

    public b n(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.f5572e.m(solverVariable, -1.0f);
        this.f5572e.m(solverVariable2, 1.0f);
        this.f5572e.m(solverVariable3, f10);
        this.f5572e.m(solverVariable4, -f10);
        return this;
    }

    public b o(float f10, float f11, float f12, SolverVariable solverVariable, int i10, SolverVariable solverVariable2, int i11, SolverVariable solverVariable3, int i12, SolverVariable solverVariable4, int i13) {
        if (f11 == 0.0f || f10 == f12) {
            this.f5569b = (float) (((-i10) - i11) + i12 + i13);
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5572e.m(solverVariable4, 1.0f);
            this.f5572e.m(solverVariable3, -1.0f);
        } else {
            float f13 = (f10 / f11) / (f12 / f11);
            this.f5569b = ((float) ((-i10) - i11)) + (((float) i12) * f13) + (((float) i13) * f13);
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5572e.m(solverVariable4, f13);
            this.f5572e.m(solverVariable3, -f13);
        }
        return this;
    }

    public b p(float f10, float f11, float f12, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f5569b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5572e.m(solverVariable4, 1.0f);
            this.f5572e.m(solverVariable3, -1.0f);
        } else if (f10 == 0.0f) {
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
        } else if (f12 == 0.0f) {
            this.f5572e.m(solverVariable3, 1.0f);
            this.f5572e.m(solverVariable4, -1.0f);
        } else {
            float f13 = (f10 / f11) / (f12 / f11);
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5572e.m(solverVariable4, f13);
            this.f5572e.m(solverVariable3, -f13);
        }
        return this;
    }

    public b q(SolverVariable solverVariable, int i10) {
        a aVar;
        float f10;
        if (i10 < 0) {
            this.f5569b = (float) (i10 * -1);
            aVar = this.f5572e;
            f10 = 1.0f;
        } else {
            this.f5569b = (float) i10;
            aVar = this.f5572e;
            f10 = -1.0f;
        }
        aVar.m(solverVariable, f10);
        return this;
    }

    public b r(SolverVariable solverVariable, SolverVariable solverVariable2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f5569b = (float) i10;
        }
        if (!z10) {
            this.f5572e.m(solverVariable, -1.0f);
            this.f5572e.m(solverVariable2, 1.0f);
        } else {
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
        }
        return this;
    }

    public b s(SolverVariable solverVariable, int i10, SolverVariable solverVariable2) {
        this.f5569b = (float) i10;
        this.f5572e.m(solverVariable, -1.0f);
        return this;
    }

    public b t(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f5569b = (float) i10;
        }
        if (!z10) {
            this.f5572e.m(solverVariable, -1.0f);
            this.f5572e.m(solverVariable2, 1.0f);
            this.f5572e.m(solverVariable3, 1.0f);
        } else {
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5572e.m(solverVariable3, -1.0f);
        }
        return this;
    }

    public String toString() {
        return F();
    }

    public b u(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f5569b = (float) i10;
        }
        if (!z10) {
            this.f5572e.m(solverVariable, -1.0f);
            this.f5572e.m(solverVariable2, 1.0f);
            this.f5572e.m(solverVariable3, -1.0f);
        } else {
            this.f5572e.m(solverVariable, 1.0f);
            this.f5572e.m(solverVariable2, -1.0f);
            this.f5572e.m(solverVariable3, 1.0f);
        }
        return this;
    }

    public b v(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.f5572e.m(solverVariable3, 0.5f);
        this.f5572e.m(solverVariable4, 0.5f);
        this.f5572e.m(solverVariable, -0.5f);
        this.f5572e.m(solverVariable2, -0.5f);
        this.f5569b = -f10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void w() {
        float f10 = this.f5569b;
        if (f10 < 0.0f) {
            this.f5569b = f10 * -1.0f;
            this.f5572e.a();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        SolverVariable solverVariable = this.f5568a;
        return solverVariable != null && (solverVariable.f5542j == SolverVariable.Type.UNRESTRICTED || this.f5569b >= 0.0f);
    }

    /* access modifiers changed from: package-private */
    public boolean y(SolverVariable solverVariable) {
        return this.f5572e.f(solverVariable);
    }
}
