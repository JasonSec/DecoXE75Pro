package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class h<T> extends AbstractList<T> {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Executor f12898a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Executor f12899b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    final c<T> f12900c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final f f12901d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    final j<T> f12902e;

    /* renamed from: f  reason: collision with root package name */
    int f12903f = 0;

    /* renamed from: g  reason: collision with root package name */
    T f12904g = null;

    /* renamed from: h  reason: collision with root package name */
    final int f12905h;

    /* renamed from: i  reason: collision with root package name */
    boolean f12906i = false;

    /* renamed from: j  reason: collision with root package name */
    boolean f12907j = false;

    /* renamed from: k  reason: collision with root package name */
    private int f12908k = Integer.MAX_VALUE;

    /* renamed from: l  reason: collision with root package name */
    private int f12909l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    private final AtomicBoolean f12910m = new AtomicBoolean(false);

    /* renamed from: n  reason: collision with root package name */
    private final ArrayList<WeakReference<e>> f12911n = new ArrayList<>();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f12912a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f12913b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f12914c;

        a(boolean z10, boolean z11, boolean z12) {
            this.f12912a = z10;
            this.f12913b = z11;
            this.f12914c = z12;
        }

        public void run() {
            if (this.f12912a) {
                h.this.f12900c.c();
            }
            if (this.f12913b) {
                h.this.f12906i = true;
            }
            if (this.f12914c) {
                h.this.f12907j = true;
            }
            h.this.c0(false);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f12916a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f12917b;

        b(boolean z10, boolean z11) {
            this.f12916a = z10;
            this.f12917b = z11;
        }

        public void run() {
            h.this.v(this.f12916a, this.f12917b);
        }
    }

    @MainThread
    public static abstract class c<T> {
        public void a(@NonNull T t10) {
        }

        public void b(@NonNull T t10) {
        }

        public void c() {
        }
    }

    public static final class d<Key, Value> {

        /* renamed from: a  reason: collision with root package name */
        private final c<Key, Value> f12919a;

        /* renamed from: b  reason: collision with root package name */
        private final f f12920b;

        /* renamed from: c  reason: collision with root package name */
        private Executor f12921c;

        /* renamed from: d  reason: collision with root package name */
        private Executor f12922d;

        /* renamed from: e  reason: collision with root package name */
        private c f12923e;

        /* renamed from: f  reason: collision with root package name */
        private Key f12924f;

        public d(@NonNull c<Key, Value> cVar, int i10) {
            this(cVar, new f.a().e(i10).a());
        }

        public d(@NonNull c<Key, Value> cVar, @NonNull f fVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("DataSource may not be null");
            } else if (fVar != null) {
                this.f12919a = cVar;
                this.f12920b = fVar;
            } else {
                throw new IllegalArgumentException("Config may not be null");
            }
        }

        @WorkerThread
        @NonNull
        public h<Value> a() {
            Executor executor = this.f12921c;
            if (executor != null) {
                Executor executor2 = this.f12922d;
                if (executor2 != null) {
                    return h.s(this.f12919a, executor, executor2, this.f12923e, this.f12920b, this.f12924f);
                }
                throw new IllegalArgumentException("BackgroundThreadExecutor required");
            }
            throw new IllegalArgumentException("MainThreadExecutor required");
        }

        @NonNull
        public d<Key, Value> b(@Nullable c cVar) {
            this.f12923e = cVar;
            return this;
        }

        @NonNull
        public d<Key, Value> c(@NonNull Executor executor) {
            this.f12922d = executor;
            return this;
        }

        @NonNull
        public d<Key, Value> d(@Nullable Key key) {
            this.f12924f = key;
            return this;
        }

        @NonNull
        public d<Key, Value> e(@NonNull Executor executor) {
            this.f12921c = executor;
            return this;
        }
    }

    public static abstract class e {
        public abstract void a(int i10, int i11);

        public abstract void b(int i10, int i11);

        public abstract void c(int i10, int i11);
    }

    public static class f {

        /* renamed from: f  reason: collision with root package name */
        public static final int f12925f = Integer.MAX_VALUE;

        /* renamed from: a  reason: collision with root package name */
        public final int f12926a;

        /* renamed from: b  reason: collision with root package name */
        public final int f12927b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f12928c;

        /* renamed from: d  reason: collision with root package name */
        public final int f12929d;

        /* renamed from: e  reason: collision with root package name */
        public final int f12930e;

        public static final class a {

            /* renamed from: f  reason: collision with root package name */
            static final int f12931f = 3;

            /* renamed from: a  reason: collision with root package name */
            private int f12932a = -1;

            /* renamed from: b  reason: collision with root package name */
            private int f12933b = -1;

            /* renamed from: c  reason: collision with root package name */
            private int f12934c = -1;

            /* renamed from: d  reason: collision with root package name */
            private boolean f12935d = true;

            /* renamed from: e  reason: collision with root package name */
            private int f12936e = Integer.MAX_VALUE;

            @NonNull
            public f a() {
                if (this.f12933b < 0) {
                    this.f12933b = this.f12932a;
                }
                if (this.f12934c < 0) {
                    this.f12934c = this.f12932a * 3;
                }
                boolean z10 = this.f12935d;
                if (z10 || this.f12933b != 0) {
                    int i10 = this.f12936e;
                    if (i10 == Integer.MAX_VALUE || i10 >= this.f12932a + (this.f12933b * 2)) {
                        return new f(this.f12932a, this.f12933b, z10, this.f12934c, i10);
                    }
                    throw new IllegalArgumentException("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=" + this.f12932a + ", prefetchDist=" + this.f12933b + ", maxSize=" + this.f12936e);
                }
                throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
            }

            @NonNull
            public a b(boolean z10) {
                this.f12935d = z10;
                return this;
            }

            @NonNull
            public a c(@IntRange(from = 1) int i10) {
                this.f12934c = i10;
                return this;
            }

            @NonNull
            public a d(@IntRange(from = 2) int i10) {
                this.f12936e = i10;
                return this;
            }

            @NonNull
            public a e(@IntRange(from = 1) int i10) {
                if (i10 >= 1) {
                    this.f12932a = i10;
                    return this;
                }
                throw new IllegalArgumentException("Page size must be a positive number");
            }

            @NonNull
            public a f(@IntRange(from = 0) int i10) {
                this.f12933b = i10;
                return this;
            }
        }

        f(int i10, int i11, boolean z10, int i12, int i13) {
            this.f12926a = i10;
            this.f12927b = i11;
            this.f12928c = z10;
            this.f12930e = i12;
            this.f12929d = i13;
        }
    }

    h(@NonNull j<T> jVar, @NonNull Executor executor, @NonNull Executor executor2, @Nullable c<T> cVar, @NonNull f fVar) {
        this.f12902e = jVar;
        this.f12898a = executor;
        this.f12899b = executor2;
        this.f12900c = cVar;
        this.f12901d = fVar;
        this.f12905h = (fVar.f12927b * 2) + fVar.f12926a;
    }

    @NonNull
    static <K, T> h<T> s(@NonNull c<K, T> cVar, @NonNull Executor executor, @NonNull Executor executor2, @Nullable c<T> cVar2, @NonNull f fVar, @Nullable K k10) {
        if (cVar.e() || !fVar.f12928c) {
            int i10 = -1;
            if (!cVar.e()) {
                cVar = ((l) cVar).r();
                if (k10 != null) {
                    i10 = ((Integer) k10).intValue();
                }
            }
            return new ContiguousPagedList((b) cVar, executor, executor2, cVar2, fVar, k10, i10);
        }
        return new o((l) cVar, executor, executor2, cVar2, fVar, k10 != null ? ((Integer) k10).intValue() : 0);
    }

    @NonNull
    public f E() {
        return this.f12901d;
    }

    @NonNull
    public abstract c<?, T> G();

    @Nullable
    public abstract Object H();

    public int J() {
        return this.f12902e.o();
    }

    public int K() {
        return this.f12902e.v();
    }

    /* access modifiers changed from: package-private */
    public abstract boolean L();

    public boolean Q() {
        return this.f12910m.get();
    }

    public boolean S() {
        return Q();
    }

    public void T(int i10) {
        if (i10 < 0 || i10 >= size()) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + size());
        }
        this.f12903f = K() + i10;
        V(i10);
        this.f12908k = Math.min(this.f12908k, i10);
        this.f12909l = Math.max(this.f12909l, i10);
        c0(true);
    }

    /* access modifiers changed from: package-private */
    public abstract void V(int i10);

    /* access modifiers changed from: package-private */
    public void W(int i10, int i11) {
        if (i11 != 0) {
            for (int size = this.f12911n.size() - 1; size >= 0; size--) {
                e eVar = (e) this.f12911n.get(size).get();
                if (eVar != null) {
                    eVar.a(i10, i11);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void X(int i10, int i11) {
        if (i11 != 0) {
            for (int size = this.f12911n.size() - 1; size >= 0; size--) {
                e eVar = (e) this.f12911n.get(size).get();
                if (eVar != null) {
                    eVar.b(i10, i11);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(int i10, int i11) {
        if (i11 != 0) {
            for (int size = this.f12911n.size() - 1; size >= 0; size--) {
                e eVar = (e) this.f12911n.get(size).get();
                if (eVar != null) {
                    eVar.c(i10, i11);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void Z(int i10) {
        this.f12903f += i10;
        this.f12908k += i10;
        this.f12909l += i10;
    }

    public void a0(@NonNull e eVar) {
        for (int size = this.f12911n.size() - 1; size >= 0; size--) {
            e eVar2 = (e) this.f12911n.get(size).get();
            if (eVar2 == null || eVar2 == eVar) {
                this.f12911n.remove(size);
            }
        }
    }

    @NonNull
    public List<T> b0() {
        return S() ? this : new m(this);
    }

    /* access modifiers changed from: package-private */
    public void c0(boolean z10) {
        boolean z11 = true;
        boolean z12 = this.f12906i && this.f12908k <= this.f12901d.f12927b;
        if (!this.f12907j || this.f12909l < (size() - 1) - this.f12901d.f12927b) {
            z11 = false;
        }
        if (z12 || z11) {
            if (z12) {
                this.f12906i = false;
            }
            if (z11) {
                this.f12907j = false;
            }
            if (z10) {
                this.f12898a.execute(new b(z12, z11));
            } else {
                v(z12, z11);
            }
        }
    }

    @Nullable
    public T get(int i10) {
        T t10 = this.f12902e.get(i10);
        if (t10 != null) {
            this.f12904g = t10;
        }
        return t10;
    }

    public void p(@Nullable List<T> list, @NonNull e eVar) {
        if (!(list == null || list == this)) {
            if (!list.isEmpty()) {
                w((h) list, eVar);
            } else if (!this.f12902e.isEmpty()) {
                eVar.b(0, this.f12902e.size());
            }
        }
        for (int size = this.f12911n.size() - 1; size >= 0; size--) {
            if (((e) this.f12911n.get(size).get()) == null) {
                this.f12911n.remove(size);
            }
        }
        this.f12911n.add(new WeakReference(eVar));
    }

    public int size() {
        return this.f12902e.size();
    }

    /* access modifiers changed from: package-private */
    @AnyThread
    public void t(boolean z10, boolean z11, boolean z12) {
        if (this.f12900c != null) {
            if (this.f12908k == Integer.MAX_VALUE) {
                this.f12908k = this.f12902e.size();
            }
            if (this.f12909l == Integer.MIN_VALUE) {
                this.f12909l = 0;
            }
            if (z10 || z11 || z12) {
                this.f12898a.execute(new a(z10, z11, z12));
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't defer BoundaryCallback, no instance");
    }

    public void u() {
        this.f12910m.set(true);
    }

    /* access modifiers changed from: package-private */
    public void v(boolean z10, boolean z11) {
        if (z10) {
            this.f12900c.b(this.f12902e.k());
        }
        if (z11) {
            this.f12900c.a(this.f12902e.m());
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void w(@NonNull h<T> hVar, @NonNull e eVar);
}
