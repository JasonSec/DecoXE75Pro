package androidx.paging;

import androidx.annotation.NonNull;
import androidx.paging.c;
import androidx.paging.d;
import java.util.IdentityHashMap;
import java.util.List;

class p<K, A, B> extends d<K, B> {

    /* renamed from: c  reason: collision with root package name */
    private final d<K, A> f12978c;

    /* renamed from: d  reason: collision with root package name */
    final m.a<List<A>, List<B>> f12979d;

    /* renamed from: e  reason: collision with root package name */
    private final IdentityHashMap<B, K> f12980e = new IdentityHashMap<>();

    class a extends d.c<A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.c f12981a;

        a(d.c cVar) {
            this.f12981a = cVar;
        }

        public void a(@NonNull List<A> list) {
            this.f12981a.a(p.this.u(list));
        }

        public void b(@NonNull List<A> list, int i10, int i11) {
            this.f12981a.b(p.this.u(list), i10, i11);
        }
    }

    class b extends d.a<A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.a f12983a;

        b(d.a aVar) {
            this.f12983a = aVar;
        }

        public void a(@NonNull List<A> list) {
            this.f12983a.a(p.this.u(list));
        }
    }

    class c extends d.a<A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.a f12985a;

        c(d.a aVar) {
            this.f12985a = aVar;
        }

        public void a(@NonNull List<A> list) {
            this.f12985a.a(p.this.u(list));
        }
    }

    p(d<K, A> dVar, m.a<List<A>, List<B>> aVar) {
        this.f12978c = dVar;
        this.f12979d = aVar;
    }

    public void a(@NonNull c.C0119c cVar) {
        this.f12978c.a(cVar);
    }

    public void d() {
        this.f12978c.d();
    }

    public boolean f() {
        return this.f12978c.f();
    }

    public void i(@NonNull c.C0119c cVar) {
        this.f12978c.i(cVar);
    }

    @NonNull
    public K o(@NonNull B b10) {
        K k10;
        synchronized (this.f12980e) {
            k10 = this.f12980e.get(b10);
        }
        return k10;
    }

    public void p(@NonNull d.f<K> fVar, @NonNull d.a<B> aVar) {
        this.f12978c.p(fVar, new b(aVar));
    }

    public void q(@NonNull d.f<K> fVar, @NonNull d.a<B> aVar) {
        this.f12978c.q(fVar, new c(aVar));
    }

    public void r(@NonNull d.e<K> eVar, @NonNull d.c<B> cVar) {
        this.f12978c.r(eVar, new a(cVar));
    }

    /* access modifiers changed from: package-private */
    public List<B> u(List<A> list) {
        List<B> b10 = c.b(this.f12979d, list);
        synchronized (this.f12980e) {
            for (int i10 = 0; i10 < b10.size(); i10++) {
                this.f12980e.put(b10.get(i10), this.f12978c.o(list.get(i10)));
            }
        }
        return b10;
    }
}
