package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.a;

public class d extends a {

    /* renamed from: n0  reason: collision with root package name */
    protected float f6420n0 = 0.5f;

    /* renamed from: o0  reason: collision with root package name */
    protected State.Chain f6421o0 = State.Chain.SPREAD;

    public d(State state, State.Helper helper) {
        super(state, helper);
    }

    /* renamed from: Q0 */
    public d n(float f10) {
        this.f6420n0 = f10;
        return this;
    }

    public float R0() {
        return this.f6420n0;
    }

    public State.Chain S0() {
        return State.Chain.SPREAD;
    }

    public d T0(State.Chain chain) {
        this.f6421o0 = chain;
        return this;
    }
}
