package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.helpers.e;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.h;
import java.util.ArrayList;
import java.util.Collections;

public class a extends ConstraintReference implements e {

    /* renamed from: j0  reason: collision with root package name */
    protected final State f6407j0;

    /* renamed from: k0  reason: collision with root package name */
    final State.Helper f6408k0;

    /* renamed from: l0  reason: collision with root package name */
    protected ArrayList<Object> f6409l0 = new ArrayList<>();

    /* renamed from: m0  reason: collision with root package name */
    private h f6410m0;

    public a(State state, State.Helper helper) {
        super(state);
        this.f6407j0 = state;
        this.f6408k0 = helper;
    }

    public a M0(Object... objArr) {
        Collections.addAll(this.f6409l0, objArr);
        return this;
    }

    public h N0() {
        return this.f6410m0;
    }

    public State.Helper O0() {
        return this.f6408k0;
    }

    public void P0(h hVar) {
        this.f6410m0 = hVar;
    }

    public ConstraintWidget a() {
        return N0();
    }

    public void b() {
    }
}
