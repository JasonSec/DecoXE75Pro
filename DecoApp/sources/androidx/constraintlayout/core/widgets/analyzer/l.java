package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.d;
import java.util.ArrayList;

class l {

    /* renamed from: h  reason: collision with root package name */
    public static final int f6649h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f6650i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f6651j = 2;

    /* renamed from: k  reason: collision with root package name */
    public static int f6652k;

    /* renamed from: a  reason: collision with root package name */
    public int f6653a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6654b = false;

    /* renamed from: c  reason: collision with root package name */
    WidgetRun f6655c = null;

    /* renamed from: d  reason: collision with root package name */
    WidgetRun f6656d = null;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<WidgetRun> f6657e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    int f6658f;

    /* renamed from: g  reason: collision with root package name */
    int f6659g;

    public l(WidgetRun widgetRun, int i10) {
        int i11 = f6652k;
        this.f6658f = i11;
        f6652k = i11 + 1;
        this.f6655c = widgetRun;
        this.f6656d = widgetRun;
        this.f6659g = i10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0072, code lost:
        r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean c(androidx.constraintlayout.core.widgets.analyzer.WidgetRun r6, int r7) {
        /*
            r5 = this;
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r6.f6592b
            boolean[] r0 = r0.f6537g
            boolean r0 = r0[r7]
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r6.f6598h
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r0 = r0.f6589k
            java.util.Iterator r0 = r0.iterator()
        L_0x0012:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x005a
            java.lang.Object r2 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.d r2 = (androidx.constraintlayout.core.widgets.analyzer.d) r2
            boolean r3 = r2 instanceof androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            if (r3 == 0) goto L_0x0012
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r3 = r2.f6582d
            if (r3 != r6) goto L_0x0029
            goto L_0x0012
        L_0x0029:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r3.f6598h
            if (r2 != r3) goto L_0x0012
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.c
            if (r3 == 0) goto L_0x004a
            r3 = r6
            androidx.constraintlayout.core.widgets.analyzer.c r3 = (androidx.constraintlayout.core.widgets.analyzer.c) r3
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r3 = r3.f6626k
            java.util.Iterator r3 = r3.iterator()
        L_0x003a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0054
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r4 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r4
            r5.c(r4, r7)
            goto L_0x003a
        L_0x004a:
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.j
            if (r3 != 0) goto L_0x0054
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r6.f6592b
            boolean[] r3 = r3.f6537g
            r3[r7] = r1
        L_0x0054:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = r2.f6582d
            r5.c(r2, r7)
            goto L_0x0012
        L_0x005a:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r6.f6599i
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r0 = r0.f6589k
            java.util.Iterator r0 = r0.iterator()
        L_0x0062:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00aa
            java.lang.Object r2 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.d r2 = (androidx.constraintlayout.core.widgets.analyzer.d) r2
            boolean r3 = r2 instanceof androidx.constraintlayout.core.widgets.analyzer.DependencyNode
            if (r3 == 0) goto L_0x0062
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) r2
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r3 = r2.f6582d
            if (r3 != r6) goto L_0x0079
            goto L_0x0062
        L_0x0079:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r3.f6598h
            if (r2 != r3) goto L_0x0062
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.c
            if (r3 == 0) goto L_0x009a
            r3 = r6
            androidx.constraintlayout.core.widgets.analyzer.c r3 = (androidx.constraintlayout.core.widgets.analyzer.c) r3
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r3 = r3.f6626k
            java.util.Iterator r3 = r3.iterator()
        L_0x008a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00a4
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r4 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r4
            r5.c(r4, r7)
            goto L_0x008a
        L_0x009a:
            boolean r3 = r6 instanceof androidx.constraintlayout.core.widgets.analyzer.j
            if (r3 != 0) goto L_0x00a4
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r6.f6592b
            boolean[] r3 = r3.f6537g
            r3[r7] = r1
        L_0x00a4:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = r2.f6582d
            r5.c(r2, r7)
            goto L_0x0062
        L_0x00aa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.l.c(androidx.constraintlayout.core.widgets.analyzer.WidgetRun, int):boolean");
    }

    private long e(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f6582d;
        if (widgetRun instanceof j) {
            return j10;
        }
        int size = dependencyNode.f6589k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = dependencyNode.f6589k.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f6582d != widgetRun) {
                    j11 = Math.min(j11, e(dependencyNode2, ((long) dependencyNode2.f6584f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f6599i) {
            return j11;
        }
        long j12 = j10 - widgetRun.j();
        return Math.min(Math.min(j11, e(widgetRun.f6598h, j12)), j12 - ((long) widgetRun.f6598h.f6584f));
    }

    private long f(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f6582d;
        if (widgetRun instanceof j) {
            return j10;
        }
        int size = dependencyNode.f6589k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = dependencyNode.f6589k.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f6582d != widgetRun) {
                    j11 = Math.max(j11, f(dependencyNode2, ((long) dependencyNode2.f6584f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f6598h) {
            return j11;
        }
        long j12 = j10 + widgetRun.j();
        return Math.max(Math.max(j11, f(widgetRun.f6599i, j12)), j12 - ((long) widgetRun.f6599i.f6584f));
    }

    public void a(WidgetRun widgetRun) {
        this.f6657e.add(widgetRun);
        this.f6656d = widgetRun;
    }

    public long b(d dVar, int i10) {
        WidgetRun widgetRun;
        long j10;
        long j11;
        long j12;
        WidgetRun widgetRun2 = this.f6655c;
        long j13 = 0;
        if (widgetRun2 instanceof c) {
            if (((c) widgetRun2).f6596f != i10) {
                return 0;
            }
        } else if (i10 == 0) {
            if (!(widgetRun2 instanceof k)) {
                return 0;
            }
        } else if (!(widgetRun2 instanceof m)) {
            return 0;
        }
        DependencyNode dependencyNode = (i10 == 0 ? dVar.f6533e : dVar.f6535f).f6598h;
        DependencyNode dependencyNode2 = (i10 == 0 ? dVar.f6533e : dVar.f6535f).f6599i;
        boolean contains = widgetRun2.f6598h.f6590l.contains(dependencyNode);
        boolean contains2 = this.f6655c.f6599i.f6590l.contains(dependencyNode2);
        long j14 = this.f6655c.j();
        if (!contains || !contains2) {
            if (contains) {
                DependencyNode dependencyNode3 = this.f6655c.f6598h;
                j12 = f(dependencyNode3, (long) dependencyNode3.f6584f);
                j11 = ((long) this.f6655c.f6598h.f6584f) + j14;
            } else if (contains2) {
                DependencyNode dependencyNode4 = this.f6655c.f6599i;
                long e10 = e(dependencyNode4, (long) dependencyNode4.f6584f);
                j11 = ((long) (-this.f6655c.f6599i.f6584f)) + j14;
                j12 = -e10;
            } else {
                WidgetRun widgetRun3 = this.f6655c;
                j10 = ((long) widgetRun3.f6598h.f6584f) + widgetRun3.j();
                widgetRun = this.f6655c;
            }
            return Math.max(j12, j11);
        }
        long f10 = f(this.f6655c.f6598h, 0);
        long e11 = e(this.f6655c.f6599i, 0);
        long j15 = f10 - j14;
        WidgetRun widgetRun4 = this.f6655c;
        int i11 = widgetRun4.f6599i.f6584f;
        if (j15 >= ((long) (-i11))) {
            j15 += (long) i11;
        }
        int i12 = widgetRun4.f6598h.f6584f;
        long j16 = ((-e11) - j14) - ((long) i12);
        if (j16 >= ((long) i12)) {
            j16 -= (long) i12;
        }
        float u10 = widgetRun4.f6592b.u(i10);
        if (u10 > 0.0f) {
            j13 = (long) ((((float) j16) / u10) + (((float) j15) / (1.0f - u10)));
        }
        float f11 = (float) j13;
        long j17 = ((long) ((f11 * u10) + 0.5f)) + j14 + ((long) ((f11 * (1.0f - u10)) + 0.5f));
        widgetRun = this.f6655c;
        j10 = ((long) widgetRun.f6598h.f6584f) + j17;
        return j10 - ((long) widgetRun.f6599i.f6584f);
    }

    public void d(boolean z10, boolean z11) {
        if (z10) {
            WidgetRun widgetRun = this.f6655c;
            if (widgetRun instanceof k) {
                c(widgetRun, 0);
            }
        }
        if (z11) {
            WidgetRun widgetRun2 = this.f6655c;
            if (widgetRun2 instanceof m) {
                c(widgetRun2, 1);
            }
        }
    }
}
