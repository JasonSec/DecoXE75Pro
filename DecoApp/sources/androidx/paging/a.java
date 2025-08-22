package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.h;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.u;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    final u f12831a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f12832b;

    /* renamed from: c  reason: collision with root package name */
    Executor f12833c = androidx.arch.core.executor.a.g();

    /* renamed from: d  reason: collision with root package name */
    private final List<c<T>> f12834d = new CopyOnWriteArrayList();

    /* renamed from: e  reason: collision with root package name */
    private boolean f12835e;

    /* renamed from: f  reason: collision with root package name */
    private h<T> f12836f;

    /* renamed from: g  reason: collision with root package name */
    private h<T> f12837g;

    /* renamed from: h  reason: collision with root package name */
    int f12838h;

    /* renamed from: i  reason: collision with root package name */
    private h.e f12839i = new C0117a();

    /* renamed from: androidx.paging.a$a  reason: collision with other inner class name */
    class C0117a extends h.e {
        C0117a() {
        }

        public void a(int i10, int i11) {
            a.this.f12831a.c(i10, i11, (Object) null);
        }

        public void b(int i10, int i11) {
            a.this.f12831a.a(i10, i11);
        }

        public void c(int i10, int i11) {
            a.this.f12831a.b(i10, i11);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f12841a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f12842b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f12843c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ h f12844d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Runnable f12845e;

        /* renamed from: androidx.paging.a$b$a  reason: collision with other inner class name */
        class C0118a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ j.e f12847a;

            C0118a(j.e eVar) {
                this.f12847a = eVar;
            }

            public void run() {
                b bVar = b.this;
                a aVar = a.this;
                if (aVar.f12838h == bVar.f12843c) {
                    aVar.e(bVar.f12844d, bVar.f12842b, this.f12847a, bVar.f12841a.f12903f, bVar.f12845e);
                }
            }
        }

        b(h hVar, h hVar2, int i10, h hVar3, Runnable runnable) {
            this.f12841a = hVar;
            this.f12842b = hVar2;
            this.f12843c = i10;
            this.f12844d = hVar3;
            this.f12845e = runnable;
        }

        public void run() {
            a.this.f12833c.execute(new C0118a(k.a(this.f12841a.f12902e, this.f12842b.f12902e, a.this.f12832b.b())));
        }
    }

    public interface c<T> {
        void a(@Nullable h<T> hVar, @Nullable h<T> hVar2);
    }

    public a(@NonNull RecyclerView.Adapter adapter, @NonNull j.f<T> fVar) {
        this.f12831a = new androidx.recyclerview.widget.b(adapter);
        this.f12832b = new c.a(fVar).a();
    }

    public a(@NonNull u uVar, @NonNull androidx.recyclerview.widget.c<T> cVar) {
        this.f12831a = uVar;
        this.f12832b = cVar;
    }

    private void f(@Nullable h<T> hVar, @Nullable h<T> hVar2, @Nullable Runnable runnable) {
        for (c<T> a10 : this.f12834d) {
            a10.a(hVar, hVar2);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(@NonNull c<T> cVar) {
        this.f12834d.add(cVar);
    }

    @Nullable
    public h<T> b() {
        h<T> hVar = this.f12837g;
        return hVar != null ? hVar : this.f12836f;
    }

    @Nullable
    public T c(int i10) {
        h<T> hVar = this.f12836f;
        if (hVar == null) {
            h<T> hVar2 = this.f12837g;
            if (hVar2 != null) {
                return hVar2.get(i10);
            }
            throw new IndexOutOfBoundsException("Item count is zero, getItem() call is invalid");
        }
        hVar.T(i10);
        return this.f12836f.get(i10);
    }

    public int d() {
        h<T> hVar = this.f12836f;
        if (hVar != null) {
            return hVar.size();
        }
        h<T> hVar2 = this.f12837g;
        if (hVar2 == null) {
            return 0;
        }
        return hVar2.size();
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull h<T> hVar, @NonNull h<T> hVar2, @NonNull j.e eVar, int i10, @Nullable Runnable runnable) {
        h<T> hVar3 = this.f12837g;
        if (hVar3 == null || this.f12836f != null) {
            throw new IllegalStateException("must be in snapshot state to apply diff");
        }
        this.f12836f = hVar;
        this.f12837g = null;
        k.b(this.f12831a, hVar3.f12902e, hVar.f12902e, eVar);
        hVar.p(hVar2, this.f12839i);
        if (!this.f12836f.isEmpty()) {
            int c10 = k.c(eVar, hVar3.f12902e, hVar2.f12902e, i10);
            h<T> hVar4 = this.f12836f;
            hVar4.T(Math.max(0, Math.min(hVar4.size() - 1, c10)));
        }
        f(hVar3, this.f12836f, runnable);
    }

    public void g(@NonNull c<T> cVar) {
        this.f12834d.remove(cVar);
    }

    public void h(@Nullable h<T> hVar) {
        i(hVar, (Runnable) null);
    }

    public void i(@Nullable h<T> hVar, @Nullable Runnable runnable) {
        if (hVar != null) {
            if (this.f12836f == null && this.f12837g == null) {
                this.f12835e = hVar.L();
            } else if (hVar.L() != this.f12835e) {
                throw new IllegalArgumentException("AsyncPagedListDiffer cannot handle both contiguous and non-contiguous lists.");
            }
        }
        int i10 = this.f12838h + 1;
        this.f12838h = i10;
        h<T> hVar2 = this.f12836f;
        if (hVar != hVar2) {
            h<T> hVar3 = this.f12837g;
            h<T> hVar4 = hVar3 != null ? hVar3 : hVar2;
            if (hVar == null) {
                int d10 = d();
                h<T> hVar5 = this.f12836f;
                if (hVar5 != null) {
                    hVar5.a0(this.f12839i);
                    this.f12836f = null;
                } else if (this.f12837g != null) {
                    this.f12837g = null;
                }
                this.f12831a.b(0, d10);
                f(hVar4, (h<T>) null, runnable);
            } else if (hVar2 == null && hVar3 == null) {
                this.f12836f = hVar;
                hVar.p((List<T>) null, this.f12839i);
                this.f12831a.a(0, hVar.size());
                f((h) null, hVar, runnable);
            } else {
                if (hVar2 != null) {
                    hVar2.a0(this.f12839i);
                    this.f12837g = (h) this.f12836f.b0();
                    this.f12836f = null;
                }
                h<T> hVar6 = this.f12837g;
                if (hVar6 == null || this.f12836f != null) {
                    throw new IllegalStateException("must be in snapshot state to diff");
                }
                this.f12832b.a().execute(new b(hVar6, (h) hVar.b0(), i10, hVar, runnable));
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }
}
