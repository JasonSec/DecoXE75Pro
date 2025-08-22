package androidx.recyclerview.widget;

import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.r;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g0;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

class h implements w.b {

    /* renamed from: a  reason: collision with root package name */
    private final ConcatAdapter f13443a;

    /* renamed from: b  reason: collision with root package name */
    private final k0 f13444b;

    /* renamed from: c  reason: collision with root package name */
    private List<WeakReference<RecyclerView>> f13445c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final IdentityHashMap<RecyclerView.a0, w> f13446d = new IdentityHashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private List<w> f13447e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private a f13448f = new a();
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final ConcatAdapter.Config.StableIdMode f13449g;

    /* renamed from: h  reason: collision with root package name */
    private final g0 f13450h;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        w f13451a;

        /* renamed from: b  reason: collision with root package name */
        int f13452b;

        /* renamed from: c  reason: collision with root package name */
        boolean f13453c;

        a() {
        }
    }

    h(ConcatAdapter concatAdapter, ConcatAdapter.Config config) {
        g0 cVar;
        this.f13443a = concatAdapter;
        this.f13444b = config.f13048a ? new k0.a() : new k0.b();
        ConcatAdapter.Config.StableIdMode stableIdMode = config.f13049b;
        this.f13449g = stableIdMode;
        if (stableIdMode == ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
            cVar = new g0.b();
        } else if (stableIdMode == ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
            cVar = new g0.a();
        } else if (stableIdMode == ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
            cVar = new g0.c();
        } else {
            throw new IllegalArgumentException("unknown stable id mode");
        }
        this.f13450h = cVar;
    }

    private void H(a aVar) {
        aVar.f13453c = false;
        aVar.f13451a = null;
        aVar.f13452b = -1;
        this.f13448f = aVar;
    }

    private void j() {
        RecyclerView.Adapter.StateRestorationPolicy l10 = l();
        if (l10 != this.f13443a.getStateRestorationPolicy()) {
            this.f13443a.h(l10);
        }
    }

    private RecyclerView.Adapter.StateRestorationPolicy l() {
        for (w next : this.f13447e) {
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy = next.f13752c.getStateRestorationPolicy();
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy2 = RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            if (stateRestorationPolicy == stateRestorationPolicy2) {
                return stateRestorationPolicy2;
            }
            if (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY && next.b() == 0) {
                return stateRestorationPolicy2;
            }
        }
        return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    }

    private int m(w wVar) {
        w next;
        Iterator<w> it2 = this.f13447e.iterator();
        int i10 = 0;
        while (it2.hasNext() && (next = it2.next()) != wVar) {
            i10 += next.b();
        }
        return i10;
    }

    @NonNull
    private a n(int i10) {
        a aVar = this.f13448f;
        if (aVar.f13453c) {
            aVar = new a();
        } else {
            aVar.f13453c = true;
        }
        Iterator<w> it2 = this.f13447e.iterator();
        int i11 = i10;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            w next = it2.next();
            if (next.b() > i11) {
                aVar.f13451a = next;
                aVar.f13452b = i11;
                break;
            }
            i11 -= next.b();
        }
        if (aVar.f13451a != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i10);
    }

    @Nullable
    private w o(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        int x10 = x(adapter);
        if (x10 == -1) {
            return null;
        }
        return this.f13447e.get(x10);
    }

    @NonNull
    private w v(RecyclerView.a0 a0Var) {
        w wVar = this.f13446d.get(a0Var);
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalStateException("Cannot find wrapper for " + a0Var + ", seems like it is not bound by this adapter: " + this);
    }

    private int x(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        int size = this.f13447e.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13447e.get(i10).f13752c == adapter) {
                return i10;
            }
        }
        return -1;
    }

    private boolean y(RecyclerView recyclerView) {
        for (WeakReference<RecyclerView> weakReference : this.f13445c) {
            if (weakReference.get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    public void A(RecyclerView.a0 a0Var, int i10) {
        a n10 = n(i10);
        this.f13446d.put(a0Var, n10.f13451a);
        n10.f13451a.e(a0Var, n10.f13452b);
        H(n10);
    }

    public RecyclerView.a0 B(ViewGroup viewGroup, int i10) {
        return this.f13444b.a(i10).f(viewGroup, i10);
    }

    public void C(RecyclerView recyclerView) {
        int size = this.f13445c.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference weakReference = this.f13445c.get(size);
            if (weakReference.get() == null) {
                this.f13445c.remove(size);
            } else if (weakReference.get() == recyclerView) {
                this.f13445c.remove(size);
                break;
            }
            size--;
        }
        for (w wVar : this.f13447e) {
            wVar.f13752c.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public boolean D(RecyclerView.a0 a0Var) {
        w wVar = this.f13446d.get(a0Var);
        if (wVar != null) {
            boolean onFailedToRecycleView = wVar.f13752c.onFailedToRecycleView(a0Var);
            this.f13446d.remove(a0Var);
            return onFailedToRecycleView;
        }
        throw new IllegalStateException("Cannot find wrapper for " + a0Var + ", seems like it is not bound by this adapter: " + this);
    }

    public void E(RecyclerView.a0 a0Var) {
        v(a0Var).f13752c.onViewAttachedToWindow(a0Var);
    }

    public void F(RecyclerView.a0 a0Var) {
        v(a0Var).f13752c.onViewDetachedFromWindow(a0Var);
    }

    public void G(RecyclerView.a0 a0Var) {
        w wVar = this.f13446d.get(a0Var);
        if (wVar != null) {
            wVar.f13752c.onViewRecycled(a0Var);
            this.f13446d.remove(a0Var);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + a0Var + ", seems like it is not bound by this adapter: " + this);
    }

    /* access modifiers changed from: package-private */
    public boolean I(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        int x10 = x(adapter);
        if (x10 == -1) {
            return false;
        }
        w wVar = this.f13447e.get(x10);
        int m10 = m(wVar);
        this.f13447e.remove(x10);
        this.f13443a.notifyItemRangeRemoved(m10, wVar.b());
        for (WeakReference<RecyclerView> weakReference : this.f13445c) {
            RecyclerView recyclerView = (RecyclerView) weakReference.get();
            if (recyclerView != null) {
                adapter.onDetachedFromRecyclerView(recyclerView);
            }
        }
        wVar.a();
        j();
        return true;
    }

    public void a(@NonNull w wVar, int i10, int i11, @Nullable Object obj) {
        this.f13443a.notifyItemRangeChanged(i10 + m(wVar), i11, obj);
    }

    public void b(@NonNull w wVar, int i10, int i11) {
        this.f13443a.notifyItemRangeInserted(i10 + m(wVar), i11);
    }

    public void c(@NonNull w wVar, int i10, int i11) {
        int m10 = m(wVar);
        this.f13443a.notifyItemMoved(i10 + m10, i11 + m10);
    }

    public void d(w wVar) {
        j();
    }

    public void e(@NonNull w wVar, int i10, int i11) {
        this.f13443a.notifyItemRangeChanged(i10 + m(wVar), i11);
    }

    public void f(@NonNull w wVar) {
        this.f13443a.notifyDataSetChanged();
        j();
    }

    public void g(@NonNull w wVar, int i10, int i11) {
        this.f13443a.notifyItemRangeRemoved(i10 + m(wVar), i11);
    }

    /* access modifiers changed from: package-private */
    public boolean h(int i10, RecyclerView.Adapter<RecyclerView.a0> adapter) {
        if (i10 < 0 || i10 > this.f13447e.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.f13447e.size() + ". Given:" + i10);
        }
        if (w()) {
            r.b(adapter.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else if (adapter.hasStableIds()) {
            Log.w("ConcatAdapter", "Stable ids in the adapter will be ignored as the ConcatAdapter is configured not to have stable ids");
        }
        if (o(adapter) != null) {
            return false;
        }
        w wVar = new w(adapter, this, this.f13444b, this.f13450h.a());
        this.f13447e.add(i10, wVar);
        for (WeakReference<RecyclerView> weakReference : this.f13445c) {
            RecyclerView recyclerView = (RecyclerView) weakReference.get();
            if (recyclerView != null) {
                adapter.onAttachedToRecyclerView(recyclerView);
            }
        }
        if (wVar.b() > 0) {
            this.f13443a.notifyItemRangeInserted(m(wVar), wVar.b());
        }
        j();
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean i(RecyclerView.Adapter<RecyclerView.a0> adapter) {
        return h(this.f13447e.size(), adapter);
    }

    public boolean k() {
        for (w wVar : this.f13447e) {
            if (!wVar.f13752c.canRestoreState()) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public RecyclerView.Adapter<? extends RecyclerView.a0> p(RecyclerView.a0 a0Var) {
        w wVar = this.f13446d.get(a0Var);
        if (wVar == null) {
            return null;
        }
        return wVar.f13752c;
    }

    public List<RecyclerView.Adapter<? extends RecyclerView.a0>> q() {
        if (this.f13447e.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.f13447e.size());
        for (w wVar : this.f13447e) {
            arrayList.add(wVar.f13752c);
        }
        return arrayList;
    }

    public long r(int i10) {
        a n10 = n(i10);
        long c10 = n10.f13451a.c(n10.f13452b);
        H(n10);
        return c10;
    }

    public int s(int i10) {
        a n10 = n(i10);
        int d10 = n10.f13451a.d(n10.f13452b);
        H(n10);
        return d10;
    }

    public int t(RecyclerView.Adapter<? extends RecyclerView.a0> adapter, RecyclerView.a0 a0Var, int i10) {
        w wVar = this.f13446d.get(a0Var);
        if (wVar == null) {
            return -1;
        }
        int m10 = i10 - m(wVar);
        int itemCount = wVar.f13752c.getItemCount();
        if (m10 >= 0 && m10 < itemCount) {
            return wVar.f13752c.findRelativeAdapterPositionIn(adapter, a0Var, m10);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + m10 + " which is out of bounds for the adapter with size " + itemCount + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + a0Var + "adapter:" + adapter);
    }

    public int u() {
        int i10 = 0;
        for (w b10 : this.f13447e) {
            i10 += b10.b();
        }
        return i10;
    }

    public boolean w() {
        return this.f13449g != ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS;
    }

    public void z(RecyclerView recyclerView) {
        if (!y(recyclerView)) {
            this.f13445c.add(new WeakReference(recyclerView));
            for (w wVar : this.f13447e) {
                wVar.f13752c.onAttachedToRecyclerView(recyclerView);
            }
        }
    }
}
