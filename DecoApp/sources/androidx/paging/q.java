package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.c;
import androidx.paging.g;
import java.util.List;

class q<K, A, B> extends g<K, B> {

    /* renamed from: f  reason: collision with root package name */
    private final g<K, A> f12987f;

    /* renamed from: g  reason: collision with root package name */
    final m.a<List<A>, List<B>> f12988g;

    class a extends g.c<K, A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.c f12989a;

        a(g.c cVar) {
            this.f12989a = cVar;
        }

        public void a(@NonNull List<A> list, int i10, int i11, @Nullable K k10, @Nullable K k11) {
            this.f12989a.a(c.b(q.this.f12988g, list), i10, i11, k10, k11);
        }

        public void b(@NonNull List<A> list, @Nullable K k10, @Nullable K k11) {
            this.f12989a.b(c.b(q.this.f12988g, list), k10, k11);
        }
    }

    class b extends g.a<K, A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.a f12991a;

        b(g.a aVar) {
            this.f12991a = aVar;
        }

        public void a(@NonNull List<A> list, @Nullable K k10) {
            this.f12991a.a(c.b(q.this.f12988g, list), k10);
        }
    }

    class c extends g.a<K, A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.a f12993a;

        c(g.a aVar) {
            this.f12993a = aVar;
        }

        public void a(@NonNull List<A> list, @Nullable K k10) {
            this.f12993a.a(c.b(q.this.f12988g, list), k10);
        }
    }

    q(g<K, A> gVar, m.a<List<A>, List<B>> aVar) {
        this.f12987f = gVar;
        this.f12988g = aVar;
    }

    public void a(@NonNull c.C0119c cVar) {
        this.f12987f.a(cVar);
    }

    public void d() {
        this.f12987f.d();
    }

    public boolean f() {
        return this.f12987f.f();
    }

    public void i(@NonNull c.C0119c cVar) {
        this.f12987f.i(cVar);
    }

    public void r(@NonNull g.f<K> fVar, @NonNull g.a<K, B> aVar) {
        this.f12987f.r(fVar, new c(aVar));
    }

    public void s(@NonNull g.f<K> fVar, @NonNull g.a<K, B> aVar) {
        this.f12987f.s(fVar, new b(aVar));
    }

    public void t(@NonNull g.e<K> eVar, @NonNull g.c<K, B> cVar) {
        this.f12987f.t(eVar, new a(cVar));
    }
}
