package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.paging.PageResult;
import androidx.paging.c;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class l<T> extends c<Integer, T> {

    static class a<Value> extends b<Integer, Value> {
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        final l<Value> f12958c;

        a(@NonNull l<Value> lVar) {
            this.f12958c = lVar;
        }

        public void a(@NonNull c.C0119c cVar) {
            this.f12958c.a(cVar);
        }

        public void d() {
            this.f12958c.d();
        }

        public boolean f() {
            return this.f12958c.f();
        }

        @NonNull
        public <ToValue> c<Integer, ToValue> g(@NonNull m.a<Value, ToValue> aVar) {
            throw new UnsupportedOperationException("Inaccessible inner type doesn't support map op");
        }

        @NonNull
        public <ToValue> c<Integer, ToValue> h(@NonNull m.a<List<Value>, List<ToValue>> aVar) {
            throw new UnsupportedOperationException("Inaccessible inner type doesn't support map op");
        }

        public void i(@NonNull c.C0119c cVar) {
            this.f12958c.i(cVar);
        }

        /* access modifiers changed from: package-private */
        public void j(int i10, @NonNull Value value, int i11, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
            this.f12958c.m(1, i10 + 1, i11, executor, aVar);
        }

        /* access modifiers changed from: package-private */
        public void k(int i10, @NonNull Value value, int i11, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
            int i12 = i10 - 1;
            if (i12 < 0) {
                this.f12958c.m(2, i12, 0, executor, aVar);
                return;
            }
            int min = Math.min(i11, i12 + 1);
            this.f12958c.m(2, (i12 - min) + 1, min, executor, aVar);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: o */
        public void l(@Nullable Integer num, int i10, int i11, boolean z10, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
            Integer num2;
            if (num == null) {
                num2 = 0;
            } else {
                i10 = Math.max(i10 / i11, 2) * i11;
                num2 = Integer.valueOf(Math.max(0, ((num.intValue() - (i10 / 2)) / i11) * i11));
            }
            this.f12958c.l(false, num2.intValue(), i10, i11, executor, aVar);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: p */
        public Integer m(int i10, Value value) {
            return Integer.valueOf(i10);
        }
    }

    public static abstract class b<T> {
        public abstract void a(@NonNull List<T> list, int i10);

        public abstract void b(@NonNull List<T> list, int i10, int i11);
    }

    static class c<T> extends b<T> {

        /* renamed from: a  reason: collision with root package name */
        final c.d<T> f12959a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f12960b;

        /* renamed from: c  reason: collision with root package name */
        private final int f12961c;

        c(@NonNull l lVar, boolean z10, int i10, PageResult.a<T> aVar) {
            this.f12959a = new c.d<>(lVar, 0, (Executor) null, aVar);
            this.f12960b = z10;
            this.f12961c = i10;
            if (i10 < 1) {
                throw new IllegalArgumentException("Page size must be non-negative");
            }
        }

        public void a(@NonNull List<T> list, int i10) {
            if (this.f12959a.a()) {
                return;
            }
            if (i10 < 0) {
                throw new IllegalArgumentException("Position must be non-negative");
            } else if (list.isEmpty() && i10 != 0) {
                throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
            } else if (!this.f12960b) {
                this.f12959a.b(new PageResult(list, i10));
            } else {
                throw new IllegalStateException("Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config");
            }
        }

        public void b(@NonNull List<T> list, int i10, int i11) {
            if (!this.f12959a.a()) {
                c.d.d(list, i10, i11);
                if (list.size() + i10 != i11 && list.size() % this.f12961c != 0) {
                    throw new IllegalArgumentException("PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize " + list.size() + ", position " + i10 + ", totalCount " + i11 + ", pageSize " + this.f12961c);
                } else if (this.f12960b) {
                    this.f12959a.b(new PageResult(list, i10, (i11 - i10) - list.size(), 0));
                } else {
                    this.f12959a.b(new PageResult(list, i10));
                }
            }
        }
    }

    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f12962a;

        /* renamed from: b  reason: collision with root package name */
        public final int f12963b;

        /* renamed from: c  reason: collision with root package name */
        public final int f12964c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f12965d;

        public d(int i10, int i11, int i12, boolean z10) {
            this.f12962a = i10;
            this.f12963b = i11;
            this.f12964c = i12;
            this.f12965d = z10;
        }
    }

    public static abstract class e<T> {
        public abstract void a(@NonNull List<T> list);
    }

    static class f<T> extends e<T> {

        /* renamed from: a  reason: collision with root package name */
        private c.d<T> f12966a;

        /* renamed from: b  reason: collision with root package name */
        private final int f12967b;

        f(@NonNull l lVar, int i10, int i11, Executor executor, PageResult.a<T> aVar) {
            this.f12966a = new c.d<>(lVar, i10, executor, aVar);
            this.f12967b = i11;
        }

        public void a(@NonNull List<T> list) {
            if (!this.f12966a.a()) {
                this.f12966a.b(new PageResult(list, 0, 0, this.f12967b));
            }
        }
    }

    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public final int f12968a;

        /* renamed from: b  reason: collision with root package name */
        public final int f12969b;

        public g(int i10, int i11) {
            this.f12968a = i10;
            this.f12969b = i11;
        }
    }

    public static int j(@NonNull d dVar, int i10) {
        int i11 = dVar.f12962a;
        int i12 = dVar.f12963b;
        int i13 = dVar.f12964c;
        return Math.max(0, Math.min(((((i10 - i12) + i13) - 1) / i13) * i13, (i11 / i13) * i13));
    }

    public static int k(@NonNull d dVar, int i10, int i11) {
        return Math.min(i11 - i10, dVar.f12963b);
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final void l(boolean z10, int i10, int i11, int i12, @NonNull Executor executor, @NonNull PageResult.a<T> aVar) {
        c cVar = new c(this, z10, i12, aVar);
        n(new d(i10, i11, i12, z10), cVar);
        cVar.f12959a.c(executor);
    }

    /* access modifiers changed from: package-private */
    public final void m(int i10, int i11, int i12, @NonNull Executor executor, @NonNull PageResult.a<T> aVar) {
        f fVar = new f(this, i10, i11, executor, aVar);
        if (i12 == 0) {
            fVar.a(Collections.emptyList());
        } else {
            o(new g(i11, i12), fVar);
        }
    }

    @WorkerThread
    public abstract void n(@NonNull d dVar, @NonNull b<T> bVar);

    @WorkerThread
    public abstract void o(@NonNull g gVar, @NonNull e<T> eVar);

    @NonNull
    /* renamed from: p */
    public final <V> l<V> g(@NonNull m.a<T, V> aVar) {
        return h(c.c(aVar));
    }

    @NonNull
    /* renamed from: q */
    public final <V> l<V> h(@NonNull m.a<List<T>, List<V>> aVar) {
        return new r(this, aVar);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public b<Integer, T> r() {
        return new a(this);
    }
}
