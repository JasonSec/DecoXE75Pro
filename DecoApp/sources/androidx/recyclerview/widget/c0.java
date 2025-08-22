package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public abstract class c0 extends RecyclerView.ItemAnimator {

    /* renamed from: m  reason: collision with root package name */
    private static final boolean f13346m = false;

    /* renamed from: n  reason: collision with root package name */
    private static final String f13347n = "SimpleItemAnimator";

    /* renamed from: l  reason: collision with root package name */
    boolean f13348l = true;

    public abstract boolean D(RecyclerView.a0 a0Var);

    public abstract boolean E(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i10, int i11, int i12, int i13);

    public abstract boolean F(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13);

    public abstract boolean G(RecyclerView.a0 a0Var);

    public final void H(RecyclerView.a0 a0Var) {
        Q(a0Var);
        h(a0Var);
    }

    public final void I(RecyclerView.a0 a0Var) {
        R(a0Var);
    }

    public final void J(RecyclerView.a0 a0Var, boolean z10) {
        S(a0Var, z10);
        h(a0Var);
    }

    public final void K(RecyclerView.a0 a0Var, boolean z10) {
        T(a0Var, z10);
    }

    public final void L(RecyclerView.a0 a0Var) {
        U(a0Var);
        h(a0Var);
    }

    public final void M(RecyclerView.a0 a0Var) {
        V(a0Var);
    }

    public final void N(RecyclerView.a0 a0Var) {
        W(a0Var);
        h(a0Var);
    }

    public final void O(RecyclerView.a0 a0Var) {
        X(a0Var);
    }

    public boolean P() {
        return this.f13348l;
    }

    public void Q(RecyclerView.a0 a0Var) {
    }

    public void R(RecyclerView.a0 a0Var) {
    }

    public void S(RecyclerView.a0 a0Var, boolean z10) {
    }

    public void T(RecyclerView.a0 a0Var, boolean z10) {
    }

    public void U(RecyclerView.a0 a0Var) {
    }

    public void V(RecyclerView.a0 a0Var) {
    }

    public void W(RecyclerView.a0 a0Var) {
    }

    public void X(RecyclerView.a0 a0Var) {
    }

    public void Y(boolean z10) {
        this.f13348l = z10;
    }

    public boolean a(@NonNull RecyclerView.a0 a0Var, @Nullable RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2) {
        int i10;
        int i11;
        if (cVar == null || ((i10 = cVar.f13118a) == (i11 = cVar2.f13118a) && cVar.f13119b == cVar2.f13119b)) {
            return D(a0Var);
        }
        return F(a0Var, i10, cVar.f13119b, i11, cVar2.f13119b);
    }

    public boolean b(@NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2, @NonNull RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f13118a;
        int i13 = cVar.f13119b;
        if (a0Var2.O()) {
            int i14 = cVar.f13118a;
            i10 = cVar.f13119b;
            i11 = i14;
        } else {
            i11 = cVar2.f13118a;
            i10 = cVar2.f13119b;
        }
        return E(a0Var, a0Var2, i12, i13, i11, i10);
    }

    public boolean c(@NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @Nullable RecyclerView.ItemAnimator.c cVar2) {
        int i10 = cVar.f13118a;
        int i11 = cVar.f13119b;
        View view = a0Var.f13134a;
        int left = cVar2 == null ? view.getLeft() : cVar2.f13118a;
        int top = cVar2 == null ? view.getTop() : cVar2.f13119b;
        if (a0Var.A() || (i10 == left && i11 == top)) {
            return G(a0Var);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return F(a0Var, i10, i11, left, top);
    }

    public boolean d(@NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2) {
        int i10 = cVar.f13118a;
        int i11 = cVar2.f13118a;
        if (i10 == i11 && cVar.f13119b == cVar2.f13119b) {
            L(a0Var);
            return false;
        }
        return F(a0Var, i10, cVar.f13119b, i11, cVar2.f13119b);
    }

    public boolean f(@NonNull RecyclerView.a0 a0Var) {
        return !this.f13348l || a0Var.y();
    }
}
