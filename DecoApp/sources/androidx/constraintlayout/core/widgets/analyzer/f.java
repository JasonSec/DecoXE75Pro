package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;

class f extends DependencyNode {

    /* renamed from: m  reason: collision with root package name */
    public int f6638m;

    public f(WidgetRun widgetRun) {
        super(widgetRun);
        this.f6583e = widgetRun instanceof k ? DependencyNode.Type.HORIZONTAL_DIMENSION : DependencyNode.Type.VERTICAL_DIMENSION;
    }

    public void e(int i10) {
        if (!this.f6588j) {
            this.f6588j = true;
            this.f6585g = i10;
            for (d next : this.f6589k) {
                next.a(next);
            }
        }
    }
}
