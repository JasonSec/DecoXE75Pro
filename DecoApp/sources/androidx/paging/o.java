package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.paging.PageResult;
import androidx.paging.h;
import androidx.paging.j;
import java.util.List;
import java.util.concurrent.Executor;

class o<T> extends h<T> implements j.a {

    /* renamed from: o  reason: collision with root package name */
    final l<T> f12973o;

    /* renamed from: p  reason: collision with root package name */
    PageResult.a<T> f12974p = new a();

    class a extends PageResult.a<T> {
        a() {
        }

        @AnyThread
        public void a(int i10, @NonNull PageResult<T> pageResult) {
            if (pageResult.c()) {
                o.this.u();
            } else if (!o.this.Q()) {
                if (i10 == 0 || i10 == 3) {
                    List<T> list = pageResult.f12827a;
                    int u10 = o.this.f12902e.u();
                    o oVar = o.this;
                    if (u10 == 0) {
                        oVar.f12902e.K(pageResult.f12828b, list, pageResult.f12829c, pageResult.f12830d, oVar.f12901d.f12926a, oVar);
                    } else {
                        oVar.f12902e.c0(pageResult.f12830d, list, oVar.f12903f, oVar.f12901d.f12929d, oVar.f12905h, oVar);
                    }
                    o oVar2 = o.this;
                    if (oVar2.f12900c != null) {
                        boolean z10 = true;
                        boolean z11 = oVar2.f12902e.size() == 0;
                        boolean z12 = !z11 && pageResult.f12828b == 0 && pageResult.f12830d == 0;
                        int size = o.this.size();
                        if (z11 || (!(i10 == 0 && pageResult.f12829c == 0) && (i10 != 3 || pageResult.f12830d + o.this.f12901d.f12926a < size))) {
                            z10 = false;
                        }
                        o.this.t(z11, z12, z10);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("unexpected resultType" + i10);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f12976a;

        b(int i10) {
            this.f12976a = i10;
        }

        public void run() {
            if (!o.this.Q()) {
                o oVar = o.this;
                int i10 = oVar.f12901d.f12926a;
                if (oVar.f12973o.f()) {
                    o.this.u();
                    return;
                }
                int i11 = this.f12976a * i10;
                int min = Math.min(i10, o.this.f12902e.size() - i11);
                o oVar2 = o.this;
                oVar2.f12973o.m(3, i11, min, oVar2.f12898a, oVar2.f12974p);
            }
        }
    }

    @WorkerThread
    o(@NonNull l<T> lVar, @NonNull Executor executor, @NonNull Executor executor2, @Nullable h.c<T> cVar, @NonNull h.f fVar, int i10) {
        super(new j(), executor, executor2, cVar, fVar);
        this.f12973o = lVar;
        int i11 = this.f12901d.f12926a;
        this.f12903f = i10;
        if (lVar.f()) {
            u();
            return;
        }
        int max = Math.max(this.f12901d.f12930e / i11, 2) * i11;
        lVar.l(true, Math.max(0, ((i10 - (max / 2)) / i11) * i11), max, i11, this.f12898a, this.f12974p);
    }

    @NonNull
    public c<?, T> G() {
        return this.f12973o;
    }

    @Nullable
    public Object H() {
        return Integer.valueOf(this.f12903f);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void V(int i10) {
        j<T> jVar = this.f12902e;
        h.f fVar = this.f12901d;
        jVar.c(i10, fVar.f12927b, fVar.f12926a, this);
    }

    public void b(int i10, int i11) {
        W(i10, i11);
    }

    public void c(int i10, int i11) {
        Y(i10, i11);
    }

    public void d(int i10, int i11) {
        W(i10, i11);
    }

    public void f(int i10, int i11, int i12) {
        throw new IllegalStateException("Contiguous callback on TiledPagedList");
    }

    public void i() {
        throw new IllegalStateException("Contiguous callback on TiledPagedList");
    }

    public void k(int i10, int i11, int i12) {
        throw new IllegalStateException("Contiguous callback on TiledPagedList");
    }

    public void m(int i10) {
        X(0, i10);
    }

    public void n(int i10) {
        this.f12899b.execute(new b(i10));
    }

    public void o() {
        throw new IllegalStateException("Contiguous callback on TiledPagedList");
    }

    /* access modifiers changed from: protected */
    public void w(@NonNull h<T> hVar, @NonNull h.e eVar) {
        j<T> jVar = hVar.f12902e;
        if (jVar.isEmpty() || this.f12902e.size() != jVar.size()) {
            throw new IllegalArgumentException("Invalid snapshot provided - doesn't appear to be a snapshot of this PagedList");
        }
        int i10 = this.f12901d.f12926a;
        int n10 = this.f12902e.n() / i10;
        int u10 = this.f12902e.u();
        int i11 = 0;
        while (i11 < u10) {
            int i12 = i11 + n10;
            int i13 = 0;
            while (i13 < this.f12902e.u()) {
                int i14 = i12 + i13;
                if (!this.f12902e.G(i10, i14) || jVar.G(i10, i14)) {
                    break;
                }
                i13++;
            }
            if (i13 > 0) {
                eVar.a(i12 * i10, i10 * i13);
                i11 += i13 - 1;
            }
            i11++;
        }
    }
}
