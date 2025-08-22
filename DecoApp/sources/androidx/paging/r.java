package androidx.paging;

import androidx.annotation.NonNull;
import androidx.paging.c;
import androidx.paging.l;
import java.util.List;

class r<A, B> extends l<B> {

    /* renamed from: c  reason: collision with root package name */
    private final l<A> f12995c;

    /* renamed from: d  reason: collision with root package name */
    final m.a<List<A>, List<B>> f12996d;

    class a extends l.b<A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l.b f12997a;

        a(l.b bVar) {
            this.f12997a = bVar;
        }

        public void a(@NonNull List<A> list, int i10) {
            this.f12997a.a(c.b(r.this.f12996d, list), i10);
        }

        public void b(@NonNull List<A> list, int i10, int i11) {
            this.f12997a.b(c.b(r.this.f12996d, list), i10, i11);
        }
    }

    class b extends l.e<A> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l.e f12999a;

        b(l.e eVar) {
            this.f12999a = eVar;
        }

        public void a(@NonNull List<A> list) {
            this.f12999a.a(c.b(r.this.f12996d, list));
        }
    }

    r(l<A> lVar, m.a<List<A>, List<B>> aVar) {
        this.f12995c = lVar;
        this.f12996d = aVar;
    }

    public void a(@NonNull c.C0119c cVar) {
        this.f12995c.a(cVar);
    }

    public void d() {
        this.f12995c.d();
    }

    public boolean f() {
        return this.f12995c.f();
    }

    public void i(@NonNull c.C0119c cVar) {
        this.f12995c.i(cVar);
    }

    public void n(@NonNull l.d dVar, @NonNull l.b<B> bVar) {
        this.f12995c.n(dVar, new a(bVar));
    }

    public void o(@NonNull l.g gVar, @NonNull l.e<B> eVar) {
        this.f12995c.o(gVar, new b(eVar));
    }
}
