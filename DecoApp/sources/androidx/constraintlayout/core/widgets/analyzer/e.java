package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.a;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.f;
import androidx.constraintlayout.core.widgets.h;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class e {

    /* renamed from: j  reason: collision with root package name */
    private static final boolean f6628j = true;

    /* renamed from: a  reason: collision with root package name */
    private d f6629a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f6630b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6631c = true;

    /* renamed from: d  reason: collision with root package name */
    private d f6632d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<WidgetRun> f6633e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<l> f6634f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private b.C0044b f6635g = null;

    /* renamed from: h  reason: collision with root package name */
    private b.a f6636h = new b.a();

    /* renamed from: i  reason: collision with root package name */
    ArrayList<l> f6637i = new ArrayList<>();

    public e(d dVar) {
        this.f6629a = dVar;
        this.f6632d = dVar;
    }

    private void a(DependencyNode dependencyNode, int i10, int i11, DependencyNode dependencyNode2, ArrayList<l> arrayList, l lVar) {
        WidgetRun widgetRun = dependencyNode.f6582d;
        if (widgetRun.f6593c == null) {
            d dVar = this.f6629a;
            if (widgetRun != dVar.f6533e && widgetRun != dVar.f6535f) {
                if (lVar == null) {
                    lVar = new l(widgetRun, i11);
                    arrayList.add(lVar);
                }
                widgetRun.f6593c = lVar;
                lVar.a(widgetRun);
                for (d next : widgetRun.f6598h.f6589k) {
                    if (next instanceof DependencyNode) {
                        a((DependencyNode) next, i10, 0, dependencyNode2, arrayList, lVar);
                    }
                }
                for (d next2 : widgetRun.f6599i.f6589k) {
                    if (next2 instanceof DependencyNode) {
                        a((DependencyNode) next2, i10, 1, dependencyNode2, arrayList, lVar);
                    }
                }
                if (i10 == 1 && (widgetRun instanceof m)) {
                    for (d next3 : ((m) widgetRun).f6660k.f6589k) {
                        if (next3 instanceof DependencyNode) {
                            a((DependencyNode) next3, i10, 2, dependencyNode2, arrayList, lVar);
                        }
                    }
                }
                for (DependencyNode next4 : widgetRun.f6598h.f6590l) {
                    if (next4 == dependencyNode2) {
                        lVar.f6654b = true;
                    }
                    a(next4, i10, 0, dependencyNode2, arrayList, lVar);
                }
                for (DependencyNode next5 : widgetRun.f6599i.f6590l) {
                    if (next5 == dependencyNode2) {
                        lVar.f6654b = true;
                    }
                    a(next5, i10, 1, dependencyNode2, arrayList, lVar);
                }
                if (i10 == 1 && (widgetRun instanceof m)) {
                    for (DependencyNode a10 : ((m) widgetRun).f6660k.f6590l) {
                        a(a10, i10, 2, dependencyNode2, arrayList, lVar);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:127:0x01cb, code lost:
        r4 = r0.f6528b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0074, code lost:
        if (r2.f6571x == 0) goto L_0x0065;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean b(androidx.constraintlayout.core.widgets.d r17) {
        /*
            r16 = this;
            r0 = r17
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r1 = r0.A1
            java.util.Iterator r1 = r1.iterator()
        L_0x0008:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x0258
            java.lang.Object r2 = r1.next()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r2.f6528b0
            r5 = r4[r3]
            r10 = 1
            r4 = r4[r10]
            int r6 = r2.l0()
            r7 = 8
            if (r6 != r7) goto L_0x0027
        L_0x0024:
            r2.f6525a = r10
            goto L_0x0008
        L_0x0027:
            float r6 = r2.B
            r11 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            r7 = 2
            if (r6 >= 0) goto L_0x0036
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 != r6) goto L_0x0036
            r2.f6569w = r7
        L_0x0036:
            float r6 = r2.E
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 >= 0) goto L_0x0042
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r4 != r6) goto L_0x0042
            r2.f6571x = r7
        L_0x0042:
            float r6 = r2.A()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r8 = 3
            if (r6 <= 0) goto L_0x0077
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 != r6) goto L_0x005b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r4 == r9) goto L_0x0058
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r4 != r9) goto L_0x005b
        L_0x0058:
            r2.f6569w = r8
            goto L_0x0077
        L_0x005b:
            if (r4 != r6) goto L_0x0068
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r5 == r9) goto L_0x0065
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r5 != r9) goto L_0x0068
        L_0x0065:
            r2.f6571x = r8
            goto L_0x0077
        L_0x0068:
            if (r5 != r6) goto L_0x0077
            if (r4 != r6) goto L_0x0077
            int r6 = r2.f6569w
            if (r6 != 0) goto L_0x0072
            r2.f6569w = r8
        L_0x0072:
            int r6 = r2.f6571x
            if (r6 != 0) goto L_0x0077
            goto L_0x0065
        L_0x0077:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 != r6) goto L_0x008d
            int r9 = r2.f6569w
            if (r9 != r10) goto L_0x008d
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r2.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r9.f6494f
            if (r9 == 0) goto L_0x008b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r2.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r9.f6494f
            if (r9 != 0) goto L_0x008d
        L_0x008b:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
        L_0x008d:
            r9 = r5
            if (r4 != r6) goto L_0x00a2
            int r5 = r2.f6571x
            if (r5 != r10) goto L_0x00a2
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r2.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r5.f6494f
            if (r5 == 0) goto L_0x00a0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r2.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r5.f6494f
            if (r5 != 0) goto L_0x00a2
        L_0x00a0:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
        L_0x00a2:
            r12 = r4
            androidx.constraintlayout.core.widgets.analyzer.k r4 = r2.f6533e
            r4.f6594d = r9
            int r5 = r2.f6569w
            r4.f6591a = r5
            androidx.constraintlayout.core.widgets.analyzer.m r4 = r2.f6535f
            r4.f6594d = r12
            int r13 = r2.f6571x
            r4.f6591a = r13
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            if (r9 == r4) goto L_0x00bf
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r14 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r9 == r14) goto L_0x00bf
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r14 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r9 != r14) goto L_0x00cb
        L_0x00bf:
            if (r12 == r4) goto L_0x0204
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r14 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r12 == r14) goto L_0x0204
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r14 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r12 != r14) goto L_0x00cb
            goto L_0x0204
        L_0x00cb:
            r14 = 1056964608(0x3f000000, float:0.5)
            if (r9 != r6) goto L_0x0141
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r15 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r12 == r15) goto L_0x00d7
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r12 != r11) goto L_0x0141
        L_0x00d7:
            if (r5 != r8) goto L_0x00f7
            if (r12 != r15) goto L_0x00e5
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r15
            r8 = r15
            r4.r(r5, r6, r7, r8, r9)
        L_0x00e5:
            int r9 = r2.D()
            float r3 = (float) r9
            float r4 = r2.f6536f0
            float r3 = r3 * r4
            float r3 = r3 + r14
            int r7 = (int) r3
        L_0x00ef:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
        L_0x00f1:
            r4 = r16
            r5 = r2
            r6 = r8
            goto L_0x023d
        L_0x00f7:
            if (r5 != r10) goto L_0x010f
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r15
            r8 = r12
            r4.r(r5, r6, r7, r8, r9)
            androidx.constraintlayout.core.widgets.analyzer.k r3 = r2.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r3 = r3.f6595e
            int r2 = r2.m0()
        L_0x010b:
            r3.f6638m = r2
            goto L_0x0008
        L_0x010f:
            if (r5 != r7) goto L_0x012a
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r11 = r0.f6528b0
            r11 = r11[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r15 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r11 == r15) goto L_0x011b
            if (r11 != r4) goto L_0x0141
        L_0x011b:
            float r3 = r2.B
            int r4 = r17.m0()
            float r4 = (float) r4
            float r3 = r3 * r4
            float r3 = r3 + r14
            int r7 = (int) r3
            int r9 = r2.D()
            goto L_0x013a
        L_0x012a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r11 = r2.Y
            r7 = r11[r3]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.f6494f
            if (r7 == 0) goto L_0x0138
            r7 = r11[r10]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.f6494f
            if (r7 != 0) goto L_0x0141
        L_0x0138:
            r7 = 0
            r9 = 0
        L_0x013a:
            r4 = r16
            r5 = r2
            r6 = r15
        L_0x013e:
            r8 = r12
            goto L_0x023d
        L_0x0141:
            if (r12 != r6) goto L_0x01bd
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r9 == r11) goto L_0x014b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r9 != r7) goto L_0x01bd
        L_0x014b:
            if (r13 != r8) goto L_0x016f
            if (r9 != r11) goto L_0x0159
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r11
            r8 = r11
            r4.r(r5, r6, r7, r8, r9)
        L_0x0159:
            int r7 = r2.m0()
            float r3 = r2.f6536f0
            int r4 = r2.B()
            r5 = -1
            if (r4 != r5) goto L_0x016a
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = r4 / r3
        L_0x016a:
            float r4 = (float) r7
            float r4 = r4 * r3
            float r4 = r4 + r14
            int r9 = (int) r4
            goto L_0x00ef
        L_0x016f:
            if (r13 != r10) goto L_0x0185
            r7 = 0
            r3 = 0
            r4 = r16
            r5 = r2
            r6 = r9
            r8 = r11
            r9 = r3
            r4.r(r5, r6, r7, r8, r9)
        L_0x017c:
            androidx.constraintlayout.core.widgets.analyzer.m r3 = r2.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r3 = r3.f6595e
            int r2 = r2.D()
            goto L_0x010b
        L_0x0185:
            r7 = 2
            if (r13 != r7) goto L_0x01a7
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r7 = r0.f6528b0
            r7 = r7[r10]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r7 == r8) goto L_0x0192
            if (r7 != r4) goto L_0x01bd
        L_0x0192:
            float r3 = r2.E
            int r7 = r2.m0()
            int r4 = r17.D()
            float r4 = (float) r4
            float r3 = r3 * r4
            float r3 = r3 + r14
            int r3 = (int) r3
            r4 = r16
            r5 = r2
            r6 = r9
            r9 = r3
            goto L_0x023d
        L_0x01a7:
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r4 = r2.Y
            r7 = 2
            r15 = r4[r7]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r15.f6494f
            if (r7 == 0) goto L_0x01b6
            r4 = r4[r8]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r4.f6494f
            if (r4 != 0) goto L_0x01bd
        L_0x01b6:
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r11
            goto L_0x013e
        L_0x01bd:
            if (r9 != r6) goto L_0x0008
            if (r12 != r6) goto L_0x0008
            if (r5 == r10) goto L_0x01ed
            if (r13 != r10) goto L_0x01c6
            goto L_0x01ed
        L_0x01c6:
            r4 = 2
            if (r13 != r4) goto L_0x0008
            if (r5 != r4) goto L_0x0008
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r0.f6528b0
            r3 = r4[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r3 != r8) goto L_0x0008
            r3 = r4[r10]
            if (r3 != r8) goto L_0x0008
            float r3 = r2.B
            float r4 = r2.E
            int r5 = r17.m0()
            float r5 = (float) r5
            float r3 = r3 * r5
            float r3 = r3 + r14
            int r7 = (int) r3
            int r3 = r17.D()
            float r3 = (float) r3
            float r4 = r4 * r3
            float r4 = r4 + r14
            int r9 = (int) r4
            goto L_0x00f1
        L_0x01ed:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            r7 = 0
            r9 = 0
            r4 = r16
            r5 = r2
            r6 = r8
            r4.r(r5, r6, r7, r8, r9)
            androidx.constraintlayout.core.widgets.analyzer.k r3 = r2.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r3 = r3.f6595e
            int r4 = r2.m0()
            r3.f6638m = r4
            goto L_0x017c
        L_0x0204:
            int r3 = r2.m0()
            if (r9 != r4) goto L_0x021d
            int r3 = r17.m0()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r2.Q
            int r5 = r5.f6495g
            int r3 = r3 - r5
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r2.S
            int r5 = r5.f6495g
            int r3 = r3 - r5
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r7 = r3
            r6 = r5
            goto L_0x021f
        L_0x021d:
            r7 = r3
            r6 = r9
        L_0x021f:
            int r3 = r2.D()
            if (r12 != r4) goto L_0x0238
            int r3 = r17.D()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r2.R
            int r4 = r4.f6495g
            int r3 = r3 - r4
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r2.T
            int r4 = r4.f6495g
            int r3 = r3 - r4
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r9 = r3
            r8 = r4
            goto L_0x023a
        L_0x0238:
            r9 = r3
            r8 = r12
        L_0x023a:
            r4 = r16
            r5 = r2
        L_0x023d:
            r4.r(r5, r6, r7, r8, r9)
            androidx.constraintlayout.core.widgets.analyzer.k r3 = r2.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r3 = r3.f6595e
            int r4 = r2.m0()
            r3.e(r4)
            androidx.constraintlayout.core.widgets.analyzer.m r3 = r2.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r3 = r3.f6595e
            int r4 = r2.D()
            r3.e(r4)
            goto L_0x0024
        L_0x0258:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.e.b(androidx.constraintlayout.core.widgets.d):boolean");
    }

    private int e(d dVar, int i10) {
        int size = this.f6637i.size();
        long j10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            j10 = Math.max(j10, this.f6637i.get(i11).b(dVar, i10));
        }
        return (int) j10;
    }

    private void j() {
        Iterator<WidgetRun> it2 = this.f6633e.iterator();
        String str = "digraph {\n";
        while (it2.hasNext()) {
            str = m(it2.next(), str);
        }
        String str2 = str + "\n}\n";
        System.out.println("content:<<\n" + str2 + "\n>>");
    }

    private void k(WidgetRun widgetRun, int i10, ArrayList<l> arrayList) {
        for (d next : widgetRun.f6598h.f6589k) {
            if (next instanceof DependencyNode) {
                a((DependencyNode) next, i10, 0, widgetRun.f6599i, arrayList, (l) null);
            } else if (next instanceof WidgetRun) {
                a(((WidgetRun) next).f6598h, i10, 0, widgetRun.f6599i, arrayList, (l) null);
            }
        }
        for (d next2 : widgetRun.f6599i.f6589k) {
            if (next2 instanceof DependencyNode) {
                a((DependencyNode) next2, i10, 1, widgetRun.f6598h, arrayList, (l) null);
            } else if (next2 instanceof WidgetRun) {
                a(((WidgetRun) next2).f6599i, i10, 1, widgetRun.f6598h, arrayList, (l) null);
            }
        }
        if (i10 == 1) {
            for (d next3 : ((m) widgetRun).f6660k.f6589k) {
                if (next3 instanceof DependencyNode) {
                    a((DependencyNode) next3, i10, 2, (DependencyNode) null, arrayList, (l) null);
                }
            }
        }
    }

    private String l(c cVar, String str) {
        int i10 = cVar.f6596f;
        StringBuilder sb2 = new StringBuilder("subgraph ");
        sb2.append("cluster_");
        sb2.append(cVar.f6592b.y());
        sb2.append(i10 == 0 ? "_h" : "_v");
        sb2.append(" {\n");
        Iterator<WidgetRun> it2 = cVar.f6626k.iterator();
        String str2 = "";
        while (it2.hasNext()) {
            WidgetRun next = it2.next();
            sb2.append(next.f6592b.y());
            sb2.append(i10 == 0 ? "_HORIZONTAL" : "_VERTICAL");
            sb2.append(";\n");
            str2 = m(next, str2);
        }
        sb2.append("}\n");
        return str + str2 + sb2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e4, code lost:
        if (r1.f6590l.isEmpty() == false) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e6, code lost:
        r2.append("\n");
        r2.append(r0.d());
        r2.append(" -> ");
        r0 = r1.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0153, code lost:
        if (r1.f6590l.isEmpty() == false) goto L_0x00e6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0161  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String m(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r10, java.lang.String r11) {
        /*
            r9 = this;
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r11)
            boolean r3 = r10 instanceof androidx.constraintlayout.core.widgets.analyzer.j
            if (r3 != 0) goto L_0x002d
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r3 = r0.f6589k
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x002d
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r3 = r1.f6589k
            boolean r3 = r3.isEmpty()
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r4 = r0.f6590l
            boolean r4 = r4.isEmpty()
            r3 = r3 & r4
            if (r3 == 0) goto L_0x002d
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r1.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x002d
            return r11
        L_0x002d:
            java.lang.String r3 = r9.t(r10)
            r2.append(r3)
            boolean r3 = r9.q(r0, r1)
            java.lang.String r11 = r9.n(r0, r3, r11)
            java.lang.String r11 = r9.n(r1, r3, r11)
            boolean r4 = r10 instanceof androidx.constraintlayout.core.widgets.analyzer.m
            if (r4 == 0) goto L_0x004d
            r5 = r10
            androidx.constraintlayout.core.widgets.analyzer.m r5 = (androidx.constraintlayout.core.widgets.analyzer.m) r5
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r5.f6660k
            java.lang.String r11 = r9.n(r5, r3, r11)
        L_0x004d:
            boolean r3 = r10 instanceof androidx.constraintlayout.core.widgets.analyzer.k
            r5 = 0
            java.lang.String r6 = " -> "
            java.lang.String r7 = "\n"
            if (r3 != 0) goto L_0x00f8
            boolean r3 = r10 instanceof androidx.constraintlayout.core.widgets.analyzer.c
            if (r3 == 0) goto L_0x0063
            r8 = r10
            androidx.constraintlayout.core.widgets.analyzer.c r8 = (androidx.constraintlayout.core.widgets.analyzer.c) r8
            int r8 = r8.f6596f
            if (r8 != 0) goto L_0x0063
            goto L_0x00f8
        L_0x0063:
            if (r4 != 0) goto L_0x006f
            if (r3 == 0) goto L_0x0156
            r3 = r10
            androidx.constraintlayout.core.widgets.analyzer.c r3 = (androidx.constraintlayout.core.widgets.analyzer.c) r3
            int r3 = r3.f6596f
            r4 = 1
            if (r3 != r4) goto L_0x0156
        L_0x006f:
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r3.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r3 == r4) goto L_0x00ad
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != r4) goto L_0x007e
            goto L_0x00ad
        L_0x007e:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r0) goto L_0x0156
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            float r0 = r0.A()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x0156
            r2.append(r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            java.lang.String r0 = r0.y()
            r2.append(r0)
            java.lang.String r0 = "_VERTICAL -> "
            r2.append(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            java.lang.String r0 = r0.y()
            r2.append(r0)
            java.lang.String r0 = "_HORIZONTAL;\n"
        L_0x00a8:
            r2.append(r0)
            goto L_0x0156
        L_0x00ad:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r0.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x00d6
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r1.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x00d6
        L_0x00bd:
            r2.append(r7)
            java.lang.String r1 = r1.d()
            r2.append(r1)
            r2.append(r6)
            java.lang.String r0 = r0.d()
        L_0x00ce:
            r2.append(r0)
            r2.append(r7)
            goto L_0x0156
        L_0x00d6:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r0.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0156
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r1.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x0156
        L_0x00e6:
            r2.append(r7)
            java.lang.String r0 = r0.d()
            r2.append(r0)
            r2.append(r6)
            java.lang.String r0 = r1.d()
            goto L_0x00ce
        L_0x00f8:
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r3.H()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r3 == r4) goto L_0x0133
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != r4) goto L_0x0107
            goto L_0x0133
        L_0x0107:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r0) goto L_0x0156
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            float r0 = r0.A()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x0156
            r2.append(r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            java.lang.String r0 = r0.y()
            r2.append(r0)
            java.lang.String r0 = "_HORIZONTAL -> "
            r2.append(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            java.lang.String r0 = r0.y()
            r2.append(r0)
            java.lang.String r0 = "_VERTICAL;\n"
            goto L_0x00a8
        L_0x0133:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r0.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x0145
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r1.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0145
            goto L_0x00bd
        L_0x0145:
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r0.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0156
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r3 = r1.f6590l
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x0156
            goto L_0x00e6
        L_0x0156:
            boolean r0 = r10 instanceof androidx.constraintlayout.core.widgets.analyzer.c
            if (r0 == 0) goto L_0x0161
            androidx.constraintlayout.core.widgets.analyzer.c r10 = (androidx.constraintlayout.core.widgets.analyzer.c) r10
            java.lang.String r10 = r9.l(r10, r11)
            return r10
        L_0x0161:
            java.lang.String r10 = r2.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.e.m(androidx.constraintlayout.core.widgets.analyzer.WidgetRun, java.lang.String):java.lang.String");
    }

    private String n(DependencyNode dependencyNode, boolean z10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        for (DependencyNode d10 : dependencyNode.f6590l) {
            String str2 = ("\n" + dependencyNode.d()) + " -> " + d10.d();
            if (dependencyNode.f6584f > 0 || z10 || (dependencyNode.f6582d instanceof j)) {
                String str3 = str2 + "[";
                if (dependencyNode.f6584f > 0) {
                    str3 = str3 + "label=\"" + dependencyNode.f6584f + "\"";
                    if (z10) {
                        str3 = str3 + AppInfo.f17638o;
                    }
                }
                if (z10) {
                    str3 = str3 + " style=dashed ";
                }
                if (dependencyNode.f6582d instanceof j) {
                    str3 = str3 + " style=bold,color=gray ";
                }
                str2 = str3 + "]";
            }
            sb2.append(str2 + "\n");
        }
        return sb2.toString();
    }

    private boolean q(DependencyNode dependencyNode, DependencyNode dependencyNode2) {
        int i10 = 0;
        for (DependencyNode dependencyNode3 : dependencyNode.f6590l) {
            if (dependencyNode3 != dependencyNode2) {
                i10++;
            }
        }
        int i11 = 0;
        for (DependencyNode dependencyNode4 : dependencyNode2.f6590l) {
            if (dependencyNode4 != dependencyNode) {
                i11++;
            }
        }
        return i10 > 0 && i11 > 0;
    }

    private void r(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        b.a aVar = this.f6636h;
        aVar.f6616a = dimensionBehaviour;
        aVar.f6617b = dimensionBehaviour2;
        aVar.f6618c = i10;
        aVar.f6619d = i11;
        this.f6635g.b(constraintWidget, aVar);
        constraintWidget.c2(this.f6636h.f6620e);
        constraintWidget.y1(this.f6636h.f6621f);
        constraintWidget.x1(this.f6636h.f6623h);
        constraintWidget.g1(this.f6636h.f6622g);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String t(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.constraintlayout.core.widgets.analyzer.m
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            java.lang.String r1 = r1.y()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r10.f6592b
            if (r0 != 0) goto L_0x0016
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r3.H()
            goto L_0x001a
        L_0x0016:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r3.j0()
        L_0x001a:
            androidx.constraintlayout.core.widgets.analyzer.l r4 = r10.f6593c
            if (r0 != 0) goto L_0x0021
            java.lang.String r5 = "_HORIZONTAL"
            goto L_0x0023
        L_0x0021:
            java.lang.String r5 = "_VERTICAL"
        L_0x0023:
            r2.append(r5)
            java.lang.String r5 = " [shape=none, label=<"
            r2.append(r5)
            java.lang.String r5 = "<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">"
            r2.append(r5)
            java.lang.String r5 = "  <TR>"
            r2.append(r5)
            java.lang.String r5 = " BGCOLOR=\"green\""
            java.lang.String r6 = "    <TD "
            r2.append(r6)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r7 = r10.f6598h
            boolean r7 = r7.f6588j
            if (r0 != 0) goto L_0x004a
            if (r7 == 0) goto L_0x0047
            r2.append(r5)
        L_0x0047:
            java.lang.String r7 = " PORT=\"LEFT\" BORDER=\"1\">L</TD>"
            goto L_0x0051
        L_0x004a:
            if (r7 == 0) goto L_0x004f
            r2.append(r5)
        L_0x004f:
            java.lang.String r7 = " PORT=\"TOP\" BORDER=\"1\">T</TD>"
        L_0x0051:
            r2.append(r7)
            java.lang.String r7 = "    <TD BORDER=\"1\" "
            r2.append(r7)
            androidx.constraintlayout.core.widgets.analyzer.f r7 = r10.f6595e
            boolean r7 = r7.f6588j
            if (r7 == 0) goto L_0x0068
            androidx.constraintlayout.core.widgets.ConstraintWidget r8 = r10.f6592b
            boolean r8 = r8.f6525a
            if (r8 != 0) goto L_0x0068
            java.lang.String r7 = " BGCOLOR=\"green\" "
            goto L_0x006c
        L_0x0068:
            if (r7 == 0) goto L_0x0070
            java.lang.String r7 = " BGCOLOR=\"lightgray\" "
        L_0x006c:
            r2.append(r7)
            goto L_0x0079
        L_0x0070:
            androidx.constraintlayout.core.widgets.ConstraintWidget r7 = r10.f6592b
            boolean r7 = r7.f6525a
            if (r7 == 0) goto L_0x0079
            java.lang.String r7 = " BGCOLOR=\"yellow\" "
            goto L_0x006c
        L_0x0079:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r7) goto L_0x0082
            java.lang.String r3 = "style=\"dashed\""
            r2.append(r3)
        L_0x0082:
            java.lang.String r3 = ">"
            r2.append(r3)
            r2.append(r1)
            if (r4 == 0) goto L_0x00a7
            java.lang.String r1 = " ["
            r2.append(r1)
            int r1 = r4.f6658f
            int r1 = r1 + 1
            r2.append(r1)
            java.lang.String r1 = "/"
            r2.append(r1)
            int r1 = androidx.constraintlayout.core.widgets.analyzer.l.f6652k
            r2.append(r1)
            java.lang.String r1 = "]"
            r2.append(r1)
        L_0x00a7:
            java.lang.String r1 = " </TD>"
            r2.append(r1)
            r2.append(r6)
            if (r0 != 0) goto L_0x00c0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r10 = r10.f6599i
            boolean r10 = r10.f6588j
            if (r10 == 0) goto L_0x00ba
            r2.append(r5)
        L_0x00ba:
            java.lang.String r10 = " PORT=\"RIGHT\" BORDER=\"1\">R</TD>"
        L_0x00bc:
            r2.append(r10)
            goto L_0x00e0
        L_0x00c0:
            r0 = r10
            androidx.constraintlayout.core.widgets.analyzer.m r0 = (androidx.constraintlayout.core.widgets.analyzer.m) r0
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6660k
            boolean r0 = r0.f6588j
            if (r0 == 0) goto L_0x00cc
            r2.append(r5)
        L_0x00cc:
            java.lang.String r0 = " PORT=\"BASELINE\" BORDER=\"1\">b</TD>"
            r2.append(r0)
            r2.append(r6)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r10 = r10.f6599i
            boolean r10 = r10.f6588j
            if (r10 == 0) goto L_0x00dd
            r2.append(r5)
        L_0x00dd:
            java.lang.String r10 = " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>"
            goto L_0x00bc
        L_0x00e0:
            java.lang.String r10 = "  </TR></TABLE>"
            r2.append(r10)
            java.lang.String r10 = ">];\n"
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.e.t(androidx.constraintlayout.core.widgets.analyzer.WidgetRun):java.lang.String");
    }

    public void c() {
        d(this.f6633e);
        this.f6637i.clear();
        l.f6652k = 0;
        k(this.f6629a.f6533e, 0, this.f6637i);
        k(this.f6629a.f6535f, 1, this.f6637i);
        this.f6630b = false;
    }

    public void d(ArrayList<WidgetRun> arrayList) {
        Object jVar;
        arrayList.clear();
        this.f6632d.f6533e.f();
        this.f6632d.f6535f.f();
        arrayList.add(this.f6632d.f6533e);
        arrayList.add(this.f6632d.f6535f);
        Iterator<ConstraintWidget> it2 = this.f6632d.A1.iterator();
        HashSet hashSet = null;
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            if (next instanceof f) {
                jVar = new i(next);
            } else {
                if (next.B0()) {
                    if (next.f6529c == null) {
                        next.f6529c = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f6529c);
                } else {
                    arrayList.add(next.f6533e);
                }
                if (next.D0()) {
                    if (next.f6531d == null) {
                        next.f6531d = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f6531d);
                } else {
                    arrayList.add(next.f6535f);
                }
                if (next instanceof h) {
                    jVar = new j(next);
                }
            }
            arrayList.add(jVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            it3.next().f();
        }
        Iterator<WidgetRun> it4 = arrayList.iterator();
        while (it4.hasNext()) {
            WidgetRun next2 = it4.next();
            if (next2.f6592b != this.f6632d) {
                next2.d();
            }
        }
    }

    public void f(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2) {
        if (this.f6630b) {
            c();
            Iterator<ConstraintWidget> it2 = this.f6629a.A1.iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                ConstraintWidget next = it2.next();
                boolean[] zArr = next.f6537g;
                zArr[0] = true;
                zArr[1] = true;
                if (next instanceof a) {
                    z10 = true;
                }
            }
            if (!z10) {
                Iterator<l> it3 = this.f6637i.iterator();
                while (it3.hasNext()) {
                    l next2 = it3.next();
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    next2.d(dimensionBehaviour == dimensionBehaviour3, dimensionBehaviour2 == dimensionBehaviour3);
                }
            }
        }
    }

    public boolean g(boolean z10) {
        boolean z11;
        boolean z12 = true;
        boolean z13 = z10 & true;
        if (this.f6630b || this.f6631c) {
            Iterator<ConstraintWidget> it2 = this.f6629a.A1.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next = it2.next();
                next.q();
                next.f6525a = false;
                next.f6533e.n();
                next.f6535f.n();
            }
            this.f6629a.q();
            d dVar = this.f6629a;
            dVar.f6525a = false;
            dVar.f6533e.n();
            this.f6629a.f6535f.n();
            this.f6631c = false;
        }
        if (b(this.f6632d)) {
            return false;
        }
        this.f6629a.f2(0);
        this.f6629a.g2(0);
        ConstraintWidget.DimensionBehaviour z14 = this.f6629a.z(0);
        ConstraintWidget.DimensionBehaviour z15 = this.f6629a.z(1);
        if (this.f6630b) {
            c();
        }
        int o02 = this.f6629a.o0();
        int p02 = this.f6629a.p0();
        this.f6629a.f6533e.f6598h.e(o02);
        this.f6629a.f6535f.f6598h.e(p02);
        s();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (z14 == dimensionBehaviour || z15 == dimensionBehaviour) {
            if (z13) {
                Iterator<WidgetRun> it3 = this.f6633e.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (!it3.next().p()) {
                            z13 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z13 && z14 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f6629a.D1(ConstraintWidget.DimensionBehaviour.FIXED);
                d dVar2 = this.f6629a;
                dVar2.c2(e(dVar2, 0));
                d dVar3 = this.f6629a;
                dVar3.f6533e.f6595e.e(dVar3.m0());
            }
            if (z13 && z15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f6629a.Y1(ConstraintWidget.DimensionBehaviour.FIXED);
                d dVar4 = this.f6629a;
                dVar4.y1(e(dVar4, 1));
                d dVar5 = this.f6629a;
                dVar5.f6535f.f6595e.e(dVar5.D());
            }
        }
        d dVar6 = this.f6629a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar6.f6528b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int m02 = dVar6.m0() + o02;
            this.f6629a.f6533e.f6599i.e(m02);
            this.f6629a.f6533e.f6595e.e(m02 - o02);
            s();
            d dVar7 = this.f6629a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dVar7.f6528b0[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int D = dVar7.D() + p02;
                this.f6629a.f6535f.f6599i.e(D);
                this.f6629a.f6535f.f6595e.e(D - p02);
            }
            s();
            z11 = true;
        } else {
            z11 = false;
        }
        Iterator<WidgetRun> it4 = this.f6633e.iterator();
        while (it4.hasNext()) {
            WidgetRun next2 = it4.next();
            if (next2.f6592b != this.f6629a || next2.f6597g) {
                next2.e();
            }
        }
        Iterator<WidgetRun> it5 = this.f6633e.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            WidgetRun next3 = it5.next();
            if ((z11 || next3.f6592b != this.f6629a) && (!next3.f6598h.f6588j || ((!next3.f6599i.f6588j && !(next3 instanceof i)) || (!next3.f6595e.f6588j && !(next3 instanceof c) && !(next3 instanceof i))))) {
                z12 = false;
            }
        }
        z12 = false;
        this.f6629a.D1(z14);
        this.f6629a.Y1(z15);
        return z12;
    }

    public boolean h(boolean z10) {
        if (this.f6630b) {
            Iterator<ConstraintWidget> it2 = this.f6629a.A1.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next = it2.next();
                next.q();
                next.f6525a = false;
                k kVar = next.f6533e;
                kVar.f6595e.f6588j = false;
                kVar.f6597g = false;
                kVar.n();
                m mVar = next.f6535f;
                mVar.f6595e.f6588j = false;
                mVar.f6597g = false;
                mVar.n();
            }
            this.f6629a.q();
            d dVar = this.f6629a;
            dVar.f6525a = false;
            k kVar2 = dVar.f6533e;
            kVar2.f6595e.f6588j = false;
            kVar2.f6597g = false;
            kVar2.n();
            m mVar2 = this.f6629a.f6535f;
            mVar2.f6595e.f6588j = false;
            mVar2.f6597g = false;
            mVar2.n();
            c();
        }
        if (b(this.f6632d)) {
            return false;
        }
        this.f6629a.f2(0);
        this.f6629a.g2(0);
        this.f6629a.f6533e.f6598h.e(0);
        this.f6629a.f6535f.f6598h.e(0);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x013a A[EDGE_INSN: B:78:0x013a->B:64:0x013a ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean i(boolean r10, int r11) {
        /*
            r9 = this;
            r0 = 1
            r10 = r10 & r0
            androidx.constraintlayout.core.widgets.d r1 = r9.f6629a
            r2 = 0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r1.z(r2)
            androidx.constraintlayout.core.widgets.d r3 = r9.f6629a
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r3.z(r0)
            androidx.constraintlayout.core.widgets.d r4 = r9.f6629a
            int r4 = r4.o0()
            androidx.constraintlayout.core.widgets.d r5 = r9.f6629a
            int r5 = r5.p0()
            if (r10 == 0) goto L_0x0086
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r1 == r6) goto L_0x0023
            if (r3 != r6) goto L_0x0086
        L_0x0023:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r6 = r9.f6633e
            java.util.Iterator r6 = r6.iterator()
        L_0x0029:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0040
            java.lang.Object r7 = r6.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r7 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r7
            int r8 = r7.f6596f
            if (r8 != r11) goto L_0x0029
            boolean r7 = r7.p()
            if (r7 != 0) goto L_0x0029
            r10 = r2
        L_0x0040:
            if (r11 != 0) goto L_0x0063
            if (r10 == 0) goto L_0x0086
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r1 != r10) goto L_0x0086
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r10.D1(r6)
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            int r6 = r9.e(r10, r2)
            r10.c2(r6)
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            androidx.constraintlayout.core.widgets.analyzer.k r6 = r10.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r6 = r6.f6595e
            int r10 = r10.m0()
            goto L_0x0083
        L_0x0063:
            if (r10 == 0) goto L_0x0086
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != r10) goto L_0x0086
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r10.Y1(r6)
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            int r6 = r9.e(r10, r0)
            r10.y1(r6)
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            androidx.constraintlayout.core.widgets.analyzer.m r6 = r10.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r6 = r6.f6595e
            int r10 = r10.D()
        L_0x0083:
            r6.e(r10)
        L_0x0086:
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            if (r11 != 0) goto L_0x00af
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r5 = r10.f6528b0
            r5 = r5[r2]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r5 == r6) goto L_0x0096
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            if (r5 != r6) goto L_0x00bc
        L_0x0096:
            int r10 = r10.m0()
            int r10 = r10 + r4
            androidx.constraintlayout.core.widgets.d r5 = r9.f6629a
            androidx.constraintlayout.core.widgets.analyzer.k r5 = r5.f6533e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r5 = r5.f6599i
            r5.e(r10)
            androidx.constraintlayout.core.widgets.d r5 = r9.f6629a
            androidx.constraintlayout.core.widgets.analyzer.k r5 = r5.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r5 = r5.f6595e
            int r10 = r10 - r4
            r5.e(r10)
            goto L_0x00d6
        L_0x00af:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r10.f6528b0
            r4 = r4[r0]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r4 == r6) goto L_0x00be
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            if (r4 != r6) goto L_0x00bc
            goto L_0x00be
        L_0x00bc:
            r10 = r2
            goto L_0x00d7
        L_0x00be:
            int r10 = r10.D()
            int r10 = r10 + r5
            androidx.constraintlayout.core.widgets.d r4 = r9.f6629a
            androidx.constraintlayout.core.widgets.analyzer.m r4 = r4.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r4.f6599i
            r4.e(r10)
            androidx.constraintlayout.core.widgets.d r4 = r9.f6629a
            androidx.constraintlayout.core.widgets.analyzer.m r4 = r4.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r4 = r4.f6595e
            int r10 = r10 - r5
            r4.e(r10)
        L_0x00d6:
            r10 = r0
        L_0x00d7:
            r9.s()
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r4 = r9.f6633e
            java.util.Iterator r4 = r4.iterator()
        L_0x00e0:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0100
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r5 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r5
            int r6 = r5.f6596f
            if (r6 == r11) goto L_0x00f1
            goto L_0x00e0
        L_0x00f1:
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r5.f6592b
            androidx.constraintlayout.core.widgets.d r7 = r9.f6629a
            if (r6 != r7) goto L_0x00fc
            boolean r6 = r5.f6597g
            if (r6 != 0) goto L_0x00fc
            goto L_0x00e0
        L_0x00fc:
            r5.e()
            goto L_0x00e0
        L_0x0100:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r4 = r9.f6633e
            java.util.Iterator r4 = r4.iterator()
        L_0x0106:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x013a
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r5 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r5
            int r6 = r5.f6596f
            if (r6 == r11) goto L_0x0117
            goto L_0x0106
        L_0x0117:
            if (r10 != 0) goto L_0x0120
            androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r5.f6592b
            androidx.constraintlayout.core.widgets.d r7 = r9.f6629a
            if (r6 != r7) goto L_0x0120
            goto L_0x0106
        L_0x0120:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r6 = r5.f6598h
            boolean r6 = r6.f6588j
            if (r6 != 0) goto L_0x0128
        L_0x0126:
            r0 = r2
            goto L_0x013a
        L_0x0128:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r6 = r5.f6599i
            boolean r6 = r6.f6588j
            if (r6 != 0) goto L_0x012f
            goto L_0x0126
        L_0x012f:
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.analyzer.c
            if (r6 != 0) goto L_0x0106
            androidx.constraintlayout.core.widgets.analyzer.f r5 = r5.f6595e
            boolean r5 = r5.f6588j
            if (r5 != 0) goto L_0x0106
            goto L_0x0126
        L_0x013a:
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            r10.D1(r1)
            androidx.constraintlayout.core.widgets.d r10 = r9.f6629a
            r10.Y1(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.e.i(boolean, int):boolean");
    }

    public void o() {
        this.f6630b = true;
    }

    public void p() {
        this.f6631c = true;
    }

    public void s() {
        f fVar;
        f fVar2;
        int m02;
        f fVar3;
        int m03;
        Iterator<ConstraintWidget> it2 = this.f6629a.A1.iterator();
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            if (!next.f6525a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.f6528b0;
                boolean z10 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i10 = next.f6569w;
                int i11 = next.f6571x;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z11 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i10 == 1);
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                f fVar4 = next.f6533e.f6595e;
                boolean z12 = fVar4.f6588j;
                f fVar5 = next.f6535f.f6595e;
                boolean z13 = fVar5.f6588j;
                if (!z12 || !z13) {
                    if (!z12 || !z10) {
                        if (z13 && z11) {
                            r(next, dimensionBehaviour3, fVar4.f6585g, ConstraintWidget.DimensionBehaviour.FIXED, fVar5.f6585g);
                            if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                fVar3 = next.f6533e.f6595e;
                                m03 = next.m0();
                            } else {
                                fVar2 = next.f6533e.f6595e;
                                m02 = next.m0();
                                fVar2.e(m02);
                            }
                        }
                        if (next.f6525a && (fVar = next.f6535f.f6661l) != null) {
                            fVar.e(next.t());
                        }
                    } else {
                        r(next, ConstraintWidget.DimensionBehaviour.FIXED, fVar4.f6585g, dimensionBehaviour3, fVar5.f6585g);
                        if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            fVar3 = next.f6535f.f6595e;
                            m03 = next.D();
                        } else {
                            fVar2 = next.f6535f.f6595e;
                            m02 = next.D();
                            fVar2.e(m02);
                        }
                    }
                    fVar3.f6638m = m03;
                    fVar.e(next.t());
                } else {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    r(next, dimensionBehaviour4, fVar4.f6585g, dimensionBehaviour4, fVar5.f6585g);
                }
                next.f6525a = true;
                fVar.e(next.t());
            }
        }
    }

    public void u(b.C0044b bVar) {
        this.f6635g = bVar;
    }
}
