package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PageResult;
import androidx.paging.h;
import androidx.paging.j;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.concurrent.Executor;

class ContiguousPagedList<K, V> extends h<V> implements j.a {

    /* renamed from: w  reason: collision with root package name */
    private static final int f12802w = 0;

    /* renamed from: x  reason: collision with root package name */
    private static final int f12803x = 1;

    /* renamed from: y  reason: collision with root package name */
    private static final int f12804y = 2;

    /* renamed from: z  reason: collision with root package name */
    static final int f12805z = -1;

    /* renamed from: o  reason: collision with root package name */
    final b<K, V> f12806o;

    /* renamed from: p  reason: collision with root package name */
    int f12807p = 0;

    /* renamed from: q  reason: collision with root package name */
    int f12808q = 0;

    /* renamed from: r  reason: collision with root package name */
    int f12809r = 0;

    /* renamed from: s  reason: collision with root package name */
    int f12810s = 0;

    /* renamed from: t  reason: collision with root package name */
    boolean f12811t = false;

    /* renamed from: u  reason: collision with root package name */
    final boolean f12812u;

    /* renamed from: v  reason: collision with root package name */
    PageResult.a<V> f12813v = new a();

    @Retention(RetentionPolicy.SOURCE)
    @interface FetchState {
    }

    class a extends PageResult.a<V> {
        a() {
        }

        @AnyThread
        public void a(int i10, @NonNull PageResult<V> pageResult) {
            if (pageResult.c()) {
                ContiguousPagedList.this.u();
            } else if (!ContiguousPagedList.this.Q()) {
                List<T> list = pageResult.f12827a;
                boolean z10 = true;
                if (i10 == 0) {
                    ContiguousPagedList contiguousPagedList = ContiguousPagedList.this;
                    contiguousPagedList.f12902e.J(pageResult.f12828b, list, pageResult.f12829c, pageResult.f12830d, contiguousPagedList);
                    ContiguousPagedList contiguousPagedList2 = ContiguousPagedList.this;
                    if (contiguousPagedList2.f12903f == -1) {
                        contiguousPagedList2.f12903f = pageResult.f12828b + pageResult.f12830d + (list.size() / 2);
                    }
                } else {
                    ContiguousPagedList contiguousPagedList3 = ContiguousPagedList.this;
                    boolean z11 = contiguousPagedList3.f12903f > contiguousPagedList3.f12902e.p();
                    ContiguousPagedList contiguousPagedList4 = ContiguousPagedList.this;
                    boolean z12 = contiguousPagedList4.f12812u && contiguousPagedList4.f12902e.Y(contiguousPagedList4.f12901d.f12929d, contiguousPagedList4.f12905h, list.size());
                    if (i10 == 1) {
                        if (!z12 || z11) {
                            ContiguousPagedList contiguousPagedList5 = ContiguousPagedList.this;
                            contiguousPagedList5.f12902e.d(list, contiguousPagedList5);
                        } else {
                            ContiguousPagedList contiguousPagedList6 = ContiguousPagedList.this;
                            contiguousPagedList6.f12810s = 0;
                            contiguousPagedList6.f12808q = 0;
                        }
                    } else if (i10 != 2) {
                        throw new IllegalArgumentException("unexpected resultType " + i10);
                    } else if (!z12 || !z11) {
                        ContiguousPagedList contiguousPagedList7 = ContiguousPagedList.this;
                        contiguousPagedList7.f12902e.X(list, contiguousPagedList7);
                    } else {
                        ContiguousPagedList contiguousPagedList8 = ContiguousPagedList.this;
                        contiguousPagedList8.f12809r = 0;
                        contiguousPagedList8.f12807p = 0;
                    }
                    ContiguousPagedList contiguousPagedList9 = ContiguousPagedList.this;
                    if (contiguousPagedList9.f12812u) {
                        if (z11) {
                            if (contiguousPagedList9.f12807p != 1 && contiguousPagedList9.f12902e.b0(contiguousPagedList9.f12811t, contiguousPagedList9.f12901d.f12929d, contiguousPagedList9.f12905h, contiguousPagedList9)) {
                                ContiguousPagedList.this.f12807p = 0;
                            }
                        } else if (contiguousPagedList9.f12808q != 1 && contiguousPagedList9.f12902e.a0(contiguousPagedList9.f12811t, contiguousPagedList9.f12901d.f12929d, contiguousPagedList9.f12905h, contiguousPagedList9)) {
                            ContiguousPagedList.this.f12808q = 0;
                        }
                    }
                }
                ContiguousPagedList contiguousPagedList10 = ContiguousPagedList.this;
                if (contiguousPagedList10.f12900c != null) {
                    boolean z13 = contiguousPagedList10.f12902e.size() == 0;
                    boolean z14 = !z13 && i10 == 2 && pageResult.f12827a.size() == 0;
                    if (!(!z13 && i10 == 1 && pageResult.f12827a.size() == 0)) {
                        z10 = false;
                    }
                    ContiguousPagedList.this.t(z13, z14, z10);
                }
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f12815a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f12816b;

        b(int i10, Object obj) {
            this.f12815a = i10;
            this.f12816b = obj;
        }

        public void run() {
            if (!ContiguousPagedList.this.Q()) {
                if (ContiguousPagedList.this.f12806o.f()) {
                    ContiguousPagedList.this.u();
                    return;
                }
                ContiguousPagedList contiguousPagedList = ContiguousPagedList.this;
                contiguousPagedList.f12806o.k(this.f12815a, this.f12816b, contiguousPagedList.f12901d.f12926a, contiguousPagedList.f12898a, contiguousPagedList.f12813v);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f12818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f12819b;

        c(int i10, Object obj) {
            this.f12818a = i10;
            this.f12819b = obj;
        }

        public void run() {
            if (!ContiguousPagedList.this.Q()) {
                if (ContiguousPagedList.this.f12806o.f()) {
                    ContiguousPagedList.this.u();
                    return;
                }
                ContiguousPagedList contiguousPagedList = ContiguousPagedList.this;
                contiguousPagedList.f12806o.j(this.f12818a, this.f12819b, contiguousPagedList.f12901d.f12926a, contiguousPagedList.f12898a, contiguousPagedList.f12813v);
            }
        }
    }

    ContiguousPagedList(@NonNull b<K, V> bVar, @NonNull Executor executor, @NonNull Executor executor2, @Nullable h.c<V> cVar, @NonNull h.f fVar, @Nullable K k10, int i10) {
        super(new j(), executor, executor2, cVar, fVar);
        boolean z10 = false;
        this.f12806o = bVar;
        this.f12903f = i10;
        if (bVar.f()) {
            u();
        } else {
            h.f fVar2 = this.f12901d;
            bVar.l(k10, fVar2.f12930e, fVar2.f12926a, fVar2.f12928c, this.f12898a, this.f12813v);
        }
        if (bVar.n() && this.f12901d.f12929d != Integer.MAX_VALUE) {
            z10 = true;
        }
        this.f12812u = z10;
    }

    static int d0(int i10, int i11, int i12) {
        return ((i11 + i10) + 1) - i12;
    }

    static int e0(int i10, int i11, int i12) {
        return i10 - (i11 - i12);
    }

    @MainThread
    private void f0() {
        if (this.f12808q == 0) {
            this.f12808q = 1;
            this.f12899b.execute(new c(((this.f12902e.n() + this.f12902e.w()) - 1) + this.f12902e.v(), this.f12902e.m()));
        }
    }

    @MainThread
    private void g0() {
        if (this.f12807p == 0) {
            this.f12807p = 1;
            this.f12899b.execute(new b(this.f12902e.n() + this.f12902e.v(), this.f12902e.k()));
        }
    }

    @NonNull
    public c<?, V> G() {
        return this.f12806o;
    }

    @Nullable
    public Object H() {
        return this.f12806o.m(this.f12903f, this.f12904g);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return true;
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void V(int i10) {
        int e02 = e0(this.f12901d.f12927b, i10, this.f12902e.n());
        int d02 = d0(this.f12901d.f12927b, i10, this.f12902e.n() + this.f12902e.w());
        int max = Math.max(e02, this.f12809r);
        this.f12809r = max;
        if (max > 0) {
            g0();
        }
        int max2 = Math.max(d02, this.f12810s);
        this.f12810s = max2;
        if (max2 > 0) {
            f0();
        }
    }

    public void b(int i10, int i11) {
        W(i10, i11);
    }

    public void c(int i10, int i11) {
        Y(i10, i11);
    }

    @MainThread
    public void d(int i10, int i11) {
        throw new IllegalStateException("Tiled callback on ContiguousPagedList");
    }

    @MainThread
    public void f(int i10, int i11, int i12) {
        int i13 = (this.f12810s - i11) - i12;
        this.f12810s = i13;
        this.f12808q = 0;
        if (i13 > 0) {
            f0();
        }
        W(i10, i11);
        X(i10 + i11, i12);
    }

    @MainThread
    public void i() {
        this.f12808q = 2;
    }

    @MainThread
    public void k(int i10, int i11, int i12) {
        int i13 = (this.f12809r - i11) - i12;
        this.f12809r = i13;
        this.f12807p = 0;
        if (i13 > 0) {
            g0();
        }
        W(i10, i11);
        X(0, i12);
        Z(i12);
    }

    @MainThread
    public void m(int i10) {
        boolean z10 = false;
        X(0, i10);
        if (this.f12902e.n() > 0 || this.f12902e.E() > 0) {
            z10 = true;
        }
        this.f12811t = z10;
    }

    @MainThread
    public void n(int i10) {
        throw new IllegalStateException("Tiled callback on ContiguousPagedList");
    }

    @MainThread
    public void o() {
        this.f12807p = 2;
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void w(@NonNull h<V> hVar, @NonNull h.e eVar) {
        j<T> jVar = hVar.f12902e;
        int s10 = this.f12902e.s() - jVar.s();
        int t10 = this.f12902e.t() - jVar.t();
        int E = jVar.E();
        int n10 = jVar.n();
        if (jVar.isEmpty() || s10 < 0 || t10 < 0 || this.f12902e.E() != Math.max(E - s10, 0) || this.f12902e.n() != Math.max(n10 - t10, 0) || this.f12902e.w() != jVar.w() + s10 + t10) {
            throw new IllegalArgumentException("Invalid snapshot provided - doesn't appear to be a snapshot of this PagedList");
        }
        if (s10 != 0) {
            int min = Math.min(E, s10);
            int i10 = s10 - min;
            int n11 = jVar.n() + jVar.w();
            if (min != 0) {
                eVar.a(n11, min);
            }
            if (i10 != 0) {
                eVar.b(n11 + min, i10);
            }
        }
        if (t10 != 0) {
            int min2 = Math.min(n10, t10);
            int i11 = t10 - min2;
            if (min2 != 0) {
                eVar.a(n10, min2);
            }
            if (i11 != 0) {
                eVar.b(0, i11);
            }
        }
    }
}
