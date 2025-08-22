package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.f;
import java.util.ArrayList;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f6645a = false;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f6646b = false;

    public static n a(ConstraintWidget constraintWidget, int i10, ArrayList<n> arrayList, n nVar) {
        ConstraintAnchor constraintAnchor;
        int l22;
        int i11 = i10 == 0 ? constraintWidget.S0 : constraintWidget.T0;
        int i12 = 0;
        if (i11 != -1 && (nVar == null || i11 != nVar.f6666b)) {
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList.size()) {
                    break;
                }
                n nVar2 = arrayList.get(i13);
                if (nVar2.f() == i11) {
                    if (nVar != null) {
                        nVar.m(i10, nVar2);
                        arrayList.remove(nVar);
                    }
                    nVar = nVar2;
                } else {
                    i13++;
                }
            }
        } else if (i11 != -1) {
            return nVar;
        }
        if (nVar == null) {
            if ((constraintWidget instanceof androidx.constraintlayout.core.widgets.h) && (l22 = ((androidx.constraintlayout.core.widgets.h) constraintWidget).l2(i10)) != -1) {
                int i14 = 0;
                while (true) {
                    if (i14 >= arrayList.size()) {
                        break;
                    }
                    n nVar3 = arrayList.get(i14);
                    if (nVar3.f() == l22) {
                        nVar = nVar3;
                        break;
                    }
                    i14++;
                }
            }
            if (nVar == null) {
                nVar = new n(i10);
            }
            arrayList.add(nVar);
        }
        if (nVar.a(constraintWidget)) {
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                ConstraintAnchor l23 = fVar.l2();
                if (fVar.m2() == 0) {
                    i12 = 1;
                }
                l23.d(i12, arrayList, nVar);
            }
            int f10 = nVar.f();
            if (i10 == 0) {
                constraintWidget.S0 = f10;
                constraintWidget.Q.d(i10, arrayList, nVar);
                constraintAnchor = constraintWidget.S;
            } else {
                constraintWidget.T0 = f10;
                constraintWidget.R.d(i10, arrayList, nVar);
                constraintWidget.U.d(i10, arrayList, nVar);
                constraintAnchor = constraintWidget.T;
            }
            constraintAnchor.d(i10, arrayList, nVar);
            constraintWidget.X.d(i10, arrayList, nVar);
        }
        return nVar;
    }

    private static n b(ArrayList<n> arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            n nVar = arrayList.get(i11);
            if (i10 == nVar.f6666b) {
                return nVar;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:177:0x035c  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0398  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x039d A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(androidx.constraintlayout.core.widgets.d r16, androidx.constraintlayout.core.widgets.analyzer.b.C0044b r17) {
        /*
            r0 = r16
            java.util.ArrayList r1 = r16.l2()
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L_0x000c:
            if (r4 >= r2) goto L_0x0033
            java.lang.Object r5 = r1.get(r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = r16.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = r16.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = r5.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = r5.j0()
            boolean r6 = d(r6, r7, r8, r9)
            if (r6 != 0) goto L_0x002b
            return r3
        L_0x002b:
            boolean r5 = r5 instanceof androidx.constraintlayout.core.widgets.e
            if (r5 == 0) goto L_0x0030
            return r3
        L_0x0030:
            int r4 = r4 + 1
            goto L_0x000c
        L_0x0033:
            androidx.constraintlayout.core.f r4 = r0.G1
            if (r4 == 0) goto L_0x003e
            long r5 = r4.Q
            r7 = 1
            long r5 = r5 + r7
            r4.Q = r5
        L_0x003e:
            r5 = r3
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
        L_0x0045:
            if (r5 >= r2) goto L_0x011e
            java.lang.Object r13 = r1.get(r5)
            androidx.constraintlayout.core.widgets.ConstraintWidget r13 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r13
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r14 = r16.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r15 = r16.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = r13.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = r13.j0()
            boolean r4 = d(r14, r15, r4, r12)
            if (r4 != 0) goto L_0x006d
            androidx.constraintlayout.core.widgets.analyzer.b$a r4 = r0.f6713f2
            int r12 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6613k
            r14 = r17
            androidx.constraintlayout.core.widgets.d.R2(r3, r13, r14, r4, r12)
            goto L_0x006f
        L_0x006d:
            r14 = r17
        L_0x006f:
            boolean r4 = r13 instanceof androidx.constraintlayout.core.widgets.f
            if (r4 == 0) goto L_0x0098
            r12 = r13
            androidx.constraintlayout.core.widgets.f r12 = (androidx.constraintlayout.core.widgets.f) r12
            int r15 = r12.m2()
            if (r15 != 0) goto L_0x0086
            if (r8 != 0) goto L_0x0083
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x0083:
            r8.add(r12)
        L_0x0086:
            int r15 = r12.m2()
            r3 = 1
            if (r15 != r3) goto L_0x0098
            if (r6 != 0) goto L_0x0095
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r6 = r3
        L_0x0095:
            r6.add(r12)
        L_0x0098:
            boolean r3 = r13 instanceof androidx.constraintlayout.core.widgets.h
            if (r3 == 0) goto L_0x00d9
            boolean r3 = r13 instanceof androidx.constraintlayout.core.widgets.a
            if (r3 == 0) goto L_0x00c2
            r3 = r13
            androidx.constraintlayout.core.widgets.a r3 = (androidx.constraintlayout.core.widgets.a) r3
            int r12 = r3.r2()
            if (r12 != 0) goto L_0x00b3
            if (r7 != 0) goto L_0x00b0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x00b0:
            r7.add(r3)
        L_0x00b3:
            int r12 = r3.r2()
            r15 = 1
            if (r12 != r15) goto L_0x00d9
            if (r9 != 0) goto L_0x00d6
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            goto L_0x00d6
        L_0x00c2:
            r3 = r13
            androidx.constraintlayout.core.widgets.h r3 = (androidx.constraintlayout.core.widgets.h) r3
            if (r7 != 0) goto L_0x00cc
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x00cc:
            r7.add(r3)
            if (r9 != 0) goto L_0x00d6
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L_0x00d6:
            r9.add(r3)
        L_0x00d9:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r13.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.f6494f
            if (r3 != 0) goto L_0x00f6
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r13.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.f6494f
            if (r3 != 0) goto L_0x00f6
            if (r4 != 0) goto L_0x00f6
            boolean r3 = r13 instanceof androidx.constraintlayout.core.widgets.a
            if (r3 != 0) goto L_0x00f6
            if (r10 != 0) goto L_0x00f3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r10 = r3
        L_0x00f3:
            r10.add(r13)
        L_0x00f6:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r13.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.f6494f
            if (r3 != 0) goto L_0x0119
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r13.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.f6494f
            if (r3 != 0) goto L_0x0119
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r13.U
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.f6494f
            if (r3 != 0) goto L_0x0119
            if (r4 != 0) goto L_0x0119
            boolean r3 = r13 instanceof androidx.constraintlayout.core.widgets.a
            if (r3 != 0) goto L_0x0119
            if (r11 != 0) goto L_0x0116
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r11 = r3
        L_0x0116:
            r11.add(r13)
        L_0x0119:
            int r5 = r5 + 1
            r3 = 0
            goto L_0x0045
        L_0x011e:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r6 == 0) goto L_0x013b
            java.util.Iterator r4 = r6.iterator()
        L_0x0129:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x013b
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.f r5 = (androidx.constraintlayout.core.widgets.f) r5
            r6 = 0
            r12 = 0
            a(r5, r12, r3, r6)
            goto L_0x0129
        L_0x013b:
            r6 = 0
            r12 = 0
            if (r7 == 0) goto L_0x015c
            java.util.Iterator r4 = r7.iterator()
        L_0x0143:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x015c
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.h r5 = (androidx.constraintlayout.core.widgets.h) r5
            androidx.constraintlayout.core.widgets.analyzer.n r7 = a(r5, r12, r3, r6)
            r5.k2(r3, r12, r7)
            r7.c(r3)
            r6 = 0
            r12 = 0
            goto L_0x0143
        L_0x015c:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            java.util.HashSet r5 = r4.e()
            if (r5 == 0) goto L_0x0184
            java.util.HashSet r4 = r4.e()
            java.util.Iterator r4 = r4.iterator()
        L_0x0170:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0184
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r5.f6492d
            r6 = 0
            r7 = 0
            a(r5, r7, r3, r6)
            goto L_0x0170
        L_0x0184:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            java.util.HashSet r5 = r4.e()
            if (r5 == 0) goto L_0x01ac
            java.util.HashSet r4 = r4.e()
            java.util.Iterator r4 = r4.iterator()
        L_0x0198:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01ac
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r5.f6492d
            r6 = 0
            r7 = 0
            a(r5, r7, r3, r6)
            goto L_0x0198
        L_0x01ac:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            java.util.HashSet r5 = r4.e()
            if (r5 == 0) goto L_0x01d4
            java.util.HashSet r4 = r4.e()
            java.util.Iterator r4 = r4.iterator()
        L_0x01c0:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01d4
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r5.f6492d
            r6 = 0
            r7 = 0
            a(r5, r7, r3, r6)
            goto L_0x01c0
        L_0x01d4:
            r6 = 0
            r7 = 0
            if (r10 == 0) goto L_0x01ec
            java.util.Iterator r4 = r10.iterator()
        L_0x01dc:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01ec
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            a(r5, r7, r3, r6)
            goto L_0x01dc
        L_0x01ec:
            if (r8 == 0) goto L_0x0203
            java.util.Iterator r4 = r8.iterator()
        L_0x01f2:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0203
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.f r5 = (androidx.constraintlayout.core.widgets.f) r5
            r7 = 1
            a(r5, r7, r3, r6)
            goto L_0x01f2
        L_0x0203:
            r7 = 1
            if (r9 == 0) goto L_0x0223
            java.util.Iterator r4 = r9.iterator()
        L_0x020a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0223
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.h r5 = (androidx.constraintlayout.core.widgets.h) r5
            androidx.constraintlayout.core.widgets.analyzer.n r8 = a(r5, r7, r3, r6)
            r5.k2(r3, r7, r8)
            r8.c(r3)
            r6 = 0
            r7 = 1
            goto L_0x020a
        L_0x0223:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            java.util.HashSet r5 = r4.e()
            if (r5 == 0) goto L_0x024b
            java.util.HashSet r4 = r4.e()
            java.util.Iterator r4 = r4.iterator()
        L_0x0237:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x024b
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r5.f6492d
            r6 = 1
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x0237
        L_0x024b:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            java.util.HashSet r5 = r4.e()
            if (r5 == 0) goto L_0x0273
            java.util.HashSet r4 = r4.e()
            java.util.Iterator r4 = r4.iterator()
        L_0x025f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0273
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r5.f6492d
            r6 = 1
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x025f
        L_0x0273:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            java.util.HashSet r5 = r4.e()
            if (r5 == 0) goto L_0x029b
            java.util.HashSet r4 = r4.e()
            java.util.Iterator r4 = r4.iterator()
        L_0x0287:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x029b
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r5.f6492d
            r6 = 1
            r7 = 0
            a(r5, r6, r3, r7)
            goto L_0x0287
        L_0x029b:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r0.r(r4)
            java.util.HashSet r5 = r4.e()
            if (r5 == 0) goto L_0x02c3
            java.util.HashSet r4 = r4.e()
            java.util.Iterator r4 = r4.iterator()
        L_0x02af:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x02c3
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = (androidx.constraintlayout.core.widgets.ConstraintAnchor) r5
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r5.f6492d
            r6 = 0
            r7 = 1
            a(r5, r7, r3, r6)
            goto L_0x02af
        L_0x02c3:
            r6 = 0
            r7 = 1
            if (r11 == 0) goto L_0x02db
            java.util.Iterator r4 = r11.iterator()
        L_0x02cb:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x02db
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            a(r5, r7, r3, r6)
            goto L_0x02cb
        L_0x02db:
            r4 = 0
        L_0x02dc:
            if (r4 >= r2) goto L_0x0308
            java.lang.Object r5 = r1.get(r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            boolean r7 = r5.Q0()
            if (r7 == 0) goto L_0x0305
            int r7 = r5.S0
            androidx.constraintlayout.core.widgets.analyzer.n r7 = b(r3, r7)
            int r5 = r5.T0
            androidx.constraintlayout.core.widgets.analyzer.n r5 = b(r3, r5)
            if (r7 == 0) goto L_0x0305
            if (r5 == 0) goto L_0x0305
            r8 = 0
            r7.m(r8, r5)
            r8 = 2
            r5.o(r8)
            r3.remove(r7)
        L_0x0305:
            int r4 = r4 + 1
            goto L_0x02dc
        L_0x0308:
            int r1 = r3.size()
            r2 = 1
            if (r1 > r2) goto L_0x0311
            r1 = 0
            return r1
        L_0x0311:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r16.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r1 != r2) goto L_0x0353
            java.util.Iterator r1 = r3.iterator()
            r2 = r6
            r12 = 0
        L_0x031f:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0344
            java.lang.Object r4 = r1.next()
            androidx.constraintlayout.core.widgets.analyzer.n r4 = (androidx.constraintlayout.core.widgets.analyzer.n) r4
            int r5 = r4.g()
            r7 = 1
            if (r5 != r7) goto L_0x0333
            goto L_0x031f
        L_0x0333:
            r5 = 0
            r4.n(r5)
            androidx.constraintlayout.core.e r7 = r16.I2()
            int r7 = r4.l(r7, r5)
            if (r7 <= r12) goto L_0x031f
            r2 = r4
            r12 = r7
            goto L_0x031f
        L_0x0344:
            if (r2 == 0) goto L_0x0353
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r0.D1(r1)
            r0.c2(r12)
            r1 = 1
            r2.n(r1)
            goto L_0x0354
        L_0x0353:
            r2 = r6
        L_0x0354:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r16.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r1 != r4) goto L_0x0398
            java.util.Iterator r1 = r3.iterator()
            r3 = r6
            r12 = 0
        L_0x0362:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0387
            java.lang.Object r4 = r1.next()
            androidx.constraintlayout.core.widgets.analyzer.n r4 = (androidx.constraintlayout.core.widgets.analyzer.n) r4
            int r5 = r4.g()
            if (r5 != 0) goto L_0x0375
            goto L_0x0362
        L_0x0375:
            r5 = 0
            r4.n(r5)
            androidx.constraintlayout.core.e r7 = r16.I2()
            r8 = 1
            int r7 = r4.l(r7, r8)
            if (r7 <= r12) goto L_0x0362
            r3 = r4
            r12 = r7
            goto L_0x0362
        L_0x0387:
            r5 = 0
            r8 = 1
            if (r3 == 0) goto L_0x039a
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r0.Y1(r1)
            r0.y1(r12)
            r3.n(r8)
            r4 = r3
            goto L_0x039b
        L_0x0398:
            r5 = 0
            r8 = 1
        L_0x039a:
            r4 = r6
        L_0x039b:
            if (r2 != 0) goto L_0x03a2
            if (r4 == 0) goto L_0x03a0
            goto L_0x03a2
        L_0x03a0:
            r3 = r5
            goto L_0x03a3
        L_0x03a2:
            r3 = r8
        L_0x03a3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.h.c(androidx.constraintlayout.core.widgets.d, androidx.constraintlayout.core.widgets.analyzer.b$b):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r5, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r6, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r7, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r8) {
        /*
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r1 = 0
            r2 = 1
            if (r7 == r0) goto L_0x0013
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r7 == r3) goto L_0x0013
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            if (r7 != r4) goto L_0x0011
            if (r5 == r3) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r5 = r1
            goto L_0x0014
        L_0x0013:
            r5 = r2
        L_0x0014:
            if (r8 == r0) goto L_0x0023
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r8 == r7) goto L_0x0023
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            if (r8 != r0) goto L_0x0021
            if (r6 == r7) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r6 = r1
            goto L_0x0024
        L_0x0023:
            r6 = r2
        L_0x0024:
            if (r5 != 0) goto L_0x002a
            if (r6 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            return r1
        L_0x002a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.h.d(androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour):boolean");
    }
}
