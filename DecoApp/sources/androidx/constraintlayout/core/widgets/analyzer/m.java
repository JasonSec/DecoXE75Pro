package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;

public class m extends WidgetRun {

    /* renamed from: k  reason: collision with root package name */
    public DependencyNode f6660k;

    /* renamed from: l  reason: collision with root package name */
    f f6661l = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6662a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[] r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6662a = r0
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.START     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6662a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.END     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6662a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r1 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.m.a.<clinit>():void");
        }
    }

    public m(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f6660k = dependencyNode;
        this.f6598h.f6583e = DependencyNode.Type.TOP;
        this.f6599i.f6583e = DependencyNode.Type.BOTTOM;
        dependencyNode.f6583e = DependencyNode.Type.BASELINE;
        this.f6596f = 1;
    }

    public void a(d dVar) {
        int i10;
        float f10;
        int i11 = a.f6662a[this.f6600j.ordinal()];
        if (i11 == 1) {
            s(dVar);
        } else if (i11 == 2) {
            r(dVar);
        } else if (i11 == 3) {
            ConstraintWidget constraintWidget = this.f6592b;
            q(dVar, constraintWidget.R, constraintWidget.T, 1);
            return;
        }
        f fVar = this.f6595e;
        if (fVar.f6581c && !fVar.f6588j && this.f6594d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f6592b;
            int i12 = constraintWidget2.f6571x;
            if (i12 == 2) {
                ConstraintWidget U = constraintWidget2.U();
                if (U != null) {
                    f fVar2 = U.f6535f.f6595e;
                    if (fVar2.f6588j) {
                        i10 = (int) ((((float) fVar2.f6585g) * this.f6592b.E) + 0.5f);
                    }
                }
            } else if (i12 == 3 && constraintWidget2.f6533e.f6595e.f6588j) {
                int B = constraintWidget2.B();
                if (B != -1) {
                    if (B == 0) {
                        ConstraintWidget constraintWidget3 = this.f6592b;
                        f10 = ((float) constraintWidget3.f6533e.f6595e.f6585g) * constraintWidget3.A();
                        i10 = (int) (f10 + 0.5f);
                    } else if (B != 1) {
                        i10 = 0;
                    }
                }
                ConstraintWidget constraintWidget4 = this.f6592b;
                f10 = ((float) constraintWidget4.f6533e.f6595e.f6585g) / constraintWidget4.A();
                i10 = (int) (f10 + 0.5f);
            }
            this.f6595e.e(i10);
        }
        DependencyNode dependencyNode = this.f6598h;
        if (dependencyNode.f6581c) {
            DependencyNode dependencyNode2 = this.f6599i;
            if (dependencyNode2.f6581c) {
                if (!dependencyNode.f6588j || !dependencyNode2.f6588j || !this.f6595e.f6588j) {
                    if (!this.f6595e.f6588j && this.f6594d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        ConstraintWidget constraintWidget5 = this.f6592b;
                        if (constraintWidget5.f6569w == 0 && !constraintWidget5.D0()) {
                            int i13 = this.f6598h.f6590l.get(0).f6585g;
                            DependencyNode dependencyNode3 = this.f6598h;
                            int i14 = i13 + dependencyNode3.f6584f;
                            int i15 = this.f6599i.f6590l.get(0).f6585g + this.f6599i.f6584f;
                            dependencyNode3.e(i14);
                            this.f6599i.e(i15);
                            this.f6595e.e(i15 - i14);
                            return;
                        }
                    }
                    if (!this.f6595e.f6588j && this.f6594d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f6591a == 1 && this.f6598h.f6590l.size() > 0 && this.f6599i.f6590l.size() > 0) {
                        int i16 = (this.f6599i.f6590l.get(0).f6585g + this.f6599i.f6584f) - (this.f6598h.f6590l.get(0).f6585g + this.f6598h.f6584f);
                        f fVar3 = this.f6595e;
                        int i17 = fVar3.f6638m;
                        if (i16 < i17) {
                            fVar3.e(i16);
                        } else {
                            fVar3.e(i17);
                        }
                    }
                    if (this.f6595e.f6588j && this.f6598h.f6590l.size() > 0 && this.f6599i.f6590l.size() > 0) {
                        DependencyNode dependencyNode4 = this.f6598h.f6590l.get(0);
                        DependencyNode dependencyNode5 = this.f6599i.f6590l.get(0);
                        int i18 = dependencyNode4.f6585g + this.f6598h.f6584f;
                        int i19 = dependencyNode5.f6585g + this.f6599i.f6584f;
                        float g02 = this.f6592b.g0();
                        if (dependencyNode4 == dependencyNode5) {
                            i18 = dependencyNode4.f6585g;
                            i19 = dependencyNode5.f6585g;
                            g02 = 0.5f;
                        }
                        this.f6598h.e((int) (((float) i18) + 0.5f + (((float) ((i19 - i18) - this.f6595e.f6585g)) * g02)));
                        this.f6599i.e(this.f6598h.f6585g + this.f6595e.f6585g);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02dd, code lost:
        if (r10.f6592b.q0() != false) goto L_0x02df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0332, code lost:
        if (r0.f6594d == r1) goto L_0x03d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0362, code lost:
        if (r10.f6592b.q0() != false) goto L_0x02df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x03d7, code lost:
        if (r0.f6594d == r1) goto L_0x03d9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x03fd  */
    /* JADX WARNING: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
            r10 = this;
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r1 = r0.f6525a
            if (r1 == 0) goto L_0x000f
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r10.f6595e
            int r0 = r0.D()
            r1.e(r0)
        L_0x000f:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            boolean r0 = r0.f6588j
            if (r0 != 0) goto L_0x0097
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r0.j0()
            r10.f6594d = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x002c
            androidx.constraintlayout.core.widgets.analyzer.a r0 = new androidx.constraintlayout.core.widgets.analyzer.a
            r0.<init>(r10)
            r10.f6661l = r0
        L_0x002c:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r10.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 == r1) goto L_0x00d1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            if (r0 != r1) goto L_0x0085
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.U()
            if (r0 == 0) goto L_0x0085
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r0.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r1 != r2) goto L_0x0085
            int r1 = r0.D()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.R
            int r2 = r2.g()
            int r1 = r1 - r2
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.T
            int r2 = r2.g()
            int r1 = r1 - r2
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.m r3 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r3.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r4.R
            int r4 = r4.g()
            r10.b(r2, r3, r4)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.T
            int r3 = r3.g()
            int r3 = -r3
            r10.b(r2, r0, r3)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            r0.e(r1)
            return
        L_0x0085:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r10.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r0 != r1) goto L_0x00d1
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            int r1 = r1.D()
            r0.e(r1)
            goto L_0x00d1
        L_0x0097:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r10.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            if (r0 != r1) goto L_0x00d1
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.U()
            if (r0 == 0) goto L_0x00d1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r0.j0()
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r1 != r2) goto L_0x00d1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.m r2 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r2.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.R
            int r3 = r3.g()
            r10.b(r1, r2, r3)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.T
            int r2 = r2.g()
            int r2 = -r2
            r10.b(r1, r0, r2)
            return
        L_0x00d1:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            boolean r1 = r0.f6588j
            r2 = 0
            r3 = 4
            r4 = 2
            r5 = 1
            r6 = 3
            if (r1 == 0) goto L_0x022f
            androidx.constraintlayout.core.widgets.ConstraintWidget r7 = r10.f6592b
            boolean r8 = r7.f6525a
            if (r8 == 0) goto L_0x022f
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r7.Y
            r1 = r0[r4]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r1.f6494f
            if (r8 == 0) goto L_0x016a
            r9 = r0[r6]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r9.f6494f
            if (r9 == 0) goto L_0x016a
            boolean r0 = r7.D0()
            if (r0 == 0) goto L_0x0114
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r1 = r1.Y
            r1 = r1[r4]
            int r1 = r1.g()
            r0.f6584f = r1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r1 = r1.Y
            r1 = r1[r6]
            int r1 = r1.g()
            int r1 = -r1
            r0.f6584f = r1
            goto L_0x0153
        L_0x0114:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r0.Y
            r0 = r0[r4]
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r0)
            if (r0 == 0) goto L_0x012f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r2.Y
            r2 = r2[r4]
            int r2 = r2.g()
            r10.b(r1, r0, r2)
        L_0x012f:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r0.Y
            r0 = r0[r6]
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r0)
            if (r0 == 0) goto L_0x014b
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r2.Y
            r2 = r2[r6]
            int r2 = r2.g()
            int r2 = -r2
            r10.b(r1, r0, r2)
        L_0x014b:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            r0.f6580b = r5
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            r0.f6580b = r5
        L_0x0153:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x0401
        L_0x015b:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6660k
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            int r2 = r2.t()
        L_0x0165:
            r10.b(r0, r1, r2)
            goto L_0x0401
        L_0x016a:
            if (r8 == 0) goto L_0x0195
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r1)
            if (r0 == 0) goto L_0x0401
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r2.Y
            r2 = r2[r4]
            int r2 = r2.g()
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            int r2 = r2.f6585g
            r10.b(r0, r1, r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x0401
            goto L_0x015b
        L_0x0195:
            r1 = r0[r6]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r1.f6494f
            if (r4 == 0) goto L_0x01c6
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r1)
            if (r0 == 0) goto L_0x01bd
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r2.Y
            r2 = r2[r6]
            int r2 = r2.g()
            int r2 = -r2
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            int r2 = r2.f6585g
            int r2 = -r2
            r10.b(r0, r1, r2)
        L_0x01bd:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x0401
            goto L_0x015b
        L_0x01c6:
            r0 = r0[r3]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.f6494f
            if (r1 == 0) goto L_0x01ef
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r0)
            if (r0 == 0) goto L_0x0401
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6660k
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6660k
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            int r2 = r2.t()
            int r2 = -r2
            r10.b(r0, r1, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            int r2 = r2.f6585g
            goto L_0x0165
        L_0x01ef:
            boolean r0 = r7 instanceof androidx.constraintlayout.core.widgets.g
            if (r0 != 0) goto L_0x0401
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r7.U()
            if (r0 == 0) goto L_0x0401
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.r(r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.f6494f
            if (r0 != 0) goto L_0x0401
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.U()
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            int r2 = r2.p0()
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            int r2 = r2.f6585g
            r10.b(r0, r1, r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x0401
            goto L_0x015b
        L_0x022f:
            if (r1 != 0) goto L_0x027e
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = r10.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r1 != r7) goto L_0x027e
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            int r1 = r0.f6571x
            if (r1 == r4) goto L_0x0250
            if (r1 == r6) goto L_0x0240
            goto L_0x0281
        L_0x0240:
            boolean r0 = r0.D0()
            if (r0 != 0) goto L_0x0281
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            int r1 = r0.f6569w
            if (r1 != r6) goto L_0x024d
            goto L_0x0281
        L_0x024d:
            androidx.constraintlayout.core.widgets.analyzer.k r0 = r0.f6533e
            goto L_0x0259
        L_0x0250:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.U()
            if (r0 != 0) goto L_0x0257
            goto L_0x0281
        L_0x0257:
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
        L_0x0259:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r10.f6595e
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r1 = r1.f6590l
            r1.add(r0)
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r0 = r0.f6589k
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r10.f6595e
            r0.add(r1)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            r0.f6580b = r5
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r0 = r0.f6589k
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            r0.add(r1)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r0 = r0.f6589k
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            r0.add(r1)
            goto L_0x0281
        L_0x027e:
            r0.b(r10)
        L_0x0281:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r1 = r0.Y
            r7 = r1[r4]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r7.f6494f
            if (r8 == 0) goto L_0x02ea
            r9 = r1[r6]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r9.f6494f
            if (r9 == 0) goto L_0x02ea
            boolean r0 = r0.D0()
            if (r0 == 0) goto L_0x02b5
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r1 = r1.Y
            r1 = r1[r4]
            int r1 = r1.g()
            r0.f6584f = r1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r1 = r1.Y
            r1 = r1[r6]
            int r1 = r1.g()
            int r1 = -r1
            r0.f6584f = r1
            goto L_0x02d7
        L_0x02b5:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r0.Y
            r0 = r0[r4]
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r1 = r1.Y
            r1 = r1[r6]
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.h(r1)
            if (r0 == 0) goto L_0x02ce
            r0.b(r10)
        L_0x02ce:
            if (r1 == 0) goto L_0x02d3
            r1.b(r10)
        L_0x02d3:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun.RunType.CENTER
            r10.f6600j = r0
        L_0x02d7:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x03f3
        L_0x02df:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6660k
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6661l
        L_0x02e5:
            r10.c(r0, r1, r5, r2)
            goto L_0x03f3
        L_0x02ea:
            r9 = 0
            if (r8 == 0) goto L_0x0336
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r7)
            if (r0 == 0) goto L_0x03f3
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r2.Y
            r2 = r2[r4]
            int r2 = r2.g()
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            r10.c(r0, r1, r5, r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x031c
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6660k
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6661l
            r10.c(r0, r1, r5, r2)
        L_0x031c:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r10.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x03f3
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            float r0 = r0.A()
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 <= 0) goto L_0x03f3
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.analyzer.k r0 = r0.f6533e
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = r0.f6594d
            if (r2 != r1) goto L_0x03f3
            goto L_0x03d9
        L_0x0336:
            r4 = r1[r6]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r4.f6494f
            r8 = -1
            if (r7 == 0) goto L_0x0366
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r4)
            if (r0 == 0) goto L_0x03f3
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r2 = r2.Y
            r2 = r2[r6]
            int r2 = r2.g()
            int r2 = -r2
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            r10.c(r0, r1, r8, r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x03f3
            goto L_0x02df
        L_0x0366:
            r1 = r1[r3]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r1.f6494f
            if (r3 == 0) goto L_0x0388
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.h(r1)
            if (r0 == 0) goto L_0x03f3
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6660k
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6660k
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6661l
            r10.c(r0, r1, r8, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            goto L_0x02e5
        L_0x0388:
            boolean r1 = r0 instanceof androidx.constraintlayout.core.widgets.g
            if (r1 != 0) goto L_0x03f3
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.U()
            if (r0 == 0) goto L_0x03f3
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.U()
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r0.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6598h
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r10.f6592b
            int r2 = r2.p0()
            r10.b(r1, r0, r2)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6599i
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6595e
            r10.c(r0, r1, r5, r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            boolean r0 = r0.q0()
            if (r0 == 0) goto L_0x03c1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r10.f6660k
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r10.f6598h
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r10.f6661l
            r10.c(r0, r1, r5, r2)
        L_0x03c1:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r10.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x03f3
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            float r0 = r0.A()
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 <= 0) goto L_0x03f3
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r10.f6592b
            androidx.constraintlayout.core.widgets.analyzer.k r0 = r0.f6533e
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = r0.f6594d
            if (r2 != r1) goto L_0x03f3
        L_0x03d9:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r0.f6595e
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.d> r0 = r0.f6589k
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r10.f6595e
            r0.add(r1)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r10.f6592b
            androidx.constraintlayout.core.widgets.analyzer.k r1 = r1.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r1.f6595e
            r0.add(r1)
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            r0.f6579a = r10
        L_0x03f3:
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            java.util.List<androidx.constraintlayout.core.widgets.analyzer.DependencyNode> r0 = r0.f6590l
            int r0 = r0.size()
            if (r0 != 0) goto L_0x0401
            androidx.constraintlayout.core.widgets.analyzer.f r0 = r10.f6595e
            r0.f6581c = r5
        L_0x0401:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.m.d():void");
    }

    public void e() {
        DependencyNode dependencyNode = this.f6598h;
        if (dependencyNode.f6588j) {
            this.f6592b.g2(dependencyNode.f6585g);
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f6593c = null;
        this.f6598h.c();
        this.f6599i.c();
        this.f6660k.c();
        this.f6595e.c();
        this.f6597g = false;
    }

    /* access modifiers changed from: package-private */
    public void n() {
        this.f6597g = false;
        this.f6598h.c();
        this.f6598h.f6588j = false;
        this.f6599i.c();
        this.f6599i.f6588j = false;
        this.f6660k.c();
        this.f6660k.f6588j = false;
        this.f6595e.f6588j = false;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        return this.f6594d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f6592b.f6571x == 0;
    }

    public String toString() {
        return "VerticalRun " + this.f6592b.y();
    }
}
