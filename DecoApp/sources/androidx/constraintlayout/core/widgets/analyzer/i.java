package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.f;

class i extends WidgetRun {
    public i(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f6533e.f();
        constraintWidget.f6535f.f();
        this.f6596f = ((f) constraintWidget).m2();
    }

    private void u(DependencyNode dependencyNode) {
        this.f6598h.f6589k.add(dependencyNode);
        dependencyNode.f6590l.add(this.f6598h);
    }

    public void a(d dVar) {
        DependencyNode dependencyNode = this.f6598h;
        if (dependencyNode.f6581c && !dependencyNode.f6588j) {
            this.f6598h.e((int) ((((float) dependencyNode.f6590l.get(0).f6585g) * ((f) this.f6592b).q2()) + 0.5f));
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        WidgetRun widgetRun;
        DependencyNode dependencyNode;
        DependencyNode dependencyNode2;
        f fVar = (f) this.f6592b;
        int n22 = fVar.n2();
        int p22 = fVar.p2();
        fVar.q2();
        if (fVar.m2() == 1) {
            DependencyNode dependencyNode3 = this.f6598h;
            if (n22 != -1) {
                dependencyNode3.f6590l.add(this.f6592b.f6530c0.f6533e.f6598h);
                this.f6592b.f6530c0.f6533e.f6598h.f6589k.add(this.f6598h);
                dependencyNode2 = this.f6598h;
            } else if (p22 != -1) {
                dependencyNode3.f6590l.add(this.f6592b.f6530c0.f6533e.f6599i);
                this.f6592b.f6530c0.f6533e.f6599i.f6589k.add(this.f6598h);
                dependencyNode2 = this.f6598h;
                n22 = -p22;
            } else {
                dependencyNode3.f6580b = true;
                dependencyNode3.f6590l.add(this.f6592b.f6530c0.f6533e.f6599i);
                this.f6592b.f6530c0.f6533e.f6599i.f6589k.add(this.f6598h);
                u(this.f6592b.f6533e.f6598h);
                widgetRun = this.f6592b.f6533e;
            }
            dependencyNode2.f6584f = n22;
            u(this.f6592b.f6533e.f6598h);
            widgetRun = this.f6592b.f6533e;
        } else {
            DependencyNode dependencyNode4 = this.f6598h;
            if (n22 != -1) {
                dependencyNode4.f6590l.add(this.f6592b.f6530c0.f6535f.f6598h);
                this.f6592b.f6530c0.f6535f.f6598h.f6589k.add(this.f6598h);
                dependencyNode = this.f6598h;
            } else if (p22 != -1) {
                dependencyNode4.f6590l.add(this.f6592b.f6530c0.f6535f.f6599i);
                this.f6592b.f6530c0.f6535f.f6599i.f6589k.add(this.f6598h);
                dependencyNode = this.f6598h;
                n22 = -p22;
            } else {
                dependencyNode4.f6580b = true;
                dependencyNode4.f6590l.add(this.f6592b.f6530c0.f6535f.f6599i);
                this.f6592b.f6530c0.f6535f.f6599i.f6589k.add(this.f6598h);
                u(this.f6592b.f6535f.f6598h);
                widgetRun = this.f6592b.f6535f;
            }
            dependencyNode.f6584f = n22;
            u(this.f6592b.f6535f.f6598h);
            widgetRun = this.f6592b.f6535f;
        }
        u(widgetRun.f6599i);
    }

    public void e() {
        if (((f) this.f6592b).m2() == 1) {
            this.f6592b.f2(this.f6598h.f6585g);
        } else {
            this.f6592b.g2(this.f6598h.f6585g);
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f6598h.c();
    }

    /* access modifiers changed from: package-private */
    public void n() {
        this.f6598h.f6588j = false;
        this.f6599i.f6588j = false;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        return false;
    }
}
