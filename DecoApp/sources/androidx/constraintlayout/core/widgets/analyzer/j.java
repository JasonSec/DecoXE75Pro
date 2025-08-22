package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.a;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;

class j extends WidgetRun {
    public j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    private void u(DependencyNode dependencyNode) {
        this.f6598h.f6589k.add(dependencyNode);
        dependencyNode.f6590l.add(this.f6598h);
    }

    public void a(d dVar) {
        a aVar = (a) this.f6592b;
        int p22 = aVar.p2();
        int i10 = 0;
        int i11 = -1;
        for (DependencyNode dependencyNode : this.f6598h.f6590l) {
            int i12 = dependencyNode.f6585g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (p22 == 0 || p22 == 2) {
            this.f6598h.e(i11 + aVar.q2());
        } else {
            this.f6598h.e(i10 + aVar.q2());
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        WidgetRun widgetRun;
        ConstraintWidget constraintWidget = this.f6592b;
        if (constraintWidget instanceof a) {
            this.f6598h.f6580b = true;
            a aVar = (a) constraintWidget;
            int p22 = aVar.p2();
            boolean o22 = aVar.o2();
            int i10 = 0;
            if (p22 == 0) {
                this.f6598h.f6583e = DependencyNode.Type.LEFT;
                while (i10 < aVar.B1) {
                    ConstraintWidget constraintWidget2 = aVar.A1[i10];
                    if (o22 || constraintWidget2.l0() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f6533e.f6598h;
                        dependencyNode.f6589k.add(this.f6598h);
                        this.f6598h.f6590l.add(dependencyNode);
                    }
                    i10++;
                }
            } else if (p22 != 1) {
                if (p22 == 2) {
                    this.f6598h.f6583e = DependencyNode.Type.TOP;
                    while (i10 < aVar.B1) {
                        ConstraintWidget constraintWidget3 = aVar.A1[i10];
                        if (o22 || constraintWidget3.l0() != 8) {
                            DependencyNode dependencyNode2 = constraintWidget3.f6535f.f6598h;
                            dependencyNode2.f6589k.add(this.f6598h);
                            this.f6598h.f6590l.add(dependencyNode2);
                        }
                        i10++;
                    }
                } else if (p22 == 3) {
                    this.f6598h.f6583e = DependencyNode.Type.BOTTOM;
                    while (i10 < aVar.B1) {
                        ConstraintWidget constraintWidget4 = aVar.A1[i10];
                        if (o22 || constraintWidget4.l0() != 8) {
                            DependencyNode dependencyNode3 = constraintWidget4.f6535f.f6599i;
                            dependencyNode3.f6589k.add(this.f6598h);
                            this.f6598h.f6590l.add(dependencyNode3);
                        }
                        i10++;
                    }
                } else {
                    return;
                }
                u(this.f6592b.f6535f.f6598h);
                widgetRun = this.f6592b.f6535f;
                u(widgetRun.f6599i);
            } else {
                this.f6598h.f6583e = DependencyNode.Type.RIGHT;
                while (i10 < aVar.B1) {
                    ConstraintWidget constraintWidget5 = aVar.A1[i10];
                    if (o22 || constraintWidget5.l0() != 8) {
                        DependencyNode dependencyNode4 = constraintWidget5.f6533e.f6599i;
                        dependencyNode4.f6589k.add(this.f6598h);
                        this.f6598h.f6590l.add(dependencyNode4);
                    }
                    i10++;
                }
            }
            u(this.f6592b.f6533e.f6598h);
            widgetRun = this.f6592b.f6533e;
            u(widgetRun.f6599i);
        }
    }

    public void e() {
        ConstraintWidget constraintWidget = this.f6592b;
        if (constraintWidget instanceof a) {
            int p22 = ((a) constraintWidget).p2();
            if (p22 == 0 || p22 == 1) {
                this.f6592b.f2(this.f6598h.f6585g);
            } else {
                this.f6592b.g2(this.f6598h.f6585g);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f6593c = null;
        this.f6598h.c();
    }

    /* access modifiers changed from: package-private */
    public void n() {
        this.f6598h.f6588j = false;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        return false;
    }
}
