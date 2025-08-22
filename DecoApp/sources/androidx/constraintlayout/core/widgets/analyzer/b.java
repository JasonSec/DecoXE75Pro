package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.f;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.g;
import androidx.constraintlayout.core.widgets.i;
import androidx.constraintlayout.core.widgets.l;
import java.util.ArrayList;

public class b {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f6602d = false;

    /* renamed from: e  reason: collision with root package name */
    private static final int f6603e = 30;

    /* renamed from: f  reason: collision with root package name */
    public static final int f6604f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f6605g = 1073741824;

    /* renamed from: h  reason: collision with root package name */
    public static final int f6606h = Integer.MIN_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public static final int f6607i = -1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f6608j = -2;

    /* renamed from: k  reason: collision with root package name */
    public static final int f6609k = -3;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<ConstraintWidget> f6610a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private a f6611b = new a();

    /* renamed from: c  reason: collision with root package name */
    private d f6612c;

    public static class a {

        /* renamed from: k  reason: collision with root package name */
        public static int f6613k = 0;

        /* renamed from: l  reason: collision with root package name */
        public static int f6614l = 1;

        /* renamed from: m  reason: collision with root package name */
        public static int f6615m = 2;

        /* renamed from: a  reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f6616a;

        /* renamed from: b  reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f6617b;

        /* renamed from: c  reason: collision with root package name */
        public int f6618c;

        /* renamed from: d  reason: collision with root package name */
        public int f6619d;

        /* renamed from: e  reason: collision with root package name */
        public int f6620e;

        /* renamed from: f  reason: collision with root package name */
        public int f6621f;

        /* renamed from: g  reason: collision with root package name */
        public int f6622g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f6623h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f6624i;

        /* renamed from: j  reason: collision with root package name */
        public int f6625j;
    }

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.b$b  reason: collision with other inner class name */
    public interface C0044b {
        void a();

        void b(ConstraintWidget constraintWidget, a aVar);
    }

    public b(d dVar) {
        this.f6612c = dVar;
    }

    private boolean a(C0044b bVar, ConstraintWidget constraintWidget, int i10) {
        this.f6611b.f6616a = constraintWidget.H();
        this.f6611b.f6617b = constraintWidget.j0();
        this.f6611b.f6618c = constraintWidget.m0();
        this.f6611b.f6619d = constraintWidget.D();
        a aVar = this.f6611b;
        aVar.f6624i = false;
        aVar.f6625j = i10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f6616a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = dimensionBehaviour == dimensionBehaviour2;
        boolean z11 = aVar.f6617b == dimensionBehaviour2;
        boolean z12 = z10 && constraintWidget.f6536f0 > 0.0f;
        boolean z13 = z11 && constraintWidget.f6536f0 > 0.0f;
        if (z12 && constraintWidget.f6573y[0] == 4) {
            aVar.f6616a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z13 && constraintWidget.f6573y[1] == 4) {
            aVar.f6617b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        bVar.b(constraintWidget, aVar);
        constraintWidget.c2(this.f6611b.f6620e);
        constraintWidget.y1(this.f6611b.f6621f);
        constraintWidget.x1(this.f6611b.f6623h);
        constraintWidget.g1(this.f6611b.f6622g);
        a aVar2 = this.f6611b;
        aVar2.f6625j = a.f6613k;
        return aVar2.f6624i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008e, code lost:
        if (r8 != r9) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0095, code lost:
        if (r5.f6536f0 <= 0.0f) goto L_0x0098;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(androidx.constraintlayout.core.widgets.d r13) {
        /*
            r12 = this;
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r0 = r13.A1
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.S2(r1)
            androidx.constraintlayout.core.widgets.analyzer.b$b r2 = r13.G2()
            r3 = 0
            r4 = r3
        L_0x0012:
            if (r4 >= r0) goto L_0x00b0
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r5 = r13.A1
            java.lang.Object r5 = r5.get(r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.f
            if (r6 == 0) goto L_0x0022
            goto L_0x00ac
        L_0x0022:
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.a
            if (r6 == 0) goto L_0x0028
            goto L_0x00ac
        L_0x0028:
            boolean r6 = r5.E0()
            if (r6 == 0) goto L_0x0030
            goto L_0x00ac
        L_0x0030:
            if (r1 == 0) goto L_0x0048
            androidx.constraintlayout.core.widgets.analyzer.k r6 = r5.f6533e
            if (r6 == 0) goto L_0x0048
            androidx.constraintlayout.core.widgets.analyzer.m r7 = r5.f6535f
            if (r7 == 0) goto L_0x0048
            androidx.constraintlayout.core.widgets.analyzer.f r6 = r6.f6595e
            boolean r6 = r6.f6588j
            if (r6 == 0) goto L_0x0048
            androidx.constraintlayout.core.widgets.analyzer.f r6 = r7.f6595e
            boolean r6 = r6.f6588j
            if (r6 == 0) goto L_0x0048
            goto L_0x00ac
        L_0x0048:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = r5.z(r3)
            r7 = 1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = r5.z(r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r6 != r9) goto L_0x0061
            int r10 = r5.f6569w
            if (r10 == r7) goto L_0x0061
            if (r8 != r9) goto L_0x0061
            int r10 = r5.f6571x
            if (r10 == r7) goto L_0x0061
            r10 = r7
            goto L_0x0062
        L_0x0061:
            r10 = r3
        L_0x0062:
            if (r10 != 0) goto L_0x0098
            boolean r11 = r13.S2(r7)
            if (r11 == 0) goto L_0x0098
            boolean r11 = r5 instanceof androidx.constraintlayout.core.widgets.l
            if (r11 != 0) goto L_0x0098
            if (r6 != r9) goto L_0x007d
            int r11 = r5.f6569w
            if (r11 != 0) goto L_0x007d
            if (r8 == r9) goto L_0x007d
            boolean r11 = r5.B0()
            if (r11 != 0) goto L_0x007d
            r10 = r7
        L_0x007d:
            if (r8 != r9) goto L_0x008c
            int r11 = r5.f6571x
            if (r11 != 0) goto L_0x008c
            if (r6 == r9) goto L_0x008c
            boolean r11 = r5.B0()
            if (r11 != 0) goto L_0x008c
            r10 = r7
        L_0x008c:
            if (r6 == r9) goto L_0x0090
            if (r8 != r9) goto L_0x0098
        L_0x0090:
            float r6 = r5.f6536f0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x0098
            goto L_0x0099
        L_0x0098:
            r7 = r10
        L_0x0099:
            if (r7 == 0) goto L_0x009c
            goto L_0x00ac
        L_0x009c:
            int r6 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            r12.a(r2, r5, r6)
            androidx.constraintlayout.core.f r5 = r13.G1
            if (r5 == 0) goto L_0x00ac
            long r6 = r5.f5607c
            r8 = 1
            long r6 = r6 + r8
            r5.f5607c = r6
        L_0x00ac:
            int r4 = r4 + 1
            goto L_0x0012
        L_0x00b0:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.b.b(androidx.constraintlayout.core.widgets.d):void");
    }

    private void c(d dVar, String str, int i10, int i11, int i12) {
        int Q = dVar.Q();
        int P = dVar.P();
        dVar.P1(0);
        dVar.O1(0);
        dVar.c2(i11);
        dVar.y1(i12);
        dVar.P1(Q);
        dVar.O1(P);
        this.f6612c.X2(i10);
        this.f6612c.n2();
    }

    public long d(d dVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19;
        boolean z10;
        int i20;
        int i21;
        boolean z11;
        C0044b bVar;
        int i22;
        int i23;
        int i24;
        boolean z12;
        f fVar;
        d dVar2 = dVar;
        int i25 = i10;
        int i26 = i13;
        int i27 = i15;
        C0044b G2 = dVar.G2();
        int size = dVar2.A1.size();
        int m02 = dVar.m0();
        int D = dVar.D();
        boolean b10 = i.b(i25, 128);
        boolean z13 = b10 || i.b(i25, 64);
        if (z13) {
            int i28 = 0;
            while (true) {
                if (i28 >= size) {
                    break;
                }
                ConstraintWidget constraintWidget = dVar2.A1.get(i28);
                ConstraintWidget.DimensionBehaviour H = constraintWidget.H();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z14 = (H == dimensionBehaviour) && (constraintWidget.j0() == dimensionBehaviour) && constraintWidget.A() > 0.0f;
                if ((!constraintWidget.B0() || !z14) && ((!constraintWidget.D0() || !z14) && !(constraintWidget instanceof l) && !constraintWidget.B0() && !constraintWidget.D0())) {
                    i28++;
                }
            }
            z13 = false;
        }
        if (z13 && (fVar = e.C) != null) {
            fVar.f5609e++;
        }
        boolean z15 = z13 & ((i26 == 1073741824 && i27 == 1073741824) || b10);
        int i29 = 2;
        if (z15) {
            int min = Math.min(dVar.O(), i14);
            int min2 = Math.min(dVar.N(), i16);
            if (i26 == 1073741824 && dVar.m0() != min) {
                dVar2.c2(min);
                dVar.L2();
            }
            if (i27 == 1073741824 && dVar.D() != min2) {
                dVar2.y1(min2);
                dVar.L2();
            }
            if (i26 == 1073741824 && i27 == 1073741824) {
                z10 = dVar2.B2(b10);
                i19 = 2;
            } else {
                boolean C2 = dVar2.C2(b10);
                if (i26 == 1073741824) {
                    C2 &= dVar2.D2(b10, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i27 == 1073741824) {
                    z10 = dVar2.D2(b10, 1) & C2;
                    i19++;
                } else {
                    z10 = C2;
                }
            }
            if (z10) {
                dVar2.i2(i26 == 1073741824, i27 == 1073741824);
            }
        } else {
            z10 = false;
            i19 = 0;
        }
        if (z10 && i19 == 2) {
            return 0;
        }
        int H2 = dVar.H2();
        if (size > 0) {
            b(dVar);
        }
        e(dVar);
        int size2 = this.f6610a.size();
        if (size > 0) {
            c(dVar, "First pass", 0, m02, D);
        }
        if (size2 > 0) {
            ConstraintWidget.DimensionBehaviour H3 = dVar.H();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z16 = H3 == dimensionBehaviour2;
            boolean z17 = dVar.j0() == dimensionBehaviour2;
            int max = Math.max(dVar.m0(), this.f6612c.Q());
            int max2 = Math.max(dVar.D(), this.f6612c.P());
            int i30 = 0;
            boolean z18 = false;
            while (i30 < size2) {
                ConstraintWidget constraintWidget2 = this.f6610a.get(i30);
                if (!(constraintWidget2 instanceof l)) {
                    i22 = H2;
                    i23 = m02;
                    i24 = D;
                } else {
                    int m03 = constraintWidget2.m0();
                    i22 = H2;
                    int D2 = constraintWidget2.D();
                    i24 = D;
                    boolean a10 = a(G2, constraintWidget2, a.f6614l) | z18;
                    f fVar2 = dVar2.G1;
                    i23 = m02;
                    boolean z19 = a10;
                    if (fVar2 != null) {
                        fVar2.f5608d++;
                    }
                    int m04 = constraintWidget2.m0();
                    int D3 = constraintWidget2.D();
                    if (m04 != m03) {
                        constraintWidget2.c2(m04);
                        if (z16 && constraintWidget2.X() > max) {
                            max = Math.max(max, constraintWidget2.X() + constraintWidget2.r(ConstraintAnchor.Type.RIGHT).g());
                        }
                        z12 = true;
                    } else {
                        z12 = z19;
                    }
                    if (D3 != D2) {
                        constraintWidget2.y1(D3);
                        if (z17 && constraintWidget2.v() > max2) {
                            max2 = Math.max(max2, constraintWidget2.v() + constraintWidget2.r(ConstraintAnchor.Type.BOTTOM).g());
                        }
                        z12 = true;
                    }
                    z18 = z12 | ((l) constraintWidget2).y2();
                }
                i30++;
                H2 = i22;
                D = i24;
                m02 = i23;
                i29 = 2;
            }
            int i31 = H2;
            int i32 = m02;
            int i33 = D;
            int i34 = i29;
            int i35 = 0;
            while (i35 < i34) {
                int i36 = 0;
                while (i36 < size2) {
                    ConstraintWidget constraintWidget3 = this.f6610a.get(i36);
                    if ((!(constraintWidget3 instanceof g) || (constraintWidget3 instanceof l)) && !(constraintWidget3 instanceof androidx.constraintlayout.core.widgets.f) && constraintWidget3.l0() != 8 && ((!z15 || !constraintWidget3.f6533e.f6595e.f6588j || !constraintWidget3.f6535f.f6595e.f6588j) && !(constraintWidget3 instanceof l))) {
                        int m05 = constraintWidget3.m0();
                        int D4 = constraintWidget3.D();
                        int t10 = constraintWidget3.t();
                        int i37 = a.f6614l;
                        z11 = z15;
                        if (i35 == 1) {
                            i37 = a.f6615m;
                        }
                        boolean a11 = a(G2, constraintWidget3, i37) | z18;
                        f fVar3 = dVar2.G1;
                        i21 = size2;
                        bVar = G2;
                        if (fVar3 != null) {
                            fVar3.f5608d++;
                        }
                        int m06 = constraintWidget3.m0();
                        int D5 = constraintWidget3.D();
                        if (m06 != m05) {
                            constraintWidget3.c2(m06);
                            if (z16 && constraintWidget3.X() > max) {
                                max = Math.max(max, constraintWidget3.X() + constraintWidget3.r(ConstraintAnchor.Type.RIGHT).g());
                            }
                            a11 = true;
                        }
                        if (D5 != D4) {
                            constraintWidget3.y1(D5);
                            if (z17 && constraintWidget3.v() > max2) {
                                max2 = Math.max(max2, constraintWidget3.v() + constraintWidget3.r(ConstraintAnchor.Type.BOTTOM).g());
                            }
                            a11 = true;
                        }
                        z18 = (!constraintWidget3.q0() || t10 == constraintWidget3.t()) ? a11 : true;
                    } else {
                        z11 = z15;
                        i21 = size2;
                        bVar = G2;
                    }
                    i36++;
                    G2 = bVar;
                    z15 = z11;
                    size2 = i21;
                }
                boolean z20 = z15;
                int i38 = size2;
                C0044b bVar2 = G2;
                if (!z18) {
                    break;
                }
                i35++;
                c(dVar, "intermediate pass", i35, i32, i33);
                G2 = bVar2;
                z15 = z20;
                size2 = i38;
                i34 = 2;
                z18 = false;
            }
            i20 = i31;
        } else {
            i20 = H2;
        }
        dVar2.V2(i20);
        return 0;
    }

    public void e(d dVar) {
        this.f6610a.clear();
        int size = dVar.A1.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = dVar.A1.get(i10);
            ConstraintWidget.DimensionBehaviour H = constraintWidget.H();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (H == dimensionBehaviour || constraintWidget.j0() == dimensionBehaviour) {
                this.f6610a.add(constraintWidget);
            }
        }
        dVar.L2();
    }
}
