package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class o0 {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f9935a;

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<e1> f9936b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final Map<e1, a> f9937c = new HashMap();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final Lifecycle f9938a;

        /* renamed from: b  reason: collision with root package name */
        private u f9939b;

        a(@NonNull Lifecycle lifecycle, @NonNull u uVar) {
            this.f9938a = lifecycle;
            this.f9939b = uVar;
            lifecycle.a(uVar);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f9938a.c(this.f9939b);
            this.f9939b = null;
        }
    }

    public o0(@NonNull Runnable runnable) {
        this.f9935a = runnable;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(e1 e1Var, x xVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            l(e1Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(Lifecycle.State state, e1 e1Var, x xVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.upTo(state)) {
            c(e1Var);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            l(e1Var);
        } else if (event == Lifecycle.Event.downFrom(state)) {
            this.f9936b.remove(e1Var);
            this.f9935a.run();
        }
    }

    public void c(@NonNull e1 e1Var) {
        this.f9936b.add(e1Var);
        this.f9935a.run();
    }

    public void d(@NonNull e1 e1Var, @NonNull x xVar) {
        c(e1Var);
        Lifecycle lifecycle = xVar.getLifecycle();
        a remove = this.f9937c.remove(e1Var);
        if (remove != null) {
            remove.a();
        }
        this.f9937c.put(e1Var, new a(lifecycle, new m0(this, e1Var)));
    }

    @SuppressLint({"LambdaLast"})
    public void e(@NonNull e1 e1Var, @NonNull x xVar, @NonNull Lifecycle.State state) {
        Lifecycle lifecycle = xVar.getLifecycle();
        a remove = this.f9937c.remove(e1Var);
        if (remove != null) {
            remove.a();
        }
        this.f9937c.put(e1Var, new a(lifecycle, new n0(this, state, e1Var)));
    }

    public void h(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        Iterator<e1> it2 = this.f9936b.iterator();
        while (it2.hasNext()) {
            it2.next().d(menu, menuInflater);
        }
    }

    public void i(@NonNull Menu menu) {
        Iterator<e1> it2 = this.f9936b.iterator();
        while (it2.hasNext()) {
            it2.next().a(menu);
        }
    }

    public boolean j(@NonNull MenuItem menuItem) {
        Iterator<e1> it2 = this.f9936b.iterator();
        while (it2.hasNext()) {
            if (it2.next().c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void k(@NonNull Menu menu) {
        Iterator<e1> it2 = this.f9936b.iterator();
        while (it2.hasNext()) {
            it2.next().b(menu);
        }
    }

    public void l(@NonNull e1 e1Var) {
        this.f9936b.remove(e1Var);
        a remove = this.f9937c.remove(e1Var);
        if (remove != null) {
            remove.a();
        }
        this.f9935a.run();
    }
}
