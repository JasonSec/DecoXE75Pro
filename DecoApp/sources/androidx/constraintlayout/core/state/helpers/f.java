package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.c;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

public class f implements e, c {

    /* renamed from: a  reason: collision with root package name */
    final State f6422a;

    /* renamed from: b  reason: collision with root package name */
    private int f6423b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.f f6424c;

    /* renamed from: d  reason: collision with root package name */
    private int f6425d = -1;

    /* renamed from: e  reason: collision with root package name */
    private int f6426e = -1;

    /* renamed from: f  reason: collision with root package name */
    private float f6427f = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    private Object f6428g;

    public f(State state) {
        this.f6422a = state;
    }

    public ConstraintWidget a() {
        if (this.f6424c == null) {
            this.f6424c = new androidx.constraintlayout.core.widgets.f();
        }
        return this.f6424c;
    }

    public void b() {
        this.f6424c.B2(this.f6423b);
        int i10 = this.f6425d;
        if (i10 != -1) {
            this.f6424c.w2(i10);
            return;
        }
        int i11 = this.f6426e;
        if (i11 != -1) {
            this.f6424c.x2(i11);
        } else {
            this.f6424c.y2(this.f6427f);
        }
    }

    public void c(ConstraintWidget constraintWidget) {
        this.f6424c = constraintWidget instanceof androidx.constraintlayout.core.widgets.f ? (androidx.constraintlayout.core.widgets.f) constraintWidget : null;
    }

    public void d(Object obj) {
        this.f6428g = obj;
    }

    public e e() {
        return null;
    }

    public f f(Object obj) {
        this.f6425d = -1;
        this.f6426e = this.f6422a.f(obj);
        this.f6427f = 0.0f;
        return this;
    }

    public int g() {
        return this.f6423b;
    }

    public Object getKey() {
        return this.f6428g;
    }

    public f h(float f10) {
        this.f6425d = -1;
        this.f6426e = -1;
        this.f6427f = f10;
        return this;
    }

    public void i(int i10) {
        this.f6423b = i10;
    }

    public f j(Object obj) {
        this.f6425d = this.f6422a.f(obj);
        this.f6426e = -1;
        this.f6427f = 0.0f;
        return this;
    }
}
