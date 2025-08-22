package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.a;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.f;
import java.util.ArrayList;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f6639a = false;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f6640b = false;

    /* renamed from: c  reason: collision with root package name */
    private static b.a f6641c = new b.a();

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f6642d = true;

    /* renamed from: e  reason: collision with root package name */
    private static int f6643e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static int f6644f = 0;

    private static boolean a(int i10, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour H = constraintWidget.H();
        ConstraintWidget.DimensionBehaviour j02 = constraintWidget.j0();
        d dVar = constraintWidget.U() != null ? (d) constraintWidget.U() : null;
        if (dVar != null) {
            ConstraintWidget.DimensionBehaviour H2 = dVar.H();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            ConstraintWidget.DimensionBehaviour j03 = dVar.j0();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z10 = H == dimensionBehaviour5 || constraintWidget.G0() || H == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (H == (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f6569w == 0 && constraintWidget.f6536f0 == 0.0f && constraintWidget.r0(0)) || (H == dimensionBehaviour2 && constraintWidget.f6569w == 1 && constraintWidget.u0(0, constraintWidget.m0()));
        boolean z11 = j02 == dimensionBehaviour5 || constraintWidget.H0() || j02 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (j02 == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f6571x == 0 && constraintWidget.f6536f0 == 0.0f && constraintWidget.r0(1)) || (j02 == dimensionBehaviour && constraintWidget.f6571x == 1 && constraintWidget.u0(1, constraintWidget.D()));
        if (constraintWidget.f6536f0 <= 0.0f || (!z10 && !z11)) {
            return z10 && z11;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0084, code lost:
        r11 = r12.S.f6494f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0094, code lost:
        r11 = r12.Q.f6494f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void b(int r16, androidx.constraintlayout.core.widgets.ConstraintWidget r17, androidx.constraintlayout.core.widgets.analyzer.b.C0044b r18, boolean r19) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r17.z0()
            if (r3 == 0) goto L_0x000d
            return
        L_0x000d:
            int r3 = f6643e
            r4 = 1
            int r3 = r3 + r4
            f6643e = r3
            boolean r3 = r0 instanceof androidx.constraintlayout.core.widgets.d
            if (r3 != 0) goto L_0x002f
            boolean r3 = r17.F0()
            if (r3 == 0) goto L_0x002f
            int r3 = r16 + 1
            boolean r5 = a(r3, r0)
            if (r5 == 0) goto L_0x002f
            androidx.constraintlayout.core.widgets.analyzer.b$a r5 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r5.<init>()
            int r6 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            androidx.constraintlayout.core.widgets.d.R2(r3, r0, r1, r5, r6)
        L_0x002f:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r0.r(r3)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r0.r(r5)
            int r6 = r3.f()
            int r7 = r5.f()
            java.util.HashSet r8 = r3.e()
            r9 = 0
            r10 = 8
            if (r8 == 0) goto L_0x012e
            boolean r8 = r3.o()
            if (r8 == 0) goto L_0x012e
            java.util.HashSet r3 = r3.e()
            java.util.Iterator r3 = r3.iterator()
        L_0x005a:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x012e
            java.lang.Object r8 = r3.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r8
            androidx.constraintlayout.core.widgets.ConstraintWidget r12 = r8.f6492d
            int r13 = r16 + 1
            boolean r14 = a(r13, r12)
            boolean r15 = r12.F0()
            if (r15 == 0) goto L_0x0080
            if (r14 == 0) goto L_0x0080
            androidx.constraintlayout.core.widgets.analyzer.b$a r15 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r15.<init>()
            int r11 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            androidx.constraintlayout.core.widgets.d.R2(r13, r12, r1, r15, r11)
        L_0x0080:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r12.Q
            if (r8 != r11) goto L_0x0090
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r12.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r11.f6494f
            if (r11 == 0) goto L_0x0090
            boolean r11 = r11.o()
            if (r11 != 0) goto L_0x00a0
        L_0x0090:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r12.S
            if (r8 != r11) goto L_0x00a2
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r12.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r11.f6494f
            if (r11 == 0) goto L_0x00a2
            boolean r11 = r11.o()
            if (r11 == 0) goto L_0x00a2
        L_0x00a0:
            r11 = r4
            goto L_0x00a3
        L_0x00a2:
            r11 = 0
        L_0x00a3:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r15 = r12.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r15 != r4) goto L_0x00e6
            if (r14 == 0) goto L_0x00ae
            goto L_0x00e6
        L_0x00ae:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = r12.H()
            if (r8 != r4) goto L_0x00ec
            int r4 = r12.A
            if (r4 < 0) goto L_0x00ec
            int r4 = r12.f6575z
            if (r4 < 0) goto L_0x00ec
            int r4 = r12.l0()
            if (r4 == r10) goto L_0x00ce
            int r4 = r12.f6569w
            if (r4 != 0) goto L_0x00ec
            float r4 = r12.A()
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 != 0) goto L_0x00ec
        L_0x00ce:
            boolean r4 = r12.B0()
            if (r4 != 0) goto L_0x00ec
            boolean r4 = r12.E0()
            if (r4 != 0) goto L_0x00ec
            if (r11 == 0) goto L_0x00ec
            boolean r4 = r12.B0()
            if (r4 != 0) goto L_0x00ec
            g(r13, r0, r1, r12, r2)
            goto L_0x00ec
        L_0x00e6:
            boolean r4 = r12.F0()
            if (r4 == 0) goto L_0x00ef
        L_0x00ec:
            r4 = 1
            goto L_0x005a
        L_0x00ef:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r12.Q
            if (r8 != r4) goto L_0x010a
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r12.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r14.f6494f
            if (r14 != 0) goto L_0x010a
            int r4 = r4.g()
            int r4 = r4 + r6
            int r8 = r12.m0()
            int r8 = r8 + r4
            r12.q1(r4, r8)
        L_0x0106:
            b(r13, r12, r1, r2)
            goto L_0x00ec
        L_0x010a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r12.S
            if (r8 != r14) goto L_0x0122
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r4.f6494f
            if (r4 != 0) goto L_0x0122
            int r4 = r14.g()
            int r4 = r6 - r4
            int r8 = r12.m0()
            int r8 = r4 - r8
            r12.q1(r8, r4)
            goto L_0x0106
        L_0x0122:
            if (r11 == 0) goto L_0x00ec
            boolean r4 = r12.B0()
            if (r4 != 0) goto L_0x00ec
            f(r13, r1, r12, r2)
            goto L_0x00ec
        L_0x012e:
            boolean r3 = r0 instanceof androidx.constraintlayout.core.widgets.f
            if (r3 == 0) goto L_0x0133
            return
        L_0x0133:
            java.util.HashSet r3 = r5.e()
            if (r3 == 0) goto L_0x021e
            boolean r3 = r5.o()
            if (r3 == 0) goto L_0x021e
            java.util.HashSet r3 = r5.e()
            java.util.Iterator r3 = r3.iterator()
        L_0x0147:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x021e
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r4
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r4.f6492d
            r6 = 1
            int r8 = r16 + 1
            boolean r11 = a(r8, r5)
            boolean r12 = r5.F0()
            if (r12 == 0) goto L_0x016e
            if (r11 == 0) goto L_0x016e
            androidx.constraintlayout.core.widgets.analyzer.b$a r12 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r12.<init>()
            int r13 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            androidx.constraintlayout.core.widgets.d.R2(r8, r5, r1, r12, r13)
        L_0x016e:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r5.Q
            if (r4 != r12) goto L_0x017e
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r5.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r12.f6494f
            if (r12 == 0) goto L_0x017e
            boolean r12 = r12.o()
            if (r12 != 0) goto L_0x018e
        L_0x017e:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r5.S
            if (r4 != r12) goto L_0x0190
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r5.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r12.f6494f
            if (r12 == 0) goto L_0x0190
            boolean r12 = r12.o()
            if (r12 == 0) goto L_0x0190
        L_0x018e:
            r12 = r6
            goto L_0x0191
        L_0x0190:
            r12 = 0
        L_0x0191:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = r5.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r14 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r13 != r14) goto L_0x01d5
            if (r11 == 0) goto L_0x019c
            goto L_0x01d5
        L_0x019c:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = r5.H()
            if (r4 != r14) goto L_0x0147
            int r4 = r5.A
            if (r4 < 0) goto L_0x0147
            int r4 = r5.f6575z
            if (r4 < 0) goto L_0x0147
            int r4 = r5.l0()
            if (r4 == r10) goto L_0x01bc
            int r4 = r5.f6569w
            if (r4 != 0) goto L_0x0147
            float r4 = r5.A()
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 != 0) goto L_0x0147
        L_0x01bc:
            boolean r4 = r5.B0()
            if (r4 != 0) goto L_0x0147
            boolean r4 = r5.E0()
            if (r4 != 0) goto L_0x0147
            if (r12 == 0) goto L_0x0147
            boolean r4 = r5.B0()
            if (r4 != 0) goto L_0x0147
            g(r8, r0, r1, r5, r2)
            goto L_0x0147
        L_0x01d5:
            boolean r11 = r5.F0()
            if (r11 == 0) goto L_0x01dd
            goto L_0x0147
        L_0x01dd:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r5.Q
            if (r4 != r11) goto L_0x01f9
            androidx.constraintlayout.core.widgets.ConstraintAnchor r13 = r5.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r13 = r13.f6494f
            if (r13 != 0) goto L_0x01f9
            int r4 = r11.g()
            int r4 = r4 + r7
            int r11 = r5.m0()
            int r11 = r11 + r4
            r5.q1(r4, r11)
        L_0x01f4:
            b(r8, r5, r1, r2)
            goto L_0x0147
        L_0x01f9:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r13 = r5.S
            if (r4 != r13) goto L_0x0211
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r11.f6494f
            if (r4 != 0) goto L_0x0211
            int r4 = r13.g()
            int r4 = r7 - r4
            int r11 = r5.m0()
            int r11 = r4 - r11
            r5.q1(r11, r4)
            goto L_0x01f4
        L_0x0211:
            if (r12 == 0) goto L_0x0147
            boolean r4 = r5.B0()
            if (r4 != 0) goto L_0x0147
            f(r8, r1, r5, r2)
            goto L_0x0147
        L_0x021e:
            r17.N0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.g.b(int, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.b$b, boolean):void");
    }

    public static String c(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("+-(" + i10 + ") ");
        return sb2.toString();
    }

    private static void d(int i10, a aVar, b.C0044b bVar, int i11, boolean z10) {
        if (aVar.m2()) {
            int i12 = i10 + 1;
            if (i11 == 0) {
                b(i12, aVar, bVar, z10);
            } else {
                k(i12, aVar, bVar);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01ce, code lost:
        if (r6.f6492d == r0) goto L_0x01d2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x014c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(androidx.constraintlayout.core.widgets.d r20, androidx.constraintlayout.core.e r21, int r22, int r23, androidx.constraintlayout.core.widgets.c r24, boolean r25, boolean r26, boolean r27) {
        /*
            r0 = 0
            if (r27 == 0) goto L_0x0004
            return r0
        L_0x0004:
            if (r22 != 0) goto L_0x000d
            boolean r1 = r20.G0()
            if (r1 != 0) goto L_0x0014
            return r0
        L_0x000d:
            boolean r1 = r20.H0()
            if (r1 != 0) goto L_0x0014
            return r0
        L_0x0014:
            boolean r1 = r20.O2()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r24.c()
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r24.g()
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r24.e()
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r24.i()
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r24.f()
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r7 = r2.Y
            r7 = r7[r23]
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r3 = r3.Y
            int r8 = r23 + 1
            r3 = r3[r8]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r7.f6494f
            if (r9 == 0) goto L_0x0226
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r3.f6494f
            if (r10 != 0) goto L_0x0040
            goto L_0x0226
        L_0x0040:
            boolean r9 = r9.o()
            if (r9 == 0) goto L_0x0226
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r3.f6494f
            boolean r9 = r9.o()
            if (r9 != 0) goto L_0x0050
            goto L_0x0226
        L_0x0050:
            if (r4 == 0) goto L_0x0226
            if (r5 != 0) goto L_0x0056
            goto L_0x0226
        L_0x0056:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.f6494f
            int r7 = r7.f()
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r9 = r4.Y
            r9 = r9[r23]
            int r9 = r9.g()
            int r7 = r7 + r9
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.f6494f
            int r3 = r3.f()
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r9 = r5.Y
            r9 = r9[r8]
            int r9 = r9.g()
            int r3 = r3 - r9
            int r9 = r3 - r7
            if (r9 > 0) goto L_0x0079
            return r0
        L_0x0079:
            androidx.constraintlayout.core.widgets.analyzer.b$a r10 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r10.<init>()
            r11 = r0
            r12 = r11
            r14 = r12
            r15 = r14
            r13 = r2
        L_0x0083:
            r17 = 0
            r0 = 1
            if (r11 != 0) goto L_0x00ff
            boolean r18 = a(r0, r13)
            r16 = 0
            if (r18 != 0) goto L_0x0091
            return r16
        L_0x0091:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r13.f6528b0
            r0 = r0[r22]
            r18 = r2
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r2) goto L_0x009c
            return r16
        L_0x009c:
            boolean r0 = r13.F0()
            if (r0 == 0) goto L_0x00af
            androidx.constraintlayout.core.widgets.analyzer.b$b r0 = r20.G2()
            int r2 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            r19 = r11
            r11 = 1
            androidx.constraintlayout.core.widgets.d.R2(r11, r13, r0, r10, r2)
            goto L_0x00b1
        L_0x00af:
            r19 = r11
        L_0x00b1:
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r13.Y
            r0 = r0[r23]
            int r0 = r0.g()
            int r15 = r15 + r0
            if (r22 != 0) goto L_0x00c1
            int r0 = r13.m0()
            goto L_0x00c5
        L_0x00c1:
            int r0 = r13.D()
        L_0x00c5:
            int r15 = r15 + r0
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r13.Y
            r0 = r0[r8]
            int r0 = r0.g()
            int r15 = r15 + r0
            int r14 = r14 + 1
            int r0 = r13.l0()
            r2 = 8
            if (r0 == r2) goto L_0x00db
            int r12 = r12 + 1
        L_0x00db:
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r13.Y
            r0 = r0[r8]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.f6494f
            if (r0 == 0) goto L_0x00f4
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.f6492d
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r0.Y
            r2 = r2[r23]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f6494f
            if (r2 == 0) goto L_0x00f4
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r2.f6492d
            if (r2 == r13) goto L_0x00f2
            goto L_0x00f4
        L_0x00f2:
            r17 = r0
        L_0x00f4:
            if (r17 == 0) goto L_0x00fb
            r13 = r17
            r11 = r19
            goto L_0x00fc
        L_0x00fb:
            r11 = 1
        L_0x00fc:
            r2 = r18
            goto L_0x0083
        L_0x00ff:
            r18 = r2
            r0 = 0
            if (r12 != 0) goto L_0x0105
            return r0
        L_0x0105:
            if (r12 == r14) goto L_0x0108
            return r0
        L_0x0108:
            if (r9 >= r15) goto L_0x010b
            return r0
        L_0x010b:
            int r9 = r9 - r15
            r0 = 2
            if (r25 == 0) goto L_0x0114
            int r2 = r12 + 1
            int r9 = r9 / r2
        L_0x0112:
            r2 = 1
            goto L_0x011b
        L_0x0114:
            if (r26 == 0) goto L_0x0112
            if (r12 <= r0) goto L_0x0112
            int r9 = r9 / r12
            r2 = 1
            int r9 = r9 - r2
        L_0x011b:
            if (r12 != r2) goto L_0x014c
            if (r22 != 0) goto L_0x0124
            float r0 = r6.E()
            goto L_0x0128
        L_0x0124:
            float r0 = r6.g0()
        L_0x0128:
            r2 = 1056964608(0x3f000000, float:0.5)
            float r3 = (float) r7
            float r3 = r3 + r2
            float r2 = (float) r9
            float r2 = r2 * r0
            float r3 = r3 + r2
            int r0 = (int) r3
            if (r22 != 0) goto L_0x013b
            int r2 = r4.m0()
            int r2 = r2 + r0
            r4.q1(r0, r2)
            goto L_0x0143
        L_0x013b:
            int r2 = r4.D()
            int r2 = r2 + r0
            r4.t1(r0, r2)
        L_0x0143:
            androidx.constraintlayout.core.widgets.analyzer.b$b r0 = r20.G2()
            r2 = 1
            b(r2, r4, r0, r1)
            return r2
        L_0x014c:
            if (r25 == 0) goto L_0x01da
            int r7 = r7 + r9
            r0 = r18
            r3 = 0
        L_0x0152:
            if (r3 != 0) goto L_0x0225
            int r4 = r0.l0()
            r5 = 8
            if (r4 != r5) goto L_0x0177
            if (r22 != 0) goto L_0x0169
            r0.q1(r7, r7)
            androidx.constraintlayout.core.widgets.analyzer.b$b r4 = r20.G2()
            b(r2, r0, r4, r1)
            goto L_0x0173
        L_0x0169:
            r0.t1(r7, r7)
            androidx.constraintlayout.core.widgets.analyzer.b$b r4 = r20.G2()
            k(r2, r0, r4)
        L_0x0173:
            r2 = r21
            r4 = 0
            goto L_0x01b7
        L_0x0177:
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r0.Y
            r2 = r2[r23]
            int r2 = r2.g()
            int r7 = r7 + r2
            if (r22 != 0) goto L_0x0197
            int r2 = r0.m0()
            int r2 = r2 + r7
            r0.q1(r7, r2)
            androidx.constraintlayout.core.widgets.analyzer.b$b r2 = r20.G2()
            r4 = 1
            b(r4, r0, r2, r1)
            int r2 = r0.m0()
            goto L_0x01ab
        L_0x0197:
            r4 = 1
            int r2 = r0.D()
            int r2 = r2 + r7
            r0.t1(r7, r2)
            androidx.constraintlayout.core.widgets.analyzer.b$b r2 = r20.G2()
            k(r4, r0, r2)
            int r2 = r0.D()
        L_0x01ab:
            int r7 = r7 + r2
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r0.Y
            r2 = r2[r8]
            int r2 = r2.g()
            int r7 = r7 + r2
            int r7 = r7 + r9
            goto L_0x0173
        L_0x01b7:
            r0.g(r2, r4)
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r4 = r0.Y
            r4 = r4[r8]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r4.f6494f
            if (r4 == 0) goto L_0x01d0
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r4.f6492d
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r6 = r4.Y
            r6 = r6[r23]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r6.f6494f
            if (r6 == 0) goto L_0x01d0
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r6.f6492d
            if (r6 == r0) goto L_0x01d2
        L_0x01d0:
            r4 = r17
        L_0x01d2:
            if (r4 == 0) goto L_0x01d6
            r0 = r4
            goto L_0x01d7
        L_0x01d6:
            r3 = 1
        L_0x01d7:
            r2 = 1
            goto L_0x0152
        L_0x01da:
            if (r26 == 0) goto L_0x0224
            if (r12 != r0) goto L_0x0222
            if (r22 != 0) goto L_0x0201
            int r0 = r4.m0()
            int r0 = r0 + r7
            r4.q1(r7, r0)
            int r0 = r5.m0()
            int r0 = r3 - r0
            r5.q1(r0, r3)
            androidx.constraintlayout.core.widgets.analyzer.b$b r0 = r20.G2()
            r2 = 1
            b(r2, r4, r0, r1)
            androidx.constraintlayout.core.widgets.analyzer.b$b r0 = r20.G2()
            b(r2, r5, r0, r1)
            goto L_0x0221
        L_0x0201:
            r2 = 1
            int r0 = r4.D()
            int r0 = r0 + r7
            r4.t1(r7, r0)
            int r0 = r5.D()
            int r0 = r3 - r0
            r5.t1(r0, r3)
            androidx.constraintlayout.core.widgets.analyzer.b$b r0 = r20.G2()
            k(r2, r4, r0)
            androidx.constraintlayout.core.widgets.analyzer.b$b r0 = r20.G2()
            k(r2, r5, r0)
        L_0x0221:
            return r2
        L_0x0222:
            r0 = 0
            return r0
        L_0x0224:
            r2 = 1
        L_0x0225:
            return r2
        L_0x0226:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.g.e(androidx.constraintlayout.core.widgets.d, androidx.constraintlayout.core.e, int, int, androidx.constraintlayout.core.widgets.c, boolean, boolean, boolean):boolean");
    }

    private static void f(int i10, b.C0044b bVar, ConstraintWidget constraintWidget, boolean z10) {
        float E = constraintWidget.E();
        int f10 = constraintWidget.Q.f6494f.f();
        int f11 = constraintWidget.S.f6494f.f();
        int g10 = constraintWidget.Q.g() + f10;
        int g11 = f11 - constraintWidget.S.g();
        if (f10 == f11) {
            E = 0.5f;
        } else {
            f10 = g10;
            f11 = g11;
        }
        int m02 = constraintWidget.m0();
        int i11 = (f11 - f10) - m02;
        if (f10 > f11) {
            i11 = (f10 - f11) - m02;
        }
        int i12 = ((int) (i11 > 0 ? (E * ((float) i11)) + 0.5f : E * ((float) i11))) + f10;
        int i13 = i12 + m02;
        if (f10 > f11) {
            i13 = i12 - m02;
        }
        constraintWidget.q1(i12, i13);
        b(i10 + 1, constraintWidget, bVar, z10);
    }

    private static void g(int i10, ConstraintWidget constraintWidget, b.C0044b bVar, ConstraintWidget constraintWidget2, boolean z10) {
        float E = constraintWidget2.E();
        int f10 = constraintWidget2.Q.f6494f.f() + constraintWidget2.Q.g();
        int f11 = constraintWidget2.S.f6494f.f() - constraintWidget2.S.g();
        if (f11 >= f10) {
            int m02 = constraintWidget2.m0();
            if (constraintWidget2.l0() != 8) {
                int i11 = constraintWidget2.f6569w;
                if (i11 == 2) {
                    if (!(constraintWidget instanceof d)) {
                        constraintWidget = constraintWidget.U();
                    }
                    m02 = (int) (constraintWidget2.E() * 0.5f * ((float) constraintWidget.m0()));
                } else if (i11 == 0) {
                    m02 = f11 - f10;
                }
                m02 = Math.max(constraintWidget2.f6575z, m02);
                int i12 = constraintWidget2.A;
                if (i12 > 0) {
                    m02 = Math.min(i12, m02);
                }
            }
            int i13 = f10 + ((int) ((E * ((float) ((f11 - f10) - m02))) + 0.5f));
            constraintWidget2.q1(i13, m02 + i13);
            b(i10 + 1, constraintWidget2, bVar, z10);
        }
    }

    private static void h(int i10, b.C0044b bVar, ConstraintWidget constraintWidget) {
        float g02 = constraintWidget.g0();
        int f10 = constraintWidget.R.f6494f.f();
        int f11 = constraintWidget.T.f6494f.f();
        int g10 = constraintWidget.R.g() + f10;
        int g11 = f11 - constraintWidget.T.g();
        if (f10 == f11) {
            g02 = 0.5f;
        } else {
            f10 = g10;
            f11 = g11;
        }
        int D = constraintWidget.D();
        int i11 = (f11 - f10) - D;
        if (f10 > f11) {
            i11 = (f10 - f11) - D;
        }
        int i12 = (int) (i11 > 0 ? (g02 * ((float) i11)) + 0.5f : g02 * ((float) i11));
        int i13 = f10 + i12;
        int i14 = i13 + D;
        if (f10 > f11) {
            i13 = f10 - i12;
            i14 = i13 - D;
        }
        constraintWidget.t1(i13, i14);
        k(i10 + 1, constraintWidget, bVar);
    }

    private static void i(int i10, ConstraintWidget constraintWidget, b.C0044b bVar, ConstraintWidget constraintWidget2) {
        float g02 = constraintWidget2.g0();
        int f10 = constraintWidget2.R.f6494f.f() + constraintWidget2.R.g();
        int f11 = constraintWidget2.T.f6494f.f() - constraintWidget2.T.g();
        if (f11 >= f10) {
            int D = constraintWidget2.D();
            if (constraintWidget2.l0() != 8) {
                int i11 = constraintWidget2.f6571x;
                if (i11 == 2) {
                    if (!(constraintWidget instanceof d)) {
                        constraintWidget = constraintWidget.U();
                    }
                    D = (int) (g02 * 0.5f * ((float) constraintWidget.D()));
                } else if (i11 == 0) {
                    D = f11 - f10;
                }
                D = Math.max(constraintWidget2.C, D);
                int i12 = constraintWidget2.D;
                if (i12 > 0) {
                    D = Math.min(i12, D);
                }
            }
            int i13 = f10 + ((int) ((g02 * ((float) ((f11 - f10) - D))) + 0.5f));
            constraintWidget2.t1(i13, D + i13);
            k(i10 + 1, constraintWidget2, bVar);
        }
    }

    public static void j(d dVar, b.C0044b bVar) {
        int q22;
        int q23;
        ConstraintWidget.DimensionBehaviour H = dVar.H();
        ConstraintWidget.DimensionBehaviour j02 = dVar.j0();
        f6643e = 0;
        f6644f = 0;
        dVar.V0();
        ArrayList<ConstraintWidget> l22 = dVar.l2();
        int size = l22.size();
        for (int i10 = 0; i10 < size; i10++) {
            l22.get(i10).V0();
        }
        boolean O2 = dVar.O2();
        if (H == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.q1(0, dVar.m0());
        } else {
            dVar.r1(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = l22.get(i11);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.m2() == 1) {
                    if (fVar.n2() != -1) {
                        q23 = fVar.n2();
                    } else if (fVar.p2() == -1 || !dVar.G0()) {
                        if (dVar.G0()) {
                            q23 = (int) ((fVar.q2() * ((float) dVar.m0())) + 0.5f);
                        }
                        z10 = true;
                    } else {
                        q23 = dVar.m0() - fVar.p2();
                    }
                    fVar.v2(q23);
                    z10 = true;
                }
            } else if ((constraintWidget instanceof a) && ((a) constraintWidget).r2() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                ConstraintWidget constraintWidget2 = l22.get(i12);
                if (constraintWidget2 instanceof f) {
                    f fVar2 = (f) constraintWidget2;
                    if (fVar2.m2() == 1) {
                        b(0, fVar2, bVar, O2);
                    }
                }
            }
        }
        b(0, dVar, bVar, O2);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                ConstraintWidget constraintWidget3 = l22.get(i13);
                if (constraintWidget3 instanceof a) {
                    a aVar = (a) constraintWidget3;
                    if (aVar.r2() == 0) {
                        d(0, aVar, bVar, 0, O2);
                    }
                }
            }
        }
        if (j02 == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.t1(0, dVar.D());
        } else {
            dVar.s1(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            ConstraintWidget constraintWidget4 = l22.get(i14);
            if (constraintWidget4 instanceof f) {
                f fVar3 = (f) constraintWidget4;
                if (fVar3.m2() == 0) {
                    if (fVar3.n2() != -1) {
                        q22 = fVar3.n2();
                    } else if (fVar3.p2() == -1 || !dVar.H0()) {
                        if (dVar.H0()) {
                            q22 = (int) ((fVar3.q2() * ((float) dVar.D())) + 0.5f);
                        }
                        z12 = true;
                    } else {
                        q22 = dVar.D() - fVar3.p2();
                    }
                    fVar3.v2(q22);
                    z12 = true;
                }
            } else if ((constraintWidget4 instanceof a) && ((a) constraintWidget4).r2() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                ConstraintWidget constraintWidget5 = l22.get(i15);
                if (constraintWidget5 instanceof f) {
                    f fVar4 = (f) constraintWidget5;
                    if (fVar4.m2() == 0) {
                        k(1, fVar4, bVar);
                    }
                }
            }
        }
        k(0, dVar, bVar);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                ConstraintWidget constraintWidget6 = l22.get(i16);
                if (constraintWidget6 instanceof a) {
                    a aVar2 = (a) constraintWidget6;
                    if (aVar2.r2() == 1) {
                        d(0, aVar2, bVar, 1, O2);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            ConstraintWidget constraintWidget7 = l22.get(i17);
            if (constraintWidget7.F0() && a(0, constraintWidget7)) {
                d.R2(0, constraintWidget7, bVar, f6641c, b.a.f6613k);
                if (!(constraintWidget7 instanceof f)) {
                    b(0, constraintWidget7, bVar, O2);
                } else if (((f) constraintWidget7).m2() != 0) {
                    b(0, constraintWidget7, bVar, O2);
                }
                k(0, constraintWidget7, bVar);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0082, code lost:
        r14 = r11.T.f6494f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0092, code lost:
        r14 = r11.R.f6494f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void k(int r16, androidx.constraintlayout.core.widgets.ConstraintWidget r17, androidx.constraintlayout.core.widgets.analyzer.b.C0044b r18) {
        /*
            r0 = r17
            r1 = r18
            boolean r2 = r17.L0()
            if (r2 == 0) goto L_0x000b
            return
        L_0x000b:
            int r2 = f6644f
            r3 = 1
            int r2 = r2 + r3
            f6644f = r2
            boolean r2 = r0 instanceof androidx.constraintlayout.core.widgets.d
            if (r2 != 0) goto L_0x002d
            boolean r2 = r17.F0()
            if (r2 == 0) goto L_0x002d
            int r2 = r16 + 1
            boolean r4 = a(r2, r0)
            if (r4 == 0) goto L_0x002d
            androidx.constraintlayout.core.widgets.analyzer.b$a r4 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r4.<init>()
            int r5 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            androidx.constraintlayout.core.widgets.d.R2(r2, r0, r1, r4, r5)
        L_0x002d:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r0.r(r2)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            int r5 = r2.f()
            int r6 = r4.f()
            java.util.HashSet r7 = r2.e()
            r8 = 0
            r9 = 8
            if (r7 == 0) goto L_0x012e
            boolean r7 = r2.o()
            if (r7 == 0) goto L_0x012e
            java.util.HashSet r2 = r2.e()
            java.util.Iterator r2 = r2.iterator()
        L_0x0058:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x012e
            java.lang.Object r7 = r2.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r7
            androidx.constraintlayout.core.widgets.ConstraintWidget r11 = r7.f6492d
            int r12 = r16 + 1
            boolean r13 = a(r12, r11)
            boolean r14 = r11.F0()
            if (r14 == 0) goto L_0x007e
            if (r13 == 0) goto L_0x007e
            androidx.constraintlayout.core.widgets.analyzer.b$a r14 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r14.<init>()
            int r15 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            androidx.constraintlayout.core.widgets.d.R2(r12, r11, r1, r14, r15)
        L_0x007e:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r11.R
            if (r7 != r14) goto L_0x008e
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r11.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r14.f6494f
            if (r14 == 0) goto L_0x008e
            boolean r14 = r14.o()
            if (r14 != 0) goto L_0x009e
        L_0x008e:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r11.T
            if (r7 != r14) goto L_0x00a0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r11.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r14 = r14.f6494f
            if (r14 == 0) goto L_0x00a0
            boolean r14 = r14.o()
            if (r14 == 0) goto L_0x00a0
        L_0x009e:
            r14 = r3
            goto L_0x00a1
        L_0x00a0:
            r14 = 0
        L_0x00a1:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r15 = r11.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r15 != r10) goto L_0x00e5
            if (r13 == 0) goto L_0x00ac
            goto L_0x00e5
        L_0x00ac:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = r11.j0()
            if (r7 != r10) goto L_0x0058
            int r7 = r11.D
            if (r7 < 0) goto L_0x0058
            int r7 = r11.C
            if (r7 < 0) goto L_0x0058
            int r7 = r11.l0()
            if (r7 == r9) goto L_0x00cc
            int r7 = r11.f6571x
            if (r7 != 0) goto L_0x0058
            float r7 = r11.A()
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L_0x0058
        L_0x00cc:
            boolean r7 = r11.D0()
            if (r7 != 0) goto L_0x0058
            boolean r7 = r11.E0()
            if (r7 != 0) goto L_0x0058
            if (r14 == 0) goto L_0x0058
            boolean r7 = r11.D0()
            if (r7 != 0) goto L_0x0058
            i(r12, r0, r1, r11)
            goto L_0x0058
        L_0x00e5:
            boolean r10 = r11.F0()
            if (r10 == 0) goto L_0x00ed
            goto L_0x0058
        L_0x00ed:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r11.R
            if (r7 != r10) goto L_0x0109
            androidx.constraintlayout.core.widgets.ConstraintAnchor r13 = r11.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r13 = r13.f6494f
            if (r13 != 0) goto L_0x0109
            int r7 = r10.g()
            int r7 = r7 + r5
            int r10 = r11.D()
            int r10 = r10 + r7
            r11.t1(r7, r10)
        L_0x0104:
            k(r12, r11, r1)
            goto L_0x0058
        L_0x0109:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r13 = r11.T
            if (r7 != r13) goto L_0x0121
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r10.f6494f
            if (r7 != 0) goto L_0x0121
            int r7 = r13.g()
            int r7 = r5 - r7
            int r10 = r11.D()
            int r10 = r7 - r10
            r11.t1(r10, r7)
            goto L_0x0104
        L_0x0121:
            if (r14 == 0) goto L_0x0058
            boolean r7 = r11.D0()
            if (r7 != 0) goto L_0x0058
            h(r12, r1, r11)
            goto L_0x0058
        L_0x012e:
            boolean r2 = r0 instanceof androidx.constraintlayout.core.widgets.f
            if (r2 == 0) goto L_0x0133
            return
        L_0x0133:
            java.util.HashSet r2 = r4.e()
            if (r2 == 0) goto L_0x021d
            boolean r2 = r4.o()
            if (r2 == 0) goto L_0x021d
            java.util.HashSet r2 = r4.e()
            java.util.Iterator r2 = r2.iterator()
        L_0x0147:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x021d
            java.lang.Object r4 = r2.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r4
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r4.f6492d
            int r7 = r16 + 1
            boolean r10 = a(r7, r5)
            boolean r11 = r5.F0()
            if (r11 == 0) goto L_0x016d
            if (r10 == 0) goto L_0x016d
            androidx.constraintlayout.core.widgets.analyzer.b$a r11 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r11.<init>()
            int r12 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            androidx.constraintlayout.core.widgets.d.R2(r7, r5, r1, r11, r12)
        L_0x016d:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r5.R
            if (r4 != r11) goto L_0x017d
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r5.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r11.f6494f
            if (r11 == 0) goto L_0x017d
            boolean r11 = r11.o()
            if (r11 != 0) goto L_0x018d
        L_0x017d:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r5.T
            if (r4 != r11) goto L_0x018f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r5.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r11.f6494f
            if (r11 == 0) goto L_0x018f
            boolean r11 = r11.o()
            if (r11 == 0) goto L_0x018f
        L_0x018d:
            r11 = r3
            goto L_0x0190
        L_0x018f:
            r11 = 0
        L_0x0190:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = r5.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r12 != r13) goto L_0x01d4
            if (r10 == 0) goto L_0x019b
            goto L_0x01d4
        L_0x019b:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = r5.j0()
            if (r4 != r13) goto L_0x0147
            int r4 = r5.D
            if (r4 < 0) goto L_0x0147
            int r4 = r5.C
            if (r4 < 0) goto L_0x0147
            int r4 = r5.l0()
            if (r4 == r9) goto L_0x01bb
            int r4 = r5.f6571x
            if (r4 != 0) goto L_0x0147
            float r4 = r5.A()
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x0147
        L_0x01bb:
            boolean r4 = r5.D0()
            if (r4 != 0) goto L_0x0147
            boolean r4 = r5.E0()
            if (r4 != 0) goto L_0x0147
            if (r11 == 0) goto L_0x0147
            boolean r4 = r5.D0()
            if (r4 != 0) goto L_0x0147
            i(r7, r0, r1, r5)
            goto L_0x0147
        L_0x01d4:
            boolean r10 = r5.F0()
            if (r10 == 0) goto L_0x01dc
            goto L_0x0147
        L_0x01dc:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r5.R
            if (r4 != r10) goto L_0x01f8
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r5.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r12.f6494f
            if (r12 != 0) goto L_0x01f8
            int r4 = r10.g()
            int r4 = r4 + r6
            int r10 = r5.D()
            int r10 = r10 + r4
            r5.t1(r4, r10)
        L_0x01f3:
            k(r7, r5, r1)
            goto L_0x0147
        L_0x01f8:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r5.T
            if (r4 != r12) goto L_0x0210
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r10.f6494f
            if (r4 != 0) goto L_0x0210
            int r4 = r12.g()
            int r4 = r6 - r4
            int r10 = r5.D()
            int r10 = r4 - r10
            r5.t1(r10, r4)
            goto L_0x01f3
        L_0x0210:
            if (r11 == 0) goto L_0x0147
            boolean r4 = r5.D0()
            if (r4 != 0) goto L_0x0147
            h(r7, r1, r5)
            goto L_0x0147
        L_0x021d:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r0.r(r2)
            java.util.HashSet r4 = r2.e()
            if (r4 == 0) goto L_0x0282
            boolean r4 = r2.o()
            if (r4 == 0) goto L_0x0282
            int r4 = r2.f()
            java.util.HashSet r2 = r2.e()
            java.util.Iterator r2 = r2.iterator()
        L_0x023b:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0282
            java.lang.Object r5 = r2.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r5.f6492d
            int r7 = r16 + 1
            boolean r8 = a(r7, r6)
            boolean r9 = r6.F0()
            if (r9 == 0) goto L_0x0261
            if (r8 == 0) goto L_0x0261
            androidx.constraintlayout.core.widgets.analyzer.b$a r9 = new androidx.constraintlayout.core.widgets.analyzer.b$a
            r9.<init>()
            int r10 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            androidx.constraintlayout.core.widgets.d.R2(r7, r6, r1, r9, r10)
        L_0x0261:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = r6.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r9 != r10) goto L_0x026b
            if (r8 == 0) goto L_0x023b
        L_0x026b:
            boolean r8 = r6.F0()
            if (r8 == 0) goto L_0x0272
            goto L_0x023b
        L_0x0272:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r6.U
            if (r5 != r8) goto L_0x023b
            int r5 = r5.g()
            int r5 = r5 + r4
            r6.o1(r5)
            k(r7, r6, r1)
            goto L_0x023b
        L_0x0282:
            r17.O0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.g.k(int, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.b$b):void");
    }
}
