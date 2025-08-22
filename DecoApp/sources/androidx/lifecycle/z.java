package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.arch.core.internal.b;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public class z extends Lifecycle {

    /* renamed from: b  reason: collision with root package name */
    private androidx.arch.core.internal.a<w, a> f12068b;

    /* renamed from: c  reason: collision with root package name */
    private Lifecycle.State f12069c;

    /* renamed from: d  reason: collision with root package name */
    private final WeakReference<x> f12070d;

    /* renamed from: e  reason: collision with root package name */
    private int f12071e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f12072f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f12073g;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<Lifecycle.State> f12074h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f12075i;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        Lifecycle.State f12076a;

        /* renamed from: b  reason: collision with root package name */
        u f12077b;

        a(w wVar, Lifecycle.State state) {
            this.f12077b = Lifecycling.g(wVar);
            this.f12076a = state;
        }

        /* access modifiers changed from: package-private */
        public void a(x xVar, Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            this.f12076a = z.m(this.f12076a, targetState);
            this.f12077b.h(xVar, event);
            this.f12076a = targetState;
        }
    }

    public z(@NonNull x xVar) {
        this(xVar, true);
    }

    private z(@NonNull x xVar, boolean z10) {
        this.f12068b = new androidx.arch.core.internal.a<>();
        this.f12071e = 0;
        this.f12072f = false;
        this.f12073g = false;
        this.f12074h = new ArrayList<>();
        this.f12070d = new WeakReference<>(xVar);
        this.f12069c = Lifecycle.State.INITIALIZED;
        this.f12075i = z10;
    }

    private void d(x xVar) {
        Iterator<Map.Entry<w, a>> descendingIterator = this.f12068b.descendingIterator();
        while (descendingIterator.hasNext() && !this.f12073g) {
            Map.Entry next = descendingIterator.next();
            a aVar = (a) next.getValue();
            while (aVar.f12076a.compareTo(this.f12069c) > 0 && !this.f12073g && this.f12068b.contains((w) next.getKey())) {
                Lifecycle.Event downFrom = Lifecycle.Event.downFrom(aVar.f12076a);
                if (downFrom != null) {
                    p(downFrom.getTargetState());
                    aVar.a(xVar, downFrom);
                    o();
                } else {
                    throw new IllegalStateException("no event down from " + aVar.f12076a);
                }
            }
        }
    }

    private Lifecycle.State e(w wVar) {
        Map.Entry<w, a> n10 = this.f12068b.n(wVar);
        Lifecycle.State state = null;
        Lifecycle.State state2 = n10 != null ? n10.getValue().f12076a : null;
        if (!this.f12074h.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.f12074h;
            state = arrayList.get(arrayList.size() - 1);
        }
        return m(m(this.f12069c, state2), state);
    }

    @VisibleForTesting
    @NonNull
    public static z f(@NonNull x xVar) {
        return new z(xVar, false);
    }

    @SuppressLint({"RestrictedApi"})
    private void g(String str) {
        if (this.f12075i && !androidx.arch.core.executor.a.f().c()) {
            throw new IllegalStateException("Method " + str + " must be called on the main thread");
        }
    }

    private void h(x xVar) {
        b<K, V>.d d10 = this.f12068b.d();
        while (d10.hasNext() && !this.f12073g) {
            Map.Entry entry = (Map.Entry) d10.next();
            a aVar = (a) entry.getValue();
            while (aVar.f12076a.compareTo(this.f12069c) < 0 && !this.f12073g && this.f12068b.contains((w) entry.getKey())) {
                p(aVar.f12076a);
                Lifecycle.Event upFrom = Lifecycle.Event.upFrom(aVar.f12076a);
                if (upFrom != null) {
                    aVar.a(xVar, upFrom);
                    o();
                } else {
                    throw new IllegalStateException("no event up from " + aVar.f12076a);
                }
            }
        }
    }

    private boolean k() {
        if (this.f12068b.size() == 0) {
            return true;
        }
        Lifecycle.State state = this.f12068b.b().getValue().f12076a;
        Lifecycle.State state2 = this.f12068b.f().getValue().f12076a;
        return state == state2 && this.f12069c == state2;
    }

    static Lifecycle.State m(@NonNull Lifecycle.State state, @Nullable Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    private void n(Lifecycle.State state) {
        Lifecycle.State state2 = this.f12069c;
        if (state2 != state) {
            if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
                throw new IllegalStateException("no event down from " + this.f12069c);
            }
            this.f12069c = state;
            if (this.f12072f || this.f12071e != 0) {
                this.f12073g = true;
                return;
            }
            this.f12072f = true;
            r();
            this.f12072f = false;
            if (this.f12069c == Lifecycle.State.DESTROYED) {
                this.f12068b = new androidx.arch.core.internal.a<>();
            }
        }
    }

    private void o() {
        ArrayList<Lifecycle.State> arrayList = this.f12074h;
        arrayList.remove(arrayList.size() - 1);
    }

    private void p(Lifecycle.State state) {
        this.f12074h.add(state);
    }

    private void r() {
        x xVar = this.f12070d.get();
        if (xVar != null) {
            while (true) {
                boolean k10 = k();
                this.f12073g = false;
                if (!k10) {
                    if (this.f12069c.compareTo(this.f12068b.b().getValue().f12076a) < 0) {
                        d(xVar);
                    }
                    Map.Entry<w, a> f10 = this.f12068b.f();
                    if (!this.f12073g && f10 != null && this.f12069c.compareTo(f10.getValue().f12076a) > 0) {
                        h(xVar);
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
    }

    public void a(@NonNull w wVar) {
        x xVar;
        g("addObserver");
        Lifecycle.State state = this.f12069c;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        a aVar = new a(wVar, state2);
        if (this.f12068b.k(wVar, aVar) == null && (xVar = this.f12070d.get()) != null) {
            boolean z10 = this.f12071e != 0 || this.f12072f;
            Lifecycle.State e10 = e(wVar);
            this.f12071e++;
            while (aVar.f12076a.compareTo(e10) < 0 && this.f12068b.contains(wVar)) {
                p(aVar.f12076a);
                Lifecycle.Event upFrom = Lifecycle.Event.upFrom(aVar.f12076a);
                if (upFrom != null) {
                    aVar.a(xVar, upFrom);
                    o();
                    e10 = e(wVar);
                } else {
                    throw new IllegalStateException("no event up from " + aVar.f12076a);
                }
            }
            if (!z10) {
                r();
            }
            this.f12071e--;
        }
    }

    @NonNull
    public Lifecycle.State b() {
        return this.f12069c;
    }

    public void c(@NonNull w wVar) {
        g("removeObserver");
        this.f12068b.m(wVar);
    }

    public int i() {
        g("getObserverCount");
        return this.f12068b.size();
    }

    public void j(@NonNull Lifecycle.Event event) {
        g("handleLifecycleEvent");
        n(event.getTargetState());
    }

    @MainThread
    @Deprecated
    public void l(@NonNull Lifecycle.State state) {
        g("markState");
        q(state);
    }

    @MainThread
    public void q(@NonNull Lifecycle.State state) {
        g("setCurrentState");
        n(state);
    }
}
