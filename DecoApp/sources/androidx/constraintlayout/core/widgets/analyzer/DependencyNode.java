package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.List;

public class DependencyNode implements d {

    /* renamed from: a  reason: collision with root package name */
    public d f6579a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6580b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6581c = false;

    /* renamed from: d  reason: collision with root package name */
    WidgetRun f6582d;

    /* renamed from: e  reason: collision with root package name */
    Type f6583e = Type.UNKNOWN;

    /* renamed from: f  reason: collision with root package name */
    int f6584f;

    /* renamed from: g  reason: collision with root package name */
    public int f6585g;

    /* renamed from: h  reason: collision with root package name */
    int f6586h = 1;

    /* renamed from: i  reason: collision with root package name */
    f f6587i = null;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6588j = false;

    /* renamed from: k  reason: collision with root package name */
    List<d> f6589k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    List<DependencyNode> f6590l = new ArrayList();

    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f6582d = widgetRun;
    }

    public void a(d dVar) {
        for (DependencyNode dependencyNode : this.f6590l) {
            if (!dependencyNode.f6588j) {
                return;
            }
        }
        this.f6581c = true;
        d dVar2 = this.f6579a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f6580b) {
            this.f6582d.a(this);
            return;
        }
        DependencyNode dependencyNode2 = null;
        int i10 = 0;
        for (DependencyNode next : this.f6590l) {
            if (!(next instanceof f)) {
                i10++;
                dependencyNode2 = next;
            }
        }
        if (dependencyNode2 != null && i10 == 1 && dependencyNode2.f6588j) {
            f fVar = this.f6587i;
            if (fVar != null) {
                if (fVar.f6588j) {
                    this.f6584f = this.f6586h * fVar.f6585g;
                } else {
                    return;
                }
            }
            e(dependencyNode2.f6585g + this.f6584f);
        }
        d dVar3 = this.f6579a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f6589k.add(dVar);
        if (this.f6588j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f6590l.clear();
        this.f6589k.clear();
        this.f6588j = false;
        this.f6585g = 0;
        this.f6581c = false;
        this.f6580b = false;
    }

    public String d() {
        StringBuilder sb2;
        String str;
        String y10 = this.f6582d.f6592b.y();
        Type type = this.f6583e;
        if (type == Type.LEFT || type == Type.RIGHT) {
            sb2 = new StringBuilder();
            sb2.append(y10);
            str = "_HORIZONTAL";
        } else {
            sb2 = new StringBuilder();
            sb2.append(y10);
            str = "_VERTICAL";
        }
        sb2.append(str);
        String sb3 = sb2.toString();
        return sb3 + ":" + this.f6583e.name();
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

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6582d.f6592b.y());
        sb2.append(":");
        sb2.append(this.f6583e);
        sb2.append("(");
        sb2.append(this.f6588j ? Integer.valueOf(this.f6585g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f6590l.size());
        sb2.append(":d=");
        sb2.append(this.f6589k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
