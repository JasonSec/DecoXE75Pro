package androidx.paging;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PageResult;
import androidx.paging.c;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class g<Key, Value> extends b<Key, Value> {

    /* renamed from: c  reason: collision with root package name */
    private final Object f12886c = new Object();
    @GuardedBy("mKeyLock")
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Key f12887d = null;
    @GuardedBy("mKeyLock")
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Key f12888e = null;

    public static abstract class a<Key, Value> {
        public abstract void a(@NonNull List<Value> list, @Nullable Key key);
    }

    static class b<Key, Value> extends a<Key, Value> {

        /* renamed from: a  reason: collision with root package name */
        final c.d<Value> f12889a;

        /* renamed from: b  reason: collision with root package name */
        private final g<Key, Value> f12890b;

        b(@NonNull g<Key, Value> gVar, int i10, @Nullable Executor executor, @NonNull PageResult.a<Value> aVar) {
            this.f12889a = new c.d<>(gVar, i10, executor, aVar);
            this.f12890b = gVar;
        }

        public void a(@NonNull List<Value> list, @Nullable Key key) {
            if (!this.f12889a.a()) {
                if (this.f12889a.f12854a == 1) {
                    this.f12890b.w(key);
                } else {
                    this.f12890b.x(key);
                }
                this.f12889a.b(new PageResult(list, 0, 0, 0));
            }
        }
    }

    public static abstract class c<Key, Value> {
        public abstract void a(@NonNull List<Value> list, int i10, int i11, @Nullable Key key, @Nullable Key key2);

        public abstract void b(@NonNull List<Value> list, @Nullable Key key, @Nullable Key key2);
    }

    static class d<Key, Value> extends c<Key, Value> {

        /* renamed from: a  reason: collision with root package name */
        final c.d<Value> f12891a;

        /* renamed from: b  reason: collision with root package name */
        private final g<Key, Value> f12892b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f12893c;

        d(@NonNull g<Key, Value> gVar, boolean z10, @NonNull PageResult.a<Value> aVar) {
            this.f12891a = new c.d<>(gVar, 0, (Executor) null, aVar);
            this.f12892b = gVar;
            this.f12893c = z10;
        }

        public void a(@NonNull List<Value> list, int i10, int i11, @Nullable Key key, @Nullable Key key2) {
            if (!this.f12891a.a()) {
                c.d.d(list, i10, i11);
                this.f12892b.q(key, key2);
                int size = (i11 - i10) - list.size();
                if (this.f12893c) {
                    this.f12891a.b(new PageResult(list, i10, size, 0));
                } else {
                    this.f12891a.b(new PageResult(list, i10));
                }
            }
        }

        public void b(@NonNull List<Value> list, @Nullable Key key, @Nullable Key key2) {
            if (!this.f12891a.a()) {
                this.f12892b.q(key, key2);
                this.f12891a.b(new PageResult(list, 0, 0, 0));
            }
        }
    }

    public static class e<Key> {

        /* renamed from: a  reason: collision with root package name */
        public final int f12894a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f12895b;

        public e(int i10, boolean z10) {
            this.f12894a = i10;
            this.f12895b = z10;
        }
    }

    public static class f<Key> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final Key f12896a;

        /* renamed from: b  reason: collision with root package name */
        public final int f12897b;

        public f(@NonNull Key key, int i10) {
            this.f12896a = key;
            this.f12897b = i10;
        }
    }

    @Nullable
    private Key o() {
        Key key;
        synchronized (this.f12886c) {
            key = this.f12887d;
        }
        return key;
    }

    @Nullable
    private Key p() {
        Key key;
        synchronized (this.f12886c) {
            key = this.f12888e;
        }
        return key;
    }

    /* access modifiers changed from: package-private */
    public final void j(int i10, @NonNull Value value, int i11, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
        Object o10 = o();
        if (o10 != null) {
            r(new f(o10, i11), new b(this, 1, executor, aVar));
        } else {
            aVar.a(1, PageResult.a());
        }
    }

    /* access modifiers changed from: package-private */
    public final void k(int i10, @NonNull Value value, int i11, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
        Object p10 = p();
        if (p10 != null) {
            s(new f(p10, i11), new b(this, 2, executor, aVar));
        } else {
            aVar.a(2, PageResult.a());
        }
    }

    /* access modifiers changed from: package-private */
    public final void l(@Nullable Key key, int i10, int i11, boolean z10, @NonNull Executor executor, @NonNull PageResult.a<Value> aVar) {
        d dVar = new d(this, z10, aVar);
        t(new e(i10, z10), dVar);
        dVar.f12891a.c(executor);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final Key m(int i10, Value value) {
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean n() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public void q(@Nullable Key key, @Nullable Key key2) {
        synchronized (this.f12886c) {
            this.f12888e = key;
            this.f12887d = key2;
        }
    }

    public abstract void r(@NonNull f<Key> fVar, @NonNull a<Key, Value> aVar);

    public abstract void s(@NonNull f<Key> fVar, @NonNull a<Key, Value> aVar);

    public abstract void t(@NonNull e<Key> eVar, @NonNull c<Key, Value> cVar);

    @NonNull
    /* renamed from: u */
    public final <ToValue> g<Key, ToValue> g(@NonNull m.a<Value, ToValue> aVar) {
        return h(c.c(aVar));
    }

    @NonNull
    /* renamed from: v */
    public final <ToValue> g<Key, ToValue> h(@NonNull m.a<List<Value>, List<ToValue>> aVar) {
        return new q(this, aVar);
    }

    /* access modifiers changed from: package-private */
    public void w(@Nullable Key key) {
        synchronized (this.f12886c) {
            this.f12887d = key;
        }
    }

    /* access modifiers changed from: package-private */
    public void x(@Nullable Key key) {
        synchronized (this.f12886c) {
            this.f12888e = key;
        }
    }
}
