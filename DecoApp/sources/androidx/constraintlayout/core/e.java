package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

public class e {
    public static boolean A = false;
    private static int B = 1000;
    public static f C = null;
    public static long D = 0;
    public static long E = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final boolean f5578r = false;

    /* renamed from: s  reason: collision with root package name */
    public static final boolean f5579s = false;

    /* renamed from: t  reason: collision with root package name */
    public static final boolean f5580t = false;

    /* renamed from: u  reason: collision with root package name */
    private static final boolean f5581u = false;

    /* renamed from: v  reason: collision with root package name */
    public static boolean f5582v = false;

    /* renamed from: w  reason: collision with root package name */
    public static boolean f5583w = true;

    /* renamed from: x  reason: collision with root package name */
    public static boolean f5584x = true;

    /* renamed from: y  reason: collision with root package name */
    public static boolean f5585y = true;

    /* renamed from: z  reason: collision with root package name */
    public static boolean f5586z = true;

    /* renamed from: a  reason: collision with root package name */
    public boolean f5587a;

    /* renamed from: b  reason: collision with root package name */
    int f5588b;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, SolverVariable> f5589c;

    /* renamed from: d  reason: collision with root package name */
    private a f5590d;

    /* renamed from: e  reason: collision with root package name */
    private int f5591e;

    /* renamed from: f  reason: collision with root package name */
    private int f5592f;

    /* renamed from: g  reason: collision with root package name */
    b[] f5593g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5594h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5595i;

    /* renamed from: j  reason: collision with root package name */
    private boolean[] f5596j;

    /* renamed from: k  reason: collision with root package name */
    int f5597k;

    /* renamed from: l  reason: collision with root package name */
    int f5598l;

    /* renamed from: m  reason: collision with root package name */
    private int f5599m;

    /* renamed from: n  reason: collision with root package name */
    final c f5600n;

    /* renamed from: o  reason: collision with root package name */
    private SolverVariable[] f5601o;

    /* renamed from: p  reason: collision with root package name */
    private int f5602p;

    /* renamed from: q  reason: collision with root package name */
    private a f5603q;

    interface a {
        void a(e eVar, SolverVariable solverVariable, boolean z10);

        void b(e eVar);

        void c(e eVar, b bVar, boolean z10);

        void clear();

        void d(a aVar);

        SolverVariable e(e eVar, boolean[] zArr);

        void f(SolverVariable solverVariable);

        SolverVariable getKey();

        boolean isEmpty();
    }

    class b extends b {
        public b(c cVar) {
            this.f5572e = new i(this, cVar);
        }
    }

    public e() {
        this.f5587a = false;
        this.f5588b = 0;
        this.f5589c = null;
        this.f5591e = 32;
        this.f5592f = 32;
        this.f5593g = null;
        this.f5594h = false;
        this.f5595i = false;
        this.f5596j = new boolean[32];
        this.f5597k = 1;
        this.f5598l = 0;
        this.f5599m = 32;
        this.f5601o = new SolverVariable[B];
        this.f5602p = 0;
        this.f5593g = new b[32];
        W();
        c cVar = new c();
        this.f5600n = cVar;
        this.f5590d = new h(cVar);
        this.f5603q = A ? new b(cVar) : new b(cVar);
    }

    private void A() {
        B();
        String str = "";
        for (int i10 = 0; i10 < this.f5598l; i10++) {
            str = (str + this.f5593g[i10]) + "\n";
        }
        System.out.println(str + this.f5590d + "\n");
    }

    private void B() {
        System.out.println("Display Rows (" + this.f5598l + "x" + this.f5597k + ")\n");
    }

    private int E(a aVar) throws Exception {
        boolean z10;
        int i10 = 0;
        while (true) {
            if (i10 >= this.f5598l) {
                z10 = false;
                break;
            }
            b bVar = this.f5593g[i10];
            if (bVar.f5568a.f5542j != SolverVariable.Type.UNRESTRICTED && bVar.f5569b < 0.0f) {
                z10 = true;
                break;
            }
            i10++;
        }
        if (!z10) {
            return 0;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            f fVar = C;
            if (fVar != null) {
                fVar.f5619o++;
            }
            i11++;
            float f10 = Float.MAX_VALUE;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            for (int i15 = 0; i15 < this.f5598l; i15++) {
                b bVar2 = this.f5593g[i15];
                if (bVar2.f5568a.f5542j != SolverVariable.Type.UNRESTRICTED && !bVar2.f5573f && bVar2.f5569b < 0.0f) {
                    int i16 = 9;
                    if (f5586z) {
                        int d10 = bVar2.f5572e.d();
                        int i17 = 0;
                        while (i17 < d10) {
                            SolverVariable g10 = bVar2.f5572e.g(i17);
                            float o10 = bVar2.f5572e.o(g10);
                            if (o10 > 0.0f) {
                                int i18 = 0;
                                while (i18 < i16) {
                                    float f11 = g10.f5540h[i18] / o10;
                                    if ((f11 < f10 && i18 == i14) || i18 > i14) {
                                        i13 = g10.f5535c;
                                        i14 = i18;
                                        i12 = i15;
                                        f10 = f11;
                                    }
                                    i18++;
                                    i16 = 9;
                                }
                            }
                            i17++;
                            i16 = 9;
                        }
                    } else {
                        for (int i19 = 1; i19 < this.f5597k; i19++) {
                            SolverVariable solverVariable = this.f5600n.f5577d[i19];
                            float o11 = bVar2.f5572e.o(solverVariable);
                            if (o11 > 0.0f) {
                                for (int i20 = 0; i20 < 9; i20++) {
                                    float f12 = solverVariable.f5540h[i20] / o11;
                                    if ((f12 < f10 && i20 == i14) || i20 > i14) {
                                        i13 = i19;
                                        i14 = i20;
                                        i12 = i15;
                                        f10 = f12;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (i12 != -1) {
                b bVar3 = this.f5593g[i12];
                bVar3.f5568a.f5536d = -1;
                f fVar2 = C;
                if (fVar2 != null) {
                    fVar2.f5618n++;
                }
                bVar3.C(this.f5600n.f5577d[i13]);
                SolverVariable solverVariable2 = bVar3.f5568a;
                solverVariable2.f5536d = i12;
                solverVariable2.s(this, bVar3);
            } else {
                z11 = true;
            }
            if (i11 > this.f5597k / 2) {
                z11 = true;
            }
        }
        return i11;
    }

    private String H(int i10) {
        int i11 = i10 * 4;
        int i12 = i11 / 1024;
        int i13 = i12 / 1024;
        if (i13 > 0) {
            return "" + i13 + " Mb";
        } else if (i12 > 0) {
            return "" + i12 + " Kb";
        } else {
            return "" + i11 + " bytes";
        }
    }

    private String I(int i10) {
        return i10 == 1 ? "LOW" : i10 == 2 ? "MEDIUM" : i10 == 3 ? "HIGH" : i10 == 4 ? "HIGHEST" : i10 == 5 ? "EQUALITY" : i10 == 8 ? "FIXED" : i10 == 6 ? "BARRIER" : "NONE";
    }

    public static f L() {
        return C;
    }

    private void S() {
        int i10 = this.f5591e * 2;
        this.f5591e = i10;
        this.f5593g = (b[]) Arrays.copyOf(this.f5593g, i10);
        c cVar = this.f5600n;
        cVar.f5577d = (SolverVariable[]) Arrays.copyOf(cVar.f5577d, this.f5591e);
        int i11 = this.f5591e;
        this.f5596j = new boolean[i11];
        this.f5592f = i11;
        this.f5599m = i11;
        f fVar = C;
        if (fVar != null) {
            fVar.f5612h++;
            fVar.f5624t = Math.max(fVar.f5624t, (long) i11);
            f fVar2 = C;
            fVar2.J = fVar2.f5624t;
        }
    }

    private final int V(a aVar, boolean z10) {
        f fVar = C;
        if (fVar != null) {
            fVar.f5616l++;
        }
        for (int i10 = 0; i10 < this.f5597k; i10++) {
            this.f5596j[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            f fVar2 = C;
            if (fVar2 != null) {
                fVar2.f5617m++;
            }
            i11++;
            if (i11 >= this.f5597k * 2) {
                return i11;
            }
            if (aVar.getKey() != null) {
                this.f5596j[aVar.getKey().f5535c] = true;
            }
            SolverVariable e10 = aVar.e(this, this.f5596j);
            if (e10 != null) {
                boolean[] zArr = this.f5596j;
                int i12 = e10.f5535c;
                if (zArr[i12]) {
                    return i11;
                }
                zArr[i12] = true;
            }
            if (e10 != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f5598l; i14++) {
                    b bVar = this.f5593g[i14];
                    if (bVar.f5568a.f5542j != SolverVariable.Type.UNRESTRICTED && !bVar.f5573f && bVar.y(e10)) {
                        float o10 = bVar.f5572e.o(e10);
                        if (o10 < 0.0f) {
                            float f11 = (-bVar.f5569b) / o10;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    b bVar2 = this.f5593g[i13];
                    bVar2.f5568a.f5536d = -1;
                    f fVar3 = C;
                    if (fVar3 != null) {
                        fVar3.f5618n++;
                    }
                    bVar2.C(e10);
                    SolverVariable solverVariable = bVar2.f5568a;
                    solverVariable.f5536d = i13;
                    solverVariable.s(this, bVar2);
                }
            } else {
                z11 = true;
            }
        }
        return i11;
    }

    private void W() {
        int i10 = 0;
        if (A) {
            while (i10 < this.f5598l) {
                b bVar = this.f5593g[i10];
                if (bVar != null) {
                    this.f5600n.f5574a.a(bVar);
                }
                this.f5593g[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f5598l) {
            b bVar2 = this.f5593g[i10];
            if (bVar2 != null) {
                this.f5600n.f5575b.a(bVar2);
            }
            this.f5593g[i10] = null;
            i10++;
        }
    }

    private SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable acquire = this.f5600n.f5576c.acquire();
        if (acquire == null) {
            acquire = new SolverVariable(type, str);
        } else {
            acquire.k();
        }
        acquire.q(type, str);
        int i10 = this.f5602p;
        int i11 = B;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            B = i12;
            this.f5601o = (SolverVariable[]) Arrays.copyOf(this.f5601o, i12);
        }
        SolverVariable[] solverVariableArr = this.f5601o;
        int i13 = this.f5602p;
        this.f5602p = i13 + 1;
        solverVariableArr[i13] = acquire;
        return acquire;
    }

    private void g(b bVar) {
        bVar.g(this, 0);
    }

    private final void m(b bVar) {
        int i10;
        if (!f5584x || !bVar.f5573f) {
            b[] bVarArr = this.f5593g;
            int i11 = this.f5598l;
            bVarArr[i11] = bVar;
            SolverVariable solverVariable = bVar.f5568a;
            solverVariable.f5536d = i11;
            this.f5598l = i11 + 1;
            solverVariable.s(this, bVar);
        } else {
            bVar.f5568a.l(this, bVar.f5569b);
        }
        if (f5584x && this.f5587a) {
            int i12 = 0;
            while (i12 < this.f5598l) {
                if (this.f5593g[i12] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f5593g[i12];
                if (bVar2 != null && bVar2.f5573f) {
                    bVar2.f5568a.l(this, bVar2.f5569b);
                    (A ? this.f5600n.f5574a : this.f5600n.f5575b).a(bVar2);
                    this.f5593g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f5598l;
                        if (i13 >= i10) {
                            break;
                        }
                        b[] bVarArr2 = this.f5593g;
                        int i15 = i13 - 1;
                        b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        SolverVariable solverVariable2 = bVar3.f5568a;
                        if (solverVariable2.f5536d == i13) {
                            solverVariable2.f5536d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f5593g[i14] = null;
                    }
                    this.f5598l = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f5587a = false;
        }
    }

    private void n(b bVar, int i10) {
        o(bVar, i10, 0);
    }

    private void r() {
        for (int i10 = 0; i10 < this.f5598l; i10++) {
            b bVar = this.f5593g[i10];
            bVar.f5568a.f5538f = bVar.f5569b;
        }
    }

    public static b w(e eVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        return eVar.v().m(solverVariable, solverVariable2, f10);
    }

    private SolverVariable y(String str, SolverVariable.Type type) {
        f fVar = C;
        if (fVar != null) {
            fVar.f5620p++;
        }
        if (this.f5597k + 1 >= this.f5592f) {
            S();
        }
        SolverVariable a10 = a(type, (String) null);
        a10.m(str);
        int i10 = this.f5588b + 1;
        this.f5588b = i10;
        this.f5597k++;
        a10.f5535c = i10;
        if (this.f5589c == null) {
            this.f5589c = new HashMap<>();
        }
        this.f5589c.put(str, a10);
        this.f5600n.f5577d[this.f5588b] = a10;
        return a10;
    }

    /* access modifiers changed from: package-private */
    public void C() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f5591e; i11++) {
            b bVar = this.f5593g[i11];
            if (bVar != null) {
                i10 += bVar.E();
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f5598l; i13++) {
            b bVar2 = this.f5593g[i13];
            if (bVar2 != null) {
                i12 += bVar2.E();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Linear System -> Table size: ");
        sb2.append(this.f5591e);
        sb2.append(" (");
        int i14 = this.f5591e;
        sb2.append(H(i14 * i14));
        sb2.append(") -- row sizes: ");
        sb2.append(H(i10));
        sb2.append(", actual size: ");
        sb2.append(H(i12));
        sb2.append(" rows: ");
        sb2.append(this.f5598l);
        sb2.append(com.tplink.tpm5.component.more.wan.b.K);
        sb2.append(this.f5599m);
        sb2.append(" cols: ");
        sb2.append(this.f5597k);
        sb2.append(com.tplink.tpm5.component.more.wan.b.K);
        sb2.append(this.f5592f);
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb2.append(0);
        sb2.append(" occupied cells, ");
        sb2.append(H(0));
        printStream.println(sb2.toString());
    }

    public void D() {
        B();
        String str = "";
        for (int i10 = 0; i10 < this.f5598l; i10++) {
            if (this.f5593g[i10].f5568a.f5542j == SolverVariable.Type.UNRESTRICTED) {
                str = (str + this.f5593g[i10].F()) + "\n";
            }
        }
        System.out.println(str + this.f5590d + "\n");
    }

    public void F(f fVar) {
        C = fVar;
    }

    public c G() {
        return this.f5600n;
    }

    /* access modifiers changed from: package-private */
    public a J() {
        return this.f5590d;
    }

    public int K() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f5598l; i11++) {
            b bVar = this.f5593g[i11];
            if (bVar != null) {
                i10 += bVar.E();
            }
        }
        return i10;
    }

    public int M() {
        return this.f5598l;
    }

    public int N() {
        return this.f5588b;
    }

    public int O(Object obj) {
        SolverVariable j10 = ((ConstraintAnchor) obj).j();
        if (j10 != null) {
            return (int) (j10.f5538f + 0.5f);
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public b P(int i10) {
        return this.f5593g[i10];
    }

    /* access modifiers changed from: package-private */
    public float Q(String str) {
        SolverVariable R = R(str, SolverVariable.Type.UNRESTRICTED);
        if (R == null) {
            return 0.0f;
        }
        return R.f5538f;
    }

    /* access modifiers changed from: package-private */
    public SolverVariable R(String str, SolverVariable.Type type) {
        if (this.f5589c == null) {
            this.f5589c = new HashMap<>();
        }
        SolverVariable solverVariable = this.f5589c.get(str);
        return solverVariable == null ? y(str, type) : solverVariable;
    }

    public void T() throws Exception {
        f fVar = C;
        if (fVar != null) {
            fVar.f5613i++;
        }
        if (this.f5590d.isEmpty()) {
            r();
            return;
        }
        if (this.f5594h || this.f5595i) {
            f fVar2 = C;
            if (fVar2 != null) {
                fVar2.f5626v++;
            }
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= this.f5598l) {
                    z10 = true;
                    break;
                } else if (!this.f5593g[i10].f5573f) {
                    break;
                } else {
                    i10++;
                }
            }
            if (z10) {
                f fVar3 = C;
                if (fVar3 != null) {
                    fVar3.f5625u++;
                }
                r();
                return;
            }
        }
        U(this.f5590d);
    }

    /* access modifiers changed from: package-private */
    public void U(a aVar) throws Exception {
        f fVar = C;
        if (fVar != null) {
            fVar.f5630z++;
            fVar.A = Math.max(fVar.A, (long) this.f5597k);
            f fVar2 = C;
            fVar2.B = Math.max(fVar2.B, (long) this.f5598l);
        }
        E(aVar);
        V(aVar, false);
        r();
    }

    public void X(b bVar) {
        SolverVariable solverVariable;
        int i10;
        if (bVar.f5573f && (solverVariable = bVar.f5568a) != null) {
            int i11 = solverVariable.f5536d;
            if (i11 != -1) {
                while (true) {
                    i10 = this.f5598l;
                    if (i11 >= i10 - 1) {
                        break;
                    }
                    b[] bVarArr = this.f5593g;
                    int i12 = i11 + 1;
                    b bVar2 = bVarArr[i12];
                    SolverVariable solverVariable2 = bVar2.f5568a;
                    if (solverVariable2.f5536d == i12) {
                        solverVariable2.f5536d = i11;
                    }
                    bVarArr[i11] = bVar2;
                    i11 = i12;
                }
                this.f5598l = i10 - 1;
            }
            SolverVariable solverVariable3 = bVar.f5568a;
            if (!solverVariable3.f5539g) {
                solverVariable3.l(this, bVar.f5569b);
            }
            (A ? this.f5600n.f5574a : this.f5600n.f5575b).a(bVar);
        }
    }

    public void Y() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f5600n;
            SolverVariable[] solverVariableArr = cVar.f5577d;
            if (i10 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i10];
            if (solverVariable != null) {
                solverVariable.k();
            }
            i10++;
        }
        cVar.f5576c.b(this.f5601o, this.f5602p);
        this.f5602p = 0;
        Arrays.fill(this.f5600n.f5577d, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f5589c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f5588b = 0;
        this.f5590d.clear();
        this.f5597k = 1;
        for (int i11 = 0; i11 < this.f5598l; i11++) {
            b bVar = this.f5593g[i11];
            if (bVar != null) {
                bVar.f5570c = false;
            }
        }
        W();
        this.f5598l = 0;
        this.f5603q = A ? new b(this.f5600n) : new b(this.f5600n);
    }

    public void b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f10, int i10) {
        ConstraintWidget constraintWidget3 = constraintWidget;
        ConstraintWidget constraintWidget4 = constraintWidget2;
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable u10 = u(constraintWidget3.r(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable u11 = u(constraintWidget3.r(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable u12 = u(constraintWidget3.r(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable u13 = u(constraintWidget3.r(type4));
        SolverVariable u14 = u(constraintWidget4.r(type));
        SolverVariable u15 = u(constraintWidget4.r(type2));
        SolverVariable u16 = u(constraintWidget4.r(type3));
        SolverVariable u17 = u(constraintWidget4.r(type4));
        b v10 = v();
        double d10 = (double) f10;
        SolverVariable solverVariable = u16;
        double d11 = (double) i10;
        v10.v(u11, u13, u15, u17, (float) (Math.sin(d10) * d11));
        d(v10);
        b v11 = v();
        v11.v(u10, u12, u14, solverVariable, (float) (Math.cos(d10) * d11));
        d(v11);
    }

    public void c(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11, int i12) {
        int i13 = i12;
        b v10 = v();
        v10.k(solverVariable, solverVariable2, i10, f10, solverVariable3, solverVariable4, i11);
        if (i13 != 8) {
            v10.g(this, i13);
        }
        d(v10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x009c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(androidx.constraintlayout.core.b r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L_0x0003
            return
        L_0x0003:
            androidx.constraintlayout.core.f r0 = C
            r1 = 1
            if (r0 == 0) goto L_0x0017
            long r3 = r0.f5614j
            long r3 = r3 + r1
            r0.f5614j = r3
            boolean r3 = r8.f5573f
            if (r3 == 0) goto L_0x0017
            long r3 = r0.f5615k
            long r3 = r3 + r1
            r0.f5615k = r3
        L_0x0017:
            int r0 = r7.f5598l
            r3 = 1
            int r0 = r0 + r3
            int r4 = r7.f5599m
            if (r0 >= r4) goto L_0x0026
            int r0 = r7.f5597k
            int r0 = r0 + r3
            int r4 = r7.f5592f
            if (r0 < r4) goto L_0x0029
        L_0x0026:
            r7.S()
        L_0x0029:
            boolean r0 = r8.f5573f
            r4 = 0
            if (r0 != 0) goto L_0x009e
            r8.b(r7)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L_0x0038
            return
        L_0x0038:
            r8.w()
            boolean r0 = r8.i(r7)
            if (r0 == 0) goto L_0x0095
            androidx.constraintlayout.core.SolverVariable r0 = r7.t()
            r8.f5568a = r0
            int r5 = r7.f5598l
            r7.m(r8)
            int r6 = r7.f5598l
            int r5 = r5 + r3
            if (r6 != r5) goto L_0x0095
            androidx.constraintlayout.core.e$a r4 = r7.f5603q
            r4.d(r8)
            androidx.constraintlayout.core.e$a r4 = r7.f5603q
            r7.V(r4, r3)
            int r4 = r0.f5536d
            r5 = -1
            if (r4 != r5) goto L_0x0096
            androidx.constraintlayout.core.SolverVariable r4 = r8.f5568a
            if (r4 != r0) goto L_0x0076
            androidx.constraintlayout.core.SolverVariable r0 = r8.A(r0)
            if (r0 == 0) goto L_0x0076
            androidx.constraintlayout.core.f r4 = C
            if (r4 == 0) goto L_0x0073
            long r5 = r4.f5618n
            long r5 = r5 + r1
            r4.f5618n = r5
        L_0x0073:
            r8.C(r0)
        L_0x0076:
            boolean r0 = r8.f5573f
            if (r0 != 0) goto L_0x007f
            androidx.constraintlayout.core.SolverVariable r0 = r8.f5568a
            r0.s(r7, r8)
        L_0x007f:
            boolean r0 = A
            if (r0 == 0) goto L_0x0088
            androidx.constraintlayout.core.c r0 = r7.f5600n
            androidx.constraintlayout.core.g$a<androidx.constraintlayout.core.b> r0 = r0.f5574a
            goto L_0x008c
        L_0x0088:
            androidx.constraintlayout.core.c r0 = r7.f5600n
            androidx.constraintlayout.core.g$a<androidx.constraintlayout.core.b> r0 = r0.f5575b
        L_0x008c:
            r0.a(r8)
            int r0 = r7.f5598l
            int r0 = r0 - r3
            r7.f5598l = r0
            goto L_0x0096
        L_0x0095:
            r3 = r4
        L_0x0096:
            boolean r0 = r8.x()
            if (r0 != 0) goto L_0x009d
            return
        L_0x009d:
            r4 = r3
        L_0x009e:
            if (r4 != 0) goto L_0x00a3
            r7.m(r8)
        L_0x00a3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.e.d(androidx.constraintlayout.core.b):void");
    }

    public b e(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        if (!f5583w || i11 != 8 || !solverVariable2.f5539g || solverVariable.f5536d != -1) {
            b v10 = v();
            v10.r(solverVariable, solverVariable2, i10);
            if (i11 != 8) {
                v10.g(this, i11);
            }
            d(v10);
            return v10;
        }
        solverVariable.l(this, solverVariable2.f5538f + ((float) i10));
        return null;
    }

    public void f(SolverVariable solverVariable, int i10) {
        b bVar;
        if (!f5583w || solverVariable.f5536d != -1) {
            int i11 = solverVariable.f5536d;
            if (i11 != -1) {
                b bVar2 = this.f5593g[i11];
                if (!bVar2.f5573f) {
                    if (bVar2.f5572e.d() == 0) {
                        bVar2.f5573f = true;
                    } else {
                        bVar = v();
                        bVar.q(solverVariable, i10);
                    }
                }
                bVar2.f5569b = (float) i10;
                return;
            }
            bVar = v();
            bVar.l(solverVariable, i10);
            d(bVar);
            return;
        }
        float f10 = (float) i10;
        solverVariable.l(this, f10);
        for (int i12 = 0; i12 < this.f5588b + 1; i12++) {
            SolverVariable solverVariable2 = this.f5600n.f5577d[i12];
            if (solverVariable2 != null && solverVariable2.f5546n && solverVariable2.f5547o == solverVariable.f5535c) {
                solverVariable2.l(this, solverVariable2.f5548p + f10);
            }
        }
    }

    public void h(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        b v10 = v();
        SolverVariable x10 = x();
        x10.f5537e = 0;
        v10.t(solverVariable, solverVariable2, x10, i10);
        d(v10);
    }

    public void i(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        b v10 = v();
        SolverVariable x10 = x();
        x10.f5537e = 0;
        v10.t(solverVariable, solverVariable2, x10, i10);
        if (i11 != 8) {
            o(v10, (int) (v10.f5572e.o(x10) * -1.0f), i11);
        }
        d(v10);
    }

    public void j(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        b v10 = v();
        SolverVariable x10 = x();
        x10.f5537e = 0;
        v10.u(solverVariable, solverVariable2, x10, i10);
        d(v10);
    }

    public void k(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        b v10 = v();
        SolverVariable x10 = x();
        x10.f5537e = 0;
        v10.u(solverVariable, solverVariable2, x10, i10);
        if (i11 != 8) {
            o(v10, (int) (v10.f5572e.o(x10) * -1.0f), i11);
        }
        d(v10);
    }

    public void l(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10, int i10) {
        b v10 = v();
        v10.n(solverVariable, solverVariable2, solverVariable3, solverVariable4, f10);
        if (i10 != 8) {
            v10.g(this, i10);
        }
        d(v10);
    }

    /* access modifiers changed from: package-private */
    public void o(b bVar, int i10, int i11) {
        bVar.h(s(i11, (String) null), i10);
    }

    public void p(SolverVariable solverVariable, SolverVariable solverVariable2, int i10) {
        if (solverVariable.f5536d == -1 && i10 == 0) {
            if (solverVariable2.f5546n) {
                solverVariable2 = this.f5600n.f5577d[solverVariable2.f5547o];
            }
            if (solverVariable.f5546n) {
                SolverVariable solverVariable3 = this.f5600n.f5577d[solverVariable.f5547o];
            } else {
                solverVariable.p(this, solverVariable2, 0.0f);
            }
        } else {
            e(solverVariable, solverVariable2, i10, 8);
        }
    }

    /* access modifiers changed from: package-private */
    public final void q() {
        int i10;
        int i11 = 0;
        while (i11 < this.f5598l) {
            b bVar = this.f5593g[i11];
            if (bVar.f5572e.d() == 0) {
                bVar.f5573f = true;
            }
            if (bVar.f5573f) {
                SolverVariable solverVariable = bVar.f5568a;
                solverVariable.f5538f = bVar.f5569b;
                solverVariable.j(bVar);
                int i12 = i11;
                while (true) {
                    i10 = this.f5598l;
                    if (i12 >= i10 - 1) {
                        break;
                    }
                    b[] bVarArr = this.f5593g;
                    int i13 = i12 + 1;
                    bVarArr[i12] = bVarArr[i13];
                    i12 = i13;
                }
                this.f5593g[i10 - 1] = null;
                this.f5598l = i10 - 1;
                i11--;
                (A ? this.f5600n.f5574a : this.f5600n.f5575b).a(bVar);
            }
            i11++;
        }
    }

    public SolverVariable s(int i10, String str) {
        f fVar = C;
        if (fVar != null) {
            fVar.f5621q++;
        }
        if (this.f5597k + 1 >= this.f5592f) {
            S();
        }
        SolverVariable a10 = a(SolverVariable.Type.ERROR, str);
        int i11 = this.f5588b + 1;
        this.f5588b = i11;
        this.f5597k++;
        a10.f5535c = i11;
        a10.f5537e = i10;
        this.f5600n.f5577d[i11] = a10;
        this.f5590d.f(a10);
        return a10;
    }

    public SolverVariable t() {
        f fVar = C;
        if (fVar != null) {
            fVar.f5623s++;
        }
        if (this.f5597k + 1 >= this.f5592f) {
            S();
        }
        SolverVariable a10 = a(SolverVariable.Type.SLACK, (String) null);
        int i10 = this.f5588b + 1;
        this.f5588b = i10;
        this.f5597k++;
        a10.f5535c = i10;
        this.f5600n.f5577d[i10] = a10;
        return a10;
    }

    public SolverVariable u(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f5597k + 1 >= this.f5592f) {
            S();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.j();
            if (solverVariable == null) {
                constraintAnchor.z(this.f5600n);
                solverVariable = constraintAnchor.j();
            }
            int i10 = solverVariable.f5535c;
            if (i10 == -1 || i10 > this.f5588b || this.f5600n.f5577d[i10] == null) {
                if (i10 != -1) {
                    solverVariable.k();
                }
                int i11 = this.f5588b + 1;
                this.f5588b = i11;
                this.f5597k++;
                solverVariable.f5535c = i11;
                solverVariable.f5542j = SolverVariable.Type.UNRESTRICTED;
                this.f5600n.f5577d[i11] = solverVariable;
            }
        }
        return solverVariable;
    }

    public b v() {
        b bVar;
        if (A) {
            bVar = this.f5600n.f5574a.acquire();
            if (bVar == null) {
                bVar = new b(this.f5600n);
                E++;
                SolverVariable.h();
                return bVar;
            }
        } else {
            bVar = this.f5600n.f5575b.acquire();
            if (bVar == null) {
                bVar = new b(this.f5600n);
                D++;
                SolverVariable.h();
                return bVar;
            }
        }
        bVar.D();
        SolverVariable.h();
        return bVar;
    }

    public SolverVariable x() {
        f fVar = C;
        if (fVar != null) {
            fVar.f5622r++;
        }
        if (this.f5597k + 1 >= this.f5592f) {
            S();
        }
        SolverVariable a10 = a(SolverVariable.Type.SLACK, (String) null);
        int i10 = this.f5588b + 1;
        this.f5588b = i10;
        this.f5597k++;
        a10.f5535c = i10;
        this.f5600n.f5577d[i10] = a10;
        return a10;
    }

    public void z() {
        B();
        String str = " num vars " + this.f5588b + "\n";
        for (int i10 = 0; i10 < this.f5588b + 1; i10++) {
            SolverVariable solverVariable = this.f5600n.f5577d[i10];
            if (solverVariable != null && solverVariable.f5539g) {
                str = str + " $[" + i10 + "] => " + solverVariable + " = " + solverVariable.f5538f + "\n";
            }
        }
        String str2 = str + "\n";
        for (int i11 = 0; i11 < this.f5588b + 1; i11++) {
            SolverVariable[] solverVariableArr = this.f5600n.f5577d;
            SolverVariable solverVariable2 = solverVariableArr[i11];
            if (solverVariable2 != null && solverVariable2.f5546n) {
                str2 = str2 + " ~[" + i11 + "] => " + solverVariable2 + " = " + solverVariableArr[solverVariable2.f5547o] + " + " + solverVariable2.f5548p + "\n";
            }
        }
        String str3 = str2 + "\n\n #  ";
        for (int i12 = 0; i12 < this.f5598l; i12++) {
            str3 = (str3 + this.f5593g[i12].F()) + "\n #  ";
        }
        if (this.f5590d != null) {
            str3 = str3 + "Goal: " + this.f5590d + "\n";
        }
        System.out.println(str3);
    }
}
