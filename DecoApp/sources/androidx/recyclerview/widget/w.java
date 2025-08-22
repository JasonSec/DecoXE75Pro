package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.r;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g0;
import androidx.recyclerview.widget.k0;

class w {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final k0.c f13750a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final g0.d f13751b;

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView.Adapter<RecyclerView.a0> f13752c;

    /* renamed from: d  reason: collision with root package name */
    final b f13753d;

    /* renamed from: e  reason: collision with root package name */
    int f13754e;

    /* renamed from: f  reason: collision with root package name */
    private RecyclerView.i f13755f = new a();

    class a extends RecyclerView.i {
        a() {
        }

        public void onChanged() {
            w wVar = w.this;
            wVar.f13754e = wVar.f13752c.getItemCount();
            w wVar2 = w.this;
            wVar2.f13753d.f(wVar2);
        }

        public void onItemRangeChanged(int i10, int i11) {
            w wVar = w.this;
            wVar.f13753d.a(wVar, i10, i11, (Object) null);
        }

        public void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            w wVar = w.this;
            wVar.f13753d.a(wVar, i10, i11, obj);
        }

        public void onItemRangeInserted(int i10, int i11) {
            w wVar = w.this;
            wVar.f13754e += i11;
            wVar.f13753d.b(wVar, i10, i11);
            w wVar2 = w.this;
            if (wVar2.f13754e > 0 && wVar2.f13752c.getStateRestorationPolicy() == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                w wVar3 = w.this;
                wVar3.f13753d.d(wVar3);
            }
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
            boolean z10 = true;
            if (i12 != 1) {
                z10 = false;
            }
            r.b(z10, "moving more than 1 item is not supported in RecyclerView");
            w wVar = w.this;
            wVar.f13753d.c(wVar, i10, i11);
        }

        public void onItemRangeRemoved(int i10, int i11) {
            w wVar = w.this;
            wVar.f13754e -= i11;
            wVar.f13753d.g(wVar, i10, i11);
            w wVar2 = w.this;
            if (wVar2.f13754e < 1 && wVar2.f13752c.getStateRestorationPolicy() == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                w wVar3 = w.this;
                wVar3.f13753d.d(wVar3);
            }
        }

        public void onStateRestorationPolicyChanged() {
            w wVar = w.this;
            wVar.f13753d.d(wVar);
        }
    }

    interface b {
        void a(@NonNull w wVar, int i10, int i11, @Nullable Object obj);

        void b(@NonNull w wVar, int i10, int i11);

        void c(@NonNull w wVar, int i10, int i11);

        void d(w wVar);

        void e(@NonNull w wVar, int i10, int i11);

        void f(@NonNull w wVar);

        void g(@NonNull w wVar, int i10, int i11);
    }

    w(RecyclerView.Adapter<RecyclerView.a0> adapter, b bVar, k0 k0Var, g0.d dVar) {
        this.f13752c = adapter;
        this.f13753d = bVar;
        this.f13750a = k0Var.b(this);
        this.f13751b = dVar;
        this.f13754e = adapter.getItemCount();
        adapter.registerAdapterDataObserver(this.f13755f);
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f13752c.unregisterAdapterDataObserver(this.f13755f);
        this.f13750a.dispose();
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f13754e;
    }

    public long c(int i10) {
        return this.f13751b.a(this.f13752c.getItemId(i10));
    }

    /* access modifiers changed from: package-private */
    public int d(int i10) {
        return this.f13750a.b(this.f13752c.getItemViewType(i10));
    }

    /* access modifiers changed from: package-private */
    public void e(RecyclerView.a0 a0Var, int i10) {
        this.f13752c.bindViewHolder(a0Var, i10);
    }

    /* access modifiers changed from: package-private */
    public RecyclerView.a0 f(ViewGroup viewGroup, int i10) {
        return this.f13752c.onCreateViewHolder(viewGroup, this.f13750a.a(i10));
    }
}
