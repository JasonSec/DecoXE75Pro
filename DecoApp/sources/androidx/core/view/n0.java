package androidx.core.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;

public final /* synthetic */ class n0 implements u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o0 f9928a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Lifecycle.State f9929b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e1 f9930c;

    public /* synthetic */ n0(o0 o0Var, Lifecycle.State state, e1 e1Var) {
        this.f9928a = o0Var;
        this.f9929b = state;
        this.f9930c = e1Var;
    }

    public final void h(x xVar, Lifecycle.Event event) {
        this.f9928a.g(this.f9929b, this.f9930c, xVar, event);
    }
}
