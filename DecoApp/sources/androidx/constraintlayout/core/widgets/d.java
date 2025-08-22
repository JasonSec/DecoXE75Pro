package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.f;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.analyzer.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class d extends m {

    /* renamed from: g2  reason: collision with root package name */
    private static final int f6703g2 = 8;

    /* renamed from: h2  reason: collision with root package name */
    private static final boolean f6704h2 = false;

    /* renamed from: i2  reason: collision with root package name */
    private static final boolean f6705i2 = false;

    /* renamed from: j2  reason: collision with root package name */
    static final boolean f6706j2 = false;

    /* renamed from: k2  reason: collision with root package name */
    static int f6707k2;
    b B1 = new b(this);
    public e C1 = new e(this);
    private int D1;
    protected b.C0044b E1 = null;
    private boolean F1 = false;
    public f G1;
    protected androidx.constraintlayout.core.e H1 = new androidx.constraintlayout.core.e();
    int I1;
    int J1;
    int K1;
    int L1;
    public int M1 = 0;
    public int N1 = 0;
    c[] O1 = new c[4];
    c[] P1 = new c[4];
    public boolean Q1 = false;
    public boolean R1 = false;
    public boolean S1 = false;
    public int T1 = 0;
    public int U1 = 0;
    private int V1 = 257;
    public boolean W1 = false;
    private boolean X1 = false;
    private boolean Y1 = false;
    int Z1 = 0;

    /* renamed from: a2  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f6708a2 = null;

    /* renamed from: b2  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f6709b2 = null;

    /* renamed from: c2  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f6710c2 = null;

    /* renamed from: d2  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f6711d2 = null;

    /* renamed from: e2  reason: collision with root package name */
    HashSet<ConstraintWidget> f6712e2 = new HashSet<>();

    /* renamed from: f2  reason: collision with root package name */
    public b.a f6713f2 = new b.a();

    public d() {
    }

    public d(int i10, int i11) {
        super(i10, i11);
    }

    public d(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
    }

    public d(String str, int i10, int i11) {
        super(i10, i11);
        j1(str);
    }

    public static boolean R2(int i10, ConstraintWidget constraintWidget, b.C0044b bVar, b.a aVar, int i11) {
        int i12;
        int i13;
        if (bVar == null) {
            return false;
        }
        if (constraintWidget.l0() == 8 || (constraintWidget instanceof f) || (constraintWidget instanceof a)) {
            aVar.f6620e = 0;
            aVar.f6621f = 0;
            return false;
        }
        aVar.f6616a = constraintWidget.H();
        aVar.f6617b = constraintWidget.j0();
        aVar.f6618c = constraintWidget.m0();
        aVar.f6619d = constraintWidget.D();
        aVar.f6624i = false;
        aVar.f6625j = i11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f6616a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = dimensionBehaviour == dimensionBehaviour2;
        boolean z11 = aVar.f6617b == dimensionBehaviour2;
        boolean z12 = z10 && constraintWidget.f6536f0 > 0.0f;
        boolean z13 = z11 && constraintWidget.f6536f0 > 0.0f;
        if (z10 && constraintWidget.r0(0) && constraintWidget.f6569w == 0 && !z12) {
            aVar.f6616a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z11 && constraintWidget.f6571x == 0) {
                aVar.f6616a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z10 = false;
        }
        if (z11 && constraintWidget.r0(1) && constraintWidget.f6571x == 0 && !z13) {
            aVar.f6617b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z10 && constraintWidget.f6569w == 0) {
                aVar.f6617b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z11 = false;
        }
        if (constraintWidget.G0()) {
            aVar.f6616a = ConstraintWidget.DimensionBehaviour.FIXED;
            z10 = false;
        }
        if (constraintWidget.H0()) {
            aVar.f6617b = ConstraintWidget.DimensionBehaviour.FIXED;
            z11 = false;
        }
        if (z12) {
            if (constraintWidget.f6573y[0] == 4) {
                aVar.f6616a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z11) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f6617b;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i13 = aVar.f6619d;
                } else {
                    aVar.f6616a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.b(constraintWidget, aVar);
                    i13 = aVar.f6621f;
                }
                aVar.f6616a = dimensionBehaviour4;
                aVar.f6618c = (int) (constraintWidget.A() * ((float) i13));
            }
        }
        if (z13) {
            if (constraintWidget.f6573y[1] == 4) {
                aVar.f6617b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z10) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.f6616a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i12 = aVar.f6618c;
                } else {
                    aVar.f6617b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.b(constraintWidget, aVar);
                    i12 = aVar.f6620e;
                }
                aVar.f6617b = dimensionBehaviour6;
                aVar.f6619d = constraintWidget.B() == -1 ? (int) (((float) i12) / constraintWidget.A()) : (int) (constraintWidget.A() * ((float) i12));
            }
        }
        bVar.b(constraintWidget, aVar);
        constraintWidget.c2(aVar.f6620e);
        constraintWidget.y1(aVar.f6621f);
        constraintWidget.x1(aVar.f6623h);
        constraintWidget.g1(aVar.f6622g);
        aVar.f6625j = b.a.f6613k;
        return aVar.f6624i;
    }

    private void T2() {
        this.M1 = 0;
        this.N1 = 0;
    }

    private void s2(ConstraintWidget constraintWidget) {
        int i10 = this.M1 + 1;
        c[] cVarArr = this.P1;
        if (i10 >= cVarArr.length) {
            this.P1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.P1[this.M1] = new c(constraintWidget, 0, O2());
        this.M1++;
    }

    private void v2(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.H1.i(solverVariable, this.H1.u(constraintAnchor), 0, 5);
    }

    private void w2(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.H1.i(this.H1.u(constraintAnchor), solverVariable, 0, 5);
    }

    private void x2(ConstraintWidget constraintWidget) {
        int i10 = this.N1 + 1;
        c[] cVarArr = this.O1;
        if (i10 >= cVarArr.length) {
            this.O1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.O1[this.N1] = new c(constraintWidget, 1, O2());
        this.N1++;
    }

    public void A2() {
        this.C1.f(H(), j0());
    }

    public boolean B2(boolean z10) {
        return this.C1.g(z10);
    }

    public boolean C2(boolean z10) {
        return this.C1.h(z10);
    }

    public boolean D2(boolean z10, int i10) {
        return this.C1.i(z10, i10);
    }

    public void E2(f fVar) {
        this.G1 = fVar;
        this.H1.F(fVar);
    }

    public ArrayList<f> F2() {
        ArrayList<f> arrayList = new ArrayList<>();
        int size = this.A1.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.A1.get(i10);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.m2() == 0) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    public b.C0044b G2() {
        return this.E1;
    }

    public int H2() {
        return this.V1;
    }

    public androidx.constraintlayout.core.e I2() {
        return this.H1;
    }

    public ArrayList<f> J2() {
        ArrayList<f> arrayList = new ArrayList<>();
        int size = this.A1.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.A1.get(i10);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.m2() == 1) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    public boolean K2() {
        return false;
    }

    public void L2() {
        this.C1.o();
    }

    public void M2() {
        this.C1.p();
    }

    public boolean N2() {
        return this.Y1;
    }

    public boolean O2() {
        return this.F1;
    }

    public boolean P2() {
        return this.X1;
    }

    public long Q2(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19 = i17;
        this.I1 = i19;
        int i20 = i18;
        this.J1 = i20;
        return this.B1.d(this, i10, i19, i20, i11, i12, i13, i14, i15, i16);
    }

    public void R0() {
        this.H1.Y();
        this.I1 = 0;
        this.K1 = 0;
        this.J1 = 0;
        this.L1 = 0;
        this.W1 = false;
        super.R0();
    }

    public boolean S2(int i10) {
        return (this.V1 & i10) == i10;
    }

    public void U2(b.C0044b bVar) {
        this.E1 = bVar;
        this.C1.u(bVar);
    }

    public void V2(int i10) {
        this.V1 = i10;
        androidx.constraintlayout.core.e.f5582v = S2(512);
    }

    public void W2(int i10, int i11, int i12, int i13) {
        this.I1 = i10;
        this.J1 = i11;
        this.K1 = i12;
        this.L1 = i13;
    }

    public void X2(int i10) {
        this.D1 = i10;
    }

    public void Y2(boolean z10) {
        this.F1 = z10;
    }

    public boolean Z2(androidx.constraintlayout.core.e eVar, boolean[] zArr) {
        zArr[2] = false;
        boolean S2 = S2(64);
        j2(eVar, S2);
        int size = this.A1.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.A1.get(i10);
            constraintWidget.j2(eVar, S2);
            if (constraintWidget.t0()) {
                z10 = true;
            }
        }
        return z10;
    }

    public void a3() {
        this.B1.e(this);
    }

    public void b0(StringBuilder sb2) {
        sb2.append(this.f6553o + ":{\n");
        sb2.append("  actualWidth:" + this.f6532d0);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f6534e0);
        sb2.append("\n");
        Iterator<ConstraintWidget> it2 = l2().iterator();
        while (it2.hasNext()) {
            it2.next().b0(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    public String f0() {
        return "ConstraintLayout";
    }

    public void i2(boolean z10, boolean z11) {
        super.i2(z10, z11);
        int size = this.A1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.A1.get(i10).i2(z10, z11);
        }
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [boolean] */
    /* JADX WARNING: type inference failed for: r6v3 */
    /* JADX WARNING: type inference failed for: r6v4 */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0319  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x031b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n2() {
        /*
            r18 = this;
            r1 = r18
            r2 = 0
            r1.f6540h0 = r2
            r1.f6542i0 = r2
            r1.X1 = r2
            r1.Y1 = r2
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r0 = r1.A1
            int r3 = r0.size()
            int r0 = r18.m0()
            int r0 = java.lang.Math.max(r2, r0)
            int r4 = r18.D()
            int r4 = java.lang.Math.max(r2, r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r5 = r1.f6528b0
            r6 = 1
            r7 = r5[r6]
            r5 = r5[r2]
            androidx.constraintlayout.core.f r8 = r1.G1
            if (r8 == 0) goto L_0x0033
            long r9 = r8.P
            r11 = 1
            long r9 = r9 + r11
            r8.P = r9
        L_0x0033:
            int r8 = r1.D1
            if (r8 != 0) goto L_0x0093
            int r8 = r1.V1
            boolean r8 = androidx.constraintlayout.core.widgets.i.b(r8, r6)
            if (r8 == 0) goto L_0x0093
            androidx.constraintlayout.core.widgets.analyzer.b$b r8 = r18.G2()
            androidx.constraintlayout.core.widgets.analyzer.g.j(r1, r8)
            r8 = r2
        L_0x0047:
            if (r8 >= r3) goto L_0x0093
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r9 = r1.A1
            java.lang.Object r9 = r9.get(r8)
            androidx.constraintlayout.core.widgets.ConstraintWidget r9 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r9
            boolean r10 = r9.F0()
            if (r10 == 0) goto L_0x0090
            boolean r10 = r9 instanceof androidx.constraintlayout.core.widgets.f
            if (r10 != 0) goto L_0x0090
            boolean r10 = r9 instanceof androidx.constraintlayout.core.widgets.a
            if (r10 != 0) goto L_0x0090
            boolean r10 = r9 instanceof androidx.constraintlayout.core.widgets.l
            if (r10 != 0) goto L_0x0090
            boolean r10 = r9.E0()
            if (r10 != 0) goto L_0x0090
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = r9.z(r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = r9.z(r6)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r10 != r12) goto L_0x0081
            int r10 = r9.f6569w
            if (r10 == r6) goto L_0x0081
            if (r11 != r12) goto L_0x0081
            int r10 = r9.f6571x
            if (r10 == r6) goto L_0x0081
            r10 = r6
            goto L_0x0082
        L_0x0081:
            r10 = r2
        L_0x0082:
            if (r10 != 0) goto L_0x0090
            androidx.constraintlayout.core.widgets.analyzer.b$a r10 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r10.<init>()
            androidx.constraintlayout.core.widgets.analyzer.b$b r11 = r1.E1
            int r12 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            R2(r2, r9, r11, r10, r12)
        L_0x0090:
            int r8 = r8 + 1
            goto L_0x0047
        L_0x0093:
            r8 = 2
            if (r3 <= r8) goto L_0x00dc
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r5 == r9) goto L_0x009c
            if (r7 != r9) goto L_0x00dc
        L_0x009c:
            int r10 = r1.V1
            r11 = 1024(0x400, float:1.435E-42)
            boolean r10 = androidx.constraintlayout.core.widgets.i.b(r10, r11)
            if (r10 == 0) goto L_0x00dc
            androidx.constraintlayout.core.widgets.analyzer.b$b r10 = r18.G2()
            boolean r10 = androidx.constraintlayout.core.widgets.analyzer.h.c(r1, r10)
            if (r10 == 0) goto L_0x00dc
            if (r5 != r9) goto L_0x00c4
            int r10 = r18.m0()
            if (r0 >= r10) goto L_0x00c0
            if (r0 <= 0) goto L_0x00c0
            r1.c2(r0)
            r1.X1 = r6
            goto L_0x00c4
        L_0x00c0:
            int r0 = r18.m0()
        L_0x00c4:
            if (r7 != r9) goto L_0x00d8
            int r9 = r18.D()
            if (r4 >= r9) goto L_0x00d4
            if (r4 <= 0) goto L_0x00d4
            r1.y1(r4)
            r1.Y1 = r6
            goto L_0x00d8
        L_0x00d4:
            int r4 = r18.D()
        L_0x00d8:
            r9 = r4
            r4 = r0
            r0 = r6
            goto L_0x00df
        L_0x00dc:
            r9 = r4
            r4 = r0
            r0 = r2
        L_0x00df:
            r10 = 64
            boolean r11 = r1.S2(r10)
            if (r11 != 0) goto L_0x00f2
            r11 = 128(0x80, float:1.794E-43)
            boolean r11 = r1.S2(r11)
            if (r11 == 0) goto L_0x00f0
            goto L_0x00f2
        L_0x00f0:
            r11 = r2
            goto L_0x00f3
        L_0x00f2:
            r11 = r6
        L_0x00f3:
            androidx.constraintlayout.core.e r12 = r1.H1
            r12.f5594h = r2
            r12.f5595i = r2
            int r13 = r1.V1
            if (r13 == 0) goto L_0x0101
            if (r11 == 0) goto L_0x0101
            r12.f5595i = r6
        L_0x0101:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r11 = r1.A1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = r18.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r12 == r13) goto L_0x0114
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = r18.j0()
            if (r12 != r13) goto L_0x0112
            goto L_0x0114
        L_0x0112:
            r12 = r2
            goto L_0x0115
        L_0x0114:
            r12 = r6
        L_0x0115:
            r18.T2()
            r13 = r2
        L_0x0119:
            if (r13 >= r3) goto L_0x012f
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r14 = r1.A1
            java.lang.Object r14 = r14.get(r13)
            androidx.constraintlayout.core.widgets.ConstraintWidget r14 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r14
            boolean r15 = r14 instanceof androidx.constraintlayout.core.widgets.m
            if (r15 == 0) goto L_0x012c
            androidx.constraintlayout.core.widgets.m r14 = (androidx.constraintlayout.core.widgets.m) r14
            r14.n2()
        L_0x012c:
            int r13 = r13 + 1
            goto L_0x0119
        L_0x012f:
            boolean r10 = r1.S2(r10)
            r13 = r0
            r0 = r2
            r14 = r6
        L_0x0136:
            if (r14 == 0) goto L_0x0322
            int r15 = r0 + 1
            androidx.constraintlayout.core.e r0 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            r0.Y()     // Catch:{ Exception -> 0x01e7 }
            r18.T2()     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.e r0 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            r1.o(r0)     // Catch:{ Exception -> 0x01e7 }
            r0 = r2
        L_0x0148:
            if (r0 >= r3) goto L_0x015c
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r6 = r1.A1     // Catch:{ Exception -> 0x01e7 }
            java.lang.Object r6 = r6.get(r0)     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r6     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.e r2 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            r6.o(r2)     // Catch:{ Exception -> 0x01e7 }
            int r0 = r0 + 1
            r2 = 0
            r6 = 1
            goto L_0x0148
        L_0x015c:
            androidx.constraintlayout.core.e r0 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            boolean r14 = r1.r2(r0)     // Catch:{ Exception -> 0x01e7 }
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6708a2     // Catch:{ Exception -> 0x01e7 }
            r2 = 0
            if (r0 == 0) goto L_0x0182
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            if (r0 == 0) goto L_0x0182
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6708a2     // Catch:{ Exception -> 0x01e7 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r0     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.e r6 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r1.R     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.SolverVariable r6 = r6.u(r8)     // Catch:{ Exception -> 0x01e7 }
            r1.w2(r0, r6)     // Catch:{ Exception -> 0x01e7 }
            r1.f6708a2 = r2     // Catch:{ Exception -> 0x01e7 }
        L_0x0182:
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6710c2     // Catch:{ Exception -> 0x01e7 }
            if (r0 == 0) goto L_0x01a1
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            if (r0 == 0) goto L_0x01a1
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6710c2     // Catch:{ Exception -> 0x01e7 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r0     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.e r6 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r1.T     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.SolverVariable r6 = r6.u(r8)     // Catch:{ Exception -> 0x01e7 }
            r1.v2(r0, r6)     // Catch:{ Exception -> 0x01e7 }
            r1.f6710c2 = r2     // Catch:{ Exception -> 0x01e7 }
        L_0x01a1:
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6709b2     // Catch:{ Exception -> 0x01e7 }
            if (r0 == 0) goto L_0x01c0
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            if (r0 == 0) goto L_0x01c0
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6709b2     // Catch:{ Exception -> 0x01e7 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r0     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.e r6 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r1.Q     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.SolverVariable r6 = r6.u(r8)     // Catch:{ Exception -> 0x01e7 }
            r1.w2(r0, r6)     // Catch:{ Exception -> 0x01e7 }
            r1.f6709b2 = r2     // Catch:{ Exception -> 0x01e7 }
        L_0x01c0:
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6711d2     // Catch:{ Exception -> 0x01e7 }
            if (r0 == 0) goto L_0x01df
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            if (r0 == 0) goto L_0x01df
            java.lang.ref.WeakReference<androidx.constraintlayout.core.widgets.ConstraintAnchor> r0 = r1.f6711d2     // Catch:{ Exception -> 0x01e7 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r0     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.e r6 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r1.S     // Catch:{ Exception -> 0x01e7 }
            androidx.constraintlayout.core.SolverVariable r6 = r6.u(r8)     // Catch:{ Exception -> 0x01e7 }
            r1.v2(r0, r6)     // Catch:{ Exception -> 0x01e7 }
            r1.f6711d2 = r2     // Catch:{ Exception -> 0x01e7 }
        L_0x01df:
            if (r14 == 0) goto L_0x0201
            androidx.constraintlayout.core.e r0 = r1.H1     // Catch:{ Exception -> 0x01e7 }
            r0.T()     // Catch:{ Exception -> 0x01e7 }
            goto L_0x0201
        L_0x01e7:
            r0 = move-exception
            r0.printStackTrace()
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "EXCEPTION : "
            r6.append(r8)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r2.println(r0)
        L_0x0201:
            androidx.constraintlayout.core.e r0 = r1.H1
            if (r14 == 0) goto L_0x020c
            boolean[] r2 = androidx.constraintlayout.core.widgets.i.f6771n
            boolean r0 = r1.Z2(r0, r2)
            goto L_0x0223
        L_0x020c:
            r1.j2(r0, r10)
            r0 = 0
        L_0x0210:
            if (r0 >= r3) goto L_0x0222
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r2 = r1.A1
            java.lang.Object r2 = r2.get(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            androidx.constraintlayout.core.e r6 = r1.H1
            r2.j2(r6, r10)
            int r0 = r0 + 1
            goto L_0x0210
        L_0x0222:
            r0 = 0
        L_0x0223:
            r2 = 8
            if (r12 == 0) goto L_0x0294
            if (r15 >= r2) goto L_0x0294
            boolean[] r6 = androidx.constraintlayout.core.widgets.i.f6771n
            r8 = 2
            boolean r6 = r6[r8]
            if (r6 == 0) goto L_0x0294
            r6 = 0
            r8 = 0
            r14 = 0
        L_0x0233:
            if (r6 >= r3) goto L_0x025d
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r2 = r1.A1
            java.lang.Object r2 = r2.get(r6)
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            r16 = r0
            int r0 = r2.f6540h0
            int r17 = r2.m0()
            int r0 = r0 + r17
            int r14 = java.lang.Math.max(r14, r0)
            int r0 = r2.f6542i0
            int r2 = r2.D()
            int r0 = r0 + r2
            int r8 = java.lang.Math.max(r8, r0)
            int r6 = r6 + 1
            r0 = r16
            r2 = 8
            goto L_0x0233
        L_0x025d:
            r16 = r0
            int r0 = r1.f6554o0
            int r0 = java.lang.Math.max(r0, r14)
            int r2 = r1.f6556p0
            int r2 = java.lang.Math.max(r2, r8)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r5 != r6) goto L_0x0280
            int r8 = r18.m0()
            if (r8 >= r0) goto L_0x0280
            r1.c2(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            r8 = 0
            r0[r8] = r6
            r13 = 1
            r16 = 1
        L_0x0280:
            if (r7 != r6) goto L_0x0296
            int r0 = r18.D()
            if (r0 >= r2) goto L_0x0296
            r1.y1(r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            r2 = 1
            r0[r2] = r6
            r13 = 1
            r16 = 1
            goto L_0x0296
        L_0x0294:
            r16 = r0
        L_0x0296:
            int r0 = r1.f6554o0
            int r2 = r18.m0()
            int r0 = java.lang.Math.max(r0, r2)
            int r2 = r18.m0()
            if (r0 <= r2) goto L_0x02b3
            r1.c2(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r6 = 0
            r0[r6] = r2
            r13 = 1
            r16 = 1
        L_0x02b3:
            int r0 = r1.f6556p0
            int r2 = r18.D()
            int r0 = java.lang.Math.max(r0, r2)
            int r2 = r18.D()
            if (r0 <= r2) goto L_0x02d1
            r1.y1(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r6 = 1
            r0[r6] = r2
            r2 = r6
            r16 = r2
            goto L_0x02d3
        L_0x02d1:
            r6 = 1
            r2 = r13
        L_0x02d3:
            if (r2 != 0) goto L_0x0312
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            r8 = 0
            r0 = r0[r8]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r0 != r13) goto L_0x02f4
            if (r4 <= 0) goto L_0x02f4
            int r0 = r18.m0()
            if (r0 <= r4) goto L_0x02f4
            r1.X1 = r6
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r0[r8] = r2
            r1.c2(r4)
            r2 = r6
            r16 = r2
        L_0x02f4:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            r0 = r0[r6]
            if (r0 != r13) goto L_0x0312
            if (r9 <= 0) goto L_0x0312
            int r0 = r18.D()
            if (r0 <= r9) goto L_0x0312
            r1.Y1 = r6
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r0[r6] = r2
            r1.y1(r9)
            r0 = 8
            r2 = 1
            r13 = 1
            goto L_0x0317
        L_0x0312:
            r13 = r2
            r2 = r16
            r0 = 8
        L_0x0317:
            if (r15 <= r0) goto L_0x031b
            r14 = 0
            goto L_0x031c
        L_0x031b:
            r14 = r2
        L_0x031c:
            r0 = r15
            r2 = 0
            r6 = 1
            r8 = 2
            goto L_0x0136
        L_0x0322:
            r1.A1 = r11
            if (r13 == 0) goto L_0x032e
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r1.f6528b0
            r2 = 0
            r0[r2] = r5
            r2 = 1
            r0[r2] = r7
        L_0x032e:
            androidx.constraintlayout.core.e r0 = r1.H1
            androidx.constraintlayout.core.c r0 = r0.G()
            r1.W0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.d.n2():void");
    }

    /* access modifiers changed from: package-private */
    public void q2(ConstraintWidget constraintWidget, int i10) {
        if (i10 == 0) {
            s2(constraintWidget);
        } else if (i10 == 1) {
            x2(constraintWidget);
        }
    }

    public boolean r2(androidx.constraintlayout.core.e eVar) {
        boolean S2 = S2(64);
        g(eVar, S2);
        int size = this.A1.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.A1.get(i10);
            constraintWidget.G1(0, false);
            constraintWidget.G1(1, false);
            if (constraintWidget instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget2 = this.A1.get(i11);
                if (constraintWidget2 instanceof a) {
                    ((a) constraintWidget2).s2();
                }
            }
        }
        this.f6712e2.clear();
        for (int i12 = 0; i12 < size; i12++) {
            ConstraintWidget constraintWidget3 = this.A1.get(i12);
            if (constraintWidget3.f()) {
                if (constraintWidget3 instanceof l) {
                    this.f6712e2.add(constraintWidget3);
                } else {
                    constraintWidget3.g(eVar, S2);
                }
            }
        }
        while (this.f6712e2.size() > 0) {
            int size2 = this.f6712e2.size();
            Iterator<ConstraintWidget> it2 = this.f6712e2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                l lVar = (l) it2.next();
                if (lVar.o2(this.f6712e2)) {
                    lVar.g(eVar, S2);
                    this.f6712e2.remove(lVar);
                    break;
                }
            }
            if (size2 == this.f6712e2.size()) {
                Iterator<ConstraintWidget> it3 = this.f6712e2.iterator();
                while (it3.hasNext()) {
                    it3.next().g(eVar, S2);
                }
                this.f6712e2.clear();
            }
        }
        if (androidx.constraintlayout.core.e.f5582v) {
            HashSet hashSet = new HashSet();
            for (int i13 = 0; i13 < size; i13++) {
                ConstraintWidget constraintWidget4 = this.A1.get(i13);
                if (!constraintWidget4.f()) {
                    hashSet.add(constraintWidget4);
                }
            }
            e(this, eVar, hashSet, H() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            Iterator it4 = hashSet.iterator();
            while (it4.hasNext()) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) it4.next();
                i.a(this, eVar, constraintWidget5);
                constraintWidget5.g(eVar, S2);
            }
        } else {
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget6 = this.A1.get(i14);
                if (constraintWidget6 instanceof d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f6528b0;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.D1(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.Y1(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget6.g(eVar, S2);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.D1(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.Y1(dimensionBehaviour2);
                    }
                } else {
                    i.a(this, eVar, constraintWidget6);
                    if (!constraintWidget6.f()) {
                        constraintWidget6.g(eVar, S2);
                    }
                }
            }
        }
        if (this.M1 > 0) {
            b.b(this, eVar, (ArrayList<ConstraintWidget>) null, 0);
        }
        if (this.N1 > 0) {
            b.b(this, eVar, (ArrayList<ConstraintWidget>) null, 1);
        }
        return true;
    }

    public void t2(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f6711d2;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.f() > this.f6711d2.get().f()) {
            this.f6711d2 = new WeakReference<>(constraintAnchor);
        }
    }

    public void u2(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f6709b2;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.f() > this.f6709b2.get().f()) {
            this.f6709b2 = new WeakReference<>(constraintAnchor);
        }
    }

    /* access modifiers changed from: package-private */
    public void y2(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f6710c2;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.f() > this.f6710c2.get().f()) {
            this.f6710c2 = new WeakReference<>(constraintAnchor);
        }
    }

    /* access modifiers changed from: package-private */
    public void z2(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f6708a2;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.f() > this.f6708a2.get().f()) {
            this.f6708a2 = new WeakReference<>(constraintAnchor);
        }
    }
}
