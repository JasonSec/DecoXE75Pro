package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

public abstract class WidgetRun implements d {

    /* renamed from: a  reason: collision with root package name */
    public int f6591a;

    /* renamed from: b  reason: collision with root package name */
    ConstraintWidget f6592b;

    /* renamed from: c  reason: collision with root package name */
    l f6593c;

    /* renamed from: d  reason: collision with root package name */
    protected ConstraintWidget.DimensionBehaviour f6594d;

    /* renamed from: e  reason: collision with root package name */
    f f6595e = new f(this);

    /* renamed from: f  reason: collision with root package name */
    public int f6596f = 0;

    /* renamed from: g  reason: collision with root package name */
    boolean f6597g = false;

    /* renamed from: h  reason: collision with root package name */
    public DependencyNode f6598h = new DependencyNode(this);

    /* renamed from: i  reason: collision with root package name */
    public DependencyNode f6599i = new DependencyNode(this);

    /* renamed from: j  reason: collision with root package name */
    protected RunType f6600j = RunType.NONE;

    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6601a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type[] r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6601a = r0
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6601a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6601a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f6601a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f6601a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.WidgetRun.a.<clinit>():void");
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f6592b = constraintWidget;
    }

    private void o(int i10, int i11) {
        int i12;
        f fVar;
        int i13 = this.f6591a;
        if (i13 != 0) {
            if (i13 == 1) {
                int g10 = g(this.f6595e.f6638m, i10);
                fVar = this.f6595e;
                i12 = Math.min(g10, i11);
                fVar.e(i12);
            } else if (i13 == 2) {
                ConstraintWidget U = this.f6592b.U();
                if (U != null) {
                    f fVar2 = (i10 == 0 ? U.f6533e : U.f6535f).f6595e;
                    if (fVar2.f6588j) {
                        ConstraintWidget constraintWidget = this.f6592b;
                        i11 = (int) ((((float) fVar2.f6585g) * (i10 == 0 ? constraintWidget.B : constraintWidget.E)) + 0.5f);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (i13 == 3) {
                ConstraintWidget constraintWidget2 = this.f6592b;
                WidgetRun widgetRun = constraintWidget2.f6533e;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f6594d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.f6591a == 3) {
                    m mVar = constraintWidget2.f6535f;
                    if (mVar.f6594d == dimensionBehaviour2 && mVar.f6591a == 3) {
                        return;
                    }
                }
                if (i10 == 0) {
                    widgetRun = constraintWidget2.f6535f;
                }
                if (widgetRun.f6595e.f6588j) {
                    float A = constraintWidget2.A();
                    this.f6595e.e(i10 == 1 ? (int) ((((float) widgetRun.f6595e.f6585g) / A) + 0.5f) : (int) ((A * ((float) widgetRun.f6595e.f6585g)) + 0.5f));
                    return;
                }
                return;
            } else {
                return;
            }
        }
        fVar = this.f6595e;
        i12 = g(i11, i10);
        fVar.e(i12);
    }

    public void a(d dVar) {
    }

    /* access modifiers changed from: protected */
    public final void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f6590l.add(dependencyNode2);
        dependencyNode.f6584f = i10;
        dependencyNode2.f6589k.add(dependencyNode);
    }

    /* access modifiers changed from: protected */
    public final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, f fVar) {
        dependencyNode.f6590l.add(dependencyNode2);
        dependencyNode.f6590l.add(this.f6595e);
        dependencyNode.f6586h = i10;
        dependencyNode.f6587i = fVar;
        dependencyNode2.f6589k.add(dependencyNode);
        fVar.f6589k.add(dependencyNode);
    }

    /* access modifiers changed from: package-private */
    public abstract void d();

    /* access modifiers changed from: package-private */
    public abstract void e();

    /* access modifiers changed from: package-private */
    public abstract void f();

    /* access modifiers changed from: protected */
    public final int g(int i10, int i11) {
        int i12;
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f6592b;
            int i13 = constraintWidget.A;
            i12 = Math.max(constraintWidget.f6575z, i10);
            if (i13 > 0) {
                i12 = Math.min(i13, i10);
            }
            if (i12 == i10) {
                return i10;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f6592b;
            int i14 = constraintWidget2.D;
            int max = Math.max(constraintWidget2.C, i10);
            if (i14 > 0) {
                max = Math.min(i14, i10);
            }
            if (i12 == i10) {
                return i10;
            }
        }
        return i12;
    }

    /* access modifiers changed from: protected */
    public final DependencyNode h(ConstraintAnchor constraintAnchor) {
        WidgetRun widgetRun;
        WidgetRun widgetRun2;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f6494f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f6492d;
        int i10 = a.f6601a[constraintAnchor2.f6493e.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                widgetRun2 = constraintWidget.f6533e;
            } else if (i10 == 3) {
                widgetRun = constraintWidget.f6535f;
            } else if (i10 == 4) {
                return constraintWidget.f6535f.f6660k;
            } else {
                if (i10 != 5) {
                    return null;
                }
                widgetRun2 = constraintWidget.f6535f;
            }
            return widgetRun2.f6599i;
        }
        widgetRun = constraintWidget.f6533e;
        return widgetRun.f6598h;
    }

    /* access modifiers changed from: protected */
    public final DependencyNode i(ConstraintAnchor constraintAnchor, int i10) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f6494f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f6492d;
        WidgetRun widgetRun = i10 == 0 ? constraintWidget.f6533e : constraintWidget.f6535f;
        int i11 = a.f6601a[constraintAnchor2.f6493e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f6599i;
        }
        return widgetRun.f6598h;
    }

    public long j() {
        f fVar = this.f6595e;
        if (fVar.f6588j) {
            return (long) fVar.f6585g;
        }
        return 0;
    }

    public boolean k() {
        int size = this.f6598h.f6590l.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f6598h.f6590l.get(i11).f6582d != this) {
                i10++;
            }
        }
        int size2 = this.f6599i.f6590l.size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (this.f6599i.f6590l.get(i12).f6582d != this) {
                i10++;
            }
        }
        return i10 >= 2;
    }

    public boolean l() {
        return this.f6595e.f6588j;
    }

    public boolean m() {
        return this.f6597g;
    }

    /* access modifiers changed from: package-private */
    public abstract void n();

    /* access modifiers changed from: package-private */
    public abstract boolean p();

    /* access modifiers changed from: protected */
    public void q(d dVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        DependencyNode dependencyNode;
        DependencyNode h10 = h(constraintAnchor);
        DependencyNode h11 = h(constraintAnchor2);
        if (h10.f6588j && h11.f6588j) {
            int g10 = h10.f6585g + constraintAnchor.g();
            int g11 = h11.f6585g - constraintAnchor2.g();
            int i11 = g11 - g10;
            if (!this.f6595e.f6588j && this.f6594d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                o(i10, i11);
            }
            f fVar = this.f6595e;
            if (fVar.f6588j) {
                if (fVar.f6585g == i11) {
                    this.f6598h.e(g10);
                    dependencyNode = this.f6599i;
                } else {
                    ConstraintWidget constraintWidget = this.f6592b;
                    float E = i10 == 0 ? constraintWidget.E() : constraintWidget.g0();
                    if (h10 == h11) {
                        g10 = h10.f6585g;
                        g11 = h11.f6585g;
                        E = 0.5f;
                    }
                    this.f6598h.e((int) (((float) g10) + 0.5f + (((float) ((g11 - g10) - this.f6595e.f6585g)) * E)));
                    dependencyNode = this.f6599i;
                    g11 = this.f6598h.f6585g + this.f6595e.f6585g;
                }
                dependencyNode.e(g11);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r(d dVar) {
    }

    /* access modifiers changed from: protected */
    public void s(d dVar) {
    }

    public long t(int i10) {
        int i11;
        f fVar = this.f6595e;
        if (!fVar.f6588j) {
            return 0;
        }
        long j10 = (long) fVar.f6585g;
        if (k()) {
            i11 = this.f6598h.f6584f - this.f6599i.f6584f;
        } else if (i10 != 0) {
            return j10 - ((long) this.f6599i.f6584f);
        } else {
            i11 = this.f6598h.f6584f;
        }
        return j10 + ((long) i11);
    }
}
