package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.h;
import androidx.collection.l;
import androidx.core.util.q;
import androidx.recyclerview.widget.RecyclerView;

class j0 {

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f13545c = false;
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final l<RecyclerView.a0, a> f13546a = new l<>();
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final h<RecyclerView.a0> f13547b = new h<>();

    static class a {

        /* renamed from: d  reason: collision with root package name */
        static final int f13548d = 1;

        /* renamed from: e  reason: collision with root package name */
        static final int f13549e = 2;

        /* renamed from: f  reason: collision with root package name */
        static final int f13550f = 4;

        /* renamed from: g  reason: collision with root package name */
        static final int f13551g = 8;

        /* renamed from: h  reason: collision with root package name */
        static final int f13552h = 3;

        /* renamed from: i  reason: collision with root package name */
        static final int f13553i = 12;

        /* renamed from: j  reason: collision with root package name */
        static final int f13554j = 14;

        /* renamed from: k  reason: collision with root package name */
        static q.a<a> f13555k = new q.b(20);

        /* renamed from: a  reason: collision with root package name */
        int f13556a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        RecyclerView.ItemAnimator.c f13557b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        RecyclerView.ItemAnimator.c f13558c;

        private a() {
        }

        static void a() {
            do {
            } while (f13555k.acquire() != null);
        }

        static a b() {
            a acquire = f13555k.acquire();
            return acquire == null ? new a() : acquire;
        }

        static void c(a aVar) {
            aVar.f13556a = 0;
            aVar.f13557b = null;
            aVar.f13558c = null;
            f13555k.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.a0 a0Var, @Nullable RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2);

        void b(RecyclerView.a0 a0Var);

        void c(RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @Nullable RecyclerView.ItemAnimator.c cVar2);

        void d(RecyclerView.a0 a0Var, @NonNull RecyclerView.ItemAnimator.c cVar, @NonNull RecyclerView.ItemAnimator.c cVar2);
    }

    j0() {
    }

    private RecyclerView.ItemAnimator.c l(RecyclerView.a0 a0Var, int i10) {
        a p10;
        RecyclerView.ItemAnimator.c cVar;
        int h10 = this.f13546a.h(a0Var);
        if (h10 >= 0 && (p10 = this.f13546a.p(h10)) != null) {
            int i11 = p10.f13556a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                p10.f13556a = i12;
                if (i10 == 4) {
                    cVar = p10.f13557b;
                } else if (i10 == 8) {
                    cVar = p10.f13558c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i12 & 12) == 0) {
                    this.f13546a.n(h10);
                    a.c(p10);
                }
                return cVar;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void a(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = this.f13546a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f13546a.put(a0Var, aVar);
        }
        aVar.f13556a |= 2;
        aVar.f13557b = cVar;
    }

    /* access modifiers changed from: package-private */
    public void b(RecyclerView.a0 a0Var) {
        a aVar = this.f13546a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f13546a.put(a0Var, aVar);
        }
        aVar.f13556a |= 1;
    }

    /* access modifiers changed from: package-private */
    public void c(long j10, RecyclerView.a0 a0Var) {
        this.f13547b.p(j10, a0Var);
    }

    /* access modifiers changed from: package-private */
    public void d(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = this.f13546a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f13546a.put(a0Var, aVar);
        }
        aVar.f13558c = cVar;
        aVar.f13556a |= 8;
    }

    /* access modifiers changed from: package-private */
    public void e(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar) {
        a aVar = this.f13546a.get(a0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f13546a.put(a0Var, aVar);
        }
        aVar.f13557b = cVar;
        aVar.f13556a |= 4;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f13546a.clear();
        this.f13547b.b();
    }

    /* access modifiers changed from: package-private */
    public RecyclerView.a0 g(long j10) {
        return this.f13547b.i(j10);
    }

    /* access modifiers changed from: package-private */
    public boolean h(RecyclerView.a0 a0Var) {
        a aVar = this.f13546a.get(a0Var);
        return (aVar == null || (aVar.f13556a & 1) == 0) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public boolean i(RecyclerView.a0 a0Var) {
        a aVar = this.f13546a.get(a0Var);
        return (aVar == null || (aVar.f13556a & 4) == 0) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        a.a();
    }

    public void k(RecyclerView.a0 a0Var) {
        p(a0Var);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public RecyclerView.ItemAnimator.c m(RecyclerView.a0 a0Var) {
        return l(a0Var, 8);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public RecyclerView.ItemAnimator.c n(RecyclerView.a0 a0Var) {
        return l(a0Var, 4);
    }

    /* access modifiers changed from: package-private */
    public void o(b bVar) {
        RecyclerView.ItemAnimator.c cVar;
        RecyclerView.ItemAnimator.c cVar2;
        for (int size = this.f13546a.size() - 1; size >= 0; size--) {
            RecyclerView.a0 l10 = this.f13546a.l(size);
            a n10 = this.f13546a.n(size);
            int i10 = n10.f13556a;
            if ((i10 & 3) != 3) {
                if ((i10 & 1) != 0) {
                    cVar = n10.f13557b;
                    if (cVar != null) {
                        cVar2 = n10.f13558c;
                    }
                } else {
                    if ((i10 & 14) != 14) {
                        if ((i10 & 12) == 12) {
                            bVar.d(l10, n10.f13557b, n10.f13558c);
                        } else if ((i10 & 4) != 0) {
                            cVar = n10.f13557b;
                            cVar2 = null;
                        } else if ((i10 & 8) == 0) {
                        }
                        a.c(n10);
                    }
                    bVar.a(l10, n10.f13557b, n10.f13558c);
                    a.c(n10);
                }
                bVar.c(l10, cVar, cVar2);
                a.c(n10);
            }
            bVar.b(l10);
            a.c(n10);
        }
    }

    /* access modifiers changed from: package-private */
    public void p(RecyclerView.a0 a0Var) {
        a aVar = this.f13546a.get(a0Var);
        if (aVar != null) {
            aVar.f13556a &= -2;
        }
    }

    /* access modifiers changed from: package-private */
    public void q(RecyclerView.a0 a0Var) {
        int y10 = this.f13547b.y() - 1;
        while (true) {
            if (y10 < 0) {
                break;
            } else if (a0Var == this.f13547b.z(y10)) {
                this.f13547b.u(y10);
                break;
            } else {
                y10--;
            }
        }
        a remove = this.f13546a.remove(a0Var);
        if (remove != null) {
            a.c(remove);
        }
    }
}
