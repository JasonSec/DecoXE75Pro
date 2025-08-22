package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PageResult;
import androidx.paging.c;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class d<Key, Value> extends b<Key, Value> {

    public static abstract class a<Value> {
        public abstract void a(@NonNull List<Value> list);
    }

    static class b<Value> extends a<Value> {

        /* renamed from: a  reason: collision with root package name */
        final c.d<Value> f12862a;

        b(@NonNull d dVar, int i10, @Nullable Executor executor, @NonNull PageResult.a<Value> aVar) {
            this.f12862a = new c.d<>(dVar, i10, executor, aVar);
        }

        public void a(@NonNull List<Value> list) {
            if (!this.f12862a.a()) {
                this.f12862a.b(new PageResult(list, 0, 0, 0));
            }
        }
    }

    public static abstract class c<Value> extends a<Value> {
        public abstract void b(@NonNull List<Value> list, int i10, int i11);
    }

    /* renamed from: androidx.paging.d$d  reason: collision with other inner class name */
    static class C0120d<Value> extends c<Value> {

        /* renamed from: a  reason: collision with root package name */
        final c.d<Value> f12863a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f12864b;

        C0120d(@NonNull d dVar, boolean z10, @NonNull PageResult.a<Value> aVar) {
            this.f12863a = new c.d<>(dVar, 0, (Executor) null, aVar);
            this.f12864b = z10;
        }

        public void a(@NonNull List<Value> list) {
            if (!this.f12863a.a()) {
                this.f12863a.b(new PageResult(list, 0, 0, 0));
            }
        }

        public void b(@NonNull List<Value> list, int i10, int i11) {
            if (!this.f12863a.a()) {
                c.d.d(list, i10, i11);
                int size = (i11 - i10) - list.size();
                if (this.f12864b) {
                    this.f12863a.b(new PageResult(list, i10, size, 0));
                } else {
                    this.f12863a.b(new PageResult(list, i10));
                }
            }
        }
    }

    public static class e<Key> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final Key f12865a;

        /* renamed from: b  reason: collision with root package name */
        public final int f12866b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f12867c;

        public e(@Nullable Key key, int i10, boolean z10) {
            this.f12865a = key;
            this.f12866b = i10;
            this.f12867c = z10;
        }
    }

    public static class f<Key> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final Key f12868a;

        /* renamed from: b  reason: collision with root package name */
        public final int f12869b;

        public f(@NonNull Key key, int i10) {
            this.f12868a = key;
            this.f12869b = i10;
        }
    }

    /* access modifiers changed from: package-private */
    public final void j(int i10, @NonNull Value value, int i11, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
        p(new f(o(value), i11), new b(this, 1, executor, aVar));
    }

    /* access modifiers changed from: package-private */
    public final void k(int i10, @NonNull Value value, int i11, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
        q(new f(o(value), i11), new b(this, 2, executor, aVar));
    }

    /* access modifiers changed from: package-private */
    public final void l(@Nullable Key key, int i10, int i11, boolean z10, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
        C0120d dVar = new C0120d(this, z10, aVar);
        r(new e(key, i10, z10), dVar);
        dVar.f12863a.c(executor);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final Key m(int i10, Value value) {
        if (value == null) {
            return null;
        }
        return o(value);
    }

    @NonNull
    public abstract Key o(@NonNull Value value);

    public abstract void p(@NonNull f<Key> fVar, @NonNull a<Value> aVar);

    public abstract void q(@NonNull f<Key> fVar, @NonNull a<Value> aVar);

    public abstract void r(@NonNull e<Key> eVar, @NonNull c<Value> cVar);

    @NonNull
    /* renamed from: s */
    public final <ToValue> d<Key, ToValue> g(@NonNull m.a<Value, ToValue> aVar) {
        return h(c.c(aVar));
    }

    @NonNull
    /* renamed from: t */
    public final <ToValue> d<Key, ToValue> h(@NonNull m.a<List<Value>, List<ToValue>> aVar) {
        return new p(this, aVar);
    }
}
